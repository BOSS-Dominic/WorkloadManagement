package com.mbj.workload.service.calc;

import com.mbj.workload.bean.Course;

import java.util.List;

/**
 * 教学工作量计算器：无状态、纯函数，不依赖 Spring 容器与数据库，便于单元测试与复用。
 *
 * <p>规则依据上海工程技术大学《教学工作量计算管理办法》（见毕业论文 5.2 节）：
 * 教师教学工作量（WL）= 教学折合学时数（JZ1）+ 实践教学工作量（S）。</p>
 *
 * <p>数值字段（人数、学分、学时）在库中均以字符串保存，本类对空值、非法数字统一按 0 处理，
 * 单条脏数据不会导致整个统计页面抛出异常。</p>
 */
public final class WorkloadCalculator {

    private WorkloadCalculator() {
    }

    // ------------------------------------------------------------------
    // 一、教师教学工作量：WL = JZ1 + S（工作量列表、教师/学院/课程类型汇总使用）
    // ------------------------------------------------------------------

    /**
     * 教师教学工作量（WL）= 教学折合学时数（JZ1）+ 实践教学工作量（S）。
     */
    public static double workload(Course course) {
        if (course == null) {
            return 0.0;
        }
        return equivalentHours(course) + practiceWorkload(course);
    }

    /**
     * 汇总一组课程的教学工作量。
     */
    public static double sumWorkload(List<Course> courses) {
        if (courses == null || courses.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Course course : courses) {
            total += workload(course);
        }
        return total;
    }

    /**
     * 教学折合学时数（JZ1）：按选课人数分档乘以人数系数。
     * <ul>
     *   <li>1 ~ 40 人：× 1.0</li>
     *   <li>41 ~ 75 人：× 1.4</li>
     *   <li>76 ~ 115 人：× 1.7</li>
     *   <li>116 人及以上：× 1.9</li>
     * </ul>
     */
    public static double equivalentHours(Course course) {
        if (course == null) {
            return 0.0;
        }
        double students = number(course.getClasspersonnumber());
        if (students <= 0) {
            return 0.0;
        }
        double coefficient;
        if (students <= 40) {
            coefficient = 1.0;
        } else if (students <= 75) {
            coefficient = 1.4;
        } else if (students <= 115) {
            coefficient = 1.7;
        } else {
            coefficient = 1.9;
        }
        return students * coefficient;
    }

    /**
     * 实践教学工作量（S）：按课程类型分别计算。
     * <ul>
     *   <li>综合实验：学分 × 0.7 × 人数</li>
     *   <li>实验课：学时 × 0.038（超过 80 学时的部分按 0.013/学时）</li>
     *   <li>课程设计：学分 × 0.7 × 人数</li>
     *   <li>实习：学分 × 0.5 × 人数</li>
     *   <li>毕业设计 / 毕业论文：学分 × 1.2 × 人数</li>
     *   <li>其他课程：人数</li>
     * </ul>
     */
    public static double practiceWorkload(Course course) {
        if (course == null) {
            return 0.0;
        }
        double students = number(course.getClasspersonnumber());
        if (students <= 0) {
            return 0.0;
        }
        double credit = number(course.getWorktimeinfact());
        double hours = number(course.getWorktime());
        String courseType = nullToEmpty(course.getCoursetype());

        // 注意：“综合实验”包含“实验”子串，必须先判断，否则会落入实验课分支
        if (courseType.contains("综合实验")) {
            return credit * 0.7 * students;
        }
        if (courseType.contains("实验")) {
            // 前 80 学时按 0.038/学时，超出 80 学时的部分按 0.013/学时
            if (hours <= 80) {
                return hours * 0.038;
            }
            return 80 * 0.038 + (hours - 80) * 0.013;
        }
        if (courseType.contains("课程设计")) {
            return credit * 0.7 * students;
        }
        if (courseType.contains("实习")) {
            return credit * 0.5 * students;
        }
        if (courseType.contains("毕业设计") || courseType.contains("毕业论文")) {
            return credit * 1.2 * students;
        }
        return students;
    }

    // ------------------------------------------------------------------
    // 二、实践教学环节专项工作量（M2）
    // ------------------------------------------------------------------

    /**
     * 实习（实训）教学工作量：
     * <ul>
     *   <li>校外集中：M2 = 10 × W × T × G × R3</li>
     *   <li>校外分散：M2 = 3 × W × G × R3</li>
     *   <li>校内：M2 = 12 × W × R3</li>
     * </ul>
     * W 为计划周数（取 worktime 字段），G 为基地系数（实习基地 1.2，否则 1.0），
     * R3 为分组指导系数，T 为校外系数（仅校外集中适用）。
     */
    public static double internshipWorkload(Course course) {
        if (course == null) {
            return 0.0;
        }
        int weeks = (int) number(course.getWorktime());
        int students = (int) number(course.getClasspersonnumber());
        if (weeks <= 0 || students <= 0) {
            return 0.0;
        }
        String insideOrOutside = trim(course.getInsideoroutside());
        double r3 = internshipGroupCoefficient(students);
        if ("校外".equals(insideOrOutside)) {
            double g = "是".equals(trim(course.getIsbase())) ? 1.2 : 1.0;
            if ("集中".equals(trim(course.getConcentratedordispersion()))) {
                return 10.0 * weeks * internshipOffCampusCoefficient(weeks, students) * g * r3;
            }
            if ("分散".equals(trim(course.getConcentratedordispersion()))) {
                return 3.0 * weeks * g * r3;
            }
            return 0.0;
        }
        if ("校内".equals(insideOrOutside)) {
            return 12.0 * weeks * r3;
        }
        return 0.0;
    }

    /**
     * 校外集中实习的校外系数 T：按计划周数与选课人数分档。
     */
    static double internshipOffCampusCoefficient(int weeks, int students) {
        switch (weeks) {
            case 1:
                return students >= 3 ? 1.0 : (students >= 2 ? 0.5 : 0.0);
            case 2:
                return students >= 8 ? 1.0 : (students >= 6 ? 0.5 : 0.0);
            case 3:
                return students >= 12 ? 1.0 : (students >= 9 ? 0.5 : 0.0);
            case 4:
                return students >= 16 ? 1.0 : (students >= 12 ? 0.5 : 0.0);
            default:
                // 表格仅列出 1~4 周，其他周数默认不折减
                return 1.0;
        }
    }

    /**
     * 分组指导系数 R3：20 人基准 0.9；不足 20 人按 0.9×n/20 折算；
     * 超过 20 人每增加 10 人加 0.1，上限 1.2。
     */
    static double internshipGroupCoefficient(int students) {
        if (students <= 0) {
            return 0.0;
        }
        if (students < 20) {
            return 0.9 * students / 20.0;
        }
        if (students == 20) {
            return 0.9;
        }
        double r3 = 0.9 + 0.1 * Math.floorDiv(students - 20, 10);
        return Math.min(r3, 1.2);
    }

    /**
     * 课程设计教学工作量：M2 = 8 × W × R4。
     * W 为计划周数（取 worktime 字段）；仅课程类型包含“课程设计”时计算，否则返回 0。
     */
    public static double courseDesignWorkload(Course course) {
        if (course == null || !nullToEmpty(course.getCoursetype()).contains("课程设计")) {
            return 0.0;
        }
        int weeks = (int) number(course.getWorktime());
        int students = (int) number(course.getClasspersonnumber());
        if (weeks <= 0 || students <= 0) {
            return 0.0;
        }
        return 8.0 * weeks * courseDesignSupervisionCoefficient(students);
    }

    /**
     * 课程设计指导系数 R4：20 人基准 0.9，每增加 5 人加 0.1，每减少 5 人减 0.1，
     * 范围 [0.5, 1.6]。
     */
    static double courseDesignSupervisionCoefficient(int students) {
        if (students <= 0) {
            return 0.0;
        }
        double r4 = 0.9 + 0.1 * Math.floorDiv(students - 20, 5);
        if (r4 < 0.5) {
            r4 = 0.5;
        }
        if (r4 > 1.6) {
            r4 = 1.6;
        }
        return r4;
    }

    /**
     * 毕业设计（论文）教学工作量：M2 = R5 × n。
     * R5：本科毕业设计 15、毕业论文 12；专科（班级名含“(专)”）毕业设计 6、毕业论文 5。
     */
    public static double graduationWorkload(Course course) {
        if (course == null) {
            return 0.0;
        }
        String courseType = nullToEmpty(course.getCoursetype());
        boolean thesis = courseType.contains("毕业论文");
        boolean design = courseType.contains("毕业设计");
        if (!thesis && !design) {
            return 0.0;
        }
        int students = (int) number(course.getClasspersonnumber());
        if (students <= 0) {
            return 0.0;
        }
        boolean juniorCollege = nullToEmpty(course.getClassname()).contains("(专)");
        double r5;
        if (juniorCollege) {
            r5 = thesis ? 5.0 : 6.0;
        } else {
            r5 = thesis ? 12.0 : 15.0;
        }
        return r5 * students;
    }

    // ------------------------------------------------------------------
    // 三、工具方法
    // ------------------------------------------------------------------

    /**
     * 宽松解析数值字符串：null、空白、非法数字均返回 0。
     */
    public static double number(String value) {
        if (value == null) {
            return 0.0;
        }
        String s = value.trim();
        if (s.isEmpty()) {
            return 0.0;
        }
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    /**
     * 四舍五入保留两位小数。
     */
    public static double round2(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    private static String nullToEmpty(String value) {
        return value == null ? "" : value;
    }

    private static String trim(String value) {
        return value == null ? "" : value.trim();
    }
}
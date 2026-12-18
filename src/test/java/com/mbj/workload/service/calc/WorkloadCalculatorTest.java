package com.mbj.workload.service.calc;

import com.mbj.workload.bean.Course;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.assertEquals;

/**
 * {@link WorkloadCalculator} 单元测试：覆盖毕业论文 5.2 节给出的全部分档与公式。
 */
public class WorkloadCalculatorTest {

    private static final double DELTA = 1e-9;

    private static Course course(String type, String students, String hours, String credit) {
        Course c = new Course();
        c.setCoursetype(type);
        c.setClasspersonnumber(students);
        c.setWorktime(hours);
        c.setWorktimeinfact(credit);
        return c;
    }

    // ---------------- JZ1 教学折合学时数 ----------------

    @Test
    public void equivalentHours_usesTieredStudentCoefficients() {
        assertEquals(40.0, WorkloadCalculator.equivalentHours(course("理论课", "40", "32", "2")), DELTA);
        assertEquals(41 * 1.4, WorkloadCalculator.equivalentHours(course("理论课", "41", "32", "2")), DELTA);
        assertEquals(75 * 1.4, WorkloadCalculator.equivalentHours(course("理论课", "75", "32", "2")), DELTA);
        assertEquals(76 * 1.7, WorkloadCalculator.equivalentHours(course("理论课", "76", "32", "2")), DELTA);
        assertEquals(115 * 1.7, WorkloadCalculator.equivalentHours(course("理论课", "115", "32", "2")), DELTA);
        assertEquals(116 * 1.9, WorkloadCalculator.equivalentHours(course("理论课", "116", "32", "2")), DELTA);
    }

    @Test
    public void equivalentHours_returnsZeroForMissingOrInvalidStudents() {
        assertEquals(0.0, WorkloadCalculator.equivalentHours(course("理论课", null, "32", "2")), DELTA);
        assertEquals(0.0, WorkloadCalculator.equivalentHours(course("理论课", " ", "32", "2")), DELTA);
        assertEquals(0.0, WorkloadCalculator.equivalentHours(course("理论课", "abc", "32", "2")), DELTA);
        assertEquals(0.0, WorkloadCalculator.equivalentHours(course("理论课", "0", "32", "2")), DELTA);
    }

    // ---------------- S 实践教学工作量 ----------------

    @Test
    public void practiceWorkload_theoryCourseCountsStudents() {
        assertEquals(50.0, WorkloadCalculator.practiceWorkload(course("理论课", "50", "48", "3")), DELTA);
    }

    @Test
    public void practiceWorkload_integratedExperimentTakesPrecedenceOverExperiment() {
        // “综合实验”包含“实验”子串，必须命中 学分×0.7×人数，而不是实验课学时公式
        assertEquals(2 * 0.7 * 30, WorkloadCalculator.practiceWorkload(course("综合实验", "30", "32", "2")), DELTA);
    }

    @Test
    public void practiceWorkload_experimentUsesHoursNotStudentCount() {
        // 50 人、40 学时：S = 40 × 0.038
        assertEquals(40 * 0.038, WorkloadCalculator.practiceWorkload(course("实验课", "50", "40", "1")), DELTA);
        // 120 人、100 学时：超出 80 学时的部分按 0.013，人数多少不影响阈值判断
        double expected = 80 * 0.038 + 20 * 0.013;
        assertEquals(expected, WorkloadCalculator.practiceWorkload(course("实验课", "120", "100", "1")), DELTA);
        // 120 人、60 学时：未超过 80 学时，全部按 0.038
        assertEquals(60 * 0.038, WorkloadCalculator.practiceWorkload(course("实验课", "120", "60", "1")), DELTA);
    }

    @Test
    public void practiceWorkload_matchesEachCourseTypeRule() {
        assertEquals(2 * 0.7 * 30, WorkloadCalculator.practiceWorkload(course("课程设计", "30", "2", "2")), DELTA);
        assertEquals(4 * 0.5 * 30, WorkloadCalculator.practiceWorkload(course("认识实习", "30", "2", "4")), DELTA);
        assertEquals(10 * 1.2 * 20, WorkloadCalculator.practiceWorkload(course("毕业设计", "20", "16", "10")), DELTA);
        assertEquals(10 * 1.2 * 20, WorkloadCalculator.practiceWorkload(course("毕业论文", "20", "16", "10")), DELTA);
    }

    @Test
    public void workload_combinesEquivalentHoursAndPracticeWorkload() {
        // 50 人（JZ1 = 50×1.4 = 70），理论课（S = 50）→ 120
        Course c = course("理论课", "50", "48", "3");
        assertEquals(120.0, WorkloadCalculator.workload(c), DELTA);
        assertEquals(240.0, WorkloadCalculator.sumWorkload(Arrays.asList(c, c)), DELTA);
        assertEquals(0.0, WorkloadCalculator.sumWorkload(null), DELTA);
    }

    @Test
    public void workload_isRobustToNullFieldsAndInvalidNumbers() {
        Course empty = new Course();
        assertEquals(0.0, WorkloadCalculator.workload(empty), DELTA);
        assertEquals(0.0, WorkloadCalculator.workload(null), DELTA);

        Course dirty = course("理论课", "not-a-number", "x", "y");
        assertEquals(0.0, WorkloadCalculator.workload(dirty), DELTA);

        Course noType = course(null, "30", "32", "2");
        assertEquals(30.0 * 1.0 + 30.0, WorkloadCalculator.workload(noType), DELTA);
    }

    // ---------------- 实习（实训）工作量 M2 ----------------

    @Test
    public void internship_offCampusConcentrated_usesTenTimesWeeksTimesTCoefficientAndBaseAndR3() {
        Course c = course("生产实习", "16", "4", "4");
        c.setInsideoroutside("校外");
        c.setConcentratedordispersion("集中");
        c.setIsbase("是");
        // W=4, n=16 → T=1.0（n≥16）、G=1.2、R3=0.9×16/20=0.72
        double expected = 10 * 4 * 1.0 * 1.2 * 0.72;
        assertEquals(expected, WorkloadCalculator.internshipWorkload(c), DELTA);
    }

    @Test
    public void internship_offCampusConcentrated_reducedTCoefficientBoundaries() {
        Course c = course("认识实习", "2", "1", "1");
        c.setInsideoroutside("校外");
        c.setConcentratedordispersion("集中");
        c.setIsbase("否");
        // W=1, n=2 → T=0.5, G=1.0, R3=0.9×2/20=0.09
        assertEquals(10 * 1 * 0.5 * 1.0 * 0.09, WorkloadCalculator.internshipWorkload(c), DELTA);

        c = course("毕业实习", "12", "4", "4");
        c.setInsideoroutside("校外");
        c.setConcentratedordispersion("集中");
        c.setIsbase("否");
        // W=4, n=12 → T=0.5, G=1.0, R3=0.54
        assertEquals(10 * 4 * 0.5 * 1.0 * 0.54, WorkloadCalculator.internshipWorkload(c), DELTA);
    }

    @Test
    public void internship_offCampusDispersed_andOnCampus() {
        Course dispersed = course("毕业实习", "20", "2", "2");
        dispersed.setInsideoroutside("校外");
        dispersed.setConcentratedordispersion("分散");
        dispersed.setIsbase("否");
        // M2 = 3 × W × G × R3 = 3 × 2 × 1.0 × 0.9
        assertEquals(5.4, WorkloadCalculator.internshipWorkload(dispersed), DELTA);

        Course onCampus = course("金工实习", "25", "3", "3");
        onCampus.setInsideoroutside("校内");
        // R3(25) = 0.9 + 0.1×floor(5/10) = 0.9；M2 = 12 × 3 × 0.9
        assertEquals(32.4, WorkloadCalculator.internshipWorkload(onCampus), DELTA);
    }

    @Test
    public void internship_R3CapsAtOnePointTwo() {
        Course c = course("毕业实习", "50", "2", "2");
        c.setInsideoroutside("校内");
        // n=50 → 0.9 + 0.1×floor(30/10) = 1.2；M2 = 12 × 2 × 1.2
        assertEquals(28.8, WorkloadCalculator.internshipWorkload(c), DELTA);

        c.setClasspersonnumber("80");
        // n=80 → 0.9 + 0.1×6 = 1.5 → 封顶 1.2
        assertEquals(28.8, WorkloadCalculator.internshipWorkload(c), DELTA);
    }

    @Test
    public void internship_returnsZeroForUnknownLocationOrMissingData() {
        Course c = course("金工实习", "30", "2", "2");
        assertEquals(0.0, WorkloadCalculator.internshipWorkload(c), DELTA);
        c.setInsideoroutside("校外");
        c.setConcentratedordispersion("其他");
        assertEquals(0.0, WorkloadCalculator.internshipWorkload(c), DELTA);
        assertEquals(0.0, WorkloadCalculator.internshipWorkload(null), DELTA);
    }

    // ---------------- 课程设计工作量 M2 ----------------

    @Test
    public void courseDesign_usesWeeksAndR4Tiers() {
        assertEquals(8 * 2 * 0.9, WorkloadCalculator.courseDesignWorkload(course("课程设计", "20", "2", "2")), DELTA);
        assertEquals(8 * 2 * 0.8, WorkloadCalculator.courseDesignWorkload(course("课程设计", "19", "2", "2")), DELTA);
        assertEquals(8 * 2 * 0.7, WorkloadCalculator.courseDesignWorkload(course("课程设计", "14", "2", "2")), DELTA);
        assertEquals(8 * 2 * 0.6, WorkloadCalculator.courseDesignWorkload(course("课程设计", "9", "2", "2")), DELTA);
        assertEquals(8 * 2 * 0.5, WorkloadCalculator.courseDesignWorkload(course("课程设计", "3", "2", "2")), DELTA);
        assertEquals(8 * 2 * 1.0, WorkloadCalculator.courseDesignWorkload(course("课程设计", "25", "2", "2")), DELTA);
        assertEquals(8 * 2 * 1.6, WorkloadCalculator.courseDesignWorkload(course("课程设计", "55", "2", "2")), DELTA);
        // n=60 → 1.7，封顶 1.6
        assertEquals(8 * 2 * 1.6, WorkloadCalculator.courseDesignWorkload(course("课程设计", "60", "2", "2")), DELTA);
    }

    @Test
    public void courseDesign_returnsZeroForOtherCourseTypes() {
        assertEquals(0.0, WorkloadCalculator.courseDesignWorkload(course("理论课", "20", "2", "2")), DELTA);
        assertEquals(0.0, WorkloadCalculator.courseDesignWorkload(null), DELTA);
    }

    // ---------------- 毕业设计（论文）工作量 M2 ----------------

    @Test
    public void graduation_usesR5ByDegreeLevelAndCourseType() {
        Course c = course("毕业设计", "10", "16", "10");
        c.setClassname("计算机科学与技术1班");
        assertEquals(150.0, WorkloadCalculator.graduationWorkload(c), DELTA);

        c.setCoursetype("毕业论文");
        assertEquals(120.0, WorkloadCalculator.graduationWorkload(c), DELTA);

        // 专科班级：(专)
        c.setClassname("计算机应用技术(专)");
        c.setCoursetype("毕业设计");
        assertEquals(60.0, WorkloadCalculator.graduationWorkload(c), DELTA);

        c.setCoursetype("毕业论文");
        assertEquals(50.0, WorkloadCalculator.graduationWorkload(c), DELTA);
    }

    @Test
    public void graduation_returnsZeroForOtherCourseTypes() {
        assertEquals(0.0, WorkloadCalculator.graduationWorkload(course("认识实习", "20", "2", "2")), DELTA);
        assertEquals(0.0, WorkloadCalculator.graduationWorkload(null), DELTA);
    }

    // ---------------- 工具方法 ----------------

    @Test
    public void round2_roundsHalfUpToTwoDecimals() {
        assertEquals(3.30, WorkloadCalculator.round2(3.298), DELTA);
        assertEquals(12.35, WorkloadCalculator.round2(12.345), DELTA);
        assertEquals(0.0, WorkloadCalculator.round2(0.001), DELTA);
    }
}
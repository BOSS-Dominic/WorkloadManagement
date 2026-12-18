package com.mbj.workload.poi.excel;

import com.mbj.workload.bean.Course;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

/**
 * Excel 导出/导入工具的回归测试：验证中文表头、空数据导出以及导入回读。
 */
public class ExcelExportUtilTest {

    private static Course sampleCourse() {
        Course c = new Course();
        c.setSid(1001);
        c.setOpencoursename("电子电气工程学院");
        c.setCourseid("C1001");
        c.setCoursename("数据结构");
        c.setCoursetype("理论课");
        c.setTeachername("张老师");
        c.setClassname("计算机1班");
        c.setClasspersonnumber("45");
        c.setWorktime("48");
        c.setWorktimeinfact("3");
        c.setConcentratedordispersion("");
        c.setInsideoroutside("");
        c.setWorkside("教学楼A101");
        c.setIsbase("否");
        c.setNote("2021-03-01");
        c.setWorkload("135.00");
        return c;
    }

    @Test
    public void export_usesChineseHeadersAndSheetName() throws Exception {
        List<Course> data = Collections.singletonList(sampleCourse());
        byte[] bytes = ExcelExportUtil.exportToBytes(data);

        Workbook workbook = WorkbookFactory.create(new ByteArrayInputStream(bytes));
        Sheet sheet = workbook.getSheet("课程信息");
        assertNotNull(sheet);
        Row header = sheet.getRow(0);
        assertEquals("课程代码", header.getCell(0).getStringCellValue());
        assertEquals("开课单位", header.getCell(1).getStringCellValue());
        assertEquals("工作量", header.getCell(15).getStringCellValue());
        Row row = sheet.getRow(1);
        assertEquals("1001", row.getCell(0).getStringCellValue());
        assertEquals("数据结构", row.getCell(3).getStringCellValue());
        assertEquals("135.00", row.getCell(15).getStringCellValue());
        workbook.close();
    }

    @Test
    public void export_supportsEmptyDataWithHeaderOnly() throws Exception {
        Workbook workbook = ExcelExportUtil.exportWorkbook(Course.class, Collections.<Course>emptyList());
        Sheet sheet = workbook.getSheet("课程信息");
        assertNotNull(sheet);
        assertEquals("课程代码", sheet.getRow(0).getCell(0).getStringCellValue());
        assertEquals(0, sheet.getLastRowNum());
        workbook.close();
    }

    @Test
    public void exportAndImport_roundTrip() throws Exception {
        List<Course> data = new ArrayList<>();
        data.add(sampleCourse());
        byte[] bytes = ExcelExportUtil.exportToBytes(data);

        @SuppressWarnings("unchecked")
        List<Course> imported = (List<Course>) (List<?>) ExcelImportUtil.importExcel(new ByteArrayInputStream(bytes), Course.class);
        assertNotNull(imported);
        assertEquals(1, imported.size());
        Course c = imported.get(0);
        assertEquals(Integer.valueOf(1001), c.getSid());
        assertEquals("电子电气工程学院", c.getOpencoursename());
        assertEquals("数据结构", c.getCoursename());
        assertEquals("45", c.getClasspersonnumber());
        assertEquals("3", c.getWorktimeinfact());
    }
}
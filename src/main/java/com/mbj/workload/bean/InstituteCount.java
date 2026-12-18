package com.mbj.workload.bean;

import com.mbj.workload.poi.excel.annotation.ExcelField;
import com.mbj.workload.poi.excel.annotation.ExcelSheet;

@ExcelSheet(name = "按学院汇总")
public class InstituteCount {
    @ExcelField(name = "学院")
    String instituteName;
    @ExcelField(name = "工作量")
    Double work;
    public String getInstituteName() {
        return instituteName;
    }
    public void setInstituteName(String instituteName) {
        this.instituteName = instituteName;
    }
    public Double getWork() {
        return work;
    }
    public void setWork(Double work) {
        this.work = work;
    }
    @Override
    public String toString() {
        return "InstituteCount [instituteName=" + instituteName + ", work=" + work
                + "]";
    }
    public InstituteCount(String instituteName, Double work) {
        super();
        this.instituteName = instituteName;
        this.work = work;
    }
    public InstituteCount() {}
}
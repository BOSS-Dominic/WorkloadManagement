package com.mbj.workload.bean;

public class InstituteCount {
    String instituteName;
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

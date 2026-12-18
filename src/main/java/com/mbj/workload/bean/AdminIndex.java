package com.mbj.workload.bean;

import lombok.Data;

import java.util.List;

@Data
public class AdminIndex {

    private int userCount;
    private int teacherCount;
    private int instituteCount;
    private int courseTypeCount;
    private ChartData instituteWorkload;
    private ChartData classWorkload;
    private List<Course> list;

}

<%@ page language="java" import="java.util.*" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%
    String path = request.getContextPath();
    String basePath = request.getScheme() + "://"
            + request.getServerName() + ":" + request.getServerPort()
            + path + "/";
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
    <base href="<%=basePath%>">
    <title>信息首页</title>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <meta name="viewport" content="initial-scale=1.0, user-scalable=no"/>

    <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/4.6.0/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="/static/css/xueshengadd.css"/>

    <script type="text/javascript"
            src="http://api.map.baidu.com/api?v=2.0&ak=WSfGPxOIrso96tQy0cU6YYv5F8ebAL57"></script>

</head>


<body>
<div class="head">
    <div class="center">
        <div class="logo_pic">
            <img src="/static/images/logo-sc.png" class="logo" alt="">
        </div>
        <div class="logo-text">
            <span>教学工作量计算系统</span>
        </div>
    </div>
</div>

<div class="nav-main">
    <ul class="nav">
        <li class="nav-item">
            <a class="nav-link" href="./viewAllCourse_stu">信息首页</a>
        </li>
        <li class="nav-item">
            <a class="nav-link" href="./exit">退出登录</a>
        </li>
    </ul>
</div>

<div class="main">
    <form>
        <table class="table table-hover">
            <thead>
            <tr>
                <th scope="col" width="8%">课程代码</th>
                <th scope="col" width="10%">开课单位</th>
                <th scope="col" width="5%">课程序号</th>
                <th scope="col" width="13%">课程名称</th>
                <th scope="col" width="7%">课程类型</th>
                <th scope="col" width="9%">教师</th>
                <th scope="col" width="6%">上课班级</th>
                <th scope="col" width="8%">选课人数</th>
                <th scope="col" width="5%">学时</th>
                <th scope="col" width="5%">学分</th>
                <th scope="col" width="5%">位置</th>
                <th scope="col" width="10%">教学地点</th>
                <th scope="col" width="9%">备注</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${list}" var="sj">
                <tr>
                    <td>${sj.sid}</td>
                    <td>${sj.opencoursename}</td>
                    <td>${sj.courseid}</td>
                    <td>${sj.coursename}</td>
                    <td>${sj.coursetype}</td>
                    <td>${sj.teachername}</td>
                    <td>${sj.classname}</td>
                    <td>${sj.classpersonnumber}</td>
                    <td>${sj.worktime}</td>
                    <td>${sj.worktimeinfact}</td>
                    <td>${sj.insideoroutside}</td>
                    <td>${sj.workside}</td>
                    <td>${sj.note}</td>
<%--                    <td><a id="commit" href="javascript:void(0)" onclick="show('${sj.sid}')">修改</a></td>--%>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </form>
</div>

<div class="modal fade" id="modModal" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">修改</h5>
                <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                    <span aria-hidden="true">&times;</span>
                </button>
            </div>
            <div class="modal-body">
                <table class="table" align="center" cellpadding="3"
                       cellspacing="1">
                    <tr>
                        <td>课程代码：</td>
                        <td><input class="form-control sid" name='sid' type='text' value='' disabled/>
                        </td>
                    </tr>
                    <tr>
                        <td>开课单位：</td>
                        <td><input class="form-control open-course-name" name='opencoursename' type='text' value=''/>
                        </td>
                    </tr>
                    <tr>
                        <td>课程序号：</td>
                        <td><input class="form-control course-id" name='courseId' type='text' value=''/></td>
                    </tr>
                    <tr>
                        <td>课程名称：</td>
                        <td><input class="form-control course-name" name='courseName' type='text' value=''/></td>
                    </tr>
                    <tr>
                        <td>课程类型：</td>
                        <td><input class="form-control course-type" name='coursetype' type='text' value=''/></td>
                    </tr>
                    <tr>
                        <td>指导老师：</td>
                        <td><input class="form-control teacher-name" name='teacherName' type='text'/></td>
                    </tr>
                    <tr>
                        <td>上课班级：</td>
                        <td><input class="form-control class-name" name='className' type='text'/></td>
                    </tr>
                    <tr>
                        <td>选课人数：</td>
                        <td><input class="form-control class-person-number" name='classPersonNumber' type='text'/></td>
                    </tr>
                    <tr>
                        <td>课程学时：</td>
                        <td><input class="form-control work-time" name='workTime' type='text'/></td>
                    </tr>
                    <tr>
                        <td>学分：</td>
                        <td><input class="form-control work-time-infact" name='workTimeInfact' type='text'/></td>
                    </tr>
                    <tr>
                        <td>校内/校外</td>
                        <td><input class="form-control inside-or-outside" name='insideoroutside' type='text'/></td>
                    </tr>
                    <tr>
                        <td>课程教学地点</td>
                        <td><input class="form-control work-side" name='workside' type='text'/></td>
                    </tr>
                    <tr>
                        <td>备注：</td>
                        <td><input class="form-control note" name="note" type="text"/></td>
                    </tr>
                </table>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-dismiss="modal">关闭</button>
                    <button type="submit" id="update" class="btn btn-primary">修改</button>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="/static/js/jquery-3.2.1.min.js"></script>
<%--<script src="js/distpicker.js"></script>--%>
<%--<script src="js/My97DatePicker/WdatePicker.js"></script>--%>

<%--<script>--%>
<%--    $(document).ready(function () {--%>
<%--        $("#search").click(function () {--%>
<%--            window.location.href = "viewAllCourse_stu";--%>
<%--        });--%>
<%--    });--%>
<%--</script>--%>

</body>
</html>



<%--
  Created by IntelliJ IDEA.
  User: lin
  Date: 5/14/2021
  Time: 10:17 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" import="java.util.*" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>课程信息</title>
    <link href="/static/css/bootstrap.min.css" rel="stylesheet">
    <link href="/static/css/materialdesignicons.min.css" rel="stylesheet">
    <link href="/static/css/style.min.css" rel="stylesheet">
    <style>
        #logo img {
            padding: 0px 20px;
        }
    </style>
</head>
<body>
<div class="lyear-layout-web">
    <div class="lyear-layout-container">
        <!--左侧导航-->
        <aside class="lyear-layout-sidebar">

            <!-- logo -->
            <div id="logo" class="sidebar-header">
                <a href="index.html"><img src="/static/images/logo-new.png" title="admin" alt="admin"/></a>
            </div>
            <div class="lyear-layout-sidebar-scroll">

                <nav class="sidebar-main">
                    <ul class="nav nav-drawer">
                        <li class="nav-item"><a href="/admin"><i class="mdi mdi-home"></i> 后台首页</a></li>
                        <c:if test="${ sessionScope.type != 2}">
                            <li class="nav-item nav-item-has-subnav active open">
                                <a href="javascript:void(0)"><i class="mdi mdi-library"></i> 课程管理</a>
                                <ul class="nav nav-subnav">
                                    <li class="active"><a href="/course/list?no=1">课程信息</a></li>
                                    <li><a href="/course/add_view">添加课程</a></li>
                                </ul>
                            </li>
                            <li class="nav-item"><a href="/user/list"><i class="mdi mdi-account"></i> 用户管理</a></li>
                        </c:if>
                        <li class="nav-item nav-item-has-subnav">
                            <a href="javascript:void(0)"><i class="mdi mdi-pencil-box"></i> 工作量管理</a>
                            <ul class="nav nav-subnav">
                                <li><a href="/workload/list?no=1">工作量信息</a></li>
                                <li><a href="/workload/view/export">导出&导入</a></li>
                            </ul>
                        </li>
                    </ul>
                </nav>
            </div>

        </aside>
        <!--End 左侧导航-->

        <!--头部信息-->
        <header class="lyear-layout-header">

            <nav class="navbar navbar-default">
                <div class="topbar">

                    <div class="topbar-left">
                        <div class="lyear-aside-toggler">
                            <span class="lyear-toggler-bar"></span>
                            <span class="lyear-toggler-bar"></span>
                            <span class="lyear-toggler-bar"></span>
                        </div>
                        <span class="navbar-page-title"> 课程管理 </span>
                    </div>

                    <ul class="topbar-right">
                        <li class="dropdown dropdown-profile">
                            <a href="javascript:void(0)" data-toggle="dropdown">
                                <img class="img-avatar img-avatar-48 m-r-10" src="/static/images/users/avatar.jpg"
                                     alt="admin"/>
                                <span>${sessionScope.user.name}<span class="caret"></span></span>
                            </a>
                            <ul class="dropdown-menu dropdown-menu-right">
                                <li><a href="/admin/change_pwd"><i class="mdi mdi-lock-outline"></i> 修改密码</a>
                                </li>
                                <li class="divider"></li>
                                <li><a href="/exit"><i class="mdi mdi-logout-variant"></i> 退出登录</a>
                                </li>
                            </ul>
                        </li>
                        <!--切换主题配色-->
                        <li class="dropdown dropdown-skin">
                            <span data-toggle="dropdown" class="icon-palette"><i class="mdi mdi-palette"></i></span>
                            <ul class="dropdown-menu dropdown-menu-right" data-stopPropagation="true">
                                <li class="drop-title"><p>主题</p></li>
                                <li class="drop-skin-li clearfix">
                  <span class="inverse">
                    <input type="radio" name="site_theme" value="default" id="site_theme_1" checked>
                    <label for="site_theme_1"></label>
                  </span>
                                    <span>
                    <input type="radio" name="site_theme" value="dark" id="site_theme_2">
                    <label for="site_theme_2"></label>
                  </span>
                                    <span>
                    <input type="radio" name="site_theme" value="translucent" id="site_theme_3">
                    <label for="site_theme_3"></label>
                  </span>
                                </li>
                                <li class="drop-title"><p>LOGO</p></li>
                                <li class="drop-skin-li clearfix">
                  <span class="inverse">
                    <input type="radio" name="logo_bg" value="default" id="logo_bg_1" checked>
                    <label for="logo_bg_1"></label>
                  </span>
                                    <span>
                    <input type="radio" name="logo_bg" value="color_2" id="logo_bg_2">
                    <label for="logo_bg_2"></label>
                  </span>
                                    <span>
                    <input type="radio" name="logo_bg" value="color_3" id="logo_bg_3">
                    <label for="logo_bg_3"></label>
                  </span>
                                    <span>
                    <input type="radio" name="logo_bg" value="color_4" id="logo_bg_4">
                    <label for="logo_bg_4"></label>
                  </span>
                                    <span>
                    <input type="radio" name="logo_bg" value="color_5" id="logo_bg_5">
                    <label for="logo_bg_5"></label>
                  </span>
                                    <span>
                    <input type="radio" name="logo_bg" value="color_6" id="logo_bg_6">
                    <label for="logo_bg_6"></label>
                  </span>
                                    <span>
                    <input type="radio" name="logo_bg" value="color_7" id="logo_bg_7">
                    <label for="logo_bg_7"></label>
                  </span>
                                    <span>
                    <input type="radio" name="logo_bg" value="color_8" id="logo_bg_8">
                    <label for="logo_bg_8"></label>
                  </span>
                                </li>
                                <li class="drop-title"><p>头部</p></li>
                                <li class="drop-skin-li clearfix">
                  <span class="inverse">
                    <input type="radio" name="header_bg" value="default" id="header_bg_1" checked>
                    <label for="header_bg_1"></label>
                  </span>
                                    <span>
                    <input type="radio" name="header_bg" value="color_2" id="header_bg_2">
                    <label for="header_bg_2"></label>
                  </span>
                                    <span>
                    <input type="radio" name="header_bg" value="color_3" id="header_bg_3">
                    <label for="header_bg_3"></label>
                  </span>
                                    <span>
                    <input type="radio" name="header_bg" value="color_4" id="header_bg_4">
                    <label for="header_bg_4"></label>
                  </span>
                                    <span>
                    <input type="radio" name="header_bg" value="color_5" id="header_bg_5">
                    <label for="header_bg_5"></label>
                  </span>
                                    <span>
                    <input type="radio" name="header_bg" value="color_6" id="header_bg_6">
                    <label for="header_bg_6"></label>
                  </span>
                                    <span>
                    <input type="radio" name="header_bg" value="color_7" id="header_bg_7">
                    <label for="header_bg_7"></label>
                  </span>
                                    <span>
                    <input type="radio" name="header_bg" value="color_8" id="header_bg_8">
                    <label for="header_bg_8"></label>
                  </span>
                                </li>
                                <li class="drop-title"><p>侧边栏</p></li>
                                <li class="drop-skin-li clearfix">
                  <span class="inverse">
                    <input type="radio" name="sidebar_bg" value="default" id="sidebar_bg_1" checked>
                    <label for="sidebar_bg_1"></label>
                  </span>
                                    <span>
                    <input type="radio" name="sidebar_bg" value="color_2" id="sidebar_bg_2">
                    <label for="sidebar_bg_2"></label>
                  </span>
                                    <span>
                    <input type="radio" name="sidebar_bg" value="color_3" id="sidebar_bg_3">
                    <label for="sidebar_bg_3"></label>
                  </span>
                                    <span>
                    <input type="radio" name="sidebar_bg" value="color_4" id="sidebar_bg_4">
                    <label for="sidebar_bg_4"></label>
                  </span>
                                    <span>
                    <input type="radio" name="sidebar_bg" value="color_5" id="sidebar_bg_5">
                    <label for="sidebar_bg_5"></label>
                  </span>
                                    <span>
                    <input type="radio" name="sidebar_bg" value="color_6" id="sidebar_bg_6">
                    <label for="sidebar_bg_6"></label>
                  </span>
                                    <span>
                    <input type="radio" name="sidebar_bg" value="color_7" id="sidebar_bg_7">
                    <label for="sidebar_bg_7"></label>
                  </span>
                                    <span>
                    <input type="radio" name="sidebar_bg" value="color_8" id="sidebar_bg_8">
                    <label for="sidebar_bg_8"></label>
                  </span>
                                </li>
                            </ul>
                        </li>
                        <!--切换主题配色-->
                    </ul>

                </div>
            </nav>

        </header>
        <!--End 头部信息-->

        <!--页面主要内容-->
        <main class="lyear-layout-content">

            <div class="container-fluid">

                <div class="row">
                    <div class="col-lg-12">
                        <div class="card">
                            <div class="card-toolbar clearfix">
                                <form class="pull-right search-bar" action="/course/search" role="form">
                                    <div class="input-group">
                                        <input type="text" class="form-control" name="kw" placeholder="请输入关键词...">
                                        <span class="input-group-btn">
                                            <button class="btn btn-default" id="search" type="submit">搜索</button>
                                        </span>
                                    </div>
                                </form>
                                <div class="toolbar-btn-action">
                                    <a class="btn btn-primary m-r-5" href="/course/add_view"><i
                                            class="mdi mdi-plus"></i> 新增</a>
                                </div>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered">
                                        <thead>
                                        <tr>
                                            <th scope="col">课程代码</th>
                                            <th scope="col">开课单位</th>
                                            <th scope="col">课程序号</th>
                                            <th scope="col">课程名称</th>
                                            <th scope="col" width="6%">课程类型</th>
                                            <th scope="col" width="6%">教师</th>
                                            <th scope="col">上课班级</th>
                                            <th scope="col" width="5%">选课人数</th>
                                            <th scope="col" width="4%">学时</th>
                                            <th scope="col" width="4%">学分</th>
                                            <th scope="col">位置</th>
                                            <th scope="col" width="8%">教学地点</th>
                                            <th scope="col" width="9%">备注</th>
                                            <th scope="col" width="6%">操作</th>
                                        </tr>
                                        </thead>
                                        <tbody>
                                        <c:forEach items="${courses.list}" var="sj">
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
                                                <td>
                                                    <div class="btn-group">
                                                        <a class="btn btn-xs btn-default update-btn" href="#!"
                                                           title="编辑"
                                                           data-toggle="tooltip"><i class="mdi mdi-pencil"></i></a>
                                                        <a class="btn btn-xs btn-default delete" href="#!" title="删除"
                                                           data-toggle="tooltip"><i
                                                                class="mdi mdi-window-close"></i></a>
                                                    </div>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                                <ul class="pagination">
                                    <c:if test="${!courses.isFirstPage}">
                                        <li><a href="/course/list?no=${courses.prePage}">«</a></li>
                                    </c:if>
                                    <c:forEach items="${courses.navigatepageNums}" var="n">
                                        <li class="${n == courses.pageNum ? 'active' : ''}"><a
                                                href="/course/list?no=${n}"><span>${n}</span></a></li>
                                    </c:forEach>
                                    <c:if test="${!courses.isLastPage}">
                                        <li><a href="/course/list?no=${courses.nextPage}">»</a></li>
                                    </c:if>
                                </ul>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </main>
        <!--End 页面主要内容-->

        <div class="modal fade" id="modModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel">
            <div class="modal-dialog" role="document">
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
                                <td><input class="form-control open-course-name" name='opencoursename' type='text'
                                           value=''/>
                                </td>
                            </tr>
                            <tr>
                                <td>课程序号：</td>
                                <td><input class="form-control course-id" name='courseId' type='text' value=''/></td>
                            </tr>
                            <tr>
                                <td>课程名称：</td>
                                <td><input class="form-control course-name" name='courseName' type='text' value=''/>
                                </td>
                            </tr>
                            <tr>
                                <td>课程类型：</td>
                                <td><input class="form-control course-type" name='coursetype' type='text' value=''/>
                                </td>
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
                                <td><input class="form-control class-person-number" name='classPersonNumber'
                                           type='text'/></td>
                            </tr>
                            <tr>
                                <td>课程学时：</td>
                                <td><input class="form-control work-time" name='workTime' type='text'/></td>
                            </tr>
                            <tr>
                                <td>学分：</td>
                                <td><input class="form-control work-time-infact" name='workTimeInfact' type='text'/>
                                </td>
                            </tr>
                            <tr>
                                <td>校内/校外</td>
                                <td><input class="form-control inside-or-outside" name='insideoroutside' type='text'/>
                                </td>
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
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-dismiss="modal">关闭</button>
                        <button type="submit" id="update" class="btn btn-primary">修改</button>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<script type="text/javascript" src="/static/js/jquery.min.js"></script>
<script type="text/javascript" src="/static/js/bootstrap.min.js"></script>
<script type="text/javascript" src="/static/js/perfect-scrollbar.min.js"></script>
<script type="text/javascript" src="/static/js/main.min.js"></script>
<script type="text/javascript">
    $(function () {
        $('.search-bar .dropdown-menu a').click(function () {
            var field = $(this).data('field') || '';
            $('#search-field').val(field);
            $('#search-btn').html($(this).text() + ' <span class="caret"></span>');
        });

        // 删除操作
        $(".delete").click(function () {
            var flag = confirm("确认删除？")
            if (!flag)
                return
            $.ajax({
                url: "/course/delete?sid=" + $(this).parents('tr').find('td:eq(0)').text(),
                type: 'get',
                success: function (res) {
                    if (res.code == '200') {
                        location.reload();
                    }
                    alert(res.msg)
                },
                error: function (e) {
                    alert('系统异常！')
                    console.log(e)
                }
            })
        });

        // 点击修改按钮事件
        $('.update-btn').click(function () {
            var sid = $(this).parents('tr').find('td:eq(0)').text()
            var opencoursename = $(this).parents('tr').find('td:eq(1)').text()
            var courseid = $(this).parents('tr').find('td:eq(2)').text()
            var coursename = $(this).parents('tr').find('td:eq(3)').text()
            var coursetype = $(this).parents('tr').find('td:eq(4)').text()
            var teachername = $(this).parents('tr').find('td:eq(5)').text()
            var classname = $(this).parents('tr').find('td:eq(6)').text()
            var classpersonnumber = $(this).parents('tr').find('td:eq(7)').text()
            var worktime = $(this).parents('tr').find('td:eq(8)').text()
            var worktimeinfact = $(this).parents('tr').find('td:eq(9)').text()
            var concentratedordispersion = '集中'
            var insideoroutside = $(this).parents('tr').find('td:eq(10)').text()
            var workside = $(this).parents('tr').find('td:eq(11)').text()
            var isbase = '是'
            var note = $(this).parents('tr').find('td:eq(12)').text()


            $('.sid').val(sid)
            $('.open-course-name').val(opencoursename)
            $('.course-id').val(courseid)
            $('.course-name').val(coursename)
            $('.course-type').val(coursetype)
            $('.teacher-name').val(teachername)
            $('.class-name').val(classname)
            $('.class-person-number').val(classpersonnumber)
            $('.work-time').val(worktime)
            $('.work-time-infact').val(worktimeinfact)
            // $('.concentrated-or-dispersion').val($(this).parents('tr').find('td:eq(0)').text())
            $('.inside-or-outside').val(insideoroutside)
            $('.work-side').val(workside)
            // $('.is-base').val($(this).parents('tr').find('td:eq(0)').text())
            $('.note').val(note)
            $('#modModal').modal('show')
        })

        $('#update').click(function () {

            var sid = $('.sid').val()
            var opencoursename = $('.open-course-name').val()
            var courseid = $('.course-id').val()
            var coursename = $('.course-name').val()
            var coursetype = $('.course-type').val()
            var teachername = $('.teacher-name').val()
            var classname = $('.class-name').val()
            var classpersonnumber = $('.class-person-number').val()
            var worktime = $('.work-time').val()
            var worktimeinfact = $('.work-time-infact').val()
            var concentratedordispersion = '集中'
            var insideoroutside = $('.inside-or-outside').val()
            var workside = $('.work-side').val()
            var isbase = '是'
            var note = $('.note').val()


            $.ajax({
                url: "/course/update?sid=" + sid + "&opencoursename=" + opencoursename + "&courseid=" + courseid + "&coursename=" + coursename +
                    "&coursetype=" + coursetype + "&teachername=" + teachername + "&classname=" + classname + "&classpersonnumber=" + classpersonnumber
                    + "&worktime=" + worktime + "&worktimeinfact=" + worktimeinfact + "&concentratedordispersion=" + concentratedordispersion
                    + "&insideoroutside=" + insideoroutside + "&workside=" + workside + "&isbase=" + isbase + "&note=" + note,
                type: 'get',
                success: function (res) {
                    if (res.code == '200') {
                        location.reload()
                    }
                    alert(res.msg)
                },
                error: function (e) {
                    alert('系统异常！')
                    console.log(e)
                }
            })
        })
    });
</script>
</body>
</html>
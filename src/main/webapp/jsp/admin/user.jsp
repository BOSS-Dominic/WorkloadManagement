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
    <title>用户信息</title>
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
                            <li class="nav-item nav-item-has-subnav">
                                <a href="javascript:void(0)"><i class="mdi mdi-library"></i> 课程管理</a>
                                <ul class="nav nav-subnav">
                                    <li><a href="/course/list?no=1">课程信息</a></li>
                                    <li><a href="/course/add_view">添加课程</a></li>
                                </ul>
                            </li>
                            <li class="nav-item active"><a href="/user/list"><i class="mdi mdi-account"></i> 用户管理</a>
                            </li>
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
                        <span class="navbar-page-title"> 用户管理 </span>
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
                                <form class="pull-right search-bar" action="/user/search" role="form">
                                    <div class="input-group">
                                        <input type="text" class="form-control" name="kw" placeholder="请输入关键词...">
                                        <span class="input-group-btn">
                                            <button class="btn btn-default" id="search" type="submit">搜索</button>
                                        </span>
                                    </div>
                                </form>
                                <div class="toolbar-btn-action">
                                    <a class="btn btn-primary m-r-5" href="#" id="add-btn"><i class="mdi mdi-plus"></i>
                                        新增</a>
                                </div>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered">
                                        <thead>
                                        <tr>
                                            <th>用户ID</th>
                                            <th>账号</th>
                                            <th>用户名</th>
                                            <th>用户类型</th>
                                            <th>密码</th>
                                            <th>性别</th>
                                            <th>简介</th>
                                            <th>所属部门</th>
                                            <th>是否有效</th>
                                            <th width="10%">操作</th>
                                        </tr>
                                        </thead>
                                        <tbody>
                                        <c:forEach items="${users}" var="person">
                                            <tr>
                                                <td>${person.id}</td>
                                                <td>${person.code}</td>
                                                <td>${person.name}</td>
                                                <td>
                                                    <input type="hidden" value="${person.type}">
                                                    <c:if test="${ person.type == '1'}">学生</c:if>
                                                    <c:if test="${ person.type == '2'}">教师</c:if>
                                                    <c:if test="${ person.type == '3'}">管理员</c:if>
                                                </td>
                                                <td>${person.password}</td>
                                                <td>${person.gender}</td>
                                                <td>${person.text}</td>
                                                <td>${person.item}</td>
                                                <td>
                                                    <input type="hidden" value="${person.isDelete}">
                                                    <c:if test="${ person.isDelete == '1'}">有效</c:if>
                                                    <c:if test="${ person.isDelete == '0'}">无效</c:if>
                                                </td>
                                                <td>
                                                    <div class="btn-group">
                                                        <a class="btn btn-xs btn-default update-btn" href="#!"
                                                           title="编辑"
                                                           data-toggle="tooltip"><i class="mdi mdi-pencil"></i></a>
                                                        <a class="btn btn-xs btn-default delete-btn" href="#!"
                                                           title="删除"
                                                           data-toggle="tooltip"><i
                                                                class="mdi mdi-window-close"></i></a>
                                                    </div>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>

                </div>

            </div>

        </main>
        <!--End 页面主要内容-->

        <div class="modal fade" id="exampleModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel">
            <div class="modal-dialog" role="document">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title">添加</h5>
                        <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                        <table class="table" align="center" cellpadding="3"
                               cellspacing="1">
                            <tr>
                                <td>用户ID：</td>
                                <td><input class="form-control a-id" name='sid' type='text' value='自动生成' disabled/>
                                </td>
                            </tr>
                            <tr>
                                <td>账号：</td>
                                <td><input class="form-control a-code" name='opencoursename' type='text' value=''/>
                                </td>
                            </tr>
                            <tr>
                                <td>用户名：</td>
                                <td><input class="form-control a-name" name='courseId' type='text' value=''/></td>
                            </tr>
                            <tr>
                                <td>用户类型：</td>
                                <td>
                                    <select class="form-control a-type" name="courseId" id="courseId">
                                        <option value="1">学生</option>
                                        <option value="2">教师</option>
                                        <c:if test="${ sessionScope.type != 2}">
                                            <option value="3">管理员</option>
                                        </c:if>
                                    </select>
                                </td>
                            </tr>
                            <tr>
                                <td>密码：</td>
                                <td><input class="form-control a-password" name='courseId' type='password' value=''/>
                                </td>
                            </tr>
                            <tr>
                                <td>性别：</td>
                                <td>
                                    <select class="form-control a-gender" name="courseName" id="courseName">
                                        <option value="男">男</option>
                                        <option value="女">女</option>
                                    </select>
                                </td>
                            </tr>
                            <tr>
                                <td>简介：</td>
                                <td><input class="form-control a-text" name='coursetype' type='text' value=''/></td>
                            </tr>
                            <tr>
                                <td>所属部门：</td>
                                <td><input class="form-control a-item" name='teacherName' type='text'/></td>
                            </tr>
                            <tr>
                                <td>是否有效：</td>
                                <td>
                                    <select class="form-control a-is-delete" name="className" id="className">
                                        <option value="1">有效</option>
                                        <option value="0">无效</option>
                                    </select>
                                </td>
                            </tr>
                        </table>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-dismiss="modal">关闭</button>
                        <button type="button" class="btn btn-primary add">提交</button>
                    </div>
                </div>
            </div>
        </div>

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
                                <td>用户ID：</td>
                                <td><input class="form-control id" name='sid' type='text' value='' disabled/>
                                </td>
                            </tr>
                            <tr>
                                <td>账号：</td>
                                <td><input class="form-control code" name='opencoursename' type='text' value=''/>
                                </td>
                            </tr>
                            <tr>
                                <td>用户名：</td>
                                <td><input class="form-control name" name='courseId' type='text' value=''/></td>
                            </tr>
                            <tr>
                                <td>用户类型：</td>
                                <td>
                                    <select class="form-control type" name="courseId" disabled>
                                        <option value="1">学生</option>
                                        <option value="2">教师</option>
                                        <option value="3">管理员</option>
                                    </select>
                                </td>
                            </tr>
                            <tr>
                                <td>密码：</td>
                                <td><input class="form-control password" name='courseId' type='password' value=''/></td>
                            </tr>
                            <tr>
                                <td>性别：</td>
                                <td>
                                    <select class="form-control gender" name="className">
                                        <option value="男">男</option>
                                        <option value="女">女</option>
                                    </select>
                                    <%--                                    <input class="form-control gender" name='courseName' type='text' value=''/>--%>
                                </td>
                            </tr>
                            <tr>
                                <td>简介：</td>
                                <td><input class="form-control text" name='coursetype' type='text' value=''/></td>
                            </tr>
                            <tr>
                                <td>所属部门：</td>
                                <td><input class="form-control item" name='teacherName' type='text'/></td>
                            </tr>
                            <tr>
                                <td>是否有效：</td>
                                <td>
                                    <select class="form-control is-delete" name="className">
                                        <option value="1">有效</option>
                                        <option value="0">无效</option>
                                    </select>
                                </td>
                            </tr>
                        </table>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-dismiss="modal">关闭</button>
                        <button type="button" id="update" class="btn btn-primary">修改</button>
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

        $("#add-btn").click(function () {
            $('#exampleModal').modal('show')
        });

        $('.add').click(function () {
            var code = $('.a-code').val()
            var name = $('.a-name').val()
            var type = $('.a-type').val()
            var password = $('.a-password').val()
            var isDelete = $('.a-is-delete').val()
            var gender = $('.a-gender').val()
            var text = $('.a-text').val()
            var item = $('.a-item').val()
            $.ajax({
                url: "/user/add?code=" + code + "&name=" + name + "&type=" + type + "&password=" + password + "&isDelete=" + isDelete + "&gender=" + gender + "&text=" + text + "&item=" + item,
                type: 'get',
                success: function (res) {
                    if (res.code == '200') {
                        location.href = '/user/list'
                    }
                    alert(res.msg)
                },
                error: function (e) {
                    alert('系统异常！')
                    console.log(e)
                }
            })
        })

        $(".delete-btn").click(function () {
            var sid = $(this).parents('tr').find('td:eq(0)').text()
            var type = $(this).parents('tr').find('td:eq(3)').text()
            var flag = confirm("确认删除？");
            if (flag) {
                $.ajax({
                    url: "/user/delete?sid=" + sid + '&type=' + type,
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
            }
        });

        $('.update-btn').click(function () {
            var sid = $(this).parents('tr').find('td:eq(0)').text()
            var code = $(this).parents('tr').find('td:eq(1)').text()
            var name = $(this).parents('tr').find('td:eq(2)').text()
            var type = $(this).parents('tr').find('td:eq(3)').find('input').val()
            var password = $(this).parents('tr').find('td:eq(4)').text()
            var isDelete = $(this).parents('tr').find('td:eq(8)').find('input').val()
            var gender = $(this).parents('tr').find('td:eq(5)').text()
            var text = $(this).parents('tr').find('td:eq(6)').text()
            var item = $(this).parents('tr').find('td:eq(7)').text()

            $('.id').val(sid)
            $('.code').val(code)
            $('.name').val(name)
            $('.type').val(type)
            $('.password').val(password)
            $('.is-delete').val(isDelete)
            $('.gender').val(gender)
            $('.text').val(text)
            $('.item').val(item)

            $('#modModal').modal('show')
        })

        $('#update').click(function () {

            var sid = $('.id').val()
            var code = $('.code').val()
            var name = $('.name').val()
            var type = $('.type').val()
            var password = $('.password').val()
            var isDelete = $('.is-delete').val()
            var gender = $('.gender').val()
            var text = $('.text').val()
            var item = $('.item').val()

            $.ajax({
                url:"/user/update?sid=" + sid + "&code=" + code + "&name=" + name + "&type=" + type + "&password=" + password + "&isDelete=" + isDelete + "&gender=" + gender + "&text=" + text + "&item=" + item,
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
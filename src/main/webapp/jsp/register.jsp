<%@ page language="java" import="java.util.*" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%
    String path = request.getContextPath();
    String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + path + "/";
%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
    <base href="<%=basePath%>">
    <title>用户注册</title>
    <link href="https://cdn.bootcdn.net/ajax/libs/twitter-bootstrap/4.6.0/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" type="text/css" href="/static/css/xueshengadd.css"/>
    <script src="/static/js/jquery-3.2.1.min.js"></script>
    <script src="/static/js/distpicker.js"></script>
    <script>
        $(document).ready(function () {

            $('.add').click(function () {
                var code = $('#code').val()
                var name = $('#name').val()
                var type = $('#type').val()
                var password = $('#password').val()
                var isDelete = $('#is-delete').val()
                var gender = $('#gender').val()
                var text = $('#text').val()
                var item = $('#item').val()
                $.ajax({
                    url: "/user/add?code=" + code + "&name=" + name + "&type=" + type + "&password=" + password + "&isDelete=" + isDelete + "&gender=" + gender + "&text=" + text + "&item=" + item,
                    type: 'get',
                    success: function (res) {
                        if (res.code == '200') {
                            alert("注册成功")
                            location.href = '/login.html'
                        } else {
                            alert("注册失败")
                        }
                    },
                    error: function (e) {
                        alert('系统异常！')
                        console.log(e)
                    }
                })
            })
        });
    </script>
    <link rel="stylesheet" type="text/css" href="/static/css/xueshengadd.css"/>
    <style type="text/css">
        ul {
            list-style-type: none;
            margin: 0;
            padding: 0;
        }

        li {
            display: inline;
        }

        .register-form {
            width: 60vw;
            margin: 0 auto;
        }

        .register-title {
            font-size: 1.2em;
            font-weight: 600;
            text-align: center;
            margin: 20px;
        }

    </style>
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

<h2 class="register-title">用户注册</h2>
<div class="register-form">
    <form>
        <table class="table">
            <tr>
                <td>账号：</td>
                <td><input class="form-control" id="code" name='code' type='text' value=''/></td>
            </tr>
            <tr>
                <td>姓名</td>
                <td><input class="form-control" id="name" name='name' type='text' value=''/></td>
            </tr>
            <tr>
                <td>性别</td>
                <td><select class="form-control" name="gender" id="gender">
                    <option>男</option>
                    <option>女</option>
                </select></td>
            </tr>
            <tr>
                <td>用户类型：</td>
                <td><select class="form-control" name="type" id="type">
                    <option value="1">学生</option>
                    <option value="2">教师</option>
<%--                    <option>管理员</option>--%>
                </select></td>
            </tr>
            <tr>
                <td>密码</td>
                <td><input class="form-control" name='password' id="password" type='password'/></td>
            </tr>
            <tr>
                <td>个人简介</td>
                <td><input class="form-control" name='text' id="text" type='text'/></td>
            </tr>
            <tr>
                <td>所属部门</td>
                <td><input class="form-control" name="item" id="item" type="item"/></td>
            </tr>
            <tr>
                <td>是否有效</td>
                <td><select class="form-control" id="is-delete" name="isDelete">
                    <option value="1">有效</option>
                    <option value="0">无效</option>
                </select></td>
            </tr>

            <tr>
                <td>&nbsp;</td>
                <td>
                    <input id="commit" type="button" class="btn btn-primary add" value="提交"/>
<%--                    <input class="btn btn-secondary " type="reset" value="重置"/></td>--%>
            </tr>
        </table>
    </form>
</div>

</body>
</html>

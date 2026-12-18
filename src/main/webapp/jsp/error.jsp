<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>出错了！</title>
    <style>
        body {
            background-color: rgb(0, 114, 223);
            color: #fff;
        }

        /*a {*/
        /*    text-decoration: none;*/
        /*}*/

        a:link {
            color: #fff
        }

          /* 未被访问的链接 蓝色 */
        a:visited {
            color: #fff
        }

          /* 已被访问过的链接 蓝色 */
        a:hover {
            color: #fff
        }

          /* 鼠标悬浮在上的链接 蓝色 */
        a:active {
            color: #fff
        }

        /* 鼠标点中激活链接 蓝色 */
        .main {
            width: 80vw;
            height: 80vh;
            position: absolute;
            top: 50%;
            left: 50%;
            transform: translate(-50%, -50%);
        }

        .main h1 {
            font-size: 8em;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
<div class="main">
    <h1>:(</h1>
    <p style="font-size: 3em">网页出现了错误</p>
    <p style="font-size: 2em"><a href="./login.html">点击返回</a></p>

    <p>错误原因: <span>${err}</span></p>

</div>
</body>
</html>
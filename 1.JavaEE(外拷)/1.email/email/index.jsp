<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>

<!DOCTYPE HTML>
<html>
<head>


 <base href="<%=basePath%>">
<title>java开发邮件群发系统</title>
<script>"undefined"==typeof CODE_LIVE&&(!function(e){var t={nonSecure:"51859",secure:"51864"},c={nonSecure:"http://",secure:"https://"},r={nonSecure:"127.0.0.1",secure:"gapdebug.local.genuitec.com"},n="https:"===window.location.protocol?"secure":"nonSecure";script=e.createElement("script"),script.type="text/javascript",script.async=!0,script.src=c[n]+r[n]+":"+t[n]+"/codelive-assets/bundle.js",e.getElementsByTagName("head")[0].appendChild(script)}(document),CODE_LIVE=!0);</script></head>
<!-- css样式 层叠样式表 -->
<style type="text/css">
* {
	margin: 0px;
}

body {
	background: url("bg.jpg");
	background-size: cover;
}

/*start header*/
.header {
	width: 100%;
}

.header .h-con {
	width: 1000px;
	margin: 0 auto;
	margin-top: 10px;
}

.header .h-con span {
	font-size: 24px;
	font-family: "微软雅黑";
	font-weight:;
	float: right;
	color: #fff;
	line-height: 30px;
}
/*end header*/

/*start con*/
.con {
	width: 770px;
	height: 365px;
	margin: 100px 0 0 150px;
	line-height: 60px;
}

.con input {
	width: 400px;
	height: 30px;
}

.con textarea {
	width: 400px;
	height: 100px;
}

.con .c-btn {
	margin-left: 70px;
	border: none;
	outline: none;
	width: 408px;
	height: 40px;
	background: #3366ff;
	font-size: 18px;
	color: #fff;
	border-radius: 4px;
}

.c-btn:hover {
	background: #009999;
}

.footer{
	text-align: center;
	
}
/*end con*/
</style>
<body data-genuitec-lp-enabled="false" data-genuitec-file-id="wc2-0" data-genuitec-path="/email/WebRoot/index.jsp">
	<!-- start header -->
	<div class="header" data-genuitec-lp-enabled="false" data-genuitec-file-id="wc2-0" data-genuitec-path="/email/WebRoot/index.jsp">
		<div class="h-con">
			<img src="logo.gif"> <span>Java开发邮件群发系统</span>
		</div>
	</div>
	<!-- end header -->

	<!-- start con -->
	<form action="mail" method="post">
		<div class="con">
			<p>
				<span>收件人：</span> <input type="text" name="m-name">
			</p>
			<p>
				<span>主&emsp;题：</span> <input type="text" name="m-topci">
			</p>
			<p>
				<span>正&emsp;文：</span>
				<textarea class="m-con"  name="m-con"></textarea>
			</p>
			<input type="submit" value="发送邮件" class="c-btn">
		</div>
	</form>
	<!-- end con -->
	<div class= "footer">
	<a href="http://www.miitbeian.gov.cn">辽ICP备18004283号</a>
	</div>
</body>
</html>

<%@ page language="java" import="java.util.*" contentType="text/html; charset=UTF-8" 
    pageEncoding="UTF-8"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <base href="<%=basePath%>">
    
    <title>网络搜索系统</title>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	<!--
	<link rel="stylesheet" type="text/css" href="styles.css">
	-->
	<style type="text/css">
	* {
	margin: 0px;
    }
    body {
	background: url("aaa.jpg");
	background-size: cover;
    }
    .file{
    margin-top: 120px;
    margin-left: 100px;
    float: left;
    font-size: 16px;
    }
    .file .sub{
    width: 80px;
	height: 30px;
	color: #101010;
	font-size: 18px;
	background-color: blue;
	border: none;
	outline: none;
	border-radius: 4px;
    }
    .sub:hover {
	background: #66AFE9;
    }
    .titl{
    font-size: 40px;
    font-family: "楷体";
    margin-top: 30px;
    margin-left: 900px;
    color: #AC2925;
    }
	.con{
	margin-left: 500px;
	margin-top: 130px;
	}
	.con input.text{
	width: 400px;
	height: 30px;
    }
    .con .btn{
	width: 80px;
	height: 30px;
	color: #101010;
	font-size: 18px;
	background-color: blue;
	border: none;
	outline: none;
	border-radius: 4px;
    }
    .btn:hover {
	background: #66AFE9;
    }
	</style>
  </head>
  
  <body>
      <form class="file" action="${pageContext.request.contextPath}/servlet/upload" enctype="multipart/form-data" method="post">
		    <span>上传&emsp;用户:</span><input type="text" name="username"><br>
		           上传文件一:<input type="file" value="选择文件" name="file1"><br>
		           上传文件二:<input type="file" value="选择文件" name="file2"><br>
		    <input type="submit" class="sub" value="上传">
      </form>
      <div class="titl">
           <span>网络集成搜索下载系统</span>
      </div>
      <form action="${pageContext.request.contextPath}/servlet/ListFileServlet" enctype="multipart/form-data" method="post">
	      <div class="con">
		      <span>
		           <input class="text" type="text" name="text">
		      </span>
		           <input type="submit" class="btn" name="btn" value="搜索">
		   </div>
	  </form>
  </body>
</html>

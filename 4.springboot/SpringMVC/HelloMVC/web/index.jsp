<%--
  Created by IntelliJ IDEA.
  User: lenovo
  Date: 2019/4/22
  Time: 15:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>$Title$</title>
  </head>
  <body>

  <a href="helloworld">helloworld</a><br>

  <a href="/springmvc/testRequestMapping">Test RequestMapping</a>

  <form action="/springmvc/testMethod" method="POST">
      <input type="submit" value="submit">
  </form>

  <a href="/springmvc/testParamsAndHeader?username=王顺顺&age=18">testParamsAndHeader</a><br>

  <a href="springmvc/testRest/1">Test Rest GET</a><br>

  <form action="springmvc/testRest" method="post">
      <input type="submit" value="TestRest POST">
  </form>
  <br>

  <form action="springmvc/testRest/1" method="post">
      <input type="hidden" name="_method" value="DELETE">
      <input type="submit" value="TestRest DELETE">
  </form>
  <br>

  <form action="springmvc/testRest/1" method="post">
      <input type="hidden" name="_method" value="PUT">
      <input type="submit" value="TestRest PUT">
  </form>
  <br>

  <a href="springmvc/testRequestParam?username=王顺顺&age=19">Test Rest GET</a><br>

  <a href="springmvc/testRequestHeader">testRequestHeader</a><br>

  <!-- POJO对象绑定 -->
  fo

  <form action="springmvc/testPojo" method="post">
      username: <input type="text" name="username"/>
      <br>
      password: <input type="password" name="password"/>
      <br>
      email: <input type="text" name="email"/>
      <br>
      age: <input type="text" name="age"/>
      <br>
      province: <input type="text" name="address.province"/>
      <br>
      city: <input type="text" name="address.city"/>
      <br>
      <input type="submit" value="Submit"/>
  </form>
  <br>

  <a href="springmvc/testServletAPI">Test ServletAPI</a><br>

  <a href="springmvc/testModelAndView">Test ModelAndView</a><br>

  <a href="springmvc/testMap">Test Map</a><br>

  <a href="springmvc/testSessionAttributes">Test SessionAttributes</a><br>

  <!--
      模拟修改操作
      1.原始数据：1，Tome，123456，tom@qq.com，12
      2.密码不能被修改
      3.表单回显，模拟操作直接在表单填写对应的属性值
   -->
  <form action="springmvc/testModelAttribute" method="post">
      <input type="hidden" name="id" value="1">

      username: <input type="text" name="username" value="Tom"/>
      <br>
      email: <input type="text" name="email" value="tom@qq.com"/>
      <br>
      age: <input type="text" name="age" value="12"/>
      <br>
      <input type="submit" value="Submit">
  </form>

  <a href="springmvc/testViewAndViewResolver">Test ViewAndViewResolver</a>
  <br>

  <a href="springmvc/testView">Test View</a><br>

  <a href="https://www.baidu.com">Go to Baidu</a><br>

  <a href="/springmvc/testRedirect">Test Redirect</a>

  </body>
</html>

package com.wss.hellomvc;

import com.wss.beans.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
//import org.springframework.web.portlet.ModelAndView;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.Date;
import java.util.Map;

 @SessionAttributes(value = {"user"},types = {String.class})
@RequestMapping("springmvc")
@Controller
public class SpringMVCTest {

    public static final String SUCCESS = "success";

    /*
    * 1、@RequestMapping除了修饰方法，还可以来修饰类
    * 2、
    *   @return
    * */
    @RequestMapping("/testRequestMapping")
    public String testRequestMapping() {
        System.out.println("testRequest");
        return SUCCESS;
    }

    @RequestMapping(value="/testMethod",method = RequestMethod.POST)
    public String testMethod() {
        System.out.println("testMethod");
        return SUCCESS;
    }

    /*
    * 了解：可以使用 params 和 headers 来更加精确的映射请求。params 和 headers 支持简单的表达式
    * */
    @RequestMapping(value="/testParamsAndHeader",params = {"username","age!=10"},headers = {})
    public String testParamsAndHeader() {
        System.out.println("testParamsAndHeader");
        return SUCCESS;
    }

    /*
    * @PathVariable 可以来映射URL中的占位符到目标方法的参数中
    * @param id
    * */
    @RequestMapping("/testPathVariable")
    public String testPathVariable(@PathVariable("id") Integer id) {
        System.out.println("testPathVariable: " + id);
        return SUCCESS;
    }

    /*
    * Rest风格的URL
    * 以CRUD为例：
    * 新增：/order POST
    * 修改：/order/1 PUT
    * 获取：/order/1 GET
    * 删除：/order/1 DELETE
    *
    * 如何发送PUT请求与DELETE请求呢?
    * 1.需要配置HiddenHttpMethodFilter
    * 2.需要发送POST请求
    * 3.需要在发送POST请求时携带一个name="_method"的隐藏域，值为PUT或DELETE
    *
    * 在SpringMVC的目标方法中如何得到id呢？
    * 使用@PathVariable注解
    * */
    @RequestMapping(value = "/testRest/{id}",method = RequestMethod.GET)
    public String testRest(@PathVariable Integer id) {
        System.out.println("testRest GET: " + id);
        return SUCCESS;
    }

    @RequestMapping(value = "/testRest",method = RequestMethod.POST)
    public String testRest() {
        System.out.println("testRest POST");
        return SUCCESS;
    }

    @RequestMapping(value = "/testRest/{id}",method = RequestMethod.DELETE)
    public String testRestDelete(@PathVariable Integer id) {
        System.out.println("testRest DELETE: " + id);
        return SUCCESS;
    }

    @RequestMapping(value = "/testRest/{id}",method = RequestMethod.PUT)
    public String testRestPut(@PathVariable Integer id) {
        System.out.println("testRest PUT: " + id);
        return SUCCESS;
    }

    /*
    * @RequestParam
    * -value:参值即请求参数的数名
    * -required:是否必须。默认为true，表示请求参数中必须包含对应的参数，若不存在，将抛出异常
    * -defaultValue：请求参数的默认值
    * */
    @RequestMapping(value = "/testRequestParam")
    public String testRequestParam(@RequestParam(value = "username") String username,
                                   // 此处 age 如果是 int 型变量，就必须设置 defaultValue="0"
                                   @RequestParam(value = "age",required = false) Integer age) {
        System.out.println("testRequestParam,uaername: " + username + " age:" + age);
        return SUCCESS;
    }

    /*
    * 映射请求头信息
    * 用法同@RequestParam
    * */
    @RequestMapping(value = "/testRequestHeader")
    public String testRequestHeader(@RequestHeader(value = "User-Agent") String ua) {
        System.out.println("testRequestHeader,User-Agent: " + ua);
        return SUCCESS;
    }

    /*
    * SpringMVC 会按请求参数名和POJO属性名进行自动匹配
    * 自动为该对象填充属性值。支持联机属性
    * 如dept.deptId、dept.address.tel等
    * */
    @RequestMapping(value = "/testPojo",method = RequestMethod.POST)
    public String testPojo(User user) {
        System.out.println("testPojo: " + user);
        return SUCCESS;
    }

    /*
    * 可以使用Servlet原生的API作为目标方法的参数  具体支持一下类型
    * HttpServletRequest
    * HttpServletResponse
    * HttpSession
    * java.security.Principal
    * Local InputStream
    * OutputStream
    * Reader
    * Writer
    * */
    @RequestMapping("/testServletAPI")
    public void testServletAPI(HttpServletRequest request,
                                 HttpServletResponse response,
                                 Writer out) throws IOException {
        System.out.println("testServletAPI, " + request + ", " + response);
        out.write("Hello Spring MVC");
//      return SUCCESS;
    }

    /*
    * 目标方法的返回值可以是 ModelAndView 类型。
    * 其中可以包含视图和模型信息
    * Spring MVC 会把 ModelAndView 的 model 中数据放入到 request 域对象中
    * */
    @RequestMapping("/testModelAndView")
    public ModelAndView testModelAndView() {
        String viewName = SUCCESS;
        ModelAndView modelAndView = new ModelAndView(viewName);

        // 添加模型数据到 ModelAndView 中.
        modelAndView.addObject("time",new Date());

        return modelAndView;
    }

    /*
    * 目标方法可以添加 Map 类型(实际上也可以是 Model 类型或ModelMap类型)
    * */
    @RequestMapping("/testMap")
    public String testMap(Map<String,Object> map) {
        map.put("names", Arrays.asList("Tom","Jerry","Mike"));
        return SUCCESS;
    }

    /*
    * @SessionAttributes除了可以通过属性名指定需要放到会话中的属性外（实际上使用的是 value 属性值），
    *                   还可以通过模型属性的对象类型指定哪些模型属性需要放到会话中（实际上使用的是 types 属性值）
    * 注意：该注解只能使用在类的上面，为不能修饰方法
    * */
    @RequestMapping("/testSessionAttributes")
    public String testSessionAttributes(Map<String,Object> map) {
        User user = new User("Tom","123456","tom@qq.com",15);
        map.put("user",user);
        map.put("school","xztywss");
        return SUCCESS;
    }

    /*
    * 1.有 @ModelAttribute 标记的方法会在每个目标方法被调用之前被 SpringMVC 调用！
    * 2.@ModelAttribute 注解也可以来修饰目标方法 POJO 类型的入参，其 value属性值有如下的作用：
    *   1).SpringMVC会使用 value 属性值在 implicitModel 中查找对应的对象，若存在则会直接传入到目标方法的入参中
    *   2).SpringMVC 会以 value 为 key ，POJO类型的对象为 value；存入到 request 中
    * */
    @ModelAttribute
    public void getUser(@RequestParam(value = "id",required = false) Integer id,
                        Map<String,Object> map) {
        System.out.println("ModelAttribute Method!");
        if(id != null) {
            //模拟从数据库中获取对象
            User user = new User(1,"Tom","123456","tom@qq.com",12);
            System.out.println("从数据库中获取一个对象： " + user);

            map.put("asdf",user);
        }
    }

    /*
    * 运行流程：
    * 1.执行 @ModelAttribute 注释修饰的方法：从数据库中取出对象，把对象放入 Map 中。键为：user
    * 2.SpringMVC 从 Map 中取出 User 对象，并把表单的请求参数赋给 User 对象的对应属性。
    * 3.SpringMVC 把上述对象传入目标方法的参数
    *
    * 注意：在 @ModelAttribute 修饰的方法中，放入到 Map 时的键需要和目标方法入参类型的第一个字母小写的字符串一致
    * */

    @RequestMapping(value = "/testModelAttribute")
    public String testModelAttribute(@ModelAttribute("asdf")User user) {
        System.out.println("修改： " + user);
        return SUCCESS;
    }

    @RequestMapping("/testViewAndViewResolver")
    public String testViewAndViewResolver() {

        System.out.println("testViewAndViewResolver");
        return SUCCESS;

    }

    @RequestMapping("/testView")
    public String testView() {
        System.out.println("Test View");
        return "helloView";
    }

    @RequestMapping("/testRedirect")
    public String testRedirect() {
        System.out.println("testRedirect");
        return "redirect:/index.jsp";
    }

}

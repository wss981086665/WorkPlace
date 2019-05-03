(function () {
  //需要向外界暴露的插件对象
  const MyPlugin = {}

  //插件对象必须有一个install()
  MyPlugin.install = function (Vue, options) {
    Vue.myGlobalMethod = function () {
      //逻辑
      console.log('Vue函数对象的方法myGlobalMethod()')
    }

    //2.添加全局资源
    Vue.directive('my-directive', function (el, binding) {
      el.textContent = binding.value.toUpperCase()
    })

    //4.添加实例方法
    Vue.prototype.$myMethod = function () {
      console.log('Vue的实例方法$myMethod()')
    }
  }
  //向外暴露
  window.MyPlugin = MyPlugin
})()
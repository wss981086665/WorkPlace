//封装一个document.getElementById()的方法
function byId(id){
    return typeof(id) === "string"?document.getElementById(id):id;
}

var index = 0,
    timer = null;
    pics = byId("banner").getElementsByTagName("div");
    dots = byId("dots").getElementsByTagName("span");
    len = pics.length;

function slideImg(){
    var main = byId("main");

    //滑过清除定时器，离开继续
    main.onmouseover = function(){
        if(timer) clearInterval(timer);
    }

    main.onmouseout = function(){
        timer = setInterval(function(){
            index++;
            if(index >= len){
                index=0;
            }
            //切换图片
            changeImg();
        },3000);
    }
    //自动在main上触发鼠标离开的事件
    main.onmouseout();

    //遍历所有点击，且绑定单机事件，点击圆点切换图片
    for(var d=0; d<len; d++){
        //给所有span添加一个id的属性，值为id，作为当前span的索引
        dots[d].id = d;

        dots[d].onclick = function() {
            index = this.id;
            this.className = "active";

            //调用changeImg，实现图片切换
            changeImg();
            // alert(d);  //此d为最终的d值
        }
    }
}

function changeImg(){
    //遍历banner下所有的div及dots下所有的span，将其隐藏，将span类清除
    for(var i=0; i<len; i++){
        pics[i].style.display = 'none';
        dots[i].className = "";
    }
    
    //根据index索引找到当前div和当前span，将其显示出来
    pics[index].style.display = 'block';
    dots[index].className = "active";
}

slideImg();
function byId(id){
    return typeof(id) === "string"?document.getElementById(id):id;
}

var index = 0,
    index2 = 2,index3 = 0,index4 = 2,
    timer = null;timer2 = null;timer3 = null;timer4 = null;
    pics = byId("banner").getElementsByTagName("div");
    dots = byId("dots").getElementsByTagName("span");
    light1 = byId("light1").getElementsByTagName("a");
    light2 = byId("light2").getElementsByTagName("a");
    light3 = byId("light3").getElementsByTagName("a");
    len = pics.length;
    len2 = light1.length;len3 = light2.length;len4 = light3.length;
function slideImg(){
    // console.log(screen.availWidth);
    var main = byId("main");
    main.onmouseover = function () {
        if(timer) clearInterval(timer);
    }
    main.onmouseout = function () {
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
    for(var i=0; i<len; i++){
        pics[i].style.display = 'none';
        dots[i].className = "";
    }
    pics[index].style.display = 'block';
    dots[index].className = "active";
}
slideImg();

function setLight() {
   var light1 = byId("light1"),light2 = byId("light2"),light3 = byId("light3");
   light1.mousup = function () {if(timer2) clearInterval(timer2);}
   light2.mousup = function () {if(timer3) clearInterval(timer3);}
   light3.mousup = function () {if(timer4) clearInterval(timer4);}
   light1.mousedown = function () {timer2 = setInterval(function(){index2++;
        if(index2 >= len2-3){index2=2;}changeLight1();},30);}
   light2.mousedown = function () {timer3 = setInterval(function(){index3--;
        if(index3 <2){index3=len2-3;}changeLight2();},30);}
   light3.mousedown = function () {timer4 = setInterval(function(){index4++;
        if(index4 >= len4-3){index4=2;}changeLight3();},30);}
   light1.mousedown();light2.mousedown();light3.mousedown();
}
function changeLight1(){
    for(var e=0; e<len2; e++){
        light1[e].className = "";
    }
    light1[index2-2].className = "active2";
    light1[index2-1].className = "active2";
    light1[index2].className = "active2";
    light1[index2+1].className = "active2";
    light1[index2+2].className = "active2";
}
function changeLight2(){
    for(var e=0; e<len3; e++){
        light2[e].className = "";
    }
    light2[index3-2].className = "active3";
    light2[index3-1].className = "active3";
    light2[index3].className = "active3";
    light2[index3+1].className = "active3";
    light2[index3+2].className = "active3";
}
function changeLight3(){
    for(var e=0; e<len4; e++){
        light3[e].className = "";
    }
    light3[index4-2].className = "active4";
    light3[index4-1].className = "active4";
    light3[index4].className = "active4";
    light3[index4+1].className = "active4";
    light3[index4+2].className = "active4";
}
setLight();

$(function () {
    var i = 1;
    $(".button").mouseenter(function(){$(".tooltip").animate({top:50, opacity:1},600)})
    $(".button").mouseout(function(){;$(".tooltip").animate({top:0, opacity:0},600)})

    $(".button").click(function(){$("#content").slideToggle(1000);})
    $(".friend-button").click(function(){$("#content-friend").slideToggle(1000);})
    // $(".text-button").click(function(){$("#text1").slideToggle(1000);$("#text2s").slideToggle(1000);})
    $(".text-button1").click(function(){
        if(i==1){
            alert("当前已是第一页");
        }else{
            $("#text1").slideDown(1000);$("#text2s").css("display","none");
            i = 1;
        }
    })
    $(".text-button2").click(function(){
        if(i==2){
            alert("当前已是最后一页");
        }else{
            $("#text1").css("display","none");$("#text2s").slideDown(1000);
            i= 2;
        }
    })

    $("li").mousedown(function () {$(this).css("background-color","rgba(150,100,0,1)");})
    $("li").mouseup(function () {$(this).css("background-color","rgba(150,100,0,0.4)");})
    $("li").mouseenter(function () {$(this).css("background-color","rgba(150,100,0,0.8)");})
    $("li").mouseleave(function () {$(this).css("background-color","rgba(150,100,0,0.4)");})
})


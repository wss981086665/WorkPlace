package com.wss.akka3;

import akka.actor.OneForOneStrategy;
import akka.actor.Props;
import akka.actor.SupervisorStrategy;
import akka.actor.SupervisorStrategy.Directive;
import akka.actor.UntypedActor;
import akka.japi.Function;
import scala.concurrent.duration.Duration;

import java.util.concurrent.TimeUnit;

public class Supervisor extends UntypedActor {

    // 定义一个 OneForOneStrategy 策略的监督
    // 在这个监督策略中，运行Actor遇到错误后，在一分钟内进行三次尝试。如果超过这个频率，就会直接杀死Actor
    private static SupervisorStrategy strategy = new OneForOneStrategy(3, Duration.create(1, TimeUnit.MINUTES),
            new Function<Throwable, Directive>() {
                // 根据遇到的不同的异常进行不同的处理
                @Override
                public Directive apply(Throwable t) {
                    if(t instanceof ArithmeticException) {
                        System.out.println("meet ArithmeticException, just resume");
                        return SupervisorStrategy.resume();
                    } else if (t instanceof NullPointerException){
                        System.out.println("meet NullPointerException, restart");
                        return SupervisorStrategy.restart();
                    } else if(t instanceof IllegalArgumentException) {
                        return SupervisorStrategy.stop();
                    } else {
                        // 其他异常，向上抛出，由顶层 Actor 处理
                        return SupervisorStrategy.escalate();
                    }
                }
            });

    // 覆盖父类的 supervisorStrategy() 方法，设置使用自己的监督策略
    @Override
    public SupervisorStrategy supervisorStrategy() {
        return strategy;
    }

    @Override
    public void onReceive(Object o) throws Exception {
        if(o instanceof Props) {
            // 新建一个子 restartActor 的子Actor, 这个子 Actor 就由当前的Supervisor进行监督啦
            getContext().actorOf((Props) o, "restartActor");
        } else {
            unhandled(o);
        }
    }

}


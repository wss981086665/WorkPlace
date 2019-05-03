package com.wss.akka3;

import akka.actor.ActorRef;
import akka.actor.ActorSelection;
import akka.actor.ActorSystem;
import akka.actor.Props;
import com.typesafe.config.ConfigFactory;

/*
*  监督策略实例
* */

public class StrategyDemo {

    public static void customStrategy(ActorSystem system) {
        // 创建顶级 Actor ——Supervisor
        ActorRef a = system.actorOf(Props.create(Supervisor.class), "Supervisor");
        // 向 Supervisor 发送一条 Props对象
        a.tell(Props.create(RestartActor.class), ActorRef.noSender());

        // 选择 Actor，可以使用通配符功能。此处选中 RestartActor 实例
        ActorSelection sel = system.actorSelection("akka://lifecycle/user/Supervisor/restartActor");

        // 进行批量消息发送
        for(int i=0; i<100; i++){
            sel.tell(RestartActor.Msg.RESTART, ActorRef.noSender());
        }
    }

    public static void main(String[] args) {
        // 创建全局 ActorSystem
        ActorSystem system = ActorSystem.create("lifecycle", ConfigFactory.load("lifecycle.conf"));
        customStrategy(system);
    }

}

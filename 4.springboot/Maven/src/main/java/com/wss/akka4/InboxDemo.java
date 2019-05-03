package com.wss.akka4;

import akka.actor.*;
import com.typesafe.config.ConfigFactory;
import scala.concurrent.duration.Duration;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

// 消息收件箱实例
// Inbox : 邮箱
public class InboxDemo {

    public static void main(String[] args) throws TimeoutException {
        ActorSystem system = ActorSystem.create("inboxdemo", ConfigFactory.load("samplehello.conf"));
        ActorRef worker = system.actorOf(Props.create(MyWorker.class),"worker");

        // 根据 ActorSystem 构造一个与之绑定的邮箱 Inbox
        final Inbox inbox = Inbox.create(system);
        // 使用邮箱监视 MyWorker
        inbox.watch(worker);
        inbox.send(worker, MyWorker.Msg.WORKING);
        inbox.send(worker, MyWorker.Msg.DONE);
        inbox.send(worker, MyWorker.Msg.CLOSE);

        while(true) {
            Object msg = inbox.receive(Duration.create(1, TimeUnit.SECONDS));
            if(msg == MyWorker.Msg.CLOSE) {
                System.out.println("My worker is Closing");
            } else if (msg instanceof Terminated) {
                System.out.println("My worker is dead");
                // 将系统关闭
                system.shutdown();
                break;
            } else {
                System.out.println(msg);
            }
        }

    }

}

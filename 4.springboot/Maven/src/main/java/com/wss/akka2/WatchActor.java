package com.wss.akka2;

/*
* 为 MyWorker 指定的监视者
* 一旦 MyWorker 因为意外停止工作，监视着就会收到通知
*/

import akka.actor.ActorRef;
import akka.actor.Terminated;
import akka.actor.UntypedActor;
import akka.event.Logging;
import akka.event.LoggingAdapter;

public class WatchActor extends UntypedActor{

    private final LoggingAdapter log = Logging.getLogger(getContext().system(), this);

    public WatchActor(ActorRef ref) {
        getContext().watch(ref);
    }

    @Override
    public void onReceive(Object msg) {
        if(msg instanceof Terminated) {
            System.out.println(String.format("%s has terminated,shutting down system",((Terminated) msg).getActor().path()));
            getContext().system().shutdown();
        } else {
            unhandled(msg);
        }
    }

}

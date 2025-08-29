package com.revature.scala.promises

import akka.actor.{Actor, ActorSystem, Props, ActorRef}

class MyActor extends Actor {
  def receive : Receive = {
    case msg : String => println(s"Received: $msg")
  }
}

object Main {
  def main(args:Array[String]): Unit = {
    //create the actor system
    val system = ActorSystem("MySystem") // create a container for actors, managing the lifecycle and resources

    //create the actor
    val actor : ActorRef = system.actorOf(Props[MyActor](), "MyActor")// instance of
    actor ! "Hello, Akka!"

    Thread.sleep(1000)

    system.terminate()
  }
}

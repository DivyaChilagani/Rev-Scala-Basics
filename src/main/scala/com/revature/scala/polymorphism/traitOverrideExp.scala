package com.revature.scala.polymorphism

trait Greeter {
  def greet():Unit = println("Hello!")
}

class FriendlyGreeter extends Greeter {
  override def greet(): Unit = println("Hey, Friend!")
}

object traitOverrideExp extends App {
  val x = new FriendlyGreeter()
  x.greet()
}

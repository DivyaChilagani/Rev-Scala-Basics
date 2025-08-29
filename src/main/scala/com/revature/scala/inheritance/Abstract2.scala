package com.revature.scala.inheritance

abstract class Declare {
  def print():Unit
}

class Implement extends Declare {
  override def print(): Unit = println("Hello")
}

object Abstract2 extends App {
  val ob = new Implement()
  ob.print()
  val ob1 = new Declare {
    override def print(): Unit = println("Hey")
  }
  ob1.print()
}

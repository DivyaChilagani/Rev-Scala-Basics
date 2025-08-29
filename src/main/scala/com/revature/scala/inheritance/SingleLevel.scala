package com.revature.scala.inheritance

class Hello {
  def greet():Unit = println("Hello!")
}

class Hey extends Hello {
  override def greet(): Unit = println("Hey!")
}

object SingleLevel extends App {
  val ob1 = new Hello()
  ob1.greet() //Hello
  val ob2 = new Hey()
  ob2.greet() //Hey
}

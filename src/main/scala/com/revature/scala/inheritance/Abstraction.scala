package com.revature.scala.inheritance

abstract class Shape {
  def area():Double
}

class Circle(val radius:Double) extends Shape {
  def area(): Double = Math.PI * radius * radius
}

object Abstraction extends App{
  val ob = new Circle(2.3)
  println(ob.area())
}

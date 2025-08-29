package com.revature.scala.polymorphism

class Calc {
  def add(a:Int, b:Int):Unit = {
    println(a + b)
  }

  def add(a:Double, b:Double, c:Int):Unit = {
    println(a + b + c)
  }
}

object Overloading extends App {
  val ob = new Calc()
  ob.add(1.5, 2.45, 3)
  ob.add(5, 10)
}

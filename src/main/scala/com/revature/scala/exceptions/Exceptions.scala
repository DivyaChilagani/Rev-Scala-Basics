package com.revature.scala.exceptions

class Cal {
  def divide(x:Int, y:Int): Unit = {
    try {
      println(x/y)
    } catch {
      case e: ArithmeticException => 
        println("Cannot divide BY ZERO")
    } finally {
      println("division attempted")
    }
  }
}

object Exceptions extends App {
  val ob = new Cal()
  ob.divide(5, 0)
  ob.divide(10, 2)
}

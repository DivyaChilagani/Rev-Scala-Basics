package com.revature.scala.exceptions

def divide(x : Int, y : Int): Either[String, Int] = {
  if (y == 0) Left("Cannot DIVIDE BY ZERO")
  else Right(x / y)
}

object Exception1 extends App {
  divide(10, 0) match {
    case Right(result) => println(s"Result: $result")
    case Left(error) => println(s"Error: $error")
  }
}

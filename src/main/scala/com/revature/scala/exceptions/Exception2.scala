package com.revature.scala.exceptions
import scala.util.{Try, Success, Failure}

def parseInt(str : String): Try[Int] = Try(str.toInt)

object Exception2 extends App {
  parseInt("123") match {
    case Success(value) => println(s"Parse: $value")
    case Failure(exception) => println(s"Failed: ${exception.getMessage}")
  }
}

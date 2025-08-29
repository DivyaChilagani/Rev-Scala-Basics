package com.revature.scala.exceptions

class MyCustomException(message:String) extends Exception(message)

def validateAge(age:Int):Unit = {
  if (age <= 18) {
    throw new MyCustomException("Age must be more than 18")
  } else {
    println("Valid Age")
  }
}

object CustomException extends App{
  try {
    validateAge(19)
  }catch {
    case e:MyCustomException => println(s"CustomException: ${e.getMessage}")
  }
}

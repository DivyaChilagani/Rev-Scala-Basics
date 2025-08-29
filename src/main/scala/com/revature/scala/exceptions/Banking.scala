package com.revature.scala.exceptions

class InSufficientBalance(message:String) extends Exception(message)

def checkbalance(balnc:Int):Unit = {
  if (balnc < 1000) {
    InSufficientBalance("Balance should be more than Rs. 1000")
  } else {
    println(s"Balance: $balnc")
  }
}

object Banking extends App {
  try {
    checkbalance(100)
  } catch {
    case e:InSufficientBalance => println(s"InsufficientBalance: ${e.getMessage}")
  }
}

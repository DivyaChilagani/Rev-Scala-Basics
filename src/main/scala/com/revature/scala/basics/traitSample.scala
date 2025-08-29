package com.revature.scala.basics

import java.util.logging.Logger

class Logger {
  def log(message: String):Unit = {
    println(s"LOG: $message")
  }

}
class Service extends Logger {
  def serve():Unit = {
    log("Service is Running...")
  }
}
object traitSample extends App {
  val s = new Service()
  s.serve()
}

package com.revature.scala.exceptions

def findUser(id:Int): Option[String] = {
  if (id == 1) Some("Sindhu")
  if (id == 2) Some("Divya") else None
}

object Exceptional extends App {
  val user = findUser(2).getOrElse("User not found")
  println(user)
}

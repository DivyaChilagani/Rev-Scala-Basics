package com.revature.scala.basics

class Person {
  var name = "Divya"
  var age = 22
  def show(): Unit = {
    println(s"Hi my name is $name and my age is $age")
  }
}

class Person1 {
  def show(name:String, age:Int):Unit = {
    println(s"Hi my name is $name and my age is $age")
  }
}

object PrintDetails extends App {
  val p = new Person()
  println(p.name)
  println(p.age)
  p.show()

  val p1 = new Person1()
  p1.show("Sindhu", 22)
}

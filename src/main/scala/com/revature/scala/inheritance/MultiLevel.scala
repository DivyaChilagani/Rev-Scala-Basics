package com.revature.scala.inheritance

class Animal {
  def eat():Unit = println("Animal Eats")
}

class Dog extends Animal {
  def bark(): Unit = println("Dog barks")
}

class Puppy extends Dog {
  def weep():Unit = println("Puppy weeps")
}

object MultiLevel extends App {
  val ob1 = new Puppy()
  ob1.weep()
  ob1.bark()
  ob1.eat()
}

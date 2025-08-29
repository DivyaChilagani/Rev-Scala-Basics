package com.revature.scala.basics

trait Printable {
  def print():Unit = println("Printing...")
}

trait Scannable {
  def scan():Unit = println("Scanning...")
}

class MultiFunctionPrinter extends Printable with Scannable

object mixinExample extends App {
  val mfp = new MultiFunctionPrinter()
  mfp.print()
  mfp.scan()
}

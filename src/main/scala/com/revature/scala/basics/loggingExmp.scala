package com.revature.scala.basics

import java.util.logging.{Level, Logger}

class Service1 {
  private val logger = Logger.getLogger(classOf[Service].getName)

  def serve():Unit = {
    logger.info("Service is running...")
  }
}

object TraitSample2 extends App {
  val s1 = new Service()
  s1.serve()
}

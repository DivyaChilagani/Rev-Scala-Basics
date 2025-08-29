package com.revature.scala.promises

import scala.concurrent.{Await, Future, Promise}
import scala.concurrent.ExecutionContext.Implicits.global
import scala.util.{Failure, Success}
import scala.concurrent.duration.DurationInt

object MainPromise {
  def main(args:Array[String]) : Unit = {
      val promise = Promise[Int]()
      val future = promise.future

      Future {
        Thread.sleep(1000)
        promise.success(99)
      }

      val result = Await.result(future, 2.seconds)
      println(s"Promise delivered: $result")
    }


}

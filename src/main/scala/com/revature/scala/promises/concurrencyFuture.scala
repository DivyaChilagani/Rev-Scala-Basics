package com.revature.scala.promises

import scala.concurrent.Future
import scala.concurrent.ExecutionContext.Implicits.global
import scala.util.{Success, Failure}
import scala.concurrent.Await
import scala.concurrent.duration.DurationInt

object concurrencyFuture extends App {

  val f = Future {
    Thread.sleep(3000)
    45
  }

  f.onComplete {
    case Success(value) => println(s"Got the result: $value")
    case Failure(exception) => println(s"Error occurred: ${exception.getMessage}")
  }

  Await.result(f, 5.seconds)

}

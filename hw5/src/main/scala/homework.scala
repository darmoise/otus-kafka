package akka_akka_streams.homework

import akka.actor.ActorSystem
import akka.stream.{ActorMaterializer, ClosedShape}
import akka.stream.scaladsl.{Broadcast, Flow, GraphDSL, RunnableGraph, Sink, Source, ZipWith}


object homeworktemplate {
  implicit val system = ActorSystem("fusion")
  implicit val materializer = ActorMaterializer()

  val source = Source(1 to 5)

  val graph = GraphDSL.create() { implicit builder =>
    import GraphDSL.Implicits._

    val broadcast = builder.add(Broadcast[Int](3))

    val zip = builder.add(ZipWith[Int, Int, Int, Int] { (a, b, c) => a + b + c })

    source ~> broadcast.in
    broadcast.out(0) ~> Flow[Int].map(_ * 10) ~> zip.in0
    broadcast.out(1) ~> Flow[Int].map(_ * 2)  ~> zip.in1
    broadcast.out(2) ~> Flow[Int].map(_ * 3)  ~> zip.in2

    zip.out ~> Sink.foreach(println)

    ClosedShape
  }

  def main(args: Array[String]) : Unit ={
    RunnableGraph.fromGraph(graph).run()

  }
}
package akka_akka_streams.homework

import akka.actor.ActorSystem
import akka.kafka.ConsumerSettings
import akka.kafka.scaladsl.Consumer
import akka.stream.{ActorMaterializer, ClosedShape}
import akka.stream.scaladsl.{Broadcast, Flow, GraphDSL, RunnableGraph, Sink, Source, ZipWith}
import org.apache.kafka.common.serialization.StringDeserializer


object homeworktemplate {
  implicit val system = ActorSystem("fusion")
  implicit val materializer = ActorMaterializer()

  val kafkaService = "localhost:29092"
  val topic = "data"

  val consumerSettings = ConsumerSettings(system, new StringDeserializer, new StringDeserializer)
    .withBootstrapServers(kafkaService)
    .withGroupId("group1")
    .withProperty("auto.offset.reset", "earliest")

  val source: Source[Int, _] =
    Consumer.plainSource(consumerSettings, akka.kafka.Subscriptions.topics(topic))
      .map(_.value())
      .map(_.toInt)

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
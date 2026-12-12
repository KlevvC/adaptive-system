package edu.adaptive.scalaplugins

import edu.adaptive.api.{Context, Result, Strategy}
import edu.adaptive.domain.{Document, Summary}
import scala.jdk.CollectionConverters.*

/** Resumen preciso: ranking de frases y palabras con TF-IDF. */
class PreciseStrategy extends Strategy[Document, Summary]:

  override def id(): String = "precise"

  override def supports(c: Context): Boolean = c.documentSize() <= 200000L

  override def execute(input: Document): Result[Summary] =
    val text = input.content()
    if text == null || text.isBlank then Result.fail[Summary]("Documento vacio")
    else
      val sentences = text.split("(?<=[.!?])\\s+").map(_.trim).filter(_.nonEmpty).toList
      val tokens = sentences.map(tokenize)
      val n = sentences.size.toDouble
      val df = tokens.flatMap(_.distinct).groupBy(identity).map((w, l) => w -> l.size)
      def idf(w: String): Double = math.log((n + 1) / (df(w) + 1)) + 1
      def score(ts: List[String]): Double =
        if ts.isEmpty then 0.0
        else ts.groupBy(identity).map((w, o) => o.size.toDouble / ts.size * idf(w)).sum
      val top = sentences.zip(tokens).zipWithIndex
        .sortBy { case ((_, ts), _) => -score(ts) }
        .take(2).sortBy(_._2).map(_._1._1)
      val keywords = tokens.flatten.groupBy(identity).toList
        .map((w, o) => w -> o.size * idf(w)).sortBy(-_._2).take(5).map(_._1)
      Result.ok(new Summary(top.mkString(" "), keywords.asJava))

  private def tokenize(s: String): List[String] =
    s.toLowerCase.split("[^\\p{L}]+").toList.filter(_.length > 3)

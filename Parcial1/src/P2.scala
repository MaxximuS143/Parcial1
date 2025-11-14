object P2 {
  def main(args: Array[String]): Unit ={
    def transformarCalificaciones(
       calificaciones: List[Double],
       politica: Double => Double
    ): List[Double] = {
      calificaciones.map(politica)
    }    
    val redondear: Double => Double =
      nota => math.round(nota).toDouble

    val bonificacion: Double => Double =
      nota => nota + 0.5

    val penalizacion: Double => Double =
      nota => if (nota > 9.0) nota - 0.3 else nota

    
    def main(args: Array[String]): Unit = {
      val notas = List(8.3, 9.7, 7.5, 10.0)

      val notasRedondeadas = transformarCalificaciones(notas, redondear)
      val notasBonificadas = transformarCalificaciones(notas, bonificacion)
      val notasPenalizadas = transformarCalificaciones(notas, penalizacion)

      println(s"Original:         $notas")
      println(s"Redondeadas:      $notasRedondeadas")
      println(s"Bonificadas:      $notasBonificadas")
      println(s"Penalizadas:      $notasPenalizadas")
    }
  }
}

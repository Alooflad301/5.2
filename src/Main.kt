import kotlin.math.sqrt
fun main(){
    println("Введите координату x первой точки")
    val x1 = readLine()?.toDoubleOrNull()?: 0.0
    println("Введите координату y первой точки")
    val y1 = readLine()?.toDoubleOrNull()?: 0.0
    println("Введите координату x второй точки")
    val x2 = readLine()?.toDoubleOrNull()?: 0.0
    println("Введите координату x второй точки")
    val y2 = readLine()?.toDoubleOrNull()?: 0.0
    val point1 = Point(x1,y1)
    val point2 = Point(x2,y2)
    val dist = sqrt(((point1.x - point2.x)*(point1.x - point2.x))+((point1.y - point2.y)*(point1.y - point2.y)))
    println("$dist")
}
import java.io.File
import java.io.IOException

interface IO {
    fun read(): String
    fun write(string: String)
}
class Console : IO {
    override fun read(): String {
        println("Введите выражение или  пропишите 'stop' для завершения работы калькулятора:")
        return readLine() ?: ""
    }

    override fun write(string: String) {
        println(string)
        val rez = calc(string)
        println((rez.toLong()).long2())
    }
}
class File : IO {
    val stPath = "D:\\Program\\Project\\clc1\\input"
    val fnPath = "D:\\Program\\Project\\clc1\\output"
    val lines = mutableListOf<String>()

    override fun read(): String {
        val file = File(stPath).readLines()
        for (line in file){
            if (line == "stop") break
            lines.add(line)
        }
        return ""
    }

    override fun write(string: String) {
        for (line in lines){
            val rez: Int = calc(line)
            File(fnPath).appendText("${(rez.toLong()).long2()}\n")
        }
    }
}
fun Long.long2(): String = this.toString(2)

fun calc(stroka1:String) : Int {
    var stroka:List<String> = stroka1.split(" ")
    if (stroka.size != 3){
        println("${stroka1} | Некорректный формат выражений")
        return 0
    }
    val A = stroka[0].toInt()
    val znak:String = stroka[1]
    val B = stroka[2].toInt()
    if (B == 0 && znak == "/") {
        println("${stroka1} | Деление на ноль")
        return 0
    }
    if (znak == "+") return A + B
    else if (znak == "-") return A - B
    else if (znak == "*") return A * B
    else if (znak == "/") return A / B
    return 0
}

fun main() {
    if (File("D:\\Program\\Project\\clc1\\input").exists()) {
        val io = File()
        val input = io.read()
        io.write("")
    }
    else {
        val io = Console()
        while (true) {
            val input = io.read()
            if (input == "stop") break
            val result = "$input"
            io.write(result)
        }
    }
}
main()
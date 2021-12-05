package ass2

import java.io.File

fun main(){

    day1()
//    day2()



}

fun day2() {

}

fun day1() {
// The problem-file
    val content = "D:\\OneDrive\\Informatik\\Semester 5\\KV Kotlin\\homework\\src\\ass2\\input_1.txt".readLinesAsInt()
/*
Star 1
 */

    var prev = Int.MAX_VALUE                                        // holds the prev value
    var idx = 0                                                     // index of array
    var valIdx = 0                                                  // value number in array 0 to 2
    val data = Array(content.size+2) {Array(3) {0} }       // array to sort in values
    var solution = 0                                                // solution

    while( idx < content.size){

        // Array[index][valuePosition] = value
        data[idx][valIdx] = content[idx]
        data[idx+1][valIdx] = content[idx]
        data[idx+2][valIdx] = content[idx]

        when {
            valIdx < 2 -> {
                valIdx++
            }
            else -> {
                valIdx = 0
            }
        }
        idx++
    }

// Count the values that are bigger than the
// previous
    (2 until data.size).forEach { i ->
        val sum = data[i][0] + data[i][1] + data[i][2]
        if(prev == Int.MAX_VALUE){
            println("$sum (N/A - no previous sum)")
        }else if (sum > prev){
            println("$sum (increased)")
            solution++
        }else if (sum < prev){
            println("$sum (decreased)")
        }else {             // sum == prev
            println("$sum (no change)")

        }
        prev = sum
    }
    println("In this example, there are $solution sums that are larger than the previous sum. ")
}

fun String.readContent(): String = File(this).readText()
fun String.readLines(): List<String> = File(this).readLines()
fun String.readLinesAsInt() = this.readLines().map { it.toInt() }
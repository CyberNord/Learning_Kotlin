package assproj

import java.io.File
import kotlin.math.sqrt

// Extension
fun String.readLines(): List<String> = File(this).readLines()

var counter = 0

fun main() {

    // Sudoku's with solutions
    var path = "src\\assproj\\problems\\sudoku1.txt"
    var pathSol = "src\\assproj\\solutions\\sol1.txt"
    sudokuSolver(fill(path), pathSol)

    path = "src\\assproj\\problems\\sudoku2.txt"
    pathSol = "src\\assproj\\solutions\\sol2.txt"
    sudokuSolver(fill(path),pathSol)

    path = "src\\assproj\\problems\\sudoku2.txt"
    sudokuSolver(fill(path),null)

    // a full set of sudoku's
    path = "src\\assproj\\creator\\0.txt"
    val problemSet = fillExtended(path)
    problemSet.forEach { sudokuSolver(it, null) }


}

private fun sudokuSolver(sudokuBoard: Array<IntArray>, pathSol: String ? ){
    val length = sudokuBoard.size
    print(sudokuBoard, length, false)
    if (solver(sudokuBoard, length)) {
        print(sudokuBoard, length, true) // print solution
    } else {
        println("No solution was found")
    }

    val sudokuBoardSol = pathSol?.let { fill(it) }
    if (sudokuBoard.contentDeepEquals(sudokuBoardSol)) {
        println("\nSolution is correct")
    }

    println("This is Sudoku #$counter solved")
    counter++
}

// get initial status of Sudoku
private fun fill(path: String): Array<IntArray> {
    val sudokuProblem = Array(9) { IntArray(9) }
    val content = path.readLines()
    val list = content.map { it.split(" ") }

    for (r in 0..8) {
        for (c in 0..8) {
            sudokuProblem[r][c] = list[r][c].toInt()
        }
    }
    return sudokuProblem
}

private fun fillExtended(path: String): Array<Array<IntArray>> {
    val sudokuProblemSet = Array(1000) {Array(9) { IntArray(9) }}
    val content = path.readLines()
    var counter = 0
    for (a in 0 until 1000) {
        val currChunk = content[a].chunked(1)
        for (r in 0..80) {
            val row = r%9
            val col = r/9
                sudokuProblemSet[a][col][row] = currChunk[r].toInt()
                counter++
        }
    }
    return sudokuProblemSet
}

// print out given array
private fun print(sudokuBoard: Array<IntArray>, n: Int, end: Boolean) {
    if(end) {
        println("\nThe Solution:\n")
    }else{
        println("\nThe Input:\n")
    }
    for (r in 0 until n) {
        for (c in 0 until n) {
            print(sudokuBoard[r][c])
            print(" ")
        }
        print("\n")
        //for printing spaces to form grid
        if ((r + 1) % sqrt(n.toDouble()).toInt() == 0) {
            print("")
        }
    }
}

private fun check(sudokuBoard: Array<IntArray>, row: Int, col: Int, number: Int): Boolean {

    val offset = sqrt(sudokuBoard.size.toDouble()).toInt()
    val boxCol = col - col % offset
    val boxColEnd = boxCol + offset
    val boxRow = row - row % offset
    val boxRowEnd = boxRow + offset

    // check box
    (boxCol until boxColEnd).forEach {
            c -> (boxRow until boxRowEnd).forEach {
            r -> when (number) { sudokuBoard[r][c] -> { return false } }
        }
    }

    // check row
    sudokuBoard.indices.forEach { c -> when (number) {sudokuBoard[row][c] -> { return false } } }

    // check column
    sudokuBoard.indices.forEach { r -> when (number) { sudokuBoard[r][col] -> { return false } } }

    return true
}

private fun solver(sudokuBoard: Array<IntArray>, number: Int): Boolean {
    var row = -1
    var col = -1
    var empty = true

    (0 until number).forEach { r ->
        (0 until number).forEach { c ->
            if (sudokuBoard[r][c] == 0) {
                empty = false
                row = r
                col = c
            }
        }
    }
    if (empty) { return true }


    // Go through every empty field and try next number, then check recursively if it is correct.
    (1..number).forEach {
            k -> when {
                check(sudokuBoard, row, col, k) -> {
                    sudokuBoard[row][col] = k

                if (solver(sudokuBoard, number)) {
                    return true
                } else {
                    sudokuBoard[row][col] = 0
                }
            }
        }
    }
    return false
}









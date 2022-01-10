package assproj

import java.io.File
import kotlin.math.sqrt


// Extension
fun String.readLines(): List<String> = File(this).readLines()


fun main() {

    var path = "D:src\\assproj\\problems\\sudoku1.txt"
    var pathSol = "D:src\\assproj\\solutions\\sol1.txt"
    sudokuSolver(path,pathSol)
    path = "D:src\\assproj\\problems\\sudoku2.txt"
    pathSol = "D:src\\assproj\\solutions\\sol2.txt"
    sudokuSolver(path,pathSol)
    path = "D:src\\assproj\\problems\\sudoku2.txt"
    sudokuSolver(path,null)





}

private fun sudokuSolver(path: String, pathSol: String?){
    val sudokuBoardLoc = fill(path)

    val length = sudokuBoardLoc.size
    print(sudokuBoardLoc, length, false)
    if (solver(sudokuBoardLoc, length)) {
        print(sudokuBoardLoc, length, true) // print solution
    } else {
        println("No solution was found")
    }

    val sudokuBoardSolLoc = pathSol?.let { fill(it) }
    if (sudokuBoardLoc.contentDeepEquals(sudokuBoardSolLoc)) {
        println("\nSolution is correct")
    }
}

// get initial status of Sudoku
private fun fill(path: String): Array<IntArray> {
    val grid = Array(9) { IntArray(9) }
    val content = path.readLines()
    val list = content.map { it.split(" ") }
    var counter = 0

    for (r in 0..8) {
        for (c in 0..8) {
            grid[r][c] = list[r][c].toInt()
            counter++
        }
    }
    return grid
}

// print out given array
private fun print(sudokuBoard: Array<IntArray>, N: Int, end: Boolean) {
    if(end) {
        println("\nThe Solution:\n")
    }else{
        println("\nThe Input:\n")
    }
    for (r in 0 until N) {
        for (c in 0 until N) {
            print(sudokuBoard[r][c])
            print(" ")
        }
        print("\n")
        //for printing spaces to form grid
        if ((r + 1) % sqrt(N.toDouble()).toInt() == 0) {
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









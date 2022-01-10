package assproj

import java.io.File
import kotlin.math.sqrt


// Extension
fun String.readLines(): List<String> = File(this).readLines()


fun main() {
    val grid = fill("D:src\\assproj\\sudoku1.txt")
    val sol = fill("D:src\\assproj\\sol1.txt")
//    val grid = fill("src\\assproj\\sudoku2.txt")
//    val sol = fill("rc\\assproj\\sol2.txt")

    val length = grid.size
    print(grid, length, false)
    if (solver(grid, length)) {
        print(grid, length, true) // print solution
    } else {
        println("No solution was found")
    }

    if(grid.contentDeepEquals(sol)){
        println("\nSolution is correct")
    }
}

// get initial status of Sudoku
private fun fill(path: String): Array<IntArray> {
    val grid = Array(9) { IntArray(9) }
    val content = path.readLines()
    val list = content.map { it.split(" ") }
    var counter = 0

    for (i in 0..8) {
        for (j in 0..8) {
            grid[i][j] = list[i][j].toInt()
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
    for (i in 0 until N) {
        for (j in 0 until N) {
            print(sudokuBoard[i][j])
            print(" ")
        }
        print("\n")
        //for printing spaces to form grid
        if ((i + 1) % sqrt(N.toDouble()).toInt() == 0) {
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
<<<<<<< HEAD
            c -> (boxRow until boxRowEnd).forEach {
            r -> when (number) { sudokuBoard[r][c] -> { return false } }
=======
            i -> (boxRow until boxRowEnd).forEach {
            j -> when (number) { sudokuBoard[j][i] -> { return false } }
>>>>>>> origin/main
        }
    }

    // check row
    sudokuBoard.indices.forEach { i -> when (number) {sudokuBoard[row][i] -> { return false } } }

    // check column
    sudokuBoard.indices.forEach { i -> when (number) { sudokuBoard[i][col] -> { return false } } }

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









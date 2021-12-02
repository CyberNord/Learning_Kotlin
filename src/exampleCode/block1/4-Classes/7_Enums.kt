enum class Direction {
    NORTH, EAST, SOUTH, WEST
}

enum class MathSymbols(val letter: String) {
    SUM("Sigma"),
    PRODUCT("Pi") {
        override fun toString(): String {
            return super.toString() +
                    " (visualized as $letter)"
        }
    }
}

enum class Sound {
    CRASH {
        override fun play() {
            println("Kawoosh")
        }
    },
    JUMP {
        var playCount = 0
            private set

        override fun play() {
            println("Boing")
        }
    };

    abstract fun play()
}

fun main() {
    println(MathSymbols.SUM)
    println(MathSymbols.PRODUCT)
    println(MathSymbols.SUM.letter)

    Sound.CRASH.play()
    Sound.JUMP.play()
}
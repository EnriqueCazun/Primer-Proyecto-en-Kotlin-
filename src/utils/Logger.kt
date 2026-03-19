package utils

import java.io.File
import java.time.LocalDateTime

object Logger {

    fun log(mensaje:String){

        val file = File("log.txt")

        file.appendText("${LocalDateTime.now()} : $mensaje\n")

    }

}
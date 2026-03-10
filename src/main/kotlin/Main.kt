package org.example

import kotlinx.coroutines.Delay
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() = runBlocking {
    val job: Job = launch {
        for(i in 1..10) {
            delay(1000)
            println(i)
        }

        println("Done!")
    }

    println("Before Join")
    job.join()
    println("After Join")


//    delay(6000)
}
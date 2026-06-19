package org.example.project.utils.time

import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(DelicateCoroutinesApi::class)
fun setTimeout(timeMillis: Long, handler: () -> Unit) = GlobalScope.launch {
    var i = 0
    while(i < 1) {
        delay(timeMillis)
        handler()
        i++
    }
}
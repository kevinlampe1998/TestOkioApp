package org.example.project.utils.time

import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(DelicateCoroutinesApi::class)
fun setInterval(timeMillis: Long, handler: () -> Unit) = GlobalScope.launch {
    while(true) {
        delay(timeMillis)
        handler()
    }
}
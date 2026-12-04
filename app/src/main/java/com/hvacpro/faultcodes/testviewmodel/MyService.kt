package com.hvacpro.faultcodes.testviewmodel

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import android.util.Log.i
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import org.intellij.lang.annotations.Flow
import kotlin.time.Duration.Companion.milliseconds

class MyService : Service() {
    val flow = flow{
        for(i in 1..10){
            delay(1000L.milliseconds)
            emit(i)
        }
    }
    val localBinder = LocalBinder()
    override fun onBind(intent: Intent): IBinder {
        return localBinder
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        return super.onStartCommand(intent, flags, startId)
    }
    inner class LocalBinder : Binder(){
        fun getService(): MyService{
            return this@MyService
        }
    }
    fun getFlow2(): kotlinx.coroutines.flow.Flow<Int> {
        return flow
    }
}
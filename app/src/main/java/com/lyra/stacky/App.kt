package com.lyra.stacky

import android.app.Application
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import com.lyra.stacky.stateManagement.GlobalStore
import com.lyra.stacky.util.VideoPlayerPool

class App: Application(), DefaultLifecycleObserver {
    override fun onCreate() {
        super<Application>.onCreate()
        ProcessLifecycleOwner.get().lifecycle.addObserver(this)
        GlobalStore.init(this)
    }

    override fun onStart(owner: LifecycleOwner) {
        VideoPlayerPool.maybeResumedGlobal()
    }

    override fun onStop(owner: LifecycleOwner) {
        VideoPlayerPool.pauseGlobal()
    }
}
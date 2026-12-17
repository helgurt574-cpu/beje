package com.example.offlinedikte

import ai.cleanads.sdk.CleanAds
import android.app.Application

class BejeApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Debug derlemeleri yalnızca ücretlendirilmeyen test reklamları ister.
        CleanAds.init(this, test = BuildConfig.DEBUG)
    }
}

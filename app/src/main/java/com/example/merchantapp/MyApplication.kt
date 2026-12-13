
package com.example.merchantapp

import android.app.Application
import android.content.Context
import com.example.merchantapp.core.localization.LocaleHelper
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MyApplication : Application() {

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(
            LocaleHelper.wrapContext(base)
        )
    }
}

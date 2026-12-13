
package com.example.merchantapp

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.merchantapp.core.localization.LocaleHelper
import com.example.merchantapp.presentation.navigation.AppNavGraph
import com.example.merchantapp.ui.theme.MerchantAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(
            LocaleHelper.wrapContext(base)
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MerchantAppTheme {
                AppNavGraph()
            }
        }
    }
}

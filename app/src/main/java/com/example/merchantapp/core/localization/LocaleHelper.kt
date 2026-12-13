
package com.example.merchantapp.core.localization

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.res.Configuration
import android.os.LocaleList
import android.os.Process
import java.util.Locale

private const val PREFS_NAME = "app_prefs"
private const val KEY_SELECTED_LANGUAGE = "selected_language_tag"

object LocaleHelper {

    private fun prefs(context: Context): SharedPreferences =
        context.applicationContext.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        )

    fun wrapContext(base: Context): Context {
        val tag = base.getSharedPreferences(
            PREFS_NAME,
            Context.MODE_PRIVATE
        ).getString(KEY_SELECTED_LANGUAGE, "en") ?: "en"

        val locale = Locale.forLanguageTag(tag)
        Locale.setDefault(locale)

        val config = Configuration(base.resources.configuration)

        config.setLocales(LocaleList.forLanguageTags(tag))
        config.setLayoutDirection(locale)

        @Suppress("DEPRECATION")
        config.locale = locale

        return base.createConfigurationContext(config)
    }

    fun getSavedLanguageTag(context: Context): String =
        prefs(context).getString(KEY_SELECTED_LANGUAGE, "en") ?: "en"

    fun setLocale(context: Context, languageTag: String): Boolean {
        return prefs(context)
            .edit()
            .putString(KEY_SELECTED_LANGUAGE, languageTag)
            .commit()
    }

    fun restartApp(activity: Activity) {
        val intent = activity.packageManager
            .getLaunchIntentForPackage(activity.packageName)
            ?.apply {
                addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
                )
            }

        if (intent != null) {
            activity.startActivity(intent)
        }

        activity.finish()
        Process.killProcess(Process.myPid())
    }
}

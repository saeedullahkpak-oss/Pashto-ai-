package com.example.ui.state

import androidx.compose.ui.unit.LayoutDirection

enum class AppLanguage(val code: String, val displayName: String, val nativeName: String, val layoutDirection: LayoutDirection) {
    PASHTO("ps", "Pashto", "پښتو", LayoutDirection.Rtl),
    URDU("ur", "Urdu", "اردو", LayoutDirection.Rtl),
    ENGLISH("en", "English", "English", LayoutDirection.Ltr)
}

object Strings {
    fun appTitle(lang: AppLanguage) = when (lang) {
        AppLanguage.PASHTO -> "پښتو AI"
        AppLanguage.URDU -> "پشتو AI"
        AppLanguage.ENGLISH -> "Pashto AI"
    }

    fun appTagline(lang: AppLanguage) = when (lang) {
        AppLanguage.PASHTO, AppLanguage.URDU -> "د پښتو ژبې، تاریخ، کلتور او ادب هوښیار ملګری"
        AppLanguage.ENGLISH -> "Smart companion for Pashto language, history, culture, and literature"
    }

    fun navHome(lang: AppLanguage) = when (lang) {
        AppLanguage.PASHTO -> "کور"
        AppLanguage.URDU -> "ہوم"
        AppLanguage.ENGLISH -> "Home"
    }

    fun navAi(lang: AppLanguage) = when (lang) {
        AppLanguage.PASHTO -> "هوښیار AI"
        AppLanguage.URDU -> "مصنوعی ذہانت"
        AppLanguage.ENGLISH -> "AI"
    }

    fun navExplore(lang: AppLanguage) = when (lang) {
        AppLanguage.PASHTO -> "پلټنه"
        AppLanguage.URDU -> "دریافت"
        AppLanguage.ENGLISH -> "Explore"
    }

    fun navFavorites(lang: AppLanguage) = when (lang) {
        AppLanguage.PASHTO -> "خوښ شوي"
        AppLanguage.URDU -> "پسندیدہ"
        AppLanguage.ENGLISH -> "Favorites"
    }

    fun navSettings(lang: AppLanguage) = when (lang) {
        AppLanguage.PASHTO -> "ترتیبات"
        AppLanguage.URDU -> "ترتیبات"
        AppLanguage.ENGLISH -> "Settings"
    }

    fun wordOfTheDay(lang: AppLanguage) = when (lang) {
        AppLanguage.PASHTO -> "د ورځې کلیمه"
        AppLanguage.URDU -> "آج کا لفظ"
        AppLanguage.ENGLISH -> "Word of the Day"
    }

    fun searchPlaceholder(lang: AppLanguage) = when (lang) {
        AppLanguage.PASHTO -> "په تاریخ، کلتور، ادب او قاموس کې لټون وکړئ..."
        AppLanguage.URDU -> "تاریخ، ثقافت، ادب اور لغت میں تلاش کریں..."
        AppLanguage.ENGLISH -> "Search history, culture, literature, dictionary..."
    }

    fun askAiAboutThis(lang: AppLanguage) = when (lang) {
        AppLanguage.PASHTO -> "د دې په اړه له هوښیار AI وپوښتئ"
        AppLanguage.URDU -> "اس بارے میں AI سے پوچھیں"
        AppLanguage.ENGLISH -> "Ask AI About This"
    }
}

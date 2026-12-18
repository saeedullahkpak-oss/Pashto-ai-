package com.example.model

enum class FactStatus(val labelEn: String, val labelPs: String, val labelUr: String) {
    DOCUMENTED_FACT("Documented fact", "مستند حقیقت", "مستند حقیقت"),
    HISTORICAL_INTERPRETATION("Historical interpretation", "تاریخي تعبیر", "تاریخی تعبیر"),
    ORAL_TRADITION("Oral tradition / legend", "شفهي روایت / داستان", "زبانی روایت / داستان"),
    UNCERTAIN("Uncertain information", "ناڅرګند معلومات", "غیر یقینی معلومات")
}

data class Person(
    val id: String,
    val nameEn: String,
    val namePs: String,
    val nameUr: String,
    val era: String,
    val titlePs: String,
    val biography: String,
    val timeline: List<String>,
    val achievements: List<String>,
    val importantWorks: List<String>,
    val associatedPlaces: List<String>,
    val historicalImportance: String,
    val quotesOrVerses: List<String> = emptyList()
)

data class Place(
    val id: String,
    val nameEn: String,
    val namePs: String,
    val nameUr: String,
    val region: String,
    val historicalBackground: String,
    val majorEvents: List<String>,
    val architectureHeritage: String,
    val culturalImportance: String,
    val currentStatus: String
)

data class HistoricalEvent(
    val id: String,
    val periodDate: String,
    val eventTitleEn: String,
    val eventTitlePs: String,
    val keyPeople: List<String>,
    val place: String,
    val description: String,
    val historicalContext: String
)

data class HistoryArticle(
    val id: String,
    val titleEn: String,
    val titlePs: String,
    val category: String,
    val summary: String,
    val detailedExplanation: String,
    val dates: String,
    val keyPeople: List<String>,
    val places: List<String>,
    val historicalContext: String,
    val sources: List<String>,
    val reliability: FactStatus
)

data class CultureTopic(
    val id: String,
    val titleEn: String,
    val titlePs: String,
    val description: String,
    val keyElements: List<String>,
    val regionalVariations: String,
    val culturalSignificance: String
)

data class LiteraryWork(
    val id: String,
    val titleEn: String,
    val titlePs: String,
    val author: String,
    val genre: String,
    val period: String,
    val sampleText: String,
    val analysis: String
)

data class DictionaryWord(
    val id: String,
    val pashto: String,
    val urdu: String,
    val english: String,
    val pronunciation: String,
    val partOfSpeech: String,
    val examplePashto: String,
    val exampleEnglish: String,
    val synonyms: List<String>
)

data class DialectEntry(
    val id: String,
    val word: String,
    val dialectName: String,
    val variation: String,
    val meaning: String,
    val pronunciation: String,
    val exampleSentence: String
)

data class RegionComparison(
    val id: String,
    val regionNameEn: String,
    val regionNamePs: String,
    val country: String,
    val primaryDialect: String,
    val traditionalFood: String,
    val clothingStyle: String,
    val musicTraditions: String,
    val poeticStyles: String,
    val keyTraditions: String,
    val majorCities: List<String>,
    val historicalDevelopment: String
)

data class Lesson(
    val id: String,
    val titleEn: String,
    val titlePs: String,
    val category: String,
    val contentSummary: String,
    val items: List<LessonItem>
)

data class LessonItem(
    val pashto: String,
    val transliteration: String,
    val englishMeaning: String,
    val urduMeaning: String,
    val note: String = ""
)

data class QuizQuestion(
    val id: String,
    val category: String,
    val difficulty: String, // Easy, Medium, Hard
    val questionEn: String,
    val questionPs: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

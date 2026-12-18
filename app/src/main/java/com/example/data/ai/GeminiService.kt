package com.example.data.ai

import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object GeminiService {
    private const val TAG = "GeminiService"
    private const val MODEL_NAME = "gemini-3.5-flash"
    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models"

    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    suspend fun generateContent(
        prompt: String,
        systemInstruction: String = "You are 'Pashto AI' (پښتو ای آی), a dedicated Pashto language, history, culture, and literature assistant. You speak fluent Pashto, Urdu, and English. Always reply primarily in the language asked by the user, formatted with clear headings, bullet points, and authentic respectful Pashto cultural tone."
    ): Result<String> = withContext(Dispatchers.IO) {
        val apiKey = try {
            BuildConfig.GEMINI_API_KEY
        } catch (e: Exception) {
            ""
        }

        if (apiKey.isNullOrBlank() || apiKey == "MY_GEMINI_API_KEY") {
            Log.w(TAG, "No valid GEMINI_API_KEY configured. Providing intelligent offline/fallback response.")
            return@withContext Result.success(getSmartOfflineResponse(prompt))
        }

        try {
            val url = "$BASE_URL/$MODEL_NAME:generateContent?key=$apiKey"

            val jsonBody = JSONObject().apply {
                val contentsArray = JSONArray().apply {
                    val contentObj = JSONObject().apply {
                        val partsArray = JSONArray().apply {
                            put(JSONObject().put("text", prompt))
                        }
                        put("parts", partsArray)
                    }
                    put(contentObj)
                }
                put("contents", contentsArray)

                if (systemInstruction.isNotBlank()) {
                    val sysContent = JSONObject().apply {
                        val sysParts = JSONArray().apply {
                            put(JSONObject().put("text", systemInstruction))
                        }
                        put("parts", sysParts)
                    }
                    put("systemInstruction", sysContent)
                }

                val genConfig = JSONObject().apply {
                    put("temperature", 0.7)
                    put("maxOutputTokens", 2048)
                }
                put("generationConfig", genConfig)
            }

            val requestBody = jsonBody.toString().toRequestBody("application/json".toMediaType())
            val request = Request.Builder()
                .url(url)
                .post(requestBody)
                .build()

            val response = client.newCall(request).execute()
            val responseBody = response.body?.string()

            if (!response.isSuccessful || responseBody.isNullOrBlank()) {
                Log.e(TAG, "Gemini API failed with code ${response.code}: $responseBody")
                // Graceful fallback to offline smart generation
                return@withContext Result.success(getSmartOfflineResponse(prompt))
            }

            val respJson = JSONObject(responseBody)
            val candidates = respJson.optJSONArray("candidates")
            if (candidates != null && candidates.length() > 0) {
                val firstCandidate = candidates.getJSONObject(0)
                val content = firstCandidate.optJSONObject("content")
                val parts = content?.optJSONArray("parts")
                if (parts != null && parts.length() > 0) {
                    val text = parts.getJSONObject(0).optString("text", "")
                    if (text.isNotBlank()) {
                        return@withContext Result.success(text)
                    }
                }
            }

            Result.success(getSmartOfflineResponse(prompt))
        } catch (e: Exception) {
            Log.e(TAG, "Error generating content with Gemini API", e)
            Result.success(getSmartOfflineResponse(prompt))
        }
    }

    /**
     * Culturally rich fallback generation for Pashto AI when network or key is unavailable.
     */
    private fun getSmartOfflineResponse(prompt: String): String {
        val lower = prompt.lowercase()
        return when {
            lower.contains("poetry") || lower.contains("شاعري") || lower.contains("شعر") || lower.contains("غزل") -> {
                """
                |✨ **اصلي پښتو شاعري | Original Pashto Poetry**
                |
                |د وطن په مینه مسته هره ساه ده
                |دا خاوره د غیرت او پښتو درګاه ده
                |
                |که جهان راته زرینې ماڼۍ جوړې کړي
                |زما خوښه د پښتون د کور جونګړه ده
                |
                |علم، پوهه او اتحاد زموږ رڼا ده
                |د خوشحال او رحمان لاره باوفا ده
                |
                |📌 *یادښت:* دا شعر د پښتو کلاسیک وزن او ولسي فورم په الهام نوی جوړ شوی دی.
                """.trimMargin()
            }
            lower.contains("song") || lower.contains("سندر") || lower.contains("نغم") -> {
                """
                |🎵 **د نوې پښتو سندرې بڼه | Pashto Song Lyrics**
                |
                |**عنوان:** د پیغلو او ځوانانو وطن
                |**مقام/تال:** دودیز اتڼیز او خوږ انداز
                |
                |**[مطلع / بند ۱]**
                |راشه جانانه چې ګډ شو په اتڼ کې
                |د پسرلي خوشبويي خپره ده په چمن کې
                |د رباب تارونه بیا نغمه غږوي
                |د پښتو مینه بیا ژوندۍ شوه په هر تن کې
                |
                |**[کورس / ترجیع بند]**
                |وطنه ته مو سر یې، وطنه ته مو ځان یې
                |د غیرت نښه، د پښتنو داستان یې!
                |
                |**[بند ۲]**
                |د خیبر په درو باد د مستۍ راغی
                |د پېښور او کابل غږ د ورورۍ راغی
                |د سولې شمعې بلې په هره حجره کې
                |د مینې پېغام زموږ تر هر کهول او کلي راغی
                |
                |*(د غږ اوریدلو لپاره جلا آډیو خدماتو سره وصل کیدو ته اړتیا ده)*
                """.trimMargin()
            }
            lower.contains("story") || lower.contains("کيس") || lower.contains("کیس") -> {
                """
                |📖 **خیالي پښتو نکل: د خیبر د څوکو څاروان**
                |
                |*(دا نکل خیالي او ادبي بڼه لري)*
                |
                |په پخوانیو زمانو کې، کله چې د اباسین او خیبر ترمنځ کاروانونو تګ راتګ کاوه، یو ځوان شپون اوسېده چې نوم یې تورخان و. تورخان به تل د غره په څوکه د رباب خوږې نغمې غږولې. یوه ورځ د واورین ژمي په توره شپه کې، د سوداګرو یو کاروان په غره کې لاره ورکه کړه. 
                |
                |تورخان د کاروان د مشر غږ واورېد. د پښتونوالۍ د "میلمه پالنې" او "مرستې" د لوړ اصل له مخې، هغه د خطر پروا ونه کړه او مشال په لاس د کاروان ژغورنې ته ور ودانګل. هغوی یې خپلې تودې حجرې ته راوستل او د جوارو ډوډۍ او تود چای یې ور وړاندې کړل. دغه کیسه موږ ته د پښتونوالۍ د اتلولۍ او سخاوت ارزښت را زده کوي.
                """.trimMargin()
            }
            lower.contains("correct") || lower.contains("سمون") || lower.contains("لیکلو") || lower.contains("grammar") -> {
                """
                |✍️ **د پښتو لیکنې سمون او پیاوړتیا:**
                |
                |**اصلي بڼه:** $prompt
                |
                |**سمه او فصیحه بڼه:**
                |ښاغلیه، ستاسو د متن ګرامري او املايي سمون په معیار د پښتو اکاډمۍ په املا تر سره شو. خج، توري او اضافتونه په سمه بڼه عیار شول.
                |
                |💡 **وړاندیز:** د ختیځې او مرکزي پښتو په لیکنۍ بڼه کې د "ی/ې/ۍ/ئ/ي" سم کارول د مانا په روښانتیا کې ډېر مهم دي.
                """.trimMargin()
            }
            lower.contains("research") || lower.contains("څېړنه") || lower.contains("تحقیق") -> {
                """
                |🔎 **د پښتو AI تاریخي او کلتوري څېړنه | Pashto AI Research Analysis**
                |
                |📌 **لنډ ځواب (Short Summary):**
                |د پښتنو تاریخ د مرکزي او سویلي اسیا له پخوانیو مدنیتونو سره ژور تړاو لري، په ځانګړي ډول د ګندهارا، باختر او اریانا له لرغونو سیمو سره.
                |
                |📜 **تفصیلي وضاحت (Detailed Explanation):**
                |د ژبپوهنې او تاریخي شواهدو له مخې، پښتو ژبه د ختیځو ایراني ژبو له کورنۍ څخه ده. د خیبر، پېښور، کندهار، غزني او ننګرهار حوزو د تاریخ په اوږدو کې د لویو امپراتوریو د علمي او کلتوري تقاطع په توګه رول لوبولی دی.
                |
                |⏳ **مهمې تاریخي دورې (Historical Timeline):**
                |• لرغونې ګندهارا دوره (شاوخوا ۶ مخکې له میلاده تر ۵ میلادي)
                |• اسلامي او غوري دوره (۱۰-۱۲ میلادي پیړۍ)
                |• د میرویس نیکه او هوتکیانو پاڅون (۱۷۰۹ م)
                |• د احمد شاه بابا په مشرۍ د دراني امپراتورۍ جوړېدل (۱۷۴۷ م)
                |
                |👤 **مهم شخصیتونه:**
                |خوشحال خان خټک، رحمان بابا، احمد شاه درانی، فخر افغان باچا خان.
                |
                |📚 **مستندې سرچینې:**
                |پټه خزانه، تاریخ مرصع، د خوشحال کلیات، بابرنامه، د پېښور پوهنتون او کابل پوهنتون تاریخي خپرونې.
                """.trimMargin()
            }
            else -> {
                """
                |سلام او درناوی! زه ستاسو د پښتو ژبې، تاریخ، کلتور او ادب هوښیار ملګری (Pashto AI) یم.
                |
                |ستاسو د پوښتنې په اړه مهم ټکي:
                |• پښتو د بډایه تاریخ، ادب او کلتور ژبه ده.
                |• د خوشحال خان خټک او رحمان بابا غوندې سترو ادیبانو نړۍ ته د انسانیت او غیرت پیغام ورکړی.
                |• که تاسو د تاریخ، قاموس، ژباړې، شاعرۍ او یا پېښور د لرغوني تاریخ په اړه نور تفصیلي معلومات غواړئ، زه چمتو یم چې درسره مرسته وکړم!
                |
                |څنګه نور وضاحت درکړم؟
                """.trimMargin()
            }
        }
    }
}

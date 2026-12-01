package com.yourbrand.soundbox

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.speech.tts.TextToSpeech
import java.util.Locale

class PaymentNotificationListener : NotificationListenerService(), TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    private var isReady = false

    override fun onCreate() {
        super.onCreate()
        tts = TextToSpeech(this, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val hindiResult = tts?.setLanguage(Locale("hi", "IN"))
            if (hindiResult == TextToSpeech.LANG_MISSING_DATA || hindiResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts?.setLanguage(Locale.ENGLISH)
            }
            isReady = true
        }
    }

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val extras = sbn.notification.extras
        val title = extras.getString("android.title") ?: ""
        val text = extras.getCharSequence("android.text")?.toString() ?: ""
        val combined = "$title $text".lowercase()

        if (combined.contains("received") ||
            combined.contains("paid") ||
            combined.contains("credited") ||
            combined.contains("प्राप्त") ||
            combined.contains("भुगतान")
        ) {
            val amountRegex = Regex("""(?:₹|rs\.?|inr)\s*([0-9,]+(?:\.[0-9]{1,2})?)""", RegexOption.IGNORE_CASE)
            val match = amountRegex.find("$title $text")
            val speakText = if (match != null) {
                "पेमेंट प्राप्त हुआ, ${match.groupValues[1]} रुपये"
            } else {
                "पेमेंट प्राप्त हुआ"
            }

            if (isReady) {
                tts?.speak(speakText, TextToSpeech.QUEUE_ADD, null, "payment_alert")
            }
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}

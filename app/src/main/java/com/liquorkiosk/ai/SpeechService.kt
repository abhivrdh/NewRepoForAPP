package com.liquorkiosk.ai

import com.microsoft.cognitiveservices.speech.*

class SpeechService {

    private val speechKey = 
    private val region = 

    fun speak(text: String) {
        val config = SpeechConfig.fromSubscription(speechKey, region)
        val synthesizer = SpeechSynthesizer(config)
        synthesizer.SpeakTextAsync(text)
    }
}
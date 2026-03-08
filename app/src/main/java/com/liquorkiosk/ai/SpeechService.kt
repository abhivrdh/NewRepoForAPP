package com.liquorkiosk.ai

import com.microsoft.cognitiveservices.speech.*

class SpeechService {

    private val speechKey = "DBVEPXnRZ36rEDUMDKiPhS4oR6fMi2Aa3JpQD5Y3SfxAmq7wT88GJQQJ99CBACYeBjFXJ3w3AAAYACOGYMP5"
    private val region = "eastus"

    fun speak(text: String) {
        val config = SpeechConfig.fromSubscription(speechKey, region)
        val synthesizer = SpeechSynthesizer(config)
        synthesizer.SpeakTextAsync(text)
    }
}
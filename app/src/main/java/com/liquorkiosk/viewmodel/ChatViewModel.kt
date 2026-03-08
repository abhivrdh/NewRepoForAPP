package com.liquorkiosk.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.liquorkiosk.ai.AzureOpenAIService
import com.liquorkiosk.ai.SpeechService
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    var conversation = mutableStateOf("")
    var isSpeaking = mutableStateOf(false)

    private val ai = AzureOpenAIService()
    private val speech = SpeechService()

    fun sendMessage(text: String) {
        conversation.value += "\nUser: $text\n"

        viewModelScope.launch {
            val reply = ai.getResponse(text)
            conversation.value += "\nAvatar: $reply\n"

            isSpeaking.value = true
            speech.speak(reply)
            isSpeaking.value = false
        }
    }
}
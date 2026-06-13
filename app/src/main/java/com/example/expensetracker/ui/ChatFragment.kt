package com.example.expensetracker.ui

import okhttp3.RequestBody.Companion.toRequestBody
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetracker.adapter.ChatAdapter
import com.example.expensetracker.databinding.FragmentChatBinding
import com.example.expensetracker.model.ChatMessage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.*
import org.json.JSONObject
import java.io.IOException

class ChatFragment : Fragment() {

    private var _binding: FragmentChatBinding? = null
    private val binding get() = _binding!!
    private lateinit var chatAdapter: ChatAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChatBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        chatAdapter = ChatAdapter(mutableListOf())
        binding.chatRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.chatRecyclerView.adapter = chatAdapter

        binding.sendButton.setOnClickListener {
            val question = binding.messageEditText.text.toString().trim()
            if (question.isNotEmpty()) {
                chatAdapter.addMessage(ChatMessage(question, true))
                binding.chatRecyclerView.scrollToPosition(chatAdapter.itemCount - 1) // 👈 scroll down
                binding.messageEditText.text.clear()
                sendToBackend(question)
            }
        }
    }

    private fun sendToBackend(question: String) {
        val client = OkHttpClient()
        val json = JSONObject().put("question", question)

        val requestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            json.toString()
        )

        val request = Request.Builder()
            .url("https://cashley-api-d0cpa5gmccehhxe6.centralindia-01.azurewebsites.net/chat")
            .post(requestBody)
            .build()

        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = client.newCall(request).execute()
                if (response.isSuccessful) {
                    val responseText = response.body?.string() ?: "Empty response"
                    withContext(Dispatchers.Main) {
                        chatAdapter.addMessage(ChatMessage(responseText, false))
                        val layoutManager = binding.chatRecyclerView.layoutManager as LinearLayoutManager
                        val lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition()
                        if (lastVisibleItemPosition == chatAdapter.itemCount - 2) {
                            binding.chatRecyclerView.scrollToPosition(chatAdapter.itemCount - 1)
                        }

                    }
                } else {
                    withContext(Dispatchers.Main) {
                        chatAdapter.addMessage(ChatMessage("❌ Error: ${response.code}", false))
                        binding.chatRecyclerView.scrollToPosition(chatAdapter.itemCount - 1)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    chatAdapter.addMessage(ChatMessage("❌ Failed to connect to server", false))
                    binding.chatRecyclerView.scrollToPosition(chatAdapter.itemCount - 1)
                }
            }
        }
    }



    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

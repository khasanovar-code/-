package com.example.twoscreensapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class BlankFragment : Fragment(R.layout.fragment_blank) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val editText = view.findViewById<EditText>(R.id.editTextMessage)
        val button = view.findViewById<Button>(R.id.buttonSend)

        button.setOnClickListener {
            val text = editText.text.toString()

            val bundle = Bundle()
            bundle.putString("message", text)

            findNavController().navigate(
                R.id.action_blankFragment_to_secondFragment,
                bundle
            )
        }
    }
}
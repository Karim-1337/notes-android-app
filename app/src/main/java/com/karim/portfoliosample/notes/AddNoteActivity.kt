package com.karim.portfoliosample.notes

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.karim.portfoliosample.notes.databinding.ActivityAddNoteBinding

class AddNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityAddNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonSave.setOnClickListener {
            val title = binding.editTitle.text.toString().trim()
            val body = binding.editBody.text.toString().trim()
            if (title.isNotEmpty()) {
                NoteStore.notes.add(0, Note(title, body))
                setResult(RESULT_OK)
            }
            finish()
        }
    }
}

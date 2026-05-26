package com.vismay.musicplayer

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.vismay.musicplayer.adapter.MusicAdapter
import com.vismay.musicplayer.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    private lateinit var musicAdapter: MusicAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val list: List<MusicModel> = getSongList()
        binding.recyclerViewSongs.layoutManager = LinearLayoutManager(this)
        musicAdapter = MusicAdapter(this, list)
        binding.recyclerViewSongs.adapter = musicAdapter
    }

    private fun getSongList(): List<MusicModel> {
        return listOf(
            MusicModel(R.raw.one, "First Song", 1200),
            MusicModel(R.raw.two, "Second Song", 1200)
        )
    }
}
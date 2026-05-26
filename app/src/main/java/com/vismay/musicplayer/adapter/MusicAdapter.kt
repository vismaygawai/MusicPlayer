package com.vismay.musicplayer.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.vismay.musicplayer.MusicModel
import com.vismay.musicplayer.R

class MusicAdapter(private val context: Context, private val musicList: List<MusicModel>, private val mListener: SongClick) :
    RecyclerView.Adapter<MusicAdapter.MusicViewHolder>() {

    inner class MusicViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val songTitle: TextView = itemView.findViewById(R.id.title)
        private val songImage: ImageView = itemView.findViewById(R.id.imageView2)

        fun bind(mp3File: MusicModel, listener: SongClick, position: Int, context: Context) {
            songTitle.text = mp3File.title
            // Set image if needed
            // songImage.setImageResource(mp3File.imageResource)

            itemView.setOnClickListener {
                listener.onSongClick(mp3File, position)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MusicViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.ritviz_song, parent, false)
        return MusicViewHolder(view)
    }

    override fun onBindViewHolder(holder: MusicViewHolder, position: Int) {
        val currentMusic: MusicModel = musicList[position]
        holder.bind(currentMusic, mListener, position, context)
    }

    override fun getItemCount(): Int {
        return musicList.size
    }

    interface SongClick {
        fun onSongClick(music: MusicModel, position: Int)
    }
}
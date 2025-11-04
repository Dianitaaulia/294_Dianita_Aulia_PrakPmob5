package com.example.a294_dianitaauliaramadhani_prakpmob5

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.a294_dianitaauliaramadhani_prakpmob5.R
import com.example.a294_dianitaauliaramadhani_prakpmob5.Post

class PostAdapter(
    private val posts: MutableList<Post>,
    private val onEdit: (Int) -> Unit,
    private val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvUsername: TextView = itemView.findViewById(R.id.tvUsername)
        val tvCaption: TextView = itemView.findViewById(R.id.tvCaption)
        val imgPost: ImageView = itemView.findViewById(R.id.imgPost)
        val btnMenu: ImageView = itemView.findViewById(R.id.btnMenu)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]
        holder.tvUsername.text = post.username
        holder.tvCaption.text = post.caption

        when {
            post.imageUri != null -> holder.imgPost.setImageURI(Uri.parse(post.imageUri))
            post.postImageResId != null -> holder.imgPost.setImageResource(post.postImageResId!!)
            else -> holder.imgPost.setImageResource(R.drawable.placeholder)
        }

        val imgProfile: ImageView = holder.itemView.findViewById(R.id.imgProfile)
        if (post.profileImageResId != null)
            imgProfile.setImageResource(post.profileImageResId!!)
        else
            imgProfile.setImageResource(R.drawable.profile_default)

        holder.btnMenu.setOnClickListener {
            val popup = PopupMenu(holder.itemView.context, holder.btnMenu)
            popup.menuInflater.inflate(R.menu.post_menu, popup.menu)
            popup.setOnMenuItemClickListener {
                when (it.itemId) {
                    R.id.action_edit -> onEdit(position)
                    R.id.action_delete -> onDelete(position)
                }
                true
            }
            popup.show()
        }
    }



    override fun getItemCount(): Int = posts.size
}

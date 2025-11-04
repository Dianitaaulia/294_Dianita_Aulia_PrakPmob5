package com.example.a294_dianitaauliaramadhani_prakpmob5

import android.app.AlertDialog
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a294_dianitaauliaramadhani_prakpmob5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PostAdapter
    private val posts = mutableListOf<Post>()

    private var selectedImageUri: Uri? = null
    private var currentPreviewImage: ImageView? = null

    private val pickImageLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            selectedImageUri = uri
            currentPreviewImage?.setImageURI(uri)
            currentPreviewImage?.visibility = android.view.View.VISIBLE
        } else {
            Toast.makeText(this, "Tidak ada gambar yang dipilih", Toast.LENGTH_SHORT).show()
        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val storyList = listOf(
            Story(R.drawable.avatar1, "intan_dwi"),
            Story(R.drawable.avatar2, "minda_04"),
            Story(R.drawable.profile_default, "rubi_community"),
            Story(R.drawable.avatar2, "rizka"),
            Story(R.drawable.profile_default, "amelia"),
        )

        val storyAdapter = StoryAdapter(storyList)

        binding.rvStories.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.rvStories.adapter = storyAdapter

        adapter = PostAdapter(posts,
            onEdit = { editPost(it) },
            onDelete = { deletePost(it) }
        )

        binding.rvPost.layoutManager = LinearLayoutManager(this)
        binding.rvPost.adapter = adapter


        posts.add(Post("Dianita", "Halo! Ini posting pertama.",
            postImageResId = R.drawable.post1,
            profileImageResId = R.drawable.avatar1))

        posts.add(Post("Aulia", "Lagi belajar Android Kotlin!",
            postImageResId = R.drawable.post2,
            profileImageResId = R.drawable.avatar2))

        adapter.notifyDataSetChanged()

        binding.fabAdd.setOnClickListener { addPostDialog() }
    }

    private fun addPostDialog() {
        selectedImageUri = null
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_edit_post, null)
        val etUsername = dialogView.findViewById<EditText>(R.id.etUsername)
        val etCaption = dialogView.findViewById<EditText>(R.id.etCaption)
        val btnTambahGambar = dialogView.findViewById<Button>(R.id.btnTambahGambar)
        val previewImage = dialogView.findViewById<ImageView>(R.id.previewImage)
        val btnSimpan = dialogView.findViewById<Button>(R.id.btnSimpan)
        currentPreviewImage = previewImage

        previewImage.setImageResource(R.drawable.placeholder)

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        btnTambahGambar.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        btnSimpan.setOnClickListener {
            val username = etUsername.text.toString()
            val caption = etCaption.text.toString()
            if (username.isEmpty() || caption.isEmpty()) {
                Toast.makeText(this, "Isi semua kolom dulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newPost = if (selectedImageUri != null) {
                Post(
                    username,
                    caption,
                    imageUri = selectedImageUri.toString(),
                    profileImageResId = R.drawable.profile_default
                )
            } else {
                Post(
                    username,
                    caption,
                    profileImageResId = R.drawable.profile_default
                )
            }

            posts.add(newPost)
            adapter.notifyItemInserted(posts.size - 1)
            Toast.makeText(this, "Post ditambahkan", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun editPost(position: Int) {
        val post = posts[position]
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_edit_post, null)
        val etUsername = dialogView.findViewById<EditText>(R.id.etUsername)
        val etCaption = dialogView.findViewById<EditText>(R.id.etCaption)
        val btnTambahGambar = dialogView.findViewById<Button>(R.id.btnTambahGambar)
        val previewImage = dialogView.findViewById<ImageView>(R.id.previewImage)
        val btnSimpan = dialogView.findViewById<Button>(R.id.btnSimpan)
        currentPreviewImage = previewImage

        etUsername.setText(post.username)
        etCaption.setText(post.caption)
        if (post.imageUri != null) previewImage.setImageURI(Uri.parse(post.imageUri))
        else if (post.postImageResId != null) previewImage.setImageResource(post.postImageResId!!)

        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        btnTambahGambar.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        btnSimpan.setOnClickListener {
            post.username = etUsername.text.toString()
            post.caption = etCaption.text.toString()
            post.imageUri = selectedImageUri?.toString() ?: post.imageUri
            adapter.notifyItemChanged(position)
            Toast.makeText(this, "Post diperbarui", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun deletePost(position: Int) {
        val username = posts[position].username
        posts.removeAt(position)
        adapter.notifyItemRemoved(position)
        Toast.makeText(this, "Hapus $username", Toast.LENGTH_SHORT).show()
    }
}

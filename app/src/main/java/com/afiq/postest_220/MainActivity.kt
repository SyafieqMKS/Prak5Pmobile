package com.afiq.postest_220

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.afiq.postest_220.databinding.ActivityMainBinding
import com.afiq.postest_220.databinding.DialogAddEditPostBinding

class MainActivity : AppCompatActivity() {

    private lateinit var tAdapter: Tadapter
    private lateinit var hAdapter: Hadapter
    private lateinit var tList: MutableList<Titem>
    private lateinit var binding: ActivityMainBinding

    private var imagePreview: android.widget.ImageView? = null
    private var selectedImageUri: Uri? = null

    private val galleryLauncher =
        registerForActivityResult(androidx.activity.result.contract.ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                selectedImageUri = it
                imagePreview?.setImageURI(it)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // DATA TL / POST
        tList = mutableListOf(
            Titem(
                "ALOK",
                R.drawable.pp1,
                R.drawable.c1,
                "MAG Naga Biru — warnanya adem, efeknya gelap. Bukan untuk mereka yang ragu, karena sekali dipakai, cuma ada dua pilihan: kau atau musuh yang jadi korban."
            ),
            Titem(
                "MAXIM",
                R.drawable.pp2,
                R.drawable.c2,
                "Disebut XM8 Ayam karena tiap kali nembak, rasanya seperti ayam berkotek di telinga. Damage? Kadang greget, kadang kayak tepok nyamuk. Tapi yang penting, tampilan uniknya bikin semua orang tahu: aku pemain santai tapi tetap makan korban."
            ),
            Titem(
                "HAYATO",
                R.drawable.pp3,
                R.drawable.c3,
                "AK 2jt. Pegangannya mahal, nembaknya elegan, dan bunyinya terdengar seperti cicilan. Tapi tidak apa, selama terlihat keren di lobby, semua terasa sepadan."
            ),
            // Tambahan
            Titem(
                "CRONO",
                R.drawable.pp4,
                R.drawable.c4,
                "SG2 OPM itu bukan sekadar shotgun. Ini peringatan. Di jarak dekat, yang lain cuma suara; SG2 OPM adalah keputusan akhir."
            ),
            Titem(
                "WOLFRAH",
                R.drawable.pp5,
                R.drawable.c5,
                "Scar Titan, pilihan utama bocil epep yang percaya kalau warna terang = auto jago. Dipakai sambil lompat-lompat, spam medkit, dan tetap merasa seperti pro player. Walau sering miss, yang penting skin-nya keren."
            )
        )

        // DATA HL / HIGHLIGHT
        val hList = listOf(
            itemH("ALOK", R.drawable.pp1),
            itemH("MAXIM", R.drawable.pp2),
            itemH("HAYATO", R.drawable.pp3),
            itemH("CRONO", R.drawable.pp4),
            itemH("WOLFRAH", R.drawable.pp5),
            itemH("SKYLER", R.drawable.pp6)
        )

        // Adapter TL
        tAdapter = Tadapter(
            tList,
            onEdit = { post -> showEditDialog(post) },
            onDelete = { post ->
                val index = tList.indexOf(post)
                if (index != -1) {
                    tList.removeAt(index)
                    tAdapter.notifyItemRemoved(index)
                    Toast.makeText(this, "Dihapus: ${post.username}", Toast.LENGTH_SHORT).show()
                }
            }
        )

        // Adapter HL
        hAdapter = Hadapter(hList)

        binding.apply {

            recyclerViewTl.adapter = tAdapter
            recyclerViewTl.layoutManager =
                LinearLayoutManager(this@MainActivity, LinearLayoutManager.VERTICAL, false)

            recyclerViewHl.adapter = hAdapter
            recyclerViewHl.layoutManager =
                LinearLayoutManager(this@MainActivity, LinearLayoutManager.HORIZONTAL, false)

            btnAddPost.setOnClickListener { showAddDialog() }
        }
    }


    private fun showAddDialog() {
        val addBinding = DialogAddEditPostBinding.inflate(LayoutInflater.from(this))
        imagePreview = addBinding.imagePreview
        selectedImageUri = null

        val dialog = AlertDialog.Builder(this)
            .setTitle("Tambah Post Baru")
            .setView(addBinding.root)
            .create()

        addBinding.apply {

            imagePreview.setImageResource(R.drawable.c1)

            btnSelectImage.setOnClickListener {
                galleryLauncher.launch("image/*")
            }

            btnSavePost.setOnClickListener {

                val username = inputUsername.text.toString().trim()
                val caption = inputCaption.text.toString().trim()

                if (username.isNotEmpty() && caption.isNotEmpty()) {

                    val newPost = Titem(
                        username = username,
                        profileImage = R.drawable.pp1,
                        postImage = R.drawable.c1,
                        caption = caption,
                        postImageUri = selectedImageUri
                    )

                    tList.add(0, newPost)
                    tAdapter.notifyItemInserted(0)
                    binding.recyclerViewTl.scrollToPosition(0)
                    dialog.dismiss()

                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Isi semua kolom dulu!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        dialog.show()
    }


    private fun showEditDialog(post: Titem) {
        val editBinding = DialogAddEditPostBinding.inflate(LayoutInflater.from(this))
        imagePreview = editBinding.imagePreview

        editBinding.inputUsername.setText(post.username)
        editBinding.inputCaption.setText(post.caption)

        if (post.postImageUri != null) {
            imagePreview?.setImageURI(post.postImageUri)
        } else {
            imagePreview?.setImageResource(post.postImage)
        }

        selectedImageUri = null

        val dialog = AlertDialog.Builder(this)
            .setTitle("Edit Post")
            .setView(editBinding.root)
            .create()

        editBinding.apply {

            btnSelectImage.setOnClickListener {
                galleryLauncher.launch("image/*")
            }

            btnSavePost.setOnClickListener {

                val newUsername = inputUsername.text.toString().trim()
                val newCaption = inputCaption.text.toString().trim()

                if (newUsername.isNotEmpty() && newCaption.isNotEmpty()) {

                    val index = tList.indexOf(post)
                    if (index != -1) {

                        tList[index] = post.copy(
                            username = newUsername,
                            caption = newCaption,
                            postImageUri = selectedImageUri ?: post.postImageUri
                        )

                        tAdapter.notifyItemChanged(index)
                        dialog.dismiss()

                        Toast.makeText(
                            this@MainActivity,
                            "Post diperbarui",
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Isi semua kolom dulu!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        dialog.show()
    }
}

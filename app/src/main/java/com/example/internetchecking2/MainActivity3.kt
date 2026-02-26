package com.example.internetchecking2

import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Base64
import android.util.Log
import android.widget.Button
import androidx.activity.result.contract.ActivityResultContracts
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.internetchecking2.databinding.ActivityMain3Binding
import com.example.internetchecking2.model.ImageItem
import com.google.firebase.messaging.FirebaseMessaging
import java.io.ByteArrayOutputStream
import java.io.File

class MainActivity3 : AppCompatActivity() {


    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ImageAdapter
    private val imageList = mutableListOf<ImageItem>()

    private var photoUri: Uri? = null



    private val cameraLauncher =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success && photoUri != null) {
                imageList.add(0, ImageItem(photoUri.toString()))
                adapter.notifyItemInserted(0)

                saveUris() // persist
            }
        }

    private lateinit var binding: ActivityMain3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMain3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        FirebaseMessaging.getInstance().token
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Log.d("FCM_TOKEN", task.result)
                }
            }

        recyclerView = findViewById(R.id.recyclerView)
        adapter = ImageAdapter(imageList)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            openCamera()
        }
        loadUris()



    }

    private fun openCamera() {
        val imageFile = File.createTempFile(
            "IMG_",
            ".jpg",
            externalCacheDir
        )

        val uri = FileProvider.getUriForFile(
            this,
            "${packageName}.provider",
            imageFile
        )

        photoUri = uri
        cameraLauncher.launch(uri)
    }


    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("photoUri", photoUri?.toString())
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        photoUri = savedInstanceState.getString("photoUri")?.let { Uri.parse(it) }
    }

    private fun encodeToBase64(bitmap: Bitmap): String {
        val outputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
        return Base64.encodeToString(outputStream.toByteArray(), Base64.DEFAULT)
    }

    private fun saveUris() {
        val prefs = getSharedPreferences("images", MODE_PRIVATE)
        prefs.edit()
            .putStringSet(
                "image_list",
                imageList.map { it.base64Image }.toSet()
            )
            .apply()
    }

    private fun loadUris() {
        val prefs = getSharedPreferences("images", MODE_PRIVATE)
        val saved = prefs.getStringSet("image_list", emptySet()) ?: emptySet()

        imageList.clear()
        saved.forEach {
            imageList.add(ImageItem(it))
        }
        adapter.notifyDataSetChanged()
    }



}
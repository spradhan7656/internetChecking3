package com.example.internetchecking2


import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.provider.MediaStore
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.internetchecking2.dataStore.DataStoreManager
import com.example.internetchecking2.utils.DataStoreKey
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: ConnectivityViewModel
    private val VIDEO_REQUEST_CODE = 1001
    private val MAX_VIDEO_SIZE = 10 * 1024 * 1024L // 10 MB
    private val videoCaptureLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->

            if (result.resultCode == Activity.RESULT_OK) {
                val videoUri = result.data?.data ?: return@registerForActivityResult

                val fileSize = getVideoSize(videoUri)

                if (fileSize <= MAX_VIDEO_SIZE) {
                    Toast.makeText(
                        this,
                        "Video captured successfully (≤ 10MB)",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    Toast.makeText(
                        this,
                        "Video exceeds 10MB",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        installSplashScreen()
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val dataStoreManager = DataStoreManager(this)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        findViewById<Button>(R.id.btnTakeVideo).setOnClickListener {
            openCameraForVideo()
        }
        // Initialize ViewModel manually (since we are NOT in Compose)
        viewModel = ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return ConnectivityViewModel(
                        connectivityObserver = AndroidConnectivityObserver(
                            context = applicationContext
                        )
                    ) as T
                }
            }
        )[ConnectivityViewModel::class.java]

        val textView = findViewById<TextView>(R.id.connectionText)

        // Collect connectivity state safely
        lifecycleScope.launchWhenStarted {
            viewModel.isConnected.collectLatest { isConnected ->
                showSnackbarWithClose(
                    view = findViewById(android.R.id.content),
                    message = if (isConnected) "Back online" else "No internet connection",
                    backgroundColor = if (isConnected) getColor(android.R.color.holo_green_light) else getColor(android.R.color.holo_red_light),
                    textColor = getColor(R.color.white),
                    closeTextColor = getColor(R.color.white)
                )
            }
        }
        lifecycleScope.launch {
            dataStoreManager.saveData(DataStoreKey.USER_NAME, "Mike")
            dataStoreManager.saveData(DataStoreKey.IS_LOGGED_IN, true)
            dataStoreManager.saveData(DataStoreKey.AGE, 30)
        }

        lifecycleScope.launch {
            dataStoreManager.getData(DataStoreKey.USER_NAME, "").collect {
                println("Name: $it")
            }
        }

    }



//    private fun openCameraForVideo() {
//        val intent = Intent(MediaStore.ACTION_VIDEO_CAPTURE).apply {
//            putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 1)
//            putExtra(MediaStore.EXTRA_SIZE_LIMIT, MAX_VIDEO_SIZE) //
//            putExtra(MediaStore.EXTRA_DURATION_LIMIT, 30) // optional safety (seconds)
//        }
//        startActivityForResult(intent, VIDEO_REQUEST_CODE)
//    }
//
//    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
//        super.onActivityResult(requestCode, resultCode, data)
//
//        if (requestCode == VIDEO_REQUEST_CODE && resultCode == RESULT_OK) {
//            val videoUri = data?.data ?: return
//
//            val size = getFileSize(videoUri)
//
//            if (size <= MAX_VIDEO_SIZE) {
//                Toast.makeText(this, "Video captured successfully (≤ 10MB)", Toast.LENGTH_SHORT).show()
//            } else {
//                Toast.makeText(this, "Video exceeds 10MB", Toast.LENGTH_SHORT).show()
//            }
//        }
//    }

//    private fun getFileSize(uri: Uri): Long {
//        contentResolver.openAssetFileDescriptor(uri, "r")?.use {
//            return it.length
//        }
//        return 0L
//    }

    private fun openCameraForVideo() {
        val intent = Intent(MediaStore.ACTION_VIDEO_CAPTURE).apply {
            putExtra(MediaStore.EXTRA_VIDEO_QUALITY, 1)
            putExtra(MediaStore.EXTRA_SIZE_LIMIT, MAX_VIDEO_SIZE)
        }
        videoCaptureLauncher.launch(intent)
    }

    fun showSnackbarWithClose(
        view: View,
        message: String,
        backgroundColor: Int,
        textColor: Int,
        closeTextColor: Int
    ) {
        val snackbar = Snackbar.make(view, message, Snackbar.LENGTH_INDEFINITE)

        // ✅ THIS is the correct way
        snackbar.setBackgroundTint(backgroundColor)

        val textView =
            snackbar.view.findViewById<TextView>(
                com.google.android.material.R.id.snackbar_text
            )
        textView.setTextColor(textColor)

        snackbar.setAction("✕") {
            snackbar.dismiss()
        }
        snackbar.setActionTextColor(closeTextColor)
        Handler(Looper.getMainLooper()).postDelayed({
            if (snackbar.isShown) {
                snackbar.dismiss()
            }
        }, 5000)

        snackbar.show()

    }


    private fun getVideoSize(uri: Uri): Long {
        contentResolver.openAssetFileDescriptor(uri, "r")?.use {
            return it.length
        }
        return 0L
    }
}

package com.example.internetchecking2

import android.graphics.Color
import android.graphics.Rect
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.internetchecking2.databinding.ActivityMain2Binding
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest

@AndroidEntryPoint
class MainActivity2 : AppCompatActivity() {

    private var _binding: ActivityMain2Binding? = null
    private val binding get() = _binding!!

    private lateinit var myRecyclerAdapter: MyRecyclerAdapter
    private lateinit var myRecyclerAdapter2: MyRecyclerAdapter
    private lateinit var myRecyclerAdapter3: MyRecyclerAdapter
    private lateinit var myRecyclerAdapter4: MyRecyclerAdapter
    private lateinit var myRecyclerAdapter5: MyRecyclerAdapter
    private lateinit var myRecyclerAdapter6: MyRecyclerAdapter
    private lateinit var myRecyclerAdapter7: MyRecyclerAdapter
    private lateinit var myRecyclerAdapter8: MyRecyclerAdapter

    private var recycler1Loaded = false
    private var recycler2Loaded = false
    private var recycler3Loaded = false
    private var recycler4Loaded = false
    private var recycler5Loaded = false
    private var recycler6Loaded = false
    private var recycler7Loaded = false
    private var recycler8Loaded = false

    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        mainViewModel.fetchPostsForRecycler1("ApiCallingInitial")
        setupRecyclerViews()
        observeVisibility()
        observeData()
    }

    // ---------------- Recycler setup ----------------

    private fun setupRecyclerViews() {

        myRecyclerAdapter = MyRecyclerAdapter()
        myRecyclerAdapter2 = MyRecyclerAdapter()
        myRecyclerAdapter3 = MyRecyclerAdapter()
        myRecyclerAdapter4 = MyRecyclerAdapter()
        myRecyclerAdapter5 = MyRecyclerAdapter()
        myRecyclerAdapter6 = MyRecyclerAdapter()
        myRecyclerAdapter7 = MyRecyclerAdapter()
        myRecyclerAdapter8 = MyRecyclerAdapter()

        binding.recycler1.apply {
            adapter = myRecyclerAdapter
            layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            isNestedScrollingEnabled = false
        }

        binding.recycler2.apply {
            adapter = myRecyclerAdapter2
            layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            isNestedScrollingEnabled = false
        }

        binding.recycler3.apply {
            adapter = myRecyclerAdapter3
            layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            isNestedScrollingEnabled = false
        }

        binding.recycler4.apply {
            adapter = myRecyclerAdapter4
            layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            isNestedScrollingEnabled = false
        }

        binding.recycler5.apply {
            adapter = myRecyclerAdapter5
            layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            isNestedScrollingEnabled = false
        }

        binding.recycler6.apply {
            adapter = myRecyclerAdapter6
            layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            isNestedScrollingEnabled = false
        }

        binding.recycler7.apply {
            adapter = myRecyclerAdapter7
            layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            isNestedScrollingEnabled = false
        }

        binding.recycler8.apply {
            adapter = myRecyclerAdapter8
            layoutManager =
                LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
            isNestedScrollingEnabled = false
        }
    }

    // ---------------- Visibility logic ----------------

    private fun observeVisibility() {

        binding.nestedScrollView.setOnScrollChangeListener { _, _, _, _, _ ->

            if (binding.recycler1.isVisibleOnScreen() && !recycler1Loaded) {
                recycler1Loaded = true
                mainViewModel.fetchPostsForRecycler1("ApiCalling1")
            }

            if (binding.recycler2.isVisibleOnScreen() && !recycler2Loaded) {
                recycler2Loaded = true
                mainViewModel.fetchPostsForRecycler1("ApiCalling2")
            }

            if (binding.recycler3.isVisibleOnScreen() && !recycler3Loaded) {
                recycler3Loaded = true
                mainViewModel.fetchPostsForRecycler1("ApiCalling3")
            }

            if (binding.recycler4.isVisibleOnScreen() && !recycler4Loaded) {
                recycler4Loaded = true
                mainViewModel.fetchPostsForRecycler1("ApiCalling4")
            }

            if (binding.recycler5.isVisibleOnScreen() && !recycler5Loaded) {
                recycler5Loaded = true
                mainViewModel.fetchPostsForRecycler1("ApiCalling5")
            }

            if (binding.recycler6.isVisibleOnScreen() && !recycler6Loaded) {
                recycler6Loaded = true
                mainViewModel.fetchPostsForRecycler1("ApiCalling6")
            }

            if (binding.recycler7.isVisibleOnScreen() && !recycler7Loaded) {
                recycler7Loaded = true
                mainViewModel.fetchPostsForRecycler1("ApiCalling7")
            }

            if (binding.recycler8.isVisibleOnScreen() && !recycler8Loaded) {
                recycler8Loaded = true
                mainViewModel.fetchPostsForRecycler1("ApiCalling8")
            }
        }
    }

    // ---------------- Data observer ----------------

    private fun observeData() {
        mainViewModel.posts.observe(this, Observer {
            myRecyclerAdapter.setAllPost(it)
            myRecyclerAdapter2.setAllPost(it)
            myRecyclerAdapter3.setAllPost(it)
            myRecyclerAdapter4.setAllPost(it)
            myRecyclerAdapter5.setAllPost(it)
            myRecyclerAdapter6.setAllPost(it)
            myRecyclerAdapter7.setAllPost(it)
            myRecyclerAdapter8.setAllPost(it)
        })
    }

    // ---------------- Visibility extension ----------------

    private fun View.isVisibleOnScreen(): Boolean {
        if (!isShown) return false
        val rect = Rect()
        return getGlobalVisibleRect(rect)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}

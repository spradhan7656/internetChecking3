package com.example.internetchecking2

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.internetchecking2.model.Post
import com.example.internetchecking2.model.PostItem
import com.example.internetchecking2.repositories.MyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: MyRepository
) : ViewModel() {

    private val _posts = MutableLiveData<List<PostItem>>()
    val posts: LiveData<List<PostItem>> = _posts

    fun fetchPostsForRecycler1(apiCalling: String) {
        viewModelScope.launch {
            Log.d("ApiCalling", apiCalling)
            val posts = repository.getPosts("posts")
            _posts.postValue(posts)
        }
    }
}

package com.example.theposts.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.theposts.repo.PostRepository
import com.example.theposts.retrofit.Postdata
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PostViewModel @Inject constructor(private val postRepository: PostRepository) : ViewModel() {

    private val _posts = MutableStateFlow<List<Postdata>>(emptyList())
    val posts: StateFlow<List<Postdata>> = _posts.asStateFlow()

    init {
        // Khi ViewModel khởi tạo, chúng ta phải gọi fetchPosts ngay lập tức
        fetchPosts()
    }

    fun fetchPosts() {
        viewModelScope.launch {
            try {
                val result = postRepository.getPosts()
                _posts.value = result
            } catch (e: Exception) {
                // Bạn có thể xử lý lỗi ở đây (ví dụ: gán list trống hoặc show thông báo)
                e.printStackTrace()
            }
        }
    }
}

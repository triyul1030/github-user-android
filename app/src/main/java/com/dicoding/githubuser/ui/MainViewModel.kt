package com.dicoding.githubuser.ui

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.dicoding.githubuser.data.response.GithubSearchResponse
import com.dicoding.githubuser.data.response.ItemsItem
import com.dicoding.githubuser.data.retrofit.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainViewModel : ViewModel() {
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _isUser = MutableLiveData<List<ItemsItem>>()
    val isUser: LiveData<List<ItemsItem>> = _isUser

    companion object {
        private const val TAG = "MainViewModel"
    }

    init {
        findUser("Tri")
    }

    fun findUser(showListUser: String) {
        _isLoading.value = true
        val client = ApiConfig.getApiService().getUsers(showListUser)
        client.enqueue(object: Callback<GithubSearchResponse> {
            override fun onResponse(call: Call<GithubSearchResponse>, response: Response<GithubSearchResponse>) {
                _isLoading.value = false
                if(response.isSuccessful) {
                    _isUser.value = response.body()?.items
                } else {
                    Log.e(TAG, "onFailure: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<GithubSearchResponse>, t: Throwable) {
                _isLoading.value = false
                Log.e(TAG, "onFailure: ${t.message}")
            }
        })
    }
}
package com.dicoding.githubuser.ui

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.dicoding.githubuser.data.response.GithubUsersResponse
import com.dicoding.githubuser.data.response.ItemsItem
import com.dicoding.githubuser.data.retrofit.ApiConfig
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class UserDetailViewModel : ViewModel() {
    var isLoadingDetail = false
    var isLoadingFollower = false
    var isLoadingFollowing = false

    private val _isUserDetail = MutableLiveData<GithubUsersResponse>()
    val isUserDetail: LiveData<GithubUsersResponse> = _isUserDetail

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _isUserFollower = MutableLiveData<List<ItemsItem>>()
    val isUserFollower: LiveData<List<ItemsItem>> = _isUserFollower

    private val _isUserFollowing = MutableLiveData<List<ItemsItem>>()
    val isUserFollowing: LiveData<List<ItemsItem>> = _isUserFollowing

    fun getUserDetail(username: String) {
        if(!isLoadingDetail) {
            _isLoading.value = true
            val client = ApiConfig.getApiService().getDetailUser(username)
            client.enqueue(object : Callback<GithubUsersResponse> {
                override fun onResponse(call: Call<GithubUsersResponse>, response: Response<GithubUsersResponse>) {
                    _isLoading.value = false
                    if(response.isSuccessful) {
                        _isUserDetail.postValue(response.body())
                    } else {
                        Log.e(TAG, "onFailure: ${response.message()}")
                    }
                }

                override fun onFailure(call: Call<GithubUsersResponse>, t: Throwable) {
                    _isLoading.value = false
                    Log.e(TAG, "onFailure: ${t.message.toString()}")
                }
            })
            isLoadingDetail = true
        }
    }

    fun getUserFollower(username: String) {
        if(!isLoadingFollower) {
            _isLoading.value = true
            val client = ApiConfig.getApiService().getFollowers(username)
            client.enqueue(object: Callback<List<ItemsItem>> {
                override fun onResponse(call: Call<List<ItemsItem>>, response: Response<List<ItemsItem>>) {
                    _isLoading.value = false
                    if(response.isSuccessful) {
                        _isUserFollower.postValue(response.body())
                    } else {
                        Log.e(TAG, "onFailure: ${response.message()}")
                    }
                }

                override fun onFailure(call: Call<List<ItemsItem>>, t: Throwable) {
                    _isLoading.value = false
                    Log.e(TAG, "onFailure: ${t.message.toString()}")
                }
            })
            isLoadingFollower = true
        }
    }

    fun getUserFollowing(username: String) {
        if(!isLoadingFollowing) {
            _isLoading.value = true
            val client = ApiConfig.getApiService().getFollowing(username)
            client.enqueue(object: Callback<List<ItemsItem>> {
                override fun onResponse(call: Call<List<ItemsItem>>, response: Response<List<ItemsItem>>) {
                    _isLoading.value = false
                    if(response.isSuccessful) {
                        _isUserFollowing.postValue(response.body())
                    } else {
                        Log.e(TAG, "onFailure: ${response.message()}")
                    }
                }

                override fun onFailure(call: Call<List<ItemsItem>>, t: Throwable) {
                    _isLoading.value = false
                    Log.e(TAG, "onFailure: ${t.message.toString()}")
                }
            })
            isLoadingFollowing = true
        }
    }

    companion object {
        private const val TAG = "UserDetailViewModel"
    }
}
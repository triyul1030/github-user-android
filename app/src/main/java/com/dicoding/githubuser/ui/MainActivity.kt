package com.dicoding.githubuser.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.dicoding.githubuser.data.response.ItemsItem
import com.dicoding.githubuser.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val ViewModel by viewModels<MainViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.hide()

        with(binding) {
            searchViewUser.setupWithSearchBar(searchBarUser)
            searchViewUser.editText.setOnEditorActionListener {textView, actionId, event ->
                searchBarUser.text
                searchViewUser.hide()
                ViewModel.findUser(searchViewUser.text.toString())
                ViewModel.isUser.observe(this@MainActivity) {
                    if(it.isNullOrEmpty()) {
                        ifUserNotFound(true)
                    } else {
                        ifUserNotFound(false)
                    }
                }
                false
            }
        }
        ViewModel.isLoading.observe(this) {
            showLoading(it)
        }

        val layoutManager = LinearLayoutManager(this)
        binding.recyclerViewListUser.layoutManager = layoutManager

        ViewModel.isUser.observe(this) {
            if(it != null) {
                setUserData(it)
            }
        }
    }

    private fun setUserData(isUser: List<ItemsItem>) {
        val adapter = UserAdapter()
        adapter.submitList(isUser)
        binding.recyclerViewListUser.adapter = adapter
    }

    private fun showLoading(isLoading: Boolean) {
        if(isLoading) {
            binding.progressBarLoad.visibility = View.VISIBLE
        } else {
            binding.progressBarLoad.visibility = View.GONE
        }
    }

    private fun ifUserNotFound(isDataNotFound: Boolean) {
        binding.apply {
            if(isDataNotFound) {
                recyclerViewListUser.visibility = View.GONE
                textViewNotFound.visibility = View.VISIBLE
            } else {
                recyclerViewListUser.visibility = View.VISIBLE
                textViewNotFound.visibility = View.GONE
            }
        }
    }
}
package com.dicoding.githubuser.ui

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.dicoding.githubuser.R
import com.dicoding.githubuser.databinding.ActivityUserDetailBinding
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class UserDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityUserDetailBinding
    private val userDetailViewModel by viewModels<UserDetailViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val getUserName = intent.getStringExtra(EXTRA_USER_NAME)

        userDetailViewModel.isLoading.observe(this) {
            showLoading(it)
        }

        binding.buttonBack.setOnClickListener {
            finish()
        }

        if(getUserName != null) {
            val sectionsPagerAdapter = SectionsPagerAdapter(this, getUserName)
            val viewPager: ViewPager2 = findViewById(R.id.viewPager2Follow)
            viewPager.adapter = sectionsPagerAdapter
            val tabs: TabLayout = findViewById(R.id.tabLayoutFollow)
            TabLayoutMediator(tabs, viewPager) {tab, position ->
                tab.text = resources.getString(TAB_TITLES[position])
            }.attach()

            userDetailViewModel.getUserDetail(getUserName)
        }

        userDetailViewModel.isUserDetail.observe(this) {
            if(it != null) {
                Glide.with(this@UserDetailActivity).load(it.avatarUrl).centerCrop().into(binding.circleImageViewUser)
                binding.textViewRealName.text = it.name
                binding.textViewUserName.text = it.login
                binding.textViewFollower.text = "${it.followers} Follower"
                binding.textViewFollowing.text = "${it.following} Following"
            }
        }
    }

    private fun showLoading(isLoading: Boolean) {
        if(isLoading) {
            binding.progressBarLoad.visibility = View.VISIBLE
        } else {
            binding.progressBarLoad.visibility = View.GONE
        }
    }

    companion object {
        private val TAB_TITLES = intArrayOf(
            R.string.follower,
            R.string.following
        )
        const val EXTRA_USER_NAME = "USER_NAME"
    }
}
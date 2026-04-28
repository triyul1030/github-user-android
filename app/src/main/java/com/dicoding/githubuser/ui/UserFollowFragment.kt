package com.dicoding.githubuser.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.dicoding.githubuser.R
import com.dicoding.githubuser.databinding.FragmentUserFollowBinding

class UserFollowFragment : Fragment() {
    private var position = 0
    private var username: String = ""

    private lateinit var binding: FragmentUserFollowBinding
    private val userDetailViewModel by viewModels<UserDetailViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentUserFollowBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        arguments?.let {
            position = it.getInt(ARG_POSITION)
            username = it.getString(ARG_USER_NAME) ?: "Tri"
        }

        userDetailViewModel.getUserFollower(username)
        userDetailViewModel.getUserFollowing(username)

        val layoutManager = LinearLayoutManager(requireActivity())
        binding.recyclerViewUserFollow.layoutManager = layoutManager

        userDetailViewModel.isLoading.observe(viewLifecycleOwner) {
            showLoading(it)
        }

        if(position == 1) {
            userDetailViewModel.isUserFollower.observe(viewLifecycleOwner) {
                val adapter = UserFollowAdapter()
                adapter.submitList(it)
                binding.recyclerViewUserFollow.adapter = adapter
            }
        } else {
            userDetailViewModel.isUserFollowing.observe(viewLifecycleOwner) {
                val adapter = UserFollowAdapter()
                adapter.submitList(it)
                binding.recyclerViewUserFollow.adapter = adapter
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
        const val ARG_USER_NAME = "Tri"
        const val ARG_POSITION = "0"
    }
}
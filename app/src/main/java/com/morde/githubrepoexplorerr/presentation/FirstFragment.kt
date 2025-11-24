package com.morde.githubrepoexplorerr.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.morde.githubrepoexplorerr.databinding.FragmentFirstBinding
import com.morde.githubrepoexplorerr.network.RetrofitClient
import com.morde.githubrepoexplorerr.viewModel.FirstFragmentAdapter
import kotlinx.coroutines.launch

class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: FirstFragmentAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = FirstFragmentAdapter()
        binding.repoRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.repoRecyclerView.adapter = adapter

        binding.button.setOnClickListener {
            val username = binding.editText.text.toString().trim()
            if (username.isEmpty()) {
                Toast.makeText(requireContext(), "Usename or organization name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    val repos = RetrofitClient.api.getUserRepos(username)
                    adapter.submitList(repos)
                } catch (e: Exception) {
                    Toast.makeText(
                        requireContext(),
                        "Error: ${e.message ?: "Unknown error"}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

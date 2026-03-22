package com.example.findme.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.findme.R
import com.example.findme.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()

    private val feedAdapter = FeedAdapter()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerFeed.adapter = feedAdapter
        binding.bottomNav.selectedItemId = R.id.nav_home

        binding.toggleRadius.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (!isChecked) return@addOnButtonCheckedListener
            val km = when (checkedId) {
                R.id.btn_radius_1km -> 1
                R.id.btn_radius_5km -> 5
                R.id.btn_radius_10km -> 10
                R.id.btn_radius_20km -> 20
                else -> return@addOnButtonCheckedListener
            }
            viewModel.setRadiusKm(km)
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.posts.collect { feedAdapter.submitList(it) }
                }
                launch {
                    viewModel.selectedRadiusKm.collect { km ->
                        binding.textRadiusLabel.text = getString(R.string.home_radius_label, km)
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

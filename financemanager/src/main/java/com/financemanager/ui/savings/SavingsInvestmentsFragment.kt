package com.financemanager.ui.savings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.financemanager.databinding.FragmentSavingsInvestmentsBinding

class SavingsInvestmentsFragment : Fragment() {

    private var _binding: FragmentSavingsInvestmentsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: SavingsInvestmentsViewModel by viewModels {
        SavingsInvestmentsViewModelFactory(requireActivity().application)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSavingsInvestmentsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()

        binding.fabAddAccount.setOnClickListener {
            // TODO: Navigate to add account screen
        }
    }

    private fun setupRecyclerView() {
        binding.recyclerViewAccounts.layoutManager = LinearLayoutManager(requireContext())
        // TODO: Set up adapter
    }

    private fun observeViewModel() {
        // TODO: Observe accounts LiveData
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
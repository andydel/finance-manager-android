package com.financemanager.ui.debt

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.financemanager.databinding.FragmentDebtAccountsBinding

class DebtAccountsFragment : Fragment() {

    private var _binding: FragmentDebtAccountsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DebtAccountsViewModel by viewModels {
        DebtAccountsViewModelFactory(requireActivity().application)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDebtAccountsBinding.inflate(inflater, container, false)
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
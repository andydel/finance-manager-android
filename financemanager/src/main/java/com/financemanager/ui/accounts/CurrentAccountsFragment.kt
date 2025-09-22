package com.financemanager.ui.accounts

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.financemanager.databinding.FragmentCurrentAccountsBinding
import com.financemanager.data.entity.AccountType
import com.financemanager.data.entity.Currency
import com.financemanager.ui.shared.AccountAdapter
import com.financemanager.ui.shared.AddAccountDialog

class CurrentAccountsFragment : Fragment() {

    private var _binding: FragmentCurrentAccountsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CurrentAccountsViewModel by viewModels {
        CurrentAccountsViewModelFactory(requireActivity().application)
    }

    private lateinit var accountAdapter: AccountAdapter
    private var currencies: List<Currency> = emptyList()
    private var currentUserId: Long = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCurrentAccountsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()

        binding.fabAddAccount.setOnClickListener {
            showAddAccountDialog()
        }
    }

    private fun setupRecyclerView() {
        accountAdapter = AccountAdapter { account ->
            // TODO: Handle account click (navigate to transactions)
        }
        binding.recyclerViewAccounts.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewAccounts.adapter = accountAdapter
    }

    private fun observeViewModel() {
        viewModel.accounts.observe(viewLifecycleOwner) { accounts ->
            accountAdapter.submitList(accounts)
        }

        viewModel.currencies.observe(viewLifecycleOwner) { currencyList ->
            currencies = currencyList
        }

        viewModel.currentUser.observe(viewLifecycleOwner) { user ->
            currentUserId = user?.id ?: 0
        }
    }

    private fun showAddAccountDialog() {
        if (currencies.isEmpty() || currentUserId == 0L) {
            // Load necessary data first
            return
        }

        val dialog = AddAccountDialog(
            accountType = AccountType.CURRENT,
            currencies = currencies,
            userId = currentUserId
        ) { account ->
            viewModel.addAccount(account)
        }
        dialog.show(parentFragmentManager, "AddAccountDialog")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
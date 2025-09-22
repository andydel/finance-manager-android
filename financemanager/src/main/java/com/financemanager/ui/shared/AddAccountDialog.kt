package com.financemanager.ui.shared

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.financemanager.R
import com.financemanager.data.entity.Account
import com.financemanager.data.entity.AccountType
import com.financemanager.data.entity.Currency
import com.financemanager.databinding.DialogAddAccountBinding
import java.math.BigDecimal

class AddAccountDialog(
    private val accountType: AccountType,
    private val currencies: List<Currency>,
    private val userId: Long,
    private val onAccountAdded: (Account) -> Unit
) : DialogFragment() {

    private var _binding: DialogAddAccountBinding? = null
    private val binding get() = _binding!!

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        _binding = DialogAddAccountBinding.inflate(layoutInflater)

        setupSpinners()

        return AlertDialog.Builder(requireContext())
            .setTitle(getString(R.string.add_account))
            .setView(binding.root)
            .setPositiveButton(getString(R.string.save)) { _, _ ->
                saveAccount()
            }
            .setNegativeButton(getString(R.string.cancel), null)
            .create()
    }

    private fun setupSpinners() {
        val accountTypes = AccountType.values().map { it.name.lowercase().replaceFirstChar { char ->
            if (char.isLowerCase()) char.titlecase() else char.toString()
        } }
        val accountTypeAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            accountTypes
        )
        accountTypeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerAccountType.adapter = accountTypeAdapter
        binding.spinnerAccountType.setSelection(accountType.ordinal)

        val currencyNames = currencies.map { "${it.code} (${it.name})" }
        val currencyAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            currencyNames
        )
        currencyAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCurrency.adapter = currencyAdapter
    }

    private fun saveAccount() {
        val name = binding.editTextAccountName.text?.toString()?.trim()
        val balanceText = binding.editTextOpeningBalance.text?.toString()?.trim()

        if (name.isNullOrEmpty()) {
            binding.editTextAccountName.error = "Account name is required"
            return
        }

        val balance = try {
            BigDecimal(balanceText ?: "0")
        } catch (e: NumberFormatException) {
            BigDecimal.ZERO
        }

        val selectedAccountType = AccountType.values()[binding.spinnerAccountType.selectedItemPosition]
        val selectedCurrency = currencies[binding.spinnerCurrency.selectedItemPosition]

        val account = Account(
            userId = userId,
            name = name,
            type = selectedAccountType,
            currencyCode = selectedCurrency.code,
            openingBalance = balance
        )

        onAccountAdded(account)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
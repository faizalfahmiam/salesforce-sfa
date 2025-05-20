package com.sfasm.ui.salesorder.dialog
import android.app.Dialog
import android.content.Context
import android.view.LayoutInflater
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.ArrayAdapter
import com.sfasm.R

class TypeSelectorDialog(
    context: Context,
    private val types: List<String>,
    private val onConfirm: (selectedType: String, value: String) -> Unit
) {
    private val dialog: Dialog = Dialog(context)

    init {
        val view = LayoutInflater.from(context).inflate(R.layout.dialog_type_selector, null)
        dialog.setContentView(view)
        dialog.window?.setLayout(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.WRAP_CONTENT
        )
        val spinnerType: Spinner = view.findViewById(R.id.spinnerType)
        val etValue: EditText = view.findViewById(R.id.etValue)
        val btnCancel: Button = view.findViewById(R.id.btnCancel)
        val btnConfirm: Button = view.findViewById(R.id.btnConfirm)

        // Set up spinner
        val adapter = ArrayAdapter(context, android.R.layout.simple_spinner_item, types)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerType.adapter = adapter

        // Cancel button
        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        // Confirm button
        btnConfirm.setOnClickListener {
            val selectedType = spinnerType.selectedItem.toString()
            val value = etValue.text.toString()
            onConfirm(selectedType, value)
            dialog.dismiss()
        }
    }

    fun show() {
        dialog.show()
    }
}
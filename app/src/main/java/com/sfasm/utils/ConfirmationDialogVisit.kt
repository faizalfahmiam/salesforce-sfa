package com.sfasm.utils
import android.app.Dialog
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import com.sfasm.R

class ConfirmationDialogVisit(
    context: Context,
    private val title: String,
    private val onYesClicked: () -> Unit,
    private val onNoClicked: () -> Unit
) {
    lateinit var dialog: AlertDialog

    init {
        val view: View = LayoutInflater.from(context).inflate(R.layout.dialog_confirmation_visit, null)
        val tvDialogTitle: TextView = view.findViewById(R.id.tvDialogTitle)
        val btnYes: Button = view.findViewById(R.id.btnYes)
        val btnNo: Button = view.findViewById(R.id.btnNo)

        tvDialogTitle.text = title

        btnYes.setOnClickListener {
            onYesClicked()
            dialog.dismiss()
        }

        btnNo.setOnClickListener {
            onNoClicked()
            dialog.dismiss()
        }

        dialog = AlertDialog.Builder(context)
            .setView(view)
            .setCancelable(false)
            .create()
    }

    fun show() {
        dialog.show()
    }
}
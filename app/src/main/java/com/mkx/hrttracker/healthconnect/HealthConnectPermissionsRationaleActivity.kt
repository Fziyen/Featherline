package com.mkx.hrttracker.healthconnect

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import com.mkx.hrttracker.R

/**
 * Health Connect opens this from the privacy-policy link on its permission
 * screen (ACTION_SHOW_PERMISSIONS_RATIONALE, and VIEW_PERMISSION_USAGE on API 34+
 * through the manifest alias). It shows how the app handles data, as onboarding does.
 */
class HealthConnectPermissionsRationaleActivity : Activity() {
    private var dialog: AlertDialog? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dialog = AlertDialog.Builder(this, android.R.style.Theme_DeviceDefault_Dialog_Alert)
            .setTitle(R.string.onboarding_disclaimer_data_heading)
            .setMessage(R.string.onboarding_disclaimer_data_body)
            .setPositiveButton(android.R.string.ok, null)
            .setOnDismissListener { finish() }
            .show()
    }

    override fun onDestroy() {
        dialog?.setOnDismissListener(null)
        dialog?.dismiss()
        super.onDestroy()
    }
}

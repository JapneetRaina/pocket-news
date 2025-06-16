package com.personal.pocketnews.utils

import android.content.Context
import android.widget.Toast
import androidx.fragment.app.FragmentActivity
import com.personal.pocketnews.R

data class ErrorResponse(val code: Int?, val message: String?)

fun <T> Resource.Error<T>.handleError(context: Context, activity: FragmentActivity?, errorCode: Int?) {
    when (errorCode) {
        ApiConstantStatus.STATUS_BAD -> {
            Toast.makeText(context, R.string.error_bad_request, Toast.LENGTH_SHORT).show()
        }
        ApiConstantStatus.STATUS_BAD1 -> {
            Toast.makeText(context, "URL Not Found", Toast.LENGTH_SHORT).show()
        }
        ApiConstantStatus.STATUS_USER_BLOCKED -> {
//            Utils.sessionExpired(context, activity)
        }
        ApiConstantStatus.STATUS_BAD_SERVER -> {
            Toast.makeText(context, "Server not Responding", Toast.LENGTH_SHORT).show()
        }
        ApiConstantStatus.TIME_OUT -> {
            Toast.makeText(context, "Time Out!", Toast.LENGTH_SHORT).show()
        }
        ApiConstantStatus.SESSION_EXPIRED -> {
//            Utils.sessionExpired(context, activity)
        }
        else -> {
            Toast.makeText(context, message ?: "Unknown error", Toast.LENGTH_SHORT).show()
        }
    }
}

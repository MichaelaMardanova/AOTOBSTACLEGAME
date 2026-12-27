package com.example.obstaclegame.utilities

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import androidx.core.content.ContextCompat
import com.google.android.gms.location.CurrentLocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority

/** Finds where the phone is now. */
class LocationProvider(context: Context) {
    private val context: Context = context.applicationContext
    private val client = LocationServices.getFusedLocationProviderClient(this.context)

    fun hasPermission(): Boolean =
        isGranted(Manifest.permission.ACCESS_FINE_LOCATION) ||
                isGranted(Manifest.permission.ACCESS_COARSE_LOCATION)

    private fun isGranted(permission: String): Boolean =
        ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED

    /** The answer comes later, through onResult. null = the location is unknown. */
    @SuppressLint("MissingPermission") // checked in the first line
    fun getLocation(onResult: (Location?) -> Unit) {
        if (!hasPermission()) {
            onResult(null)
            return
        }
        val request = CurrentLocationRequest.Builder()
            .setPriority(Priority.PRIORITY_HIGH_ACCURACY) // GPS when possible
            .setMaxUpdateAgeMillis(Constants.Location.MAX_AGE)
            .setDurationMillis(Constants.Location.MAX_WAIT)
            .build()
        client.getCurrentLocation(request, null)
            .addOnSuccessListener { location -> onResult(location) }
            .addOnFailureListener { onResult(null) }
    }
}

package ua.danich.composefirebasecodelab

import android.app.Application
import com.google.firebase.FirebaseApp

class ComposeFirebaseApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}

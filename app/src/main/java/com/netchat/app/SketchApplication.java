package com.netchat.app;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import com.google.firebase.database.FirebaseDatabase;

public class SketchApplication extends Application {

    private static SketchApplication instance;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;

        try {
            FirebaseDatabase database = FirebaseDatabase.getInstance();

            // 🔹 Enable offline persistence (ONLY once before any reference call)
            try {
                database.setPersistenceEnabled(true);
                Log.d("Firebase", "Offline persistence enabled globally");
            } catch (Exception e) {
                Log.w("Firebase", "Persistence already enabled");
            }

            // ✅ Updated paths based on your Firebase structure
            String[] paths = {
                    "Chat",
                    "Contas",
                    "Digitando",
                    "Status"
            };

            for (String path : paths) {
                database.getReference(path).keepSynced(true);
            }

            Log.d("Firebase", "All new references set to keepSynced(true)");

        } catch (Exception e) {
            Log.e("FirebaseInit", "Error initializing Firebase: " + e.getMessage());
        }
    }

    public static Context getContext() {
        return instance.getApplicationContext();
    }
}
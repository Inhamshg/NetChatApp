package com.netchat.app; // KENDİ PACKAGE ADINI YAZ

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import android.util.Log;

public class FCMService extends FirebaseMessagingService {
    
    @Override
    public void onNewToken(String token) {
        Log.d("FCM_TOKEN", "Yeni token: " + token);
        // Token değiştiğinde buraya düşer
        // Bu token'ı sunucuna kaydedebilirsin
    }
    
    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        // Bildirim geldiğinde buraya düşer
        
        if (remoteMessage.getNotification() != null) {
            String title = remoteMessage.getNotification().getTitle();
            String body = remoteMessage.getNotification().getBody();
            
            Log.d("FCM_MESSAGE", "Title: " + title + ", Body: " + body);
            
            // Bildirimi göster (isteğe bağlı)
            showNotification(title, body);
        }
        
        // Data payload'ı varsa
        if (remoteMessage.getData().size() > 0) {
            Log.d("FCM_DATA", "Data: " + remoteMessage.getData());
        }
    }
    
    private void showNotification(String title, String body) {
        // Basit bildirim gösterme
        // Gerekirse NotificationManager ile custom bildirim yapabilirsin
    }
}
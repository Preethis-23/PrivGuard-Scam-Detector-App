package com.example.dataleakprevent;

/**
 * Centralized notification management for data leak alerts.
 * Provides professional, styled notifications when leaks are detected.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\bH\u0002J&\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004J.\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019JB\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004J0\u0010 \u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010\u0004J0\u0010#\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\'\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2 = {"Lcom/example/dataleakprevent/NotificationHelper;", "", "()V", "CHANNEL_DESCRIPTION", "", "CHANNEL_ID", "CHANNEL_NAME", "notificationIdCounter", "", "createNotificationChannel", "", "context", "Landroid/content/Context;", "formatBytes", "bytes", "", "getNextNotificationId", "showBroadcastLeakNotification", "appName", "leakType", "details", "showClipboardLeakNotification", "appPackage", "preview", "hasSensitiveData", "", "showMediaLeakNotification", "requested", "uploaded", "totalBytes", "sampleName", "sampleMime", "showNetworkLeakNotification", "bytesTransmitted", "endpoint", "showNotification", "title", "message", "expandedText", "priority", "app_debug"})
public final class NotificationHelper {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_ID = "leak_alerts";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_NAME = "Leak Detection Alerts";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHANNEL_DESCRIPTION = "Notifications when potential data leaks are detected";
    private static int notificationIdCounter = 1000;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.dataleakprevent.NotificationHelper INSTANCE = null;
    
    private NotificationHelper() {
        super();
    }
    
    /**
     * Initialize notification channels (required for Android 8.0+)
     */
    public final void createNotificationChannel(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    /**
     * Show a notification when a clipboard leak is detected.
     */
    public final void showClipboardLeakNotification(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String appName, @org.jetbrains.annotations.NotNull()
    java.lang.String appPackage, @org.jetbrains.annotations.NotNull()
    java.lang.String preview, boolean hasSensitiveData) {
    }
    
    /**
     * Show a notification when a network leak is detected.
     */
    public final void showNetworkLeakNotification(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String appName, @org.jetbrains.annotations.NotNull()
    java.lang.String appPackage, long bytesTransmitted, @org.jetbrains.annotations.Nullable()
    java.lang.String endpoint) {
    }
    
    /**
     * Show a notification when a broadcast leak event is received.
     */
    public final void showBroadcastLeakNotification(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String appName, @org.jetbrains.annotations.NotNull()
    java.lang.String leakType, @org.jetbrains.annotations.NotNull()
    java.lang.String details) {
    }
    
    public final void showMediaLeakNotification(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    java.lang.String appName, int requested, int uploaded, long totalBytes, @org.jetbrains.annotations.Nullable()
    java.lang.String sampleName, @org.jetbrains.annotations.Nullable()
    java.lang.String sampleMime) {
    }
    
    /**
     * Core notification builder and display logic.
     */
    private final void showNotification(android.content.Context context, java.lang.String title, java.lang.String message, java.lang.String expandedText, int priority) {
    }
    
    /**
     * Format bytes to human-readable string (e.g., "1.5 KB", "2.3 MB")
     */
    private final java.lang.String formatBytes(long bytes) {
        return null;
    }
    
    /**
     * Generate unique notification ID to allow stacking
     */
    private final int getNextNotificationId() {
        return 0;
    }
}
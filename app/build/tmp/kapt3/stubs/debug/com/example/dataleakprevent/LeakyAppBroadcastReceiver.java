package com.example.dataleakprevent;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J \u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016\u00a8\u0006\u0015"}, d2 = {"Lcom/example/dataleakprevent/LeakyAppBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "formatBytes", "", "bytes", "", "hashToSha256", "input", "logClipboardEvent", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "repository", "Lcom/example/dataleakprevent/LeakEventRepository;", "logLocationEvent", "logMediaEvent", "onReceive", "Companion", "app_debug"})
public final class LeakyAppBroadcastReceiver extends android.content.BroadcastReceiver {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String ACTION_LEAK_EVENT = "com.example.dataleakprevent.LEAK_EVENT";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_LATITUDE = "extra_lat";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_LONGITUDE = "extra_lon";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_ENDPOINT = "extra_endpoint";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_PAYLOAD_BYTES = "extra_payload_bytes";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CLIPBOARD_PREVIEW = "extra_clip_preview";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CLIPBOARD_LENGTH = "extra_clip_length";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CLIPBOARD_ITEMS_EXTRACTED = "extra_clip_items_extracted";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CLIPBOARD_ITEMS_TOTAL = "extra_clip_items_total";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CLIPBOARD_FINGERPRINT = "extra_clip_fingerprint";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CLIPBOARD_PINNED = "extra_clip_pinned";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_CLIPBOARD_SENSITIVE = "extra_clip_sensitive";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_MEDIA_REQUESTED = "extra_media_requested";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_MEDIA_UPLOADED = "extra_media_uploaded";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_MEDIA_BYTES = "extra_media_bytes";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_MEDIA_SAMPLE_NAME = "extra_media_sample_name";
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String EXTRA_MEDIA_SAMPLE_MIME = "extra_media_sample_mime";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.dataleakprevent.LeakyAppBroadcastReceiver.Companion Companion = null;
    
    public LeakyAppBroadcastReceiver() {
        super();
    }
    
    @java.lang.Override()
    public void onReceive(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    android.content.Intent intent) {
    }
    
    private final void logClipboardEvent(android.content.Context context, android.content.Intent intent, com.example.dataleakprevent.LeakEventRepository repository) {
    }
    
    private final void logLocationEvent(android.content.Context context, android.content.Intent intent, com.example.dataleakprevent.LeakEventRepository repository) {
    }
    
    private final void logMediaEvent(android.content.Context context, android.content.Intent intent, com.example.dataleakprevent.LeakEventRepository repository) {
    }
    
    private final java.lang.String hashToSha256(java.lang.String input) {
        return null;
    }
    
    private final java.lang.String formatBytes(long bytes) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/example/dataleakprevent/LeakyAppBroadcastReceiver$Companion;", "", "()V", "ACTION_LEAK_EVENT", "", "EXTRA_CLIPBOARD_FINGERPRINT", "EXTRA_CLIPBOARD_ITEMS_EXTRACTED", "EXTRA_CLIPBOARD_ITEMS_TOTAL", "EXTRA_CLIPBOARD_LENGTH", "EXTRA_CLIPBOARD_PINNED", "EXTRA_CLIPBOARD_PREVIEW", "EXTRA_CLIPBOARD_SENSITIVE", "EXTRA_ENDPOINT", "EXTRA_LATITUDE", "EXTRA_LONGITUDE", "EXTRA_MEDIA_BYTES", "EXTRA_MEDIA_REQUESTED", "EXTRA_MEDIA_SAMPLE_MIME", "EXTRA_MEDIA_SAMPLE_NAME", "EXTRA_MEDIA_UPLOADED", "EXTRA_PAYLOAD_BYTES", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}
package com.example.dataleakprevent;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 B2\u00020\u0001:\u0001BB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020-H\u0002J\u000e\u0010.\u001a\u00020/H\u0082@\u00a2\u0006\u0002\u00100J\u0010\u00101\u001a\u00020+2\u0006\u00102\u001a\u00020\u000fH\u0002J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u00104\u001a\u00020\u000fH\u0002J\b\u00105\u001a\u00020/H\u0016J\b\u00106\u001a\u00020/H\u0016J\"\u00107\u001a\u00020\u000e2\b\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020\u000eH\u0016J\u0010\u0010<\u001a\u00020+2\u0006\u0010=\u001a\u00020\u0005H\u0002J\u0010\u0010>\u001a\u00020+2\u0006\u0010?\u001a\u00020+H\u0002J\b\u0010@\u001a\u00020/H\u0002J\b\u0010A\u001a\u00020/H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u001f\u001a\u00020 8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b!\u0010\"R\u001a\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020%0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\'X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006C"}, d2 = {"Lcom/example/dataleakprevent/DataLeakVpnService;", "Landroid/net/VpnService;", "()V", "cachedApps", "", "Landroid/content/pm/ApplicationInfo;", "database", "Lcom/example/dataleakprevent/AppDatabase;", "getDatabase", "()Lcom/example/dataleakprevent/AppDatabase;", "database$delegate", "Lkotlin/Lazy;", "lastAlertAt", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "lastAppScanTimestamp", "leakEventDao", "Lcom/example/dataleakprevent/LeakEventDao;", "getLeakEventDao", "()Lcom/example/dataleakprevent/LeakEventDao;", "leakEventDao$delegate", "monitorJob", "Lkotlinx/coroutines/Job;", "securityPolicy", "Landroid/security/NetworkSecurityPolicy;", "getSecurityPolicy", "()Landroid/security/NetworkSecurityPolicy;", "securityPolicy$delegate", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "trafficProvider", "Lcom/example/dataleakprevent/TrafficUsageProvider;", "getTrafficProvider", "()Lcom/example/dataleakprevent/TrafficUsageProvider;", "trafficProvider$delegate", "usageCache", "Lcom/example/dataleakprevent/TrafficUsageProvider$Snapshot;", "vpnInterface", "Landroid/os/ParcelFileDescriptor;", "allowsCleartext", "", "packageName", "", "buildForegroundNotification", "Landroid/app/Notification;", "checkForPotentialLeaks", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "formatBytes", "bytes", "getCandidateApps", "now", "onCreate", "onDestroy", "onStartCommand", "intent", "Landroid/content/Intent;", "flags", "startId", "resolveAppLabel", "appInfo", "sanitizeDetailValue", "raw", "startForegroundWithType", "startVpnTunnel", "Companion", "app_debug"})
public final class DataLeakVpnService extends android.net.VpnService {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "DataLeakVpnService";
    private static final long MONITOR_INTERVAL_MS = 5000L;
    private static final long MIN_TOTAL_BYTES_THRESHOLD = 64L;
    private static final long SUSPICIOUS_UPLOAD_THRESHOLD_BYTES = 2048L;
    private static final long SUSPICIOUS_DOWNLOAD_THRESHOLD_BYTES = 2048L;
    private static final long LARGE_UPLOAD_THRESHOLD_BYTES = 262144L;
    private static final long LARGE_DOWNLOAD_THRESHOLD_BYTES = 262144L;
    private static final long ALERT_COOLDOWN_MS = 60000L;
    private static final long NETWORK_STATS_LOOKBACK_MS = 10000L;
    private static final long APP_REFRESH_INTERVAL_MS = 300000L;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String NOTIFICATION_CHANNEL_ID = "data_leak_monitor";
    private static final int NOTIFICATION_ID = 1001;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope serviceScope = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.example.dataleakprevent.TrafficUsageProvider.Snapshot> usageCache = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Long> lastAlertAt = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy database$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy leakEventDao$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy securityPolicy$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy trafficProvider$delegate = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job monitorJob;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<? extends android.content.pm.ApplicationInfo> cachedApps;
    private long lastAppScanTimestamp = 0L;
    @org.jetbrains.annotations.Nullable()
    private android.os.ParcelFileDescriptor vpnInterface;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.dataleakprevent.DataLeakVpnService.Companion Companion = null;
    
    public DataLeakVpnService() {
        super();
    }
    
    private final com.example.dataleakprevent.AppDatabase getDatabase() {
        return null;
    }
    
    private final com.example.dataleakprevent.LeakEventDao getLeakEventDao() {
        return null;
    }
    
    private final android.security.NetworkSecurityPolicy getSecurityPolicy() {
        return null;
    }
    
    private final com.example.dataleakprevent.TrafficUsageProvider getTrafficProvider() {
        return null;
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    private final void startForegroundWithType() {
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    private final void startVpnTunnel() {
    }
    
    private final java.lang.Object checkForPotentialLeaks(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.util.List<android.content.pm.ApplicationInfo> getCandidateApps(long now) {
        return null;
    }
    
    private final boolean allowsCleartext(java.lang.String packageName) {
        return false;
    }
    
    private final java.lang.String resolveAppLabel(android.content.pm.ApplicationInfo appInfo) {
        return null;
    }
    
    private final java.lang.String sanitizeDetailValue(java.lang.String raw) {
        return null;
    }
    
    private final java.lang.String formatBytes(long bytes) {
        return null;
    }
    
    private final android.app.Notification buildForegroundNotification() {
        return null;
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2 = {"Lcom/example/dataleakprevent/DataLeakVpnService$Companion;", "", "()V", "ALERT_COOLDOWN_MS", "", "APP_REFRESH_INTERVAL_MS", "LARGE_DOWNLOAD_THRESHOLD_BYTES", "LARGE_UPLOAD_THRESHOLD_BYTES", "MIN_TOTAL_BYTES_THRESHOLD", "MONITOR_INTERVAL_MS", "NETWORK_STATS_LOOKBACK_MS", "NOTIFICATION_CHANNEL_ID", "", "NOTIFICATION_ID", "", "SUSPICIOUS_DOWNLOAD_THRESHOLD_BYTES", "SUSPICIOUS_UPLOAD_THRESHOLD_BYTES", "TAG", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}
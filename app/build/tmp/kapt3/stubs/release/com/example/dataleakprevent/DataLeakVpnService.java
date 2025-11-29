package com.example.dataleakprevent;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00020\u0001:\u000289B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010\'\u001a\u00020(H\u0002J\u000e\u0010)\u001a\u00020*H\u0082@\u00a2\u0006\u0002\u0010+J\u0010\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020\u000fH\u0002J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010/\u001a\u00020\u000fH\u0002J\b\u00100\u001a\u00020*H\u0016J\b\u00101\u001a\u00020*H\u0016J\"\u00102\u001a\u00020\u000e2\b\u00103\u001a\u0004\u0018\u0001042\u0006\u00105\u001a\u00020\u000e2\u0006\u00106\u001a\u00020\u000eH\u0016J\b\u00107\u001a\u00020*H\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020 0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006:"}, d2 = {"Lcom/example/dataleakprevent/DataLeakVpnService;", "Landroid/net/VpnService;", "()V", "cachedApps", "", "Landroid/content/pm/ApplicationInfo;", "database", "Lcom/example/dataleakprevent/AppDatabase;", "getDatabase", "()Lcom/example/dataleakprevent/AppDatabase;", "database$delegate", "Lkotlin/Lazy;", "lastAlertAt", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "lastAppScanTimestamp", "leakEventDao", "Lcom/example/dataleakprevent/LeakEventDao;", "getLeakEventDao", "()Lcom/example/dataleakprevent/LeakEventDao;", "leakEventDao$delegate", "monitorJob", "Lkotlinx/coroutines/Job;", "securityPolicy", "Landroid/security/NetworkSecurityPolicy;", "getSecurityPolicy", "()Landroid/security/NetworkSecurityPolicy;", "securityPolicy$delegate", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "usageCache", "Lcom/example/dataleakprevent/DataLeakVpnService$TrafficSnapshot;", "vpnInterface", "Landroid/os/ParcelFileDescriptor;", "allowsCleartext", "", "packageName", "", "buildForegroundNotification", "Landroid/app/Notification;", "checkForPotentialLeaks", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "formatBytes", "bytes", "getCandidateApps", "now", "onCreate", "onDestroy", "onStartCommand", "intent", "Landroid/content/Intent;", "flags", "startId", "startVpnTunnel", "Companion", "TrafficSnapshot", "app_release"})
public final class DataLeakVpnService extends android.net.VpnService {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "DataLeakVpnService";
    private static final long MONITOR_INTERVAL_MS = 5000L;
    private static final long UPLOAD_ALERT_THRESHOLD_BYTES = 524288L;
    private static final long LARGE_UPLOAD_THRESHOLD_BYTES = 2097152L;
    private static final long ALERT_COOLDOWN_MS = 60000L;
    private static final long APP_REFRESH_INTERVAL_MS = 300000L;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String NOTIFICATION_CHANNEL_ID = "data_leak_monitor";
    private static final int NOTIFICATION_ID = 1001;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope serviceScope = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.example.dataleakprevent.DataLeakVpnService.TrafficSnapshot> usageCache = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Long> lastAlertAt = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy database$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy leakEventDao$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy securityPolicy$delegate = null;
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
    
    @java.lang.Override()
    public void onCreate() {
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
    
    private final java.lang.String formatBytes(long bytes) {
        return null;
    }
    
    private final android.app.Notification buildForegroundNotification() {
        return null;
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/example/dataleakprevent/DataLeakVpnService$Companion;", "", "()V", "ALERT_COOLDOWN_MS", "", "APP_REFRESH_INTERVAL_MS", "LARGE_UPLOAD_THRESHOLD_BYTES", "MONITOR_INTERVAL_MS", "NOTIFICATION_CHANNEL_ID", "", "NOTIFICATION_ID", "", "TAG", "UPLOAD_ALERT_THRESHOLD_BYTES", "app_release"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0016"}, d2 = {"Lcom/example/dataleakprevent/DataLeakVpnService$TrafficSnapshot;", "", "txBytes", "", "rxBytes", "timestamp", "(JJJ)V", "getRxBytes", "()J", "getTimestamp", "getTxBytes", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"})
    static final class TrafficSnapshot {
        private final long txBytes = 0L;
        private final long rxBytes = 0L;
        private final long timestamp = 0L;
        
        public TrafficSnapshot(long txBytes, long rxBytes, long timestamp) {
            super();
        }
        
        public final long getTxBytes() {
            return 0L;
        }
        
        public final long getRxBytes() {
            return 0L;
        }
        
        public final long getTimestamp() {
            return 0L;
        }
        
        public final long component1() {
            return 0L;
        }
        
        public final long component2() {
            return 0L;
        }
        
        public final long component3() {
            return 0L;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.dataleakprevent.DataLeakVpnService.TrafficSnapshot copy(long txBytes, long rxBytes, long timestamp) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}
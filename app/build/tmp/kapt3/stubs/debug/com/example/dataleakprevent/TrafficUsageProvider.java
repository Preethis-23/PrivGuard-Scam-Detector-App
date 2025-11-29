package com.example.dataleakprevent;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0004\u0011\u0012\u0013\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J*\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ,\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2 = {"Lcom/example/dataleakprevent/TrafficUsageProvider;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "statsManager", "Landroid/app/usage/NetworkStatsManager;", "computeDelta", "Lcom/example/dataleakprevent/TrafficUsageProvider$Result;", "uid", "", "previous", "Lcom/example/dataleakprevent/TrafficUsageProvider$Snapshot;", "now", "", "windowMs", "queryNetworkStats", "Companion", "Result", "Snapshot", "Source", "app_debug"})
public final class TrafficUsageProvider {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.Nullable()
    private final android.app.usage.NetworkStatsManager statsManager = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "TrafficUsageProvider";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.dataleakprevent.TrafficUsageProvider.Companion Companion = null;
    
    public TrafficUsageProvider(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.example.dataleakprevent.TrafficUsageProvider.Result computeDelta(int uid, @org.jetbrains.annotations.Nullable()
    com.example.dataleakprevent.TrafficUsageProvider.Snapshot previous, long now, long windowMs) {
        return null;
    }
    
    @androidx.annotation.RequiresApi(value = android.os.Build.VERSION_CODES.M)
    private final com.example.dataleakprevent.TrafficUsageProvider.Result queryNetworkStats(int uid, com.example.dataleakprevent.TrafficUsageProvider.Snapshot previous, long now, long windowMs) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/example/dataleakprevent/TrafficUsageProvider$Companion;", "", "()V", "TAG", "", "hasUsageAccess", "", "context", "Landroid/content/Context;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        public final boolean hasUsageAccess(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return false;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0018"}, d2 = {"Lcom/example/dataleakprevent/TrafficUsageProvider$Result;", "", "deltaTx", "", "deltaRx", "snapshot", "Lcom/example/dataleakprevent/TrafficUsageProvider$Snapshot;", "(JJLcom/example/dataleakprevent/TrafficUsageProvider$Snapshot;)V", "getDeltaRx", "()J", "getDeltaTx", "getSnapshot", "()Lcom/example/dataleakprevent/TrafficUsageProvider$Snapshot;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"})
    public static final class Result {
        private final long deltaTx = 0L;
        private final long deltaRx = 0L;
        @org.jetbrains.annotations.Nullable()
        private final com.example.dataleakprevent.TrafficUsageProvider.Snapshot snapshot = null;
        
        public Result(long deltaTx, long deltaRx, @org.jetbrains.annotations.Nullable()
        com.example.dataleakprevent.TrafficUsageProvider.Snapshot snapshot) {
            super();
        }
        
        public final long getDeltaTx() {
            return 0L;
        }
        
        public final long getDeltaRx() {
            return 0L;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.example.dataleakprevent.TrafficUsageProvider.Snapshot getSnapshot() {
            return null;
        }
        
        public final long component1() {
            return 0L;
        }
        
        public final long component2() {
            return 0L;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.example.dataleakprevent.TrafficUsageProvider.Snapshot component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.dataleakprevent.TrafficUsageProvider.Result copy(long deltaTx, long deltaRx, @org.jetbrains.annotations.Nullable()
        com.example.dataleakprevent.TrafficUsageProvider.Snapshot snapshot) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\tH\u00c6\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\tH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006\u001f"}, d2 = {"Lcom/example/dataleakprevent/TrafficUsageProvider$Snapshot;", "", "txBytes", "", "rxBytes", "timestamp", "source", "Lcom/example/dataleakprevent/TrafficUsageProvider$Source;", "samples", "", "(JJJLcom/example/dataleakprevent/TrafficUsageProvider$Source;I)V", "getRxBytes", "()J", "getSamples", "()I", "getSource", "()Lcom/example/dataleakprevent/TrafficUsageProvider$Source;", "getTimestamp", "getTxBytes", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"})
    public static final class Snapshot {
        private final long txBytes = 0L;
        private final long rxBytes = 0L;
        private final long timestamp = 0L;
        @org.jetbrains.annotations.NotNull()
        private final com.example.dataleakprevent.TrafficUsageProvider.Source source = null;
        private final int samples = 0;
        
        public Snapshot(long txBytes, long rxBytes, long timestamp, @org.jetbrains.annotations.NotNull()
        com.example.dataleakprevent.TrafficUsageProvider.Source source, int samples) {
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
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.dataleakprevent.TrafficUsageProvider.Source getSource() {
            return null;
        }
        
        public final int getSamples() {
            return 0;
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
        public final com.example.dataleakprevent.TrafficUsageProvider.Source component4() {
            return null;
        }
        
        public final int component5() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.example.dataleakprevent.TrafficUsageProvider.Snapshot copy(long txBytes, long rxBytes, long timestamp, @org.jetbrains.annotations.NotNull()
        com.example.dataleakprevent.TrafficUsageProvider.Source source, int samples) {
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
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/example/dataleakprevent/TrafficUsageProvider$Source;", "", "(Ljava/lang/String;I)V", "TRAFFIC_STATS", "NETWORK_STATS", "app_debug"})
    public static enum Source {
        /*public static final*/ TRAFFIC_STATS /* = new TRAFFIC_STATS() */,
        /*public static final*/ NETWORK_STATS /* = new NETWORK_STATS() */;
        
        Source() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.example.dataleakprevent.TrafficUsageProvider.Source> getEntries() {
            return null;
        }
    }
}
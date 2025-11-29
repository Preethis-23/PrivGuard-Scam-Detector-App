package com.example.dataleakprevent;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 82\u00020\u0001:\u00018B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\"2\u0006\u0010#\u001a\u00020\u0015H\u0002J\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150%2\b\u0010&\u001a\u0004\u0018\u00010\'H\u0002J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u0015H\u0002J\b\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\u0015H\u0002J\u0012\u0010.\u001a\u00020+2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00101\u001a\u00020+H\u0016J\b\u00102\u001a\u00020+H\u0016J\b\u00103\u001a\u00020+H\u0016J\b\u00104\u001a\u00020+H\u0014J\u0012\u00105\u001a\u00020\u00152\b\u0010-\u001a\u0004\u0018\u00010\u0015H\u0002J\u001c\u00106\u001a\u00020+*\b\u0012\u0004\u0012\u00020\u00150\"2\b\u00107\u001a\u0004\u0018\u00010\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00069"}, d2 = {"Lcom/example/dataleakprevent/DataLeakAccessibilityService;", "Landroid/accessibilityservice/AccessibilityService;", "()V", "clipboardListener", "Landroid/content/ClipboardManager$OnPrimaryClipChangedListener;", "clipboardManager", "Landroid/content/ClipboardManager;", "getClipboardManager", "()Landroid/content/ClipboardManager;", "clipboardManager$delegate", "Lkotlin/Lazy;", "creditCardRegex", "Lkotlin/text/Regex;", "database", "Lcom/example/dataleakprevent/AppDatabase;", "getDatabase", "()Lcom/example/dataleakprevent/AppDatabase;", "database$delegate", "emailRegex", "idTokenRegex", "lastLoggedHash", "", "lastSourcePackage", "leakEventDao", "Lcom/example/dataleakprevent/LeakEventDao;", "getLeakEventDao", "()Lcom/example/dataleakprevent/LeakEventDao;", "leakEventDao$delegate", "mainHandler", "Landroid/os/Handler;", "phoneRegex", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "buildReasonList", "", "text", "extractTextFromExtras", "", "bundle", "Landroid/os/Bundle;", "getAppName", "packageName", "handleClipboardChange", "", "hashToSha256", "value", "onAccessibilityEvent", "event", "Landroid/view/accessibility/AccessibilityEvent;", "onCreate", "onDestroy", "onInterrupt", "onServiceConnected", "sanitizeDetailValue", "addIfUnique", "candidate", "Companion", "app_debug"})
public final class DataLeakAccessibilityService extends android.accessibilityservice.AccessibilityService {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "DataLeakAccService";
    private static final int MIN_TEXT_LENGTH = 6;
    private static final int MAX_PREVIEW_CHARS = 80;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope serviceScope = null;
    @org.jetbrains.annotations.NotNull()
    private final android.os.Handler mainHandler = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy clipboardManager$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy database$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy leakEventDao$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.ClipboardManager.OnPrimaryClipChangedListener clipboardListener = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String lastLoggedHash;
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private volatile java.lang.String lastSourcePackage;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex emailRegex = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex phoneRegex = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex creditCardRegex = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.text.Regex idTokenRegex = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.example.dataleakprevent.DataLeakAccessibilityService.Companion Companion = null;
    
    public DataLeakAccessibilityService() {
        super();
    }
    
    private final android.content.ClipboardManager getClipboardManager() {
        return null;
    }
    
    private final com.example.dataleakprevent.AppDatabase getDatabase() {
        return null;
    }
    
    private final com.example.dataleakprevent.LeakEventDao getLeakEventDao() {
        return null;
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    @java.lang.Override()
    public void onAccessibilityEvent(@org.jetbrains.annotations.Nullable()
    android.view.accessibility.AccessibilityEvent event) {
    }
    
    private final void handleClipboardChange() {
    }
    
    @java.lang.Override()
    public void onInterrupt() {
    }
    
    @java.lang.Override()
    protected void onServiceConnected() {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    private final java.util.List<java.lang.String> buildReasonList(java.lang.String text) {
        return null;
    }
    
    private final java.lang.String sanitizeDetailValue(java.lang.String value) {
        return null;
    }
    
    private final void addIfUnique(java.util.List<java.lang.String> $this$addIfUnique, java.lang.String candidate) {
    }
    
    private final java.util.List<java.lang.String> extractTextFromExtras(android.os.Bundle bundle) {
        return null;
    }
    
    private final java.lang.String hashToSha256(java.lang.String value) {
        return null;
    }
    
    private final java.lang.String getAppName(java.lang.String packageName) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2 = {"Lcom/example/dataleakprevent/DataLeakAccessibilityService$Companion;", "", "()V", "MAX_PREVIEW_CHARS", "", "MIN_TEXT_LENGTH", "TAG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}
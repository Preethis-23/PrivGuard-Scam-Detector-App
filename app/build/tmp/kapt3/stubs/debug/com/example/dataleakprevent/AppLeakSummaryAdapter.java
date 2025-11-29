package com.example.dataleakprevent;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0016\u0017B!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002J\u001c\u0010\u000e\u001a\u00020\b2\n\u0010\u000f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0011H\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2 = {"Lcom/example/dataleakprevent/AppLeakSummaryAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/example/dataleakprevent/LeakMonitorViewModel$AppLeakSummary;", "Lcom/example/dataleakprevent/AppLeakSummaryAdapter$ViewHolder;", "packageManager", "Landroid/content/pm/PackageManager;", "onSummaryClick", "Lkotlin/Function1;", "", "(Landroid/content/pm/PackageManager;Lkotlin/jvm/functions/Function1;)V", "extractDetailValue", "", "details", "key", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "DiffCallback", "ViewHolder", "app_debug"})
public final class AppLeakSummaryAdapter extends androidx.recyclerview.widget.ListAdapter<com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary, com.example.dataleakprevent.AppLeakSummaryAdapter.ViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private final android.content.pm.PackageManager packageManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary, kotlin.Unit> onSummaryClick = null;
    
    public AppLeakSummaryAdapter(@org.jetbrains.annotations.NotNull()
    android.content.pm.PackageManager packageManager, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary, kotlin.Unit> onSummaryClick) {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.example.dataleakprevent.AppLeakSummaryAdapter.ViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.example.dataleakprevent.AppLeakSummaryAdapter.ViewHolder holder, int position) {
    }
    
    private final java.lang.String extractDetailValue(java.lang.String details, java.lang.String key) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u00c2\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/example/dataleakprevent/AppLeakSummaryAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/example/dataleakprevent/LeakMonitorViewModel$AppLeakSummary;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_debug"})
    static final class DiffCallback extends androidx.recyclerview.widget.DiffUtil.ItemCallback<com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary> {
        @org.jetbrains.annotations.NotNull()
        public static final com.example.dataleakprevent.AppLeakSummaryAdapter.DiffCallback INSTANCE = null;
        
        private DiffCallback() {
            super();
        }
        
        @java.lang.Override()
        public boolean areItemsTheSame(@org.jetbrains.annotations.NotNull()
        com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary oldItem, @org.jetbrains.annotations.NotNull()
        com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary newItem) {
            return false;
        }
        
        @java.lang.Override()
        public boolean areContentsTheSame(@org.jetbrains.annotations.NotNull()
        com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary oldItem, @org.jetbrains.annotations.NotNull()
        com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary newItem) {
            return false;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/example/dataleakprevent/AppLeakSummaryAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/example/dataleakprevent/databinding/ItemAppSummaryBinding;", "(Lcom/example/dataleakprevent/AppLeakSummaryAdapter;Lcom/example/dataleakprevent/databinding/ItemAppSummaryBinding;)V", "formatter", "Ljava/text/SimpleDateFormat;", "bind", "", "summary", "Lcom/example/dataleakprevent/LeakMonitorViewModel$AppLeakSummary;", "resolveAppIcon", "Landroid/graphics/drawable/Drawable;", "resolveAppName", "", "app_debug"})
    public final class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.example.dataleakprevent.databinding.ItemAppSummaryBinding binding = null;
        @org.jetbrains.annotations.NotNull()
        private final java.text.SimpleDateFormat formatter = null;
        
        public ViewHolder(@org.jetbrains.annotations.NotNull()
        com.example.dataleakprevent.databinding.ItemAppSummaryBinding binding) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary summary) {
        }
        
        private final java.lang.CharSequence resolveAppName(com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary summary) {
            return null;
        }
        
        private final android.graphics.drawable.Drawable resolveAppIcon(com.example.dataleakprevent.LeakMonitorViewModel.AppLeakSummary summary) {
            return null;
        }
    }
}
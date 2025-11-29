package com.example.dataleakprevent;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0086@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\nR\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2 = {"Lcom/example/dataleakprevent/LeakEventRepository;", "", "leakEventDao", "Lcom/example/dataleakprevent/LeakEventDao;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lcom/example/dataleakprevent/LeakEventDao;Lkotlinx/coroutines/CoroutineScope;)V", "allEvents", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/dataleakprevent/LeakEvent;", "getAllEvents", "()Lkotlinx/coroutines/flow/Flow;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logEvent", "", "event", "app_release"})
public final class LeakEventRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.dataleakprevent.LeakEventDao leakEventDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.example.dataleakprevent.LeakEvent>> allEvents = null;
    
    public LeakEventRepository(@org.jetbrains.annotations.NotNull()
    com.example.dataleakprevent.LeakEventDao leakEventDao, @org.jetbrains.annotations.NotNull()
    kotlinx.coroutines.CoroutineScope scope) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.dataleakprevent.LeakEvent>> getAllEvents() {
        return null;
    }
    
    public final void logEvent(@org.jetbrains.annotations.NotNull()
    com.example.dataleakprevent.LeakEvent event) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getAllEvents(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.example.dataleakprevent.LeakEvent>> $completion) {
        return null;
    }
}
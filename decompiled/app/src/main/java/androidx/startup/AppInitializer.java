package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.tracing.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class AppInitializer {
    private static final String SECTION_NAME = "Startup";
    private static volatile AppInitializer sInstance;
    private static final Object sLock = new Object();
    final Context mContext;
    final Set<Class<? extends Initializer<?>>> mDiscovered = new HashSet();
    final Map<Class<?>, Object> mInitialized = new HashMap();

    AppInitializer(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public static AppInitializer getInstance(Context context) {
        if (sInstance == null) {
            synchronized (sLock) {
                if (sInstance == null) {
                    sInstance = new AppInitializer(context);
                }
            }
        }
        return sInstance;
    }

    public <T> T initializeComponent(Class<? extends Initializer<T>> cls) {
        return (T) doInitialize(cls, new HashSet());
    }

    public boolean isEagerlyInitialized(Class<? extends Initializer<?>> cls) {
        return this.mDiscovered.contains(cls);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e A[Catch: all -> 0x0089, TRY_LEAVE, TryCatch #1 {all -> 0x0089, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0016, B:11:0x001e, B:24:0x0062, B:25:0x0067, B:26:0x0068, B:30:0x0073, B:31:0x0088, B:13:0x0022, B:15:0x0036, B:16:0x003a, B:18:0x0040, B:20:0x004e, B:21:0x0052), top: B:40:0x0009, outer: #2, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0036 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:13:0x0022, B:15:0x0036, B:16:0x003a, B:18:0x0040, B:20:0x004e, B:21:0x0052), top: B:38:0x0022, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0040 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:13:0x0022, B:15:0x0036, B:16:0x003a, B:18:0x0040, B:20:0x004e, B:21:0x0052), top: B:38:0x0022, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0068 A[Catch: all -> 0x0089, TRY_LEAVE, TryCatch #1 {all -> 0x0089, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0016, B:11:0x001e, B:24:0x0062, B:25:0x0067, B:26:0x0068, B:30:0x0073, B:31:0x0088, B:13:0x0022, B:15:0x0036, B:16:0x003a, B:18:0x0040, B:20:0x004e, B:21:0x0052), top: B:40:0x0009, outer: #2, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0073 A[Catch: all -> 0x0089, TRY_ENTER, TryCatch #1 {all -> 0x0089, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0016, B:11:0x001e, B:24:0x0062, B:25:0x0067, B:26:0x0068, B:30:0x0073, B:31:0x0088, B:13:0x0022, B:15:0x0036, B:16:0x003a, B:18:0x0040, B:20:0x004e, B:21:0x0052), top: B:40:0x0009, outer: #2, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x004e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0016 A[Catch: all -> 0x0089, TryCatch #1 {all -> 0x0089, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0016, B:11:0x001e, B:24:0x0062, B:25:0x0067, B:26:0x0068, B:30:0x0073, B:31:0x0088, B:13:0x0022, B:15:0x0036, B:16:0x003a, B:18:0x0040, B:20:0x004e, B:21:0x0052), top: B:40:0x0009, outer: #2, inners: #0 }] */
    <T> T doInitialize(Class<? extends Initializer<?>> cls, Set<Class<?>> set) {
        T t;
        List<Class<? extends Initializer<?>>> listDependencies;
        synchronized (sLock) {
            if (Trace.isEnabled()) {
                try {
                    Trace.beginSection(cls.getSimpleName());
                    if (!set.contains(cls)) {
                        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
                    }
                    if (!this.mInitialized.containsKey(cls)) {
                        set.add(cls);
                        try {
                            Initializer<?> initializerNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                            listDependencies = initializerNewInstance.dependencies();
                            if (!listDependencies.isEmpty()) {
                                for (Class<? extends Initializer<?>> cls2 : listDependencies) {
                                    if (!this.mInitialized.containsKey(cls2)) {
                                        doInitialize(cls2, set);
                                    }
                                }
                            }
                            t = (T) initializerNewInstance.create(this.mContext);
                            set.remove(cls);
                            this.mInitialized.put(cls, t);
                        } catch (Throwable th) {
                            throw new StartupException(th);
                        }
                    } else {
                        t = (T) this.mInitialized.get(cls);
                    }
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            } else {
                if (!set.contains(cls)) {
                    throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
                }
                if (!this.mInitialized.containsKey(cls)) {
                    set.add(cls);
                    Initializer<?> initializerNewInstance2 = cls.getDeclaredConstructor(null).newInstance(null);
                    listDependencies = initializerNewInstance2.dependencies();
                    if (!listDependencies.isEmpty()) {
                        while (r2.hasNext()) {
                            if (!this.mInitialized.containsKey(cls2)) {
                                doInitialize(cls2, set);
                            }
                        }
                    }
                    t = (T) initializerNewInstance2.create(this.mContext);
                    set.remove(cls);
                    this.mInitialized.put(cls, t);
                } else {
                    t = (T) this.mInitialized.get(cls);
                }
                Trace.endSection();
            }
            throw th;
        }
        return t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void discoverAndInitialize() {
        try {
            try {
                Trace.beginSection(SECTION_NAME);
                Bundle bundle = this.mContext.getPackageManager().getProviderInfo(new ComponentName(this.mContext.getPackageName(), InitializationProvider.class.getName()), 128).metaData;
                String string = this.mContext.getString(R.string.androidx_startup);
                if (bundle != null) {
                    HashSet hashSet = new HashSet();
                    for (String str : bundle.keySet()) {
                        if (string.equals(bundle.getString(str, null))) {
                            Class<?> cls = Class.forName(str);
                            if (Initializer.class.isAssignableFrom(cls)) {
                                this.mDiscovered.add((Class<? extends Initializer<?>>) cls);
                                doInitialize(cls, hashSet);
                            } else {
                                continue;
                            }
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException e) {
            throw new StartupException(e);
        }
    }
}

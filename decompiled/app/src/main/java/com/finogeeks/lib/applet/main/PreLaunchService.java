package com.finogeeks.lib.applet.main;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: PreLaunchService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001:\u0006\u0010\u0011\u0012\u0013\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J)\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/finogeeks/lib/applet/main/PreLaunchService;", "Landroid/app/Service;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "Companion", "PreLaunchService0", "PreLaunchService1", "PreLaunchService2", "PreLaunchService3", "PreLaunchService4", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class PreLaunchService extends Service {
    public static final b c = new b(null);
    private static final Lazy b = LazyKt.lazy(a.b);

    /* JADX INFO: compiled from: PreLaunchService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/finogeeks/lib/applet/main/PreLaunchService$PreLaunchService0;", "Lcom/finogeeks/lib/applet/main/PreLaunchService;", "()V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class PreLaunchService0 extends PreLaunchService {
    }

    /* JADX INFO: compiled from: PreLaunchService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/finogeeks/lib/applet/main/PreLaunchService$PreLaunchService1;", "Lcom/finogeeks/lib/applet/main/PreLaunchService;", "()V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class PreLaunchService1 extends PreLaunchService {
    }

    /* JADX INFO: compiled from: PreLaunchService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/finogeeks/lib/applet/main/PreLaunchService$PreLaunchService2;", "Lcom/finogeeks/lib/applet/main/PreLaunchService;", "()V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class PreLaunchService2 extends PreLaunchService {
    }

    /* JADX INFO: compiled from: PreLaunchService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/finogeeks/lib/applet/main/PreLaunchService$PreLaunchService3;", "Lcom/finogeeks/lib/applet/main/PreLaunchService;", "()V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class PreLaunchService3 extends PreLaunchService {
    }

    /* JADX INFO: compiled from: PreLaunchService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/finogeeks/lib/applet/main/PreLaunchService$PreLaunchService4;", "Lcom/finogeeks/lib/applet/main/PreLaunchService;", "()V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class PreLaunchService4 extends PreLaunchService {
    }

    /* JADX INFO: compiled from: PreLaunchService.kt */
    public static final class b {
        static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "preLaunchServiceClassList", "getPreLaunchServiceClassList()Ljava/util/List;"))};

        private b() {
        }

        public final List<Class<? extends PreLaunchService>> a() {
            Lazy lazy = PreLaunchService.b;
            b bVar = PreLaunchService.c;
            KProperty kProperty = a[0];
            return (List) lazy.getValue();
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        FLog.d$default("PreLaunchService", getClass().getSimpleName() + " onBind", null, 4, null);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        FLog.d$default("PreLaunchService", getClass().getSimpleName() + " onCreate", null, 4, null);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        FLog.d$default("PreLaunchService", getClass().getSimpleName() + " onStartCommand", null, 4, null);
        return 2;
    }

    /* JADX INFO: compiled from: PreLaunchService.kt */
    static final class a extends Lambda implements Function0<List<? extends Class<? extends PreLaunchService>>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends Class<? extends PreLaunchService>> invoke() {
            return CollectionsKt.listOf((Object[]) new Class[]{PreLaunchService0.class, PreLaunchService1.class, PreLaunchService2.class, PreLaunchService3.class, PreLaunchService4.class});
        }
    }
}

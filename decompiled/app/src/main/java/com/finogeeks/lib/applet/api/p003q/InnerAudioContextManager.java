package com.finogeeks.lib.applet.api.p003q;

import com.finogeeks.lib.applet.main.host.Host;
import com.umeng.analytics.AnalyticsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: InnerAudioContextManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J[\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010!\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\"\u001a\u00020\u000fJ\u000e\u0010#\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011JW\u0010$\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u0014J\u000e\u0010*\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006+"}, d2 = {"Lcom/finogeeks/lib/applet/api/media/InnerAudioContextManager;", "", "innerAudioContextModule", "Lcom/finogeeks/lib/applet/api/media/InnerAudioContextModule;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/api/media/InnerAudioContextModule;Lcom/finogeeks/lib/applet/main/host/Host;)V", "innerAudioContexts", "", "Lcom/finogeeks/lib/applet/api/media/InnerAudioContext;", "getInnerAudioContexts", "()Ljava/util/List;", "innerAudioContexts$delegate", "Lkotlin/Lazy;", "create", "", "id", "", "src", AnalyticsConfig.RTD_START_TIME, "", "autoPlay", "", "loop", "volume", "", "playbackRate", "maxDuration", "", "callback", "Lcom/finogeeks/lib/applet/api/media/InnerAudioContext$Callback;", "(Ljava/lang/String;Ljava/lang/String;DZZFFLjava/lang/Long;Lcom/finogeeks/lib/applet/api/media/InnerAudioContext$Callback;)V", "destroy", "find", "onDestroy", "pause", "play", "isPlayMethod", "(Ljava/lang/String;Ljava/lang/String;ZZDZFFLjava/lang/Long;)V", "remove", "seek", "position", "stop", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class InnerAudioContextManager {
    static final /* synthetic */ KProperty[] d = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(InnerAudioContextManager.class), "innerAudioContexts", "getInnerAudioContexts()Ljava/util/List;"))};
    private final Lazy a;
    private final InnerAudioContextModule b;
    private final Host c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.g$a */
    /* JADX INFO: compiled from: InnerAudioContextManager.kt */
    static final class a extends Lambda implements Function1<InnerAudioContext, Boolean> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(1);
            this.b = str;
        }

        public final boolean a(InnerAudioContext innerAudioContext) {
            Intrinsics.checkParameterIsNotNull(innerAudioContext, "innerAudioContext");
            return Intrinsics.areEqual(innerAudioContext.getX(), this.b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(InnerAudioContext innerAudioContext) {
            return Boolean.valueOf(a(innerAudioContext));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.g$b */
    /* JADX INFO: compiled from: InnerAudioContextManager.kt */
    static final class b extends Lambda implements Function0<List<InnerAudioContext>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<InnerAudioContext> invoke() {
            return new ArrayList();
        }
    }

    public InnerAudioContextManager(InnerAudioContextModule innerAudioContextModule, Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = innerAudioContextModule;
        this.c = host;
        this.a = LazyKt.lazy(b.b);
    }

    private final List<InnerAudioContext> b() {
        Lazy lazy = this.a;
        KProperty kProperty = d[0];
        return (List) lazy.getValue();
    }

    public final InnerAudioContext b(String id) {
        Object next;
        Intrinsics.checkParameterIsNotNull(id, "id");
        Iterator<T> it = b().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((InnerAudioContext) next).getX(), id)) {
                return (InnerAudioContext) next;
            }
        }
        next = null;
        return (InnerAudioContext) next;
    }

    public final void c(String id) {
        Object next;
        Intrinsics.checkParameterIsNotNull(id, "id");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((InnerAudioContext) next).getX(), id));
        InnerAudioContext innerAudioContext = (InnerAudioContext) next;
        if (innerAudioContext != null) {
            innerAudioContext.a(true);
        }
    }

    public final void d(String id) {
        Object next;
        Intrinsics.checkParameterIsNotNull(id, "id");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((InnerAudioContext) next).getX(), id));
        InnerAudioContext innerAudioContext = (InnerAudioContext) next;
        if (innerAudioContext != null) {
            innerAudioContext.c();
            b().remove(innerAudioContext);
        }
    }

    public final void e(String id) {
        Object next;
        Intrinsics.checkParameterIsNotNull(id, "id");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((InnerAudioContext) next).getX(), id));
        InnerAudioContext innerAudioContext = (InnerAudioContext) next;
        if (innerAudioContext != null) {
            innerAudioContext.c();
        }
    }

    public final void a(String id, String src, double d2, boolean z, boolean z2, float f, float f2, Long l, InnerAudioContext.a aVar) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(src, "src");
        List<InnerAudioContext> listB = b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (Intrinsics.areEqual(((InnerAudioContext) obj).getX(), id)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InnerAudioContext) it.next()).a();
        }
        CollectionsKt.removeAll((List) b(), (Function1) new a(id));
        b().add(new InnerAudioContext(this.b, this.c.getL(), this.c, id, src, d2, false, z, z2, f, f2, l, aVar));
    }

    public final void a(String id, String src, boolean z, boolean z2, double d2, boolean z3, float f, float f2, Long l) {
        Object next;
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(src, "src");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((InnerAudioContext) next).getX(), id));
        InnerAudioContext innerAudioContext = (InnerAudioContext) next;
        if (innerAudioContext != null) {
            innerAudioContext.a(src, z, z2, d2, z3, f, f2, l);
        }
    }

    public final void a(String id, double d2) {
        Object next;
        Intrinsics.checkParameterIsNotNull(id, "id");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((InnerAudioContext) next).getX(), id));
        InnerAudioContext innerAudioContext = (InnerAudioContext) next;
        if (innerAudioContext != null) {
            innerAudioContext.a(true, d2, true);
        }
    }

    public final void a(String id) {
        Object next;
        Intrinsics.checkParameterIsNotNull(id, "id");
        Iterator<T> it = b().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((InnerAudioContext) next).getX(), id));
        InnerAudioContext innerAudioContext = (InnerAudioContext) next;
        if (innerAudioContext != null) {
            innerAudioContext.a();
            b().remove(innerAudioContext);
        }
    }

    public final void a() {
        Iterator<T> it = b().iterator();
        while (it.hasNext()) {
            ((InnerAudioContext) it.next()).a();
        }
    }
}

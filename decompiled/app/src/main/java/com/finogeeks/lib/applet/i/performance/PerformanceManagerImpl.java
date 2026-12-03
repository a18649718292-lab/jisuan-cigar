package com.finogeeks.lib.applet.i.performance;

import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.sdk.api.IAppletPerformanceManager;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.huawei.hms.network.embedded.k;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.i.i.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PerformanceManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\nR\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u0016\u0010\u0014\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"¨\u0006%"}, d2 = {"Lcom/finogeeks/lib/applet/modules/performance/PerformanceManagerImpl;", "Lcom/finogeeks/lib/applet/sdk/api/IAppletPerformanceManager;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "Lcom/finogeeks/lib/applet/sdk/model/Performance;", "performance", "", "traceEventStart", "(Lcom/finogeeks/lib/applet/sdk/model/Performance;)V", "traceEventEnd", "addPerformance", "", "getPerformanceList", "()Ljava/util/List;", "", k.g, "", "entryTypes", "enablePerformanceObserver", "(ZLjava/util/List;)V", "", "bufferSize", "setPerformanceBufferSize", "(I)V", "onPerformanceObserver", "I", "Z", "Lcom/finogeeks/lib/applet/main/host/Host;", "observerEntryTypes", "Ljava/util/List;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "performances", "Ljava/util/concurrent/CopyOnWriteArrayList;", "startEvents", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PerformanceManagerImpl implements IAppletPerformanceManager {
    private final CopyOnWriteArrayList<Performance> a;
    private final CopyOnWriteArrayList<Performance> b;
    private boolean c;
    private List<String> d;
    private int e;
    private final Host f;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.i.a$a */
    /* JADX INFO: compiled from: PerformanceManagerImpl.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.i.a$b */
    /* JADX INFO: compiled from: PerformanceManagerImpl.kt */
    static final class b extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.IntRef b;
        final /* synthetic */ PerformanceManagerImpl c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.IntRef intRef, PerformanceManagerImpl performanceManagerImpl, Performance performance) {
            super(0);
            this.b = intRef;
            this.c = performanceManagerImpl;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (!(!this.c.a.isEmpty()) || this.b.element < this.c.e) {
                return;
            }
            if (!((Performance) this.c.a.remove(0)).isInnerEntry()) {
                this.b.element--;
            }
            invoke2();
        }
    }

    static {
        new a(null);
    }

    public PerformanceManagerImpl(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.f = host;
        this.a = new CopyOnWriteArrayList<>();
        this.b = new CopyOnWriteArrayList<>();
        this.e = 30;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    @Override // com.finogeeks.lib.applet.sdk.api.IAppletPerformanceManager
    public void addPerformance(Performance performance) {
        String str;
        Intrinsics.checkParameterIsNotNull(performance, "performance");
        Long lazyLoadTime = performance.getLazyLoadTime();
        if (lazyLoadTime != null) {
            str = " lazyLoadTime:" + lazyLoadTime.longValue();
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        FLog.d$default("PerformanceManagerImpl", "addPerformance: " + performance.getEntryType() + ' ' + performance.getName() + ' ' + performance.getDuration() + str, null, 4, null);
        synchronized (this.a) {
            if ((!this.a.isEmpty()) && !performance.isInnerEntry()) {
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = 0;
                Iterator<T> it = this.a.iterator();
                while (it.hasNext()) {
                    if (!((Performance) it.next()).isInnerEntry()) {
                        intRef.element++;
                    }
                }
                new b(intRef, this, performance).invoke2();
            }
            this.a.add(performance);
        }
        com.finogeeks.lib.applet.modules.log_delegate.a.b.a(this.f.getC(), performance);
        a(performance);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletPerformanceManager
    public void enablePerformanceObserver(boolean enable, List<String> entryTypes) {
        Intrinsics.checkParameterIsNotNull(entryTypes, "entryTypes");
        this.c = enable;
        this.d = entryTypes;
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletPerformanceManager
    public List<Performance> getPerformanceList() {
        return CollectionsKt.toList(this.a);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletPerformanceManager
    public void setPerformanceBufferSize(int bufferSize) {
        this.e = bufferSize;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    @Override // com.finogeeks.lib.applet.sdk.api.IAppletPerformanceManager
    public void traceEventEnd(Performance performance) {
        Object next;
        String str;
        Intrinsics.checkParameterIsNotNull(performance, "performance");
        Iterator<T> it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Performance performance2 = (Performance) next;
            if (Intrinsics.areEqual(performance2.getEntryType(), performance.getEntryType()) && Intrinsics.areEqual(performance2.getName(), performance.getName()) && (performance.getTag() == null || Intrinsics.areEqual(performance2.getTag(), performance.getTag()))) {
                break;
            }
        }
        Performance performance3 = (Performance) next;
        if (performance3 != null) {
            Long startTime = performance.getStartTime();
            long jLongValue = startTime != null ? startTime.longValue() : 0L;
            Long startTime2 = performance3.getStartTime();
            performance.setDuration(Long.valueOf(jLongValue - (startTime2 != null ? startTime2.longValue() : 0L)));
            performance.setStartTime(performance3.getStartTime());
            if (Intrinsics.areEqual(performance.getEntryType(), "navigation") && Intrinsics.areEqual(performance.getName(), Performance.EntryName.ROUTE)) {
                performance.setReferrerPageId(performance3.getReferrerPageId());
                performance.setReferrerPath(performance3.getReferrerPath());
            }
            this.b.remove(performance3);
        }
        Long lazyLoadTime = performance.getLazyLoadTime();
        if (lazyLoadTime != null) {
            str = " lazyLoadTime:" + lazyLoadTime.longValue();
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        FLog.d$default("PerformanceManagerImpl", "trace event end: " + performance.getEntryType() + ' ' + performance.getName() + ' ' + performance.getDuration() + str, null, 4, null);
        addPerformance(performance);
    }

    @Override // com.finogeeks.lib.applet.sdk.api.IAppletPerformanceManager
    public void traceEventStart(Performance performance) {
        Intrinsics.checkParameterIsNotNull(performance, "performance");
        FLog.d$default("PerformanceManagerImpl", "trace event start: " + performance.getEntryType() + ' ' + performance.getName() + ' ' + performance.getStartTime(), null, 4, null);
        this.b.add(performance);
    }

    private final void a(Performance performance) {
        if (this.c && !performance.isInnerEntry()) {
            List<String> list = this.d;
            if (list == null || !(!list.isEmpty()) || CollectionsKt.contains(list, performance.getEntryType())) {
                HostBase.sendToServiceJSBridge$default(this.f, "onPerformanceObserver", "{\"data\":[" + CommonKt.getGSon().toJson(performance) + "]}", null, null, 12, null);
            }
        }
    }
}

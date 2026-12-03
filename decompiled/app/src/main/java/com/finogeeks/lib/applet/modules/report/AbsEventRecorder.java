package com.finogeeks.lib.applet.modules.report;

import android.app.Activity;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.ComponentHostManager;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.model.AccessExceptionEvent;
import com.finogeeks.lib.applet.modules.report.model.AppletCloseEvent;
import com.finogeeks.lib.applet.modules.report.model.AppletStartFailEvent;
import com.finogeeks.lib.applet.modules.report.model.Event;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AbsEventRecorder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Ja\u0010\u000e\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062:\u0010\r\u001a6\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0005\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\bH\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J_\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062:\u0010\r\u001a6\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0005\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\bH\u0002¢\u0006\u0004\b\u0018\u0010\u000fJS\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042:\u0010\r\u001a6\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0005\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\f0\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR?\u0010\"\u001a&\u0012\u0004\u0012\u00020\u0014\u0012\u001c\u0012\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u001cj\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006`\u001d0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/AbsEventRecorder;", "Lcom/finogeeks/lib/applet/modules/report/IEventRecorder;", "<init>", "()V", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/modules/report/model/Event;", "event", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "someEvent", "", "record", "checkRecordEvent", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/modules/report/model/Event;Lkotlin/jvm/functions/Function2;)V", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "fillEventInfo", "(Lcom/finogeeks/lib/applet/modules/report/model/Event;Lcom/finogeeks/lib/applet/client/FinAppInfo;)Lcom/finogeeks/lib/applet/modules/report/model/Event;", "", "appId", "getHost", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/main/host/Host;", "recordEvent", "recordPendingEvents", "(Lcom/finogeeks/lib/applet/main/host/Host;Lkotlin/jvm/functions/Function2;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "pendingRecordEvents$delegate", "Lkotlin/Lazy;", "getPendingRecordEvents", "()Ljava/util/concurrent/ConcurrentHashMap;", "pendingRecordEvents", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class AbsEventRecorder implements IEventRecorder {
    static final /* synthetic */ KProperty[] b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(AbsEventRecorder.class), "pendingRecordEvents", "getPendingRecordEvents()Ljava/util/concurrent/ConcurrentHashMap;"))};
    private final Lazy a = LazyKt.lazy(b.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.a$a */
    /* JADX INFO: compiled from: AbsEventRecorder.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.a$b */
    /* JADX INFO: compiled from: AbsEventRecorder.kt */
    static final class b extends Lambda implements Function0<ConcurrentHashMap<String, ArrayList<Event<?>>>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ConcurrentHashMap<String, ArrayList<Event<?>>> invoke() {
            return new ConcurrentHashMap<>();
        }
    }

    static {
        new a(null);
    }

    private final ConcurrentHashMap<String, ArrayList<Event<?>>> a() {
        Lazy lazy = this.a;
        KProperty kProperty = b[0];
        return (ConcurrentHashMap) lazy.getValue();
    }

    private final void b(Host host, Event<?> event, Function2<? super Host, ? super Event<?>, Unit> function2) {
        try {
            if (!(event instanceof AppletCloseEvent) && !(event instanceof AppletStartFailEvent) && !(event instanceof AccessExceptionEvent)) {
                if (host.getC().hasAppletBasicInfo()) {
                    a(host, function2);
                    function2.invoke(host, a(event, host.getC()));
                    return;
                }
                synchronized (this) {
                    ArrayList<Event<?>> arrayList = a().get(event.getApplet_id());
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        a().put(event.getApplet_id(), arrayList);
                    }
                    arrayList.add(event);
                }
                return;
            }
            a(host, function2);
            function2.invoke(host, a(event, host.getC()));
        } catch (Exception e) {
            e.printStackTrace();
            FLog.w("AbsEventRecorder", "record error", e);
        }
    }

    protected final Host a(String appId) {
        AppHost appHostA;
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Activity appletActivity = FinAppEnv.INSTANCE.getAppletActivity(appId);
        if (!(appletActivity instanceof FinAppHomeActivity)) {
            appletActivity = null;
        }
        FinAppHomeActivity finAppHomeActivity = (FinAppHomeActivity) appletActivity;
        return (finAppHomeActivity == null || (appHostA = finAppHomeActivity.a()) == null) ? ComponentHostManager.d.a(appId) : appHostA;
    }

    protected final void a(Host host, Event<?> event, Function2<? super Host, ? super Event<?>, Unit> record) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(record, "record");
        if (host != null) {
            FinAppInfo c = host.getC();
            if (!Intrinsics.areEqual(c.getAppType(), "release")) {
                return;
            }
            if (c.getFinStoreConfig().isOffline() && host.getFinAppConfig().getEventReportHandler() == null) {
                return;
            }
            b(host, event, record);
        }
    }

    private final void a(Host host, Function2<? super Host, ? super Event<?>, Unit> function2) {
        List list;
        if (!a().isEmpty()) {
            FinAppInfo c = host.getC();
            synchronized (this) {
                ArrayList<Event<?>> arrayListRemove = a().remove(host.getAppId());
                list = arrayListRemove != null ? CollectionsKt.toList(arrayListRemove) : null;
                Unit unit = Unit.INSTANCE;
            }
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    function2.invoke(host, a((Event<?>) it.next(), c));
                }
            }
        }
    }

    private final Event<?> a(Event<?> event, FinAppInfo finAppInfo) {
        if (event.getApplet_ver() == null) {
            event.setApplet_ver(finAppInfo.getAppVersion());
            event.setApplet_sequence(finAppInfo.getSequence());
        }
        if (event.getOrgan_id() == null) {
            event.set_gray(finAppInfo.isGrayVersion());
        }
        if (event.getBasic_pack_version() == null) {
            event.setBasic_pack_version(finAppInfo.getFrameworkVersion());
        }
        if (event.getOrgan_id() == null) {
            event.setOrgan_id(finAppInfo.getGroupId());
        }
        return event;
    }
}

package com.finogeeks.lib.applet.i.profiler;

import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.event.AppletEvent;
import com.finogeeks.lib.applet.modules.ext.j;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.f;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.i.j.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletPerformanceProfiler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ?\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0007\u0010\u0013RG\u0010\u001b\u001a.\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00150\u0014j\u0016\u0012\u0004\u0012\u00020\t\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0015`\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/finogeeks/lib/applet/modules/profiler/FinAppletPerformanceProfiler;", "", "<init>", "()V", "Lcom/finogeeks/lib/applet/main/event/AppletEvent;", "appletEvent", "", "trace", "(Lcom/finogeeks/lib/applet/main/event/AppletEvent;)V", "", "packName", "(Lcom/finogeeks/lib/applet/main/event/AppletEvent;Ljava/lang/String;)V", "appId", "", f.ax, "lastEvent", "", "timestamp", "stage", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLjava/lang/String;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "appletEvents$delegate", "Lkotlin/Lazy;", "getAppletEvents", "()Ljava/util/HashMap;", "appletEvents", "Ljava/text/SimpleDateFormat;", "format$delegate", "getFormat", "()Ljava/text/SimpleDateFormat;", "format", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppletPerformanceProfiler {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletPerformanceProfiler.class), "appletEvents", "getAppletEvents()Ljava/util/HashMap;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletPerformanceProfiler.class), "format", "getFormat()Ljava/text/SimpleDateFormat;"))};
    private final Lazy a = LazyKt.lazy(b.b);
    private final Lazy b = LazyKt.lazy(c.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.j.a$a */
    /* JADX INFO: compiled from: FinAppletPerformanceProfiler.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.j.a$b */
    /* JADX INFO: compiled from: FinAppletPerformanceProfiler.kt */
    static final class b extends Lambda implements Function0<HashMap<String, List<AppletEvent>>> {
        public static final b b = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, List<AppletEvent>> invoke() {
            return new HashMap<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.j.a$c */
    /* JADX INFO: compiled from: FinAppletPerformanceProfiler.kt */
    static final class c extends Lambda implements Function0<SimpleDateFormat> {
        public static final c b = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final SimpleDateFormat invoke() {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.getDefault());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.j.a$d */
    /* JADX INFO: compiled from: FinAppletPerformanceProfiler.kt */
    static final class d extends Lambda implements Function1<AppletEvent, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, String str2, String str3, long j) {
            super(1);
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = j;
        }

        public final void a(AppletEvent event) {
            Intrinsics.checkParameterIsNotNull(event, "event");
            if (Intrinsics.areEqual(this.b, event.getB())) {
                FLog.d$default("AppletPerformance", this.c + " " + this.d + " cost time : " + (this.e - event.getC()), null, 4, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppletEvent appletEvent) {
            a(appletEvent);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.j.a$e */
    /* JADX INFO: compiled from: FinAppletPerformanceProfiler.kt */
    static final class e extends Lambda implements Function1<AppletEvent, Unit> {
        public static final e b = new e();

        e() {
            super(1);
        }

        public final void a(AppletEvent it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AppletEvent appletEvent) {
            a(appletEvent);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    private final HashMap<String, List<AppletEvent>> a() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (HashMap) lazy.getValue();
    }

    private final SimpleDateFormat b() {
        Lazy lazy = this.b;
        KProperty kProperty = c[1];
        return (SimpleDateFormat) lazy.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x018b A[Catch: all -> 0x0190, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0018, B:7:0x0024, B:8:0x0031, B:46:0x018b, B:10:0x0036, B:12:0x003e, B:13:0x004e, B:15:0x0056, B:16:0x0066, B:18:0x006e, B:19:0x007e, B:21:0x0086, B:22:0x0096, B:24:0x009e, B:25:0x00ae, B:27:0x00b6, B:28:0x00e9, B:30:0x00f1, B:31:0x0101, B:33:0x0109, B:34:0x0119, B:36:0x0121, B:37:0x0131, B:39:0x0139, B:40:0x0148, B:42:0x0150, B:43:0x0169, B:45:0x0171), top: B:52:0x0003 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final synchronized void a(AppletEvent appletEvent) {
        Intrinsics.checkParameterIsNotNull(appletEvent, "appletEvent");
        String a2 = appletEvent.getA();
        List<AppletEvent> arrayList = a().get(a2);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            a().put(a2, arrayList);
        }
        List<AppletEvent> list = arrayList;
        long c2 = appletEvent.getC();
        String b2 = appletEvent.getB();
        switch (b2.hashCode()) {
            case -1867169789:
                if (!b2.equals("success")) {
                    list.add(appletEvent);
                } else {
                    a(a2, list, "on_service_start", c2, "success");
                    a(a2, list, "start", c2, AppConfig.PRELOAD_RULE_NETWORK_ALL);
                    list.add(appletEvent);
                }
                break;
            case -1086574198:
                if (!b2.equals("failure")) {
                    list.add(appletEvent);
                } else {
                    a(a2, list, null, c2, "failure");
                    a(a2, list, "start", c2, AppConfig.PRELOAD_RULE_NETWORK_ALL);
                    list.add(appletEvent);
                }
                break;
            case -719650824:
                if (!b2.equals("on_service_start")) {
                    list.add(appletEvent);
                } else {
                    a(a2, list, "load_service_start", c2, "service_start");
                    list.add(appletEvent);
                }
                break;
            case -583008838:
                if (!b2.equals("download_framework_done")) {
                    list.add(appletEvent);
                } else {
                    a(a2, list, "download_framework_start", c2, "download_framework");
                    list.add(appletEvent);
                }
                break;
            case -256857669:
                if (!b2.equals("launch_applet_done")) {
                    list.add(appletEvent);
                } else {
                    a(a2, list, "launch_applet_start", c2, "launch");
                    list.add(appletEvent);
                }
                break;
            case 23500951:
                if (!b2.equals("get_applet_info_done")) {
                    list.add(appletEvent);
                } else {
                    a(a2, list, "get_applet_info_start", c2, "get_applet_info");
                    list.add(appletEvent);
                }
                break;
            case 109757538:
                if (!b2.equals("start")) {
                    list.add(appletEvent);
                } else {
                    list.clear();
                    list.add(appletEvent);
                    FLog.d$default("AppletPerformance", "Start applet " + a2 + " " + b().format(Long.valueOf(System.currentTimeMillis())), null, 4, null);
                }
                break;
            case 295745296:
                if (!b2.equals("download_applet_done")) {
                    list.add(appletEvent);
                } else {
                    a(a2, list, "download_applet_start", c2, "download_applet");
                    list.add(appletEvent);
                }
                break;
            case 453080176:
                if (!b2.equals("unzip_applet_done")) {
                    list.add(appletEvent);
                } else {
                    a(a2, list, "unzip_applet_start", c2, "unzip_applet");
                    list.add(appletEvent);
                }
                break;
            case 590762249:
                if (!b2.equals("get_framework_info_done")) {
                    list.add(appletEvent);
                } else {
                    a(a2, list, "get_framework_info_start", c2, "get_framework_info");
                    list.add(appletEvent);
                }
                break;
            case 641336649:
                if (!b2.equals("launch_applet_start")) {
                    list.add(appletEvent);
                } else {
                    a(a2, list, "start", c2, "start");
                    list.add(appletEvent);
                }
                break;
            case 771081306:
                if (!b2.equals("unzip_framework_done")) {
                    list.add(appletEvent);
                } else {
                    a(a2, list, "unzip_framework_start", c2, "unzip_framework");
                    list.add(appletEvent);
                }
                break;
            default:
                list.add(appletEvent);
                break;
        }
    }

    public final synchronized void a(AppletEvent appletEvent, String packName) {
        Intrinsics.checkParameterIsNotNull(appletEvent, "appletEvent");
        Intrinsics.checkParameterIsNotNull(packName, "packName");
        String a2 = appletEvent.getA();
        List<AppletEvent> arrayList = a().get(a2);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            a().put(a2, arrayList);
        }
        List<AppletEvent> list = arrayList;
        String b2 = appletEvent.getB();
        String str = b2 + "_" + packName;
        long c2 = appletEvent.getC();
        int iHashCode = b2.hashCode();
        if (iHashCode != -2128375567) {
            if (iHashCode != -2033913263) {
                if (iHashCode != -1541143341) {
                    if (iHashCode == 1387188083 && b2.equals("download_sub_package_start")) {
                        list.add(new AppletEvent(a2, str, c2));
                    }
                } else if (b2.equals("unzip_sub_package_start")) {
                    list.add(new AppletEvent(a2, str, c2));
                }
            } else if (b2.equals("download_sub_package_done")) {
                a(a2, list, "download_sub_package_start_" + packName, c2, "download_package_" + packName);
                list.add(new AppletEvent(a2, str, c2));
            }
        } else if (b2.equals("unzip_sub_package_done")) {
            a(a2, list, "unzip_sub_package_start_" + packName, c2, "unzip_package_" + packName);
            list.add(new AppletEvent(a2, str, c2));
        }
    }

    private final void a(String str, List<AppletEvent> list, String str2, long j, String str3) {
        if (str2 == null || StringsKt.isBlank(str2)) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(' ');
            sb.append(str3);
            sb.append(" cost time : ");
            AppletEvent appletEvent = (AppletEvent) CollectionsKt.lastOrNull((List) list);
            sb.append(j - (appletEvent != null ? appletEvent.getC() : 0L));
            FLog.d$default("AppletPerformance", sb.toString(), null, 4, null);
            return;
        }
        try {
            j.a(CollectionsKt.filterNotNull(list), new d(str2, str, str3, j), e.b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}

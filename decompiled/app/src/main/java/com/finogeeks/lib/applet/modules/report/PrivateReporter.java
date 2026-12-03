package com.finogeeks.lib.applet.modules.report;

import android.app.Application;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.db.entity.ReportEvent;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.common.DeviceManager;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.model.AppInfo;
import com.finogeeks.lib.applet.modules.report.model.DeviceInfo;
import com.finogeeks.lib.applet.modules.report.model.Event;
import com.finogeeks.lib.applet.modules.report.model.EventKt;
import com.finogeeks.lib.applet.modules.report.model.PrivateReportRecord;
import com.finogeeks.lib.applet.modules.report.model.ReportConfigCache;
import com.finogeeks.lib.applet.modules.store.IFinStore;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.PrivateReportExp;
import com.finogeeks.lib.applet.p012rest.model.PrivateReportReq;
import com.finogeeks.lib.applet.p012rest.model.ReportConfig;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.utils.PrefDelegate;
import com.finogeeks.lib.applet.utils.f1;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.httpclient.util.PreConnectManager;
import com.umeng.analytics.pro.bt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PrivateReporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001ZB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010!\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\n0\u001cH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b#\u0010$J:\u0010&\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\n0\u001cH\u0016¢\u0006\u0004\b&\u0010\"J%\u0010+\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170'2\u0006\u0010*\u001a\u00020)H\u0003¢\u0006\u0004\b+\u0010,J%\u0010+\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170'2\u0006\u0010.\u001a\u00020-H\u0003¢\u0006\u0004\b+\u0010/J1\u0010+\u001a\u00020\n2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170'2\u0012\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000201000'H\u0002¢\u0006\u0004\b+\u00103J\u0017\u00104\u001a\u00020\n2\u0006\u0010.\u001a\u00020-H\u0003¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010AR\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010<\u001a\u0004\bD\u0010ER+\u0010O\u001a\u00020G2\u0006\u0010H\u001a\u00020G8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010<\u001a\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010<\u001a\u0004\bW\u0010X¨\u0006["}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/PrivateReporter;", "Lcom/finogeeks/lib/applet/modules/report/EventRecorder$Callback;", "Landroid/app/Application;", "application", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/modules/store/IFinStore;", "finStore", "<init>", "(Landroid/app/Application;Lcom/finogeeks/lib/applet/client/FinAppConfig;Lcom/finogeeks/lib/applet/modules/store/IFinStore;)V", "", "addCallback", "()V", "checkReport", "Lcom/finogeeks/lib/applet/modules/report/model/AppInfo;", "getAppInfo", "()Lcom/finogeeks/lib/applet/modules/report/model/AppInfo;", "Lcom/finogeeks/lib/applet/modules/report/model/CommonAppInfo;", "getCommonAppInfo", "()Lcom/finogeeks/lib/applet/modules/report/model/CommonAppInfo;", "Lcom/finogeeks/lib/applet/modules/report/model/DeviceInfo;", "getDeviceInfo", "()Lcom/finogeeks/lib/applet/modules/report/model/DeviceInfo;", "Lcom/finogeeks/lib/applet/db/entity/ReportEvent;", "event", "", "onCheckApiServer", "(Lcom/finogeeks/lib/applet/db/entity/ReportEvent;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "isValid", WiseOpenHianalyticsData.UNION_RESULT, "onCheckEventType", "(Lcom/finogeeks/lib/applet/db/entity/ReportEvent;Lkotlin/jvm/functions/Function1;)V", "onCheckReport", "(Lcom/finogeeks/lib/applet/db/entity/ReportEvent;)V", "reported", "onCheckSingleReport", "", "reportEvents", "Lcom/finogeeks/lib/applet/modules/report/model/PrivateReportRecord;", "record", "report", "(Ljava/util/List;Lcom/finogeeks/lib/applet/modules/report/model/PrivateReportRecord;)V", "Lcom/finogeeks/lib/applet/rest/model/PrivateReportReq;", "req", "(Ljava/util/List;Lcom/finogeeks/lib/applet/rest/model/PrivateReportReq;)V", "Lcom/finogeeks/lib/applet/modules/report/model/Event;", "", com.umeng.analytics.pro.f.ax, "(Ljava/util/List;Ljava/util/List;)V", "singleReport", "(Lcom/finogeeks/lib/applet/rest/model/PrivateReportReq;)V", "Landroid/app/Application;", "", "contentEncoding", "Ljava/lang/String;", "Lcom/finogeeks/lib/applet/modules/common/DeviceManager;", "deviceManager$delegate", "Lkotlin/Lazy;", "getDeviceManager", "()Lcom/finogeeks/lib/applet/modules/common/DeviceManager;", "deviceManager", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "Lcom/finogeeks/lib/applet/modules/store/IFinStore;", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig$delegate", "getFinStoreConfig", "()Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig", "", "<set-?>", "lastReportTime$delegate", "Lcom/finogeeks/lib/applet/utils/PrefDelegate;", "getLastReportTime", "()J", "setLastReportTime", "(J)V", "lastReportTime", "Lcom/finogeeks/lib/applet/modules/report/PrivateReportConfigManager;", "reportConfigManager$delegate", "getReportConfigManager", "()Lcom/finogeeks/lib/applet/modules/report/PrivateReportConfigManager;", "reportConfigManager", "Ljava/util/concurrent/ExecutorService;", "threadPool$delegate", "getThreadPool", "()Ljava/util/concurrent/ExecutorService;", "threadPool", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PrivateReporter implements EventRecorder.a {
    static final /* synthetic */ KProperty[] j = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrivateReporter.class), "lastReportTime", "getLastReportTime()J")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrivateReporter.class), "finStoreConfig", "getFinStoreConfig()Lcom/finogeeks/lib/applet/client/FinStoreConfig;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrivateReporter.class), "deviceManager", "getDeviceManager()Lcom/finogeeks/lib/applet/modules/common/DeviceManager;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrivateReporter.class), "threadPool", "getThreadPool()Ljava/util/concurrent/ExecutorService;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrivateReporter.class), "reportConfigManager", "getReportConfigManager()Lcom/finogeeks/lib/applet/modules/report/PrivateReportConfigManager;"))};
    private final PrefDelegate a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final String f;
    private final Application g;
    private final FinAppConfig h;
    private final IFinStore i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$a */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$b */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    public static final class b implements PrivateReportConfigManager.a {
        final /* synthetic */ Integer b;
        final /* synthetic */ List c;

        b(Integer num, List list) {
            this.b = num;
            this.c = list;
        }

        @Override // com.finogeeks.lib.applet.modules.report.PrivateReportConfigManager.a
        public void a(ReportConfigCache reportConfigCache) {
            Intrinsics.checkParameterIsNotNull(reportConfigCache, "reportConfigCache");
            FLog.d$default("PrivateReporter", "checkReport reportConfigCache : " + reportConfigCache, null, 4, null);
            if (this.b.intValue() < reportConfigCache.getReportCountThreshold()) {
                FLog.d$default("PrivateReporter", "checkReport lastReportTime : " + PrivateReporter.this.g(), null, 4, null);
                if (PrivateReporter.this.g() > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - PrivateReporter.this.g();
                    FLog.d$default("PrivateReporter", "checkReport interval : " + jCurrentTimeMillis, null, 4, null);
                    if (jCurrentTimeMillis < reportConfigCache.getReportInterval()) {
                        FLog.d$default("PrivateReporter", "checkReport interval : " + jCurrentTimeMillis + ", " + reportConfigCache.getReportInterval(), null, 4, null);
                        return;
                    }
                }
            }
            PrivateReporter privateReporter = PrivateReporter.this;
            List list = this.c;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(EventKt.toEvent((ReportEvent) it.next()));
            }
            privateReporter.a((List<? extends ReportEvent>) list, arrayList);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$c */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    static final class c extends Lambda implements Function0<DeviceManager> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DeviceManager invoke() {
            return new DeviceManager(PrivateReporter.this.g);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$d */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    static final class d extends Lambda implements Function0<FinStoreConfig> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinStoreConfig invoke() {
            return PrivateReporter.this.i.getI();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$e */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    public static final class e implements PrivateReportConfigManager.a {
        final /* synthetic */ ReportEvent a;
        final /* synthetic */ Function1 b;

        e(ReportEvent reportEvent, Function1 function1) {
            this.a = reportEvent;
            this.b = function1;
        }

        @Override // com.finogeeks.lib.applet.modules.report.PrivateReportConfigManager.a
        public void a(ReportConfigCache reportConfigCache) {
            Intrinsics.checkParameterIsNotNull(reportConfigCache, "reportConfigCache");
            String eventType = this.a.getEventType();
            List<String> reportMsgTypes = reportConfigCache.getReportMsgTypes();
            FLog.d$default("PrivateReporter", "onCheckEventType " + eventType + ", " + reportMsgTypes, null, 4, null);
            this.b.invoke(Boolean.valueOf(reportMsgTypes.contains(eventType)));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$f */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    public static final class f implements PrivateReportConfigManager.a {
        final /* synthetic */ Event b;
        final /* synthetic */ ReportEvent c;
        final /* synthetic */ PrivateReportReq d;
        final /* synthetic */ Function1 e;

        f(Event event, ReportEvent reportEvent, PrivateReportReq privateReportReq, Function1 function1) {
            this.b = event;
            this.c = reportEvent;
            this.d = privateReportReq;
            this.e = function1;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002f  */
        @Override // com.finogeeks.lib.applet.modules.report.PrivateReportConfigManager.a
        public void a(ReportConfigCache reportConfigCache) {
            Integer numValueOf;
            Intrinsics.checkParameterIsNotNull(reportConfigCache, "reportConfigCache");
            String json = CommonKt.getGSon().toJson(this.b);
            if (json != null) {
                Charset charset = Charsets.UTF_8;
                if (json == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes = json.getBytes(charset);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                if (bytes != null) {
                    numValueOf = Integer.valueOf(bytes.length);
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            int iIntValue = s.a(numValueOf).intValue();
            FLog.d$default("PrivateReporter", "onCheckSingleReport reqSize : " + iIntValue + ", event : " + this.c + ", reportConfigCache : " + reportConfigCache, null, 4, null);
            if (iIntValue <= reportConfigCache.getReportMsgSizeThreshold()) {
                this.e.invoke(false);
            } else {
                PrivateReporter.this.a(this.d);
                this.e.invoke(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$g */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    static final class g extends Lambda implements Function0<Unit> {
        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FLog.d$default("PrivateReporter", "report lastReportTime : " + PrivateReporter.this.g(), null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$h */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"report", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.IntRef c;
        final /* synthetic */ PrivateReportReq d;
        final /* synthetic */ g e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$h$a */
        /* JADX INFO: compiled from: PrivateReporter.kt */
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                h hVar = h.this;
                if (hVar.c.element >= 0) {
                    hVar.e.invoke2();
                    return;
                }
                FLog.d$default("PrivateReporter", "report onRetry", null, 4, null);
                h hVar2 = h.this;
                hVar2.d.resetData(PrivateReporter.this.f().getSdkSecret(), PrivateReporter.this.f().getCryptType());
                h.this.invoke2();
                h.this.c.element++;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$h$b */
        /* JADX INFO: compiled from: PrivateReporter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"report", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ a c;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$h$b$a */
            /* JADX INFO: compiled from: RestUtil.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¨\u0006\u000b¸\u0006\u0000"}, d2 = {"com/finogeeks/lib/applet/rest/RestUtilKt$enqueueSimple$1", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", bt.aG, "", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
            public static final class a implements com.finogeeks.lib.applet.f.e.d<ApiResponse<ReportConfig>> {

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$h$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PrivateReporter.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/finogeeks/lib/applet/modules/report/PrivateReporter$report$3$2$2$1"}, k = 3, mv = {1, 1, 16})
                static final class RunnableC0172a implements Runnable {

                    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$h$b$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: PrivateReporter.kt */
                    static final class RunnableC0173a implements Runnable {
                        RunnableC0173a() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            b.this.c.invoke2();
                        }
                    }

                    RunnableC0172a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        PrivateReporter.this.i().execute(new RunnableC0173a());
                    }
                }

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$h$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PrivateReporter.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/finogeeks/lib/applet/modules/report/PrivateReporter$report$3$2$2$1"}, k = 3, mv = {1, 1, 16})
                static final class RunnableC0174b implements Runnable {

                    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$h$b$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: PrivateReporter.kt */
                    static final class RunnableC0175a implements Runnable {
                        RunnableC0175a() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            b.this.c.invoke2();
                        }
                    }

                    RunnableC0174b() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        PrivateReporter.this.i().execute(new RunnableC0175a());
                    }
                }

                public a(b bVar) {
                }

                @Override // com.finogeeks.lib.applet.f.e.d
                public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<ReportConfig>> call, Throwable t) {
                    Intrinsics.checkParameterIsNotNull(call, "call");
                    Intrinsics.checkParameterIsNotNull(t, "t");
                    FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                    FLog.e$default("PrivateReporter", "report error : " + t.getLocalizedMessage(), null, 4, null);
                    f1.a().postDelayed(new RunnableC0174b(), 30000L);
                }

                @Override // com.finogeeks.lib.applet.f.e.d
                public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<ReportConfig>> call, com.finogeeks.lib.applet.f.e.l<ApiResponse<ReportConfig>> response) {
                    Intrinsics.checkParameterIsNotNull(call, "call");
                    Intrinsics.checkParameterIsNotNull(response, "response");
                    if (response.d()) {
                        ApiResponse<ReportConfig> apiResponseA = response.a();
                        if (apiResponseA == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.ReportConfig?>");
                        }
                        FLog.d$default("PrivateReporter", "report success", null, 4, null);
                        PrivateReporter.this.h().a(apiResponseA.getData());
                        h.this.e.invoke2();
                        return;
                    }
                    FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                    ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                    String errorMsg = apiErrorConvert.getErrorMsg();
                    if (StringsKt.isBlank(errorMsg)) {
                        errorMsg = apiErrorConvert.getBodyError();
                    }
                    FLog.e$default("PrivateReporter", "report error : " + new Throwable(errorMsg).getLocalizedMessage(), null, 4, null);
                    f1.a().postDelayed(new RunnableC0172a(), 30000L);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a aVar) {
                super(0);
                this.c = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FLog.d$default("PrivateReporter", "server : " + PrivateReporter.this.f().getApiServer() + "\r\nreq : " + h.this.d, null, 4, null);
                AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
                String json = CommonKt.getGSon().toJson(PrivateReporter.this.f());
                Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
                h hVar = h.this;
                appletApiA.a(json, hVar.d, PrivateReporter.this.f).a(new a(this));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$h$c */
        /* JADX INFO: compiled from: PrivateReporter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        static final class c implements Runnable {
            final /* synthetic */ b c;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$h$c$a */
            /* JADX INFO: compiled from: PrivateReporter.kt */
            static final class a implements Runnable {
                a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c.this.c.invoke2();
                }
            }

            c(b bVar) {
                this.c = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PrivateReporter.this.i().execute(new a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Ref.IntRef intRef, PrivateReportReq privateReportReq, g gVar) {
            super(0);
            this.c = intRef;
            this.d = privateReportReq;
            this.e = gVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            b bVar = new b(new a());
            long jRandom = RangesKt.random(new LongRange(0L, PreConnectManager.CONNECT_INTERNAL), Random.INSTANCE);
            FLog.d$default("PrivateReporter", "report delay : " + jRandom, null, 4, null);
            f1.a().postDelayed(new c(bVar), jRandom);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$i */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    public static final class i implements PrivateReportConfigManager.a {
        final /* synthetic */ h a;

        i(h hVar) {
            this.a = hVar;
        }

        @Override // com.finogeeks.lib.applet.modules.report.PrivateReportConfigManager.a
        public void a(ReportConfigCache reportConfigCache) {
            Intrinsics.checkParameterIsNotNull(reportConfigCache, "reportConfigCache");
            if (reportConfigCache.getReportable()) {
                this.a.invoke2();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$j */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    static final class j extends Lambda implements Function0<PrivateReportConfigManager> {
        j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final PrivateReportConfigManager invoke() {
            return new PrivateReportConfigManager(PrivateReporter.this.g, PrivateReporter.this.i);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$k */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"report", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ Ref.IntRef c;
        final /* synthetic */ PrivateReportReq d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$k$a */
        /* JADX INFO: compiled from: PrivateReporter.kt */
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (k.this.c.element < 0) {
                    FLog.d$default("PrivateReporter", "singleReport onRetry", null, 4, null);
                    k kVar = k.this;
                    kVar.d.resetData(PrivateReporter.this.f().getSdkSecret(), PrivateReporter.this.f().getCryptType());
                    k.this.invoke2();
                    k.this.c.element++;
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$k$b */
        /* JADX INFO: compiled from: PrivateReporter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"report", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ a c;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$k$b$a */
            /* JADX INFO: compiled from: RestUtil.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J$\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¨\u0006\u000b¸\u0006\u0000"}, d2 = {"com/finogeeks/lib/applet/rest/RestUtilKt$enqueueSimple$1", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Callback;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", bt.aG, "", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
            public static final class a implements com.finogeeks.lib.applet.f.e.d<ApiResponse<ReportConfig>> {

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$k$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PrivateReporter.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/finogeeks/lib/applet/modules/report/PrivateReporter$singleReport$1$2$2$1"}, k = 3, mv = {1, 1, 16})
                static final class RunnableC0176a implements Runnable {

                    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$k$b$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: PrivateReporter.kt */
                    static final class RunnableC0177a implements Runnable {
                        RunnableC0177a() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            b.this.c.invoke2();
                        }
                    }

                    RunnableC0176a() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        PrivateReporter.this.i().execute(new RunnableC0177a());
                    }
                }

                /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$k$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PrivateReporter.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/finogeeks/lib/applet/modules/report/PrivateReporter$singleReport$1$2$2$1"}, k = 3, mv = {1, 1, 16})
                static final class RunnableC0178b implements Runnable {

                    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$k$b$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: PrivateReporter.kt */
                    static final class RunnableC0179a implements Runnable {
                        RunnableC0179a() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            b.this.c.invoke2();
                        }
                    }

                    RunnableC0178b() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        PrivateReporter.this.i().execute(new RunnableC0179a());
                    }
                }

                public a(b bVar) {
                }

                @Override // com.finogeeks.lib.applet.f.e.d
                public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<ReportConfig>> call, Throwable t) {
                    Intrinsics.checkParameterIsNotNull(call, "call");
                    Intrinsics.checkParameterIsNotNull(t, "t");
                    FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
                    FLog.e$default("PrivateReporter", "singleReport error : " + t.getLocalizedMessage(), null, 4, null);
                    f1.a().postDelayed(new RunnableC0178b(), 30000L);
                }

                @Override // com.finogeeks.lib.applet.f.e.d
                public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<ReportConfig>> call, com.finogeeks.lib.applet.f.e.l<ApiResponse<ReportConfig>> response) {
                    Intrinsics.checkParameterIsNotNull(call, "call");
                    Intrinsics.checkParameterIsNotNull(response, "response");
                    if (response.d()) {
                        ApiResponse<ReportConfig> apiResponseA = response.a();
                        if (apiResponseA == null) {
                            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.ReportConfig?>");
                        }
                        FLog.d$default("PrivateReporter", "singleReport success " + k.this.d, null, 4, null);
                        PrivateReporter.this.h().a(apiResponseA.getData());
                        return;
                    }
                    FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                    ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                    String errorMsg = apiErrorConvert.getErrorMsg();
                    if (StringsKt.isBlank(errorMsg)) {
                        errorMsg = apiErrorConvert.getBodyError();
                    }
                    FLog.e$default("PrivateReporter", "singleReport error : " + new Throwable(errorMsg).getLocalizedMessage(), null, 4, null);
                    f1.a().postDelayed(new RunnableC0176a(), 30000L);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a aVar) {
                super(0);
                this.c = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
                String json = CommonKt.getGSon().toJson(PrivateReporter.this.f());
                Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
                k kVar = k.this;
                appletApiA.a(json, kVar.d, PrivateReporter.this.f).a(new a(this));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$k$c */
        /* JADX INFO: compiled from: PrivateReporter.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        static final class c implements Runnable {
            final /* synthetic */ b c;

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$k$c$a */
            /* JADX INFO: compiled from: PrivateReporter.kt */
            static final class a implements Runnable {
                a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    c.this.c.invoke2();
                }
            }

            c(b bVar) {
                this.c = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PrivateReporter.this.i().execute(new a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Ref.IntRef intRef, PrivateReportReq privateReportReq) {
            super(0);
            this.c = intRef;
            this.d = privateReportReq;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            b bVar = new b(new a());
            long jRandom = RangesKt.random(new LongRange(0L, PreConnectManager.CONNECT_INTERNAL), Random.INSTANCE);
            FLog.d$default("PrivateReporter", "singleReport delay : " + jRandom, null, 4, null);
            f1.a().postDelayed(new c(bVar), jRandom);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$l */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    public static final class l implements PrivateReportConfigManager.a {
        final /* synthetic */ k a;

        l(k kVar) {
            this.a = kVar;
        }

        @Override // com.finogeeks.lib.applet.modules.report.PrivateReportConfigManager.a
        public void a(ReportConfigCache reportConfigCache) {
            Intrinsics.checkParameterIsNotNull(reportConfigCache, "reportConfigCache");
            if (reportConfigCache.getReportable()) {
                this.a.invoke2();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.g$m */
    /* JADX INFO: compiled from: PrivateReporter.kt */
    static final class m extends Lambda implements Function0<ScheduledExecutorService> {
        public static final m b = new m();

        m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ScheduledExecutorService invoke() {
            return Executors.newScheduledThreadPool(1);
        }
    }

    static {
        new a(null);
    }

    public PrivateReporter(Application application, FinAppConfig finAppConfig, IFinStore finStore) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(finStore, "finStore");
        this.g = application;
        this.h = finAppConfig;
        this.i = finStore;
        this.a = new PrefDelegate(application, finStore.getI().getApiServer() + "_lastReportTime", 0L, null, 8, null);
        this.b = LazyKt.lazy(new d());
        this.c = LazyKt.lazy(new c());
        this.d = LazyKt.lazy(m.b);
        this.e = LazyKt.lazy(new j());
        this.f = finAppConfig.isEnableApmDataCompression() ? "gzip" : "";
        if (g() == 0) {
            a(System.currentTimeMillis());
        }
    }

    private final void a(long j2) {
        this.a.setValue(this, j[0], Long.valueOf(j2));
    }

    private final DeviceManager e() {
        Lazy lazy = this.c;
        KProperty kProperty = j[2];
        return (DeviceManager) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FinStoreConfig f() {
        Lazy lazy = this.b;
        KProperty kProperty = j[1];
        return (FinStoreConfig) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long g() {
        return ((Number) this.a.getValue(this, j[0])).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PrivateReportConfigManager h() {
        Lazy lazy = this.e;
        KProperty kProperty = j[4];
        return (PrivateReportConfigManager) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExecutorService i() {
        Lazy lazy = this.d;
        KProperty kProperty = j[3];
        return (ExecutorService) lazy.getValue();
    }

    private final AppInfo c() {
        return new AppInfo(u.g(com.finogeeks.lib.applet.utils.f.a(this.g)), u.g(com.finogeeks.lib.applet.utils.f.b(this.g)), u.g(com.finogeeks.lib.applet.utils.f.c(this.g)), f().getSdkKey(), "2.54.3", f().getFingerprint());
    }

    private final DeviceInfo d() {
        String brand = Build.BRAND;
        String model = Build.MODEL;
        String strA = e().a();
        StringBuilder sb = new StringBuilder();
        sb.append(ContextKt.windowHeight(this.g));
        sb.append('*');
        sb.append(ContextKt.windowWidth(this.g));
        String string = sb.toString();
        String str = Build.VERSION.RELEASE;
        Intrinsics.checkExpressionValueIsNotNull(str, "Build.VERSION.RELEASE");
        Intrinsics.checkExpressionValueIsNotNull(brand, "brand");
        Intrinsics.checkExpressionValueIsNotNull(model, "model");
        return new DeviceInfo(strA, "Android", str, brand, model, string);
    }

    @Override // com.finogeeks.lib.applet.modules.report.EventRecorder.a
    public boolean b(ReportEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        return Intrinsics.areEqual(event.getApiUrl(), f().getApiServer());
    }

    @Override // com.finogeeks.lib.applet.modules.report.EventRecorder.a
    public void b(ReportEvent event, Function1<? super Boolean, Unit> result) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(result, "result");
        if (!Intrinsics.areEqual(event.getApiUrl(), f().getApiServer())) {
            result.invoke(false);
        } else {
            h().a(new e(event, result));
        }
    }

    public final void a() {
        CommonKt.getEventRecorder().a(this);
    }

    @Override // com.finogeeks.lib.applet.modules.report.EventRecorder.a
    public void a(ReportEvent event, Function1<? super Boolean, Unit> result) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(result, "result");
        if (!Intrinsics.areEqual(event.getApiUrl(), f().getApiServer())) {
            result.invoke(false);
            return;
        }
        Event<Object> event2 = EventKt.toEvent(event);
        AppInfo appInfoC = c();
        DeviceInfo deviceInfoD = d();
        List listListOf = CollectionsKt.listOf(event2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, Object> apmExtendInfo = this.h.getApmExtendInfo();
        if (apmExtendInfo == null) {
            apmExtendInfo = MapsKt.emptyMap();
        }
        PrivateReportReq privateReportReq = new PrivateReportReq(new PrivateReportRecord(appInfoC, deviceInfoD, listListOf, jCurrentTimeMillis, apmExtendInfo), new PrivateReportExp(e().a()));
        privateReportReq.generateSign(f().getSdkSecret(), f().getCryptType());
        h().a(new f(event2, event, privateReportReq, result));
    }

    public final void b() {
        StringBuilder sb = new StringBuilder("checkReport events lastReportTime : ");
        sb.append(g());
        sb.append("   currentThread = ");
        Thread threadCurrentThread = Thread.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        FLog.d$default("PrivateReporter", sb.toString(), null, 4, null);
        List<ReportEvent> listA = CommonKt.getEventRecorder().a(f().getApiServer(), 300);
        Integer numValueOf = listA != null ? Integer.valueOf(listA.size()) : null;
        FLog.d$default("PrivateReporter", "checkReport events : size=" + numValueOf + ", " + listA, null, 4, null);
        if (numValueOf == null || numValueOf.intValue() < 1) {
            return;
        }
        h().a(new b(numValueOf, listA));
    }

    @Override // com.finogeeks.lib.applet.modules.report.EventRecorder.a
    public void a(ReportEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (!Intrinsics.areEqual(event.getApiUrl(), f().getApiServer())) {
            return;
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<? extends ReportEvent> list, List<? extends Event<Object>> list2) {
        AppInfo appInfoC = c();
        DeviceInfo deviceInfoD = d();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, Object> apmExtendInfo = this.h.getApmExtendInfo();
        if (apmExtendInfo == null) {
            apmExtendInfo = MapsKt.emptyMap();
        }
        a(list, new PrivateReportRecord(appInfoC, deviceInfoD, list2, jCurrentTimeMillis, apmExtendInfo));
    }

    private final void a(List<? extends ReportEvent> list, PrivateReportRecord privateReportRecord) {
        FLog.d$default("PrivateReporter", "report : " + privateReportRecord, null, 4, null);
        PrivateReportReq privateReportReq = new PrivateReportReq(privateReportRecord, new PrivateReportExp(e().a()));
        privateReportReq.generateSign(f().getSdkSecret(), f().getCryptType());
        a(list, privateReportReq);
    }

    private final void a(List<? extends ReportEvent> list, PrivateReportReq privateReportReq) {
        a(System.currentTimeMillis());
        CommonKt.getEventRecorder().a(f().getApiServer(), list);
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        h().a(new i(new h(intRef, privateReportReq, new g())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PrivateReportReq privateReportReq) {
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        h().a(new l(new k(intRef, privateReportReq)));
    }
}

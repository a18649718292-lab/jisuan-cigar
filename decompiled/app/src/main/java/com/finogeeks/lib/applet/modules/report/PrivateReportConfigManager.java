package com.finogeeks.lib.applet.modules.report;

import android.app.Application;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.common.DeviceManager;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.report.model.EventKt;
import com.finogeeks.lib.applet.modules.report.model.ReportConfigCache;
import com.finogeeks.lib.applet.modules.store.IFinStore;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.ReportConfig;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.utils.PrefDelegate;
import com.huawei.hms.network.embedded.w;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PrivateReportConfigManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0002./B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010#R+\u0010-\u001a\u00020%2\u0006\u0010&\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/PrivateReportConfigManager;", "", "Landroid/app/Application;", "application", "Lcom/finogeeks/lib/applet/modules/store/IFinStore;", "finStore", "<init>", "(Landroid/app/Application;Lcom/finogeeks/lib/applet/modules/store/IFinStore;)V", "Lcom/finogeeks/lib/applet/modules/report/PrivateReportConfigManager$Callback;", "callback", "", "checkReportConfigCache", "(Lcom/finogeeks/lib/applet/modules/report/PrivateReportConfigManager$Callback;)V", "Lcom/finogeeks/lib/applet/rest/model/ReportConfig;", "getDefaultReportConfig", "()Lcom/finogeeks/lib/applet/rest/model/ReportConfig;", "Lcom/finogeeks/lib/applet/modules/report/model/ReportConfigCache;", "getDefaultReportConfigCache", "()Lcom/finogeeks/lib/applet/modules/report/model/ReportConfigCache;", "getReportConfigCache", "refreshReportConfig", "reportConfig", "updateReportConfigCache", "(Lcom/finogeeks/lib/applet/rest/model/ReportConfig;)V", "Landroid/app/Application;", "Lcom/finogeeks/lib/applet/modules/common/DeviceManager;", "deviceManager$delegate", "Lkotlin/Lazy;", "getDeviceManager", "()Lcom/finogeeks/lib/applet/modules/common/DeviceManager;", "deviceManager", "Lcom/finogeeks/lib/applet/modules/store/IFinStore;", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig$delegate", "getFinStoreConfig", "()Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig", "", "<set-?>", "reportConfigCacheString$delegate", "Lcom/finogeeks/lib/applet/utils/PrefDelegate;", "getReportConfigCacheString", "()Ljava/lang/String;", "setReportConfigCacheString", "(Ljava/lang/String;)V", "reportConfigCacheString", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PrivateReportConfigManager {
    static final /* synthetic */ KProperty[] f = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrivateReportConfigManager.class), "finStoreConfig", "getFinStoreConfig()Lcom/finogeeks/lib/applet/client/FinStoreConfig;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrivateReportConfigManager.class), "deviceManager", "getDeviceManager()Lcom/finogeeks/lib/applet/modules/common/DeviceManager;")), Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(PrivateReportConfigManager.class), "reportConfigCacheString", "getReportConfigCacheString()Ljava/lang/String;"))};
    private final Lazy a;
    private final Lazy b;
    private final PrefDelegate c;
    private final Application d;
    private final IFinStore e;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.f$a */
    /* JADX INFO: compiled from: PrivateReportConfigManager.kt */
    public interface a {
        void a(ReportConfigCache reportConfigCache);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.f$b */
    /* JADX INFO: compiled from: PrivateReportConfigManager.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.f$c */
    /* JADX INFO: compiled from: PrivateReportConfigManager.kt */
    static final class c extends Lambda implements Function0<DeviceManager> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DeviceManager invoke() {
            return new DeviceManager(PrivateReportConfigManager.this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.f$d */
    /* JADX INFO: compiled from: PrivateReportConfigManager.kt */
    static final class d extends Lambda implements Function0<FinStoreConfig> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FinStoreConfig invoke() {
            return PrivateReportConfigManager.this.e.getI();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.f$e */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class e implements com.finogeeks.lib.applet.f.e.d<ApiResponse<ReportConfig>> {
        final /* synthetic */ a b;
        final /* synthetic */ a c;

        public e(a aVar, PrivateReportConfigManager privateReportConfigManager, a aVar2) {
            this.b = aVar;
            this.c = aVar2;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<ReportConfig>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            FLog.e$default("PrivateReportConfig", "getReportConfig error : " + t.getLocalizedMessage(), null, 4, null);
            PrivateReportConfigManager privateReportConfigManager = PrivateReportConfigManager.this;
            privateReportConfigManager.a(privateReportConfigManager.a());
            this.c.a(PrivateReportConfigManager.this.e());
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<ReportConfig>> call, l<ApiResponse<ReportConfig>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (response.d()) {
                ApiResponse<ReportConfig> apiResponseA = response.a();
                if (apiResponseA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.ReportConfig>");
                }
                FLog.d$default("PrivateReportConfig", "getReportConfig success", null, 4, null);
                PrivateReportConfigManager.this.a(apiResponseA.getData());
                this.b.a(PrivateReportConfigManager.this.e());
                return;
            }
            FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
            ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
            String errorMsg = apiErrorConvert.getErrorMsg();
            if (StringsKt.isBlank(errorMsg)) {
                errorMsg = apiErrorConvert.getBodyError();
            }
            FLog.e$default("PrivateReportConfig", "getReportConfig error : " + new Throwable(errorMsg).getLocalizedMessage(), null, 4, null);
            PrivateReportConfigManager privateReportConfigManager = PrivateReportConfigManager.this;
            privateReportConfigManager.a(privateReportConfigManager.a());
            this.c.a(PrivateReportConfigManager.this.e());
        }
    }

    static {
        new b(null);
    }

    public PrivateReportConfigManager(Application application, IFinStore finStore) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(finStore, "finStore");
        this.d = application;
        this.e = finStore;
        this.a = LazyKt.lazy(new d());
        this.b = LazyKt.lazy(new c());
        this.c = new PrefDelegate(application, finStore.getI().getApiServer() + "_reportConfigCache", "", null, 8, null);
    }

    private final void a(String str) {
        this.c.setValue(this, f[2], str);
    }

    private final DeviceManager c() {
        Lazy lazy = this.b;
        KProperty kProperty = f[1];
        return (DeviceManager) lazy.getValue();
    }

    private final FinStoreConfig d() {
        Lazy lazy = this.a;
        KProperty kProperty = f[0];
        return (FinStoreConfig) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReportConfigCache e() {
        ReportConfigCache reportConfigCacheFromJson = ReportConfigCache.INSTANCE.fromJson(f());
        FLog.d$default("PrivateReportConfig", "getReportConfigCache reportConfigCache : " + reportConfigCacheFromJson, null, 4, null);
        if (reportConfigCacheFromJson == null) {
            reportConfigCacheFromJson = b();
            a(reportConfigCacheFromJson.toJson());
        }
        FLog.d$default("PrivateReportConfig", "getReportConfigCache reportConfigCacheString : " + f(), null, 4, null);
        return reportConfigCacheFromJson;
    }

    private final String f() {
        return (String) this.c.getValue(this, f[2]);
    }

    private final void b(a aVar) {
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(d());
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
        AppletApi.a.d(appletApiA, json, c().a(), 0L, null, null, 28, null).a(new e(aVar, this, aVar));
    }

    public final void a(a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        ReportConfigCache reportConfigCacheFromJson = ReportConfigCache.INSTANCE.fromJson(f());
        FLog.d$default("PrivateReportConfig", "checkReportConfigCache reportConfigCache : " + reportConfigCacheFromJson, null, 4, null);
        if (reportConfigCacheFromJson == null) {
            b(callback);
            return;
        }
        if (System.currentTimeMillis() - reportConfigCacheFromJson.getCacheTime() > w.c) {
            b(callback);
        } else {
            callback.a(reportConfigCacheFromJson);
        }
    }

    public final void a(ReportConfig reportConfig) {
        List<String> reportMsgTypes;
        FLog.d$default("PrivateReportConfig", "updateReportConfigCache reportConfig : " + reportConfig, null, 4, null);
        if (reportConfig == null) {
            return;
        }
        ReportConfigCache reportConfigCacheE = e();
        Boolean reportable = reportConfig.getReportable();
        boolean zBooleanValue = reportable != null ? reportable.booleanValue() : reportConfigCacheE.getReportable();
        Integer reportCountThreshold = reportConfig.getReportCountThreshold();
        int iIntValue = reportCountThreshold != null ? reportCountThreshold.intValue() : reportConfigCacheE.getReportCountThreshold();
        Integer reportInterval = reportConfig.getReportInterval();
        int iIntValue2 = reportInterval != null ? reportInterval.intValue() * 1000 : reportConfigCacheE.getReportInterval();
        Integer reportMsgSizeThreshold = reportConfig.getReportMsgSizeThreshold();
        int iIntValue3 = reportMsgSizeThreshold != null ? reportMsgSizeThreshold.intValue() * 1024 : reportConfigCacheE.getReportMsgSizeThreshold();
        List<String> reportMsgTypes2 = reportConfig.getReportMsgTypes();
        if (reportMsgTypes2 == null || (reportMsgTypes = CollectionsKt.filterNotNull(reportMsgTypes2)) == null) {
            reportMsgTypes = reportConfigCacheE.getReportMsgTypes();
        }
        String json = new ReportConfigCache(zBooleanValue, iIntValue, iIntValue2, iIntValue3, reportMsgTypes, System.currentTimeMillis()).toJson();
        FLog.d$default("PrivateReportConfig", "updateReportConfigCache reportConfigCacheString : " + json, null, 4, null);
        a(json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReportConfig a() {
        return new ReportConfig(true, 100, 43200, 10, CollectionsKt.listOf(EventKt.REPORT_EVENT_TYPE_APPLET_START));
    }

    private final ReportConfigCache b() {
        return new ReportConfigCache(true, 100, 43200000, 10240, CollectionsKt.listOf(EventKt.REPORT_EVENT_TYPE_APPLET_START), -1L);
    }
}

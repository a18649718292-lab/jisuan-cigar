package com.finogeeks.lib.applet.modules.common;

import android.app.Application;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.i.sdk.SDKKeyInfo;
import com.finogeeks.lib.applet.modules.ext.h;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.LicenseConfig;
import com.finogeeks.lib.applet.p012rest.model.LicenseConfigCipherText;
import com.finogeeks.lib.applet.p012rest.model.LicenseConfigInfo;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.PrefDelegate;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.common.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: LicenseConfigManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u000245B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\n2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0019\u0010\fR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0011\u0010\u001f\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0016R\u0016\u0010 \u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R(\u0010#\u001a\u0004\u0018\u00010\u00112\b\u0010\"\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0012\u0010%R+\u0010,\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001b\u00100\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0016R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\b018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/finogeeks/lib/applet/modules/common/LicenseConfigManager;", "", "Landroid/app/Application;", "application", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig", "<init>", "(Landroid/app/Application;Lcom/finogeeks/lib/applet/client/FinStoreConfig;)V", "Lcom/finogeeks/lib/applet/modules/common/LicenseConfigManager$RefreshLicenseConfigCallback;", "callback", "", "checkLicenseConfig", "(Lcom/finogeeks/lib/applet/modules/common/LicenseConfigManager$RefreshLicenseConfigCallback;)V", "", "configCipherText", "", "newCacheTime", "Lcom/finogeeks/lib/applet/rest/model/LicenseConfig;", "getLicenseConfig", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/finogeeks/lib/applet/rest/model/LicenseConfig;", "", "isAndroidDeviceEnabled", "()Z", "isApiUrlValid", "isDeviceAllowed", "refreshLicenseConfig", "Lcom/finogeeks/lib/applet/modules/common/DeviceManager;", "deviceManager", "Lcom/finogeeks/lib/applet/modules/common/DeviceManager;", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "getHasDeviceLicenseRestrict", "hasDeviceLicenseRestrict", "isRefreshing", "Z", "<set-?>", "licenseConfig", "Lcom/finogeeks/lib/applet/rest/model/LicenseConfig;", "()Lcom/finogeeks/lib/applet/rest/model/LicenseConfig;", "licenseConfigPref$delegate", "Lcom/finogeeks/lib/applet/utils/PrefDelegate;", "getLicenseConfigPref", "()Ljava/lang/String;", "setLicenseConfigPref", "(Ljava/lang/String;)V", "licenseConfigPref", "needCheckLicenseConfig$delegate", "Lkotlin/Lazy;", "getNeedCheckLicenseConfig", "needCheckLicenseConfig", "Ljava/util/LinkedList;", "refreshCallbacks", "Ljava/util/LinkedList;", "Companion", "RefreshLicenseConfigCallback", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class LicenseConfigManager {
    static final /* synthetic */ KProperty[] h = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(LicenseConfigManager.class), "licenseConfigPref", "getLicenseConfigPref()Ljava/lang/String;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LicenseConfigManager.class), "needCheckLicenseConfig", "getNeedCheckLicenseConfig()Z"))};
    private LicenseConfig a;
    private final PrefDelegate b;
    private final Lazy c;
    private final DeviceManager d;
    private final LinkedList<b> e;
    private volatile boolean f;
    private final FinStoreConfig g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.common.b$a */
    /* JADX INFO: compiled from: LicenseConfigManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.common.b$b */
    /* JADX INFO: compiled from: LicenseConfigManager.kt */
    public interface b {
        void onFinished(boolean z, boolean z2);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.common.b$c */
    /* JADX INFO: compiled from: LicenseConfigManager.kt */
    static final class c extends Lambda implements Function0<Boolean> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            SDKKeyInfo sdkKeyInfo$finapplet_release = LicenseConfigManager.this.g.getSdkKeyInfo$finapplet_release();
            return Intrinsics.areEqual((Object) (sdkKeyInfo$finapplet_release != null ? Boolean.valueOf(sdkKeyInfo$finapplet_release.e()) : null), (Object) true) && h.a(Boolean.valueOf(LicenseConfigManager.this.g.isOffline()));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.common.b$d */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class d implements com.finogeeks.lib.applet.f.e.d<ApiResponse<LicenseConfigCipherText>> {
        final /* synthetic */ e b;
        final /* synthetic */ e c;

        public d(e eVar, LicenseConfigManager licenseConfigManager, e eVar2) {
            this.b = eVar;
            this.c = eVar2;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<LicenseConfigCipherText>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            LicenseConfigManager.this.f = false;
            this.c.invoke2();
            t.printStackTrace();
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<LicenseConfigCipherText>> call, l<ApiResponse<LicenseConfigCipherText>> response) {
            LicenseConfigInfo config;
            LicenseConfigInfo config2;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            if (!response.d()) {
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                Throwable th = new Throwable(errorMsg);
                LicenseConfigManager.this.f = false;
                this.c.invoke2();
                th.printStackTrace();
                return;
            }
            ApiResponse<LicenseConfigCipherText> apiResponseA = response.a();
            if (apiResponseA == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<com.finogeeks.lib.applet.rest.model.LicenseConfigCipherText>");
            }
            LicenseConfigManager.this.f = false;
            LicenseConfigManager licenseConfigManager = LicenseConfigManager.this;
            LicenseConfigCipherText data = apiResponseA.getData();
            String configCipherText = data != null ? data.getConfigCipherText() : null;
            if (configCipherText == null) {
                configCipherText = "";
            }
            licenseConfigManager.a = licenseConfigManager.a(configCipherText, Long.valueOf(System.currentTimeMillis()));
            LicenseConfigManager licenseConfigManager2 = LicenseConfigManager.this;
            LicenseConfig a = licenseConfigManager2.getA();
            String json = a != null ? a.toJson() : null;
            licenseConfigManager2.a(json != null ? json : "");
            FinStoreConfig finStoreConfig = LicenseConfigManager.this.g;
            LicenseConfig a2 = LicenseConfigManager.this.getA();
            finStoreConfig.setNetDiskUploadSliceSize((a2 == null || (config2 = a2.getConfig()) == null) ? 1048576 : config2.getNetDiskUploadSliceSize());
            FinStoreConfig finStoreConfig2 = LicenseConfigManager.this.g;
            LicenseConfig a3 = LicenseConfigManager.this.getA();
            finStoreConfig2.setApiOverride$finapplet_release((a3 == null || (config = a3.getConfig()) == null) ? true : config.getApiOverride());
            this.b.invoke2();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.common.b$e */
    /* JADX INFO: compiled from: LicenseConfigManager.kt */
    static final class e extends Lambda implements Function0<Unit> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LinkedList linkedList;
            synchronized (LicenseConfigManager.this) {
                linkedList = new LinkedList(LicenseConfigManager.this.e);
                LicenseConfigManager.this.e.clear();
                Unit unit = Unit.INSTANCE;
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                ((b) it.next()).onFinished(LicenseConfigManager.this.getA() != null, true);
            }
            linkedList.clear();
        }
    }

    static {
        new a(null);
    }

    public LicenseConfigManager(Application application, FinStoreConfig finStoreConfig) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        this.g = finStoreConfig;
        this.b = new PrefDelegate(application, finStoreConfig.getStoreName() + "_licenseConfig", "", null, 8, null);
        this.c = LazyKt.lazy(new c());
        this.d = new DeviceManager(application);
        this.e = new LinkedList<>();
        this.a = LicenseConfig.INSTANCE.fromJson(f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        this.b.setValue(this, h[0], str);
    }

    private final String f() {
        return (String) this.b.getValue(this, h[0]);
    }

    private final boolean g() {
        Lazy lazy = this.c;
        KProperty kProperty = h[1];
        return ((Boolean) lazy.getValue()).booleanValue();
    }

    public final boolean c() {
        if (!g()) {
            return true;
        }
        LicenseConfig licenseConfig = this.a;
        if (licenseConfig != null) {
            return licenseConfig.getConfig().isAndroidEnabled();
        }
        return false;
    }

    public final boolean d() {
        String domain;
        if (!g()) {
            return true;
        }
        Object obj = null;
        FLog.d$default("LicenseConfigManager", "isApiUrlValid licenseConfig=" + this.a, null, 4, null);
        LicenseConfig licenseConfig = this.a;
        if (licenseConfig == null || (domain = licenseConfig.getConfig().getDomain()) == null || StringsKt.isBlank(domain)) {
            return false;
        }
        if (Intrinsics.areEqual(domain, ".*")) {
            return true;
        }
        for (Object obj2 : StringsKt.split$default((CharSequence) domain, new String[]{",", "，"}, false, 0, 6, (Object) null)) {
            String str = (String) obj2;
            if (!Intrinsics.areEqual(".*", str)) {
                if (new Regex(str).matches(this.g.getApiServer())) {
                }
            }
            obj = obj2;
        }
        return obj != null;
    }

    public final boolean e() {
        if (!g()) {
            return true;
        }
        LicenseConfig licenseConfig = this.a;
        if (licenseConfig != null) {
            return licenseConfig.getConfig().getDeviceAllowed();
        }
        return false;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LicenseConfig getA() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    /* JADX WARN: Code duplicated, block: B:9:0x002b A[DONT_GENERATE] */
    private final void b(b bVar) {
        FLog.d$default("LicenseConfigManager", "refreshLicenseConfig needCheckLicenseConfig=" + g(), null, 4, null);
        if (g()) {
            synchronized (this) {
                if (bVar != null) {
                    this.e.add(bVar);
                    if (this.f) {
                        return;
                    }
                    this.f = true;
                    Unit unit = Unit.INSTANCE;
                    e eVar = new e();
                    AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
                    String json = CommonKt.getGSon().toJson(this.g);
                    Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
                    AppletApi.a.a(appletApiA, json, a() ? this.d.b() : null, 0, 0L, (String) null, (String) null, 60, (Object) null).a(new d(eVar, this, eVar));
                    return;
                }
                if (this.f) {
                    return;
                }
                this.f = true;
                Unit unit2 = Unit.INSTANCE;
                e eVar2 = new e();
                AppletApi appletApiA2 = com.finogeeks.lib.applet.rest.api.b.a();
                String json2 = CommonKt.getGSon().toJson(this.g);
                Intrinsics.checkExpressionValueIsNotNull(json2, "gSon.toJson(finStoreConfig)");
                AppletApi.a.a(appletApiA2, json2, a() ? this.d.b() : null, 0, 0L, (String) null, (String) null, 60, (Object) null).a(new d(eVar2, this, eVar2));
                return;
                throw th;
            }
        }
        this.a = null;
        if (bVar != null) {
            bVar.onFinished(false, false);
        }
    }

    public final boolean a() {
        SDKKeyInfo sdkKeyInfo$finapplet_release = this.g.getSdkKeyInfo$finapplet_release();
        return Intrinsics.areEqual((Object) (sdkKeyInfo$finapplet_release != null ? Boolean.valueOf(sdkKeyInfo$finapplet_release.c()) : null), (Object) true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LicenseConfig a(String str, Long l) {
        String strDecodeKey;
        if (str != null && !StringsKt.isBlank(str) && (strDecodeKey = FinClipSDKCoreUtil.b.a().decodeKey(str)) != null && !StringsKt.isBlank(strDecodeKey)) {
            try {
                LicenseConfig licenseConfig = (LicenseConfig) CommonKt.getGSon().fromJson(strDecodeKey, LicenseConfig.class);
                if (l != null) {
                    licenseConfig.setCacheTime(l.longValue());
                }
                return licenseConfig;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static /* synthetic */ void a(LicenseConfigManager licenseConfigManager, b bVar, int i, Object obj) {
        if ((i & 1) != 0) {
            bVar = null;
        }
        licenseConfigManager.a(bVar);
    }

    public final void a(b bVar) {
        FLog.d$default("LicenseConfigManager", "checkLicenseConfig needCheckLicenseConfig=" + g(), null, 4, null);
        if (g()) {
            LicenseConfig licenseConfig = this.a;
            if (licenseConfig == null || licenseConfig.isCacheTimeout()) {
                b(bVar);
            } else if (bVar != null) {
                bVar.onFinished(true, false);
            }
        }
    }
}

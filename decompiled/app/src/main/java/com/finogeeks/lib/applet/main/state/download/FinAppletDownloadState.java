package com.finogeeks.lib.applet.main.state.download;

import android.app.Application;
import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.d.filestore.n;
import com.finogeeks.lib.applet.db.entity.DomainCrt;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.i.framework.FrameworkManager;
import com.finogeeks.lib.applet.i.pack.PackageManager;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.state.AbsFinAppletState;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.callback.FinSimpleCallback;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.DomainCrtListResp;
import com.finogeeks.lib.applet.p012rest.model.DomainCrtReq;
import com.finogeeks.lib.applet.p012rest.model.DomainCrtResp;
import com.finogeeks.lib.applet.p012rest.model.Package;
import com.finogeeks.lib.applet.p012rest.model.PackageConfig;
import com.finogeeks.lib.applet.p012rest.model.ValidateDomainCrtValue;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.huawei.hms.network.base.util.HttpUtils;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletDownloadState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001SB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\u001b\u0010\fJ'\u0010#\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0010¢\u0006\u0004\b!\u0010\"J\u0017\u0010(\u001a\u00020\n2\u0006\u0010%\u001a\u00020$H\u0010¢\u0006\u0004\b&\u0010'J'\u0010*\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0000¢\u0006\u0004\b)\u0010\"J\u0017\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\bH\u0010¢\u0006\u0004\b)\u0010\fJ\u001f\u0010/\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010,\u001a\u00020\u000eH\u0000¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b0\u00101J\u0017\u00106\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0011H\u0000¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b7\u0010\fJ\u001f\u0010<\u001a\u00020\n2\u0006\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\bH\u0000¢\u0006\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010G\u001a\u0004\bH\u0010IR\u001b\u0010N\u001a\u00020J8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bK\u0010C\u001a\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006T"}, d2 = {"Lcom/finogeeks/lib/applet/main/state/download/FinAppletDownloadState;", "Lcom/finogeeks/lib/applet/main/state/AbsFinAppletState;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventCallback", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;)V", "", "organId", "", "clearDomainCrts$finapplet_release", "(Ljava/lang/String;)V", "clearDomainCrts", "", "isCheckUpdate", "frameworkVersion", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "finApplet", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "startParams", "Lcom/finogeeks/lib/applet/interfaces/FinCallback;", "Ljava/io/File;", "callback", "downloadSubpackages$finapplet_release", "(ZLjava/lang/String;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;Lcom/finogeeks/lib/applet/interfaces/FinCallback;)V", "downloadSubpackages", "getDomainCrts$finapplet_release", "getDomainCrts", "", "errorCode", ProtocolActivity.EXTRA_TITLE, "message", "onDownloadAppletFailure$finapplet_release", "(ILjava/lang/String;Ljava/lang/String;)V", "onDownloadAppletFailure", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "finAppInfo", "onDownloadAppletSuccess$finapplet_release", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;)V", "onDownloadAppletSuccess", "onGetAppletInfoFailure$finapplet_release", "onGetAppletInfoFailure", com.umeng.analytics.pro.f.U, "isFirstTime", "onGetAppletInfoSuccess$finapplet_release", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;Z)V", "onGetAppletInfoSuccess", "onSubpackagesLoad$finapplet_release", "(Lcom/finogeeks/lib/applet/client/FinAppInfo;Lcom/finogeeks/lib/applet/db/entity/FinApplet;)V", "onSubpackagesLoad", "applet", "saveApplet$finapplet_release", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;)V", "saveApplet", "syncDomainCrts", "codeId", "appId", "updateAppletId$finapplet_release", "(Ljava/lang/String;Ljava/lang/String;)V", "updateAppletId", "Lcom/finogeeks/lib/applet/db/filestore/AppletStore;", "getAppletStore$finapplet_release", "()Lcom/finogeeks/lib/applet/db/filestore/AppletStore;", "appletStore", "Landroid/app/Application;", "application$delegate", "Lkotlin/Lazy;", "getApplication", "()Landroid/app/Application;", "application", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "getFinAppletEventCallback$finapplet_release", "()Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "Lcom/finogeeks/lib/applet/modules/framework/FrameworkManager;", "frameworkManager$delegate", "getFrameworkManager$finapplet_release", "()Lcom/finogeeks/lib/applet/modules/framework/FrameworkManager;", "frameworkManager", "Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "getStoreManager$finapplet_release", "()Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "storeManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public abstract class FinAppletDownloadState extends AbsFinAppletState {
    static final /* synthetic */ KProperty[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletDownloadState.class), "application", "getApplication()Landroid/app/Application;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppletDownloadState.class), "frameworkManager", "getFrameworkManager$finapplet_release()Lcom/finogeeks/lib/applet/modules/framework/FrameworkManager;"))};
    private final Lazy g;
    private final Lazy h;
    private final IFinAppletEventCallback i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$a */
    /* JADX INFO: compiled from: FinAppletDownloadState.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$b */
    /* JADX INFO: compiled from: FinAppletDownloadState.kt */
    static final class b extends Lambda implements Function0<Application> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Application invoke() {
            return FinAppletDownloadState.this.getB().getApplication();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$c */
    /* JADX INFO: compiled from: FinAppletDownloadState.kt */
    static final class c extends Lambda implements Function0<Package> {
        final /* synthetic */ List b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List list) {
            super(0);
            this.b = list;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Package invoke() {
            List list = this.b;
            Object obj = null;
            if (list == null) {
                return null;
            }
            for (Object obj2 : list) {
                Package r3 = (Package) obj2;
                if (Intrinsics.areEqual(r3 != null ? r3.getName() : null, "__APP__")) {
                    obj = obj2;
                    break;
                }
            }
            return (Package) obj;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$d */
    /* JADX INFO: compiled from: FinAppletDownloadState.kt */
    static final class d extends Lambda implements Function0<Package> {
        final /* synthetic */ FinApplet b;
        final /* synthetic */ List c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(FinApplet finApplet, List list) {
            super(0);
            this.b = finApplet;
            this.c = list;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Package invoke() {
            List list;
            List<String> pages;
            PackageConfig packageConfig = this.b.getPackageConfig();
            Object obj = null;
            String entryPagePath = packageConfig != null ? packageConfig.getEntryPagePath() : null;
            if (entryPagePath == null || StringsKt.isBlank(entryPagePath) || (list = this.c) == null) {
                return null;
            }
            for (Object obj2 : list) {
                Package r4 = (Package) obj2;
                if (r4 != null && (pages = r4.getPages()) != null && pages.contains(entryPagePath)) {
                    obj = obj2;
                    break;
                }
            }
            return (Package) obj;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$e */
    /* JADX INFO: compiled from: FinAppletDownloadState.kt */
    static final class e extends Lambda implements Function5<Boolean, String, FinApplet, Package, FinCallback<File>, Unit> {
        e() {
            super(5);
        }

        public final void a(boolean z, String frameworkVersion, FinApplet finApplet, Package pack, FinCallback<File> callback) {
            Intrinsics.checkParameterIsNotNull(frameworkVersion, "frameworkVersion");
            Intrinsics.checkParameterIsNotNull(finApplet, "finApplet");
            Intrinsics.checkParameterIsNotNull(pack, "pack");
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            PackageManager packageManager = FinAppletDownloadState.this.k().getPackageManager();
            FinAppInfo finAppInfo = finApplet.toFinAppInfo();
            finAppInfo.setFinStoreConfig(FinAppletDownloadState.this.getE().x());
            File fileA = packageManager.a(pack, finAppInfo);
            if (fileA.exists()) {
                callback.onSuccess(fileA);
            } else {
                FinAppletDownloadState.this.f().a(FinAppletDownloadState.this.g().getFrom(), z, frameworkVersion, finApplet, pack, callback);
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, FinApplet finApplet, Package r10, FinCallback<File> finCallback) {
            a(bool.booleanValue(), str, finApplet, r10, finCallback);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$f */
    /* JADX INFO: compiled from: FinAppletDownloadState.kt */
    public static final class f extends FinSimpleCallback<File> {
        final /* synthetic */ e a;
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;
        final /* synthetic */ FinApplet d;
        final /* synthetic */ Package e;
        final /* synthetic */ FinCallback f;

        f(e eVar, boolean z, String str, FinApplet finApplet, Package r5, FinCallback finCallback) {
            this.a = eVar;
            this.b = z;
            this.c = str;
            this.d = finApplet;
            this.e = r5;
            this.f = finCallback;
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            this.a.a(this.b, this.c, this.d, this.e, this.f);
        }

        @Override // com.finogeeks.lib.applet.modules.callback.FinSimpleCallback, com.finogeeks.lib.applet.interfaces.FinCallback
        public void onSuccess(File result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            this.a.a(this.b, this.c, this.d, this.e, this.f);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$g */
    /* JADX INFO: compiled from: FinAppletDownloadState.kt */
    static final class g extends Lambda implements Function0<FrameworkManager> {
        g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FrameworkManager invoke() {
            return new FrameworkManager(FinAppletDownloadState.this.w(), FinAppletDownloadState.this.e(), FinAppletDownloadState.this.getI());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$h */
    /* JADX INFO: compiled from: RestUtil.kt */
    public static final class h implements com.finogeeks.lib.applet.f.e.d<ApiResponse<String>> {
        final /* synthetic */ String b;
        final /* synthetic */ com.finogeeks.lib.applet.d.filestore.f c;

        public h(String str, com.finogeeks.lib.applet.d.filestore.f fVar) {
            this.b = str;
            this.c = fVar;
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<String>> call, Throwable t) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            FLog.d$default("RestUtil", "request onFailure:" + t.getLocalizedMessage(), null, 4, null);
            FLog.e$default("DownloadState", "Service exception，domain cert request failed  " + t.getLocalizedMessage() + ' ', null, 4, null);
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<String>> call, l<ApiResponse<String>> response) {
            String strDecodeKey;
            DomainCrtListResp domainCrtListResp;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            ArrayList<DomainCrt> arrayList = null;
            if (!response.d()) {
                FLog.d$default("RestUtil", "response is not successful:" + response, null, 4, null);
                ApiError apiErrorConvert = ApiError.INSTANCE.convert(response);
                String errorMsg = apiErrorConvert.getErrorMsg();
                if (StringsKt.isBlank(errorMsg)) {
                    errorMsg = apiErrorConvert.getBodyError();
                }
                FLog.e$default("DownloadState", "Service exception，domain cert request failed  " + new Throwable(errorMsg).getLocalizedMessage() + ' ', null, 4, null);
                return;
            }
            ApiResponse<String> apiResponseA = response.a();
            if (apiResponseA == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.ApiResponse<kotlin.String>");
            }
            ApiResponse<String> apiResponse = apiResponseA;
            FLog.d$default("DownloadState", "getDomainCrts \r\n " + apiResponse, null, 4, null);
            String data = apiResponse.getData();
            if (data == null || StringsKt.isBlank(data) || (strDecodeKey = FinClipSDKCoreUtil.b.a().decodeKey(data)) == null || StringsKt.isBlank(strDecodeKey)) {
                return;
            }
            try {
                domainCrtListResp = (DomainCrtListResp) CommonKt.getGSon().fromJson(strDecodeKey, DomainCrtListResp.class);
            } catch (Exception e) {
                e.printStackTrace();
                domainCrtListResp = null;
            }
            if (domainCrtListResp != null) {
                List<DomainCrtResp> domains = domainCrtListResp.getDomains();
                if (domains != null) {
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(domains, 10));
                    for (DomainCrtResp domainCrtResp : domains) {
                        String str = this.b;
                        String domain = domainCrtResp.getDomain();
                        if (domain == null) {
                            domain = "";
                        }
                        String crt = domainCrtResp.getCrt();
                        String str2 = crt != null ? crt : "";
                        Boolean expired = domainCrtResp.getExpired();
                        arrayList.add(new DomainCrt(str, domain, str2, expired != null ? expired.booleanValue() : false));
                    }
                }
                if (arrayList != null) {
                    for (DomainCrt domainCrt : arrayList) {
                        String crt2 = domainCrt.getCrt();
                        if (crt2 == null || StringsKt.isBlank(crt2)) {
                            com.finogeeks.lib.applet.d.filestore.f fVar = this.c;
                            String domain2 = domainCrt.getDomain();
                            Intrinsics.checkExpressionValueIsNotNull(domain2, "domainCrt.domain");
                            fVar.g(domain2);
                        } else {
                            this.c.h(domainCrt);
                        }
                    }
                }
                FinAppletDownloadState.this.c(this.b);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$i */
    /* JADX INFO: compiled from: FinAppletDownloadState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean c;
        final /* synthetic */ FinAppInfo d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$i$a */
        /* JADX INFO: compiled from: FinAppletDownloadState.kt */
        static final class a implements Runnable {
            final /* synthetic */ FinAppProcessClient.AppletLoadingCallback c;

            a(FinAppProcessClient.AppletLoadingCallback appletLoadingCallback) {
                this.c = appletLoadingCallback;
            }

            @Override // java.lang.Runnable
            public final void run() {
                FinAppProcessClient.AppletLoadingCallback appletLoadingCallback = this.c;
                i iVar = i.this;
                appletLoadingCallback.showCustomContent(iVar.d, FinAppletDownloadState.this.getB(), new FinAppProcessClient.AppletCustomContentHandler());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(boolean z, FinAppInfo finAppInfo) {
            super(0);
            this.c = z;
            this.d = finAppInfo;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppProcessClient.AppletLoadingCallback appletLoadingCallback;
            FinAppletDownloadState.this.i().a(false, false);
            if (this.c && (appletLoadingCallback = FinAppProcessClient.INSTANCE.getAppletLoadingCallback()) != null && appletLoadingCallback.shouldShowCustomContent(this.d)) {
                FinAppletDownloadState.this.getB().runOnUiThread(new a(appletLoadingCallback));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$j */
    /* JADX INFO: compiled from: FinAppletDownloadState.kt */
    static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ FinApplet c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(FinApplet finApplet) {
            super(0);
            this.c = finApplet;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FinAppletDownloadState.this.i().a(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.m.e.g$k */
    /* JADX INFO: compiled from: FinAppletDownloadState.kt */
    static final class k extends Lambda implements Function1 {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, String str2) {
            super(1);
            this.b = str;
            this.c = str2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                receiver.a(this.b, this.c);
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinAppletDownloadState(Host host, IFinAppletEventCallback finAppletEventCallback) {
        super(host);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(finAppletEventCallback, "finAppletEventCallback");
        this.i = finAppletEventCallback;
        this.g = LazyKt.lazy(new b());
        this.h = LazyKt.lazy(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(String str) {
        List<? extends DomainCrt> listEmptyList;
        FinClipSDKCoreManager finClipSDKCoreManagerA = FinClipSDKCoreUtil.b.a();
        List<DomainCrt> listG = v().a(str).g();
        if (listG != null) {
            listEmptyList = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(listG, 10));
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                DomainCrt domainCrt = ((DomainCrt) it.next()).deepCopy();
                Intrinsics.checkExpressionValueIsNotNull(domainCrt, "domainCrt");
                String domain = domainCrt.getDomain();
                if (domain == null) {
                    domain = "";
                }
                domainCrt.setDomain(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.removePrefix(StringsKt.removePrefix(domain, (CharSequence) HttpUtils.HTTP_PREFIX), (CharSequence) "https://"), "/", (String) null, 2, (Object) null), ":", (String) null, 2, (Object) null), "：", (String) null, 2, (Object) null));
                String crt = domainCrt.getCrt();
                String str2 = crt != null ? crt : "";
                String strDecodeKey = finClipSDKCoreManagerA.decodeKey(str2);
                if (strDecodeKey == null || StringsKt.isBlank(strDecodeKey)) {
                    strDecodeKey = finClipSDKCoreManagerA.decodeKeyBySM(str2);
                }
                domainCrt.setCrt(strDecodeKey);
                listEmptyList.add(domainCrt);
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        FLog.d$default("DownloadState", "syncDomainCrts \r\n " + listEmptyList, null, 4, null);
        getE().a(str, listEmptyList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Application w() {
        Lazy lazy = this.g;
        KProperty kProperty = j[0];
        return (Application) lazy.getValue();
    }

    public final com.finogeeks.lib.applet.d.filestore.b s() {
        return v().b();
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final IFinAppletEventCallback getI() {
        return this.i;
    }

    public final FrameworkManager u() {
        Lazy lazy = this.h;
        KProperty kProperty = j[1];
        return (FrameworkManager) lazy.getValue();
    }

    public final StoreManager v() {
        StoreManager.a aVar = StoreManager.n;
        Application application = getB().getApplication();
        Intrinsics.checkExpressionValueIsNotNull(application, "activity.application");
        return StoreManager.a.a(aVar, application, false, 2, null);
    }

    public final void b(FinApplet applet) {
        Intrinsics.checkParameterIsNotNull(applet, "applet");
        if (u.b((CharSequence) g().getCustomAppAvatar())) {
            applet.setIcon(g().getCustomAppAvatar());
        }
        if (u.b((CharSequence) g().getCustomAppTitle())) {
            applet.setName(g().getCustomAppTitle());
        }
        s().b(applet);
        if (Intrinsics.areEqual(applet.getAppletType(), "release")) {
            n nVarE = v().e();
            String userId = e().getUserId();
            Intrinsics.checkExpressionValueIsNotNull(userId, "finAppConfig.userId");
            nVarE.a(applet, userId);
        }
    }

    public final void a(FinAppInfo finAppInfo, boolean z) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        a(finAppInfo, new i(z, finAppInfo));
    }

    public void a(FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Host.a(getE(), finAppInfo, false, 2, (Object) null);
        i().b(false);
    }

    public void a(int i2, String title, String message) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(message, "message");
        i().b(false, i2, title, message);
    }

    public final void a(FinAppInfo finAppInfo, FinApplet finApplet) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        Intrinsics.checkParameterIsNotNull(finApplet, "finApplet");
        a(finAppInfo, new j(finApplet));
    }

    public final void a(String codeId, String appId) {
        Intrinsics.checkParameterIsNotNull(codeId, "codeId");
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        getE().a("updateAppletId", new k(codeId, appId));
    }

    public final void a(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        com.finogeeks.lib.applet.d.filestore.f fVarA = v().a(str);
        List<DomainCrt> listG = fVarA.g();
        FLog.d$default("DownloadState", "clearDomainCrts " + listG, null, 4, null);
        if (listG == null || listG.isEmpty()) {
            return;
        }
        fVarA.a();
        c(str);
    }

    public final void b(int i2, String title, String message) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(message, "message");
        i().a(false, i2, title, message);
    }

    public final void b(String str) {
        LinkedHashMap linkedHashMap;
        if (str == null || str.length() == 0 || g().isLocalInterfaceApplet()) {
            return;
        }
        com.finogeeks.lib.applet.d.filestore.f fVarA = v().a(str);
        List<DomainCrt> listG = fVarA.g();
        if (listG != null) {
            linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listG, 10)), 16));
            for (DomainCrt domainCrt : listG) {
                String domain = domainCrt.getDomain();
                String str2 = "";
                if (domain == null) {
                    domain = "";
                }
                String strA = b0.a(domainCrt.getCrt());
                if (strA != null) {
                    str2 = strA;
                }
                Pair pair = TuplesKt.to(domain, new ValidateDomainCrtValue(str2, domainCrt.getExpired()));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            linkedHashMap = null;
        }
        FLog.d$default("DownloadState", "getDomainCrts \r\n " + linkedHashMap, null, 4, null);
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json = CommonKt.getGSon().toJson(l());
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
        DomainCrtReq domainCrtReq = new DomainCrtReq(str, linkedHashMap);
        domainCrtReq.generateSign(l().getSdkSecret(), l().getCryptType());
        appletApiA.a(json, domainCrtReq).a(new h(str, fVarA));
    }

    public final void a(boolean z, String frameworkVersion, FinApplet finApplet, FinAppInfo.StartParams startParams, FinCallback<File> callback) {
        Package packageInvoke;
        Object next;
        String str;
        List<String> pages;
        Object next2;
        String str2;
        String strRemovePrefix;
        Intrinsics.checkParameterIsNotNull(frameworkVersion, "frameworkVersion");
        Intrinsics.checkParameterIsNotNull(finApplet, "finApplet");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        List<Package> packages = finApplet.getPackages();
        c cVar = new c(packages);
        d dVar = new d(finApplet, packages);
        e eVar = new e();
        Package packageInvoke2 = cVar.invoke();
        String strH = (startParams == null || (str2 = startParams.pageURL) == null || (strRemovePrefix = StringsKt.removePrefix(str2, (CharSequence) "/")) == null) ? null : u.h(strRemovePrefix);
        if (strH == null || StringsKt.isBlank(strH)) {
            packageInvoke = dVar.invoke();
        } else if (packages != null) {
            Iterator<T> it = packages.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                Package r4 = (Package) next;
                if (r4 == null || (pages = r4.getPages()) == null) {
                    str = null;
                } else {
                    Iterator<T> it2 = pages.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!Intrinsics.areEqual(u.h((String) next2), strH));
                    str = (String) next2;
                }
            } while (str == null);
            packageInvoke = (Package) next;
        } else {
            packageInvoke = null;
        }
        if (packageInvoke == null) {
            if (packageInvoke2 == null) {
                callback.onError(Error.ErrorCodePageNotFound, u.a(getB().getString(R.string.fin_applet_page_not_found_notice), null, 1, null));
                return;
            } else {
                eVar.a(z, frameworkVersion, finApplet, packageInvoke2, callback);
                return;
            }
        }
        if (!Intrinsics.areEqual((Object) packageInvoke.getIndependent(), (Object) true) && packageInvoke2 != null && !Intrinsics.areEqual(packageInvoke, packageInvoke2)) {
            eVar.a(z, frameworkVersion, finApplet, packageInvoke2, new f(eVar, z, frameworkVersion, finApplet, packageInvoke, callback));
        } else {
            eVar.a(z, frameworkVersion, finApplet, packageInvoke, callback);
        }
    }
}

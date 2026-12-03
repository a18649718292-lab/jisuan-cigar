package com.finogeeks.lib.applet.sync;

import android.app.Application;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.f.e.l;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.model.Error;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.common.DeviceManager;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.report.IEventRecorder;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import com.finogeeks.lib.applet.p012rest.model.ApiError;
import com.finogeeks.lib.applet.p012rest.model.ApiResponse;
import com.finogeeks.lib.applet.p012rest.model.AppletInfoReq;
import com.finogeeks.lib.applet.p012rest.model.AppletInfoReqExt;
import com.finogeeks.lib.applet.p012rest.model.AppletInfoVersionReq;
import com.finogeeks.lib.applet.p012rest.model.DecryptInfo;
import com.finogeeks.lib.applet.p012rest.model.EncryptInfo;
import com.finogeeks.lib.applet.p012rest.model.Exp;
import com.finogeeks.lib.applet.p012rest.model.FinStoreApp;
import com.finogeeks.lib.applet.p012rest.model.GrayAppletVersionConfig;
import com.finogeeks.lib.applet.p012rest.model.GrayAppletVersionReq;
import com.finogeeks.lib.applet.rest.api.AppletApi;
import com.finogeeks.lib.applet.sdk.api.ILocalInterfaceAppletHandler;
import com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.LocalInterfaceFinAppletRequest;
import com.finogeeks.lib.applet.sdk.model.FetchAppletInfo;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.google.android.gms.common.internal.ImagesContract;
import com.umeng.analytics.pro.bt;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.n.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppInfoManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001PB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ³\u0001\u0010\"\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001e0\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b\"\u0010#J}\u0010\"\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010%\u001a\u00020\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001e0\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\b\"\u0010&J\u008f\u0001\u0010\"\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0014\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010)0(0'2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001e0\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b\"\u0010+J\u009d\u0001\u0010.\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u001a\u0010*\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010)0,0(0'2\u0006\u0010-\u001a\u00020\u00102\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001e0\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001e0\u001dH\u0003¢\u0006\u0004\b.\u0010/J\u0083\u0001\u00101\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001e0\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u00100\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u00102J{\u0010?\u001a\u00020\u001e2\b\u00103\u001a\u0004\u0018\u00010\u00102\u0006\u00104\u001a\u00020\u00102\b\u00105\u001a\u0004\u0018\u00010\u00102\b\u00106\u001a\u0004\u0018\u00010\n2\b\u00107\u001a\u0004\u0018\u00010\f2\b\u00108\u001a\u0004\u0018\u00010\u00102\b\u00109\u001a\u0004\u0018\u00010\u00102\u0006\u0010:\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u00102\u0006\u0010>\u001a\u00020=2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b?\u0010@J#\u0010B\u001a\u00020\u001e2\b\u0010A\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010DR\u001b\u0010I\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010KR\u0014\u0010O\u001a\u00020L8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006Q"}, d2 = {"Lcom/finogeeks/lib/applet/sync/FinAppInfoManager;", "", "Landroid/app/Application;", "application", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "finStoreConfig", "<init>", "(Landroid/app/Application;Lcom/finogeeks/lib/applet/client/FinAppConfig;Lcom/finogeeks/lib/applet/client/FinStoreConfig;)V", "", TypedValues.TransitionType.S_FROM, "", "forComponent", "_componentAllowLoadApplet", "isLocalInterfaceApplet", "", "appId", "appType", "sequence", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "localApplet", "", "Lcom/finogeeks/lib/applet/rest/model/GrayAppletVersionConfig;", "grayAppletVersionConfigs", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "startParams", "", "extraData", "Lkotlin/Function1;", "", "onSuccess", "Lcom/finogeeks/lib/applet/rest/model/ApiError;", "onError", "getAppletInfo", "(IZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Ljava/util/List;Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "codeId", "mopQrCodeSign", "(IZZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", "Lcom/finogeeks/lib/applet/rest/model/ApiResponse;", "Lcom/finogeeks/lib/applet/rest/model/FinStoreApp;", NotificationCompat.CATEGORY_CALL, "(IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/finogeeks/lib/applet/rest/model/EncryptInfo;", "uuid", "getAppletInfoV2", "(IZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/finogeeks/lib/applet/db/entity/FinApplet;Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "isSync", "getLocalInterfaceAppletInfo", "(ZZLjava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)V", "appletType", "appletId", "appletVersion", "appletSequence", "isGrayVersion", "frameworkVersion", "organId", "apiUrl", ImagesContract.URL, "desc", "", "timestamp", "recordAccessExceptionEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JI)V", "finApplet", "updateSequence", "(Lcom/finogeeks/lib/applet/db/entity/FinApplet;Ljava/lang/Integer;)V", "Landroid/app/Application;", "deviceId$delegate", "Lkotlin/Lazy;", "getDeviceId", "()Ljava/lang/String;", "deviceId", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "getStoreManager", "()Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "storeManager", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FinAppInfoManager {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FinAppInfoManager.class), "deviceId", "getDeviceId()Ljava/lang/String;"))};
    public static final a f = new a(null);
    private final Lazy a;
    private final Application b;
    private final FinAppConfig c;
    private final FinStoreConfig d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.b$a */
    /* JADX INFO: compiled from: FinAppInfoManager.kt */
    public static final class a {
        private a() {
        }

        public final boolean a(boolean z, boolean z2, FinApplet finApplet) {
            Intrinsics.checkParameterIsNotNull(finApplet, "finApplet");
            if (z) {
                return ((finApplet.isApplet() && z2) || finApplet.isComponent()) ? false : true;
            }
            return finApplet.isComponent();
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.b$b */
    /* JADX INFO: compiled from: FinAppInfoManager.kt */
    static final class b extends Lambda implements Function0<String> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return new DeviceManager(FinAppInfoManager.this.b).a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.b$c */
    /* JADX INFO: compiled from: FinAppInfoManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001J&\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J4\u0010\n\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u00072\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\fH\u0017¨\u0006\r"}, d2 = {"com/finogeeks/lib/applet/sync/FinAppInfoManager$getAppletInfo$7", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Callback;", "Lcom/finogeeks/lib/applet/rest/model/ApiResponse;", "Lcom/finogeeks/lib/applet/rest/model/FinStoreApp;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", bt.aG, "", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class c implements com.finogeeks.lib.applet.f.e.d<ApiResponse<FinStoreApp>> {
        final /* synthetic */ String b;
        final /* synthetic */ FinApplet c;
        final /* synthetic */ boolean d;
        final /* synthetic */ boolean e;
        final /* synthetic */ Function1 f;
        final /* synthetic */ Integer g;
        final /* synthetic */ Function1 h;
        final /* synthetic */ Ref.ObjectRef i;
        final /* synthetic */ String j;
        final /* synthetic */ String k;
        final /* synthetic */ int l;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.b$c$a */
        /* JADX INFO: compiled from: FinAppInfoManager.kt */
        static final class a extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<c>, Unit> {
            final /* synthetic */ l c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(l lVar) {
                super(1);
                this.c = lVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r15v10, types: [T, java.lang.String] */
            public final void a(com.finogeeks.lib.applet.modules.ext.b<c> receiver) {
                FinApplet finApplet;
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                if (!this.c.d()) {
                    ApiError apiErrorTranslateSpecificError$default = ApiError.translateSpecificError$default(ApiError.INSTANCE.convert(this.c), Error.ErrorCodeGetAppletInfoFailed, ContextKt.getLocalResString(FinAppInfoManager.this.b, R.string.fin_applet_error_code_get_applet_info_failed, new Object[0]), FinAppInfoManager.this.b, 0, 8, null);
                    c.this.f.invoke(apiErrorTranslateSpecificError$default);
                    c.this.i.element = apiErrorTranslateSpecificError$default.getBodyError();
                    c cVar = c.this;
                    FinAppInfoManager finAppInfoManager = FinAppInfoManager.this;
                    String str = cVar.b;
                    String str2 = cVar.j;
                    Integer num = cVar.g;
                    String apiServer = finAppInfoManager.d.getApiServer();
                    c cVar2 = c.this;
                    finAppInfoManager.a(str, str2, null, num, null, null, null, apiServer, cVar2.k, (String) cVar2.i.element, System.currentTimeMillis(), c.this.l);
                    return;
                }
                Object objA = this.c.a();
                if (objA == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(objA, "response.body()!!");
                ApiResponse apiResponse = (ApiResponse) objA;
                FinStoreApp finStoreApp = (FinStoreApp) apiResponse.getData();
                if ((finStoreApp == null || (finApplet = finStoreApp.toFinApplet(null, null, FinAppInfoManager.this.b().b(), u.g(c.this.b), FinAppInfoManager.this.d.getApiServer(), null, apiResponse.getHashcode())) == null) && (finApplet = c.this.c) == null) {
                    Intrinsics.throwNpe();
                }
                a aVar = FinAppInfoManager.f;
                c cVar3 = c.this;
                if (aVar.a(cVar3.d, cVar3.e, finApplet)) {
                    c cVar4 = c.this;
                    cVar4.f.invoke(ApiError.INSTANCE.withError(ContextKt.getLocalResString(FinAppInfoManager.this.b, R.string.fat_incorrect_project_type, Integer.valueOf(finApplet.getProjectType())), Error.ErrorCodeIncorrectProjectType));
                } else {
                    c cVar5 = c.this;
                    FinAppInfoManager.this.a(finApplet, cVar5.g);
                    finApplet.setHashcode(apiResponse.getHashcode());
                    c.this.h.invoke(finApplet);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<c> bVar) {
                a(bVar);
                return Unit.INSTANCE;
            }
        }

        c(String str, FinApplet finApplet, boolean z, boolean z2, Function1 function1, Integer num, Function1 function2, Ref.ObjectRef objectRef, String str2, String str3, int i) {
            this.b = str;
            this.c = finApplet;
            this.d = z;
            this.e = z2;
            this.f = function1;
            this.g = num;
            this.h = function2;
            this.i = objectRef;
            this.j = str2;
            this.k = str3;
            this.l = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<FinStoreApp>> call, Throwable t) {
            T t2;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            if (t instanceof SocketTimeoutException) {
                Ref.ObjectRef objectRef = this.i;
                String localizedMessage = ((SocketTimeoutException) t).getLocalizedMessage();
                if (StringsKt.isBlank(localizedMessage)) {
                    t2 = localizedMessage;
                    t2 = "Socket timeout";
                }
                t2 = localizedMessage;
                Intrinsics.checkExpressionValueIsNotNull(t2, "t.localizedMessage.ifBlank { \"Socket timeout\" }");
                objectRef.element = t2;
                this.f.invoke(ApiError.INSTANCE.withError(ContextKt.getLocalResString(FinAppInfoManager.this.b, R.string.fin_applet_error_code_get_applet_info_failed, new Object[0]), Error.ErrorCodeGetAppletInfoFailed));
            } else {
                this.i.element = u.g(t.getLocalizedMessage());
                this.f.invoke(ApiError.INSTANCE.withError(ContextKt.getLocalResString(FinAppInfoManager.this.b, R.string.fin_applet_error_code_get_applet_info_failed, new Object[0]), Error.ErrorCodeGetAppletInfoFailed));
            }
            FinAppInfoManager finAppInfoManager = FinAppInfoManager.this;
            finAppInfoManager.a(this.b, this.j, null, this.g, null, null, null, finAppInfoManager.d.getApiServer(), this.k, (String) this.i.element, System.currentTimeMillis(), this.l);
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<FinStoreApp>> call, l<ApiResponse<FinStoreApp>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            com.finogeeks.lib.applet.modules.ext.d.a(this, null, new a(response), 1, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.b$d */
    /* JADX INFO: compiled from: FinAppInfoManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00020\u0001J,\u0010\u0005\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J@\u0010\u000b\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00020\b2\u001a\u0010\f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00020\rH\u0017¨\u0006\u000e"}, d2 = {"com/finogeeks/lib/applet/sync/FinAppInfoManager$getAppletInfoV2$1", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Callback;", "Lcom/finogeeks/lib/applet/rest/model/ApiResponse;", "Lcom/finogeeks/lib/applet/rest/model/EncryptInfo;", "Lcom/finogeeks/lib/applet/rest/model/FinStoreApp;", "onFailure", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/retrofit2/Call;", bt.aG, "", "onResponse", "response", "Lcom/finogeeks/lib/applet/externallib/retrofit2/Response;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class d implements com.finogeeks.lib.applet.f.e.d<ApiResponse<EncryptInfo<FinStoreApp>>> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ Function1 d;
        final /* synthetic */ FinApplet e;
        final /* synthetic */ boolean f;
        final /* synthetic */ boolean g;
        final /* synthetic */ Integer h;
        final /* synthetic */ Function1 i;
        final /* synthetic */ Ref.ObjectRef j;
        final /* synthetic */ String k;
        final /* synthetic */ String l;
        final /* synthetic */ int m;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.b$d$a */
        /* JADX INFO: compiled from: FinAppInfoManager.kt */
        static final class a extends Lambda implements Function1<com.finogeeks.lib.applet.modules.ext.b<d>, Unit> {
            final /* synthetic */ l c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(l lVar) {
                super(1);
                this.c = lVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r15v10, types: [T, java.lang.String] */
            public final void a(com.finogeeks.lib.applet.modules.ext.b<d> receiver) {
                FinApplet finApplet;
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                if (!this.c.d()) {
                    ApiError apiErrorTranslateSpecificError$default = ApiError.translateSpecificError$default(ApiError.INSTANCE.convert(this.c), Error.ErrorCodeGetAppletInfoFailed, ContextKt.getLocalResString(FinAppInfoManager.this.b, R.string.fin_applet_error_code_get_applet_info_failed, new Object[0]), FinAppInfoManager.this.b, 0, 8, null);
                    d.this.d.invoke(apiErrorTranslateSpecificError$default);
                    d.this.j.element = apiErrorTranslateSpecificError$default.getBodyError();
                    d dVar = d.this;
                    FinAppInfoManager finAppInfoManager = FinAppInfoManager.this;
                    String str = dVar.c;
                    String str2 = dVar.k;
                    Integer num = dVar.h;
                    String apiServer = finAppInfoManager.d.getApiServer();
                    d dVar2 = d.this;
                    finAppInfoManager.a(str, str2, null, num, null, null, null, apiServer, dVar2.l, (String) dVar2.j.element, System.currentTimeMillis(), d.this.m);
                    return;
                }
                Object objA = this.c.a();
                if (objA == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(objA, "response.body()!!");
                ApiResponse apiResponse = (ApiResponse) objA;
                EncryptInfo encryptInfo = (EncryptInfo) apiResponse.getData();
                if (encryptInfo != null) {
                    DecryptInfo decryptInfo = encryptInfo.decryptInfo(FinAppInfoManager.this.d.getSdkSecret(), FinStoreApp.class);
                    if (Intrinsics.areEqual(decryptInfo.getUuid(), d.this.b)) {
                        Object data = decryptInfo.getData();
                        if (data == null) {
                            Intrinsics.throwNpe();
                        }
                        finApplet = ((FinStoreApp) data).toFinApplet(null, null, FinAppInfoManager.this.b().b(), u.g(d.this.c), FinAppInfoManager.this.d.getApiServer(), null, apiResponse.getHashcode());
                    } else {
                        d dVar3 = d.this;
                        Function1 function1 = dVar3.d;
                        ApiError apiErrorWithError = ApiError.INSTANCE.withError(u.a(ContextKt.getLocalResString(FinAppInfoManager.this.b, R.string.fin_applet_error_code_applet_info_decrypt_failed, new Object[0]), null, 1, null), Error.ErrorCodeGetAppletInfoDecryptFailed);
                        apiErrorWithError.setHttpStatusCode(500);
                        function1.invoke(apiErrorWithError);
                        finApplet = null;
                    }
                } else {
                    finApplet = d.this.e;
                }
                if (finApplet == null) {
                    Intrinsics.throwNpe();
                }
                a aVar = FinAppInfoManager.f;
                d dVar4 = d.this;
                if (aVar.a(dVar4.f, dVar4.g, finApplet)) {
                    d dVar5 = d.this;
                    dVar5.d.invoke(ApiError.INSTANCE.withError(ContextKt.getLocalResString(FinAppInfoManager.this.b, R.string.fat_incorrect_project_type, Integer.valueOf(finApplet.getProjectType())), Error.ErrorCodeIncorrectProjectType));
                } else {
                    d dVar6 = d.this;
                    FinAppInfoManager.this.a(finApplet, dVar6.h);
                    finApplet.setHashcode(apiResponse.getHashcode());
                    d.this.i.invoke(finApplet);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.modules.ext.b<d> bVar) {
                a(bVar);
                return Unit.INSTANCE;
            }
        }

        d(String str, String str2, Function1 function1, FinApplet finApplet, boolean z, boolean z2, Integer num, Function1 function2, Ref.ObjectRef objectRef, String str3, String str4, int i) {
            this.b = str;
            this.c = str2;
            this.d = function1;
            this.e = finApplet;
            this.f = z;
            this.g = z2;
            this.h = num;
            this.i = function2;
            this.j = objectRef;
            this.k = str3;
            this.l = str4;
            this.m = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
        @Override // com.finogeeks.lib.applet.f.e.d
        public void onFailure(com.finogeeks.lib.applet.f.e.b<ApiResponse<EncryptInfo<FinStoreApp>>> call, Throwable t) {
            T t2;
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(t, "t");
            if (t instanceof SocketTimeoutException) {
                Ref.ObjectRef objectRef = this.j;
                String localizedMessage = ((SocketTimeoutException) t).getLocalizedMessage();
                if (StringsKt.isBlank(localizedMessage)) {
                    t2 = localizedMessage;
                    t2 = "Socket timeout";
                }
                t2 = localizedMessage;
                Intrinsics.checkExpressionValueIsNotNull(t2, "t.localizedMessage.ifBlank { \"Socket timeout\" }");
                objectRef.element = t2;
                this.d.invoke(ApiError.INSTANCE.withError(ContextKt.getLocalResString(FinAppInfoManager.this.b, R.string.fin_applet_error_code_get_applet_info_failed, new Object[0]), Error.ErrorCodeGetAppletInfoFailed));
            } else {
                this.j.element = u.g(t.getLocalizedMessage());
                this.d.invoke(ApiError.INSTANCE.withError(ContextKt.getLocalResString(FinAppInfoManager.this.b, R.string.fin_applet_error_code_get_applet_info_failed, new Object[0]), Error.ErrorCodeGetAppletInfoFailed));
            }
            FinAppInfoManager finAppInfoManager = FinAppInfoManager.this;
            finAppInfoManager.a(this.c, this.k, null, this.h, null, null, null, finAppInfoManager.d.getApiServer(), this.l, (String) this.j.element, System.currentTimeMillis(), this.m);
        }

        @Override // com.finogeeks.lib.applet.f.e.d
        public void onResponse(com.finogeeks.lib.applet.f.e.b<ApiResponse<EncryptInfo<FinStoreApp>>> call, l<ApiResponse<EncryptInfo<FinStoreApp>>> response) {
            Intrinsics.checkParameterIsNotNull(call, "call");
            Intrinsics.checkParameterIsNotNull(response, "response");
            com.finogeeks.lib.applet.modules.ext.d.a(this, null, new a(response), 1, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.n.b$e */
    /* JADX INFO: compiled from: FinAppInfoManager.kt */
    public static final class e implements FinCallback<FetchAppletInfo> {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ Map d;
        final /* synthetic */ boolean e;
        final /* synthetic */ boolean f;
        final /* synthetic */ Function1 g;
        final /* synthetic */ CountDownLatch h;
        final /* synthetic */ Function1 i;

        e(String str, String str2, Map map, boolean z, boolean z2, Function1 function1, CountDownLatch countDownLatch, Function1 function2) {
            this.b = str;
            this.c = str2;
            this.d = map;
            this.e = z;
            this.f = z2;
            this.g = function1;
            this.h = countDownLatch;
            this.i = function2;
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(FetchAppletInfo result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            FinApplet finApplet = com.finogeeks.lib.applet.i.g.a.a(result).toFinApplet(IFinAppletRequest.Type.LOCAL_INTERFACE.name(), null, FinAppInfoManager.this.b().b(), u.g(this.b), this.c, this.d, null);
            if (FinAppInfoManager.f.a(this.e, this.f, finApplet)) {
                this.g.invoke(ApiError.INSTANCE.withError(ContextKt.getLocalResString(FinAppInfoManager.this.b, R.string.fat_incorrect_project_type, Integer.valueOf(finApplet.getProjectType())), Error.ErrorCodeIncorrectProjectType));
                this.h.countDown();
            } else {
                this.i.invoke(finApplet);
                this.h.countDown();
            }
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onError(int i, String str) {
            ApiError apiErrorWithError = ApiError.INSTANCE.withError(u.g(str), i);
            apiErrorWithError.setHttpStatusCode(i);
            this.g.invoke(apiErrorWithError);
            this.h.countDown();
        }

        @Override // com.finogeeks.lib.applet.interfaces.FinCallback
        public void onProgress(int i, String str) {
        }
    }

    public FinAppInfoManager(Application application, FinAppConfig finAppConfig, FinStoreConfig finStoreConfig) {
        Intrinsics.checkParameterIsNotNull(application, "application");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        this.b = application;
        this.c = finAppConfig;
        this.d = finStoreConfig;
        this.a = LazyKt.lazy(new b());
    }

    private final String a() {
        Lazy lazy = this.a;
        KProperty kProperty = e[0];
        return (String) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StoreManager b() {
        return StoreManager.a.a(StoreManager.n, this.b, false, 2, null);
    }

    public final void a(int i, boolean z, boolean z2, String codeId, Integer num, String str, String mopQrCodeSign, FinApplet finApplet, Function1<? super FinApplet, Unit> onSuccess, Function1<? super ApiError, Unit> onError) {
        String currentUserId;
        Intrinsics.checkParameterIsNotNull(codeId, "codeId");
        Intrinsics.checkParameterIsNotNull(mopQrCodeSign, "mopQrCodeSign");
        Intrinsics.checkParameterIsNotNull(onSuccess, "onSuccess");
        Intrinsics.checkParameterIsNotNull(onError, "onError");
        if (u.b((CharSequence) this.c.getMemberUserId())) {
            currentUserId = this.c.getMemberUserId();
        } else {
            currentUserId = this.c.getUserId();
        }
        String strEncodeContentBySM = this.d.getEncryptUserId() ? FinClipSDKCoreUtil.b.a().encodeContentBySM(currentUserId) : null;
        ArrayList arrayList = new ArrayList();
        if (u.b((CharSequence) strEncodeContentBySM)) {
            if (strEncodeContentBySM == null) {
                Intrinsics.throwNpe();
            }
            arrayList.add(new AppletInfoReqExt("encryptedUserId", strEncodeContentBySM));
        } else {
            Intrinsics.checkExpressionValueIsNotNull(currentUserId, "currentUserId");
            arrayList.add(new AppletInfoReqExt("userId", currentUserId));
        }
        if (this.d.getEncryptServerData()) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
            AppletApi appletApiB = com.finogeeks.lib.applet.rest.api.b.b();
            String json = CommonKt.getGSon().toJson(this.d);
            Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
            String strA = a();
            String hashcode = finApplet != null ? finApplet.getHashcode() : null;
            AppletInfoReq appletInfoReq = new AppletInfoReq(this.d.getApiServer(), codeId, CollectionsKt.emptyList(), arrayList, u.g(str));
            appletInfoReq.setUuid(string);
            appletInfoReq.generateSign(this.d.getSdkSecret(), this.d.getCryptType());
            a(i, z, z2, codeId, str, num, finApplet, appletApiB.a(json, strA, hashcode, mopQrCodeSign, appletInfoReq), string, onSuccess, onError);
            return;
        }
        AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
        String json2 = CommonKt.getGSon().toJson(this.d);
        Intrinsics.checkExpressionValueIsNotNull(json2, "gSon.toJson(finStoreConfig)");
        String strA2 = a();
        String hashcode2 = finApplet != null ? finApplet.getHashcode() : null;
        AppletInfoReq appletInfoReq2 = new AppletInfoReq(this.d.getApiServer(), codeId, CollectionsKt.emptyList(), arrayList, u.g(str));
        appletInfoReq2.generateSign(this.d.getSdkSecret(), this.d.getCryptType());
        a(i, z, z2, codeId, str, num, finApplet, appletApiA.b(json2, strA2, hashcode2, mopQrCodeSign, appletInfoReq2), onSuccess, onError);
    }

    private final void a(boolean z, boolean z2, String str, String str2, FinAppInfo.StartParams startParams, Map<String, ? extends Object> map, Function1<? super FinApplet, Unit> function1, Function1<? super ApiError, Unit> function2, boolean z3) throws InterruptedException {
        com.finogeeks.lib.applet.i.g.b bVar = com.finogeeks.lib.applet.i.g.b.b;
        String localInterfaceAppletHandlerClass = this.c.getLocalInterfaceAppletHandlerClass();
        Intrinsics.checkExpressionValueIsNotNull(localInterfaceAppletHandlerClass, "finAppConfig.localInterfaceAppletHandlerClass");
        ILocalInterfaceAppletHandler iLocalInterfaceAppletHandlerA = bVar.a(localInterfaceAppletHandlerClass);
        if (iLocalInterfaceAppletHandlerA == null) {
            function2.invoke(ApiError.INSTANCE.withError(ContextKt.getLocalResString(this.b, R.string.fin_applet_error_code_local_interface_applet_handler_is_null, new Object[0]), Error.ErrorCodeLocalInterfaceAppletHandlerIsNull));
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String apiServer = this.d.getApiServer();
        LocalInterfaceFinAppletRequest localInterfaceFinAppletRequestFromLocalInterface = IFinAppletRequest.INSTANCE.fromLocalInterface(apiServer, str);
        if (str2 != null && !StringsKt.isBlank(str2)) {
            localInterfaceFinAppletRequestFromLocalInterface.setAppType(FinAppletType.INSTANCE.parse(str2));
        }
        localInterfaceFinAppletRequestFromLocalInterface.setExtraData(map);
        localInterfaceFinAppletRequestFromLocalInterface.setStartParams(startParams);
        iLocalInterfaceAppletHandlerA.getAppletInfo(this.b, localInterfaceFinAppletRequestFromLocalInterface, new e(str2, apiServer, map, z, z2, function2, countDownLatch, function1));
        if (z3) {
            countDownLatch.await();
        }
    }

    public final void a(int i, boolean z, boolean z2, boolean z3, String appId, String str, Integer num, FinApplet finApplet, List<GrayAppletVersionConfig> list, FinAppInfo.StartParams startParams, Map<String, ? extends Object> map, Function1<? super FinApplet, Unit> onSuccess, Function1<? super ApiError, Unit> onError) throws InterruptedException {
        String hashcode;
        String string;
        String currentUserId;
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        Intrinsics.checkParameterIsNotNull(onSuccess, "onSuccess");
        Intrinsics.checkParameterIsNotNull(onError, "onError");
        if (z3) {
            a(z, z2, appId, str, startParams, map, onSuccess, onError, false);
            return;
        }
        if (Intrinsics.areEqual(str, "review") && !s.a(num, 0)) {
            if (this.d.getEncryptServerData()) {
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkExpressionValueIsNotNull(string2, "UUID.randomUUID().toString()");
                if (u.b((CharSequence) this.c.getMemberUserId())) {
                    currentUserId = this.c.getMemberUserId();
                } else {
                    currentUserId = this.c.getUserId();
                }
                AppletApi appletApiB = com.finogeeks.lib.applet.rest.api.b.b();
                String json = CommonKt.getGSon().toJson(this.d);
                Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(finStoreConfig)");
                String strA = a();
                int iIntValue = num.intValue();
                Intrinsics.checkExpressionValueIsNotNull(currentUserId, "currentUserId");
                AppletInfoVersionReq appletInfoVersionReq = new AppletInfoVersionReq(appId, iIntValue, currentUserId);
                appletInfoVersionReq.setUuid(string2);
                appletInfoVersionReq.generateSign(this.d.getSdkSecret(), this.d.getCryptType());
                Unit unit = Unit.INSTANCE;
                a(i, z, z2, appId, str, num, finApplet, appletApiB.a(json, strA, appletInfoVersionReq), string2, onSuccess, onError);
                return;
            }
            AppletApi appletApiA = com.finogeeks.lib.applet.rest.api.b.a();
            String json2 = CommonKt.getGSon().toJson(this.d);
            Intrinsics.checkExpressionValueIsNotNull(json2, "gSon.toJson(finStoreConfig)");
            a(i, z, z2, appId, str, num, finApplet, AppletApi.a.a(appletApiA, json2, a(), appId, num.intValue(), 0L, (String) null, (String) null, 112, (Object) null), onSuccess, onError);
            return;
        }
        if (this.d.getEncryptServerData()) {
            String string3 = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(string3, "UUID.randomUUID().toString()");
            AppletApi appletApiB2 = com.finogeeks.lib.applet.rest.api.b.b();
            String json3 = CommonKt.getGSon().toJson(this.d);
            Intrinsics.checkExpressionValueIsNotNull(json3, "gSon.toJson(finStoreConfig)");
            String strA2 = a();
            hashcode = finApplet != null ? finApplet.getHashcode() : null;
            GrayAppletVersionReq grayAppletVersionReq = new GrayAppletVersionReq(appId, list != null ? list : CollectionsKt.emptyList(), new Exp());
            grayAppletVersionReq.setUuid(string3);
            grayAppletVersionReq.generateSignV2(this.d.getSdkSecret(), this.d.getCryptType());
            Unit unit2 = Unit.INSTANCE;
            a(i, z, z2, appId, str, num, finApplet, appletApiB2.a(json3, strA2, hashcode, grayAppletVersionReq), string3, onSuccess, onError);
            return;
        }
        AppletApi appletApiA2 = com.finogeeks.lib.applet.rest.api.b.a();
        String json4 = CommonKt.getGSon().toJson(this.d);
        Intrinsics.checkExpressionValueIsNotNull(json4, "gSon.toJson(finStoreConfig)");
        String strA3 = a();
        hashcode = finApplet != null ? finApplet.getHashcode() : null;
        List<GrayAppletVersionConfig> listEmptyList = list != null ? list : CollectionsKt.emptyList();
        for (GrayAppletVersionConfig grayAppletVersionConfig : listEmptyList) {
            if (grayAppletVersionConfig.getKey().equals("xUserId") && this.d.getEncryptUserId() && (string = grayAppletVersionConfig.getValue().toString()) != null && string.length() != 0) {
                grayAppletVersionConfig.setKey("encryptedUserId");
                String strEncodeContentBySM = FinClipSDKCoreUtil.b.a().encodeContentBySM(string);
                Intrinsics.checkExpressionValueIsNotNull(strEncodeContentBySM, "FinClipSDKCoreUtil.getFi…ncodeContentBySM(xUserId)");
                grayAppletVersionConfig.setValue(strEncodeContentBySM);
            }
        }
        Unit unit3 = Unit.INSTANCE;
        GrayAppletVersionReq grayAppletVersionReq2 = new GrayAppletVersionReq(appId, listEmptyList, new Exp());
        grayAppletVersionReq2.generateSign(this.d.getSdkSecret(), this.d.getCryptType());
        Unit unit4 = Unit.INSTANCE;
        a(i, z, z2, appId, str, num, finApplet, appletApiA2.b(json4, strA3, hashcode, grayAppletVersionReq2), onSuccess, onError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FinApplet finApplet, Integer num) {
        if (finApplet == null || finApplet.getSequence() != 0 || num == null) {
            return;
        }
        finApplet.setSequence(num.intValue());
    }

    private final void a(int i, boolean z, boolean z2, String str, String str2, Integer num, FinApplet finApplet, com.finogeeks.lib.applet.f.e.b<ApiResponse<EncryptInfo<FinStoreApp>>> bVar, String str3, Function1<? super FinApplet, Unit> function1, Function1<? super ApiError, Unit> function2) {
        String string = bVar.a().g().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "call.request().url().toString()");
        bVar.a(new d(str3, str2, function2, finApplet, z, z2, num, function1, new Ref.ObjectRef(), str, string, i));
    }

    private final void a(int i, boolean z, boolean z2, String str, String str2, Integer num, FinApplet finApplet, com.finogeeks.lib.applet.f.e.b<ApiResponse<FinStoreApp>> bVar, Function1<? super FinApplet, Unit> function1, Function1<? super ApiError, Unit> function2) {
        String string = bVar.a().g().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "call.request().url().toString()");
        bVar.a(new c(str2, finApplet, z, z2, function2, num, function1, new Ref.ObjectRef(), str, string, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2, String str3, Integer num, Boolean bool, String str4, String str5, String str6, String str7, String str8, long j, int i) {
        if (!Intrinsics.areEqual(str, "release")) {
            return;
        }
        if (this.d.isOffline()) {
            FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
            if ((finAppConfig != null ? finAppConfig.getEventReportHandler() : null) == null) {
                return;
            }
        }
        CommonKt.getEventRecorder().b(str2, str3, num, bool, str4, str5, str6, str7, str8, j, i, IEventRecorder.c.APPLET_RUNNING_DEFAULT_OR_DIRECT);
    }
}

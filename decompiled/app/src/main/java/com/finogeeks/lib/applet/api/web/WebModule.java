package com.finogeeks.lib.applet.api.web;

import android.content.Intent;
import android.os.RemoteException;
import androidx.fragment.app.FragmentActivity;
import com.finogeeks.lib.applet.api.AppletApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SafetyApi;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.api.applet_permission.AppletPermissionModule;
import com.finogeeks.lib.applet.api.file.FileModuleHandler;
import com.finogeeks.lib.applet.api.network.DownloadModuleHandler;
import com.finogeeks.lib.applet.api.network.RequestModuleHandler;
import com.finogeeks.lib.applet.api.openapi.AppletNavigateModuleHandler;
import com.finogeeks.lib.applet.api.p003q.ImageModuleHandler;
import com.finogeeks.lib.applet.api.storage.StorageModuleHandler;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinAppProcessClient;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.IApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.jsbridge.IJSBridge;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.host.HostBase;
import com.finogeeks.lib.applet.model.Event;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebLayout;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.sdk.api.AppletConfigHandler;
import com.finogeeks.lib.applet.sdk.api.IAppletHandler;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.o;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.network.embedded.q2;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001sB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J1\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010\u0011J\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010\u0011J\u001f\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010&J\u001f\u0010)\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b+\u0010&J\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010&J'\u0010.\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b0\u0010&J\u0017\u00101\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b1\u0010&J\u001f\u00102\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b2\u0010$J\u001f\u00103\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b3\u0010$J\u0017\u00104\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b4\u0010&J'\u00105\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020(H\u0002¢\u0006\u0004\b5\u00106J'\u00107\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020(H\u0002¢\u0006\u0004\b7\u00106J\u001f\u00108\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b8\u0010$J\u001f\u00109\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b9\u0010$J\u001f\u0010:\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b:\u0010$J\u001f\u0010;\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b;\u0010$J+\u0010<\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u0019\u001a\u00020(H\u0016¢\u0006\u0004\b<\u00106J'\u0010>\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b>\u0010/J\u001f\u0010?\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b?\u0010$J\u001f\u0010@\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b@\u0010$J\u001f\u0010A\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bA\u0010$J\u001f\u0010B\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bB\u0010$J\u001f\u0010C\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bC\u0010$J\u001f\u0010D\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bD\u0010$J\u001f\u0010E\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bE\u0010$J\u001f\u0010F\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bF\u0010$J\u001f\u0010G\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bG\u0010$J\u001f\u0010H\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\bH\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010IR\u001b\u0010O\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR \u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010SR\u001b\u0010X\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010L\u001a\u0004\bV\u0010WR\u001b\u0010]\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010L\u001a\u0004\b[\u0010\\R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010^R\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010L\u001a\u0004\ba\u0010bR\u001b\u0010h\u001a\u00020d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010L\u001a\u0004\bf\u0010gR\u001b\u0010m\u001a\u00020i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010L\u001a\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010L\u001a\u0004\bp\u0010q¨\u0006t"}, d2 = {"Lcom/finogeeks/lib/applet/api/web/WebModule;", "Lcom/finogeeks/lib/applet/api/SafetyApi;", "Landroidx/fragment/app/FragmentActivity;", q2.b, "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "", "Lcom/finogeeks/lib/applet/interfaces/IApi;", "delegatePlugins", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/finogeeks/lib/applet/main/host/Host;Ljava/util/List;)V", "", "", "apis", "()[Ljava/lang/String;", "", "onCreate", "()V", "onDestroy", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onPause", "onResume", "Lorg/json/JSONObject;", "param", "authorize", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "canGoBack", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "canNavigateBack", "Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;", "chooseImage", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;)V", "clearStorage", "close", "event", "downloadFile", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getAppletInfo", "getEnv", "getLocalImgData", "getStorage", "getStorageInfo", "invokeGetSDKConfig", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/api/SafetyApi$SafeCallback;)V", "invokeMiniProgramAPI", "navigateBack", "navigateBackMiniProgram", "navigateTo", "navigateToMiniProgram", "onInvokeAsync", "eventName", "onPageEvent", "openBrowser", "openDocument", "postMessage", "reLaunch", "redirectTo", "removeStorage", FLogCommonTag.REQUEST, "setNavigationBarTitle", "setStorage", "switchTab", "Landroidx/fragment/app/FragmentActivity;", "Lcom/finogeeks/lib/applet/api/openapi/AppletNavigateModuleHandler;", "appletNavigateModuleHandler$delegate", "Lkotlin/Lazy;", "getAppletNavigateModuleHandler", "()Lcom/finogeeks/lib/applet/api/openapi/AppletNavigateModuleHandler;", "appletNavigateModuleHandler", "", "delegatePluginMap", "Ljava/util/Map;", "Ljava/util/List;", "Lcom/finogeeks/lib/applet/api/network/DownloadModuleHandler;", "downloadModuleHandler$delegate", "getDownloadModuleHandler", "()Lcom/finogeeks/lib/applet/api/network/DownloadModuleHandler;", "downloadModuleHandler", "Lcom/finogeeks/lib/applet/api/file/FileModuleHandler;", "fileModuleHandler$delegate", "getFileModuleHandler", "()Lcom/finogeeks/lib/applet/api/file/FileModuleHandler;", "fileModuleHandler", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/api/media/ImageModuleHandler;", "imageModuleHandler$delegate", "getImageModuleHandler", "()Lcom/finogeeks/lib/applet/api/media/ImageModuleHandler;", "imageModuleHandler", "Lcom/finogeeks/lib/applet/api/web/OpenBrowserModuleHandler;", "openBrowserModuleHandler$delegate", "getOpenBrowserModuleHandler", "()Lcom/finogeeks/lib/applet/api/web/OpenBrowserModuleHandler;", "openBrowserModuleHandler", "Lcom/finogeeks/lib/applet/api/network/RequestModuleHandler;", "requestModuleHandler$delegate", "getRequestModuleHandler", "()Lcom/finogeeks/lib/applet/api/network/RequestModuleHandler;", "requestModuleHandler", "Lcom/finogeeks/lib/applet/api/storage/StorageModuleHandler;", "storageModuleHandler$delegate", "getStorageModuleHandler", "()Lcom/finogeeks/lib/applet/api/storage/StorageModuleHandler;", "storageModuleHandler", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class WebModule extends SafetyApi {
    static final /* synthetic */ KProperty[] m = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebModule.class), "fileModuleHandler", "getFileModuleHandler()Lcom/finogeeks/lib/applet/api/file/FileModuleHandler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebModule.class), "downloadModuleHandler", "getDownloadModuleHandler()Lcom/finogeeks/lib/applet/api/network/DownloadModuleHandler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebModule.class), "imageModuleHandler", "getImageModuleHandler()Lcom/finogeeks/lib/applet/api/media/ImageModuleHandler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebModule.class), "appletNavigateModuleHandler", "getAppletNavigateModuleHandler()Lcom/finogeeks/lib/applet/api/openapi/AppletNavigateModuleHandler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebModule.class), "storageModuleHandler", "getStorageModuleHandler()Lcom/finogeeks/lib/applet/api/storage/StorageModuleHandler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebModule.class), "requestModuleHandler", "getRequestModuleHandler()Lcom/finogeeks/lib/applet/api/network/RequestModuleHandler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebModule.class), "openBrowserModuleHandler", "getOpenBrowserModuleHandler()Lcom/finogeeks/lib/applet/api/web/OpenBrowserModuleHandler;"))};
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Lazy h;
    private final Map<String, IApi> i;
    private final FragmentActivity j;
    private final Host k;
    private final List<IApi> l;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$a */
    /* JADX INFO: compiled from: WebModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$b */
    /* JADX INFO: compiled from: WebModule.kt */
    static final class b extends Lambda implements Function0<AppletNavigateModuleHandler> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletNavigateModuleHandler invoke() {
            return new AppletNavigateModuleHandler(WebModule.this.k);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$c */
    /* JADX INFO: compiled from: WebModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class c implements Runnable {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$c$a */
        /* JADX INFO: compiled from: WebModule.kt */
        static final class a extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
            a() {
                super(1);
            }

            public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                try {
                    receiver.finishRunningApplet(WebModule.this.k.getAppId());
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
                a(hVar);
                return Unit.INSTANCE;
            }
        }

        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            WebModule.this.k.a("finishRunningApplet", new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$d */
    /* JADX INFO: compiled from: WebModule.kt */
    static final class d extends Lambda implements Function0<DownloadModuleHandler> {
        d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DownloadModuleHandler invoke() {
            return new DownloadModuleHandler(WebModule.this.k);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$e */
    /* JADX INFO: compiled from: WebModule.kt */
    static final class e extends Lambda implements Function0<FileModuleHandler> {
        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FileModuleHandler invoke() {
            return new FileModuleHandler(WebModule.this.j, WebModule.this.k);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$f */
    /* JADX INFO: compiled from: WebModule.kt */
    static final class f extends Lambda implements Function0<ImageModuleHandler> {
        f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageModuleHandler invoke() {
            return new ImageModuleHandler(WebModule.this.k);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$g */
    /* JADX INFO: compiled from: WebModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\u0005\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/finogeeks/lib/applet/api/web/WebModule$invokeGetSDKConfig$1", "Lcom/finogeeks/lib/applet/sdk/api/IAppletHandler$IAppletCallback;", "onCancel", "", "onFailure", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "Lorg/json/JSONObject;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class g implements IAppletHandler.IAppletCallback {
        final /* synthetic */ SafetyApi.b a;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$g$a */
        /* JADX INFO: compiled from: WebModule.kt */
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
                g.this.a.onSuccess(new JSONObject().put("errMsg", "jssdkConfig:fail cancel"));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$g$b */
        /* JADX INFO: compiled from: WebModule.kt */
        static final class b extends Lambda implements Function0<Unit> {
            b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                g.this.a.onSuccess(new JSONObject().put("errMsg", "jssdkConfig:fail"));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$g$c */
        /* JADX INFO: compiled from: WebModule.kt */
        static final class c extends Lambda implements Function0<Unit> {
            final /* synthetic */ JSONObject c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(JSONObject jSONObject) {
                super(0);
                this.c = jSONObject;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                JSONObject jSONObject = this.c;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                g.this.a.onSuccess(new JSONObject().put("errMsg", "jssdkConfig:ok").put("data", jSONObject));
            }
        }

        g(SafetyApi.b bVar) {
            this.a = bVar;
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onCancel() {
            f1.a(new a());
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onFailure() {
            f1.a(new b());
        }

        @Override // com.finogeeks.lib.applet.sdk.api.IAppletHandler.IAppletCallback
        public void onSuccess(JSONObject result) {
            f1.a(new c(result));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$h */
    /* JADX INFO: compiled from: WebModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ SafetyApi.b c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$h$a */
        /* JADX INFO: compiled from: WebModule.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\u000b"}, d2 = {"com/finogeeks/lib/applet/api/web/WebModule$invokeGetSDKConfig$2$1", "Lcom/finogeeks/lib/applet/ipc/IApiCallback$Stub;", "onCancel", "", "onFailure", "code", "", "message", "", "onSuccess", WiseOpenHianalyticsData.UNION_RESULT, "finapplet_release"}, k = 1, mv = {1, 1, 16})
        public static final class a extends com.finogeeks.lib.applet.ipc.f.a {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WebModule.kt */
            static final class RunnableC0019a implements Runnable {
                RunnableC0019a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CallbackHandlerKt.cancelAsFail(h.this.c);
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$h$a$b */
            /* JADX INFO: compiled from: WebModule.kt */
            static final class b extends Lambda implements Function0<Unit> {
                final /* synthetic */ int c;
                final /* synthetic */ String d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(int i, String str) {
                    super(0);
                    this.c = i;
                    this.d = str;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    h.this.c.onFail(CallbackHandlerKt.apiMsg("code=" + this.c + ", message=" + this.d));
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$h$a$c */
            /* JADX INFO: compiled from: WebModule.kt */
            static final class c extends Lambda implements Function0<Unit> {
                final /* synthetic */ String c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(String str) {
                    super(0);
                    this.c = str;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    String str = this.c;
                    h.this.c.onSuccess(new JSONObject().put("errMsg", "jssdkConfig:ok").put("data", str != null ? new JSONObject(str) : new JSONObject()));
                }
            }

            a() {
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void a(int i, String str) {
                f1.a(new b(i, str));
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onCancel() {
                f1.a().post(new RunnableC0019a());
            }

            @Override // com.finogeeks.lib.applet.ipc.f
            public void onSuccess(String result) {
                f1.a(new c(result));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(JSONObject jSONObject, SafetyApi.b bVar) {
            super(1);
            this.b = jSONObject;
            this.c = bVar;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.c(this.b.toString(), new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$i */
    /* JADX INFO: compiled from: WebModule.kt */
    public static final class i implements ICallback {
        final /* synthetic */ SafetyApi.b b;
        final /* synthetic */ String c;

        i(SafetyApi.b bVar, String str) {
            this.b = bVar;
            this.c = str;
        }

        private final JSONObject a(JSONObject jSONObject, String str, String str2) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                if (jSONObject.has("errMsg")) {
                    String string = jSONObject.getString("errMsg");
                    Intrinsics.checkExpressionValueIsNotNull(string, "data.getString(BaseApisManager.ERR_MSG)");
                    jSONObject.put("errMsg", StringsKt.replace$default(string, str, "invokeMiniProgramAPI", false, 4, (Object) null));
                } else {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str3 = String.format("%s:%s", Arrays.copyOf(new Object[]{"invokeMiniProgramAPI", str2}, 2));
                    Intrinsics.checkExpressionValueIsNotNull(str3, "java.lang.String.format(format, *args)");
                    jSONObject.put("errMsg", str3);
                }
            } catch (JSONException e) {
                e.printStackTrace();
                FLog.e("Api", "assemble result exception!", e);
            }
            return jSONObject;
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public Event getEvent() {
            return this.b.getEvent();
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onCancel() {
            onFail(null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onFail() {
            onFail(null);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onSuccess(JSONObject jSONObject) {
            this.b.onSuccess(a(jSONObject, this.c, "ok"));
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void startActivity(Intent intent) {
            this.b.startActivity(intent);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void startActivityForResult(Intent intent, int i) {
            Intrinsics.checkParameterIsNotNull(intent, "intent");
            WebModule.this.j.startActivityForResult(intent, i);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onCancel(JSONObject jSONObject) {
            onFail(jSONObject);
        }

        @Override // com.finogeeks.lib.applet.interfaces.ICallback
        public void onFail(JSONObject jSONObject) {
            this.b.onFail(a(jSONObject, this.c, "fail"));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$j */
    /* JADX INFO: compiled from: WebModule.kt */
    static final class j extends Lambda implements Function0<com.finogeeks.lib.applet.api.web.c> {
        j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.api.web.c invoke() {
            return new com.finogeeks.lib.applet.api.web.c(WebModule.this.k);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$k */
    /* JADX INFO: compiled from: WebModule.kt */
    static final class k extends Lambda implements Function0<RequestModuleHandler> {
        k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final RequestModuleHandler invoke() {
            return new RequestModuleHandler(WebModule.this.k);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.g0.d$l */
    /* JADX INFO: compiled from: WebModule.kt */
    static final class l extends Lambda implements Function0<StorageModuleHandler> {
        l() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final StorageModuleHandler invoke() {
            return new StorageModuleHandler(WebModule.this.k, WebModule.this);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WebModule(FragmentActivity activity, Host host, List<? extends IApi> delegatePlugins) {
        super(activity);
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(delegatePlugins, "delegatePlugins");
        this.j = activity;
        this.k = host;
        this.l = delegatePlugins;
        this.b = LazyKt.lazy(new e());
        this.c = LazyKt.lazy(new d());
        this.d = LazyKt.lazy(new f());
        this.e = LazyKt.lazy(new b());
        this.f = LazyKt.lazy(new l());
        this.g = LazyKt.lazy(new k());
        this.h = LazyKt.lazy(new j());
        this.i = new LinkedHashMap();
        for (IApi iApi : delegatePlugins) {
            String[] strArrApis = iApi.apis();
            Intrinsics.checkExpressionValueIsNotNull(strArrApis, "it.apis()");
            for (String apiName : strArrApis) {
                Map<String, IApi> map = this.i;
                Intrinsics.checkExpressionValueIsNotNull(apiName, "apiName");
                map.put(apiName, iApi);
            }
        }
    }

    private final AppletNavigateModuleHandler b() {
        Lazy lazy = this.e;
        KProperty kProperty = m[3];
        return (AppletNavigateModuleHandler) lazy.getValue();
    }

    private final DownloadModuleHandler c() {
        Lazy lazy = this.c;
        KProperty kProperty = m[1];
        return (DownloadModuleHandler) lazy.getValue();
    }

    private final void c(String str, JSONObject jSONObject, SafetyApi.b bVar) throws JSONException {
        if (jSONObject.length() < 1) {
            bVar.onFail();
            return;
        }
        String strOptString = jSONObject.optString("name");
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            bVar.onFail();
            return;
        }
        if (this.k.isComponent() && (Intrinsics.areEqual(strOptString, "navigateTo") || Intrinsics.areEqual(strOptString, "navigateBack") || Intrinsics.areEqual(strOptString, "redirectTo") || Intrinsics.areEqual(strOptString, "switchTab") || Intrinsics.areEqual(strOptString, "reLaunch"))) {
            bVar.onFail();
            return;
        }
        if (Intrinsics.areEqual(strOptString, "navigateTo")) {
            f(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "navigateBack")) {
            d(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "redirectTo")) {
            l(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "switchTab")) {
            q(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "reLaunch")) {
            k(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "getEnv")) {
            f(bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "postMessage")) {
            j(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "getAppletInfo")) {
            e(bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "downloadFile")) {
            a(str, jSONObject, (ICallback) bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "openDocument")) {
            i(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "chooseImage")) {
            a(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "getLocalImgData")) {
            b(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "close") || Intrinsics.areEqual(strOptString, "exitMiniProgram")) {
            d(bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "navigateToMiniProgram")) {
            g(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "navigateBackMiniProgram")) {
            e(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "canGoBack")) {
            a(bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "canNavigateBack")) {
            b(bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "setNavigationBarTitle")) {
            o(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "setStorage")) {
            p(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "getStorageInfo")) {
            g(bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "getStorage")) {
            c(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "removeStorage")) {
            m(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "clearStorage")) {
            c(bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, FLogCommonTag.REQUEST)) {
            n(jSONObject, bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "authorize")) {
            a(jSONObject, (ICallback) bVar);
            return;
        }
        if (Intrinsics.areEqual(strOptString, "openBrowser")) {
            h(jSONObject, bVar);
            return;
        }
        if (!this.i.keySet().contains(strOptString)) {
            bVar.onFail();
            return;
        }
        IApi iApi = this.i.get(strOptString);
        i iVar = new i(bVar, strOptString);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put("invokeByJSSDK", true);
        if (iApi instanceof AppletApi) {
            ((AppletApi) iApi).invoke(this.k.getAppId(), strOptString, jSONObjectOptJSONObject, iVar);
            return;
        }
        if (iApi != null) {
            iApi.invoke(strOptString, jSONObjectOptJSONObject, iVar);
        }
        if (iApi instanceof SyncApi) {
            ((SyncApi) iApi).invoke(this.k.getAppId(), strOptString, jSONObjectOptJSONObject, iVar);
        }
    }

    private final FileModuleHandler d() {
        Lazy lazy = this.b;
        KProperty kProperty = m[0];
        return (FileModuleHandler) lazy.getValue();
    }

    private final void d(JSONObject jSONObject, ICallback iCallback) {
        b("navigateBack", jSONObject, iCallback);
    }

    private final ImageModuleHandler e() {
        Lazy lazy = this.d;
        KProperty kProperty = m[2];
        return (ImageModuleHandler) lazy.getValue();
    }

    private final void e(ICallback iCallback) {
        FinAppInfo c2 = this.k.getC();
        try {
            JSONObject jSONObject = new JSONObject();
            String appId = c2.getAppId();
            if (appId == null) {
                appId = "";
            }
            jSONObject.put("appId", appId);
            String appTitle = c2.getAppTitle();
            if (appTitle == null) {
                appTitle = "";
            }
            jSONObject.put("appTitle", appTitle);
            String appAvatar = c2.getAppAvatar();
            if (appAvatar == null) {
                appAvatar = "";
            }
            jSONObject.put("appAvatar", appAvatar);
            String appDescription = c2.getAppDescription();
            if (appDescription == null) {
                appDescription = "";
            }
            jSONObject.put("appDescription", appDescription);
            String appThumbnail = c2.getAppThumbnail();
            if (appThumbnail == null) {
                appThumbnail = "";
            }
            jSONObject.put("appThumbnail", appThumbnail);
            String userId = c2.getUserId();
            if (userId == null) {
                userId = "";
            }
            jSONObject.put("userId", userId);
            Page pageR = this.k.r();
            String str = pageR != null ? pageR.K : null;
            iCallback.onSuccess(jSONObject.put("path", str != null ? str : ""));
        } catch (Exception e2) {
            e2.printStackTrace();
            iCallback.onFail();
        }
    }

    private final com.finogeeks.lib.applet.api.web.c f() {
        Lazy lazy = this.h;
        KProperty kProperty = m[6];
        return (com.finogeeks.lib.applet.api.web.c) lazy.getValue();
    }

    private final void f(JSONObject jSONObject, ICallback iCallback) {
        b("navigateTo", jSONObject, iCallback);
    }

    private final RequestModuleHandler g() {
        Lazy lazy = this.g;
        KProperty kProperty = m[5];
        return (RequestModuleHandler) lazy.getValue();
    }

    private final void g(JSONObject jSONObject, ICallback iCallback) {
        if (jSONObject.optJSONObject("arg") == null) {
            iCallback.onFail();
            return;
        }
        try {
            b().c(jSONObject, iCallback);
        } catch (Exception e2) {
            e2.printStackTrace();
            iCallback.onFail();
        }
    }

    private final StorageModuleHandler h() {
        Lazy lazy = this.f;
        KProperty kProperty = m[4];
        return (StorageModuleHandler) lazy.getValue();
    }

    private final void h(JSONObject jSONObject, ICallback iCallback) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg");
        if (jSONObjectOptJSONObject == null) {
            iCallback.onFail();
        } else {
            f().a("invokeMiniProgramAPI", jSONObjectOptJSONObject, iCallback);
        }
    }

    private final void i(JSONObject jSONObject, ICallback iCallback) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg");
        if (jSONObjectOptJSONObject == null) {
            iCallback.onFail();
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(ImageEditeActivity.EXTRA_FILE_PATH, jSONObjectOptJSONObject.optString(ImageEditeActivity.EXTRA_FILE_PATH));
            jSONObject2.put("fileType", jSONObjectOptJSONObject.optString("fileType"));
            d().c(jSONObject2, iCallback);
        } catch (Exception e2) {
            e2.printStackTrace();
            iCallback.onFail();
        }
    }

    private final void j(JSONObject jSONObject, ICallback iCallback) {
        ICallback iCallbackA = iCallback instanceof SafetyApi.b ? ((SafetyApi.b) iCallback).a() : iCallback;
        if (!(iCallbackA instanceof com.finogeeks.lib.applet.api.d.e)) {
            iCallbackA = null;
        }
        com.finogeeks.lib.applet.api.d.e eVar = (com.finogeeks.lib.applet.api.d.e) iCallbackA;
        IJSBridge iJSBridgeA = eVar != null ? eVar.a() : null;
        if (!(iJSBridgeA instanceof FinHTMLWebLayout)) {
            iJSBridgeA = null;
        }
        FinHTMLWebLayout finHTMLWebLayout = (FinHTMLWebLayout) iJSBridgeA;
        int iE = finHTMLWebLayout != null ? finHTMLWebLayout.e() : 0;
        String strOptString = jSONObject.optString("arg");
        if (jSONObject.optJSONObject("arg") == null) {
            strOptString = CommonKt.getGSon().toJson(strOptString);
        }
        HostBase.sendToServiceJSBridge$default(this.k, "onBindMessage", strOptString, Integer.valueOf(iE), null, 8, null);
        iCallback.onSuccess(null);
    }

    private final void k(JSONObject jSONObject, ICallback iCallback) {
        b("reLaunch", jSONObject, iCallback);
    }

    private final void l(JSONObject jSONObject, ICallback iCallback) {
        b("redirectTo", jSONObject, iCallback);
    }

    private final void m(JSONObject jSONObject, ICallback iCallback) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg");
        if (jSONObjectOptJSONObject == null) {
            iCallback.onFail();
        } else {
            h().a(jSONObjectOptJSONObject, iCallback);
        }
    }

    private final void n(JSONObject jSONObject, ICallback iCallback) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg");
        if (jSONObjectOptJSONObject == null) {
            iCallback.onFail();
        } else {
            RequestModuleHandler.a(g(), "invokeMiniProgramAPI", jSONObjectOptJSONObject, iCallback, null, 8, null);
        }
    }

    private final void o(JSONObject jSONObject, ICallback iCallback) {
        Host host = this.k;
        String string = jSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "param.toString()");
        host.a("setNavigationBarTitle", string, false, iCallback);
    }

    private final void p(JSONObject jSONObject, ICallback iCallback) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg");
        if (jSONObjectOptJSONObject == null) {
            iCallback.onFail();
        } else {
            h().d("invokeMiniProgramAPI", jSONObjectOptJSONObject, iCallback);
        }
    }

    private final void q(JSONObject jSONObject, ICallback iCallback) {
        b("switchTab", jSONObject, iCallback);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"invokeMiniProgramAPI", "jssdkConfig"};
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onActivityResult(int requestCode, int resultCode, Intent data, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (requestCode == 1017 || requestCode == 1018) {
            e().a(requestCode, resultCode, data, callback);
            return;
        }
        Iterator<T> it = this.l.iterator();
        while (it.hasNext()) {
            ((IApi) it.next()).onActivityResult(requestCode, resultCode, data, callback);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onCreate() {
        Iterator<T> it = this.l.iterator();
        while (it.hasNext()) {
            ((IApi) it.next()).onCreate();
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onDestroy() {
        Iterator<T> it = this.l.iterator();
        while (it.hasNext()) {
            ((IApi) it.next()).onDestroy();
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onNewIntent(Intent intent) {
        Iterator<T> it = this.l.iterator();
        while (it.hasNext()) {
            ((IApi) it.next()).onNewIntent(intent);
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onPause() {
        Iterator<T> it = this.l.iterator();
        while (it.hasNext()) {
            ((IApi) it.next()).onPause();
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onResume() {
        Iterator<T> it = this.l.iterator();
        while (it.hasNext()) {
            ((IApi) it.next()).onResume();
        }
    }

    private final void b(String str, JSONObject jSONObject, SafetyApi.b bVar) {
        boolean zA = o.a.a(FinAppProcessClient.INSTANCE.getAppletConfigHandler(), "getJSSDKConfig");
        if (FinAppProcessClient.INSTANCE.getAppletConfigHandler() == null || !zA) {
            this.k.a("getJSSDKConfig", new h(jSONObject, bVar));
            return;
        }
        AppletConfigHandler appletConfigHandler = FinAppProcessClient.INSTANCE.getAppletConfigHandler();
        if (appletConfigHandler == null) {
            Intrinsics.throwNpe();
        }
        appletConfigHandler.getJSSDKConfig(jSONObject, new g(bVar));
    }

    private final void d(ICallback iCallback) {
        FLog.e$default("WebModule", "invoke mini-close", null, 4, null);
        HostBase.a(this.k, false, 1, null);
        f1.a().postDelayed(new c(), 500L);
        iCallback.onSuccess(null);
    }

    private final void f(ICallback iCallback) {
        try {
            iCallback.onSuccess(new JSONObject().put("miniprogram", true));
        } catch (Exception e2) {
            e2.printStackTrace();
            iCallback.onFail();
        }
    }

    @Override // com.finogeeks.lib.applet.api.SafetyApi
    public void a(String str, JSONObject jSONObject, SafetyApi.b callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (jSONObject == null || str == null) {
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == 658664691) {
            if (str.equals("jssdkConfig")) {
                b(str, jSONObject, callback);
            }
        } else if (iHashCode == 1297989445 && str.equals("invokeMiniProgramAPI")) {
            c(str, jSONObject, callback);
        }
    }

    private final void a(String str, JSONObject jSONObject, ICallback iCallback) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg");
        if (jSONObjectOptJSONObject == null) {
            iCallback.onFail();
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(ImagesContract.URL, jSONObjectOptJSONObject.optString(ImagesContract.URL));
            jSONObject2.put("header", jSONObjectOptJSONObject.optString("header"));
            c().a(str, jSONObject2, iCallback);
        } catch (Exception e2) {
            e2.printStackTrace();
            iCallback.onFail();
        }
    }

    private final void g(ICallback iCallback) {
        h().b(iCallback);
    }

    private final void e(JSONObject jSONObject, ICallback iCallback) {
        if (jSONObject.optJSONObject("arg") == null) {
            iCallback.onFail();
            return;
        }
        try {
            b().a(jSONObject, iCallback);
        } catch (Exception e2) {
            e2.printStackTrace();
            iCallback.onFail();
        }
    }

    private final void a(JSONObject jSONObject, SafetyApi.b bVar) {
        FLog.d$default("WebModule", "chooseImage param=" + jSONObject, null, 4, null);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg");
        if (jSONObjectOptJSONObject == null) {
            bVar.onFail();
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("count", jSONObjectOptJSONObject.optInt("count"));
            jSONObject2.put("sizeType", jSONObjectOptJSONObject.optJSONArray("sizeType"));
            jSONObject2.put("sourceType", jSONObjectOptJSONObject.optJSONArray("sourceType"));
            e().a("invokeMiniProgramAPI", jSONObject2, bVar);
        } catch (Exception e2) {
            e2.printStackTrace();
            bVar.onFail();
        }
    }

    private final void a(ICallback iCallback) throws JSONException {
        Page pageR = this.k.r();
        boolean zE = pageR != null ? pageR.e() : false;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("canGoBack", zE);
        iCallback.onSuccess(jSONObject);
    }

    private final void a(JSONObject jSONObject, ICallback iCallback) {
        new AppletPermissionModule(this.k).a("invokeMiniProgramAPI", jSONObject, iCallback);
    }

    private final void b(String str, JSONObject jSONObject, ICallback iCallback) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg");
        if (jSONObjectOptJSONObject == null) {
            iCallback.onFail();
            return;
        }
        if (!Intrinsics.areEqual(str, "navigateBack")) {
            String strOptString = jSONObjectOptJSONObject.optString(ImagesContract.URL);
            FLog.d$default("WebModule", "onPageEvent url : " + strOptString, null, 4, null);
            if (strOptString == null || StringsKt.isBlank(strOptString)) {
                iCallback.onFail();
                return;
            }
            String strRemovePrefix = StringsKt.removePrefix(strOptString, (CharSequence) "/");
            String path = AppConfig.getPath(strRemovePrefix, true);
            Intrinsics.checkExpressionValueIsNotNull(path, "AppConfig.getPath(url, true)");
            FLog.d$default("WebModule", "onPageEvent path : " + path, null, 4, null);
            if (StringsKt.isBlank(path)) {
                iCallback.onFail();
                return;
            }
            String strRemovePrefix2 = StringsKt.removePrefix(strRemovePrefix, (CharSequence) path);
            FLog.d$default("WebModule", "onPageEvent rest : " + strRemovePrefix2, null, 4, null);
            try {
                jSONObjectOptJSONObject.put(ImagesContract.URL, AppConfig.getPath(path, false) + ".html" + strRemovePrefix2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        Host host = this.k;
        String string = jSONObjectOptJSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "arg.toString()");
        host.a(str, string, iCallback);
    }

    private final void b(JSONObject jSONObject, ICallback iCallback) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg");
        if (jSONObjectOptJSONObject == null) {
            iCallback.onFail();
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("path", jSONObjectOptJSONObject.optString("path"));
            e().b(jSONObject2, iCallback);
        } catch (Exception e2) {
            e2.printStackTrace();
            iCallback.onFail();
        }
    }

    private final void b(ICallback iCallback) throws JSONException {
        boolean zI = this.k.i();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("canNavigateBack", zI);
        iCallback.onSuccess(jSONObject);
    }

    private final void c(JSONObject jSONObject, ICallback iCallback) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg");
        if (jSONObjectOptJSONObject == null) {
            iCallback.onFail();
        } else {
            h().c("invokeMiniProgramAPI", jSONObjectOptJSONObject, iCallback);
        }
    }

    private final void c(ICallback iCallback) {
        h().a(iCallback);
    }
}

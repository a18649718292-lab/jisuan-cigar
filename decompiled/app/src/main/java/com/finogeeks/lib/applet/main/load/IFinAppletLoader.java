package com.finogeeks.lib.applet.main.load;

import android.content.Intent;
import com.finogeeks.lib.applet.api.c;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.jsbridge.JSEventListener;
import com.finogeeks.lib.applet.main.event.IFinAppletEventCallback;
import com.finogeeks.lib.applet.main.state.IFinAppletStateManager;
import com.finogeeks.lib.applet.service.AppService;
import com.finogeeks.lib.applet.sync.FinAppDownloader;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IFinAppletLoader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010,\u001a\u00020#2\u0006\u0010-\u001a\u00020.H&J,\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u000107H&J\b\u00108\u001a\u000200H&J\b\u00109\u001a\u000200H&J(\u0010:\u001a\u0002002\u0006\u0010;\u001a\u00020#2\u0006\u0010<\u001a\u0002022\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020>H&J\u0010\u0010@\u001a\u0002002\u0006\u0010;\u001a\u00020#H&JJ\u0010A\u001a\u0002002\u0006\u0010B\u001a\u00020>2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010>2\b\b\u0002\u0010D\u001a\u00020E2\b\b\u0002\u0010F\u001a\u00020#2\u0018\b\u0002\u0010G\u001a\u0012\u0012\u0004\u0012\u00020>\u0012\u0006\u0012\u0004\u0018\u00010I\u0018\u00010HH&J(\u0010J\u001a\u0002002\u0006\u0010;\u001a\u00020#2\u0006\u0010<\u001a\u0002022\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020>H&J\u0018\u0010K\u001a\u0002002\u0006\u0010;\u001a\u00020#2\u0006\u0010L\u001a\u00020#H&J\u001a\u0010M\u001a\u0002002\u0006\u0010N\u001a\u00020>2\b\u0010O\u001a\u0004\u0018\u00010>H&J\u0018\u0010P\u001a\u0002002\u0006\u0010Q\u001a\u00020#2\u0006\u0010R\u001a\u00020>H&J\u0010\u0010S\u001a\u0002002\u0006\u0010T\u001a\u000205H&J\b\u0010U\u001a\u000200H&J\b\u0010V\u001a\u000200H&J\u001a\u0010W\u001a\u0002002\b\u0010G\u001a\u0004\u0018\u00010>2\u0006\u0010X\u001a\u00020#H&J\b\u0010Y\u001a\u000200H&J\b\u0010Z\u001a\u000200H&J\u0010\u0010[\u001a\u0002002\u0006\u0010\\\u001a\u00020]H&J\b\u0010^\u001a\u000200H&J3\u0010_\u001a\u0002002\u0017\u0010`\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002000a¢\u0006\u0002\bb2\u0010\b\u0002\u0010c\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010dH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0012\u0010\u001e\u001a\u00020\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0018\u0010\"\u001a\u00020#X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010&R\u0018\u0010'\u001a\u00020#X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\u0018\u0010)\u001a\u00020#X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010$\"\u0004\b+\u0010&¨\u0006e"}, d2 = {"Lcom/finogeeks/lib/applet/main/load/IFinAppletLoader;", "Lcom/finogeeks/lib/applet/jsbridge/JSEventListener;", "apisManager", "Lcom/finogeeks/lib/applet/api/ApisManager;", "getApisManager", "()Lcom/finogeeks/lib/applet/api/ApisManager;", "appService", "Lcom/finogeeks/lib/applet/service/AppService;", "getAppService", "()Lcom/finogeeks/lib/applet/service/AppService;", "appletUpdateManager", "Lcom/finogeeks/lib/applet/main/AppletUpdateManager;", "getAppletUpdateManager", "()Lcom/finogeeks/lib/applet/main/AppletUpdateManager;", "finAppDownloader", "Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "getFinAppDownloader", "()Lcom/finogeeks/lib/applet/sync/FinAppDownloader;", "finAppletEventCallback", "Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "getFinAppletEventCallback", "()Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "finAppletEventManager", "Lcom/finogeeks/lib/applet/main/event/FinAppletEventManager;", "getFinAppletEventManager", "()Lcom/finogeeks/lib/applet/main/event/FinAppletEventManager;", "finAppletLoadEntry", "Lcom/finogeeks/lib/applet/main/load/IFinAppletLoadEntry;", "getFinAppletLoadEntry", "()Lcom/finogeeks/lib/applet/main/load/IFinAppletLoadEntry;", "finAppletStateManager", "Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "getFinAppletStateManager", "()Lcom/finogeeks/lib/applet/main/state/IFinAppletStateManager;", "isInitialized", "", "()Z", "setInitialized", "(Z)V", "isServiceInitialized", "setServiceInitialized", "shouldCheckUpdate", "getShouldCheckUpdate", "setShouldCheckUpdate", "checkHotStartOnNewIntent", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "onActivityResult", "", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "callback", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "onCreate", "onDestroy", "onDownloadAppletFailure", "hasDownloadedApplet", "errorCode", ProtocolActivity.EXTRA_TITLE, "", "message", "onDownloadAppletSuccess", "onFinAppletEvent", "eventName", "packageName", "timestamp", "", "needTransitionAppletState", "params", "", "", "onGetAppletInfoFailure", "onGetAppletInfoSuccess", "hasNewVersion", "onNavigateBackApp", "appId", WiseOpenHianalyticsData.UNION_RESULT, "onNetworkStatusChange", "isConnected", "networkType", "onNewIntent", "intent", "onPause", "onResume", "onServiceReadyDone", "fromServiceReadyEvent", "onStart", "onStop", "onSubpackagesLoad", "finApplet", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "recordAppletCloseEvent", "runIfInitialized", com.umeng.ccg.a.z, "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "ignored", "Lkotlin/Function0;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IFinAppletLoader extends JSEventListener {
    IFinAppletEventCallback a();

    void a(FinApplet finApplet);

    void a(String str, String str2);

    void a(String str, String str2, long j, boolean z, Map<String, ? extends Object> map);

    void a(String str, boolean z);

    void a(Function1<? super IFinAppletLoader, Unit> function1, Function0<Unit> function0);

    void a(boolean z);

    void a(boolean z, int i, String str, String str2);

    void a(boolean z, String str);

    void a(boolean z, boolean z2);

    boolean a(FinAppInfo finAppInfo);

    void b(boolean z);

    void b(boolean z, int i, String str, String str2);

    boolean b();

    c c();

    boolean f();

    FinAppDownloader g();

    IFinAppletStateManager h();

    void i();

    boolean l();

    AppService m();

    void onActivityResult(int requestCode, int resultCode, Intent data, ICallback callback);

    void onCreate();

    void onDestroy();

    void onNewIntent(Intent intent);

    void onPause();

    void onResume();

    void onStart();

    void onStop();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.j.e$a */
    /* JADX INFO: compiled from: IFinAppletLoader.kt */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(IFinAppletLoader iFinAppletLoader, Function1 function1, Function0 function0, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runIfInitialized");
            }
            if ((i & 2) != 0) {
                function0 = null;
            }
            iFinAppletLoader.a((Function1<? super IFinAppletLoader, Unit>) function1, (Function0<Unit>) function0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(IFinAppletLoader iFinAppletLoader, String str, String str2, long j, boolean z, Map map, int i, Object obj) {
            if (obj == null) {
                iFinAppletLoader.a(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? System.currentTimeMillis() : j, (i & 8) != 0 ? false : z, (i & 16) == 0 ? map : null);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFinAppletEvent");
        }
    }
}

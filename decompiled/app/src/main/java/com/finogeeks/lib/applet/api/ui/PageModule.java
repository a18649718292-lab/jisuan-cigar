package com.finogeeks.lib.applet.api.ui;

import android.content.Context;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.jsbridge.JSEventListener;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.main.GameManager;
import com.finogeeks.lib.applet.main.game.IGameContainer;
import com.finogeeks.lib.applet.main.game.WebViewContainer;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.c;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.utils.f1;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: PageModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/finogeeks/lib/applet/api/ui/PageModule;", "Lcom/finogeeks/lib/applet/api/SyncApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/jsbridge/JSEventListener;", "jsEventListener", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/jsbridge/JSEventListener;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "getWebViewUrlSync", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/jsbridge/JSEventListener;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class PageModule extends SyncApi {
    private final Host a;
    private final JSEventListener b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.e$a */
    /* JADX INFO: compiled from: PageModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.e$b */
    /* JADX INFO: compiled from: PageModule.kt */
    static final class b implements Runnable {
        final /* synthetic */ Ref.ObjectRef c;
        final /* synthetic */ String d;
        final /* synthetic */ CountDownLatch e;

        b(Ref.ObjectRef objectRef, String str, CountDownLatch countDownLatch) {
            this.c = objectRef;
            this.d = str;
            this.e = countDownLatch;
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Object, java.lang.String] */
        @Override // java.lang.Runnable
        public final void run() {
            Page pageR = PageModule.this.a.r();
            if (pageR == null) {
                Ref.ObjectRef objectRef = this.c;
                ?? failureRes = PageModule.this.getFailureRes(this.d, "page error");
                Intrinsics.checkExpressionValueIsNotNull(failureRes, "getFailureRes(event, \"page error\")");
                objectRef.element = failureRes;
                this.e.countDown();
                return;
            }
            PageCore pageCore = pageR.getPageCore();
            if (!pageCore.d()) {
                Ref.ObjectRef objectRef2 = this.c;
                ?? failureRes2 = PageModule.this.getFailureRes(this.d, "not web-view page");
                Intrinsics.checkExpressionValueIsNotNull(failureRes2, "getFailureRes(event, \"not web-view page\")");
                objectRef2.element = failureRes2;
                this.e.countDown();
                return;
            }
            String htmlWebViewUrl = pageCore.getHtmlWebViewUrl();
            if (htmlWebViewUrl == null) {
                htmlWebViewUrl = "";
            }
            Ref.ObjectRef objectRef3 = this.c;
            ?? string = PageModule.this.getSuccessRes(this.d).put("data", htmlWebViewUrl).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "getSuccessRes(event).put(\"data\", url).toString()");
            objectRef3.element = string;
            this.e.countDown();
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageModule(Host host, JSEventListener jsEventListener) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(jsEventListener, "jsEventListener");
        this.a = host;
        this.b = jsEventListener;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return this.a.isComponent() ? new String[]{"showToast", "hideToast", "showLoading", "hideLoading", "setNavigationBarTitle", "setNavigationBarColor", "showNavigationBarLoading", "hideNavigationBarLoading", "startPullDownRefresh", "stopPullDownRefresh", "setBackgroundTextStyle", "setBackgroundColor", "hideHomeButton", "setPageOrientation", "getWebViewUrlSync"} : new String[]{"switchTab", "navigateTo", "redirectTo", "reLaunch", "navigateBack", "showToast", "hideToast", "showLoading", "hideLoading", "setNavigationBarTitle", "setNavigationBarColor", "showNavigationBarLoading", "hideNavigationBarLoading", "startPullDownRefresh", "stopPullDownRefresh", "setBackgroundTextStyle", "setBackgroundColor", "hideHomeButton", "setPageOrientation", "getWebViewUrlSync"};
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi, com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (this.a.getC().isGame()) {
            GameManager.c cVar = GameManager.r;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            IGameContainer iGameContainerI = cVar.a((FinAppHomeActivity) c.a(context)).i();
            if (!(iGameContainerI instanceof WebViewContainer)) {
                iGameContainerI = null;
            }
            WebViewContainer webViewContainer = (WebViewContainer) iGameContainerI;
            if (Intrinsics.areEqual((Object) (webViewContainer != null ? Boolean.valueOf(webViewContainer.a(event, param.toString())) : null), (Object) true)) {
                callback.onSuccess(CallbackHandlerKt.apiOk(event));
                return;
            }
        }
        JSEventListener jSEventListener = this.b;
        String string = param.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "param.toString()");
        jSEventListener.a(event, string, callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Object, java.lang.String] */
    private final String a(String str) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        f1.a().post(new b(objectRef, str, countDownLatch));
        try {
            countDownLatch.await();
        } catch (Throwable th) {
            ?? failureRes = getFailureRes(str, th.getLocalizedMessage());
            Intrinsics.checkExpressionValueIsNotNull(failureRes, "getFailureRes(event, e.localizedMessage)");
            objectRef.element = failureRes;
        }
        return (String) objectRef.element;
    }

    @Override // com.finogeeks.lib.applet.api.SyncApi
    public String invoke(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        if (event.hashCode() == 1360403271 && event.equals("getWebViewUrlSync")) {
            return a(event);
        }
        return null;
    }
}

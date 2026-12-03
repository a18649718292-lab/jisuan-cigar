package com.finogeeks.lib.applet.api.ui;

import android.content.Context;
import android.os.Bundle;
import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.ipc.h;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p009page.view.moremenu.MoreMenuHelper;
import com.finogeeks.lib.applet.page.Page;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ButtonModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ,\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/api/ui/ButtonModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class ButtonModule extends BaseApi {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.b$a */
    /* JADX INFO: compiled from: ButtonModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.b$b */
    /* JADX INFO: compiled from: ButtonModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "allow", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeManager c;
        final /* synthetic */ String d;
        final /* synthetic */ ICallback e;
        final /* synthetic */ String f;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.b$b$a */
        /* JADX INFO: compiled from: ButtonModule.kt */
        static final class a extends Lambda implements Function1<h, Unit> {
            a() {
                super(1);
            }

            public final void a(h receiver) {
                Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
                receiver.c(CallbackHandlerKt.callbackDelegate(b.this.e));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
                a(hVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AppletScopeManager appletScopeManager, String str, ICallback iCallback, String str2) {
            super(1);
            this.c = appletScopeManager;
            this.d = str;
            this.e = iCallback;
            this.f = str2;
        }

        public final void a(boolean z) {
            this.c.authResultCallback(AppletScopeBean.SCOPE_PHONE_NUMBER, z);
            if (z) {
                ButtonModule.this.a.a(this.d, new a());
            } else {
                CallbackHandlerKt.userDeny(this.e, this.f);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.b$c */
    /* JADX INFO: compiled from: ButtonModule.kt */
    static final class c extends Lambda implements Function1<h, Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ICallback iCallback) {
            super(1);
            this.b = iCallback;
        }

        public final void a(h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(CallbackHandlerKt.callbackDelegate(this.b));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.b$d */
    /* JADX INFO: compiled from: ButtonModule.kt */
    static final class d extends Lambda implements Function1<h, Unit> {
        final /* synthetic */ String b;
        final /* synthetic */ ICallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, ICallback iCallback) {
            super(1);
            this.b = str;
            this.c = iCallback;
        }

        public final void a(h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            if (receiver.launchApp(this.b)) {
                this.c.onSuccess(new JSONObject());
            } else {
                this.c.onFail();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.b$e */
    /* JADX INFO: compiled from: ButtonModule.kt */
    static final class e extends Lambda implements Function1<h, Unit> {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ ICallback c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(JSONObject jSONObject, ICallback iCallback) {
            super(1);
            this.b = jSONObject;
            this.c = iCallback;
        }

        public final void a(h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            if (receiver.e(this.b.toString())) {
                this.c.onSuccess(new JSONObject());
            } else {
                this.c.onFail();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.b$f */
    /* JADX INFO: compiled from: ButtonModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function1<h, Unit> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.b$f$a */
        /* JADX INFO: compiled from: ButtonModule.kt */
        static final class a extends Lambda implements Function1<Bundle, Boolean> {
            final /* synthetic */ h b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h hVar) {
                super(1);
                this.b = hVar;
            }

            public final boolean a(Bundle it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                return this.b.feedback(it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Bundle bundle) {
                return Boolean.valueOf(a(bundle));
            }
        }

        f() {
            super(1);
        }

        public final void a(h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            MoreMenuHelper.INSTANCE.goToFeedbackPage$finapplet_release(ButtonModule.this.a, new a(receiver));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"buttonOpenTypeEvent"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        String strOptString;
        String str;
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String strSubstring = null;
        FLog.d$default("ButtonModule", "invoke event=" + event + " param=" + param, null, 4, null);
        if (event == null || param == null || (strOptString = param.optString("method")) == null) {
            return;
        }
        switch (strOptString) {
            case "getPhoneNumber":
                Context context = getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                AppletScopeManager appletScopeManager = new AppletScopeManager(context, this.a.getAppId());
                ScopeRequest scopeRequest = new ScopeRequest();
                scopeRequest.addScope(AppletScopeBean.SCOPE_PHONE_NUMBER);
                scopeRequest.setAlwaysRequest(true);
                appletScopeManager.requestScope(this.a, scopeRequest, new b(appletScopeManager, strOptString, callback, event));
                return;
            case "chooseAvatar":
                this.a.a(strOptString, new c(callback));
                return;
            case "launchApp":
                JSONObject jSONObjectOptJSONObject = param.optJSONObject("params");
                this.a.a(strOptString, new d(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("appParameter") : null, callback));
                return;
            case "feedback":
                this.a.a(strOptString, new f());
                return;
            case "share":
                MoreMenuHelper.invokeForwardMenuAction$finapplet_release$default(MoreMenuHelper.INSTANCE, this.a, null, null, null, "button", 14, null);
                return;
            case "contact":
                JSONObject jSONObjectOptJSONObject2 = param.optJSONObject("params");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                FinAppInfo c2 = this.a.getC();
                String strOptString2 = jSONObjectOptJSONObject2.optString("sendMessageTitle");
                if (strOptString2 == null || strOptString2.length() == 0) {
                    jSONObjectOptJSONObject2.put("sendMessageTitle", c2.getAppTitle());
                }
                String strOptString3 = jSONObjectOptJSONObject2.optString("sendMessagePath");
                if (strOptString3 == null || strOptString3.length() == 0) {
                    Page pageR = this.a.r();
                    if (pageR != null && (str = pageR.K) != null) {
                        int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null);
                        if (iLastIndexOf$default < 0) {
                            iLastIndexOf$default = str.length();
                        }
                        if (str == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        strSubstring = str.substring(0, iLastIndexOf$default);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    }
                    if (strSubstring == null) {
                        strSubstring = "";
                    }
                    jSONObjectOptJSONObject2.put("sendMessagePath", strSubstring);
                }
                this.a.a(strOptString, new e(jSONObjectOptJSONObject2, callback));
                return;
            default:
                return;
        }
    }
}

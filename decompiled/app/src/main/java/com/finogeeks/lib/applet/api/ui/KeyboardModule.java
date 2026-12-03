package com.finogeeks.lib.applet.api.ui;

import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.f;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: KeyboardModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u001eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J@\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\u0015¢\u0006\u0002\b\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/api/ui/KeyboardModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "getSelectedTextRange", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "hideKeyboard", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/page/PageCore;", "Lkotlin/ExtensionFunctionType;", "block", "invokePageCore", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;Lkotlin/jvm/functions/Function1;)V", "showKeyboard", "()V", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class KeyboardModule extends BaseApi {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.d$a */
    /* JADX INFO: compiled from: KeyboardModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.d$b */
    /* JADX INFO: compiled from: KeyboardModule.kt */
    static final class b extends Lambda implements Function1<PageCore, Unit> {
        final /* synthetic */ JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(JSONObject jSONObject) {
            super(1);
            this.b = jSONObject;
        }

        public final void a(PageCore receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.getP().f(this.b.toString(), null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PageCore pageCore) {
            a(pageCore);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.d$c */
    /* JADX INFO: compiled from: KeyboardModule.kt */
    static final class c extends Lambda implements Function1<PageCore, Unit> {
        final /* synthetic */ JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(JSONObject jSONObject) {
            super(1);
            this.b = jSONObject;
        }

        public final void a(PageCore receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.getP().a(this.b.toString(), (String) null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PageCore pageCore) {
            a(pageCore);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.d$d */
    /* JADX INFO: compiled from: KeyboardModule.kt */
    static final class d extends Lambda implements Function1<PageCore, Unit> {
        final /* synthetic */ JSONObject b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(JSONObject jSONObject) {
            super(1);
            this.b = jSONObject;
        }

        public final void a(PageCore receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.getP().d(this.b.toString(), null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PageCore pageCore) {
            a(pageCore);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.d0.d$e */
    /* JADX INFO: compiled from: KeyboardModule.kt */
    static final class e extends Lambda implements Function1<PageCore, Unit> {
        final /* synthetic */ Function1 b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Function1 function1, ICallback iCallback, String str) {
            super(1);
            this.b = function1;
            this.c = iCallback;
            this.d = str;
        }

        public final void a(PageCore receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            this.b.invoke(receiver);
            this.c.onSuccess(CallbackHandlerKt.apiOk(this.d));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PageCore pageCore) {
            a(pageCore);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    private final void a(ICallback iCallback) {
        PageCore pageCore;
        com.finogeeks.lib.applet.page.n.input.c p;
        Page pageR = this.a.r();
        Pair<Integer, Integer> pairD = (pageR == null || (pageCore = pageR.getPageCore()) == null || (p = pageCore.getP()) == null) ? null : p.d();
        if (pairD == null) {
            CallbackHandlerKt.fail(iCallback, "no focused input");
        } else {
            iCallback.onSuccess(new JSONObject().put("start", pairD.getFirst().intValue()).put("end", pairD.getSecond().intValue()));
        }
    }

    private final void b() {
        com.finogeeks.lib.applet.page.a.a(this.a.getL());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("KeyboardModule", "invoke event=" + event + " params=" + param, null, 4, null);
        switch (event.hashCode()) {
            case -1341084929:
                if (event.equals("getSelectedTextRange")) {
                    a(callback);
                }
                break;
            case -593935231:
                if (event.equals("updateInput")) {
                    a(event, param, callback, new b(param));
                }
                break;
            case -348232188:
                if (event.equals("showKeyboard")) {
                    b();
                }
                break;
            case 590927210:
                if (event.equals("updateNativeInput")) {
                    a(event, param, callback, new c(param));
                }
                break;
            case 1065964361:
                if (event.equals("hideKeyboard")) {
                    b(callback);
                }
                break;
            case 2061715898:
                if (event.equals("updateNativeTextArea")) {
                    a(event, param, callback, new d(param));
                }
                break;
        }
    }

    private final void b(ICallback iCallback) {
        Page pageG;
        PageCore pageCore;
        com.finogeeks.lib.applet.page.n.input.c p;
        f b2 = this.a.getB();
        if (b2 != null && (pageG = b2.g()) != null && (pageCore = pageG.getPageCore()) != null && (p = pageCore.getP()) != null) {
            p.a();
        }
        iCallback.onSuccess(null);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"hideKeyboard", "getSelectedTextRange", "updateInput", "showKeyboard", "updateNativeInput", "updateNativeTextArea"};
    }

    private final void a(String str, JSONObject jSONObject, ICallback iCallback, Function1<? super PageCore, Unit> function1) throws JSONException {
        this.a.b(jSONObject.getInt("webviewId"), new e(function1, iCallback, str));
    }
}

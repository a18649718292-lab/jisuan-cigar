package com.finogeeks.lib.applet.api.p003q;

import com.finogeeks.lib.applet.api.BaseApi;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.AppletXComponentHandler;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.n, reason: from Kotlin metadata */
/* JADX INFO: compiled from: XComponentViewModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0002\u0010\bJ!\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/api/media/XComponentViewModule;", "Lcom/finogeeks/lib/applet/api/BaseApi;", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "apis", "", "", "()[Ljava/lang/String;", "invoke", "", "event", "param", "Lorg/json/JSONObject;", "callback", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class XComponentViewModule extends BaseApi {
    private final Host a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.q.n$a */
    /* JADX INFO: compiled from: XComponentViewModule.kt */
    static final class a extends Lambda implements Function1<JSONObject, Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ICallback iCallback, String str) {
            super(1);
            this.b = iCallback;
            this.c = str;
        }

        public final void a(JSONObject jSONObject) throws JSONException {
            ICallback iCallback = this.b;
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(this.c);
            if (jSONObject != null) {
                jSONObjectApiOk.put("data", jSONObject);
            }
            iCallback.onSuccess(jSONObjectApiOk);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
            a(jSONObject);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XComponentViewModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"invokeXComponentEvent"};
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) {
        AppletXComponentHandler appletXComponentHandlerB;
        PageCore pageCore;
        com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent.a f;
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String xComponentId = param.optString("xComponentId");
        String eventName = param.optString("eventName");
        JSONObject jSONObjectOptJSONObject = param.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        Page pageR = this.a.r();
        if (pageR == null || (pageCore = pageR.getPageCore()) == null || (f = pageCore.getF()) == null) {
            appletXComponentHandlerB = null;
        } else {
            Intrinsics.checkExpressionValueIsNotNull(xComponentId, "xComponentId");
            appletXComponentHandlerB = f.b(xComponentId);
        }
        if (appletXComponentHandlerB == null) {
            Intrinsics.checkExpressionValueIsNotNull(eventName, "eventName");
            callback.onFail(CallbackHandlerKt.apiFail(eventName, "current page can not find any XComponent"));
        } else {
            Intrinsics.checkExpressionValueIsNotNull(eventName, "eventName");
            appletXComponentHandlerB.receiveXComponentEvent(eventName, jSONObjectOptJSONObject, appletXComponentHandlerB.getXParams().getId(), new a(callback, event));
        }
    }
}

package com.finogeeks.lib.applet.api.web;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.URLUtil;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.i.domain.DomainChecker;
import com.finogeeks.lib.applet.i.domain.b;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: OpenBrowserModuleHandler.kt */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private final Host a;

    public c(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = host;
    }

    public final void a(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String url = param.optString(ImagesContract.URL);
        Intrinsics.checkExpressionValueIsNotNull(url, "url");
        if (url.length() == 0) {
            callback.onFail(CallbackHandlerKt.apiFail(event, "url is empty"));
            return;
        }
        DomainChecker domainChecker = this.a.v().getDomainChecker();
        if (domainChecker == null) {
            callback.onFail(CallbackHandlerKt.apiFail(event, "domainChecker not set"));
            return;
        }
        b bVarA = domainChecker.a(url);
        if (!bVarA.b()) {
            CallbackHandlerKt.illegalDomain(callback, event, bVarA);
            return;
        }
        if (domainChecker.a((Context) this.a.getL(), url, true)) {
            callback.onSuccess(CallbackHandlerKt.apiOk(event));
            return;
        }
        if (URLUtil.isNetworkUrl(url)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            intent.addFlags(268435456);
            this.a.getL().startActivity(intent);
            callback.onSuccess(CallbackHandlerKt.apiOk(event));
            return;
        }
        callback.onFail(CallbackHandlerKt.apiFail(event, "url=" + url + " is invalid"));
    }
}

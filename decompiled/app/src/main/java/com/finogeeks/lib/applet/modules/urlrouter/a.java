package com.finogeeks.lib.applet.modules.urlrouter;

import android.content.Context;
import android.net.Uri;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.interfaces.FinCallback;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.sdk.api.IAppletApiManager;
import com.finogeeks.lib.applet.sdk.api.request.IFinAppletRequest;
import com.finogeeks.lib.applet.sdk.api.request.RemoteFinAppletRequest;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UrlRouter.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final Regex a;
    private final Context b;
    private final String c;

    public a(Context context, String scheme) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(scheme, "scheme");
        this.b = context;
        this.c = scheme;
        this.a = new Regex("applet/appid/(.*)");
    }

    private final boolean b(String str) {
        return StringsKt.startsWith$default(str, this.c, false, 2, (Object) null);
    }

    public final void a(String url) {
        List<String> groupValues;
        String str;
        Intrinsics.checkParameterIsNotNull(url, "url");
        String strSubstringBefore$default = null;
        FLog.i$default("UrlRouter", "解析scheme:" + url, null, 4, null);
        if (b(url)) {
            String strSubstringAfter$default = StringsKt.substringAfter$default(url, "://", (String) null, 2, (Object) null);
            if (this.a.matches(strSubstringAfter$default)) {
                MatchResult matchResultMatchEntire = this.a.matchEntire(strSubstringAfter$default);
                if (matchResultMatchEntire != null && (groupValues = matchResultMatchEntire.getGroupValues()) != null && (str = groupValues.get(1)) != null) {
                    strSubstringBefore$default = StringsKt.substringBefore$default(str, "?", (String) null, 2, (Object) null);
                }
                if (strSubstringBefore$default == null || StringsKt.isBlank(strSubstringBefore$default)) {
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Uri uri = Uri.parse(url);
                Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String key : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(key);
                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        linkedHashMap.put(key, queryParameter);
                    }
                }
                String str2 = (String) linkedHashMap.get("apiServer");
                boolean zAreEqual = Intrinsics.areEqual((String) linkedHashMap.get("forceUpdate"), "true");
                RemoteFinAppletRequest remoteFinAppletRequestFromAppId = (str2 == null || str2.length() == 0) ? IFinAppletRequest.INSTANCE.fromAppId(strSubstringBefore$default) : IFinAppletRequest.INSTANCE.fromAppId(str2, strSubstringBefore$default);
                remoteFinAppletRequestFromAppId.setForceUpdate(zAreEqual);
                remoteFinAppletRequestFromAppId.setStartParams(linkedHashMap);
                IAppletApiManager.DefaultImpls.startApplet$default(FinAppClient.INSTANCE.getAppletApiManager(), this.b, remoteFinAppletRequestFromAppId, (FinCallback) null, 4, (Object) null);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ a(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            str = context.getString(R.string.fin_applet_router_url_scheme);
            Intrinsics.checkExpressionValueIsNotNull(str, "context.getString(R.stri…applet_router_url_scheme)");
        }
        this(context, str);
    }
}

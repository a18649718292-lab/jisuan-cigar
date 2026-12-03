package com.finogeeks.lib.applet.api;

import android.content.Context;
import com.finogeeks.lib.applet.p012rest.model.Api;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ApiChecker.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private final List<Api> a;

    public a(List<Api> list) {
        this.a = list;
    }

    public final Pair<Boolean, String> a(Context context, String str, JSONObject jSONObject) {
        Object next;
        Intrinsics.checkParameterIsNotNull(context, "context");
        List<Api> list = this.a;
        if (list == null) {
            return TuplesKt.to(true, null);
        }
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Api) next).getApiName(), str));
        Api api = (Api) next;
        if (api == null) {
            return TuplesKt.to(false, "api not registered on the platform");
        }
        String url = api.getUrl();
        if (url == null || StringsKt.isBlank(url)) {
            return TuplesKt.to(true, null);
        }
        String strOptString = jSONObject != null ? jSONObject.optString(ImagesContract.URL) : null;
        return (strOptString == null || strOptString.length() == 0 || !StringsKt.startsWith$default(strOptString, url, false, 2, (Object) null)) ? TuplesKt.to(false, "url checked fail, not match the registered domain name") : TuplesKt.to(true, null);
    }
}

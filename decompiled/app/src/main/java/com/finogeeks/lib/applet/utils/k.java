package com.finogeeks.lib.applet.utils;

import android.webkit.WebResourceResponse;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.net.URL;
import java.net.URLConnection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CORSUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class k {
    public static final k a = new k();

    private k() {
    }

    private final boolean b(String str) {
        if (str == null) {
            return false;
        }
        return Pattern.compile("^(image/.*$|font/.*|application/.*font.*)").matcher(str).matches();
    }

    @JvmStatic
    public static final WebResourceResponse a(FinAppConfig finAppConfig, String url, Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(url, "url");
        if (!finAppConfig.isAllowWebViewCrossOrigin()) {
            return null;
        }
        try {
            URL url2 = new URL(url);
            String host = url2.getHost();
            if (host != null && StringsKt.contains$default((CharSequence) host, (CharSequence) "_", false, 2, (Object) null)) {
                return null;
            }
            String path = url2.getPath();
            String strG = s.g(path);
            k kVar = a;
            Intrinsics.checkExpressionValueIsNotNull(path, "path");
            if (!kVar.a(path) && !kVar.b(strG)) {
                return null;
            }
            URLConnection urlConnection = url2.openConnection();
            RefererUtil.d.a(urlConnection, finAppConfig.isIgnoreWebviewCertAuth());
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    urlConnection.addRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            Intrinsics.checkExpressionValueIsNotNull(urlConnection, "urlConnection");
            WebResourceResponse webResourceResponse = new WebResourceResponse(strG, null, new RefererUtil.a(urlConnection, map));
            Map<String, String> responseHeaders = webResourceResponse.getResponseHeaders();
            if (responseHeaders == null) {
                responseHeaders = new LinkedHashMap<>();
            }
            responseHeaders.put("Access-Control-Allow-Origin", "*");
            responseHeaders.put("Access-Control-Allow-Headers", com.huawei.hms.network.embedded.x0.KEY_CONTENT_TYPE);
            webResourceResponse.setResponseHeaders(responseHeaders);
            return webResourceResponse;
        } catch (Exception e) {
            FLog.e("CORSUtils", "interceptRequestForCORS error! url:" + url, e);
            return null;
        }
    }

    private final boolean a(String str) {
        return StringsKt.endsWith(str, ".ttf", true) || StringsKt.endsWith(str, ".otf", true) || StringsKt.endsWith(str, "woff", true) || StringsKt.endsWith(str, "woff2", true);
    }
}

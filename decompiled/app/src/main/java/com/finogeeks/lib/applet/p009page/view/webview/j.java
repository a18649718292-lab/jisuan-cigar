package com.finogeeks.lib.applet.p009page.view.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.i.domain.b;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.offlineweb.OfflineWebManager;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.RefererUtil;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.k;
import com.finogeeks.lib.applet.utils.s;
import com.finogeeks.lib.applet.webview.IWebView;
import com.finogeeks.lib.applet.webview.WebResourceError;
import com.finogeeks.lib.applet.webview.WebViewClient;
import com.huawei.hms.network.embedded.x0;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: FinUIWebViewClient.java */
/* JADX INFO: loaded from: classes2.dex */
public class j extends WebViewClient {
    private static final String TAG = "FinUIWebViewClient";
    private static final List<String> regexIndicators = Arrays.asList(".*", "\\d", "\\w", "[", "+", "?", "^", "$", "(", "\\s");
    protected a callback;
    private String currentLoadUrl;
    protected Host host;
    private long urlLoadStartTime;

    /* JADX INFO: compiled from: FinUIWebViewClient.java */
    public interface a {
        void a(b bVar, String str);

        void a(IWebView iWebView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse);

        void a(IWebView iWebView, String str);

        void a(IWebView iWebView, String str, boolean z);

        void a(IWebView iWebView, String str, boolean z, int i, String str2);

        void b(IWebView iWebView, String str);
    }

    public j(Host host, a aVar) {
        this.host = host;
        this.callback = aVar;
    }

    private String findReplacement(String str, Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (isMatch(str, key)) {
                return value;
            }
        }
        return null;
    }

    private WebResourceResponse generateNewJSResponse(String str) {
        try {
            return RefererUtil.a(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private WebResourceResponse getResource(File file) {
        if (!file.exists()) {
            FLog.w(TAG, "getResource, file is not exists! path:" + file.getAbsolutePath());
            return null;
        }
        if (!file.isFile()) {
            FLog.w(TAG, "getResource, file is a directory! path:" + file.getAbsolutePath());
            return null;
        }
        try {
            WebResourceResponse webResourceResponse = new WebResourceResponse(s.g(file.getAbsolutePath()), "UTF-8", new FileInputStream(file));
            HashMap map = new HashMap();
            map.put("Access-Control-Allow-Origin", "*");
            map.put("Access-Control-Allow-Headers", x0.KEY_CONTENT_TYPE);
            map.put("Cache-Control", "no-store, no-cache");
            webResourceResponse.setResponseHeaders(map);
            return webResourceResponse;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    private WebResourceResponse interceptResource(Context context, WebResourceRequest webResourceRequest, String str) {
        String strDecode;
        WebResourceResponse resource;
        String strFindReplacement;
        OfflineWebManager b0;
        int iIndexOf;
        boolean zIsOfflineWeb = this.host.getC().isOfflineWeb();
        if (zIsOfflineWeb) {
            try {
                strDecode = Uri.decode(str);
            } catch (Exception e) {
                e.printStackTrace();
                strDecode = str;
            }
        } else {
            strDecode = str;
        }
        if (zIsOfflineWeb && (b0 = ((AppHost) this.host).getB0()) != null) {
            String q = b0.getQ();
            if (strDecode.equalsIgnoreCase(q + "/favicon.ico")) {
                return new WebResourceResponse("image/png", null, new ByteArrayInputStream("".getBytes()));
            }
            String str2 = q + "/finofflineweb";
            if (strDecode.startsWith(str2)) {
                strDecode = strDecode.substring(str2.length());
            } else if (strDecode.startsWith(q)) {
                strDecode = strDecode.substring(q.length());
            }
            if (str.equals(b0.getM()) && (iIndexOf = strDecode.indexOf(63)) != -1) {
                strDecode = strDecode.substring(0, iIndexOf);
            }
        }
        boolean zF = u.f(strDecode);
        if (!zIsOfflineWeb && zF) {
            Map<String, String> replaceUrlMap = this.host.getC().getReplaceUrlMap();
            if (this.host.x().getApiOverride() && replaceUrlMap != null && (strFindReplacement = findReplacement(strDecode, replaceUrlMap)) != null) {
                return generateNewJSResponse(strFindReplacement);
            }
            WebResourceResponse webResourceResponseInterceptWithReferer = interceptWithReferer(webResourceRequest, strDecode);
            if (webResourceResponseInterceptWithReferer != null) {
                return webResourceResponseInterceptWithReferer;
            }
            return k.a(this.host.getFinAppConfig(), strDecode, webResourceRequest != null ? webResourceRequest.getRequestHeaders() : null);
        }
        AppConfig appConfig = this.host.getAppConfig();
        String absolutePath = appConfig.getFrameworkDir(context).getAbsolutePath();
        if (!zIsOfflineWeb && strDecode.contains(absolutePath)) {
            File streamLoadFrameworkFile = appConfig.getStreamLoadFrameworkFile(context);
            if (streamLoadFrameworkFile.exists() && streamLoadFrameworkFile.length() > 0) {
                return d1.b(context, strDecode, appConfig);
            }
            String localFileAbsolutePath = appConfig.getLocalFileAbsolutePath(context, strDecode);
            if (TextUtils.isEmpty(localFileAbsolutePath)) {
                return null;
            }
            return getResource(new File(localFileAbsolutePath));
        }
        String miniAppSourcePath = appConfig.getMiniAppSourcePath(context);
        if (!zIsOfflineWeb && strDecode.contains(miniAppSourcePath) && com.finogeeks.lib.applet.m.a.a.a(appConfig.getAppId())) {
            return d1.a(this.host, u.m(strDecode), appConfig);
        }
        if (!zF) {
            String localFileAbsolutePath2 = appConfig.getLocalFileAbsolutePath(context, u.m(strDecode));
            if (!TextUtils.isEmpty(localFileAbsolutePath2) && (resource = getResource(new File(localFileAbsolutePath2))) != null) {
                return resource;
            }
        }
        if (zIsOfflineWeb && u.f(str)) {
            return k.a(this.host.getFinAppConfig(), str, webResourceRequest != null ? webResourceRequest.getRequestHeaders() : null);
        }
        return null;
    }

    private WebResourceResponse interceptWithReferer(WebResourceRequest webResourceRequest, String str) {
        try {
            if (this instanceof FinHTMLWebViewClient) {
                return null;
            }
            return RefererUtil.a(this.host, webResourceRequest, str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private boolean isMatch(String str, String str2) {
        Pattern patternTryCreatePattern;
        if (str.equalsIgnoreCase(str2)) {
            return true;
        }
        if (!isRegexPattern(str2) || (patternTryCreatePattern = tryCreatePattern(str2)) == null) {
            return false;
        }
        return patternTryCreatePattern.matcher(str).find();
    }

    private boolean isRegexPattern(String str) {
        Iterator<String> it = regexIndicators.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    private Pattern tryCreatePattern(String str) {
        try {
            return Pattern.compile(str);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.finogeeks.lib.applet.webview.WebViewClient
    public void doUpdateVisitedHistory(IWebView iWebView, String str, boolean z) {
        super.doUpdateVisitedHistory(iWebView, str, z);
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(iWebView, str, z);
        }
    }

    @Override // com.finogeeks.lib.applet.webview.WebViewClient
    public void onPageFinished(IWebView iWebView, String str) {
        super.onPageFinished(iWebView, str);
        if (this.host.getC().isOfflineWeb() && str.equals(this.currentLoadUrl)) {
            this.host.a(System.currentTimeMillis() - this.urlLoadStartTime);
        }
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(iWebView, str);
        }
    }

    @Override // com.finogeeks.lib.applet.webview.WebViewClient
    public void onPageStarted(IWebView iWebView, String str, Bitmap bitmap) {
        super.onPageStarted(iWebView, str, bitmap);
        if (this.host.getC().isOfflineWeb()) {
            String str2 = this.currentLoadUrl;
            if (str2 != null && !str2.equals(str)) {
                this.host.b(this.currentLoadUrl);
            }
            this.urlLoadStartTime = System.currentTimeMillis();
            this.currentLoadUrl = str;
            this.host.T();
        }
        a aVar = this.callback;
        if (aVar != null) {
            aVar.b(iWebView, str);
        }
    }

    @Override // com.finogeeks.lib.applet.webview.WebViewClient
    public void onReceivedError(IWebView iWebView, int i, String str, String str2) {
        super.onReceivedError(iWebView, i, str, str2);
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(iWebView, str2, true, i, str);
        }
    }

    @Override // com.finogeeks.lib.applet.webview.WebViewClient
    public void onReceivedHttpError(IWebView iWebView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(iWebView, webResourceRequest, webResourceResponse);
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(iWebView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // com.finogeeks.lib.applet.webview.WebViewClient
    public WebResourceResponse shouldInterceptRequest(IWebView iWebView, String str) {
        FLog.d(TAG, "shouldInterceptRequest url : " + str);
        WebResourceResponse webResourceResponseInterceptResource = interceptResource(iWebView.mo229getWebView().getContext(), null, str);
        return webResourceResponseInterceptResource != null ? webResourceResponseInterceptResource : super.shouldInterceptRequest(iWebView, str);
    }

    public j() {
    }

    @Override // com.finogeeks.lib.applet.webview.WebViewClient
    public void onReceivedError(IWebView iWebView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(iWebView, webResourceRequest, webResourceError);
        a aVar = this.callback;
        if (aVar != null) {
            aVar.a(iWebView, webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), webResourceError.getErrorCode(), (String) webResourceError.getDescription());
        }
    }

    @Override // com.finogeeks.lib.applet.webview.WebViewClient
    public WebResourceResponse shouldInterceptRequest(IWebView iWebView, WebResourceRequest webResourceRequest) {
        String string = webResourceRequest.getUrl().toString();
        FLog.d(TAG, "shouldInterceptRequest request url : " + string);
        WebResourceResponse webResourceResponseInterceptResource = interceptResource(iWebView.mo229getWebView().getContext(), webResourceRequest, string);
        return webResourceResponseInterceptResource != null ? webResourceResponseInterceptResource : super.shouldInterceptRequest(iWebView, string);
    }
}

package com.finogeeks.lib.applet.p009page.view.webview;

import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.finogeeks.lib.applet.i.domain.DomainChecker;
import com.finogeeks.lib.applet.i.domain.b;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.main.FinContext;
import com.finogeeks.lib.applet.main.host.AppHost;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.main.offlineweb.OfflineWebManager;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.service.d;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.webview.IWebView;
import com.finogeeks.lib.applet.webview.SslErrorHandler;

/* JADX INFO: loaded from: classes2.dex */
public class FinHTMLWebViewClient extends j {
    private static final String TAG = "FinHTMLWebViewClient";
    public static final String URL_FROM_WXGZH_IMG = "wx_fmt=jpeg";
    public static final String URL_PREFIX_ALIPAY = "alipay";
    public static final String URL_PREFIX_MAILTO = "mailto:";
    public static final String URL_PREFIX_SMS = "sms:";
    public static final String URL_PREFIX_TEL = "tel:";
    public static final String URL_PREFIX_WEIXIN = "weixin";
    private String startUrl;

    public FinHTMLWebViewClient(Host host, j.a aVar) {
        super(host, aVar);
    }

    private void injectJsIntoWindow(IWebView iWebView) {
        if (iWebView == null) {
            return;
        }
        iWebView.executeJavaScript(d.a(false, (Integer) null), null);
    }

    private boolean isRedirect(String str) {
        String str2 = this.startUrl;
        if (str2 == null) {
            return false;
        }
        return !str2.equals(str);
    }

    private boolean overrideUrlLoading(IWebView iWebView, String str) {
        OfflineWebManager offlineWebManagerC0;
        if (iWebView == null || str == null) {
            return false;
        }
        if (this.host.getC().isOfflineWeb() && (offlineWebManagerC0 = ((AppHost) this.host).getB0()) != null) {
            String strF = offlineWebManagerC0.getQ();
            if (str.startsWith(strF + "/finofflineweb")) {
                return false;
            }
            if (str.startsWith(strF)) {
                String strReplaceFirst = str.replaceFirst(offlineWebManagerC0.getQ(), "");
                if (!strReplaceFirst.matches("^/+$") && !TextUtils.isEmpty(this.host.getAppConfig().getLocalFileAbsolutePath(this.host.getL(), strReplaceFirst))) {
                    return false;
                }
            }
        }
        FinContext finContext = FinAppEnv.INSTANCE.getFinContext();
        DomainChecker domainChecker = finContext != null ? finContext.getDomainChecker() : null;
        if (domainChecker == null) {
            FLog.e(TAG, "domainChecker not set");
            return false;
        }
        b bVarA = domainChecker.a(str);
        if (bVarA.b()) {
            return domainChecker.a(iWebView.mo229getWebView().getContext(), str, false);
        }
        b.b.a(this.host, str, true);
        this.callback.a(bVarA, str);
        return true;
    }

    @Override // com.finogeeks.lib.applet.p009page.view.webview.j, com.finogeeks.lib.applet.webview.WebViewClient
    public void onPageStarted(IWebView iWebView, String str, Bitmap bitmap) {
        this.startUrl = str;
        b.b.a(this.host, str, false);
        injectJsIntoWindow(iWebView);
        super.onPageStarted(iWebView, str, bitmap);
    }

    @Override // com.finogeeks.lib.applet.webview.WebViewClient
    public void onReceivedSslError(IWebView iWebView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (FinAppEnv.INSTANCE.getFinAppConfig().isIgnoreWebviewCertAuth()) {
            sslErrorHandler.proceed();
        } else {
            super.onReceivedSslError(iWebView, sslErrorHandler, sslError);
        }
    }

    @Override // com.finogeeks.lib.applet.p009page.view.webview.j, com.finogeeks.lib.applet.webview.WebViewClient
    public WebResourceResponse shouldInterceptRequest(IWebView iWebView, String str) {
        WebResourceResponse finFileResource;
        return (this.host.getC().isOfflineWeb() || (finFileResource = FinFileResourceUtil.getFinFileResource(this.host, str)) == null) ? super.shouldInterceptRequest(iWebView, str) : finFileResource;
    }

    @Override // com.finogeeks.lib.applet.webview.WebViewClient
    public boolean shouldOverrideUrlLoading(IWebView iWebView, String str) {
        FLog.d(TAG, "shouldOverrideUrlLoading url : " + str);
        if (overrideUrlLoading(iWebView, str)) {
            return true;
        }
        if (isRedirect(str)) {
            return false;
        }
        return super.shouldOverrideUrlLoading(iWebView, str);
    }

    public FinHTMLWebViewClient() {
    }

    @Override // com.finogeeks.lib.applet.p009page.view.webview.j, com.finogeeks.lib.applet.webview.WebViewClient
    public WebResourceResponse shouldInterceptRequest(IWebView iWebView, WebResourceRequest webResourceRequest) {
        WebResourceResponse finFileResource;
        return (this.host.getC().isOfflineWeb() || (finFileResource = FinFileResourceUtil.getFinFileResource(this.host, webResourceRequest.getUrl().toString())) == null) ? super.shouldInterceptRequest(iWebView, webResourceRequest) : finFileResource;
    }

    @Override // com.finogeeks.lib.applet.webview.WebViewClient
    public boolean shouldOverrideUrlLoading(IWebView iWebView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest.getUrl();
        if (url == null) {
            return super.shouldOverrideUrlLoading(iWebView, webResourceRequest);
        }
        String string = url.toString();
        FLog.d(TAG, "shouldOverrideUrlLoading request url : " + string);
        if (overrideUrlLoading(iWebView, string)) {
            return true;
        }
        if (isRedirect(string)) {
            return false;
        }
        return super.shouldOverrideUrlLoading(iWebView, webResourceRequest);
    }
}

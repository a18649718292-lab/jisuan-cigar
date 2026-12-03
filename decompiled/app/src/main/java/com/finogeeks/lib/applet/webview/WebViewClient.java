package com.finogeeks.lib.applet.webview;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebViewClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 @2\u00020\u0001:\u0002@AB\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\"\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u001a\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J$\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J \u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0017J,\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\bH\u0016J,\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\bH\u0016J \u0010%\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00192\u0006\u0010&\u001a\u00020'H\u0016J,\u0010(\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\b2\b\u0010)\u001a\u0004\u0018\u00010\b2\b\u0010*\u001a\u0004\u0018\u00010\bJ\"\u0010+\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010!\u001a\u00020,2\b\u0010\u001a\u001a\u0004\u0018\u00010-H\u0016J\u0018\u0010.\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u000100J\u001e\u00101\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000203J$\u00105\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u00010\r2\b\u00107\u001a\u0004\u0018\u00010\rH\u0007J\u0018\u00108\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u00010:J\u001a\u0010;\u001a\u0004\u0018\u00010'2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0019H\u0017J$\u0010;\u001a\u0004\u0018\u00010'2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00192\b\u0010<\u001a\u0004\u0018\u00010=H\u0017J\u001c\u0010;\u001a\u0004\u0018\u00010'2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010>\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u00010:J\u0018\u0010?\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0019H\u0017J\u001a\u0010?\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006B"}, d2 = {"Lcom/finogeeks/lib/applet/webview/WebViewClient;", "", "()V", "doUpdateVisitedHistory", "", "webView", "Lcom/finogeeks/lib/applet/webview/IWebView;", ImagesContract.URL, "", "isReload", "", "onFormResubmission", "dontResend", "Landroid/os/Message;", "resend", "onLoadResource", "onPageCommitVisible", "onPageFinished", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedClientCertRequest", FLogCommonTag.REQUEST, "Landroid/webkit/ClientCertRequest;", "onReceivedError", "Landroid/webkit/WebResourceRequest;", com.umeng.analytics.pro.f.U, "Lcom/finogeeks/lib/applet/webview/WebResourceError;", "errorCode", "", "description", "failingUrl", "onReceivedHttpAuthRequest", "handler", "Lcom/finogeeks/lib/applet/webview/HttpAuthHandler;", "host", "realm", "onReceivedHttpError", "response", "Landroid/webkit/WebResourceResponse;", "onReceivedLoginRequest", "account", "args", "onReceivedSslError", "Lcom/finogeeks/lib/applet/webview/SslErrorHandler;", "Landroid/net/http/SslError;", "onRenderProcessGone", "detail", "Lcom/finogeeks/lib/applet/webview/WebViewClient$RenderProcessGoneDetail;", "onScaleChanged", "oldScale", "", "newScale", "onTooManyRedirects", "cancelMsg", "continueMsg", "onUnhandledKeyEvent", "event", "Landroid/view/KeyEvent;", "shouldInterceptRequest", "bundle", "Landroid/os/Bundle;", "shouldOverrideKeyEvent", "shouldOverrideUrlLoading", "Companion", "RenderProcessGoneDetail", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class WebViewClient {
    public static final int ERROR_AUTHENTICATION = -4;
    public static final int ERROR_BAD_URL = -12;
    public static final int ERROR_CONNECT = -6;
    public static final int ERROR_FAILED_SSL_HANDSHAKE = -11;
    public static final int ERROR_FILE = -13;
    public static final int ERROR_FILE_NOT_FOUND = -14;
    public static final int ERROR_HOST_LOOKUP = -2;
    public static final int ERROR_IO = -7;
    public static final int ERROR_PROXY_AUTHENTICATION = -5;
    public static final int ERROR_REDIRECT_LOOP = -9;
    public static final int ERROR_TIMEOUT = -8;
    public static final int ERROR_TOO_MANY_REQUESTS = -15;
    public static final int ERROR_UNKNOWN = -1;
    public static final int ERROR_UNSUPPORTED_AUTH_SCHEME = -3;
    public static final int ERROR_UNSUPPORTED_SCHEME = -10;
    public static final int INTERCEPT_BY_ISP = -16;

    /* JADX INFO: compiled from: WebViewClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/finogeeks/lib/applet/webview/WebViewClient$RenderProcessGoneDetail;", "", "didCrash", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface RenderProcessGoneDetail {
        boolean didCrash();
    }

    public void doUpdateVisitedHistory(IWebView webView, String url, boolean isReload) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public void onFormResubmission(IWebView webView, Message dontResend, Message resend) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(dontResend, "dontResend");
        dontResend.sendToTarget();
    }

    public void onLoadResource(IWebView webView, String url) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public final void onPageCommitVisible(IWebView webView, String url) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public void onPageFinished(IWebView webView, String url) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public void onPageStarted(IWebView webView, String url, Bitmap favicon) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public final void onReceivedClientCertRequest(IWebView webView, ClientCertRequest request) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(request, "request");
        request.cancel();
    }

    public void onReceivedError(IWebView webView, int errorCode, String description, String failingUrl) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public void onReceivedError(IWebView webView, WebResourceRequest request, WebResourceError error) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(error, "error");
    }

    public void onReceivedHttpAuthRequest(IWebView webView, HttpAuthHandler handler, String host, String realm) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        handler.cancel();
    }

    public void onReceivedHttpError(IWebView webView, WebResourceRequest request, WebResourceResponse response) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(request, "request");
        Intrinsics.checkParameterIsNotNull(response, "response");
    }

    public final void onReceivedLoginRequest(IWebView webView, String realm, String account, String args) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public void onReceivedSslError(IWebView webView, SslErrorHandler handler, SslError error) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        handler.cancel();
    }

    public final boolean onRenderProcessGone(IWebView webView, RenderProcessGoneDetail detail) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        return false;
    }

    public final void onScaleChanged(IWebView webView, float oldScale, float newScale) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    @Deprecated(message = "")
    public final void onTooManyRedirects(IWebView webView, Message cancelMsg, Message continueMsg) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        if (cancelMsg != null) {
            cancelMsg.sendToTarget();
        }
    }

    public final void onUnhandledKeyEvent(IWebView webView, KeyEvent event) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public WebResourceResponse shouldInterceptRequest(IWebView webView, WebResourceRequest request) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(request, "request");
        return shouldInterceptRequest(webView, request.getUrl().toString());
    }

    public WebResourceResponse shouldInterceptRequest(IWebView webView, String url) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        return null;
    }

    public final boolean shouldOverrideKeyEvent(IWebView webView, KeyEvent event) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        return false;
    }

    public boolean shouldOverrideUrlLoading(IWebView webView, WebResourceRequest request) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(request, "request");
        return shouldOverrideUrlLoading(webView, request.getUrl().toString());
    }

    public boolean shouldOverrideUrlLoading(IWebView webView, String url) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        return false;
    }

    public WebResourceResponse shouldInterceptRequest(IWebView webView, WebResourceRequest request, Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(request, "request");
        return shouldInterceptRequest(webView, request);
    }
}

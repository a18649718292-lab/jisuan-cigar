package com.finogeeks.lib.applet.webview;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebStorage;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebChromeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J \u0010\u0007\u001a\u00020\b2\u0016\u0010\t\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b0\nH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J(\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J<\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020!H\u0017J\b\u0010\"\u001a\u00020\bH\u0016J\u001a\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\bH\u0016J,\u0010'\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f2\u0006\u0010)\u001a\u00020*H\u0016J,\u0010+\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f2\u0006\u0010)\u001a\u00020*H\u0016J,\u0010,\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f2\u0006\u0010)\u001a\u00020*H\u0016J6\u0010-\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f2\b\u0010.\u001a\u0004\u0018\u00010\f2\u0006\u0010)\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\u0011H\u0017J\u0010\u00101\u001a\u00020\b2\u0006\u00102\u001a\u000203H\u0016J\u000e\u00104\u001a\u00020\b2\u0006\u00102\u001a\u000203J\u0018\u00105\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u00106\u001a\u000207H\u0016J\u001a\u00108\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u00109\u001a\u0004\u0018\u00010\u0004H\u0016J\u001a\u0010:\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010\fH\u0016J\"\u0010<\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010=\u001a\u00020\u0011H\u0016J\u000e\u0010>\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020AH\u0016J \u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u00062\u0006\u0010B\u001a\u0002072\u0006\u0010\t\u001a\u00020AH\u0017J.\u0010C\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0014\u0010D\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010E0\u000b0\n2\u0006\u0010F\u001a\u00020GH\u0016J&\u0010H\u001a\u00020\b2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020E0\n2\u0006\u0010J\u001a\u00020\f2\u0006\u0010K\u001a\u00020\fH\u0016¨\u0006L"}, d2 = {"Lcom/finogeeks/lib/applet/webview/WebChromeClient;", "", "()V", "getDefaultVideoPoster", "Landroid/graphics/Bitmap;", "getVideoLoadingProgressView", "Landroid/view/View;", "getVisitedHistory", "", "callback", "Landroid/webkit/ValueCallback;", "", "", "onCloseWindow", "webView", "Lcom/finogeeks/lib/applet/webview/IWebView;", "onConsoleMessage", "", "consoleMessage", "Landroid/webkit/ConsoleMessage;", "onCreateWindow", "isDialog", "isUserGesture", "resultMsg", "Landroid/os/Message;", "onExceededDatabaseQuota", ImagesContract.URL, "databaseIdentifier", "quota", "", "estimatedDatabaseSize", "totalQuota", "quotaUpdater", "Landroid/webkit/WebStorage$QuotaUpdater;", "onGeolocationPermissionsHidePrompt", "onGeolocationPermissionsShowPrompt", ClientData.KEY_ORIGIN, "Landroid/webkit/GeolocationPermissions$Callback;", "onHideCustomView", "onJsAlert", "message", WiseOpenHianalyticsData.UNION_RESULT, "Lcom/finogeeks/lib/applet/webview/JsResult;", "onJsBeforeUnload", "onJsConfirm", "onJsPrompt", "defaultValue", "Lcom/finogeeks/lib/applet/webview/JsPromptResult;", "onJsTimeout", "onPermissionRequest", FLogCommonTag.REQUEST, "Landroid/webkit/PermissionRequest;", "onPermissionRequestCanceled", "onProgressChanged", "newProgress", "", "onReceivedIcon", "icon", "onReceivedTitle", ProtocolActivity.EXTRA_TITLE, "onReceivedTouchIconUrl", "precomposed", "onRequestFocus", "onShowCustomView", "view", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "requestedOrientation", "onShowFileChooser", "filePathCallback", "Landroid/net/Uri;", "fileChooserParams", "Landroid/webkit/WebChromeClient$FileChooserParams;", "openFileChooser", "valueCallback", "acceptType", "capture", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class WebChromeClient {
    public Bitmap getDefaultVideoPoster() {
        return null;
    }

    public View getVideoLoadingProgressView() {
        return null;
    }

    public void getVisitedHistory(ValueCallback<String[]> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
    }

    public void onCloseWindow(IWebView webView) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        Intrinsics.checkParameterIsNotNull(consoleMessage, "consoleMessage");
        return false;
    }

    public boolean onCreateWindow(IWebView webView, boolean isDialog, boolean isUserGesture, Message resultMsg) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(resultMsg, "resultMsg");
        return false;
    }

    @Deprecated(message = "")
    public void onExceededDatabaseQuota(String url, String databaseIdentifier, long quota, long estimatedDatabaseSize, long totalQuota, WebStorage.QuotaUpdater quotaUpdater) {
        Intrinsics.checkParameterIsNotNull(quotaUpdater, "quotaUpdater");
        quotaUpdater.updateQuota(quota);
    }

    public void onGeolocationPermissionsHidePrompt() {
    }

    public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        callback.invoke(origin, true, true);
    }

    public void onHideCustomView() {
    }

    public boolean onJsAlert(IWebView webView, String url, String message, JsResult result) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(result, "result");
        return false;
    }

    public boolean onJsBeforeUnload(IWebView webView, String url, String message, JsResult result) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(result, "result");
        return false;
    }

    public boolean onJsConfirm(IWebView webView, String url, String message, JsResult result) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(result, "result");
        return false;
    }

    public boolean onJsPrompt(IWebView webView, String url, String message, String defaultValue, JsPromptResult result) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(result, "result");
        return false;
    }

    @Deprecated(message = "")
    public boolean onJsTimeout() {
        return true;
    }

    public void onPermissionRequest(PermissionRequest request) {
        Intrinsics.checkParameterIsNotNull(request, "request");
    }

    public final void onPermissionRequestCanceled(PermissionRequest request) {
        Intrinsics.checkParameterIsNotNull(request, "request");
    }

    public void onProgressChanged(IWebView webView, int newProgress) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public void onReceivedIcon(IWebView webView, Bitmap icon) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public void onReceivedTitle(IWebView webView, String title) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public void onReceivedTouchIconUrl(IWebView webView, String url, boolean precomposed) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    public final void onRequestFocus(IWebView webView) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
    }

    @Deprecated(message = "")
    public void onShowCustomView(View view, int requestedOrientation, android.webkit.WebChromeClient.CustomViewCallback callback) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        onShowCustomView(view, callback);
    }

    public void onShowCustomView(View view, android.webkit.WebChromeClient.CustomViewCallback callback) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
    }

    public boolean onShowFileChooser(IWebView webView, ValueCallback<Uri[]> filePathCallback, android.webkit.WebChromeClient.FileChooserParams fileChooserParams) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Intrinsics.checkParameterIsNotNull(filePathCallback, "filePathCallback");
        Intrinsics.checkParameterIsNotNull(fileChooserParams, "fileChooserParams");
        return false;
    }

    public void openFileChooser(ValueCallback<Uri> valueCallback, String acceptType, String capture) {
        Intrinsics.checkParameterIsNotNull(valueCallback, "valueCallback");
        Intrinsics.checkParameterIsNotNull(acceptType, "acceptType");
        Intrinsics.checkParameterIsNotNull(capture, "capture");
        valueCallback.onReceiveValue(null);
    }
}

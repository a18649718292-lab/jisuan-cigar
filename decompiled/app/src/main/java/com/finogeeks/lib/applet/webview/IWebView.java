package com.finogeeks.lib.applet.webview;

import android.graphics.Bitmap;
import android.graphics.Picture;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebSettings;
import com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.huawei.hms.network.embedded.w9;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: IWebView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001:\u0002µ\u0001J\u0018\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u0019H&J\u0018\u0010G\u001a\u00020C2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KH&J \u0010G\u001a\u00020C2\u0006\u0010H\u001a\u00020I2\u0006\u0010L\u001a\u00020\t2\u0006\u0010M\u001a\u00020\tH&J\b\u0010N\u001a\u00020\u0011H&J\u0010\u0010O\u001a\u00020\u00112\u0006\u0010P\u001a\u00020\tH&J\b\u0010Q\u001a\u00020\u0011H&J\b\u0010R\u001a\u00020\u0011H&J\b\u0010S\u001a\u00020\u0011H&J\n\u0010T\u001a\u0004\u0018\u00010UH&J\u0010\u0010V\u001a\u00020C2\u0006\u0010W\u001a\u00020\u0011H&J\b\u0010X\u001a\u00020CH&J\b\u0010Y\u001a\u00020CH&J\b\u0010Z\u001a\u00020CH&J\b\u0010[\u001a\u00020CH&J\b\u0010\\\u001a\u00020]H&J\u0012\u0010^\u001a\u0004\u0018\u00010E2\u0006\u0010_\u001a\u00020\u0019H&J\b\u0010`\u001a\u00020CH&J\u0010\u0010a\u001a\u00020C2\u0006\u0010b\u001a\u00020cH&J\u0018\u0010d\u001a\u00020C2\u0006\u0010_\u001a\u00020\t2\u0006\u0010e\u001a\u00020\tH&J\b\u0010f\u001a\u00020CH&J)\u0010g\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010h2\b\u0010_\u001a\u0004\u0018\u00010\u00192\b\u0010e\u001a\u0004\u0018\u00010\u0019H&¢\u0006\u0002\u0010iJ\b\u0010j\u001a\u00020IH&J\b\u0010k\u001a\u00020IH&J\b\u0010l\u001a\u00020CH&J\u0010\u0010m\u001a\u00020C2\u0006\u0010P\u001a\u00020\tH&J\b\u0010n\u001a\u00020CH&J\b\u0010o\u001a\u00020pH&J\b\u0010q\u001a\u00020CH&J\b\u0010r\u001a\u00020\u0011H&J\b\u0010s\u001a\u00020\u0011H&J$\u0010t\u001a\u00020C2\u0006\u0010u\u001a\u00020\u00192\b\u0010v\u001a\u0004\u0018\u00010\u00192\b\u0010w\u001a\u0004\u0018\u00010\u0019H&J8\u0010x\u001a\u00020C2\b\u0010y\u001a\u0004\u0018\u00010\u00192\u0006\u0010u\u001a\u00020\u00192\b\u0010v\u001a\u0004\u0018\u00010\u00192\b\u0010w\u001a\u0004\u0018\u00010\u00192\b\u0010z\u001a\u0004\u0018\u00010\u0019H&J\u0010\u0010{\u001a\u00020C2\u0006\u0010,\u001a\u00020\u0019H&J$\u0010{\u001a\u00020C2\u0006\u0010,\u001a\u00020\u00192\u0012\u0010|\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190}H&J\b\u0010~\u001a\u00020CH&J\b\u0010\u007f\u001a\u00020CH&J\t\u0010\u0080\u0001\u001a\u00020\u0011H&J\t\u0010\u0081\u0001\u001a\u00020\u0011H&J\u0012\u0010\u0082\u0001\u001a\u00020\u00112\u0007\u0010\u0083\u0001\u001a\u00020\u0011H&J\u0012\u0010\u0084\u0001\u001a\u00020\u00112\u0007\u0010\u0085\u0001\u001a\u00020\u0011H&J\t\u0010\u0086\u0001\u001a\u00020CH&J\u001b\u0010\u0087\u0001\u001a\u00020C2\u0006\u0010,\u001a\u00020\u00192\b\u0010\u0088\u0001\u001a\u00030\u0089\u0001H&J\t\u0010\u008a\u0001\u001a\u00020CH&J\u0011\u0010\u008b\u0001\u001a\u00020C2\u0006\u0010F\u001a\u00020\u0019H&J\u0013\u0010\u008c\u0001\u001a\u00020C2\b\u0010_\u001a\u0004\u0018\u00010cH&J\u0011\u0010\u008d\u0001\u001a\u00020C2\u0006\u0010_\u001a\u00020cH&J\u0015\u0010\u008e\u0001\u001a\u0004\u0018\u00010]2\b\u0010\u008f\u0001\u001a\u00030\u0090\u0001H&J\t\u0010\u0091\u0001\u001a\u00020CH&J\"\u0010\u0092\u0001\u001a\u00020C2\u0006\u0010_\u001a\u00020\u00192\u0006\u0010e\u001a\u00020\u00192\u0007\u0010\u0093\u0001\u001a\u00020\u0019H&J\u0015\u0010\u0094\u0001\u001a\u0004\u0018\u00010]2\b\u0010\u0095\u0001\u001a\u00030\u0090\u0001H&J\u0012\u0010\u0096\u0001\u001a\u00020C2\u0007\u0010\u0097\u0001\u001a\u00020\u0019H&J-\u0010\u0096\u0001\u001a\u00020C2\u0007\u0010\u0098\u0001\u001a\u00020\u00192\u0007\u0010\u0099\u0001\u001a\u00020\u00112\u0010\u0010\u009a\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u009b\u0001H&J\u0015\u0010\u009c\u0001\u001a\u00020C2\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009e\u0001H&J\u0011\u0010\u009f\u0001\u001a\u00020C2\u0006\u0010_\u001a\u00020\u0011H&J3\u0010 \u0001\u001a\u00020C2\b\u0010_\u001a\u0004\u0018\u00010\u00192\b\u0010e\u001a\u0004\u0018\u00010\u00192\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010¡\u0001\u001a\u0004\u0018\u00010\u0019H&J\u0012\u0010¢\u0001\u001a\u00020C2\u0007\u0010£\u0001\u001a\u00020\tH&J\u0011\u0010¤\u0001\u001a\u00020C2\u0006\u0010_\u001a\u00020\u0011H&J\u0012\u0010¥\u0001\u001a\u00020C2\u0007\u0010¦\u0001\u001a\u00020\u0011H&J\u0015\u0010§\u0001\u001a\u00020C2\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010¨\u0001H&J\u0015\u0010©\u0001\u001a\u00020C2\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010ª\u0001H&J\u0019\u0010«\u0001\u001a\u00020C2\u0006\u0010_\u001a\u00020\t2\u0006\u0010e\u001a\u00020\u0011H&J\u001b\u0010¬\u0001\u001a\u00020C2\u0007\u0010\u00ad\u0001\u001a\u00020\u00112\u0007\u0010®\u0001\u001a\u00020\u0011H&J\u0012\u0010¯\u0001\u001a\u00020C2\u0007\u0010°\u0001\u001a\u00020\tH&J\u0011\u0010±\u0001\u001a\u00020C2\u0006\u0010_\u001a\u00020\u0011H&J\t\u0010²\u0001\u001a\u00020CH&J\t\u0010³\u0001\u001a\u00020\u0011H&J\t\u0010´\u0001\u001a\u00020\u0011H&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\u0011X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0016\u001a\u00020\u0011X¦\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u0012\u0010\u001e\u001a\u00020\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012R\u0012\u0010 \u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u0012\u0010\"\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0012\u0010&\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u0004\u0018\u00010\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u001bR\u0014\u0010,\u001a\u0004\u0018\u00010\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u001bR\u0014\u0010.\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u000bR\u0012\u00100\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u000bR\u001a\u00102\u001a\u0004\u0018\u000103X¦\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0012\u00108\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u000bR\u0012\u0010:\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u000bR\u001a\u0010<\u001a\u0004\u0018\u00010=X¦\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006¶\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/webview/IWebView;", "Lcom/finogeeks/lib/applet/jsbridge/IJSBridgeEventSender;", "certificate", "Landroid/net/http/SslCertificate;", "getCertificate", "()Landroid/net/http/SslCertificate;", "setCertificate", "(Landroid/net/http/SslCertificate;)V", "contentHeight", "", "getContentHeight", "()I", "favicon", "Landroid/graphics/Bitmap;", "getFavicon", "()Landroid/graphics/Bitmap;", "isDestroyed", "", "()Z", "setDestroyed", "(Z)V", "isPrivateBrowsingEnabled", "isWebViewShouldBeTouched", "setWebViewShouldBeTouched", "originalUrl", "", "getOriginalUrl", "()Ljava/lang/String;", "progress", "getProgress", "rendererPriorityWaivedWhenNotVisible", "getRendererPriorityWaivedWhenNotVisible", "rendererRequestedPriority", "getRendererRequestedPriority", "scale", "", "getScale", "()F", "settings", "Landroid/webkit/WebSettings;", "getSettings", "()Landroid/webkit/WebSettings;", ProtocolActivity.EXTRA_TITLE, "getTitle", ImagesContract.URL, "getUrl", "viewId", "getViewId", "visibleTitleHeight", "getVisibleTitleHeight", "webChromeClient", "Lcom/finogeeks/lib/applet/webview/WebChromeClient;", "getWebChromeClient", "()Lcom/finogeeks/lib/applet/webview/WebChromeClient;", "setWebChromeClient", "(Lcom/finogeeks/lib/applet/webview/WebChromeClient;)V", "webScrollX", "getWebScrollX", "webScrollY", "getWebScrollY", "webViewClient", "Lcom/finogeeks/lib/applet/webview/WebViewClient;", "getWebViewClient", "()Lcom/finogeeks/lib/applet/webview/WebViewClient;", "setWebViewClient", "(Lcom/finogeeks/lib/applet/webview/WebViewClient;)V", "addJavascriptInterface", "", "obj", "", "interfaceName", "addToInnerView", "view", "Landroid/view/View;", "params", "Landroid/view/ViewGroup$LayoutParams;", "width", "height", "canGoBack", "canGoBackOrForward", "steps", "canGoForward", "canZoomIn", "canZoomOut", "capturePicture", "Landroid/graphics/Picture;", "clearCache", "includeDiskFiles", "clearFormData", "clearHistory", "clearSslPreferences", "clearView", "copyBackForwardList", "Landroid/webkit/WebBackForwardList;", "createPrintDocumentAdapter", "var1", "destroy", "documentHasImages", "response", "Landroid/os/Message;", "flingScroll", "var2", "freeMemory", "getHttpAuthUsernamePassword", "", "(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "getInnerView", "getWebView", "goBack", "goBackOrForward", "goForward", "hitTestResult", "Lcom/finogeeks/lib/applet/webview/HitTestResult;", "invokeZoomPicker", "isTbsWebView", "isUseX5Core", "loadData", "data", "mimeType", w9.n, "loadDataWithBaseURL", "baseUrl", "historyUrl", "loadUrl", "extraHeaders", "", "onPause", "onResume", "overlayHorizontalScrollbar", "overlayVerticalScrollbar", "pageDown", "bottom", "pageUp", "top", "pauseTimers", "postUrl", "postData", "", "reload", "removeJavascriptInterface", "requestFocusNodeHref", "requestImageRef", "restoreState", "inState", "Landroid/os/Bundle;", "resumeTimers", "savePassword", "var3", "saveState", "outState", "saveWebArchive", "filename", "basename", "autoname", "callback", "Landroid/webkit/ValueCallback;", "setDownloadListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/webkit/DownloadListener;", "setHorizontalScrollbarOverlay", "setHttpAuthUsernamePassword", "var4", "setInitialScale", "scaleInPercent", "setMapTrackballToArrowKeys", "setNetworkAvailable", "networkUp", "setOnScrollListener", "Lcom/finogeeks/lib/applet/webview/IWebView$OnScrollListener;", "setPictureListener", "Landroid/webkit/WebView$PictureListener;", "setRendererPriorityPolicy", "setScrollBarEnabled", "horizontalEnabled", "verticalEnabled", "setScrollBarStyle", "style", "setVerticalScrollbarOverlay", "stopLoading", "zoomIn", "zoomOut", "OnScrollListener", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IWebView extends IJSBridgeEventSender {

    /* JADX INFO: compiled from: IWebView.kt */
    public static final class a {
        public static int a(IWebView iWebView) {
            return iWebView.hashCode();
        }

        public static void a(IWebView iWebView, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            IJSBridgeEventSender.a.a(iWebView, str, str2, num, valueCallback);
        }

        public static void b(IWebView iWebView, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            IJSBridgeEventSender.a.b(iWebView, str, str2, num, valueCallback);
        }

        public static void c(IWebView iWebView, String str, String str2, Integer num, ValueCallback<String> valueCallback) {
            IJSBridgeEventSender.a.c(iWebView, str, str2, num, valueCallback);
        }
    }

    /* JADX INFO: compiled from: IWebView.kt */
    public interface b {
        void onScrollChanged(int i, int i2, int i3, int i4);
    }

    void addJavascriptInterface(Object obj, String interfaceName);

    void addToInnerView(View view, int width, int height);

    void addToInnerView(View view, ViewGroup.LayoutParams params);

    boolean canGoBack();

    boolean canGoBackOrForward(int steps);

    boolean canGoForward();

    boolean canZoomIn();

    boolean canZoomOut();

    Picture capturePicture();

    void clearCache(boolean includeDiskFiles);

    void clearFormData();

    void clearHistory();

    void clearSslPreferences();

    void clearView();

    WebBackForwardList copyBackForwardList();

    Object createPrintDocumentAdapter(String var1);

    void destroy();

    void documentHasImages(Message response);

    void flingScroll(int var1, int var2);

    void freeMemory();

    SslCertificate getCertificate();

    int getContentHeight();

    Bitmap getFavicon();

    String[] getHttpAuthUsernamePassword(String var1, String var2);

    View getInnerView();

    String getOriginalUrl();

    int getProgress();

    boolean getRendererPriorityWaivedWhenNotVisible();

    int getRendererRequestedPriority();

    float getScale();

    WebSettings getSettings();

    String getTitle();

    String getUrl();

    int getViewId();

    int getVisibleTitleHeight();

    WebChromeClient getWebChromeClient();

    int getWebScrollX();

    int getWebScrollY();

    /* JADX INFO: renamed from: getWebView */
    View mo229getWebView();

    WebViewClient getWebViewClient();

    void goBack();

    void goBackOrForward(int steps);

    void goForward();

    com.finogeeks.lib.applet.webview.a hitTestResult();

    void invokeZoomPicker();

    boolean isDestroyed();

    boolean isPrivateBrowsingEnabled();

    boolean isTbsWebView();

    boolean isUseX5Core();

    boolean isWebViewShouldBeTouched();

    void loadData(String data, String mimeType, String encoding);

    void loadDataWithBaseURL(String baseUrl, String data, String mimeType, String encoding, String historyUrl);

    void loadUrl(String url);

    void loadUrl(String url, Map<String, String> extraHeaders);

    void onPause();

    void onResume();

    boolean overlayHorizontalScrollbar();

    boolean overlayVerticalScrollbar();

    boolean pageDown(boolean bottom);

    boolean pageUp(boolean top);

    void pauseTimers();

    void postUrl(String url, byte[] postData);

    void reload();

    void removeJavascriptInterface(String interfaceName);

    void requestFocusNodeHref(Message var1);

    void requestImageRef(Message var1);

    WebBackForwardList restoreState(Bundle inState);

    void resumeTimers();

    void savePassword(String var1, String var2, String var3);

    WebBackForwardList saveState(Bundle outState);

    void saveWebArchive(String filename);

    void saveWebArchive(String basename, boolean autoname, ValueCallback<String> callback);

    void setCertificate(SslCertificate sslCertificate);

    void setDestroyed(boolean z);

    void setDownloadListener(DownloadListener listener);

    void setHorizontalScrollbarOverlay(boolean var1);

    void setHttpAuthUsernamePassword(String var1, String var2, String var3, String var4);

    void setInitialScale(int scaleInPercent);

    void setMapTrackballToArrowKeys(boolean var1);

    void setNetworkAvailable(boolean networkUp);

    void setOnScrollListener(b bVar);

    void setPictureListener(android.webkit.WebView.PictureListener listener);

    void setRendererPriorityPolicy(int var1, boolean var2);

    void setScrollBarEnabled(boolean horizontalEnabled, boolean verticalEnabled);

    void setScrollBarStyle(int style);

    void setVerticalScrollbarOverlay(boolean var1);

    void setWebChromeClient(WebChromeClient webChromeClient);

    void setWebViewClient(WebViewClient webViewClient);

    void setWebViewShouldBeTouched(boolean z);

    void stopLoading();

    boolean zoomIn();

    boolean zoomOut();
}

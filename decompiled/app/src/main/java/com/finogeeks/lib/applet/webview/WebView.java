package com.finogeeks.lib.applet.webview;

import android.content.Context;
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
import android.widget.FrameLayout;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.huawei.hms.network.embedded.w9;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u0000 Ë\u00012\u00020\u00012\u00020\u0002:\u0002Ë\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0002\u0010\fJ\u0019\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020&H\u0096\u0001J\u0019\u0010T\u001a\u00020P2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020XH\u0096\u0001J!\u0010T\u001a\u00020P2\u0006\u0010U\u001a\u00020V2\u0006\u0010Y\u001a\u00020\u00142\u0006\u0010Z\u001a\u00020\u0014H\u0096\u0001J\t\u0010[\u001a\u00020\bH\u0096\u0001J\u0011\u0010\\\u001a\u00020\b2\u0006\u0010]\u001a\u00020\u0014H\u0096\u0001J\t\u0010^\u001a\u00020\bH\u0096\u0001J\t\u0010_\u001a\u00020\bH\u0096\u0001J\t\u0010`\u001a\u00020\bH\u0096\u0001J\u000b\u0010a\u001a\u0004\u0018\u00010bH\u0096\u0001J\u0011\u0010c\u001a\u00020P2\u0006\u0010d\u001a\u00020\bH\u0096\u0001J\t\u0010e\u001a\u00020PH\u0096\u0001J\t\u0010f\u001a\u00020PH\u0096\u0001J\t\u0010g\u001a\u00020PH\u0096\u0001J\t\u0010h\u001a\u00020PH\u0096\u0001J\t\u0010i\u001a\u00020jH\u0096\u0001J\u0013\u0010k\u001a\u0004\u0018\u00010R2\u0006\u0010l\u001a\u00020&H\u0096\u0001J\t\u0010m\u001a\u00020PH\u0096\u0001J\u0011\u0010n\u001a\u00020P2\u0006\u0010o\u001a\u00020pH\u0096\u0001J#\u0010q\u001a\u00020P2\u0006\u0010r\u001a\u00020&2\u0010\u0010s\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010tH\u0096\u0001J\u0019\u0010u\u001a\u00020P2\u0006\u0010l\u001a\u00020\u00142\u0006\u0010v\u001a\u00020\u0014H\u0096\u0001J\t\u0010w\u001a\u00020PH\u0096\u0001J*\u0010x\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010y2\b\u0010l\u001a\u0004\u0018\u00010&2\b\u0010v\u001a\u0004\u0018\u00010&H\u0096\u0001¢\u0006\u0002\u0010zJ\t\u0010{\u001a\u00020VH\u0096\u0001J\t\u0010|\u001a\u00020VH\u0096\u0001J\t\u0010}\u001a\u00020PH\u0096\u0001J\u0011\u0010~\u001a\u00020P2\u0006\u0010]\u001a\u00020\u0014H\u0096\u0001J\t\u0010\u007f\u001a\u00020PH\u0096\u0001J\u000b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0096\u0001J\t\u0010\u0082\u0001\u001a\u00020PH\u0002J\n\u0010\u0083\u0001\u001a\u00020PH\u0096\u0001J\n\u0010\u0084\u0001\u001a\u00020\bH\u0096\u0001J\n\u0010\u0085\u0001\u001a\u00020\bH\u0096\u0001J)\u0010\u0086\u0001\u001a\u00020P2\u0007\u0010\u0087\u0001\u001a\u00020&2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010&2\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010&H\u0096\u0001J?\u0010\u008a\u0001\u001a\u00020P2\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010&2\u0007\u0010\u0087\u0001\u001a\u00020&2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010&2\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010&2\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010&H\u0096\u0001J\u0012\u0010\u008d\u0001\u001a\u00020P2\u0006\u00109\u001a\u00020&H\u0096\u0001J(\u0010\u008d\u0001\u001a\u00020P2\u0006\u00109\u001a\u00020&2\u0014\u0010\u008e\u0001\u001a\u000f\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0\u008f\u0001H\u0096\u0001J\n\u0010\u0090\u0001\u001a\u00020PH\u0096\u0001J\n\u0010\u0091\u0001\u001a\u00020PH\u0096\u0001J\n\u0010\u0092\u0001\u001a\u00020\bH\u0096\u0001J\n\u0010\u0093\u0001\u001a\u00020\bH\u0096\u0001J\u0013\u0010\u0094\u0001\u001a\u00020\b2\u0007\u0010\u0095\u0001\u001a\u00020\bH\u0096\u0001J\u0013\u0010\u0096\u0001\u001a\u00020\b2\u0007\u0010\u0097\u0001\u001a\u00020\bH\u0096\u0001J\n\u0010\u0098\u0001\u001a\u00020PH\u0096\u0001J\u001c\u0010\u0099\u0001\u001a\u00020P2\u0006\u00109\u001a\u00020&2\b\u0010\u009a\u0001\u001a\u00030\u009b\u0001H\u0096\u0001J\n\u0010\u009c\u0001\u001a\u00020PH\u0096\u0001J\u0012\u0010\u009d\u0001\u001a\u00020P2\u0006\u0010S\u001a\u00020&H\u0096\u0001J\u0014\u0010\u009e\u0001\u001a\u00020P2\b\u0010l\u001a\u0004\u0018\u00010pH\u0096\u0001J\u0012\u0010\u009f\u0001\u001a\u00020P2\u0006\u0010l\u001a\u00020pH\u0096\u0001J\u0016\u0010 \u0001\u001a\u0004\u0018\u00010j2\b\u0010¡\u0001\u001a\u00030¢\u0001H\u0096\u0001J\n\u0010£\u0001\u001a\u00020PH\u0096\u0001J#\u0010¤\u0001\u001a\u00020P2\u0006\u0010l\u001a\u00020&2\u0006\u0010v\u001a\u00020&2\u0007\u0010¥\u0001\u001a\u00020&H\u0096\u0001J\u0016\u0010¦\u0001\u001a\u0004\u0018\u00010j2\b\u0010§\u0001\u001a\u00030¢\u0001H\u0096\u0001J\u0013\u0010¨\u0001\u001a\u00020P2\u0007\u0010©\u0001\u001a\u00020&H\u0096\u0001J-\u0010¨\u0001\u001a\u00020P2\u0007\u0010ª\u0001\u001a\u00020&2\u0007\u0010«\u0001\u001a\u00020\b2\u000f\u0010¬\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0tH\u0096\u0001JA\u0010\u00ad\u0001\u001a\u00020P2\t\u0010®\u0001\u001a\u0004\u0018\u00010&2\b\u0010W\u001a\u0004\u0018\u00010&2\b\u0010;\u001a\u0004\u0018\u00010\u00142\u0010\u0010s\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010tH\u0096\u0001¢\u0006\u0003\u0010¯\u0001JA\u0010°\u0001\u001a\u00020P2\t\u0010®\u0001\u001a\u0004\u0018\u00010&2\b\u0010W\u001a\u0004\u0018\u00010&2\b\u0010;\u001a\u0004\u0018\u00010\u00142\u0010\u0010s\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010tH\u0096\u0001¢\u0006\u0003\u0010¯\u0001JA\u0010±\u0001\u001a\u00020P2\t\u0010®\u0001\u001a\u0004\u0018\u00010&2\b\u0010W\u001a\u0004\u0018\u00010&2\b\u0010;\u001a\u0004\u0018\u00010\u00142\u0010\u0010s\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010tH\u0096\u0001¢\u0006\u0003\u0010¯\u0001J\u0016\u0010²\u0001\u001a\u00020P2\n\u0010³\u0001\u001a\u0005\u0018\u00010´\u0001H\u0096\u0001J\u0012\u0010µ\u0001\u001a\u00020P2\u0006\u0010l\u001a\u00020\bH\u0096\u0001J4\u0010¶\u0001\u001a\u00020P2\b\u0010l\u001a\u0004\u0018\u00010&2\b\u0010v\u001a\u0004\u0018\u00010&2\t\u0010¥\u0001\u001a\u0004\u0018\u00010&2\t\u0010·\u0001\u001a\u0004\u0018\u00010&H\u0096\u0001J\u0013\u0010¸\u0001\u001a\u00020P2\u0007\u0010¹\u0001\u001a\u00020\u0014H\u0096\u0001J\u0012\u0010º\u0001\u001a\u00020P2\u0006\u0010l\u001a\u00020\bH\u0096\u0001J\u0013\u0010»\u0001\u001a\u00020P2\u0007\u0010¼\u0001\u001a\u00020\bH\u0096\u0001J\u0016\u0010½\u0001\u001a\u00020P2\n\u0010³\u0001\u001a\u0005\u0018\u00010¾\u0001H\u0096\u0001J\u0016\u0010¿\u0001\u001a\u00020P2\n\u0010³\u0001\u001a\u0005\u0018\u00010À\u0001H\u0096\u0001J\u001a\u0010Á\u0001\u001a\u00020P2\u0006\u0010l\u001a\u00020\u00142\u0006\u0010v\u001a\u00020\bH\u0096\u0001J\u001c\u0010Â\u0001\u001a\u00020P2\u0007\u0010Ã\u0001\u001a\u00020\b2\u0007\u0010Ä\u0001\u001a\u00020\bH\u0096\u0001J\u0012\u0010Å\u0001\u001a\u00020P2\u0007\u0010Æ\u0001\u001a\u00020\u0014H\u0016J\u0012\u0010Ç\u0001\u001a\u00020P2\u0006\u0010l\u001a\u00020\bH\u0096\u0001J\n\u0010È\u0001\u001a\u00020PH\u0096\u0001J\n\u0010É\u0001\u001a\u00020\bH\u0096\u0001J\n\u0010Ê\u0001\u001a\u00020\bH\u0096\u0001R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u000f¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0012\u0010\u0013\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\bX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u00020\bX\u0096\u000f¢\u0006\f\u001a\u0004\b\u001f\u0010\u001e\"\u0004\b \u0010!R\u0012\u0010\"\u001a\u00020\bX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u0018\u0010#\u001a\u00020\bX\u0096\u000f¢\u0006\f\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010!R\u0014\u0010%\u001a\u0004\u0018\u00010&X\u0096\u0005¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0012\u0010)\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\b*\u0010\u0016R\u0012\u0010+\u001a\u00020\bX\u0096\u0005¢\u0006\u0006\u001a\u0004\b,\u0010\u001eR\u0012\u0010-\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\b.\u0010\u0016R\u0012\u0010/\u001a\u000200X\u0096\u0005¢\u0006\u0006\u001a\u0004\b1\u00102R\u0012\u00103\u001a\u000204X\u0096\u0005¢\u0006\u0006\u001a\u0004\b5\u00106R\u0014\u00107\u001a\u0004\u0018\u00010&X\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u0010(R\u0014\u00109\u001a\u0004\u0018\u00010&X\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u0010(R\u0014\u0010;\u001a\u00020\u00148VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b<\u0010\u0016R\u0012\u0010=\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\b>\u0010\u0016R\u001a\u0010?\u001a\u0004\u0018\u00010@X\u0096\u000f¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0012\u0010E\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\bF\u0010\u0016R\u0012\u0010G\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\bH\u0010\u0016R\u000e\u0010\u000b\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010I\u001a\u0004\u0018\u00010JX\u0096\u000f¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010N¨\u0006Ì\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/webview/WebView;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/webview/IWebView;", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "forShowComponent", "", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "webView", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/client/FinAppConfig;ZLcom/finogeeks/lib/applet/client/FinAppInfo;Lcom/finogeeks/lib/applet/webview/IWebView;)V", "certificate", "Landroid/net/http/SslCertificate;", "getCertificate", "()Landroid/net/http/SslCertificate;", "setCertificate", "(Landroid/net/http/SslCertificate;)V", "contentHeight", "", "getContentHeight", "()I", "favicon", "Landroid/graphics/Bitmap;", "getFavicon", "()Landroid/graphics/Bitmap;", "getFinAppInfo", "()Lcom/finogeeks/lib/applet/client/FinAppInfo;", "getForShowComponent", "()Z", "isDestroyed", "setDestroyed", "(Z)V", "isPrivateBrowsingEnabled", "isWebViewShouldBeTouched", "setWebViewShouldBeTouched", "originalUrl", "", "getOriginalUrl", "()Ljava/lang/String;", "progress", "getProgress", "rendererPriorityWaivedWhenNotVisible", "getRendererPriorityWaivedWhenNotVisible", "rendererRequestedPriority", "getRendererRequestedPriority", "scale", "", "getScale", "()F", "settings", "Landroid/webkit/WebSettings;", "getSettings", "()Landroid/webkit/WebSettings;", ProtocolActivity.EXTRA_TITLE, "getTitle", ImagesContract.URL, "getUrl", "viewId", "getViewId", "visibleTitleHeight", "getVisibleTitleHeight", "webChromeClient", "Lcom/finogeeks/lib/applet/webview/WebChromeClient;", "getWebChromeClient", "()Lcom/finogeeks/lib/applet/webview/WebChromeClient;", "setWebChromeClient", "(Lcom/finogeeks/lib/applet/webview/WebChromeClient;)V", "webScrollX", "getWebScrollX", "webScrollY", "getWebScrollY", "webViewClient", "Lcom/finogeeks/lib/applet/webview/WebViewClient;", "getWebViewClient", "()Lcom/finogeeks/lib/applet/webview/WebViewClient;", "setWebViewClient", "(Lcom/finogeeks/lib/applet/webview/WebViewClient;)V", "addJavascriptInterface", "", "obj", "", "interfaceName", "addToInnerView", "view", "Landroid/view/View;", "params", "Landroid/view/ViewGroup$LayoutParams;", "width", "height", "canGoBack", "canGoBackOrForward", "steps", "canGoForward", "canZoomIn", "canZoomOut", "capturePicture", "Landroid/graphics/Picture;", "clearCache", "includeDiskFiles", "clearFormData", "clearHistory", "clearSslPreferences", "clearView", "copyBackForwardList", "Landroid/webkit/WebBackForwardList;", "createPrintDocumentAdapter", "var1", "destroy", "documentHasImages", "response", "Landroid/os/Message;", "executeJavaScript", "script", "valueCallback", "Landroid/webkit/ValueCallback;", "flingScroll", "var2", "freeMemory", "getHttpAuthUsernamePassword", "", "(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "getInnerView", "getWebView", "goBack", "goBackOrForward", "goForward", "hitTestResult", "Lcom/finogeeks/lib/applet/webview/HitTestResult;", "initWebView", "invokeZoomPicker", "isTbsWebView", "isUseX5Core", "loadData", "data", "mimeType", w9.n, "loadDataWithBaseURL", "baseUrl", "historyUrl", "loadUrl", "extraHeaders", "", "onPause", "onResume", "overlayHorizontalScrollbar", "overlayVerticalScrollbar", "pageDown", "bottom", "pageUp", "top", "pauseTimers", "postUrl", "postData", "", "reload", "removeJavascriptInterface", "requestFocusNodeHref", "requestImageRef", "restoreState", "inState", "Landroid/os/Bundle;", "resumeTimers", "savePassword", "var3", "saveState", "outState", "saveWebArchive", "filename", "basename", "autoname", "callback", "sendToPageJSBridge", "event", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Landroid/webkit/ValueCallback;)V", "sendToServiceJSBridge", "sendToWebJSBridge", "setDownloadListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/webkit/DownloadListener;", "setHorizontalScrollbarOverlay", "setHttpAuthUsernamePassword", "var4", "setInitialScale", "scaleInPercent", "setMapTrackballToArrowKeys", "setNetworkAvailable", "networkUp", "setOnScrollListener", "Lcom/finogeeks/lib/applet/webview/IWebView$OnScrollListener;", "setPictureListener", "Landroid/webkit/WebView$PictureListener;", "setRendererPriorityPolicy", "setScrollBarEnabled", "horizontalEnabled", "verticalEnabled", "setScrollBarStyle", "style", "setVerticalScrollbarOverlay", "stopLoading", "zoomIn", "zoomOut", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class WebView extends FrameLayout implements IWebView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static Boolean setDebuggingEnabled;
    private HashMap _$_findViewCache;
    private final FinAppInfo finAppInfo;
    private final boolean forShowComponent;
    private final IWebView webView;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.WebView$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WebView.kt */
    public static final class Companion {
        private Companion() {
        }

        public final void a(boolean z, String suffix) {
            Intrinsics.checkParameterIsNotNull(suffix, "suffix");
            if (z || !b.a.a()) {
                android.webkit.WebView.setDataDirectorySuffix(suffix);
                return;
            }
            try {
                com.tencent.smtt.sdk.WebView.setDataDirectorySuffix(suffix);
            } catch (Exception e) {
                FLog.w("WebView", "setDataDirectorySuffix error", e);
                android.webkit.WebView.setDataDirectorySuffix(suffix);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(boolean z) {
            if (Intrinsics.areEqual(WebView.setDebuggingEnabled, Boolean.valueOf(z))) {
                return;
            }
            WebView.setDebuggingEnabled = Boolean.valueOf(z);
            if (b.a.a()) {
                com.tencent.smtt.sdk.WebView.setWebContentsDebuggingEnabled(z);
            } else {
                android.webkit.WebView.setWebContentsDebuggingEnabled(z);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WebView(Context context, FinAppConfig finAppConfig, boolean z, FinAppInfo finAppInfo, IWebView iWebView, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 16) != 0) {
            iWebView = WebViewFactory.a.a(context, b.a.a(context, Boolean.valueOf(finAppConfig.isDisableTbs()), finAppInfo != null ? finAppInfo.isDisableTbs() : null), finAppConfig, z, finAppInfo);
        }
        this(context, finAppConfig, z, finAppInfo, iWebView);
    }

    private final void initWebView() {
        addView(mo229getWebView(), -1, -1);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void addJavascriptInterface(Object obj, String interfaceName) {
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        Intrinsics.checkParameterIsNotNull(interfaceName, "interfaceName");
        this.webView.addJavascriptInterface(obj, interfaceName);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void addToInnerView(View view, int width, int height) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.webView.addToInnerView(view, width, height);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void addToInnerView(View view, ViewGroup.LayoutParams params) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(params, "params");
        this.webView.addToInnerView(view, params);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean canGoBack() {
        return this.webView.canGoBack();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean canGoBackOrForward(int steps) {
        return this.webView.canGoBackOrForward(steps);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean canGoForward() {
        return this.webView.canGoForward();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean canZoomIn() {
        return this.webView.canZoomIn();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean canZoomOut() {
        return this.webView.canZoomOut();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public Picture capturePicture() {
        return this.webView.capturePicture();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void clearCache(boolean includeDiskFiles) {
        this.webView.clearCache(includeDiskFiles);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void clearFormData() {
        this.webView.clearFormData();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void clearHistory() {
        this.webView.clearHistory();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void clearSslPreferences() {
        this.webView.clearSslPreferences();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void clearView() {
        this.webView.clearView();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public WebBackForwardList copyBackForwardList() {
        return this.webView.copyBackForwardList();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public Object createPrintDocumentAdapter(String var1) {
        Intrinsics.checkParameterIsNotNull(var1, "var1");
        return this.webView.createPrintDocumentAdapter(var1);
    }

    public void destroy() {
        this.webView.destroy();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void documentHasImages(Message response) {
        Intrinsics.checkParameterIsNotNull(response, "response");
        this.webView.documentHasImages(response);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSExecutor
    public void executeJavaScript(String script, ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(script, "script");
        this.webView.executeJavaScript(script, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void flingScroll(int var1, int var2) {
        this.webView.flingScroll(var1, var2);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void freeMemory() {
        this.webView.freeMemory();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public SslCertificate getCertificate() {
        return this.webView.getCertificate();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getContentHeight() {
        return this.webView.getContentHeight();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public Bitmap getFavicon() {
        return this.webView.getFavicon();
    }

    public final FinAppInfo getFinAppInfo() {
        return this.finAppInfo;
    }

    protected final boolean getForShowComponent() {
        return this.forShowComponent;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public String[] getHttpAuthUsernamePassword(String var1, String var2) {
        return this.webView.getHttpAuthUsernamePassword(var1, var2);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public View getInnerView() {
        return this.webView.getInnerView();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public String getOriginalUrl() {
        return this.webView.getOriginalUrl();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getProgress() {
        return this.webView.getProgress();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean getRendererPriorityWaivedWhenNotVisible() {
        return this.webView.getRendererPriorityWaivedWhenNotVisible();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getRendererRequestedPriority() {
        return this.webView.getRendererRequestedPriority();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public float getScale() {
        return this.webView.getScale();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public WebSettings getSettings() {
        return this.webView.getSettings();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public String getTitle() {
        return this.webView.getTitle();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public String getUrl() {
        return this.webView.getUrl();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getViewId() {
        return this.webView.getViewId();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getVisibleTitleHeight() {
        return this.webView.getVisibleTitleHeight();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public WebChromeClient getWebChromeClient() {
        return this.webView.getWebChromeClient();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getWebScrollX() {
        return this.webView.getWebScrollX();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getWebScrollY() {
        return this.webView.getWebScrollY();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    /* JADX INFO: renamed from: getWebView */
    public View mo229getWebView() {
        return this.webView.mo229getWebView();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public WebViewClient getWebViewClient() {
        return this.webView.getWebViewClient();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void goBack() {
        this.webView.goBack();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void goBackOrForward(int steps) {
        this.webView.goBackOrForward(steps);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void goForward() {
        this.webView.goForward();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public a hitTestResult() {
        return this.webView.hitTestResult();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void invokeZoomPicker() {
        this.webView.invokeZoomPicker();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean isDestroyed() {
        return this.webView.isDestroyed();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean isPrivateBrowsingEnabled() {
        return this.webView.isPrivateBrowsingEnabled();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean isTbsWebView() {
        return this.webView.isTbsWebView();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean isUseX5Core() {
        return this.webView.isUseX5Core();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean isWebViewShouldBeTouched() {
        return this.webView.isWebViewShouldBeTouched();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void loadData(String data, String mimeType, String encoding) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.webView.loadData(data, mimeType, encoding);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void loadDataWithBaseURL(String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.webView.loadDataWithBaseURL(baseUrl, data, mimeType, encoding, historyUrl);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void loadUrl(String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        this.webView.loadUrl(url);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void loadUrl(String url, Map<String, String> extraHeaders) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(extraHeaders, "extraHeaders");
        this.webView.loadUrl(url, extraHeaders);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void onPause() {
        this.webView.onPause();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void onResume() {
        this.webView.onResume();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean overlayHorizontalScrollbar() {
        return this.webView.overlayHorizontalScrollbar();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean overlayVerticalScrollbar() {
        return this.webView.overlayVerticalScrollbar();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean pageDown(boolean bottom) {
        return this.webView.pageDown(bottom);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean pageUp(boolean top) {
        return this.webView.pageUp(top);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void pauseTimers() {
        this.webView.pauseTimers();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void postUrl(String url, byte[] postData) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(postData, "postData");
        this.webView.postUrl(url, postData);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void reload() {
        this.webView.reload();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void removeJavascriptInterface(String interfaceName) {
        Intrinsics.checkParameterIsNotNull(interfaceName, "interfaceName");
        this.webView.removeJavascriptInterface(interfaceName);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void requestFocusNodeHref(Message var1) {
        this.webView.requestFocusNodeHref(var1);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void requestImageRef(Message var1) {
        Intrinsics.checkParameterIsNotNull(var1, "var1");
        this.webView.requestImageRef(var1);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public WebBackForwardList restoreState(Bundle inState) {
        Intrinsics.checkParameterIsNotNull(inState, "inState");
        return this.webView.restoreState(inState);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void resumeTimers() {
        this.webView.resumeTimers();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void savePassword(String var1, String var2, String var3) {
        Intrinsics.checkParameterIsNotNull(var1, "var1");
        Intrinsics.checkParameterIsNotNull(var2, "var2");
        Intrinsics.checkParameterIsNotNull(var3, "var3");
        this.webView.savePassword(var1, var2, var3);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public WebBackForwardList saveState(Bundle outState) {
        Intrinsics.checkParameterIsNotNull(outState, "outState");
        return this.webView.saveState(outState);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void saveWebArchive(String filename) {
        Intrinsics.checkParameterIsNotNull(filename, "filename");
        this.webView.saveWebArchive(filename);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void saveWebArchive(String basename, boolean autoname, ValueCallback<String> callback) {
        Intrinsics.checkParameterIsNotNull(basename, "basename");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.webView.saveWebArchive(basename, autoname, callback);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToPageJSBridge(String event, String params, Integer viewId, ValueCallback<String> valueCallback) {
        this.webView.sendToPageJSBridge(event, params, viewId, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToServiceJSBridge(String event, String params, Integer viewId, ValueCallback<String> valueCallback) {
        this.webView.sendToServiceJSBridge(event, params, viewId, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToWebJSBridge(String event, String params, Integer viewId, ValueCallback<String> valueCallback) {
        this.webView.sendToWebJSBridge(event, params, viewId, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setCertificate(SslCertificate sslCertificate) {
        this.webView.setCertificate(sslCertificate);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setDestroyed(boolean z) {
        this.webView.setDestroyed(z);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setDownloadListener(DownloadListener listener) {
        this.webView.setDownloadListener(listener);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setHorizontalScrollbarOverlay(boolean var1) {
        this.webView.setHorizontalScrollbarOverlay(var1);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setHttpAuthUsernamePassword(String var1, String var2, String var3, String var4) {
        this.webView.setHttpAuthUsernamePassword(var1, var2, var3, var4);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setInitialScale(int scaleInPercent) {
        this.webView.setInitialScale(scaleInPercent);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setMapTrackballToArrowKeys(boolean var1) {
        this.webView.setMapTrackballToArrowKeys(var1);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setNetworkAvailable(boolean networkUp) {
        this.webView.setNetworkAvailable(networkUp);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setOnScrollListener(IWebView.b bVar) {
        this.webView.setOnScrollListener(bVar);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setPictureListener(android.webkit.WebView.PictureListener listener) {
        this.webView.setPictureListener(listener);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setRendererPriorityPolicy(int var1, boolean var2) {
        this.webView.setRendererPriorityPolicy(var1, var2);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setScrollBarEnabled(boolean horizontalEnabled, boolean verticalEnabled) {
        this.webView.setScrollBarEnabled(horizontalEnabled, verticalEnabled);
    }

    @Override // android.view.View, com.finogeeks.lib.applet.webview.IWebView
    public void setScrollBarStyle(int style) {
        this.webView.setScrollBarStyle(style);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setVerticalScrollbarOverlay(boolean var1) {
        this.webView.setVerticalScrollbarOverlay(var1);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.webView.setWebChromeClient(webChromeClient);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setWebViewClient(WebViewClient webViewClient) {
        this.webView.setWebViewClient(webViewClient);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setWebViewShouldBeTouched(boolean z) {
        this.webView.setWebViewShouldBeTouched(z);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void stopLoading() {
        this.webView.stopLoading();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean zoomIn() {
        return this.webView.zoomIn();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean zoomOut() {
        return this.webView.zoomOut();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebView(Context context, FinAppConfig finAppConfig, boolean z, FinAppInfo finAppInfo, IWebView webView) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        this.forShowComponent = z;
        this.finAppInfo = finAppInfo;
        this.webView = webView;
        initWebView();
        if (finAppConfig.isDebugMode()) {
            INSTANCE.a(true);
        }
    }
}

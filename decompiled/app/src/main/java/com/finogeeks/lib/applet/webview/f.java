package com.finogeeks.lib.applet.webview;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebSettingsExtension;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TbsWebView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0007*\u00020\b\u001a\n\u0010\t\u001a\u00020\n*\u00020\u000b\u001a\f\u0010\f\u001a\u00020\r*\u00020\u000eH\u0007\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u0011H\u0007\u001a\f\u0010\u000f\u001a\u00020\u0011*\u00020\u0010H\u0007\u001a\u0012\u0010\u0012\u001a\u00020\u0013*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016¨\u0006\u0017"}, d2 = {"toJsPromptResult", "Lcom/finogeeks/lib/applet/webview/JsPromptResult;", "Lcom/tencent/smtt/export/external/interfaces/JsPromptResult;", "toJsResult", "Lcom/finogeeks/lib/applet/webview/JsResult;", "Lcom/tencent/smtt/export/external/interfaces/JsResult;", "toWebBackForwardList", "Landroid/webkit/WebBackForwardList;", "Lcom/tencent/smtt/sdk/WebBackForwardList;", "toWebHistoryItem", "Landroid/webkit/WebHistoryItem;", "Lcom/tencent/smtt/sdk/WebHistoryItem;", "toWebResourceRequest", "Landroid/webkit/WebResourceRequest;", "Lcom/tencent/smtt/export/external/interfaces/WebResourceRequest;", "toWebResourceResponse", "Lcom/tencent/smtt/export/external/interfaces/WebResourceResponse;", "Landroid/webkit/WebResourceResponse;", "toWebSettings", "Landroid/webkit/WebSettings;", "Lcom/tencent/smtt/sdk/WebSettings;", "webView", "Lcom/tencent/smtt/sdk/WebView;", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class f {

    /* JADX INFO: compiled from: TbsWebView.kt */
    public static final class a implements JsPromptResult {
        final /* synthetic */ com.tencent.smtt.export.external.interfaces.JsPromptResult a;

        a(com.tencent.smtt.export.external.interfaces.JsPromptResult jsPromptResult) {
            this.a = jsPromptResult;
        }

        @Override // com.finogeeks.lib.applet.webview.JsResult
        public void cancel() {
            this.a.cancel();
        }

        @Override // com.finogeeks.lib.applet.webview.JsPromptResult
        public void confirm(String str) {
            this.a.confirm(str);
        }

        @Override // com.finogeeks.lib.applet.webview.JsResult
        public void confirm() {
            this.a.confirm();
        }
    }

    /* JADX INFO: compiled from: TbsWebView.kt */
    public static final class b implements JsResult {
        final /* synthetic */ com.tencent.smtt.export.external.interfaces.JsResult a;

        b(com.tencent.smtt.export.external.interfaces.JsResult jsResult) {
            this.a = jsResult;
        }

        @Override // com.finogeeks.lib.applet.webview.JsResult
        public void cancel() {
            this.a.cancel();
        }

        @Override // com.finogeeks.lib.applet.webview.JsResult
        public void confirm() {
            this.a.confirm();
        }
    }

    /* JADX INFO: compiled from: TbsWebView.kt */
    public static final class c extends WebBackForwardList {
        final /* synthetic */ com.tencent.smtt.sdk.WebBackForwardList b;

        c(com.tencent.smtt.sdk.WebBackForwardList webBackForwardList) {
            this.b = webBackForwardList;
        }

        @Override // android.webkit.WebBackForwardList
        public int getCurrentIndex() {
            return this.b.getCurrentIndex();
        }

        @Override // android.webkit.WebBackForwardList
        public WebHistoryItem getCurrentItem() {
            com.tencent.smtt.sdk.WebHistoryItem currentItem = this.b.getCurrentItem();
            Intrinsics.checkExpressionValueIsNotNull(currentItem, "this@toWebBackForwardList.currentItem");
            return f.a(currentItem);
        }

        @Override // android.webkit.WebBackForwardList
        public WebHistoryItem getItemAtIndex(int i) {
            com.tencent.smtt.sdk.WebHistoryItem itemAtIndex = this.b.getItemAtIndex(i);
            Intrinsics.checkExpressionValueIsNotNull(itemAtIndex, "this@toWebBackForwardList.getItemAtIndex(index)");
            return f.a(itemAtIndex);
        }

        @Override // android.webkit.WebBackForwardList
        public int getSize() {
            return this.b.getSize();
        }

        @Override // android.webkit.WebBackForwardList
        public WebBackForwardList clone() {
            return f.a(this.b);
        }
    }

    /* JADX INFO: compiled from: TbsWebView.kt */
    public static final class d extends WebHistoryItem {
        final /* synthetic */ com.tencent.smtt.sdk.WebHistoryItem b;

        d(com.tencent.smtt.sdk.WebHistoryItem webHistoryItem) {
            this.b = webHistoryItem;
        }

        @Override // android.webkit.WebHistoryItem
        public Bitmap getFavicon() {
            return this.b.getFavicon();
        }

        @Override // android.webkit.WebHistoryItem
        public String getOriginalUrl() {
            String originalUrl = this.b.getOriginalUrl();
            Intrinsics.checkExpressionValueIsNotNull(originalUrl, "this@toWebHistoryItem.originalUrl");
            return originalUrl;
        }

        @Override // android.webkit.WebHistoryItem
        public String getTitle() {
            String title = this.b.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "this@toWebHistoryItem.title");
            return title;
        }

        @Override // android.webkit.WebHistoryItem
        public String getUrl() {
            String url = this.b.getUrl();
            Intrinsics.checkExpressionValueIsNotNull(url, "this@toWebHistoryItem.url");
            return url;
        }

        @Override // android.webkit.WebHistoryItem
        public WebHistoryItem clone() {
            return f.a(this.b);
        }
    }

    /* JADX INFO: compiled from: TbsWebView.kt */
    public static final class e implements WebResourceRequest {
        final /* synthetic */ com.tencent.smtt.export.external.interfaces.WebResourceRequest a;

        e(com.tencent.smtt.export.external.interfaces.WebResourceRequest webResourceRequest) {
            this.a = webResourceRequest;
        }

        @Override // android.webkit.WebResourceRequest
        public String getMethod() {
            String method = this.a.getMethod();
            Intrinsics.checkExpressionValueIsNotNull(method, "p1.method");
            return method;
        }

        @Override // android.webkit.WebResourceRequest
        public Map<String, String> getRequestHeaders() {
            Map<String, String> requestHeaders = this.a.getRequestHeaders();
            Intrinsics.checkExpressionValueIsNotNull(requestHeaders, "p1.requestHeaders");
            return requestHeaders;
        }

        @Override // android.webkit.WebResourceRequest
        public Uri getUrl() {
            Uri url = this.a.getUrl();
            Intrinsics.checkExpressionValueIsNotNull(url, "p1.url");
            return url;
        }

        @Override // android.webkit.WebResourceRequest
        public boolean hasGesture() {
            return this.a.hasGesture();
        }

        @Override // android.webkit.WebResourceRequest
        public boolean isForMainFrame() {
            return this.a.isForMainFrame();
        }

        @Override // android.webkit.WebResourceRequest
        public boolean isRedirect() {
            return this.a.isRedirect();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TbsWebView.kt */
    public static final class C0215f extends WebSettings {
        final /* synthetic */ com.tencent.smtt.sdk.WebSettings a;
        final /* synthetic */ com.tencent.smtt.sdk.WebView b;

        C0215f(com.tencent.smtt.sdk.WebSettings webSettings, com.tencent.smtt.sdk.WebView webView) {
            this.a = webSettings;
            this.b = webView;
        }

        @Override // android.webkit.WebSettings
        public boolean enableSmoothTransition() {
            return this.a.enableSmoothTransition();
        }

        @Override // android.webkit.WebSettings
        public boolean getAllowContentAccess() {
            return this.a.getAllowContentAccess();
        }

        @Override // android.webkit.WebSettings
        public boolean getAllowFileAccess() {
            return this.a.getAllowFileAccess();
        }

        @Override // android.webkit.WebSettings
        public boolean getAllowFileAccessFromFileURLs() {
            return false;
        }

        @Override // android.webkit.WebSettings
        public boolean getAllowUniversalAccessFromFileURLs() {
            return false;
        }

        @Override // android.webkit.WebSettings
        public boolean getBlockNetworkImage() {
            return this.a.getBlockNetworkImage();
        }

        @Override // android.webkit.WebSettings
        public boolean getBlockNetworkLoads() {
            return this.a.getBlockNetworkLoads();
        }

        @Override // android.webkit.WebSettings
        public boolean getBuiltInZoomControls() {
            return this.a.getBuiltInZoomControls();
        }

        @Override // android.webkit.WebSettings
        public int getCacheMode() {
            return this.a.getCacheMode();
        }

        @Override // android.webkit.WebSettings
        public String getCursiveFontFamily() {
            String cursiveFontFamily = this.a.getCursiveFontFamily();
            Intrinsics.checkExpressionValueIsNotNull(cursiveFontFamily, "setting.cursiveFontFamily");
            return cursiveFontFamily;
        }

        @Override // android.webkit.WebSettings
        public boolean getDatabaseEnabled() {
            return this.a.getDatabaseEnabled();
        }

        @Override // android.webkit.WebSettings
        public String getDatabasePath() {
            String databasePath = this.a.getDatabasePath();
            Intrinsics.checkExpressionValueIsNotNull(databasePath, "setting.databasePath");
            return databasePath;
        }

        @Override // android.webkit.WebSettings
        public int getDefaultFixedFontSize() {
            return this.a.getDefaultFixedFontSize();
        }

        @Override // android.webkit.WebSettings
        public int getDefaultFontSize() {
            return this.a.getDefaultFontSize();
        }

        @Override // android.webkit.WebSettings
        public String getDefaultTextEncodingName() {
            String defaultTextEncodingName = this.a.getDefaultTextEncodingName();
            Intrinsics.checkExpressionValueIsNotNull(defaultTextEncodingName, "setting.defaultTextEncodingName");
            return defaultTextEncodingName;
        }

        @Override // android.webkit.WebSettings
        public WebSettings.ZoomDensity getDefaultZoom() {
            com.tencent.smtt.sdk.WebSettings.ZoomDensity defaultZoom = this.a.getDefaultZoom();
            if (defaultZoom != null) {
                int i = com.finogeeks.lib.applet.webview.e.b[defaultZoom.ordinal()];
                if (i == 1) {
                    return WebSettings.ZoomDensity.FAR;
                }
                if (i == 2) {
                    return WebSettings.ZoomDensity.MEDIUM;
                }
                if (i == 3) {
                    return WebSettings.ZoomDensity.CLOSE;
                }
            }
            return WebSettings.ZoomDensity.MEDIUM;
        }

        @Override // android.webkit.WebSettings
        public int getDisabledActionModeMenuItems() {
            return 0;
        }

        @Override // android.webkit.WebSettings
        public boolean getDisplayZoomControls() {
            return this.a.getDisplayZoomControls();
        }

        @Override // android.webkit.WebSettings
        public boolean getDomStorageEnabled() {
            return this.a.getDomStorageEnabled();
        }

        @Override // android.webkit.WebSettings
        public String getFantasyFontFamily() {
            String fantasyFontFamily = this.a.getFantasyFontFamily();
            Intrinsics.checkExpressionValueIsNotNull(fantasyFontFamily, "setting.fantasyFontFamily");
            return fantasyFontFamily;
        }

        @Override // android.webkit.WebSettings
        public String getFixedFontFamily() {
            String fixedFontFamily = this.a.getFixedFontFamily();
            Intrinsics.checkExpressionValueIsNotNull(fixedFontFamily, "setting.fixedFontFamily");
            return fixedFontFamily;
        }

        @Override // android.webkit.WebSettings
        public boolean getJavaScriptCanOpenWindowsAutomatically() {
            return this.a.getJavaScriptCanOpenWindowsAutomatically();
        }

        @Override // android.webkit.WebSettings
        public boolean getJavaScriptEnabled() {
            return this.a.getJavaScriptEnabled();
        }

        @Override // android.webkit.WebSettings
        public WebSettings.LayoutAlgorithm getLayoutAlgorithm() {
            com.tencent.smtt.sdk.WebSettings.LayoutAlgorithm layoutAlgorithm = this.a.getLayoutAlgorithm();
            if (layoutAlgorithm != null) {
                int i = com.finogeeks.lib.applet.webview.e.d[layoutAlgorithm.ordinal()];
                if (i == 1) {
                    return WebSettings.LayoutAlgorithm.NORMAL;
                }
                if (i == 2) {
                    return WebSettings.LayoutAlgorithm.NARROW_COLUMNS;
                }
                if (i == 3) {
                    return WebSettings.LayoutAlgorithm.SINGLE_COLUMN;
                }
            }
            return WebSettings.LayoutAlgorithm.NORMAL;
        }

        @Override // android.webkit.WebSettings
        public boolean getLightTouchEnabled() {
            return this.a.getLightTouchEnabled();
        }

        @Override // android.webkit.WebSettings
        public boolean getLoadWithOverviewMode() {
            return this.a.getLoadWithOverviewMode();
        }

        @Override // android.webkit.WebSettings
        public boolean getLoadsImagesAutomatically() {
            return this.a.getLoadsImagesAutomatically();
        }

        @Override // android.webkit.WebSettings
        public boolean getMediaPlaybackRequiresUserGesture() {
            return this.a.getMediaPlaybackRequiresUserGesture();
        }

        @Override // android.webkit.WebSettings
        public int getMinimumFontSize() {
            return this.a.getMinimumFontSize();
        }

        @Override // android.webkit.WebSettings
        public int getMinimumLogicalFontSize() {
            return this.a.getMinimumLogicalFontSize();
        }

        @Override // android.webkit.WebSettings
        public int getMixedContentMode() {
            return this.a.getMixedContentMode();
        }

        @Override // android.webkit.WebSettings
        public boolean getOffscreenPreRaster() {
            return false;
        }

        @Override // android.webkit.WebSettings
        public WebSettings.PluginState getPluginState() {
            com.tencent.smtt.sdk.WebSettings.PluginState pluginState = this.a.getPluginState();
            if (pluginState == null) {
                return WebSettings.PluginState.OFF;
            }
            int i = com.finogeeks.lib.applet.webview.e.f[pluginState.ordinal()];
            if (i == 1) {
                return WebSettings.PluginState.ON;
            }
            if (i == 2) {
                return WebSettings.PluginState.OFF;
            }
            if (i == 3) {
                return WebSettings.PluginState.ON_DEMAND;
            }
            throw new NoWhenBranchMatchedException();
        }

        @Override // android.webkit.WebSettings
        public boolean getSafeBrowsingEnabled() {
            return this.a.getSafeBrowsingEnabled();
        }

        @Override // android.webkit.WebSettings
        public String getSansSerifFontFamily() {
            String sansSerifFontFamily = this.a.getSansSerifFontFamily();
            Intrinsics.checkExpressionValueIsNotNull(sansSerifFontFamily, "setting.sansSerifFontFamily");
            return sansSerifFontFamily;
        }

        @Override // android.webkit.WebSettings
        public boolean getSaveFormData() {
            return this.a.getSaveFormData();
        }

        @Override // android.webkit.WebSettings
        public boolean getSavePassword() {
            return this.a.getSavePassword();
        }

        @Override // android.webkit.WebSettings
        public String getSerifFontFamily() {
            String serifFontFamily = this.a.getSerifFontFamily();
            Intrinsics.checkExpressionValueIsNotNull(serifFontFamily, "setting.serifFontFamily");
            return serifFontFamily;
        }

        @Override // android.webkit.WebSettings
        public String getStandardFontFamily() {
            String standardFontFamily = this.a.getStandardFontFamily();
            Intrinsics.checkExpressionValueIsNotNull(standardFontFamily, "setting.standardFontFamily");
            return standardFontFamily;
        }

        @Override // android.webkit.WebSettings
        public int getTextZoom() {
            return this.a.getTextZoom();
        }

        @Override // android.webkit.WebSettings
        public boolean getUseWideViewPort() {
            return this.a.getUseWideViewPort();
        }

        @Override // android.webkit.WebSettings
        public String getUserAgentString() {
            String userAgentString = this.a.getUserAgentString();
            Intrinsics.checkExpressionValueIsNotNull(userAgentString, "setting.userAgentString");
            return userAgentString;
        }

        @Override // android.webkit.WebSettings
        public void setAllowContentAccess(boolean z) {
            this.a.setAllowContentAccess(z);
        }

        @Override // android.webkit.WebSettings
        public void setAllowFileAccess(boolean z) {
            this.a.setAllowFileAccess(z);
        }

        @Override // android.webkit.WebSettings
        public void setAllowFileAccessFromFileURLs(boolean z) {
            this.a.setAllowFileAccessFromFileURLs(z);
        }

        @Override // android.webkit.WebSettings
        public void setAllowUniversalAccessFromFileURLs(boolean z) {
            this.a.setAllowUniversalAccessFromFileURLs(z);
        }

        @Override // android.webkit.WebSettings
        public void setBlockNetworkImage(boolean z) {
            this.a.setBlockNetworkImage(z);
        }

        @Override // android.webkit.WebSettings
        public void setBlockNetworkLoads(boolean z) {
            this.a.setBlockNetworkLoads(z);
        }

        @Override // android.webkit.WebSettings
        public void setBuiltInZoomControls(boolean z) {
            this.a.setBuiltInZoomControls(z);
        }

        @Override // android.webkit.WebSettings
        public void setCacheMode(int i) {
            this.a.setCacheMode(i);
        }

        @Override // android.webkit.WebSettings
        public void setCursiveFontFamily(String str) {
            this.a.setCursiveFontFamily(str);
        }

        @Override // android.webkit.WebSettings
        public void setDatabaseEnabled(boolean z) {
            this.a.setDatabaseEnabled(z);
        }

        @Override // android.webkit.WebSettings
        public void setDatabasePath(String str) {
            this.a.setDatabasePath(str);
        }

        @Override // android.webkit.WebSettings
        public void setDefaultFixedFontSize(int i) {
            this.a.setDefaultFixedFontSize(i);
        }

        @Override // android.webkit.WebSettings
        public void setDefaultFontSize(int i) {
            this.a.setDefaultFontSize(i);
        }

        @Override // android.webkit.WebSettings
        public void setDefaultTextEncodingName(String str) {
            this.a.setDefaultTextEncodingName(str);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0016  */
        @Override // android.webkit.WebSettings
        public void setDefaultZoom(WebSettings.ZoomDensity zoomDensity) {
            com.tencent.smtt.sdk.WebSettings.ZoomDensity zoomDensity2;
            com.tencent.smtt.sdk.WebSettings webSettings = this.a;
            if (zoomDensity != null) {
                int i = com.finogeeks.lib.applet.webview.e.a[zoomDensity.ordinal()];
                if (i == 1) {
                    zoomDensity2 = com.tencent.smtt.sdk.WebSettings.ZoomDensity.FAR;
                } else if (i == 2) {
                    zoomDensity2 = com.tencent.smtt.sdk.WebSettings.ZoomDensity.MEDIUM;
                } else if (i != 3) {
                    zoomDensity2 = null;
                } else {
                    zoomDensity2 = com.tencent.smtt.sdk.WebSettings.ZoomDensity.CLOSE;
                }
            } else {
                zoomDensity2 = null;
            }
            webSettings.setDefaultZoom(zoomDensity2);
        }

        @Override // android.webkit.WebSettings
        public void setDisabledActionModeMenuItems(int i) {
        }

        @Override // android.webkit.WebSettings
        public void setDisplayZoomControls(boolean z) {
            this.a.getDisplayZoomControls();
        }

        @Override // android.webkit.WebSettings
        public void setDomStorageEnabled(boolean z) {
            this.a.setDomStorageEnabled(z);
        }

        @Override // android.webkit.WebSettings
        public void setEnableSmoothTransition(boolean z) {
            this.a.setEnableSmoothTransition(z);
        }

        @Override // android.webkit.WebSettings
        public void setFantasyFontFamily(String str) {
            this.a.setFantasyFontFamily(str);
        }

        @Override // android.webkit.WebSettings
        public void setFixedFontFamily(String str) {
            this.a.setFixedFontFamily(str);
        }

        @Override // android.webkit.WebSettings
        public void setForceDark(int i) {
            IX5WebSettingsExtension settingsExtension;
            if (i != 0) {
                if (i == 2 && (settingsExtension = this.b.getSettingsExtension()) != null) {
                    settingsExtension.setDayOrNight(false);
                    return;
                }
                return;
            }
            IX5WebSettingsExtension settingsExtension2 = this.b.getSettingsExtension();
            if (settingsExtension2 != null) {
                settingsExtension2.setDayOrNight(true);
            }
        }

        @Override // android.webkit.WebSettings
        public void setGeolocationDatabasePath(String str) {
            this.a.setGeolocationDatabasePath(str);
        }

        @Override // android.webkit.WebSettings
        public void setGeolocationEnabled(boolean z) {
            this.a.setGeolocationEnabled(z);
        }

        @Override // android.webkit.WebSettings
        public void setJavaScriptCanOpenWindowsAutomatically(boolean z) {
            this.a.setJavaScriptCanOpenWindowsAutomatically(z);
        }

        @Override // android.webkit.WebSettings
        public void setJavaScriptEnabled(boolean z) {
            this.a.setJavaScriptEnabled(z);
        }

        @Override // android.webkit.WebSettings
        public void setLayoutAlgorithm(WebSettings.LayoutAlgorithm layoutAlgorithm) {
            com.tencent.smtt.sdk.WebSettings.LayoutAlgorithm layoutAlgorithm2;
            int i;
            com.tencent.smtt.sdk.WebSettings webSettings = this.a;
            if (layoutAlgorithm == null || (i = com.finogeeks.lib.applet.webview.e.c[layoutAlgorithm.ordinal()]) == 1 || i == 2) {
                layoutAlgorithm2 = com.tencent.smtt.sdk.WebSettings.LayoutAlgorithm.NORMAL;
            } else if (i != 3) {
                layoutAlgorithm2 = i != 4 ? com.tencent.smtt.sdk.WebSettings.LayoutAlgorithm.NORMAL : com.tencent.smtt.sdk.WebSettings.LayoutAlgorithm.SINGLE_COLUMN;
            } else {
                layoutAlgorithm2 = com.tencent.smtt.sdk.WebSettings.LayoutAlgorithm.NARROW_COLUMNS;
            }
            webSettings.setLayoutAlgorithm(layoutAlgorithm2);
        }

        @Override // android.webkit.WebSettings
        public void setLightTouchEnabled(boolean z) {
            this.a.setLightTouchEnabled(z);
        }

        @Override // android.webkit.WebSettings
        public void setLoadWithOverviewMode(boolean z) {
            this.a.setLoadWithOverviewMode(z);
        }

        @Override // android.webkit.WebSettings
        public void setLoadsImagesAutomatically(boolean z) {
            this.a.setLoadsImagesAutomatically(z);
        }

        @Override // android.webkit.WebSettings
        public void setMediaPlaybackRequiresUserGesture(boolean z) {
            this.a.setMediaPlaybackRequiresUserGesture(z);
        }

        @Override // android.webkit.WebSettings
        public void setMinimumFontSize(int i) {
            this.a.setMinimumFontSize(i);
        }

        @Override // android.webkit.WebSettings
        public void setMinimumLogicalFontSize(int i) {
            this.a.setMinimumLogicalFontSize(i);
        }

        @Override // android.webkit.WebSettings
        public void setMixedContentMode(int i) {
            this.a.setMixedContentMode(i);
        }

        @Override // android.webkit.WebSettings
        public void setNeedInitialFocus(boolean z) {
            this.a.setNeedInitialFocus(z);
        }

        @Override // android.webkit.WebSettings
        public void setOffscreenPreRaster(boolean z) {
        }

        @Override // android.webkit.WebSettings
        public void setPluginState(WebSettings.PluginState pluginState) {
            com.tencent.smtt.sdk.WebSettings.PluginState pluginState2;
            com.tencent.smtt.sdk.WebSettings webSettings = this.a;
            if (pluginState == null) {
                pluginState2 = null;
            } else {
                int i = com.finogeeks.lib.applet.webview.e.e[pluginState.ordinal()];
                if (i == 1) {
                    pluginState2 = com.tencent.smtt.sdk.WebSettings.PluginState.ON;
                } else if (i == 2) {
                    pluginState2 = com.tencent.smtt.sdk.WebSettings.PluginState.OFF;
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    pluginState2 = com.tencent.smtt.sdk.WebSettings.PluginState.ON_DEMAND;
                }
            }
            webSettings.setPluginState(pluginState2);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0016  */
        @Override // android.webkit.WebSettings
        public void setRenderPriority(WebSettings.RenderPriority renderPriority) {
            com.tencent.smtt.sdk.WebSettings.RenderPriority renderPriority2;
            com.tencent.smtt.sdk.WebSettings webSettings = this.a;
            if (renderPriority != null) {
                int i = com.finogeeks.lib.applet.webview.e.g[renderPriority.ordinal()];
                if (i == 1) {
                    renderPriority2 = com.tencent.smtt.sdk.WebSettings.RenderPriority.NORMAL;
                } else if (i == 2) {
                    renderPriority2 = com.tencent.smtt.sdk.WebSettings.RenderPriority.HIGH;
                } else if (i != 3) {
                    renderPriority2 = null;
                } else {
                    renderPriority2 = com.tencent.smtt.sdk.WebSettings.RenderPriority.LOW;
                }
            } else {
                renderPriority2 = null;
            }
            webSettings.setRenderPriority(renderPriority2);
        }

        @Override // android.webkit.WebSettings
        public void setSafeBrowsingEnabled(boolean z) {
            this.a.setSafeBrowsingEnabled(z);
        }

        @Override // android.webkit.WebSettings
        public void setSansSerifFontFamily(String str) {
            this.a.setSansSerifFontFamily(str);
        }

        @Override // android.webkit.WebSettings
        public void setSaveFormData(boolean z) {
            this.a.setSaveFormData(z);
        }

        @Override // android.webkit.WebSettings
        public void setSavePassword(boolean z) {
            this.a.setSavePassword(z);
        }

        @Override // android.webkit.WebSettings
        public void setSerifFontFamily(String str) {
            this.a.setSerifFontFamily(str);
        }

        @Override // android.webkit.WebSettings
        public void setStandardFontFamily(String str) {
            this.a.setStandardFontFamily(str);
        }

        @Override // android.webkit.WebSettings
        public void setSupportMultipleWindows(boolean z) {
            this.a.setSupportMultipleWindows(z);
        }

        @Override // android.webkit.WebSettings
        public void setSupportZoom(boolean z) {
            this.a.setSupportZoom(z);
        }

        @Override // android.webkit.WebSettings
        public void setTextZoom(int i) {
            this.a.setTextZoom(i);
        }

        @Override // android.webkit.WebSettings
        public void setUseWideViewPort(boolean z) {
            this.a.setUseWideViewPort(z);
        }

        @Override // android.webkit.WebSettings
        public void setUserAgentString(String str) {
            this.a.setUserAgentString(str);
        }

        @Override // android.webkit.WebSettings
        public boolean supportMultipleWindows() {
            return this.a.supportMultipleWindows();
        }

        @Override // android.webkit.WebSettings
        public boolean supportZoom() {
            return this.a.supportZoom();
        }
    }

    public static final WebBackForwardList a(com.tencent.smtt.sdk.WebBackForwardList toWebBackForwardList) {
        Intrinsics.checkParameterIsNotNull(toWebBackForwardList, "$this$toWebBackForwardList");
        return new c(toWebBackForwardList);
    }

    public static final WebHistoryItem a(com.tencent.smtt.sdk.WebHistoryItem toWebHistoryItem) {
        Intrinsics.checkParameterIsNotNull(toWebHistoryItem, "$this$toWebHistoryItem");
        return new d(toWebHistoryItem);
    }

    public static final WebSettings a(com.tencent.smtt.sdk.WebSettings toWebSettings, com.tencent.smtt.sdk.WebView webView) {
        Intrinsics.checkParameterIsNotNull(toWebSettings, "$this$toWebSettings");
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        return new C0215f(toWebSettings, webView);
    }

    public static final WebResourceRequest a(com.tencent.smtt.export.external.interfaces.WebResourceRequest toWebResourceRequest) {
        Intrinsics.checkParameterIsNotNull(toWebResourceRequest, "$this$toWebResourceRequest");
        return new e(toWebResourceRequest);
    }

    public static final WebResourceResponse a(com.tencent.smtt.export.external.interfaces.WebResourceResponse toWebResourceResponse) {
        Intrinsics.checkParameterIsNotNull(toWebResourceResponse, "$this$toWebResourceResponse");
        WebResourceResponse webResourceResponse = new WebResourceResponse(toWebResourceResponse.getMimeType(), toWebResourceResponse.getEncoding(), toWebResourceResponse.getData());
        try {
            webResourceResponse.setStatusCodeAndReasonPhrase(toWebResourceResponse.getStatusCode(), toWebResourceResponse.getReasonPhrase());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            webResourceResponse.setResponseHeaders(toWebResourceResponse.getResponseHeaders());
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return webResourceResponse;
    }

    public static final com.tencent.smtt.export.external.interfaces.WebResourceResponse a(WebResourceResponse toWebResourceResponse) {
        Intrinsics.checkParameterIsNotNull(toWebResourceResponse, "$this$toWebResourceResponse");
        return new com.tencent.smtt.export.external.interfaces.WebResourceResponse(toWebResourceResponse.getMimeType(), toWebResourceResponse.getEncoding(), toWebResourceResponse.getStatusCode(), toWebResourceResponse.getReasonPhrase(), toWebResourceResponse.getResponseHeaders(), toWebResourceResponse.getData());
    }

    public static final JsResult a(com.tencent.smtt.export.external.interfaces.JsResult toJsResult) {
        Intrinsics.checkParameterIsNotNull(toJsResult, "$this$toJsResult");
        return new b(toJsResult);
    }

    public static final JsPromptResult a(com.tencent.smtt.export.external.interfaces.JsPromptResult toJsPromptResult) {
        Intrinsics.checkParameterIsNotNull(toJsPromptResult, "$this$toJsPromptResult");
        return new a(toJsPromptResult);
    }
}

package com.finogeeks.lib.applet.modules.ext;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import com.finogeeks.lib.applet.webview.WebView;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Bitmap.kt */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final Bitmap a(WebView snapshot, boolean z) {
        Intrinsics.checkParameterIsNotNull(snapshot, "$this$snapshot");
        com.tencent.smtt.sdk.WebView webViewMo229getWebView = snapshot.mo229getWebView();
        if (webViewMo229getWebView instanceof android.webkit.WebView) {
            if (z) {
                android.webkit.WebView webView = (android.webkit.WebView) webViewMo229getWebView;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(webView.getMeasuredWidth(), (int) (webView.getContentHeight() * webView.getScale()), Bitmap.Config.RGB_565);
                webViewMo229getWebView.draw(new Canvas(bitmapCreateBitmap));
                return bitmapCreateBitmap;
            }
            android.webkit.WebView webView2 = (android.webkit.WebView) webViewMo229getWebView;
            webView2.setDrawingCacheEnabled(true);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(webView2.getDrawingCache());
            webView2.setDrawingCacheEnabled(false);
            return bitmapCreateBitmap2;
        }
        if (!(webViewMo229getWebView instanceof com.tencent.smtt.sdk.WebView)) {
            return null;
        }
        if (z) {
            com.tencent.smtt.sdk.WebView webView3 = webViewMo229getWebView;
            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(webView3.getMeasuredWidth(), (int) (webView3.getContentHeight() * webView3.getScale()), Bitmap.Config.RGB_565);
            webView3.capturePicture().draw(new Canvas(bitmapCreateBitmap3));
            return bitmapCreateBitmap3;
        }
        com.tencent.smtt.sdk.WebView webView4 = webViewMo229getWebView;
        IX5WebViewExtension x5WebViewExtension = webView4.getX5WebViewExtension();
        if (x5WebViewExtension != null) {
            Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(webView4.getMeasuredWidth(), webView4.getMeasuredHeight(), Bitmap.Config.RGB_565);
            x5WebViewExtension.snapshotVisible(new Canvas(bitmapCreateBitmap4), false, false, false, false);
            return bitmapCreateBitmap4;
        }
        webView4.setDrawingCacheEnabled(true);
        Bitmap bitmapCreateBitmap5 = Bitmap.createBitmap(webView4.getDrawingCache());
        webView4.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap5;
    }

    public static final Bitmap a(File file, BitmapFactory.Options options) {
        if (file == null || !file.exists()) {
            return null;
        }
        return BitmapFactory.decodeFile(file.getAbsolutePath(), options);
    }

    public static final Bitmap a(Bitmap compressToTargetSize, int i) {
        Intrinsics.checkParameterIsNotNull(compressToTargetSize, "$this$compressToTargetSize");
        int byteCount = compressToTargetSize.getByteCount();
        if (byteCount <= i) {
            return compressToTargetSize;
        }
        float fSqrt = ((float) Math.sqrt(((double) i) / ((double) byteCount))) - 0.01f;
        Matrix matrix = new Matrix();
        matrix.setScale(fSqrt, fSqrt);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(compressToTargetSize, 0, 0, compressToTargetSize.getWidth(), compressToTargetSize.getHeight(), matrix, true);
        Intrinsics.checkExpressionValueIsNotNull(bitmapCreateBitmap, "Bitmap.createBitmap(bitm…map.height, matrix, true)");
        int byteCount2 = bitmapCreateBitmap.getByteCount();
        while (byteCount2 > i) {
            matrix.setScale(0.95f, 0.95f);
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), matrix, true);
            Intrinsics.checkExpressionValueIsNotNull(bitmapCreateBitmap, "Bitmap.createBitmap(bitm…map.height, matrix, true)");
            byteCount2 = bitmapCreateBitmap.getByteCount();
        }
        return bitmapCreateBitmap;
    }
}

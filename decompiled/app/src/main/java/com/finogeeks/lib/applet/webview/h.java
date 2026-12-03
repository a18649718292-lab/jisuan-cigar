package com.finogeeks.lib.applet.webview;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebKitWebView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"toJsPromptResult", "Lcom/finogeeks/lib/applet/webview/JsPromptResult;", "Landroid/webkit/JsPromptResult;", "toJsResult", "Lcom/finogeeks/lib/applet/webview/JsResult;", "Landroid/webkit/JsResult;", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class h {

    /* JADX INFO: compiled from: WebKitWebView.kt */
    public static final class a implements JsPromptResult {
        final /* synthetic */ android.webkit.JsPromptResult a;

        a(android.webkit.JsPromptResult jsPromptResult) {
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

    /* JADX INFO: compiled from: WebKitWebView.kt */
    public static final class b implements JsResult {
        final /* synthetic */ android.webkit.JsResult a;

        b(android.webkit.JsResult jsResult) {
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

    public static final JsResult a(android.webkit.JsResult toJsResult) {
        Intrinsics.checkParameterIsNotNull(toJsResult, "$this$toJsResult");
        return new b(toJsResult);
    }

    public static final JsPromptResult a(android.webkit.JsPromptResult toJsPromptResult) {
        Intrinsics.checkParameterIsNotNull(toJsPromptResult, "$this$toJsPromptResult");
        return new a(toJsPromptResult);
    }
}

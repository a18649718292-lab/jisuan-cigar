package com.finogeeks.lib.applet.jsbridge;

import android.webkit.ValueCallback;
import kotlin.Metadata;

/* JADX INFO: compiled from: IJSExecutor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/jsbridge/IJSExecutor;", "", "executeJavaScript", "", "script", "", "valueCallback", "Landroid/webkit/ValueCallback;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IJSExecutor {

    /* JADX INFO: compiled from: IJSExecutor.kt */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(IJSExecutor iJSExecutor, String str, ValueCallback valueCallback, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeJavaScript");
            }
            if ((i & 2) != 0) {
                valueCallback = null;
            }
            iJSExecutor.executeJavaScript(str, valueCallback);
        }
    }

    void executeJavaScript(String script, ValueCallback<String> valueCallback);
}

package com.finogeeks.lib.applet.webview;

import kotlin.Metadata;

/* JADX INFO: compiled from: HttpAuthHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/webview/HttpAuthHandler;", "", "cancel", "", "proceed", "username", "", "password", "useHttpAuthUsernamePassword", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface HttpAuthHandler {
    void cancel();

    void proceed(String username, String password);

    boolean useHttpAuthUsernamePassword();
}

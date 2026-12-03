package com.finogeeks.lib.applet.sdk.api;

import android.content.Context;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.umeng.analytics.pro.f;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: IInitConfigVerifyHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H&¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/api/IInitConfigVerifyHandler;", "", "verify", "", "", f.X, "Landroid/content/Context;", "finStoreConfig", "Lcom/finogeeks/lib/applet/client/FinStoreConfig;", "nonce", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IInitConfigVerifyHandler {
    Map<String, Object> verify(Context context, FinStoreConfig finStoreConfig, String nonce);
}

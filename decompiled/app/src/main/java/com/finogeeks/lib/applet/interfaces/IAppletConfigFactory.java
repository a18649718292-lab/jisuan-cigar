package com.finogeeks.lib.applet.interfaces;

import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.client.FinSpecifiedAppletConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: IAppletConfigFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/interfaces/IAppletConfigFactory;", "", "createAppletConfig", "Lcom/finogeeks/lib/applet/client/FinSpecifiedAppletConfig;", "appId", "", "startParams", "Lcom/finogeeks/lib/applet/client/FinAppInfo$StartParams;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IAppletConfigFactory {
    FinSpecifiedAppletConfig createAppletConfig(String appId, FinAppInfo.StartParams startParams);
}

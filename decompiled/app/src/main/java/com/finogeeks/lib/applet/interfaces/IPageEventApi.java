package com.finogeeks.lib.applet.interfaces;

import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: IPageEventApi.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/interfaces/IPageEventApi;", "", "onPageEvent", "", "appId", "", "event", "param", "Lorg/json/JSONObject;", "callback", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "eventChannel", "Lcom/finogeeks/lib/applet/interfaces/IPageEventChannel;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IPageEventApi {
    void onPageEvent(String appId, String event, JSONObject param, ICallback callback, IPageEventChannel eventChannel);
}

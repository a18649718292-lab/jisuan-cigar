package com.finogeeks.lib.applet.interfaces;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public interface IApi extends ILifecycle {
    String[] apis();

    void invoke(String str, JSONObject jSONObject, ICallback iCallback);
}

package com.finogeeks.lib.applet.p004e.f.i.g;

import com.finogeeks.lib.applet.p004e.h.b.a;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonRpcRequest.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    @a
    public Long id;

    @a(required = true)
    public String method;

    @a
    public JSONObject params;

    public b() {
    }

    public b(Long l, String str, JSONObject jSONObject) {
        this.id = l;
        this.method = str;
        this.params = jSONObject;
    }
}

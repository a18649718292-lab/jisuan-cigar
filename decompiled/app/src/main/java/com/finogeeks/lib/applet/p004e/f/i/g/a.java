package com.finogeeks.lib.applet.p004e.f.i.g;

import com.finogeeks.lib.applet.p004e.h.b.b;
import javax.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonRpcError.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
    public EnumC0062a code;

    @com.finogeeks.lib.applet.p004e.h.b.a
    public JSONObject data;

    @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
    public String message;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.e.f.i.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JsonRpcError.java */
    public enum EnumC0062a {
        PARSER_ERROR(-32700),
        INVALID_REQUEST(-32600),
        METHOD_NOT_FOUND(-32601),
        INVALID_PARAMS(-32602),
        INTERNAL_ERROR(-32603);

        private final int b;

        EnumC0062a(int i) {
            this.b = i;
        }

        @b
        public int getProtocolValue() {
            return this.b;
        }
    }

    public a() {
    }

    public a(EnumC0062a enumC0062a, String str, @Nullable JSONObject jSONObject) {
        this.code = enumC0062a;
        this.message = str;
        this.data = jSONObject;
    }
}

package com.finogeeks.lib.applet.debugger.inspector.protocol.module;

import android.content.Context;
import java.io.IOException;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Network implements com.finogeeks.lib.applet.p004e.f.k.a {
    private final com.finogeeks.lib.applet.p004e.f.j.m a;
    private final com.finogeeks.lib.applet.p004e.f.j.r b;

    public static class b {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public int dataLength;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public int encodedDataLength;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String requestId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double timestamp;
    }

    private static class c implements com.finogeeks.lib.applet.p004e.f.i.d {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public boolean base64Encoded;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String body;

        private c() {
        }
    }

    public static class d {

        @com.finogeeks.lib.applet.p004e.h.b.a
        public List<Console.a> stackTrace;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public e type;
    }

    public enum e {
        PARSER("parser"),
        SCRIPT("script"),
        OTHER("other");

        private final String b;

        e(String str) {
            this.b = str;
        }

        @com.finogeeks.lib.applet.p004e.h.b.b
        public String getProtocolValue() {
            return this.b;
        }
    }

    public static class f {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String errorText;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String requestId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double timestamp;

        @com.finogeeks.lib.applet.p004e.h.b.a
        public com.finogeeks.lib.applet.debugger.inspector.protocol.module.a type;
    }

    public static class g {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String requestId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double timestamp;
    }

    public static class h {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public JSONObject headers;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String method;

        @com.finogeeks.lib.applet.p004e.h.b.a
        public String postData;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String url;
    }

    public static class i {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String documentURL;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String frameId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public d initiator;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String loaderId;

        @com.finogeeks.lib.applet.p004e.h.b.a
        public k redirectResponse;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public h request;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String requestId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double timestamp;

        @com.finogeeks.lib.applet.p004e.h.b.a
        public com.finogeeks.lib.applet.debugger.inspector.protocol.module.a type;
    }

    public static class j {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double connectionEnd;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double connectionStart;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double dnsEnd;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double dnsStart;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double proxyEnd;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double proxyStart;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double receivedHeadersEnd;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double requestTime;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double sendEnd;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double sendStart;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double sslEnd;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double sslStart;
    }

    public static class k {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public int connectionId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public boolean connectionReused;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public Boolean fromDiskCache;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public JSONObject headers;

        @com.finogeeks.lib.applet.p004e.h.b.a
        public String headersText;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String mimeType;

        @com.finogeeks.lib.applet.p004e.h.b.a
        public JSONObject requestHeaders;

        @com.finogeeks.lib.applet.p004e.h.b.a
        public String requestHeadersTest;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public int status;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String statusText;

        @com.finogeeks.lib.applet.p004e.h.b.a
        public j timing;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String url;
    }

    public static class l {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String frameId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String loaderId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String requestId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public k response;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double timestamp;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public com.finogeeks.lib.applet.debugger.inspector.protocol.module.a type;
    }

    public static class m {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String requestId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double timestamp;
    }

    public static class n {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String requestId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String url;
    }

    public static class o {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public boolean mask;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public int opcode;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String payloadData;
    }

    public static class p {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String errorMessage;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String requestId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double timestamp;
    }

    public static class q {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String requestId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public o response;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double timestamp;
    }

    public static class r {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String requestId;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public o response;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public double timestamp;
    }

    public Network(Context context) {
        com.finogeeks.lib.applet.p004e.f.j.m mVarA = com.finogeeks.lib.applet.p004e.f.j.m.a(context);
        this.a = mVarA;
        this.b = mVarA.c();
    }

    private c a(String str) throws IOException, com.finogeeks.lib.applet.p004e.f.i.b {
        c cVar = new c();
        try {
            com.finogeeks.lib.applet.p004e.f.j.q qVarA = this.b.a(str);
            cVar.body = qVarA.a;
            cVar.base64Encoded = qVarA.b;
            return cVar;
        } catch (OutOfMemoryError e2) {
            throw new com.finogeeks.lib.applet.p004e.f.i.b(new com.finogeeks.lib.applet.p004e.f.i.g.a(com.finogeeks.lib.applet.p004e.f.i.g.a.EnumC0062a.INTERNAL_ERROR, e2.toString(), null));
        }
    }

    @com.finogeeks.lib.applet.p004e.f.k.b
    public void disable(com.finogeeks.lib.applet.p004e.f.i.c cVar, JSONObject jSONObject) {
        this.a.b(cVar);
    }

    @com.finogeeks.lib.applet.p004e.f.k.b
    public void enable(com.finogeeks.lib.applet.p004e.f.i.c cVar, JSONObject jSONObject) {
        this.a.a(cVar);
    }

    @com.finogeeks.lib.applet.p004e.f.k.b
    public com.finogeeks.lib.applet.p004e.f.i.d getResponseBody(com.finogeeks.lib.applet.p004e.f.i.c cVar, JSONObject jSONObject) throws com.finogeeks.lib.applet.p004e.f.i.b {
        try {
            return a(jSONObject.getString("requestId"));
        } catch (IOException e2) {
            throw new com.finogeeks.lib.applet.p004e.f.i.b(new com.finogeeks.lib.applet.p004e.f.i.g.a(com.finogeeks.lib.applet.p004e.f.i.g.a.EnumC0062a.INTERNAL_ERROR, e2.toString(), null));
        } catch (JSONException e3) {
            throw new com.finogeeks.lib.applet.p004e.f.i.b(new com.finogeeks.lib.applet.p004e.f.i.g.a(com.finogeeks.lib.applet.p004e.f.i.g.a.EnumC0062a.INTERNAL_ERROR, e3.toString(), null));
        }
    }

    @com.finogeeks.lib.applet.p004e.f.k.b
    public void setUserAgentOverride(com.finogeeks.lib.applet.p004e.f.i.c cVar, JSONObject jSONObject) {
    }
}

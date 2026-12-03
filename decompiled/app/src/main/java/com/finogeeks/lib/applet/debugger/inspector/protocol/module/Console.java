package com.finogeeks.lib.applet.debugger.inspector.protocol.module;

import com.umeng.analytics.pro.f;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Console implements com.finogeeks.lib.applet.p004e.f.k.a {

    public static class a {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public int columnNumber;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String functionName;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public int lineNumber;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String url;

        public a() {
        }

        public a(String str, String str2, int i, int i2) {
            this.functionName = str;
            this.url = str2;
            this.lineNumber = i;
            this.columnNumber = i2;
        }
    }

    public static class b {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public d level;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public e source;

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public String text;
    }

    public static class c {

        @com.finogeeks.lib.applet.p004e.h.b.a(required = true)
        public b entry;
    }

    public enum d {
        LOG("verbose"),
        WARNING("warning"),
        ERROR(f.U),
        DEBUG("debug");

        private final String b;

        d(String str) {
            this.b = str;
        }

        @com.finogeeks.lib.applet.p004e.h.b.b
        public String getProtocolValue() {
            return this.b;
        }
    }

    public enum e {
        XML("xml"),
        JAVASCRIPT("javascript"),
        NETWORK("network"),
        CONSOLE_API("console-api"),
        STORAGE("storage"),
        APPCACHE("appcache"),
        RENDERING("rendering"),
        CSS("css"),
        SECURITY("security"),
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

    @com.finogeeks.lib.applet.p004e.f.k.b
    public void disable(com.finogeeks.lib.applet.p004e.f.i.c cVar, JSONObject jSONObject) {
        com.finogeeks.lib.applet.p004e.f.g.b.b().b(cVar);
    }

    @com.finogeeks.lib.applet.p004e.f.k.b
    public void enable(com.finogeeks.lib.applet.p004e.f.i.c cVar, JSONObject jSONObject) {
        com.finogeeks.lib.applet.p004e.f.g.b.b().a(cVar);
    }
}

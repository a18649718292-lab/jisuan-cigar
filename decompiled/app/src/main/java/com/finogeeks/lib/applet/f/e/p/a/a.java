package com.finogeeks.lib.applet.f.e.p.a;

import com.finogeeks.lib.applet.f.c.b0;
import com.finogeeks.lib.applet.f.c.d0;
import com.finogeeks.lib.applet.f.e.e;
import com.finogeeks.lib.applet.f.e.m;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: GsonConverterFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e.a {
    private final Gson a;

    private a(Gson gson) {
        this.a = gson;
    }

    public static a a() {
        return a(new Gson());
    }

    public static a a(Gson gson) {
        if (gson != null) {
            return new a(gson);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // com.finogeeks.lib.applet.f.e.e.a
    public e<d0, ?> a(Type type, Annotation[] annotationArr, m mVar) {
        try {
            return new c(this.a, this.a.getAdapter(TypeToken.get(type)));
        } catch (Throwable th) {
            th.printStackTrace();
            FLog.e("GsonConverterFactory", "responseBodyConverter error", th);
            return null;
        }
    }

    @Override // com.finogeeks.lib.applet.f.e.e.a
    public e<?, b0> a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, m mVar) {
        try {
            return new b(this.a, this.a.getAdapter(TypeToken.get(type)));
        } catch (Throwable th) {
            th.printStackTrace();
            FLog.e("GsonConverterFactory", "requestBodyConverter error", th);
            return null;
        }
    }
}

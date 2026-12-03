package com.finogeeks.lib.applet.f.c.i0.j;

import com.finogeeks.lib.applet.f.c.y;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: Jdk9Platform.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends f {
    final Method c;
    final Method d;

    c(Method method, Method method2) {
        this.c = method;
        this.d = method2;
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.j.f
    public void a(SSLSocket sSLSocket, String str, List<y> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> listA = f.a(list);
            this.c.invoke(sSLParameters, listA.toArray(new String[listA.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.finogeeks.lib.applet.f.c.i0.c.a("unable to set ssl parameters", (Exception) e);
        }
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.j.f
    @Nullable
    public String b(SSLSocket sSLSocket) {
        try {
            String str = (String) this.d.invoke(sSLSocket, null);
            if (str == null || str.equals("")) {
                return null;
            }
            return str;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw com.finogeeks.lib.applet.f.c.i0.c.a("unable to get selected protocols", (Exception) e);
        }
    }

    @Override // com.finogeeks.lib.applet.f.c.i0.j.f
    public X509TrustManager c(SSLSocketFactory sSLSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }

    public static c b() {
        try {
            return new c(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", null));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}

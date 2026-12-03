package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public class ma {
    public static final int b = 4;
    public static final int c = 5;
    public static final ma a = e();
    public static final Logger d = Logger.getLogger(q7.class.getName());

    @Nullable
    public static <T> T a(Object obj, Class<T> cls, String str) {
        Object objA;
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (cls.isInstance(obj2)) {
                    return cls.cast(obj2);
                }
                return null;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (NoSuchFieldException unused2) {
            }
        }
        if (str.equals("delegate") || (objA = a(obj, (Class<Object>) Object.class, "delegate")) == null) {
            return null;
        }
        return (T) a(objA, cls, str);
    }

    public static List<String> a(List<r7> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            r7 r7Var = list.get(i);
            if (r7Var != r7.HTTP_1_0) {
                arrayList.add(r7Var.toString());
            }
        }
        return arrayList;
    }

    public static byte[] b(List<r7> list) {
        bb bbVar = new bb();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            r7 r7Var = list.get(i);
            if (r7Var != r7.HTTP_1_0) {
                bbVar.writeByte(r7Var.toString().length());
                bbVar.a(r7Var.toString());
            }
        }
        return bbVar.q();
    }

    public static ma c() {
        ma maVarI = fa.i();
        if (maVarI != null) {
            return maVarI;
        }
        ma maVarI2 = ga.i();
        if (maVarI2 != null) {
            return maVarI2;
        }
        ma maVarI3 = ha.i();
        if (maVarI3 != null) {
            return maVarI3;
        }
        throw new NullPointerException("No platform found on Android");
    }

    public static ma d() {
        ia iaVarI;
        if (h() && (iaVarI = ia.i()) != null) {
            return iaVarI;
        }
        ka kaVarI = ka.i();
        if (kaVarI != null) {
            return kaVarI;
        }
        ma maVarI = ja.i();
        return maVarI != null ? maVarI : new ma();
    }

    public static ma e() {
        return g() ? c() : d();
    }

    public static ma f() {
        return a;
    }

    public static boolean g() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean h() {
        if ("conscrypt".equals(f8.a("okhttp.platform", (String) null))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    public qa a(SSLSocketFactory sSLSocketFactory) {
        X509TrustManager x509TrustManagerC = c(sSLSocketFactory);
        if (x509TrustManagerC != null) {
            return a(x509TrustManagerC);
        }
        throw new IllegalStateException("Unable to extract the trust manager on " + f() + ", sslSocketFactory is " + sSLSocketFactory.getClass());
    }

    public qa a(X509TrustManager x509TrustManager) {
        return new oa(b(x509TrustManager));
    }

    @Nullable
    public Object a(String str) {
        if (d.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public String a() {
        return "OkHttp";
    }

    public void a(int i, String str, @Nullable Throwable th) {
        d.log(i == 5 ? Level.WARNING : Level.INFO, str, e8.a(th));
    }

    public void a(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        a(5, str, (Throwable) obj);
    }

    public void a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public void a(SSLSocket sSLSocket) {
    }

    public void a(SSLSocket sSLSocket, @Nullable String str, List<r7> list) throws IOException {
    }

    public ta b(X509TrustManager x509TrustManager) {
        return new pa(x509TrustManager.getAcceptedIssuers());
    }

    @Nullable
    public String b(SSLSocket sSLSocket) {
        return null;
    }

    public SSLContext b() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    public void b(SSLSocketFactory sSLSocketFactory) {
    }

    public boolean b(String str) {
        return true;
    }

    @Nullable
    public X509TrustManager c(SSLSocketFactory sSLSocketFactory) {
        try {
            Object objA = a(sSLSocketFactory, Class.forName("sun.security.ssl.SSLContextImpl"), com.umeng.analytics.pro.f.X);
            if (objA == null) {
                return null;
            }
            return (X509TrustManager) a(objA, X509TrustManager.class, "trustManager");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}

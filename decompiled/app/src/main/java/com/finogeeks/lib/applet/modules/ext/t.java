package com.finogeeks.lib.applet.modules.ext;

import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.f.c.a0;
import com.finogeeks.lib.applet.f.c.x;
import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OkHttp.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002\u001a.\u0010\f\u001a\u00020\r*\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u001a\u001e\u0010\u0011\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007\u001a\u001c\u0010\u0017\u001a\u00020\r*\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u001a\n\u0010\u001a\u001a\u00020\u001b*\u00020\u001b\u001a\n\u0010\u001c\u001a\u00020\u0012*\u00020\u0012\u001a\u001a\u0010\u001d\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002\u001a\n\u0010\u001e\u001a\u00020\u0012*\u00020\u0012\"'\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00018@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001f"}, d2 = {"cookieJarMap", "", "", "Lcom/finogeeks/lib/applet/rest/cookiejar/ClearableCookieJar;", "getCookieJarMap", "()Ljava/util/Map;", "cookieJarMap$delegate", "Lkotlin/Lazy;", "getCookieJar", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "appId", "addCommonHeaders", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Request$Builder;", "sdkKey", "sdkFingerprint", "encryptionType", "addHttpLoggingInterceptor", "Lcom/finogeeks/lib/applet/externallib/okhttp3/OkHttpClient$Builder;", "isDebugMode", "", "level", "Lcom/finogeeks/lib/applet/externallib/okhttp3/logging/HttpLoggingInterceptor$Level;", "addNonBlankHeader", "name", "value", "emptyDataResponse", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "ignoreCertAuth", "setCookieJar", "sslSocketCompat", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class t {

    /* JADX INFO: compiled from: OkHttp.kt */
    static final class a extends Lambda implements Function0<Map<String, Object>> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<String, Object> invoke() {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: compiled from: OkHttp.kt */
    static final class b implements HostnameVerifier {
        public static final b a = new b();

        b() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* JADX INFO: compiled from: OkHttp.kt */
    public static final class c implements X509TrustManager {
        c() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    static {
        new KProperty[1][0] = Reflection.property0(new PropertyReference0Impl(Reflection.getOrCreateKotlinPackage(t.class, "finapplet_release"), "cookieJarMap", "getCookieJarMap()Ljava/util/Map;"));
        LazyKt.lazy(a.b);
    }

    public static /* synthetic */ x.b a(x.b bVar, boolean z, com.finogeeks.lib.applet.f.c.j0.a.EnumC0076a enumC0076a, int i, Object obj) {
        if ((i & 2) != 0) {
            enumC0076a = com.finogeeks.lib.applet.f.c.j0.a.EnumC0076a.HEADERS;
        }
        return a(bVar, z, enumC0076a);
    }

    public static final x.b b(x.b sslSocketCompat) {
        Intrinsics.checkParameterIsNotNull(sslSocketCompat, "$this$sslSocketCompat");
        return sslSocketCompat;
    }

    public static final x.b a(x.b addHttpLoggingInterceptor, boolean z, com.finogeeks.lib.applet.f.c.j0.a.EnumC0076a level) {
        Intrinsics.checkParameterIsNotNull(addHttpLoggingInterceptor, "$this$addHttpLoggingInterceptor");
        Intrinsics.checkParameterIsNotNull(level, "level");
        if (z) {
            addHttpLoggingInterceptor.b(new com.finogeeks.lib.applet.f.c.j0.a().a(level));
        }
        return addHttpLoggingInterceptor;
    }

    public static final x.b a(x.b ignoreCertAuth) {
        Intrinsics.checkParameterIsNotNull(ignoreCertAuth, "$this$ignoreCertAuth");
        c cVar = new c();
        try {
            SSLContext sslContext = SSLContext.getInstance("SSL");
            sslContext.init(null, new c[]{cVar}, null);
            Intrinsics.checkExpressionValueIsNotNull(sslContext, "sslContext");
            SSLSocketFactory socketFactory = sslContext.getSocketFactory();
            Intrinsics.checkExpressionValueIsNotNull(socketFactory, "sslContext.socketFactory");
            b bVar = b.a;
            ignoreCertAuth.a(socketFactory, cVar);
            ignoreCertAuth.a(bVar);
            return ignoreCertAuth;
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(e);
        }
    }

    public static final a0.a a(a0.a addNonBlankHeader, String name, String str) {
        Intrinsics.checkParameterIsNotNull(addNonBlankHeader, "$this$addNonBlankHeader");
        Intrinsics.checkParameterIsNotNull(name, "name");
        if (str == null || StringsKt.isBlank(str)) {
            return addNonBlankHeader;
        }
        a0.a aVarA = addNonBlankHeader.a(name, str);
        Intrinsics.checkExpressionValueIsNotNull(aVarA, "addHeader(name, value)");
        return aVarA;
    }

    public static /* synthetic */ a0.a a(a0.a aVar, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return a(aVar, str, str2, str3);
    }

    public static final a0.a a(a0.a addCommonHeaders, String str, String str2, String str3) {
        Intrinsics.checkParameterIsNotNull(addCommonHeaders, "$this$addCommonHeaders");
        FinAppConfig finAppConfigA = com.finogeeks.lib.applet.main.b.a();
        Map<String, String> customPlatformHeader = finAppConfigA != null ? finAppConfigA.getCustomPlatformHeader() : null;
        if (customPlatformHeader != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : customPlatformHeader.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && key.length() != 0 && value != null && value.length() != 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                addCommonHeaders.a((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        a0.a aVarA = addCommonHeaders.a("mop-sdk-key", u.g(str)).a("mop-sdk-version", "android_2.54.3");
        if (str3 == null) {
            str3 = FinAppConfig.ENCRYPTION_TYPE_MD5;
        }
        a0.a aVarA2 = aVarA.a("mop-encryption-type", str3).a("Connection", "close");
        Intrinsics.checkExpressionValueIsNotNull(aVarA2, "apply {\n        // 添加自定义…ION_VALUE_CLOSE\n        )");
        a0.a aVarA3 = a(aVarA2, "mop-sdk-fingerprint", str2);
        if (u.b((CharSequence) com.finogeeks.lib.applet.utils.f.b())) {
            a(aVarA3, "mop-app-version", com.finogeeks.lib.applet.utils.f.b());
        }
        return aVarA3;
    }
}

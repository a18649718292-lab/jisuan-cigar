package com.finogeeks.lib.applet.utils;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinAppInfo;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.w9;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.w0, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RefererUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001+B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0004H\u0007J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"H\u0007J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u001eH\u0002J$\u0010%\u001a\u0004\u0018\u00010\u001e2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR#\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u00118@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006,"}, d2 = {"Lcom/finogeeks/lib/applet/utils/RefererUtil;", "", "()V", "DEFAULT_APPID", "", "DEFAULT_FILE", "DEFAULT_VERSION", "HEADER_KEY", "TAG", "WXIMG_HOST", "domain", "domain$annotations", "getDomain", "()Ljava/lang/String;", "setDomain", "(Ljava/lang/String;)V", "threadPool", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getThreadPool$finapplet_release", "()Ljava/util/concurrent/ExecutorService;", "threadPool$delegate", "Lkotlin/Lazy;", "applyIgnoreSSLErrors", "", w9.h, "Ljava/net/URLConnection;", "shouldIgnore", "", "generateReplaceJSResponse", "Landroid/webkit/WebResourceResponse;", "jsUrl", "getRefererValue", "finAppInfo", "Lcom/finogeeks/lib/applet/client/FinAppInfo;", "handleResponseHeader", "response", "handleWebResourceResponse", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", FLogCommonTag.REQUEST, "Landroid/webkit/WebResourceRequest;", ImagesContract.URL, "WrappedInputStream", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class RefererUtil {
    static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RefererUtil.class), "threadPool", "getThreadPool$finapplet_release()Ljava/util/concurrent/ExecutorService;"))};
    public static final RefererUtil d = new RefererUtil();
    private static final Lazy b = LazyKt.lazy(c.b);
    private static volatile String c = "";

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.w0$a */
    /* JADX INFO: compiled from: RefererUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\fH\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\fH\u0016J\u0012\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\"\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u001a\u001a\u00020\u000eH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/finogeeks/lib/applet/utils/RefererUtil$WrappedInputStream;", "Ljava/io/InputStream;", "urlConnection", "Ljava/net/URLConnection;", "requestHeaders", "", "", "(Ljava/net/URLConnection;Ljava/util/Map;)V", "getInputStreamException", "Ljava/io/IOException;", "inputStream", "available", "", "close", "", "getInputStream", "throwException", "", "mark", "readlimit", "markSupported", "read", "b", "", DebugKt.DEBUG_PROPERTY_VALUE_OFF, "len", "reset", "skip", "", "n", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class a extends InputStream {
        private volatile InputStream b;
        private volatile IOException c;
        private URLConnection d;
        private final Map<String, String> e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.w0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RefererUtil.kt */
        static final class RunnableC0212a implements Runnable {
            RunnableC0212a() {
            }

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                a.this.a(false);
            }
        }

        public a(URLConnection urlConnection, Map<String, String> map) {
            Intrinsics.checkParameterIsNotNull(urlConnection, "urlConnection");
            this.d = urlConnection;
            this.e = map;
            RefererUtil.d.a().submit(new RunnableC0212a());
        }

        @Override // java.io.InputStream
        public int available() {
            InputStream inputStreamA = a(this, false, 1, null);
            if (inputStreamA == null) {
                Intrinsics.throwNpe();
            }
            return inputStreamA.available();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            InputStream inputStreamA = a(this, false, 1, null);
            if (inputStreamA == null) {
                Intrinsics.throwNpe();
            }
            inputStreamA.close();
        }

        @Override // java.io.InputStream
        public void mark(int readlimit) {
            InputStream inputStreamA = a(this, false, 1, null);
            if (inputStreamA == null) {
                Intrinsics.throwNpe();
            }
            inputStreamA.mark(readlimit);
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            InputStream inputStreamA = a(this, false, 1, null);
            if (inputStreamA == null) {
                Intrinsics.throwNpe();
            }
            return inputStreamA.markSupported();
        }

        @Override // java.io.InputStream
        public int read() {
            InputStream inputStreamA = a(this, false, 1, null);
            if (inputStreamA == null) {
                Intrinsics.throwNpe();
            }
            return inputStreamA.read();
        }

        @Override // java.io.InputStream
        public void reset() throws IOException {
            InputStream inputStreamA = a(this, false, 1, null);
            if (inputStreamA == null) {
                Intrinsics.throwNpe();
            }
            inputStreamA.reset();
        }

        @Override // java.io.InputStream
        public long skip(long n) {
            InputStream inputStreamA = a(this, false, 1, null);
            if (inputStreamA == null) {
                Intrinsics.throwNpe();
            }
            return inputStreamA.skip(n);
        }

        static /* synthetic */ InputStream a(a aVar, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return aVar.a(z);
        }

        @Override // java.io.InputStream
        public int read(byte[] b) {
            InputStream inputStreamA = a(this, false, 1, null);
            if (inputStreamA == null) {
                Intrinsics.throwNpe();
            }
            return inputStreamA.read(b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:26:0x003b A[Catch: IOException -> 0x0084, all -> 0x008f, TryCatch #0 {IOException -> 0x0084, blocks: (B:12:0x0011, B:15:0x0019, B:17:0x001d, B:33:0x007b, B:24:0x0033, B:26:0x003b, B:28:0x0050, B:29:0x0058, B:31:0x005e, B:32:0x0074, B:20:0x0028), top: B:48:0x0011, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0050 A[Catch: IOException -> 0x0084, all -> 0x008f, TryCatch #0 {IOException -> 0x0084, blocks: (B:12:0x0011, B:15:0x0019, B:17:0x001d, B:33:0x007b, B:24:0x0033, B:26:0x003b, B:28:0x0050, B:29:0x0058, B:31:0x005e, B:32:0x0074, B:20:0x0028), top: B:48:0x0011, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x005e A[Catch: IOException -> 0x0084, all -> 0x008f, LOOP:0: B:29:0x0058->B:31:0x005e, LOOP_END, TryCatch #0 {IOException -> 0x0084, blocks: (B:12:0x0011, B:15:0x0019, B:17:0x001d, B:33:0x007b, B:24:0x0033, B:26:0x003b, B:28:0x0050, B:29:0x0058, B:31:0x005e, B:32:0x0074, B:20:0x0028), top: B:48:0x0011, outer: #1 }] */
        public final InputStream a(boolean z) throws IOException {
            URLConnection uRLConnectionOpenConnection;
            Map<String, String> map;
            IOException iOException;
            if (this.b == null) {
                if (z && (iOException = this.c) != null) {
                    throw iOException;
                }
                synchronized (this) {
                    if (this.b == null) {
                        try {
                            URLConnection uRLConnection = this.d;
                            if (!(uRLConnection instanceof HttpURLConnection)) {
                                uRLConnection = null;
                            }
                            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
                            Integer numValueOf = httpURLConnection != null ? Integer.valueOf(httpURLConnection.getResponseCode()) : null;
                            if (numValueOf != null && numValueOf.intValue() == 301) {
                                uRLConnectionOpenConnection = new URL(this.d.getHeaderField("Location")).openConnection();
                                map = this.e;
                                if (map != null) {
                                    for (Map.Entry<String, String> entry : map.entrySet()) {
                                        uRLConnectionOpenConnection.addRequestProperty(entry.getKey(), entry.getValue());
                                    }
                                }
                                Intrinsics.checkExpressionValueIsNotNull(uRLConnectionOpenConnection, "URL(redirectUrl).openCon…                        }");
                                this.d = uRLConnectionOpenConnection;
                            } else if (numValueOf != null && numValueOf.intValue() == 302) {
                                uRLConnectionOpenConnection = new URL(this.d.getHeaderField("Location")).openConnection();
                                map = this.e;
                                if (map != null) {
                                    while (r1.hasNext()) {
                                        uRLConnectionOpenConnection.addRequestProperty(entry.getKey(), entry.getValue());
                                    }
                                }
                                Intrinsics.checkExpressionValueIsNotNull(uRLConnectionOpenConnection, "URL(redirectUrl).openCon…                        }");
                                this.d = uRLConnectionOpenConnection;
                            }
                            this.b = this.d.getInputStream();
                        } catch (IOException e) {
                            this.c = e;
                            if (z) {
                                throw e;
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            return this.b;
        }

        @Override // java.io.InputStream
        public int read(byte[] b, int off, int len) {
            InputStream inputStreamA = a(this, false, 1, null);
            if (inputStreamA == null) {
                Intrinsics.throwNpe();
            }
            return inputStreamA.read(b, off, len);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.w0$b */
    /* JADX INFO: compiled from: RefererUtil.kt */
    public static final class b implements X509TrustManager {
        b() {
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.w0$c */
    /* JADX INFO: compiled from: RefererUtil.kt */
    static final class c extends Lambda implements Function0<ExecutorService> {
        public static final c b = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ExecutorService invoke() {
            return Executors.newCachedThreadPool();
        }
    }

    private RefererUtil() {
    }

    @JvmStatic
    public static final String a(FinAppInfo finAppInfo) {
        Intrinsics.checkParameterIsNotNull(finAppInfo, "finAppInfo");
        if (c.length() == 0) {
            return "";
        }
        String appId = finAppInfo.getAppId();
        String appId2 = (appId == null || appId.length() == 0) ? "tempAppid" : finAppInfo.getAppId();
        String appType = finAppInfo.getAppType();
        return c + g4.n + appId2 + g4.n + ((appType != null && appType.hashCode() == 1090594823 && appType.equals("release")) ? finAppInfo.getAppVersion() : "0") + "/view.html";
    }

    public static final void b(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        c = str;
    }

    public final ExecutorService a() {
        Lazy lazy = b;
        KProperty kProperty = a[0];
        return (ExecutorService) lazy.getValue();
    }

    @JvmStatic
    public static final WebResourceResponse a(String jsUrl) {
        Intrinsics.checkParameterIsNotNull(jsUrl, "jsUrl");
        return new WebResourceResponse("application/javascript", "UTF-8", new URL(jsUrl).openConnection().getInputStream());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:5:0x0018, B:9:0x0030, B:13:0x0039, B:16:0x0049, B:19:0x0051, B:25:0x005d, B:26:0x0077, B:28:0x007d, B:32:0x008c, B:36:0x00a1, B:41:0x00af, B:42:0x00b4, B:43:0x00bc, B:45:0x00c2, B:46:0x00d8, B:35:0x009c), top: B:52:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x007d A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:5:0x0018, B:9:0x0030, B:13:0x0039, B:16:0x0049, B:19:0x0051, B:25:0x005d, B:26:0x0077, B:28:0x007d, B:32:0x008c, B:36:0x00a1, B:41:0x00af, B:42:0x00b4, B:43:0x00bc, B:45:0x00c2, B:46:0x00d8, B:35:0x009c), top: B:52:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008c A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:5:0x0018, B:9:0x0030, B:13:0x0039, B:16:0x0049, B:19:0x0051, B:25:0x005d, B:26:0x0077, B:28:0x007d, B:32:0x008c, B:36:0x00a1, B:41:0x00af, B:42:0x00b4, B:43:0x00bc, B:45:0x00c2, B:46:0x00d8, B:35:0x009c), top: B:52:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:5:0x0018, B:9:0x0030, B:13:0x0039, B:16:0x0049, B:19:0x0051, B:25:0x005d, B:26:0x0077, B:28:0x007d, B:32:0x008c, B:36:0x00a1, B:41:0x00af, B:42:0x00b4, B:43:0x00bc, B:45:0x00c2, B:46:0x00d8, B:35:0x009c), top: B:52:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:41:0x00af A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:5:0x0018, B:9:0x0030, B:13:0x0039, B:16:0x0049, B:19:0x0051, B:25:0x005d, B:26:0x0077, B:28:0x007d, B:32:0x008c, B:36:0x00a1, B:41:0x00af, B:42:0x00b4, B:43:0x00bc, B:45:0x00c2, B:46:0x00d8, B:35:0x009c), top: B:52:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2 A[Catch: Exception -> 0x00f3, LOOP:1: B:43:0x00bc->B:45:0x00c2, LOOP_END, TryCatch #0 {Exception -> 0x00f3, blocks: (B:5:0x0018, B:9:0x0030, B:13:0x0039, B:16:0x0049, B:19:0x0051, B:25:0x005d, B:26:0x0077, B:28:0x007d, B:32:0x008c, B:36:0x00a1, B:41:0x00af, B:42:0x00b4, B:43:0x00bc, B:45:0x00c2, B:46:0x00d8, B:35:0x009c), top: B:52:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:? A[LOOP:0: B:26:0x0077->B:56:?, LOOP_END, SYNTHETIC] */
    @JvmStatic
    public static final WebResourceResponse a(Host host, WebResourceRequest webResourceRequest, String url) {
        Map<String, String> linkedHashMap;
        boolean z;
        URLConnection urlConnection;
        String strA;
        Iterator it;
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(url, "url");
        if (c.length() == 0) {
            return null;
        }
        try {
            FinAppInfo c2 = host.getC();
            FinAppConfig finAppConfig = host.getFinAppConfig();
            URL url2 = new URL(url);
            String host2 = url2.getHost();
            boolean z2 = true;
            if (host2 != null && StringsKt.contains$default((CharSequence) host2, (CharSequence) "_", false, 2, (Object) null)) {
                return null;
            }
            if (webResourceRequest != null) {
                linkedHashMap = webResourceRequest.getRequestHeaders();
                String str = linkedHashMap.get("Accept");
                if (str != null && (StringsKt.contains$default((CharSequence) str, (CharSequence) "image/", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "font/", false, 2, (Object) null))) {
                    z = true;
                }
                if (!z) {
                    it = CollectionsKt.listOf((Object[]) new String[]{".jpg", ".png", ".jpeg", ".webp", ".gif", ".ttf", ".otf"}).iterator();
                    while (it.hasNext()) {
                        if (StringsKt.endsWith(url, (String) it.next(), true)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    return null;
                }
                urlConnection = url2.openConnection();
                d.a(urlConnection, finAppConfig.isIgnoreWebviewCertAuth());
                if (linkedHashMap != null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                strA = a(c2);
                if (strA.length() > 0) {
                    z2 = false;
                }
                if (z2) {
                    linkedHashMap.put("Referer", strA);
                }
                for (Map.Entry<String, String> entry : linkedHashMap.entrySet()) {
                    urlConnection.addRequestProperty(entry.getKey(), entry.getValue());
                }
                String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(url);
                Intrinsics.checkExpressionValueIsNotNull(urlConnection, "urlConnection");
                return d.a(new WebResourceResponse(strGuessContentTypeFromName, null, new a(urlConnection, linkedHashMap)));
            }
            linkedHashMap = null;
            z = false;
            if (!z) {
                it = CollectionsKt.listOf((Object[]) new String[]{".jpg", ".png", ".jpeg", ".webp", ".gif", ".ttf", ".otf"}).iterator();
                while (it.hasNext()) {
                    if (StringsKt.endsWith(url, (String) it.next(), true)) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                return null;
            }
            urlConnection = url2.openConnection();
            d.a(urlConnection, finAppConfig.isIgnoreWebviewCertAuth());
            if (linkedHashMap != null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            strA = a(c2);
            if (strA.length() > 0) {
                z2 = false;
            }
            if (z2) {
                linkedHashMap.put("Referer", strA);
            }
            while (r0.hasNext()) {
                urlConnection.addRequestProperty(entry.getKey(), entry.getValue());
            }
            String strGuessContentTypeFromName2 = URLConnection.guessContentTypeFromName(url);
            Intrinsics.checkExpressionValueIsNotNull(urlConnection, "urlConnection");
            return d.a(new WebResourceResponse(strGuessContentTypeFromName2, null, new a(urlConnection, linkedHashMap)));
        } catch (Exception e) {
            FLog.e("RefererUtil", "handleWebResourceResponse error! url:" + url, e);
            return null;
        }
    }

    private final WebResourceResponse a(WebResourceResponse webResourceResponse) {
        Map<String, String> responseHeaders = webResourceResponse.getResponseHeaders();
        if (responseHeaders == null) {
            responseHeaders = new LinkedHashMap<>();
        }
        responseHeaders.put("Access-Control-Allow-Origin", "*");
        responseHeaders.put("Access-Control-Allow-Headers", com.huawei.hms.network.embedded.x0.KEY_CONTENT_TYPE);
        webResourceResponse.setResponseHeaders(responseHeaders);
        return webResourceResponse;
    }

    public final void a(URLConnection uRLConnection, boolean z) throws NoSuchAlgorithmException, KeyManagementException {
        if (z && (uRLConnection instanceof HttpsURLConnection)) {
            TrustManager[] trustManagerArr = {new b()};
            SSLContext sc = SSLContext.getInstance("TLS");
            sc.init(null, trustManagerArr, new SecureRandom());
            Intrinsics.checkExpressionValueIsNotNull(sc, "sc");
            ((HttpsURLConnection) uRLConnection).setSSLSocketFactory(sc.getSocketFactory());
        }
    }
}

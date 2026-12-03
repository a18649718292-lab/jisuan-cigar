package com.finogeeks.lib.applet.modules.webview;

import android.net.Uri;
import android.os.AsyncTask;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebViewCookieManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0006j\b\u0012\u0004\u0012\u00020\u0004`\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\r2\u0012\b\u0001\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u0003¨\u0006\u001c"}, d2 = {"Lcom/finogeeks/lib/applet/modules/webview/WebViewCookieManager;", "", "<init>", "()V", "", "domain", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getHostKeys", "(Ljava/lang/String;)Ljava/util/HashSet;", "Landroid/webkit/ValueCallback;", "", "callback", "", "removeAllCookies", "(Landroid/webkit/ValueCallback;)V", "removeCookie", "(Ljava/lang/String;)V", "", "domains", "removeCookies", "(Ljava/util/List;)V", ImagesContract.URL, "cookie", "setCookie", "(Ljava/lang/String;Ljava/lang/String;)V", "toSyncCookies", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class WebViewCookieManager {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.c$a */
    /* JADX INFO: compiled from: WebViewCookieManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.c$b */
    /* JADX INFO: compiled from: WebViewCookieManager.kt */
    static final class b<T> implements ValueCallback<Boolean> {
        public static final b a = new b();

        b() {
        }

        @Override // android.webkit.ValueCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(Boolean bool) {
            FLog.i$default("CookieManager", "removeAllCookies:" + bool, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.webview.c$c */
    /* JADX INFO: compiled from: WebViewCookieManager.kt */
    static final class c implements Runnable {
        public static final c b = new c();

        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            CookieManager.getInstance().flush();
        }
    }

    static {
        new a(null);
    }

    private final HashSet<String> b(String str) {
        HashSet<String> hashSet = new HashSet<>();
        Uri uri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(domain)");
        String host = uri.getHost();
        if (host != null) {
            Intrinsics.checkExpressionValueIsNotNull(host, "Uri.parse(domain).host ?: return hostKeys");
            hashSet.add(host);
            hashSet.add("." + host);
            if (StringsKt.indexOf$default((CharSequence) host, ".", 0, false, 6, (Object) null) != StringsKt.lastIndexOf$default((CharSequence) host, ".", 0, false, 6, (Object) null)) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) host, '.', 0, false, 6, (Object) null);
                if (host == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring = host.substring(iIndexOf$default);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                hashSet.add(strSubstring);
            }
        }
        return hashSet;
    }

    public final void a(List<String> domains) {
        Intrinsics.checkParameterIsNotNull(domains, "domains");
        FLog.d$default("WebViewCookieManager", "removeCookies : " + domains, null, 4, null);
        Iterator<T> it = domains.iterator();
        while (it.hasNext()) {
            a((String) it.next());
        }
    }

    private final void a() {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(c.b);
    }

    public final void a(ValueCallback<Boolean> valueCallback) {
        if (valueCallback == null) {
            valueCallback = b.a;
        }
        CookieManager.getInstance().removeAllCookies(valueCallback);
        a();
    }

    public final void a(String domain) {
        String cookie;
        Intrinsics.checkParameterIsNotNull(domain, "domain");
        CookieManager cookieManager = CookieManager.getInstance();
        if (cookieManager == null || (cookie = cookieManager.getCookie(domain)) == null) {
            return;
        }
        Iterator it = StringsKt.split$default((CharSequence) cookie, new String[]{";"}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            List listSplit$default = StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 2) {
                HashSet<String> hashSetB = b(domain);
                if (!hashSetB.isEmpty()) {
                    Iterator<String> it2 = hashSetB.iterator();
                    while (it2.hasNext()) {
                        cookieManager.setCookie(it2.next(), ((String) listSplit$default.get(0)) + "=; Expires=Mon, 1 Jan 1970 00:00:00 GMT");
                    }
                }
            }
        }
        cookieManager.flush();
    }

    public final void a(String url, String cookie) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(cookie, "cookie");
        CookieManager cookieManager = CookieManager.getInstance();
        if (cookieManager != null) {
            cookieManager.removeExpiredCookie();
            cookieManager.setCookie(url, cookie);
            cookieManager.flush();
        }
    }
}

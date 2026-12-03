package com.finogeeks.lib.applet.i.domain;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.webkit.URLUtil;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.appletdir.AppletStoreDirProvider;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.log.FLogCommonTag;
import com.finogeeks.lib.applet.modules.mediaviewer.MediaViewerData;
import com.finogeeks.lib.applet.p009page.view.webview.FinHTMLWebViewClient;
import com.finogeeks.lib.applet.p012rest.model.AppRuntimeDomain;
import com.finogeeks.lib.applet.p012rest.model.Domain;
import com.finogeeks.lib.applet.p012rest.model.ServiceDomain;
import com.finogeeks.lib.applet.utils.URLUtils;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.network.base.util.HttpUtils;
import com.huawei.hms.network.embedded.v6;
import com.umeng.analytics.pro.f;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.i.c.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: DomainChecker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001/B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0014\u0010\u000eJ\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\u000eJ\u0017\u0010\u0019\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0019\u0010\u000eJ'\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010\u001eJ'\u0010\"\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J'\u0010'\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\"\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.¨\u00060"}, d2 = {"Lcom/finogeeks/lib/applet/modules/domain/DomainChecker;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;", "appRuntimeDomain", "", "isTemp", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;Z)V", "", ImagesContract.URL, "Lcom/finogeeks/lib/applet/modules/domain/DomainCheckResult;", "checkBusinessDomain", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/modules/domain/DomainCheckResult;", "type", "", "typeDomains", "checkDomain", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/finogeeks/lib/applet/modules/domain/DomainCheckResult;", "checkDownloadDomain", "checkPortExceedsLimit", "(Ljava/lang/String;)Z", "checkRequestDomain", "checkSocketDomain", "checkUploadDomain", "domains", "checkUrlInDomains", "(Ljava/lang/String;Ljava/util/List;)Z", "getBody", "(Ljava/lang/String;)Ljava/lang/String;", "getCachedUrl", "oldPrefix", "newPrefix", "getReplacedUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", f.X, "needAction", "overrideUrlLoading", "(Landroid/content/Context;Ljava/lang/String;Z)Z", "Lcom/finogeeks/lib/applet/rest/model/AppRuntimeDomain;", "", "cachedUrls", "Ljava/util/Map;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Z", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class DomainChecker {
    private final Map<String, String> a;
    private final Host b;
    private final AppRuntimeDomain c;
    private final boolean d;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.c.c$a */
    /* JADX INFO: compiled from: DomainChecker.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public DomainChecker(Host host, AppRuntimeDomain appRuntimeDomain, boolean z) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
        this.c = appRuntimeDomain;
        this.d = z;
        this.a = new LinkedHashMap();
    }

    private final boolean g(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            URL url = new URL(URLUtils.a.a(new Regex("^ws://").replace(new Regex("^wss://").replace(str, "https://"), HttpUtils.HTTP_PREFIX)));
            Integer numValueOf = Integer.valueOf(url.getPort());
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : url.getDefaultPort();
            return 1 > iIntValue || 65535 < iIntValue;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final String h(String str) throws UnsupportedEncodingException {
        String strSubstringAfter = StringsKt.substringAfter(str, "?", "");
        if (strSubstringAfter.length() == 0) {
            return null;
        }
        Object[] array = StringsKt.split$default((CharSequence) strSubstringAfter, new String[]{ContainerUtils.FIELD_DELIMITER}, false, 0, 6, (Object) null).toArray(new String[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        for (String str2 : (String[]) array) {
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, "=", 0, false, 6, (Object) null);
            if (iIndexOf$default > 0 && iIndexOf$default < str2.length() - 1) {
                if (str2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring = str2.substring(0, iIndexOf$default);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                if (StringsKt.equals("body", strSubstring, true)) {
                    int i = iIndexOf$default + 1;
                    if (str2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String strSubstring2 = str2.substring(i);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                    if (StringsKt.isBlank(strSubstring2)) {
                        return "";
                    }
                    String strDecode = URLDecoder.decode(strSubstring2, "UTF-8");
                    Intrinsics.checkExpressionValueIsNotNull(strDecode, "URLDecoder.decode(body, \"UTF-8\")");
                    return strDecode;
                }
            }
        }
        return null;
    }

    public final b a(String str) {
        Domain business;
        if (!URLUtil.isNetworkUrl(str)) {
            return b.LEGAL;
        }
        AppRuntimeDomain appRuntimeDomain = this.c;
        return a("business", (appRuntimeDomain == null || (business = appRuntimeDomain.getBusiness()) == null) ? null : business.getDomains(), str);
    }

    public final b b(String str) {
        ServiceDomain service;
        AppRuntimeDomain appRuntimeDomain = this.c;
        return a(FLogCommonTag.DOWNLOAD, (appRuntimeDomain == null || (service = appRuntimeDomain.getService()) == null) ? null : service.getDownload(), str);
    }

    public final b c(String str) {
        ServiceDomain service;
        AppRuntimeDomain appRuntimeDomain = this.c;
        return a(FLogCommonTag.REQUEST, (appRuntimeDomain == null || (service = appRuntimeDomain.getService()) == null) ? null : service.getRequest(), str);
    }

    public final b d(String str) {
        ServiceDomain service;
        AppRuntimeDomain appRuntimeDomain = this.c;
        return a("socket", (appRuntimeDomain == null || (service = appRuntimeDomain.getService()) == null) ? null : service.getSocket(), str);
    }

    public final b e(String str) {
        ServiceDomain service;
        AppRuntimeDomain appRuntimeDomain = this.c;
        return a("upload", (appRuntimeDomain == null || (service = appRuntimeDomain.getService()) == null) ? null : service.getUpload(), str);
    }

    public final String f(String type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return this.a.get(type);
    }

    private final b a(String str, List<String> list, String str2) {
        Domain whitelist;
        Domain blacklist;
        FLog.d$default("DomainChecker", "checkDomain : " + str + ' ' + list + ' ' + str2, null, 4, null);
        this.a.put(str, str2);
        if (g(str2)) {
            return b.ILLEGAL_PORT_EXCEEDS_LIMIT;
        }
        if (this.d) {
            return b.LEGAL;
        }
        if (this.b.getC().isLocalApplet() && this.c == null) {
            return b.LEGAL;
        }
        if (str2 != null && !StringsKt.isBlank(str2) && !Intrinsics.areEqual(str2, "null")) {
            AppRuntimeDomain appRuntimeDomain = this.c;
            if (a(str2, (appRuntimeDomain == null || (blacklist = appRuntimeDomain.getBlacklist()) == null) ? null : blacklist.getDomains())) {
                FLog.d$default("DomainChecker", "url in blacklist", null, 4, null);
                return b.ILLEGAL_IN_BLACKLIST;
            }
            if (this.b.getC().isLocalInterfaceApplet()) {
                AppRuntimeDomain appRuntimeDomain2 = this.c;
                if ((appRuntimeDomain2 != null ? appRuntimeDomain2.getWhitelist() : null) == null) {
                    return b.LEGAL;
                }
            }
            AppRuntimeDomain appRuntimeDomain3 = this.c;
            List<String> domains = (appRuntimeDomain3 == null || (whitelist = appRuntimeDomain3.getWhitelist()) == null) ? null : whitelist.getDomains();
            if (domains != null && domains.contains(".*")) {
                FLog.d$default("DomainChecker", "url is legal", null, 4, null);
                return b.LEGAL;
            }
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            if (domains == null) {
                domains = CollectionsKt.emptyList();
            }
            if (a(str2, CollectionsKt.plus((Collection) list, (Iterable) domains))) {
                FLog.d$default("DomainChecker", "url is legal", null, 4, null);
                return b.LEGAL;
            }
            FLog.d$default("DomainChecker", "url not in domain list", null, 4, null);
            return b.ILLEGAL_NOT_IN_DOMAIN_LIST;
        }
        return b.ILLEGAL_NOT_IN_DOMAIN_LIST;
    }

    private final boolean a(String str, List<String> list) {
        if (list != null && !list.isEmpty()) {
            for (String str2 : list) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                if (str == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = str.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (StringsKt.startsWith$default(lowerCase, str2, false, 2, (Object) null)) {
                    return true;
                }
                if (StringsKt.split$default((CharSequence) str2, new String[]{v6.b.e}, false, 0, 6, (Object) null).size() == 2) {
                    if (Regex.find$default(new Regex("^" + StringsKt.replace$default(StringsKt.replace$default(str2, ".", "\\.", false, 4, (Object) null), "*\\.", "([a-zA-Z0-9\\-_]+\\.)+", false, 4, (Object) null) + "(?![0-9a-zA-Z\\-\\.])"), str, 0, 2, null) != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean a(Context context, String url, boolean z) {
        String str;
        String str2;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(url, "url");
        String string = context.getString(R.string.fin_applet_router_url_scheme);
        Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(R.stri…applet_router_url_scheme)");
        if (StringsKt.startsWith$default(url, FinHTMLWebViewClient.URL_PREFIX_TEL, false, 2, (Object) null)) {
            try {
                context.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(url)));
            } catch (Exception e) {
                e.printStackTrace();
                FLog.e$default("DomainChecker", "start intent with url : " + url + " failed, " + e.getLocalizedMessage(), null, 4, null);
            }
            return true;
        }
        if (StringsKt.startsWith$default(url, FinHTMLWebViewClient.URL_PREFIX_SMS, false, 2, (Object) null)) {
            try {
                String strA = a(url, "sms://", FinHTMLWebViewClient.URL_PREFIX_SMS);
                Intent intentPutExtra = new Intent("android.intent.action.SENDTO", Uri.parse(strA)).putExtra("sms_body", h(strA));
                Intrinsics.checkExpressionValueIsNotNull(intentPutExtra, "Intent(Intent.ACTION_SEN…y\", getBody(replacedUrl))");
                context.startActivity(intentPutExtra);
            } catch (Exception e2) {
                e2.printStackTrace();
                FLog.e$default("DomainChecker", "start intent with url : " + url + " failed, " + e2.getLocalizedMessage(), null, 4, null);
            }
            return true;
        }
        if (StringsKt.startsWith$default(url, "mailto:", false, 2, (Object) null)) {
            try {
                String strA2 = a(url, "mailto://", "mailto:");
                Intent intentPutExtra2 = new Intent("android.intent.action.SENDTO", Uri.parse(strA2)).putExtra("android.intent.extra.TEXT", h(strA2));
                Intrinsics.checkExpressionValueIsNotNull(intentPutExtra2, "Intent(Intent.ACTION_SEN…XT, getBody(replacedUrl))");
                context.startActivity(intentPutExtra2);
            } catch (Exception e3) {
                e3.printStackTrace();
                FLog.e$default("DomainChecker", "start intent with url : " + url + " failed, " + e3.getLocalizedMessage(), null, 4, null);
            }
            return true;
        }
        if ((!u.b((CharSequence) string) || !StringsKt.startsWith$default(url, string, false, 2, (Object) null)) && !StringsKt.startsWith$default(url, FinHTMLWebViewClient.URL_PREFIX_ALIPAY, false, 2, (Object) null) && !StringsKt.startsWith$default(url, FinHTMLWebViewClient.URL_PREFIX_WEIXIN, false, 2, (Object) null)) {
            String[] schemes = this.b.getC().getSchemes();
            if (schemes != null) {
                int length = schemes.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        str2 = null;
                        break;
                    }
                    str2 = schemes[i];
                    if (u.b((CharSequence) str2) && StringsKt.startsWith$default(url, str2, false, 2, (Object) null)) {
                        break;
                    }
                    i++;
                }
                if (str2 != null) {
                    try {
                        Intent data = new Intent().setAction("android.intent.action.VIEW").addFlags(268435456).setData(Uri.parse(url));
                        Intrinsics.checkExpressionValueIsNotNull(data, "Intent().setAction(Inten… .setData(Uri.parse(url))");
                        context.startActivity(data);
                        return true;
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        FLog.e$default("DomainChecker", "start intent with url : " + url + " failed, " + e4.getLocalizedMessage(), null, 4, null);
                        return true;
                    }
                }
            } else {
                String[] schemes2 = this.b.getFinAppConfig().getSchemes();
                if (schemes2 == null) {
                    str = null;
                    break;
                }
                int length2 = schemes2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        str = null;
                        break;
                    }
                    str = schemes2[i2];
                    if (u.b((CharSequence) str) && StringsKt.startsWith$default(url, str, false, 2, (Object) null)) {
                        break;
                    }
                    i2++;
                }
                if (str != null) {
                    try {
                        Intent data2 = new Intent().setAction("android.intent.action.VIEW").addFlags(268435456).setData(Uri.parse(url));
                        Intrinsics.checkExpressionValueIsNotNull(data2, "Intent().setAction(Inten… .setData(Uri.parse(url))");
                        context.startActivity(data2);
                        return true;
                    } catch (Exception e5) {
                        e5.printStackTrace();
                        FLog.e$default("DomainChecker", "start intent with url : " + url + " failed, " + e5.getLocalizedMessage(), null, 4, null);
                        return true;
                    }
                }
            }
            if (!z && !StringsKt.startsWith$default(url, "http", false, 2, (Object) null) && (!Intrinsics.areEqual(url, "about:blank"))) {
                return true;
            }
            if (StringsKt.contains$default((CharSequence) url, (CharSequence) FinHTMLWebViewClient.URL_FROM_WXGZH_IMG, false, 2, (Object) null)) {
                Activity activity = (Activity) (context instanceof Activity ? context : null);
                if (activity != null) {
                    AppletStoreDirProvider appletStoreDirProviderCreateByAppConfig = AppletStoreDirProvider.INSTANCE.createByAppConfig(context, this.b.getAppConfig());
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new MediaViewerData(1, url, true));
                    String appId = this.b.getAppId();
                    String absolutePath = appletStoreDirProviderCreateByAppConfig.getDirForWrite().getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "storeDirProvider.getDirForWrite().absolutePath");
                    IntentsKt.a(activity, appId, arrayList, 0, absolutePath, (View) null, 16, (Object) null);
                    return true;
                }
            }
            return false;
        }
        try {
            Intent data3 = new Intent().setAction("android.intent.action.VIEW").setData(Uri.parse(url));
            Intrinsics.checkExpressionValueIsNotNull(data3, "Intent().setAction(Inten…).setData(Uri.parse(url))");
            context.startActivity(data3);
            return true;
        } catch (Exception e6) {
            e6.printStackTrace();
            FLog.e$default("DomainChecker", "start intent with url : " + url + " failed, " + e6.getLocalizedMessage(), null, 4, null);
            return true;
        }
    }

    private final String a(String str, String str2, String str3) {
        String strReplace$default = StringsKt.replace$default(str, str2, str3, false, 4, (Object) null);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strReplace$default, "?", 0, false, 6, (Object) null);
        return (iIndexOf$default == -1 || iIndexOf$default > StringsKt.indexOf$default((CharSequence) strReplace$default, ContainerUtils.FIELD_DELIMITER, 0, false, 6, (Object) null)) ? StringsKt.replaceFirst$default(strReplace$default, ContainerUtils.FIELD_DELIMITER, "?", false, 4, (Object) null) : strReplace$default;
    }
}

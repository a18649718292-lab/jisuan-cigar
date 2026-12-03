package com.finogeeks.lib.applet.utils;

import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.h1, reason: from Kotlin metadata */
/* JADX INFO: compiled from: URLUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"}, d2 = {"Lcom/finogeeks/lib/applet/utils/URLUtils;", "", "()V", "encodeUrl", "", ImagesContract.URL, "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class URLUtils {
    public static final URLUtils a = new URLUtils();

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.h1$a */
    /* JADX INFO: compiled from: URLUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "segment", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class a extends Lambda implements Function1<String, String> {
        public static final a b = new a();

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.h1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: URLUtils.kt */
        static final class C0209a extends Lambda implements Function1<String, String> {
            public static final C0209a b = new C0209a();

            C0209a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(String it) throws UnsupportedEncodingException {
                Intrinsics.checkParameterIsNotNull(it, "it");
                String strEncode = URLEncoder.encode(it, "UTF-8");
                Intrinsics.checkExpressionValueIsNotNull(strEncode, "URLEncoder.encode(it, \"UTF-8\")");
                return strEncode;
            }
        }

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String segment) {
            Intrinsics.checkParameterIsNotNull(segment, "segment");
            return CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) segment, new String[]{":"}, false, 0, 6, (Object) null), ":", null, null, 0, null, C0209a.b, 30, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.utils.h1$b */
    /* JADX INFO: compiled from: URLUtils.kt */
    static final class b extends Lambda implements Function1<String, String> {
        public static final b b = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String param) {
            Intrinsics.checkParameterIsNotNull(param, "param");
            return StringsKt.substringBefore$default(param, "=", (String) null, 2, (Object) null) + '=' + URLEncoder.encode(StringsKt.substringAfter(param, "=", ""), "UTF-8");
        }
    }

    private URLUtils() {
    }

    public final String a(String url) {
        String strJoinToString$default;
        Intrinsics.checkParameterIsNotNull(url, "url");
        String str = StringsKt.substringBefore$default(url, "://", (String) null, 2, (Object) null) + "://";
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.substringAfter$default(url, "://", (String) null, 2, (Object) null), new String[]{"?"}, false, 2, 2, (Object) null);
        String str2 = (String) listSplit$default.get(0);
        String str3 = (String) CollectionsKt.getOrNull(listSplit$default, 1);
        String strJoinToString$default2 = CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) str2, new String[]{"/"}, false, 0, 6, (Object) null), "/", null, null, 0, null, a.b, 30, null);
        if (str3 == null || (strJoinToString$default = CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) str3, new String[]{ContainerUtils.FIELD_DELIMITER}, false, 0, 6, (Object) null), ContainerUtils.FIELD_DELIMITER, null, null, 0, null, b.b, 30, null)) == null) {
            strJoinToString$default = "";
        }
        if (strJoinToString$default.length() <= 0) {
            return str + strJoinToString$default2;
        }
        return str + strJoinToString$default2 + '?' + strJoinToString$default;
    }
}

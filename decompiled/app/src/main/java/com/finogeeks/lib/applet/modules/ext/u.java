package com.finogeeks.lib.applet.modules.ext;

import android.text.TextUtils;
import android.util.Patterns;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.main.FinAppEnv;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.gson.JsonSyntaxException;
import com.huawei.hms.framework.common.ContainerUtils;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: String.kt */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static /* synthetic */ String a(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = null;
        }
        return c(str, str2);
    }

    public static final String b(String fileExtension) {
        Intrinsics.checkParameterIsNotNull(fileExtension, "$this$fileExtension");
        return StringsKt.substringAfterLast(fileExtension, ".", "");
    }

    public static final String c(String fileName) {
        Intrinsics.checkParameterIsNotNull(fileName, "$this$fileName");
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(fileName, "/", (String) null, 2, (Object) null);
        if (StringsKt.isBlank(strSubstringAfterLast$default)) {
            return null;
        }
        return strSubstringAfterLast$default;
    }

    public static final boolean d(String str) {
        if (str != null) {
            return StringsKt.startsWith(str, "https%3A%2F%2F", true) || StringsKt.startsWith(str, "http%3A%2F%2F", true);
        }
        return false;
    }

    public static final boolean e(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt.startsWith$default(str, "ws:", false, 2, (Object) null) || StringsKt.startsWith$default(str, "wss:", false, 2, (Object) null);
    }

    public static final boolean f(String str) {
        if (str == null || !Patterns.WEB_URL.matcher(str).matches()) {
            return false;
        }
        try {
            new URL(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final String g(String str) {
        return str != null ? str : "";
    }

    public static final String h(String str) {
        String strSubstringBefore$default;
        if (str != null && !StringsKt.isBlank(str)) {
            String strRemoveSuffix = null;
            if (str != null && (strSubstringBefore$default = StringsKt.substringBefore$default(str, "?", (String) null, 2, (Object) null)) != null) {
                strRemoveSuffix = StringsKt.removeSuffix(strSubstringBefore$default, (CharSequence) ".html");
            }
            if (strRemoveSuffix != null && !StringsKt.isBlank(strRemoveSuffix)) {
                return strRemoveSuffix;
            }
        }
        return "";
    }

    public static final String i(String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            String string = (str == null || !StringsKt.endsWith$default(str, ".html", false, 2, (Object) null)) ? str : StringsKt.removeSuffix(StringsKt.substringBefore$default(str, "?", (String) null, 2, (Object) null), (CharSequence) ".html").toString();
            if (str != null && StringsKt.endsWith$default(str, ".webview.js", false, 2, (Object) null)) {
                string = StringsKt.removeSuffix(StringsKt.substringBefore$default(str, "?", (String) null, 2, (Object) null), (CharSequence) ".webview.js").toString();
            }
            if (str != null && StringsKt.endsWith$default(str, ".appservice.js", false, 2, (Object) null)) {
                string = StringsKt.removeSuffix(StringsKt.substringBefore$default(str, "?", (String) null, 2, (Object) null), (CharSequence) ".appservice.js").toString();
            }
            if (string != null && !StringsKt.isBlank(string)) {
                return string;
            }
        }
        return "";
    }

    public static final String j(String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            String strSubstringBefore$default = str != null ? StringsKt.substringBefore$default(str, "?", (String) null, 2, (Object) null) : null;
            if (strSubstringBefore$default != null && !StringsKt.isBlank(strSubstringBefore$default)) {
                if (StringsKt.endsWith$default(strSubstringBefore$default, ".html", false, 2, (Object) null)) {
                    return strSubstringBefore$default;
                }
                return strSubstringBefore$default + ".html";
            }
        }
        return "";
    }

    public static final Map<String, String> k(String parseQuery) {
        Intrinsics.checkParameterIsNotNull(parseQuery, "$this$parseQuery");
        List listSplit$default = StringsKt.split$default((CharSequence) parseQuery, new String[]{ContainerUtils.FIELD_DELIMITER}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            List listSplit$default2 = StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
            Pair pair = listSplit$default2.size() == 2 ? TuplesKt.to(listSplit$default2.get(0), listSplit$default2.get(1)) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    public static final String l(String str) {
        return (str == null || StringsKt.isBlank(str)) ? "" : StringsKt.replace$default(str, ".html", "", false, 4, (Object) null);
    }

    public static final String m(String str) {
        return (str == null || StringsKt.isBlank(str)) ? "" : StringsKt.substringBefore$default(str, "?", (String) null, 2, (Object) null);
    }

    public static final String n(String str) {
        int iIndexOf$default;
        if (str == null || StringsKt.isBlank(str) || (iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null)) == -1 || iIndexOf$default == str.length() - 1) {
            return "";
        }
        String strSubstring = str.substring(iIndexOf$default + 1, str.length());
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String a(String str, String defaultValue) {
        Intrinsics.checkParameterIsNotNull(defaultValue, "defaultValue");
        return (str == null || str.length() == 0) ? defaultValue : str;
    }

    public static final String b(String replaceApplet, String str) {
        String strReplace$default;
        Intrinsics.checkParameterIsNotNull(replaceApplet, "$this$replaceApplet");
        return (str == null || (strReplace$default = StringsKt.replace$default(StringsKt.replace$default(replaceApplet, "小程序", str, false, 4, (Object) null), "mini-app", str, false, 4, (Object) null)) == null) ? replaceApplet : strReplace$default;
    }

    public static final String a(String str, Function1<? super String, String> defaultValueProvider) {
        Intrinsics.checkParameterIsNotNull(defaultValueProvider, "defaultValueProvider");
        return (str == null || str.length() == 0) ? defaultValueProvider.invoke(str) : str;
    }

    public static final boolean b(CharSequence charSequence) {
        return (charSequence == null || TextUtils.isEmpty(charSequence)) ? false : true;
    }

    public static final String c(String str, String str2) {
        String appletText;
        if (str == null) {
            return "";
        }
        if (FinAppEnv.INSTANCE.isAppletProcess()) {
            appletText = FinAppEnv.INSTANCE.getFinAppConfig().getAppletText();
        } else {
            FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
            appletText = finAppConfig != null ? finAppConfig.getAppletText() : null;
        }
        if ((StringsKt.contains$default((CharSequence) str, (CharSequence) "小程序", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "mini-app", false, 2, (Object) null)) && appletText != null && !StringsKt.isBlank(appletText)) {
            if (str2 != null && str2.length() != 0) {
                str = StringsKt.replace$default(str, str2, "!@#", false, 4, (Object) null);
            }
            String str3 = appletText;
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(str, "小程序", str3, false, 4, (Object) null), "mini-app", str3, false, 4, (Object) null);
            return (str2 == null || str2.length() == 0) ? strReplace$default : StringsKt.replace$default(strReplace$default, "!@#", str2, false, 4, (Object) null);
        }
        return g(str);
    }

    public static final boolean a(CharSequence isDigitsOnly) {
        Intrinsics.checkParameterIsNotNull(isDigitsOnly, "$this$isDigitsOnly");
        if (isDigitsOnly.length() == 0) {
            return false;
        }
        for (int i = 0; i < isDigitsOnly.length(); i++) {
            if (!Character.isDigit(isDigitsOnly.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final <T> T a(String str, Class<T> classOfT) {
        Intrinsics.checkParameterIsNotNull(classOfT, "classOfT");
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        if (h.c(str != null ? Boolean.valueOf(StringsKt.startsWith$default(str, "{", false, 2, (Object) null)) : null)) {
            return null;
        }
        if (h.c(str != null ? Boolean.valueOf(StringsKt.endsWith$default(str, "}", false, 2, (Object) null)) : null)) {
            return null;
        }
        try {
            return (T) CommonKt.getGSon().fromJson(str, (Class) classOfT);
        } catch (JsonSyntaxException e) {
            FLog.e$default("JSON", "json2Object error: " + e, null, 4, null);
            return null;
        }
    }

    public static final String a(String str, int i) {
        if (str == null || i <= 0) {
            return str;
        }
        String strSubstring = str.substring(0, RangesKt.coerceAtMost(str.length(), i));
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String a(String deleteAllWhiteSpaces) {
        Intrinsics.checkParameterIsNotNull(deleteAllWhiteSpaces, "$this$deleteAllWhiteSpaces");
        return new Regex("\\s").replace(deleteAllWhiteSpaces, "");
    }
}

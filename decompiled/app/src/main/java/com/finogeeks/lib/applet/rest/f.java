package com.finogeeks.lib.applet.rest;

import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.finogeeks.lib.applet.utils.b0;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Arrays;
import java.util.Locale;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RestUtil.kt */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final String a(String finAppStoreConfigJson, String... params) {
        Intrinsics.checkParameterIsNotNull(finAppStoreConfigJson, "finAppStoreConfigJson");
        Intrinsics.checkParameterIsNotNull(params, "params");
        FinStoreConfig finStoreConfig = (FinStoreConfig) CommonKt.getGSon().fromJson(finAppStoreConfigJson, FinStoreConfig.class);
        return a(finStoreConfig.getSdkSecret(), finStoreConfig.getCryptType(), (String[]) Arrays.copyOf(params, params.length));
    }

    public static final String a(String sdkSecret, String encryptionType, String... params) {
        String strA;
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        Intrinsics.checkParameterIsNotNull(params, "params");
        String strJoinToString$default = ArraysKt.joinToString$default(params, ContainerUtils.FIELD_DELIMITER, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (!StringsKt.contains$default((CharSequence) strJoinToString$default, (CharSequence) "&secret=", false, 2, (Object) null)) {
            strJoinToString$default = strJoinToString$default + "&secret=" + sdkSecret;
        }
        if (encryptionType.hashCode() == 2650 && encryptionType.equals(FinAppConfig.ENCRYPTION_TYPE_SM)) {
            strA = FinClipSDKCoreUtil.b.a().messageDigestBySM(strJoinToString$default);
        } else {
            strA = b0.a(strJoinToString$default);
        }
        Intrinsics.checkExpressionValueIsNotNull(strA, "when (encryptionType) {\n…(content)\n        }\n    }");
        Locale locale = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
        if (strA == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String upperCase = strA.toUpperCase(locale);
        Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        return upperCase;
    }

    public static final String a(String finAppStoreConfigJson, String content) {
        String strA;
        Intrinsics.checkParameterIsNotNull(finAppStoreConfigJson, "finAppStoreConfigJson");
        Intrinsics.checkParameterIsNotNull(content, "content");
        String cryptType = ((FinStoreConfig) CommonKt.getGSon().fromJson(finAppStoreConfigJson, FinStoreConfig.class)).getCryptType();
        if (cryptType.hashCode() == 2650 && cryptType.equals(FinAppConfig.ENCRYPTION_TYPE_SM)) {
            strA = FinClipSDKCoreUtil.b.a().messageDigestBySM(content);
        } else {
            strA = b0.a(content);
        }
        Intrinsics.checkExpressionValueIsNotNull(strA, "when (finAppletStoreConf…(content)\n        }\n    }");
        Locale locale = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
        if (strA == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String upperCase = strA.toUpperCase(locale);
        Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        return upperCase;
    }
}

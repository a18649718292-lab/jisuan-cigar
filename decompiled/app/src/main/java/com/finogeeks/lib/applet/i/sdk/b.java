package com.finogeeks.lib.applet.i.sdk;

import android.content.Context;
import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.client.FinStoreConfig;
import com.finogeeks.lib.applet.m.a.a;
import com.finogeeks.lib.applet.sdk.api.IInitConfigVerifyHandler;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SDKKeyUtils.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final b a = new b();

    private b() {
    }

    @JvmStatic
    public static final boolean a(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        SDKKeyInfo sDKKeyInfoA = SDKKeyInfo.j.a(str);
        return Intrinsics.areEqual((Object) (sDKKeyInfoA != null ? sDKKeyInfoA.getD() : null), (Object) true);
    }

    public final boolean b(Context context, FinStoreConfig finStoreConfig, IInitConfigVerifyHandler iInitConfigVerifyHandler, String str) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        if (iInitConfigVerifyHandler != null && a(str) && finStoreConfig.getExternalVerify()) {
            if (iInitConfigVerifyHandler == null) {
                Intrinsics.throwNpe();
            }
            return a(this, context, finStoreConfig, iInitConfigVerifyHandler, null, null, null, 56, null);
        }
        SDKKeyInfo sDKKeyInfoA = SDKKeyInfo.j.a(finStoreConfig.getSdkKey());
        if (sDKKeyInfoA != null) {
            return Intrinsics.areEqual(sDKKeyInfoA.getB(), context.getPackageName());
        }
        return false;
    }

    public final boolean a(Context context, FinStoreConfig finStoreConfig, IInitConfigVerifyHandler iInitConfigVerifyHandler, String str) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        if (iInitConfigVerifyHandler != null && a(str) && finStoreConfig.getExternalVerify()) {
            if (iInitConfigVerifyHandler == null) {
                Intrinsics.throwNpe();
            }
            return a(this, context, finStoreConfig, iInitConfigVerifyHandler, null, null, null, 56, null);
        }
        SDKKeyInfo sDKKeyInfoA = SDKKeyInfo.j.a(finStoreConfig.getSdkKey());
        if (sDKKeyInfoA == null || (!Intrinsics.areEqual(sDKKeyInfoA.getB(), context.getPackageName()))) {
            return false;
        }
        return Intrinsics.areEqual((Object) sDKKeyInfoA.getD(), (Object) true);
    }

    public static /* synthetic */ boolean a(b bVar, Context context, FinStoreConfig finStoreConfig, IInitConfigVerifyHandler iInitConfigVerifyHandler, String str, String str2, String str3, int i, Object obj) {
        return bVar.a(context, finStoreConfig, iInitConfigVerifyHandler, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3);
    }

    public final boolean a(Context context, FinStoreConfig finStoreConfig, IInitConfigVerifyHandler verifyHandler, String str, String str2, String finalEncodedNonce) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finStoreConfig, "finStoreConfig");
        Intrinsics.checkParameterIsNotNull(verifyHandler, "verifyHandler");
        if (str == null) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(str, "UUID.randomUUID().toString()");
        }
        FinClipSDKCoreManager finClipSDKCoreManagerA = FinClipSDKCoreUtil.b.a();
        if (str2 == null) {
            str2 = finClipSDKCoreManagerA.messageDigestBySHA(str);
        }
        if (finalEncodedNonce == null) {
            FinClipSDKCoreManager finClipSDKCoreManagerB = a.b();
            Intrinsics.checkExpressionValueIsNotNull(finClipSDKCoreManagerB, "FinClipSDKCoreManagerHolder.getInstance()");
            finalEncodedNonce = finClipSDKCoreManagerA.encodeBySM2(str, finClipSDKCoreManagerB.getSDKCoreSecretKey());
        }
        Intrinsics.checkExpressionValueIsNotNull(finalEncodedNonce, "finalEncodedNonce");
        Map<String, Object> mapVerify = verifyHandler.verify(context, finStoreConfig, finalEncodedNonce);
        Object obj = mapVerify != null ? mapVerify.get("sign") : null;
        return StringsKt.equals(str2, (String) (obj instanceof String ? obj : null), true);
    }
}

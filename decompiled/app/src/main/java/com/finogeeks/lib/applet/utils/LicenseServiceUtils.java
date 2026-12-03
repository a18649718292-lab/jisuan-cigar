package com.finogeeks.lib.applet.utils;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LicenseServiceUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\bJ\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/utils/LicenseServiceUtils;", "", "()V", "decodeBySM2", "", "data", "base64PrivateKey", "getSM2Key", "", "messageDigestSha256", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class LicenseServiceUtils {
    public static final LicenseServiceUtils INSTANCE = new LicenseServiceUtils();

    private LicenseServiceUtils() {
    }

    public final /* synthetic */ String decodeBySM2(String data, String base64PrivateKey) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(base64PrivateKey, "base64PrivateKey");
        return FinClipSDKCoreUtil.b.a().decodeBySM2(data, base64PrivateKey);
    }

    public final /* synthetic */ Map<String, String> getSM2Key() {
        Map<String, String> sM2Key = FinClipSDKCoreUtil.b.a().getSM2Key();
        Intrinsics.checkExpressionValueIsNotNull(sM2Key, "service.sM2Key");
        return sM2Key;
    }

    public final /* synthetic */ String messageDigestSha256(String data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        String strMessageDigestBySHA = FinClipSDKCoreUtil.b.a().messageDigestBySHA(data);
        Intrinsics.checkExpressionValueIsNotNull(strMessageDigestBySHA, "service.messageDigestBySHA(data)");
        return strMessageDigestBySHA;
    }
}

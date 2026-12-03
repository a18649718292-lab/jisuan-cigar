package com.finogeeks.lib.applet.i.sdk;

import android.util.Log;
import com.finogeeks.finclip.sdkcore.manager.FinClipSDKCoreManager;
import com.finogeeks.lib.applet.utils.FinClipSDKCoreUtil;
import com.huawei.hms.framework.common.ContainerUtils;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.i.l.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SDKKeyInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b-\b\u0086\b\u0018\u00002\u00020\u0001:\u00012BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJ\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019Jd\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010!R\"\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b&\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0016R\u0011\u0010,\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b+\u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b-\u0010\u0019R\u0011\u0010/\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b.\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b0\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b1\u0010\u0016¨\u00063"}, d2 = {"Lcom/finogeeks/lib/applet/modules/sdk/SDKKeyInfo;", "", "", "version", "", "bundleID", "", "apm", "offline", "getLicenseConfig", "apiOverride", "shouldGetLicenseQPS", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/finogeeks/lib/applet/modules/sdk/SDKKeyInfo;", "isLegal", "()Z", "Ljava/lang/Boolean;", "getApiOverride", "apiOverride$annotations", "()V", "getApm", "Ljava/lang/String;", "getBundleID", "Ljava/lang/Integer;", "getGetLicenseConfig", "getHasDeviceLicenseRestrict", "hasDeviceLicenseRestrict", "getOffline", "getShouldGetLicenseConfig", "shouldGetLicenseConfig", "getShouldGetLicenseQPS", "getVersion", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final /* data */ class SDKKeyInfo {
    private static SoftReference<HashMap<String, SDKKeyInfo>> h;
    private final Integer a;
    private final String b;
    private final Boolean c;
    private final Boolean d;
    private final Integer e;
    private final Boolean f;
    private final Boolean g;
    public static final b j = new b(null);
    private static final Lazy i = LazyKt.lazy(a.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.l.a$a */
    /* JADX INFO: compiled from: SDKKeyInfo.kt */
    static final class a extends Lambda implements Function0<Regex> {
        public static final a b = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Regex invoke() {
            return new Regex("^\\d+(&.*){1,}$");
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.i.l.a$b */
    /* JADX INFO: compiled from: SDKKeyInfo.kt */
    public static final class b {
        static final /* synthetic */ KProperty[] a = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(b.class), "sdkKeyRegex", "getSdkKeyRegex()Lkotlin/text/Regex;"))};

        private b() {
        }

        public static final /* synthetic */ SoftReference a(b bVar) {
            return SDKKeyInfo.h;
        }

        private final Regex a() {
            Lazy lazy = SDKKeyInfo.i;
            b bVar = SDKKeyInfo.j;
            KProperty kProperty = a[0];
            return (Regex) lazy.getValue();
        }

        private final SDKKeyInfo b(String str) {
            FinClipSDKCoreManager finClipSDKCoreManagerA = FinClipSDKCoreUtil.b.a();
            String strDecodeKeyBySM = finClipSDKCoreManagerA.decodeKeyBySM(str);
            if (strDecodeKeyBySM == null || StringsKt.isBlank(strDecodeKeyBySM) || !a().matches(strDecodeKeyBySM)) {
                strDecodeKeyBySM = finClipSDKCoreManagerA.decodeKey(str);
            }
            String str2 = strDecodeKeyBySM;
            if (str2 == null || StringsKt.isBlank(str2)) {
                Log.w("SDKKeyInfo", "decode sdkKey:" + str + " decoded info is null!");
                return null;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{ContainerUtils.FIELD_DELIMITER}, false, 0, 6, (Object) null);
            if (listSplit$default.isEmpty()) {
                Log.w("SDKKeyInfo", "decode sdkKey:" + str + " result list is null!");
                return null;
            }
            int size = listSplit$default.size();
            if (size < 2) {
                Log.e("SDKKeyInfo", "decode sdkKey:" + str + " sdkKey is invalid!");
                return null;
            }
            try {
                SDKKeyInfo sDKKeyInfo = new SDKKeyInfo(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), (String) listSplit$default.get(1), size > 2 ? Boolean.valueOf(Intrinsics.areEqual((String) listSplit$default.get(2), "2")) : null, size > 3 ? Boolean.valueOf(Intrinsics.areEqual((String) listSplit$default.get(3), "1")) : null, size > 4 ? Integer.valueOf(Integer.parseInt((String) listSplit$default.get(4))) : null, size > 5 ? Boolean.valueOf(Intrinsics.areEqual((String) listSplit$default.get(5), "1")) : null, size > 7 ? Boolean.valueOf(Intrinsics.areEqual((String) listSplit$default.get(7), "1")) : null);
                Log.d("SDKKeyInfo", "decode sdkKey:" + str + " info:" + sDKKeyInfo);
                return sDKKeyInfo;
            } catch (NumberFormatException e) {
                Log.e("SDKKeyInfo", "decode sdkKey:" + str + " error", e);
                return null;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized SDKKeyInfo a(String str) {
            HashMap map;
            SDKKeyInfo sDKKeyInfoB = null;
            if (str != null) {
                if (!StringsKt.isBlank(str)) {
                    if (a(this) != null) {
                        SoftReference softReference = SDKKeyInfo.h;
                        if (softReference == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("decodedMapSoftReference");
                        }
                        map = (HashMap) softReference.get();
                    } else {
                        map = null;
                    }
                    if (map == null) {
                        map = new HashMap();
                        SDKKeyInfo.h = new SoftReference(map);
                    } else {
                        sDKKeyInfoB = (SDKKeyInfo) map.get(str);
                    }
                    if (sDKKeyInfoB == null) {
                        sDKKeyInfoB = b(str);
                        map.put(str, sDKKeyInfoB);
                    }
                    return sDKKeyInfoB;
                }
            }
            return null;
        }
    }

    public SDKKeyInfo(Integer num, String str, Boolean bool, Boolean bool2, Integer num2, Boolean bool3, Boolean bool4) {
        this.a = num;
        this.b = str;
        this.c = bool;
        this.d = bool2;
        this.e = num2;
        this.f = bool3;
        this.g = bool4;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public final boolean c() {
        Integer num = this.e;
        return num != null && num.intValue() == 2;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getD() {
        return this.d;
    }

    public final boolean e() {
        Integer num = this.e;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        Integer num2 = this.e;
        return num2 != null && num2.intValue() == 2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDKKeyInfo)) {
            return false;
        }
        SDKKeyInfo sDKKeyInfo = (SDKKeyInfo) other;
        return Intrinsics.areEqual(this.a, sDKKeyInfo.a) && Intrinsics.areEqual(this.b, sDKKeyInfo.b) && Intrinsics.areEqual(this.c, sDKKeyInfo.c) && Intrinsics.areEqual(this.d, sDKKeyInfo.d) && Intrinsics.areEqual(this.e, sDKKeyInfo.e) && Intrinsics.areEqual(this.f, sDKKeyInfo.f) && Intrinsics.areEqual(this.g, sDKKeyInfo.g);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getG() {
        return this.g;
    }

    public int hashCode() {
        Integer num = this.a;
        int iHashCode = (num != null ? num.hashCode() : 0) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.d;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Boolean bool3 = this.f;
        int iHashCode6 = (iHashCode5 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        Boolean bool4 = this.g;
        return iHashCode6 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public String toString() {
        return "SDKKeyInfo(version=" + this.a + ", bundleID=" + this.b + ", apm=" + this.c + ", offline=" + this.d + ", getLicenseConfig=" + this.e + ", apiOverride=" + this.f + ", shouldGetLicenseQPS=" + this.g + ")";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getC() {
        return this.c;
    }
}

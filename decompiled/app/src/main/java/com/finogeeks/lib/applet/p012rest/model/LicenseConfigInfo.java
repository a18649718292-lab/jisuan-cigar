package com.finogeeks.lib.applet.p012rest.model;

import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LicenseConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b%\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001/BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\tHÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÂ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÂ\u0003¢\u0006\u0002\u0010(Jh\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010*J\u0013\u0010+\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010-\u001a\u00020\u000bH\u0016J\t\u0010.\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u000f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0011R\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0011¨\u00060"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/LicenseConfigInfo;", "", "openCommonAPM", "", "commonAPMUrl", "", "domain", "deviceAllowed", "clients", "", "netDiskUploadSliceSize", "", "appStoreNum", "isApiCover", "(ZLjava/lang/String;Ljava/lang/String;Z[Ljava/lang/String;IILjava/lang/Boolean;)V", "apiOverride", "getApiOverride", "()Z", "appStoreNumLimit", "getAppStoreNumLimit", "()I", "getClients", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getCommonAPMUrl", "()Ljava/lang/String;", "getDeviceAllowed", "getDomain", "isAndroidEnabled", "Ljava/lang/Boolean;", "getNetDiskUploadSliceSize", "getOpenCommonAPM", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Boolean;", "copy", "(ZLjava/lang/String;Ljava/lang/String;Z[Ljava/lang/String;IILjava/lang/Boolean;)Lcom/finogeeks/lib/applet/rest/model/LicenseConfigInfo;", "equals", "other", "hashCode", "toString", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class LicenseConfigInfo {
    public static final int APP_STORE_NUM_DEFAULT = 9999;
    private final int appStoreNum;
    private final String[] clients;
    private final String commonAPMUrl;
    private final boolean deviceAllowed;
    private final String domain;
    private final Boolean isApiCover;

    @SerializedName("sliceSize")
    private final int netDiskUploadSliceSize;
    private final boolean openCommonAPM;

    public LicenseConfigInfo(boolean z, String commonAPMUrl, String str, boolean z2, String[] clients, int i, int i2, Boolean bool) {
        Intrinsics.checkParameterIsNotNull(commonAPMUrl, "commonAPMUrl");
        Intrinsics.checkParameterIsNotNull(clients, "clients");
        this.openCommonAPM = z;
        this.commonAPMUrl = commonAPMUrl;
        this.domain = str;
        this.deviceAllowed = z2;
        this.clients = clients;
        this.netDiskUploadSliceSize = i;
        this.appStoreNum = i2;
        this.isApiCover = bool;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    private final int getAppStoreNum() {
        return this.appStoreNum;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    private final Boolean getIsApiCover() {
        return this.isApiCover;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getOpenCommonAPM() {
        return this.openCommonAPM;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCommonAPMUrl() {
        return this.commonAPMUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDeviceAllowed() {
        return this.deviceAllowed;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String[] getClients() {
        return this.clients;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getNetDiskUploadSliceSize() {
        return this.netDiskUploadSliceSize;
    }

    public final LicenseConfigInfo copy(boolean openCommonAPM, String commonAPMUrl, String domain, boolean deviceAllowed, String[] clients, int netDiskUploadSliceSize, int appStoreNum, Boolean isApiCover) {
        Intrinsics.checkParameterIsNotNull(commonAPMUrl, "commonAPMUrl");
        Intrinsics.checkParameterIsNotNull(clients, "clients");
        return new LicenseConfigInfo(openCommonAPM, commonAPMUrl, domain, deviceAllowed, clients, netDiskUploadSliceSize, appStoreNum, isApiCover);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(LicenseConfigInfo.class, other != null ? other.getClass() : null)) {
            return false;
        }
        if (other == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.rest.model.LicenseConfigInfo");
        }
        LicenseConfigInfo licenseConfigInfo = (LicenseConfigInfo) other;
        return this.openCommonAPM == licenseConfigInfo.openCommonAPM && !(Intrinsics.areEqual(this.commonAPMUrl, licenseConfigInfo.commonAPMUrl) ^ true) && !(Intrinsics.areEqual(this.domain, licenseConfigInfo.domain) ^ true) && this.deviceAllowed == licenseConfigInfo.deviceAllowed && Arrays.equals(this.clients, licenseConfigInfo.clients) && this.netDiskUploadSliceSize == licenseConfigInfo.netDiskUploadSliceSize;
    }

    public final boolean getApiOverride() {
        Boolean bool = this.isApiCover;
        return bool == null || bool.booleanValue();
    }

    public final int getAppStoreNumLimit() {
        int i = this.appStoreNum;
        return i <= 0 ? APP_STORE_NUM_DEFAULT : i;
    }

    public final String[] getClients() {
        return this.clients;
    }

    public final String getCommonAPMUrl() {
        return this.commonAPMUrl;
    }

    public final boolean getDeviceAllowed() {
        return this.deviceAllowed;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final int getNetDiskUploadSliceSize() {
        return this.netDiskUploadSliceSize;
    }

    public final boolean getOpenCommonAPM() {
        return this.openCommonAPM;
    }

    public int hashCode() {
        int iHashCode = ((Boolean.valueOf(this.openCommonAPM).hashCode() * 31) + this.commonAPMUrl.hashCode()) * 31;
        String str = this.domain;
        return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.valueOf(this.deviceAllowed).hashCode()) * 31) + Arrays.hashCode(this.clients)) * 31) + Integer.valueOf(this.netDiskUploadSliceSize).hashCode();
    }

    public final boolean isAndroidEnabled() {
        for (String str : this.clients) {
            if (StringsKt.equals(str, "isAndroid", true)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "LicenseConfigInfo(openCommonAPM=" + this.openCommonAPM + ", commonAPMUrl=" + this.commonAPMUrl + ", domain=" + this.domain + ", deviceAllowed=" + this.deviceAllowed + ", clients=" + Arrays.toString(this.clients) + ", netDiskUploadSliceSize=" + this.netDiskUploadSliceSize + ", appStoreNum=" + this.appStoreNum + ", isApiCover=" + this.isApiCover + ")";
    }

    public /* synthetic */ LicenseConfigInfo(boolean z, String str, String str2, boolean z2, String[] strArr, int i, int i2, Boolean bool, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, str2, z2, strArr, (i3 & 32) != 0 ? 1048576 : i, i2, bool);
    }
}

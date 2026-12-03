package com.finogeeks.lib.applet.sdk.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FetchAppletInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/FetchWechatLoginInfo;", "", "wechatOriginId", "", "profileUrl", "phoneUrl", "paymentUrl", "extUrls", "", "Lcom/finogeeks/lib/applet/sdk/model/FetchWechatLoginInfo$WeChatLoginInfoExtUrls;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getExtUrls", "()Ljava/util/List;", "getPaymentUrl", "()Ljava/lang/String;", "getPhoneUrl", "getProfileUrl", "getWechatOriginId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "WeChatLoginInfoExtUrls", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FetchWechatLoginInfo {

    @SerializedName("extUrls")
    private final List<WeChatLoginInfoExtUrls> extUrls;

    @SerializedName("paymentUrl")
    private final String paymentUrl;

    @SerializedName("phoneUrl")
    private final String phoneUrl;

    @SerializedName("profileUrl")
    private final String profileUrl;

    @SerializedName("wechatOriginId")
    private final String wechatOriginId;

    /* JADX INFO: compiled from: FetchAppletInfo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/FetchWechatLoginInfo$WeChatLoginInfoExtUrls;", "", "fieldName", "", "pageUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getFieldName", "()Ljava/lang/String;", "getPageUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final /* data */ class WeChatLoginInfoExtUrls {

        @SerializedName("fieldName")
        private final String fieldName;

        @SerializedName("pageUrl")
        private final String pageUrl;

        public WeChatLoginInfoExtUrls(String fieldName, String pageUrl) {
            Intrinsics.checkParameterIsNotNull(fieldName, "fieldName");
            Intrinsics.checkParameterIsNotNull(pageUrl, "pageUrl");
            this.fieldName = fieldName;
            this.pageUrl = pageUrl;
        }

        public static /* synthetic */ WeChatLoginInfoExtUrls copy$default(WeChatLoginInfoExtUrls weChatLoginInfoExtUrls, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = weChatLoginInfoExtUrls.fieldName;
            }
            if ((i & 2) != 0) {
                str2 = weChatLoginInfoExtUrls.pageUrl;
            }
            return weChatLoginInfoExtUrls.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFieldName() {
            return this.fieldName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPageUrl() {
            return this.pageUrl;
        }

        public final WeChatLoginInfoExtUrls copy(String fieldName, String pageUrl) {
            Intrinsics.checkParameterIsNotNull(fieldName, "fieldName");
            Intrinsics.checkParameterIsNotNull(pageUrl, "pageUrl");
            return new WeChatLoginInfoExtUrls(fieldName, pageUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WeChatLoginInfoExtUrls)) {
                return false;
            }
            WeChatLoginInfoExtUrls weChatLoginInfoExtUrls = (WeChatLoginInfoExtUrls) other;
            return Intrinsics.areEqual(this.fieldName, weChatLoginInfoExtUrls.fieldName) && Intrinsics.areEqual(this.pageUrl, weChatLoginInfoExtUrls.pageUrl);
        }

        public final String getFieldName() {
            return this.fieldName;
        }

        public final String getPageUrl() {
            return this.pageUrl;
        }

        public int hashCode() {
            String str = this.fieldName;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.pageUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "WeChatLoginInfoExtUrls(fieldName=" + this.fieldName + ", pageUrl=" + this.pageUrl + ")";
        }
    }

    public FetchWechatLoginInfo(String wechatOriginId, String profileUrl, String phoneUrl, String paymentUrl, List<WeChatLoginInfoExtUrls> list) {
        Intrinsics.checkParameterIsNotNull(wechatOriginId, "wechatOriginId");
        Intrinsics.checkParameterIsNotNull(profileUrl, "profileUrl");
        Intrinsics.checkParameterIsNotNull(phoneUrl, "phoneUrl");
        Intrinsics.checkParameterIsNotNull(paymentUrl, "paymentUrl");
        this.wechatOriginId = wechatOriginId;
        this.profileUrl = profileUrl;
        this.phoneUrl = phoneUrl;
        this.paymentUrl = paymentUrl;
        this.extUrls = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FetchWechatLoginInfo copy$default(FetchWechatLoginInfo fetchWechatLoginInfo, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fetchWechatLoginInfo.wechatOriginId;
        }
        if ((i & 2) != 0) {
            str2 = fetchWechatLoginInfo.profileUrl;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = fetchWechatLoginInfo.phoneUrl;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = fetchWechatLoginInfo.paymentUrl;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            list = fetchWechatLoginInfo.extUrls;
        }
        return fetchWechatLoginInfo.copy(str, str5, str6, str7, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWechatOriginId() {
        return this.wechatOriginId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProfileUrl() {
        return this.profileUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhoneUrl() {
        return this.phoneUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPaymentUrl() {
        return this.paymentUrl;
    }

    public final List<WeChatLoginInfoExtUrls> component5() {
        return this.extUrls;
    }

    public final FetchWechatLoginInfo copy(String wechatOriginId, String profileUrl, String phoneUrl, String paymentUrl, List<WeChatLoginInfoExtUrls> extUrls) {
        Intrinsics.checkParameterIsNotNull(wechatOriginId, "wechatOriginId");
        Intrinsics.checkParameterIsNotNull(profileUrl, "profileUrl");
        Intrinsics.checkParameterIsNotNull(phoneUrl, "phoneUrl");
        Intrinsics.checkParameterIsNotNull(paymentUrl, "paymentUrl");
        return new FetchWechatLoginInfo(wechatOriginId, profileUrl, phoneUrl, paymentUrl, extUrls);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchWechatLoginInfo)) {
            return false;
        }
        FetchWechatLoginInfo fetchWechatLoginInfo = (FetchWechatLoginInfo) other;
        return Intrinsics.areEqual(this.wechatOriginId, fetchWechatLoginInfo.wechatOriginId) && Intrinsics.areEqual(this.profileUrl, fetchWechatLoginInfo.profileUrl) && Intrinsics.areEqual(this.phoneUrl, fetchWechatLoginInfo.phoneUrl) && Intrinsics.areEqual(this.paymentUrl, fetchWechatLoginInfo.paymentUrl) && Intrinsics.areEqual(this.extUrls, fetchWechatLoginInfo.extUrls);
    }

    public final List<WeChatLoginInfoExtUrls> getExtUrls() {
        return this.extUrls;
    }

    public final String getPaymentUrl() {
        return this.paymentUrl;
    }

    public final String getPhoneUrl() {
        return this.phoneUrl;
    }

    public final String getProfileUrl() {
        return this.profileUrl;
    }

    public final String getWechatOriginId() {
        return this.wechatOriginId;
    }

    public int hashCode() {
        String str = this.wechatOriginId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.profileUrl;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.phoneUrl;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.paymentUrl;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        List<WeChatLoginInfoExtUrls> list = this.extUrls;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "FetchWechatLoginInfo(wechatOriginId=" + this.wechatOriginId + ", profileUrl=" + this.profileUrl + ", phoneUrl=" + this.phoneUrl + ", paymentUrl=" + this.paymentUrl + ", extUrls=" + this.extUrls + ")";
    }
}

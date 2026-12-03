package com.finogeeks.lib.applet.p012rest.model;

import android.content.Context;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivacySetting.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0002\u0010\rJ\u0006\u0010\u0019\u001a\u00020\u001aJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003Jg\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nHÆ\u0001J\u0013\u0010%\u001a\u00020\u001a2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000e\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)J\t\u0010*\u001a\u00020\nHÖ\u0001J\b\u0010+\u001a\u00020\u001aH\u0002J\u0006\u0010,\u001a\u00020\u001aJ\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006."}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/PrivacyPermission;", "", "privacyPermissionMiniAppId", "", "privacyPermissionTemplateId", "permissionId", "privacyPermissionName", "privacyPermissionDesc", "purposeContent", "privacyPermissionAuthType", "", "privacyPermissionEffectiveType", "privacyPermissionSource", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;III)V", "getPermissionId", "()Ljava/lang/String;", "getPrivacyPermissionAuthType", "()I", "getPrivacyPermissionDesc", "getPrivacyPermissionEffectiveType", "getPrivacyPermissionMiniAppId", "getPrivacyPermissionName", "getPrivacyPermissionSource", "getPrivacyPermissionTemplateId", "getPurposeContent", "alwaysRequest", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "getPrivacyPermissionShowDesc", f.X, "Landroid/content/Context;", "hashCode", "isNotConfiguredPermissionDesc", "requestOnce", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PrivacyPermission {
    private final String permissionId;
    private final int privacyPermissionAuthType;
    private final String privacyPermissionDesc;
    private final int privacyPermissionEffectiveType;
    private final String privacyPermissionMiniAppId;
    private final String privacyPermissionName;
    private final int privacyPermissionSource;
    private final String privacyPermissionTemplateId;
    private final String purposeContent;

    public PrivacyPermission(String privacyPermissionMiniAppId, String privacyPermissionTemplateId, String permissionId, String privacyPermissionName, String str, String str2, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(privacyPermissionMiniAppId, "privacyPermissionMiniAppId");
        Intrinsics.checkParameterIsNotNull(privacyPermissionTemplateId, "privacyPermissionTemplateId");
        Intrinsics.checkParameterIsNotNull(permissionId, "permissionId");
        Intrinsics.checkParameterIsNotNull(privacyPermissionName, "privacyPermissionName");
        this.privacyPermissionMiniAppId = privacyPermissionMiniAppId;
        this.privacyPermissionTemplateId = privacyPermissionTemplateId;
        this.permissionId = permissionId;
        this.privacyPermissionName = privacyPermissionName;
        this.privacyPermissionDesc = str;
        this.purposeContent = str2;
        this.privacyPermissionAuthType = i;
        this.privacyPermissionEffectiveType = i2;
        this.privacyPermissionSource = i3;
    }

    private final boolean isNotConfiguredPermissionDesc() {
        String str;
        String str2 = this.purposeContent;
        return str2 == null || str2.length() == 0 || (str = this.privacyPermissionDesc) == null || str.length() == 0;
    }

    public final boolean alwaysRequest() {
        return this.privacyPermissionEffectiveType == 2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrivacyPermissionMiniAppId() {
        return this.privacyPermissionMiniAppId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrivacyPermissionTemplateId() {
        return this.privacyPermissionTemplateId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPermissionId() {
        return this.permissionId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPrivacyPermissionName() {
        return this.privacyPermissionName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPrivacyPermissionDesc() {
        return this.privacyPermissionDesc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPurposeContent() {
        return this.purposeContent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getPrivacyPermissionAuthType() {
        return this.privacyPermissionAuthType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getPrivacyPermissionEffectiveType() {
        return this.privacyPermissionEffectiveType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getPrivacyPermissionSource() {
        return this.privacyPermissionSource;
    }

    public final PrivacyPermission copy(String privacyPermissionMiniAppId, String privacyPermissionTemplateId, String permissionId, String privacyPermissionName, String privacyPermissionDesc, String purposeContent, int privacyPermissionAuthType, int privacyPermissionEffectiveType, int privacyPermissionSource) {
        Intrinsics.checkParameterIsNotNull(privacyPermissionMiniAppId, "privacyPermissionMiniAppId");
        Intrinsics.checkParameterIsNotNull(privacyPermissionTemplateId, "privacyPermissionTemplateId");
        Intrinsics.checkParameterIsNotNull(permissionId, "permissionId");
        Intrinsics.checkParameterIsNotNull(privacyPermissionName, "privacyPermissionName");
        return new PrivacyPermission(privacyPermissionMiniAppId, privacyPermissionTemplateId, permissionId, privacyPermissionName, privacyPermissionDesc, purposeContent, privacyPermissionAuthType, privacyPermissionEffectiveType, privacyPermissionSource);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrivacyPermission)) {
            return false;
        }
        PrivacyPermission privacyPermission = (PrivacyPermission) other;
        return Intrinsics.areEqual(this.privacyPermissionMiniAppId, privacyPermission.privacyPermissionMiniAppId) && Intrinsics.areEqual(this.privacyPermissionTemplateId, privacyPermission.privacyPermissionTemplateId) && Intrinsics.areEqual(this.permissionId, privacyPermission.permissionId) && Intrinsics.areEqual(this.privacyPermissionName, privacyPermission.privacyPermissionName) && Intrinsics.areEqual(this.privacyPermissionDesc, privacyPermission.privacyPermissionDesc) && Intrinsics.areEqual(this.purposeContent, privacyPermission.purposeContent) && this.privacyPermissionAuthType == privacyPermission.privacyPermissionAuthType && this.privacyPermissionEffectiveType == privacyPermission.privacyPermissionEffectiveType && this.privacyPermissionSource == privacyPermission.privacyPermissionSource;
    }

    public final String getPermissionId() {
        return this.permissionId;
    }

    public final int getPrivacyPermissionAuthType() {
        return this.privacyPermissionAuthType;
    }

    public final String getPrivacyPermissionDesc() {
        return this.privacyPermissionDesc;
    }

    public final int getPrivacyPermissionEffectiveType() {
        return this.privacyPermissionEffectiveType;
    }

    public final String getPrivacyPermissionMiniAppId() {
        return this.privacyPermissionMiniAppId;
    }

    public final String getPrivacyPermissionName() {
        return this.privacyPermissionName;
    }

    public final String getPrivacyPermissionShowDesc(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (isNotConfiguredPermissionDesc()) {
            return "";
        }
        return ContextKt.getLocalResString(context, R.string.fat_auth_desc_pre, new Object[0]) + this.purposeContent + "，" + this.privacyPermissionDesc;
    }

    public final int getPrivacyPermissionSource() {
        return this.privacyPermissionSource;
    }

    public final String getPrivacyPermissionTemplateId() {
        return this.privacyPermissionTemplateId;
    }

    public final String getPurposeContent() {
        return this.purposeContent;
    }

    public int hashCode() {
        String str = this.privacyPermissionMiniAppId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.privacyPermissionTemplateId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.permissionId;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.privacyPermissionName;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.privacyPermissionDesc;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.purposeContent;
        return ((((((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.privacyPermissionAuthType) * 31) + this.privacyPermissionEffectiveType) * 31) + this.privacyPermissionSource;
    }

    public final boolean requestOnce() {
        return this.privacyPermissionEffectiveType == 1;
    }

    public String toString() {
        return "PrivacyPermission(privacyPermissionMiniAppId=" + this.privacyPermissionMiniAppId + ", privacyPermissionTemplateId=" + this.privacyPermissionTemplateId + ", permissionId=" + this.permissionId + ", privacyPermissionName=" + this.privacyPermissionName + ", privacyPermissionDesc=" + this.privacyPermissionDesc + ", purposeContent=" + this.purposeContent + ", privacyPermissionAuthType=" + this.privacyPermissionAuthType + ", privacyPermissionEffectiveType=" + this.privacyPermissionEffectiveType + ", privacyPermissionSource=" + this.privacyPermissionSource + ")";
    }
}

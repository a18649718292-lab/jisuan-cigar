package com.finogeeks.lib.applet.p012rest.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LicenseConfig.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/LicenseConfigCipherText;", "", "configCipherText", "", "(Ljava/lang/String;)V", "getConfigCipherText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class LicenseConfigCipherText {

    @SerializedName("configCiphertext")
    private final String configCipherText;

    /* JADX WARN: Multi-variable type inference failed */
    public LicenseConfigCipherText() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public LicenseConfigCipherText(String configCipherText) {
        Intrinsics.checkParameterIsNotNull(configCipherText, "configCipherText");
        this.configCipherText = configCipherText;
    }

    public static /* synthetic */ LicenseConfigCipherText copy$default(LicenseConfigCipherText licenseConfigCipherText, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = licenseConfigCipherText.configCipherText;
        }
        return licenseConfigCipherText.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConfigCipherText() {
        return this.configCipherText;
    }

    public final LicenseConfigCipherText copy(String configCipherText) {
        Intrinsics.checkParameterIsNotNull(configCipherText, "configCipherText");
        return new LicenseConfigCipherText(configCipherText);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof LicenseConfigCipherText) && Intrinsics.areEqual(this.configCipherText, ((LicenseConfigCipherText) other).configCipherText);
        }
        return true;
    }

    public final String getConfigCipherText() {
        return this.configCipherText;
    }

    public int hashCode() {
        String str = this.configCipherText;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "LicenseConfigCipherText(configCipherText=" + this.configCipherText + ")";
    }

    public /* synthetic */ LicenseConfigCipherText(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }
}

package com.finogeeks.lib.applet.modules.short_link;

import com.finogeeks.lib.applet.p012rest.model.BaseReq;
import com.finogeeks.lib.applet.rest.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShortLinkReq.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/modules/short_link/ShortLinkReq;", "Lcom/finogeeks/lib/applet/rest/model/BaseReq;", "lUrl", "", "(Ljava/lang/String;)V", "getLUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "generateSign", "", "sdkSecret", "encryptionType", "hashCode", "", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ShortLinkReq extends BaseReq {
    private final String lUrl;

    public ShortLinkReq(String lUrl) {
        Intrinsics.checkParameterIsNotNull(lUrl, "lUrl");
        this.lUrl = lUrl;
    }

    public static /* synthetic */ ShortLinkReq copy$default(ShortLinkReq shortLinkReq, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = shortLinkReq.lUrl;
        }
        return shortLinkReq.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLUrl() {
        return this.lUrl;
    }

    public final ShortLinkReq copy(String lUrl) {
        Intrinsics.checkParameterIsNotNull(lUrl, "lUrl");
        return new ShortLinkReq(lUrl);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof ShortLinkReq) && Intrinsics.areEqual(this.lUrl, ((ShortLinkReq) other).lUrl);
        }
        return true;
    }

    public final String getLUrl() {
        return this.lUrl;
    }

    public int hashCode() {
        String str = this.lUrl;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "ShortLinkReq(lUrl=" + this.lUrl + ")";
    }

    @Override // com.finogeeks.lib.applet.p012rest.model.BaseReq
    public void generateSign(String sdkSecret, String encryptionType) {
        Intrinsics.checkParameterIsNotNull(sdkSecret, "sdkSecret");
        Intrinsics.checkParameterIsNotNull(encryptionType, "encryptionType");
        setSign(f.a(sdkSecret, encryptionType, "lUrl=" + this.lUrl, "timestamp=" + getTimestamp(), "uuid=" + getUuid()));
    }
}

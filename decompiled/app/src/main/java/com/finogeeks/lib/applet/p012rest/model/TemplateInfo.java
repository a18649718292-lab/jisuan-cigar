package com.finogeeks.lib.applet.p012rest.model;

import com.google.gson.annotations.SerializedName;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletTemplate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JK\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0006HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\u0006\u0010+\u001a\u00020,R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u000fR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000f¨\u0006-"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/TemplateInfo;", "", "messageTemplateId", "", ProtocolActivity.EXTRA_TITLE, "authorizationType", "", "subscribeType", "enableStatus", "channels", "", "Lcom/finogeeks/lib/applet/rest/model/TemplateChannelInfo;", "(Ljava/lang/String;Ljava/lang/String;IIILjava/util/List;)V", "authResult", "getAuthResult", "()Ljava/lang/String;", "setAuthResult", "(Ljava/lang/String;)V", "authTipText", "getAuthTipText", "setAuthTipText", "getAuthorizationType", "()I", "setAuthorizationType", "(I)V", "getChannels", "()Ljava/util/List;", "getEnableStatus", "getMessageTemplateId", "getSubscribeType", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "updateAuthResult", "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class TemplateInfo {
    private String authResult;
    private String authTipText;

    @SerializedName("authorizationType")
    private int authorizationType;

    @SerializedName("channels")
    private final List<TemplateChannelInfo> channels;

    @SerializedName("enableStatus")
    private final int enableStatus;

    @SerializedName("messageTemplateId")
    private final String messageTemplateId;

    @SerializedName("subscribeType")
    private final int subscribeType;

    @SerializedName(ProtocolActivity.EXTRA_TITLE)
    private final String title;

    public TemplateInfo(String messageTemplateId, String title, int i, int i2, int i3, List<TemplateChannelInfo> channels) {
        Intrinsics.checkParameterIsNotNull(messageTemplateId, "messageTemplateId");
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(channels, "channels");
        this.messageTemplateId = messageTemplateId;
        this.title = title;
        this.authorizationType = i;
        this.subscribeType = i2;
        this.enableStatus = i3;
        this.channels = channels;
        this.authResult = "";
        this.authTipText = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TemplateInfo copy$default(TemplateInfo templateInfo, String str, String str2, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = templateInfo.messageTemplateId;
        }
        if ((i4 & 2) != 0) {
            str2 = templateInfo.title;
        }
        String str3 = str2;
        if ((i4 & 4) != 0) {
            i = templateInfo.authorizationType;
        }
        int i5 = i;
        if ((i4 & 8) != 0) {
            i2 = templateInfo.subscribeType;
        }
        int i6 = i2;
        if ((i4 & 16) != 0) {
            i3 = templateInfo.enableStatus;
        }
        int i7 = i3;
        if ((i4 & 32) != 0) {
            list = templateInfo.channels;
        }
        return templateInfo.copy(str, str3, i5, i6, i7, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageTemplateId() {
        return this.messageTemplateId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAuthorizationType() {
        return this.authorizationType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSubscribeType() {
        return this.subscribeType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getEnableStatus() {
        return this.enableStatus;
    }

    public final List<TemplateChannelInfo> component6() {
        return this.channels;
    }

    public final TemplateInfo copy(String messageTemplateId, String title, int authorizationType, int subscribeType, int enableStatus, List<TemplateChannelInfo> channels) {
        Intrinsics.checkParameterIsNotNull(messageTemplateId, "messageTemplateId");
        Intrinsics.checkParameterIsNotNull(title, "title");
        Intrinsics.checkParameterIsNotNull(channels, "channels");
        return new TemplateInfo(messageTemplateId, title, authorizationType, subscribeType, enableStatus, channels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateInfo)) {
            return false;
        }
        TemplateInfo templateInfo = (TemplateInfo) other;
        return Intrinsics.areEqual(this.messageTemplateId, templateInfo.messageTemplateId) && Intrinsics.areEqual(this.title, templateInfo.title) && this.authorizationType == templateInfo.authorizationType && this.subscribeType == templateInfo.subscribeType && this.enableStatus == templateInfo.enableStatus && Intrinsics.areEqual(this.channels, templateInfo.channels);
    }

    public final String getAuthResult() {
        return this.authResult;
    }

    public final String getAuthTipText() {
        return this.authTipText;
    }

    public final int getAuthorizationType() {
        return this.authorizationType;
    }

    public final List<TemplateChannelInfo> getChannels() {
        return this.channels;
    }

    public final int getEnableStatus() {
        return this.enableStatus;
    }

    public final String getMessageTemplateId() {
        return this.messageTemplateId;
    }

    public final int getSubscribeType() {
        return this.subscribeType;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.messageTemplateId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.title;
        int iHashCode2 = (((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.authorizationType) * 31) + this.subscribeType) * 31) + this.enableStatus) * 31;
        List<TemplateChannelInfo> list = this.channels;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setAuthResult(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.authResult = str;
    }

    public final void setAuthTipText(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.authTipText = str;
    }

    public final void setAuthorizationType(int i) {
        this.authorizationType = i;
    }

    public String toString() {
        return "TemplateInfo(messageTemplateId=" + this.messageTemplateId + ", title=" + this.title + ", authorizationType=" + this.authorizationType + ", subscribeType=" + this.subscribeType + ", enableStatus=" + this.enableStatus + ", channels=" + this.channels + ")";
    }

    public final void updateAuthResult() {
        if (this.enableStatus == 2) {
            this.authResult = "ban";
            return;
        }
        if (Intrinsics.areEqual(this.authResult, "filter")) {
            return;
        }
        List<TemplateChannelInfo> list = this.channels;
        if (list == null || list.size() == 0) {
            this.authResult = "";
            return;
        }
        Iterator<TemplateChannelInfo> it = this.channels.iterator();
        while (it.hasNext()) {
            if (it.next().getChannelStatus() == 1) {
                this.authResult = "accept";
                return;
            }
        }
        Iterator<TemplateChannelInfo> it2 = this.channels.iterator();
        while (it2.hasNext()) {
            if (it2.next().getChannelStatus() == 2) {
                this.authResult = "reject";
                return;
            }
        }
        this.authResult = "";
    }
}

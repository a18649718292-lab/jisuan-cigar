package com.finogeeks.lib.applet.model;

import com.huawei.hms.network.ai.a0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivacyInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/model/PrivacyInfo;", "", "()V", "customPrivacyName", "", "getCustomPrivacyName", "()Ljava/lang/String;", "setCustomPrivacyName", "(Ljava/lang/String;)V", "customPrivacyUrl", "getCustomPrivacyUrl", "setCustomPrivacyUrl", "defaultPrivacyContent", "getDefaultPrivacyContent", "setDefaultPrivacyContent", "defaultPrivacyName", "getDefaultPrivacyName", "setDefaultPrivacyName", a0.m, "", "getUpdateTime", "()J", "setUpdateTime", "(J)V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class PrivacyInfo {
    private long updateTime;
    private String defaultPrivacyName = "";
    private String defaultPrivacyContent = "";
    private String customPrivacyName = "";
    private String customPrivacyUrl = "";

    public final String getCustomPrivacyName() {
        return this.customPrivacyName;
    }

    public final String getCustomPrivacyUrl() {
        return this.customPrivacyUrl;
    }

    public final String getDefaultPrivacyContent() {
        return this.defaultPrivacyContent;
    }

    public final String getDefaultPrivacyName() {
        return this.defaultPrivacyName;
    }

    public final long getUpdateTime() {
        return this.updateTime;
    }

    public final void setCustomPrivacyName(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.customPrivacyName = str;
    }

    public final void setCustomPrivacyUrl(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.customPrivacyUrl = str;
    }

    public final void setDefaultPrivacyContent(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.defaultPrivacyContent = str;
    }

    public final void setDefaultPrivacyName(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.defaultPrivacyName = str;
    }

    public final void setUpdateTime(long j) {
        this.updateTime = j;
    }
}

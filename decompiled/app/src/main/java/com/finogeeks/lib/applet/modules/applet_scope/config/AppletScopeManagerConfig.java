package com.finogeeks.lib.applet.modules.applet_scope.config;

import kotlin.Metadata;

/* JADX INFO: compiled from: AppletScopeManagerConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/finogeeks/lib/applet/modules/applet_scope/config/AppletScopeManagerConfig;", "", "()V", "backImageRes", "", "getBackImageRes", "()Ljava/lang/Integer;", "setBackImageRes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "isCenterTitle", "", "()Ljava/lang/Boolean;", "setCenterTitle", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AppletScopeManagerConfig {
    private Integer backImageRes;
    private Boolean isCenterTitle;

    public final Integer getBackImageRes() {
        return this.backImageRes;
    }

    /* JADX INFO: renamed from: isCenterTitle, reason: from getter */
    public final Boolean getIsCenterTitle() {
        return this.isCenterTitle;
    }

    public final void setBackImageRes(Integer num) {
        this.backImageRes = num;
    }

    public final void setCenterTitle(Boolean bool) {
        this.isCenterTitle = bool;
    }
}

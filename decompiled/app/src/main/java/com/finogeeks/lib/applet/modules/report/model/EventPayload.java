package com.finogeeks.lib.applet.modules.report.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;", "", "()V", "net_name", "", "getNet_name$finapplet_release", "()Ljava/lang/String;", "setNet_name$finapplet_release", "(Ljava/lang/String;)V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class EventPayload {
    private String net_name = "none";

    /* JADX INFO: renamed from: getNet_name$finapplet_release, reason: from getter */
    public final String getNet_name() {
        return this.net_name;
    }

    public final void setNet_name$finapplet_release(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.net_name = str;
    }
}

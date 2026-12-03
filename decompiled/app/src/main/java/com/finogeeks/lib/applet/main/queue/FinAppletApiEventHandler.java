package com.finogeeks.lib.applet.main.queue;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.l.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppletApiEventHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/main/queue/FinAppletApiEventHandler;", "", "handleEvent", "Lcom/finogeeks/lib/applet/main/queue/FinAppletApiEventHandler$HandleResult;", "finAppletApiEvent", "Lcom/finogeeks/lib/applet/main/queue/FinAppletApiEvent;", "HandleResult", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface FinAppletApiEventHandler {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.l.c$a */
    /* JADX INFO: compiled from: FinAppletApiEventHandler.kt */
    public enum a {
        HANDLE_NEXT_EVENT,
        WAIT_FOR_SIGNAL
    }

    a a(b bVar);
}

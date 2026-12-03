package com.finogeeks.lib.applet.net;

import androidx.core.app.NotificationCompat;
import com.finogeeks.lib.applet.f.c.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinHttpCall.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/net/FinHttpCall;", "", NotificationCompat.CATEGORY_CALL, "Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/Call;)V", "cancel", "", "isCanceled", "", "isExecuted", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinHttpCall {
    private final e call;

    public FinHttpCall(e call) {
        Intrinsics.checkParameterIsNotNull(call, "call");
        this.call = call;
    }

    public final void cancel() {
        this.call.cancel();
    }

    public final boolean isCanceled() {
        return this.call.b();
    }

    public final boolean isExecuted() {
        return this.call.d();
    }
}

package com.finogeeks.lib.applet.net;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.f.c.c0;
import com.finogeeks.lib.applet.f.c.d0;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinHttpResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\b\u0010\u0007\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/finogeeks/lib/applet/net/FinHttpResponse;", "", "response", "Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;", "(Lcom/finogeeks/lib/applet/externallib/okhttp3/Response;)V", "stream", "Ljava/io/InputStream;", TypedValues.Custom.S_STRING, "", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinHttpResponse {
    private final c0 response;

    public FinHttpResponse(c0 response) {
        Intrinsics.checkParameterIsNotNull(response, "response");
        this.response = response;
    }

    public final InputStream stream() {
        d0 d0VarA = this.response.a();
        if (d0VarA != null) {
            return d0VarA.a();
        }
        return null;
    }

    public final String string() {
        d0 d0VarA = this.response.a();
        if (d0VarA != null) {
            return d0VarA.r();
        }
        return null;
    }
}

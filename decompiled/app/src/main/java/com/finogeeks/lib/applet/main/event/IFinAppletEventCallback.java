package com.finogeeks.lib.applet.main.event;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.main.h.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IFinAppletEventCallback.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tH&J:\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tH&¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/main/event/IFinAppletEventCallback;", "", "onEvent", "", "eventName", "", "needTransitionAppletState", "", "params", "", "packName", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IFinAppletEventCallback {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.main.h.c$a */
    /* JADX INFO: compiled from: IFinAppletEventCallback.kt */
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(IFinAppletEventCallback iFinAppletEventCallback, String str, boolean z, Map map, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onEvent");
            }
            if ((i & 4) != 0) {
                map = null;
            }
            iFinAppletEventCallback.a(str, z, map);
        }
    }

    void a(String str, boolean z, Map<String, ? extends Object> map);
}

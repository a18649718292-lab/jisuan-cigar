package com.finogeeks.lib.applet.p009page.components.p011embed.xcomponent;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppletXComponentManager.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private final Map<String, AppletXComponentHandler> a = new LinkedHashMap();

    public final AppletXComponentHandler a(String str) {
        if (str == null) {
            return null;
        }
        try {
            Object objNewInstance = Class.forName(str).newInstance();
            if (objNewInstance != null) {
                return (AppletXComponentHandler) objNewInstance;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.page.components.embed.xcomponent.AppletXComponentHandler");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final AppletXComponentHandler b(String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return this.a.get(key);
    }

    public final void c(String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        AppletXComponentHandler appletXComponentHandlerRemove = this.a.remove(key);
        if (appletXComponentHandlerRemove != null) {
            appletXComponentHandlerRemove.destroyXComponent(appletXComponentHandlerRemove.getXParams(), appletXComponentHandlerRemove.getHost$finapplet_release().getL(), appletXComponentHandlerRemove.getXComponentView());
        }
    }

    public final void a(String key, AppletXComponentHandler handler) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        this.a.put(key, handler);
    }

    public final void a() {
        Iterator it = CollectionsKt.toList(this.a.keySet()).iterator();
        while (it.hasNext()) {
            c((String) it.next());
        }
        this.a.clear();
    }
}

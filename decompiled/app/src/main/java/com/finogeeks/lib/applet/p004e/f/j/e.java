package com.finogeeks.lib.applet.p004e.f.j;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: AsyncPrettyPrinterRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class e {
    private final Map<String, c> a = new HashMap();

    @Nullable
    public synchronized c a(String str) {
        return this.a.get(str);
    }
}

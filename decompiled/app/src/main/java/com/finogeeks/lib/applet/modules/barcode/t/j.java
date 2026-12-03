package com.finogeeks.lib.applet.modules.barcode.t;

import android.graphics.Rect;
import com.finogeeks.lib.applet.modules.barcode.q;
import java.util.List;

/* JADX INFO: compiled from: DisplayConfiguration.java */
/* JADX INFO: loaded from: classes.dex */
public class j {
    private q a;
    private final int b;
    private l c = new i();

    public j(int i, q qVar) {
        this.b = i;
        this.a = qVar;
    }

    public int a() {
        return this.b;
    }

    public void a(l lVar) {
        this.c = lVar;
    }

    public q a(boolean z) {
        q qVar = this.a;
        if (qVar == null) {
            return null;
        }
        return z ? qVar.a() : qVar;
    }

    public q a(List<q> list, boolean z) {
        return this.c.b(list, a(z));
    }

    public Rect a(q qVar) {
        return this.c.b(qVar, this.a);
    }
}

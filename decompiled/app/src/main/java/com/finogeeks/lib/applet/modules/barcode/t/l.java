package com.finogeeks.lib.applet.modules.barcode.t;

import android.graphics.Rect;
import com.finogeeks.lib.applet.modules.barcode.q;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: PreviewScalingStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: compiled from: PreviewScalingStrategy.java */
    class a implements Comparator<q> {
        final /* synthetic */ q b;

        a(q qVar) {
            this.b = qVar;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(q qVar, q qVar2) {
            return Float.compare(l.this.a(qVar2, this.b), l.this.a(qVar, this.b));
        }
    }

    protected abstract float a(q qVar, q qVar2);

    public List<q> a(List<q> list, q qVar) {
        if (qVar == null) {
            return list;
        }
        Collections.sort(list, new a(qVar));
        return list;
    }

    public abstract Rect b(q qVar, q qVar2);

    public q b(List<q> list, q qVar) {
        return a(list, qVar).get(0);
    }
}

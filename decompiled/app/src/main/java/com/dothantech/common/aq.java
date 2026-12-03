package com.dothantech.common;

import android.content.Context;

/* JADX INFO: compiled from: DzToast.java */
/* JADX INFO: loaded from: classes.dex */
final class aq implements Runnable {
    private /* synthetic */ Context a;
    private /* synthetic */ CharSequence b;
    private /* synthetic */ int c;
    private /* synthetic */ Object d;

    aq(Context context, CharSequence charSequence, int i, Object obj) {
        this.a = context;
        this.b = charSequence;
        this.c = i;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a;
        CharSequence charSequence = this.b;
        if (charSequence == null) {
            charSequence = "";
        }
        ao.a(ao.a(context, charSequence, this.c), this.d);
    }
}

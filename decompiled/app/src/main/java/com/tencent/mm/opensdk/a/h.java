package com.tencent.mm.opensdk.a;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class h implements i.a {
    final /* synthetic */ Context ak;
    final /* synthetic */ String al;
    final /* synthetic */ String am;
    final /* synthetic */ String an;
    final /* synthetic */ int ao;
    final /* synthetic */ String ap;

    h(Context context, String str, String str2, String str3, int i, String str4) {
        this.ak = context;
        this.al = str;
        this.am = str2;
        this.an = str3;
        this.ao = i;
        this.ap = str4;
    }

    @Override // com.tencent.mm.opensdk.a.i.a
    public final void a(i.b bVar) {
        g.a(this.ak, this.al, this.am, this.an, this.ao, this.ap, bVar);
    }
}

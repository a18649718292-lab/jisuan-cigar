package com.finogeeks.lib.applet.api.nfc.tech;

import android.nfc.NdefRecord;
import android.nfc.tech.TagTechnology;
import com.finogeeks.lib.applet.api.nfc.Error;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AbsNfcTechWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0016\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0016R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/finogeeks/lib/applet/api/nfc/tech/AbsNfcTechWrapper;", "T", "Landroid/nfc/tech/TagTechnology;", "Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper;", "()V", "<set-?>", "", "isConnected", "()Z", "connect", "", "callback", "Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public abstract class AbsNfcTechWrapper<T extends TagTechnology> implements NfcTechWrapper<T> {
    private boolean b;

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void c(NfcTechWrapper.a<byte[]> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        NfcTechWrapper.c.c(this, callback);
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void d(NfcTechWrapper.a<Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        NfcTechWrapper.c.a(this, callback);
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void e(NfcTechWrapper.a<Short> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        NfcTechWrapper.c.e(this, callback);
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void f(NfcTechWrapper.a<byte[]> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        NfcTechWrapper.c.d(this, callback);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.a$a */
    /* JADX INFO: compiled from: AbsNfcTechWrapper.kt */
    public static final class a implements NfcTechWrapper.a<Unit> {
        final /* synthetic */ NfcTechWrapper.a b;

        a(NfcTechWrapper.a aVar) {
            this.b = aVar;
        }

        @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Unit t) {
            Intrinsics.checkParameterIsNotNull(t, "t");
            AbsNfcTechWrapper.this.b = true;
            this.b.onSuccess(t);
        }

        @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper.a
        public void a(Error error, String str) {
            Intrinsics.checkParameterIsNotNull(error, "error");
            AbsNfcTechWrapper.this.b = false;
            this.b.a(error, str);
        }
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public String a() {
        return NfcTechWrapper.c.a(this);
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void a(NdefRecord[] records, NfcTechWrapper.a<Unit> callback) {
        Intrinsics.checkParameterIsNotNull(records, "records");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        NfcTechWrapper.c.a(this, records, callback);
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void a(NfcTechWrapper.a<Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        NfcTechWrapper.c.b(this, new a(callback));
    }
}

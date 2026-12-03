package com.finogeeks.lib.applet.api.nfc.tech;

import android.nfc.NdefMessage;
import android.nfc.NdefRecord;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import com.finogeeks.lib.applet.api.nfc.Error;
import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: NdefWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ%\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0017\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/finogeeks/lib/applet/api/nfc/tech/NdefWrapper;", "Lcom/finogeeks/lib/applet/api/nfc/tech/AbsNfcTechWrapper;", "Landroid/nfc/tech/Ndef;", "tech", "<init>", "(Landroid/nfc/tech/Ndef;)V", "Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;", "", "callback", "", "getHistoricalBytes", "(Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "", "getMaxTransceiveLength", "timeout", "setTimeout", "(ILcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "bytes", "transceive", "([BLcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "", "Landroid/nfc/NdefRecord;", "records", "writeNdefMessage", "([Landroid/nfc/NdefRecord;Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "Landroid/nfc/tech/Ndef;", "getTech", "()Landroid/nfc/tech/Ndef;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class NdefWrapper extends AbsNfcTechWrapper<Ndef> {
    public static final a d = new a(null);
    private final Ndef c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.e$a */
    /* JADX INFO: compiled from: NdefWrapper.kt */
    public static final class a {
        private a() {
        }

        public final NdefWrapper a(Tag tag) {
            Intrinsics.checkParameterIsNotNull(tag, "tag");
            Ndef ndef = Ndef.get(tag);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (ndef != null) {
                return new NdefWrapper(ndef, defaultConstructorMarker);
            }
            return null;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private NdefWrapper(Ndef ndef) {
        this.c = ndef;
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void a(int i, NfcTechWrapper.a<Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        NfcTechWrapper.a.C0044a.a(callback, Error.FUNCTION_NOT_SUPPORT, null, 2, null);
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void b(NfcTechWrapper.a<Integer> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        NfcTechWrapper.a.C0044a.a(callback, Error.FUNCTION_NOT_SUPPORT, null, 2, null);
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    /* JADX INFO: renamed from: c, reason: from getter */
    public Ndef getC() {
        return this.c;
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.AbsNfcTechWrapper, com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void f(NfcTechWrapper.a<byte[]> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        NfcTechWrapper.a.C0044a.a(callback, Error.FUNCTION_NOT_SUPPORT, null, 2, null);
    }

    public /* synthetic */ NdefWrapper(Ndef ndef, DefaultConstructorMarker defaultConstructorMarker) {
        this(ndef);
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void a(byte[] bytes, NfcTechWrapper.a<byte[]> callback) {
        Intrinsics.checkParameterIsNotNull(bytes, "bytes");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        NfcTechWrapper.a.C0044a.a(callback, Error.FUNCTION_NOT_SUPPORT, null, 2, null);
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.AbsNfcTechWrapper, com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void a(NdefRecord[] records, NfcTechWrapper.a<Unit> callback) {
        Intrinsics.checkParameterIsNotNull(records, "records");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        try {
            getC().writeNdefMessage(new NdefMessage(records));
            callback.onSuccess(Unit.INSTANCE);
        } catch (Throwable th) {
            th.printStackTrace();
            FLog.w("NdefWrapper", null, th);
            Error error = Error.SYSTEM_INTERNAL_ERROR;
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            callback.a(error, message);
        }
    }
}

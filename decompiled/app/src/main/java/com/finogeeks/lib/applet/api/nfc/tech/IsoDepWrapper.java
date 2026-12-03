package com.finogeeks.lib.applet.api.nfc.tech;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import com.finogeeks.lib.applet.api.nfc.Error;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.h;
import com.finogeeks.lib.applet.utils.u0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IsoDepWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ%\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/finogeeks/lib/applet/api/nfc/tech/IsoDepWrapper;", "Lcom/finogeeks/lib/applet/api/nfc/tech/AbsNfcTechWrapper;", "Landroid/nfc/tech/IsoDep;", "tech", "<init>", "(Landroid/nfc/tech/IsoDep;)V", "Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;", "", "callback", "", "getHistoricalBytes", "(Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "", "getMaxTransceiveLength", "timeout", "setTimeout", "(ILcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "bytes", "transceive", "([BLcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "Landroid/nfc/tech/IsoDep;", "getTech", "()Landroid/nfc/tech/IsoDep;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class IsoDepWrapper extends AbsNfcTechWrapper<IsoDep> {
    public static final a d = new a(null);
    private final IsoDep c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.b$a */
    /* JADX INFO: compiled from: IsoDepWrapper.kt */
    public static final class a {
        private a() {
        }

        public final IsoDepWrapper a(Tag tag) {
            Intrinsics.checkParameterIsNotNull(tag, "tag");
            IsoDep isoDep = IsoDep.get(tag);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (isoDep != null) {
                return new IsoDepWrapper(isoDep, defaultConstructorMarker);
            }
            return null;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.b$b */
    /* JADX INFO: compiled from: IsoDepWrapper.kt */
    static final class b extends Lambda implements Function1<u0, byte[]> {
        final /* synthetic */ byte[] c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(byte[] bArr) {
            super(1);
            this.c = bArr;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final byte[] invoke(u0 it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            return IsoDepWrapper.this.getC().transceive(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.b$c */
    /* JADX INFO: compiled from: IsoDepWrapper.kt */
    static final class c extends Lambda implements Function1<byte[], Unit> {
        final /* synthetic */ NfcTechWrapper.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(NfcTechWrapper.a aVar) {
            super(1);
            this.b = aVar;
        }

        public final void a(byte[] it) {
            NfcTechWrapper.a aVar = this.b;
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            aVar.onSuccess(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr) {
            a(bArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.b$d */
    /* JADX INFO: compiled from: IsoDepWrapper.kt */
    static final class d extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ NfcTechWrapper.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(NfcTechWrapper.a aVar) {
            super(1);
            this.b = aVar;
        }

        public final void a(Throwable it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            this.b.a(Error.SYSTEM_INTERNAL_ERROR, it.getMessage());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    private IsoDepWrapper(IsoDep isoDep) {
        this.c = isoDep;
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void a(int i, NfcTechWrapper.a<Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        try {
            getC().setTimeout(i);
            callback.onSuccess(Unit.INSTANCE);
        } catch (Throwable th) {
            th.printStackTrace();
            FLog.w("IsoDepWrapper", null, th);
            callback.a(Error.SYSTEM_INTERNAL_ERROR, th.getMessage());
        }
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void b(NfcTechWrapper.a<Integer> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        try {
            callback.onSuccess(Integer.valueOf(getC().getMaxTransceiveLength()));
        } catch (Throwable th) {
            th.printStackTrace();
            FLog.w("IsoDepWrapper", null, th);
            callback.a(Error.SYSTEM_INTERNAL_ERROR, th.getMessage());
        }
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    /* JADX INFO: renamed from: c, reason: from getter */
    public IsoDep getC() {
        return this.c;
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.AbsNfcTechWrapper, com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void f(NfcTechWrapper.a<byte[]> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        try {
            byte[] historicalBytes = getC().getHistoricalBytes();
            Intrinsics.checkExpressionValueIsNotNull(historicalBytes, "tech.historicalBytes");
            callback.onSuccess(historicalBytes);
        } catch (Throwable th) {
            th.printStackTrace();
            FLog.w("IsoDepWrapper", null, th);
            callback.a(Error.SYSTEM_INTERNAL_ERROR, th.getMessage());
        }
    }

    public /* synthetic */ IsoDepWrapper(IsoDep isoDep, DefaultConstructorMarker defaultConstructorMarker) {
        this(isoDep);
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void a(byte[] bytes, NfcTechWrapper.a<byte[]> callback) {
        Intrinsics.checkParameterIsNotNull(bytes, "bytes");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        h.a(new b(bytes)).b(new c(callback)).a(new d(callback)).a();
    }
}

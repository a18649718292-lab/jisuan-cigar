package com.finogeeks.lib.applet.api.nfc.tech;

import android.nfc.Tag;
import android.nfc.tech.NfcF;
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

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.h, reason: from Kotlin metadata */
/* JADX INFO: compiled from: NfcFWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/api/nfc/tech/NfcFWrapper;", "Lcom/finogeeks/lib/applet/api/nfc/tech/AbsNfcTechWrapper;", "Landroid/nfc/tech/NfcF;", "tech", "<init>", "(Landroid/nfc/tech/NfcF;)V", "Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;", "", "callback", "", "getMaxTransceiveLength", "(Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "timeout", "setTimeout", "(ILcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "", "bytes", "transceive", "([BLcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "Landroid/nfc/tech/NfcF;", "getTech", "()Landroid/nfc/tech/NfcF;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class NfcFWrapper extends AbsNfcTechWrapper<NfcF> {
    public static final a d = new a(null);
    private final NfcF c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.h$a */
    /* JADX INFO: compiled from: NfcFWrapper.kt */
    public static final class a {
        private a() {
        }

        public final NfcFWrapper a(Tag tag) {
            Intrinsics.checkParameterIsNotNull(tag, "tag");
            NfcF nfcF = NfcF.get(tag);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (nfcF != null) {
                return new NfcFWrapper(nfcF, defaultConstructorMarker);
            }
            return null;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.h$b */
    /* JADX INFO: compiled from: NfcFWrapper.kt */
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
            return NfcFWrapper.this.getC().transceive(this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.h$c */
    /* JADX INFO: compiled from: NfcFWrapper.kt */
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

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.h$d */
    /* JADX INFO: compiled from: NfcFWrapper.kt */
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

    private NfcFWrapper(NfcF nfcF) {
        this.c = nfcF;
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void a(int i, NfcTechWrapper.a<Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        try {
            getC().setTimeout(i);
            callback.onSuccess(Unit.INSTANCE);
        } catch (Throwable th) {
            th.printStackTrace();
            FLog.w("NfcFWrapper", null, th);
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
            FLog.w("NfcFWrapper", null, th);
            callback.a(Error.SYSTEM_INTERNAL_ERROR, th.getMessage());
        }
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    /* JADX INFO: renamed from: c, reason: from getter */
    public NfcF getC() {
        return this.c;
    }

    public /* synthetic */ NfcFWrapper(NfcF nfcF, DefaultConstructorMarker defaultConstructorMarker) {
        this(nfcF);
    }

    @Override // com.finogeeks.lib.applet.api.nfc.tech.NfcTechWrapper
    public void a(byte[] bytes, NfcTechWrapper.a<byte[]> callback) {
        Intrinsics.checkParameterIsNotNull(bytes, "bytes");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        h.a(new b(bytes)).b(new c(callback)).a(new d(callback)).a();
    }
}

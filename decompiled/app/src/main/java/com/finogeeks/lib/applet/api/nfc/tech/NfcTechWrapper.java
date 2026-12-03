package com.finogeeks.lib.applet.api.nfc.tech;

import android.nfc.NdefRecord;
import android.nfc.tech.IsoDep;
import android.nfc.tech.MifareClassic;
import android.nfc.tech.MifareUltralight;
import android.nfc.tech.Ndef;
import android.nfc.tech.NfcA;
import android.nfc.tech.NfcB;
import android.nfc.tech.NfcF;
import android.nfc.tech.NfcV;
import android.nfc.tech.TagTechnology;
import com.finogeeks.lib.applet.api.nfc.Error;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.g4;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.f;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.i, reason: from Kotlin metadata */
/* JADX INFO: compiled from: NfcTechWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\n\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002&'J\u001d\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\t\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\bJ\u001d\u0010\f\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0016¢\u0006\u0004\b\f\u0010\bJ\u001d\u0010\u000e\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\r0\u0004H&¢\u0006\u0004\b\u000e\u0010\bJ\u001d\u0010\u0010\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bJ%\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H&¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001a\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006("}, d2 = {"Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper;", "Landroid/nfc/tech/TagTechnology;", "T", "", "Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;", "", "callback", "close", "(Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "connect", "", "getAtqa", "getHistoricalBytes", "", "getMaxTransceiveLength", "", "getSak", "timeout", "setTimeout", "(ILcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "bytes", "transceive", "([BLcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "", "Landroid/nfc/NdefRecord;", "records", "writeNdefMessage", "([Landroid/nfc/NdefRecord;Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;)V", "", "isConnected", "()Z", "getTech", "()Landroid/nfc/tech/TagTechnology;", "tech", "", "getTechName", "()Ljava/lang/String;", "techName", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public interface NfcTechWrapper<T extends TagTechnology> {
    public static final b a = b.b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.i$a */
    /* JADX INFO: compiled from: NfcTechWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/finogeeks/lib/applet/api/nfc/tech/NfcTechWrapper$Callback;", "T", "", "onFail", "", f.U, "Lcom/finogeeks/lib/applet/api/nfc/Error;", "extraMsg", "", "onSuccess", bt.aG, "(Ljava/lang/Object;)V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public interface a<T> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NfcTechWrapper.kt */
        public static final class C0044a {
            public static /* synthetic */ void a(a aVar, Error error, String str, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFail");
                }
                if ((i & 2) != 0) {
                    str = "";
                }
                aVar.a(error, str);
            }
        }

        void a(Error error, String str);

        void onSuccess(T t);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.i$b */
    /* JADX INFO: compiled from: NfcTechWrapper.kt */
    public static final class b {
        static final /* synthetic */ b b = new b();
        private static final Map<String, String> a = MapsKt.mapOf(TuplesKt.to(IsoDep.class.getName(), "ISO-DEP"), TuplesKt.to(MifareClassic.class.getName(), "MIFARE Classic"), TuplesKt.to(MifareUltralight.class.getName(), "MIFARE Ultralight"), TuplesKt.to(Ndef.class.getName(), "NDEF"), TuplesKt.to(NfcA.class.getName(), "NFC-A"), TuplesKt.to(NfcB.class.getName(), "NFC-B"), TuplesKt.to(NfcF.class.getName(), "NFC-F"), TuplesKt.to(NfcV.class.getName(), "NFC-V"));

        private b() {
        }

        public final Map<String, String> a() {
            return a;
        }
    }

    String a();

    void a(int i, a<Unit> aVar);

    void a(a<Unit> aVar);

    void a(byte[] bArr, a<byte[]> aVar);

    void a(NdefRecord[] ndefRecordArr, a<Unit> aVar);

    void b(a<Integer> aVar);

    boolean b();

    T c();

    void c(a<byte[]> aVar);

    void d(a<Unit> aVar);

    void e(a<Short> aVar);

    void f(a<byte[]> aVar);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.u.d.i$c */
    /* JADX INFO: compiled from: NfcTechWrapper.kt */
    public static final class c {
        public static <T extends TagTechnology> String a(NfcTechWrapper<T> nfcTechWrapper) {
            String str = NfcTechWrapper.a.a().get(nfcTechWrapper.c().getClass().getName());
            if (str != null) {
                return str;
            }
            throw new IllegalArgumentException("Unknown NFC tech(" + nfcTechWrapper.c().getClass().getName() + g4.l);
        }

        public static <T extends TagTechnology> void b(NfcTechWrapper<T> nfcTechWrapper, a<Unit> callback) {
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            try {
                if (nfcTechWrapper.b()) {
                    a.C0044a.a(callback, Error.TECH_ALREADY_CONNECTED, null, 2, null);
                } else {
                    nfcTechWrapper.c().connect();
                    callback.onSuccess(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                FLog.w$default("NfcTechWrapper", th.getMessage(), null, 4, null);
                callback.a(Error.SYSTEM_INTERNAL_ERROR, th.getMessage());
            }
        }

        public static <T extends TagTechnology> void c(NfcTechWrapper<T> nfcTechWrapper, a<byte[]> callback) {
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            a.C0044a.a(callback, Error.FUNCTION_NOT_SUPPORT, null, 2, null);
        }

        public static <T extends TagTechnology> void d(NfcTechWrapper<T> nfcTechWrapper, a<byte[]> callback) {
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            a.C0044a.a(callback, Error.FUNCTION_NOT_SUPPORT, null, 2, null);
        }

        public static <T extends TagTechnology> void e(NfcTechWrapper<T> nfcTechWrapper, a<Short> callback) {
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            a.C0044a.a(callback, Error.FUNCTION_NOT_SUPPORT, null, 2, null);
        }

        public static <T extends TagTechnology> void a(NfcTechWrapper<T> nfcTechWrapper, a<Unit> callback) {
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            try {
                nfcTechWrapper.c().close();
                callback.onSuccess(Unit.INSTANCE);
            } catch (Throwable th) {
                th.printStackTrace();
                FLog.w$default("NfcTechWrapper", th.getMessage(), null, 4, null);
                callback.a(Error.SYSTEM_INTERNAL_ERROR, th.getMessage());
            }
        }

        public static <T extends TagTechnology> void a(NfcTechWrapper<T> nfcTechWrapper, NdefRecord[] records, a<Unit> callback) {
            Intrinsics.checkParameterIsNotNull(records, "records");
            Intrinsics.checkParameterIsNotNull(callback, "callback");
            a.C0044a.a(callback, Error.FUNCTION_NOT_SUPPORT, null, 2, null);
        }
    }
}

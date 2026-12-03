package com.finogeeks.lib.applet.camera.realistic;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.common.HybridBinarizer;
import java.util.ArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: ZXingDecoder.kt */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private final MultiFormatReader a;

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        boolean z = false;
        this(z, z, 3, null);
    }

    public d(boolean z, boolean z2) {
        MultiFormatReader multiFormatReader = new MultiFormatReader();
        this.a = multiFormatReader;
        ArrayList arrayList = new ArrayList();
        if (z) {
            ArrayList arrayList2 = new ArrayList(11);
            arrayList2.add(BarcodeFormat.UPC_A);
            arrayList2.add(BarcodeFormat.UPC_E);
            arrayList2.add(BarcodeFormat.EAN_13);
            arrayList2.add(BarcodeFormat.EAN_8);
            arrayList2.add(BarcodeFormat.RSS_14);
            arrayList2.add(BarcodeFormat.RSS_EXPANDED);
            arrayList2.add(BarcodeFormat.CODE_39);
            arrayList2.add(BarcodeFormat.CODE_93);
            arrayList2.add(BarcodeFormat.CODE_128);
            arrayList2.add(BarcodeFormat.ITF);
            arrayList2.add(BarcodeFormat.CODABAR);
            arrayList.addAll(arrayList2);
        }
        if (z2) {
            arrayList.add(BarcodeFormat.QR_CODE);
        }
        multiFormatReader.setHints(MapsKt.mapOf(TuplesKt.to(DecodeHintType.POSSIBLE_FORMATS, arrayList), TuplesKt.to(DecodeHintType.CHARACTER_SET, Charsets.UTF_8)));
    }

    public final Result a(int i, int i2, int[] argbPixels) {
        Result resultDecodeWithState;
        Intrinsics.checkParameterIsNotNull(argbPixels, "argbPixels");
        RGBLuminanceSource rGBLuminanceSource = new RGBLuminanceSource(i, i2, argbPixels);
        Result resultDecodeWithState2 = null;
        try {
            resultDecodeWithState = this.a.decodeWithState(new BinaryBitmap(new HybridBinarizer(rGBLuminanceSource)));
            this.a.reset();
        } catch (Throwable unused) {
            this.a.reset();
            resultDecodeWithState = null;
        }
        if (resultDecodeWithState != null) {
            return resultDecodeWithState;
        }
        try {
            resultDecodeWithState2 = this.a.decodeWithState(new BinaryBitmap(new HybridBinarizer(rGBLuminanceSource.invert())));
        } catch (Throwable unused2) {
        }
        this.a.reset();
        return resultDecodeWithState2;
    }

    public /* synthetic */ d(boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2);
    }
}

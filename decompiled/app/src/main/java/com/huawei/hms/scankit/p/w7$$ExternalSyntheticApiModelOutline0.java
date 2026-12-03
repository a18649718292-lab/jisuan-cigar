package com.huawei.hms.scankit.p;

import android.security.keystore.KeyGenParameterSpec;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthTdscdma;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttributeView;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w7$$ExternalSyntheticApiModelOutline0 {
    public static /* synthetic */ KeyGenParameterSpec.Builder m(String str, int i) {
        return new KeyGenParameterSpec.Builder(str, i);
    }

    public static /* bridge */ /* synthetic */ CellSignalStrengthNr m(Object obj) {
        return (CellSignalStrengthNr) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ CellSignalStrengthTdscdma m247m(Object obj) {
        return (CellSignalStrengthTdscdma) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m249m() {
        return CellSignalStrengthNr.class;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ OpenOption m254m(Object obj) {
        return (OpenOption) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ FileAttributeView m257m(Object obj) {
        return (FileAttributeView) obj;
    }

    public static /* synthetic */ ZipFile m(File file, Charset charset) {
        return new ZipFile(file, charset);
    }

    public static /* synthetic */ ZipFile m(String str, Charset charset) {
        return new ZipFile(str, charset);
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m260m() {
    }

    /* JADX INFO: renamed from: m$1, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m267m$1() {
        return CellSignalStrengthTdscdma.class;
    }

    /* JADX INFO: renamed from: m$1, reason: collision with other method in class */
    public static /* synthetic */ void m269m$1() {
    }
}

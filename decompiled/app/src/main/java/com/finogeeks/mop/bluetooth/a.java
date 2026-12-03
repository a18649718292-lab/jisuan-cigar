package com.finogeeks.mop.bluetooth;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothPlugin.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final String a(String str) {
        if (str == null) {
            return "";
        }
        String upperCase = str.toUpperCase();
        Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
        return upperCase;
    }
}

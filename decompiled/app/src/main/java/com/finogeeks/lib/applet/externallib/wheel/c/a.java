package com.finogeeks.lib.applet.externallib.wheel.c;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: Formatters.kt */
/* JADX INFO: loaded from: classes.dex */
public class a<T> implements b {
    private final String a;

    public a(String format) {
        Intrinsics.checkParameterIsNotNull(format, "format");
        this.a = format;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.finogeeks.lib.applet.externallib.wheel.c.b
    public String a(Object obj) {
        String str;
        if (obj == null) {
            return "";
        }
        if (!(obj instanceof Object)) {
            obj = null;
        }
        if (obj != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
            str = String.format(locale, this.a, Arrays.copyOf(new Object[]{b(obj)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(locale, format, *args)");
            if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        return str != null ? str : "";
    }

    protected Object b(T t) {
        throw null;
    }

    public /* synthetic */ a(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "%s" : str);
    }
}

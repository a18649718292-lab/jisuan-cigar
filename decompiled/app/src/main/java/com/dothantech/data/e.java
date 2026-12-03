package com.dothantech.data;

import com.dothantech.printer.IDzPrinter;
import com.dothantech.printer.IDzPrinter2;

/* JADX INFO: compiled from: DataChannel.java */
/* JADX INFO: loaded from: classes.dex */
public interface e {

    /* JADX INFO: compiled from: DataChannel.java */
    public interface a {

        /* JADX WARN: $VALUES field not found */
        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX INFO: renamed from: com.dothantech.data.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DataChannel.java */
        public static final class EnumC0010a {
            public static final int a = 1;
            public static final int b = 2;
            public static final int c = 3;
            private static final /* synthetic */ int[] d = {1, 2, 3};
        }

        void b(boolean z);

        int e();
    }

    /* JADX INFO: compiled from: DataChannel.java */
    public interface b {
        void a_(int i, int i2);
    }

    /* JADX INFO: compiled from: DataChannel.java */
    public interface c {
        boolean a(boolean z);

        void a_(int i);
    }

    void a();

    void a(f fVar);

    void a(j.a aVar);

    void a(IDzPrinter.PrinterState printerState);

    boolean a(IDzPrinter2.PrinterParam printerParam);

    boolean a(byte[] bArr, int i, int i2, boolean z);

    boolean b(IDzPrinter2.PrinterParam printerParam);

    String d();
}

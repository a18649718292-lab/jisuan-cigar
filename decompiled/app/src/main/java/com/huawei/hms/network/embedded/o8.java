package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes2.dex */
public final class o8 {
    public final FileChannel a;

    public o8(FileChannel fileChannel) {
        this.a = fileChannel;
    }

    public void a(long j, bb bbVar, long j2) throws IOException {
        if (j2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        while (j2 > 0) {
            long jTransferTo = this.a.transferTo(j, j2, bbVar);
            j += jTransferTo;
            j2 -= jTransferTo;
        }
    }

    public void b(long j, bb bbVar, long j2) throws IOException {
        if (j2 < 0 || j2 > bbVar.B()) {
            throw new IndexOutOfBoundsException();
        }
        long j3 = j;
        long j4 = j2;
        while (j4 > 0) {
            long jTransferFrom = this.a.transferFrom(bbVar, j3, j4);
            j3 += jTransferFrom;
            j4 -= jTransferFrom;
        }
    }
}

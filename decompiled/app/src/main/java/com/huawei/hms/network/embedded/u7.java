package com.huawei.hms.network.embedded;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u7 {

    public class a extends u7 {
        public final /* synthetic */ o7 a;
        public final /* synthetic */ eb b;

        public a(o7 o7Var, eb ebVar) {
            this.a = o7Var;
            this.b = ebVar;
        }

        @Override // com.huawei.hms.network.embedded.u7
        public long contentLength() throws IOException {
            return this.b.j();
        }

        @Override // com.huawei.hms.network.embedded.u7
        @Nullable
        public o7 contentType() {
            return this.a;
        }

        @Override // com.huawei.hms.network.embedded.u7
        public void writeTo(cb cbVar) throws IOException {
            cbVar.a(this.b);
        }
    }

    public class b extends u7 {
        public final /* synthetic */ o7 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ byte[] c;
        public final /* synthetic */ int d;

        public b(o7 o7Var, int i, byte[] bArr, int i2) {
            this.a = o7Var;
            this.b = i;
            this.c = bArr;
            this.d = i2;
        }

        @Override // com.huawei.hms.network.embedded.u7
        public long contentLength() {
            return this.b;
        }

        @Override // com.huawei.hms.network.embedded.u7
        @Nullable
        public o7 contentType() {
            return this.a;
        }

        @Override // com.huawei.hms.network.embedded.u7
        public void writeTo(cb cbVar) throws IOException {
            cbVar.write(this.c, this.d, this.b);
        }
    }

    public class c extends u7 {
        public final /* synthetic */ o7 a;
        public final /* synthetic */ File b;

        public c(o7 o7Var, File file) {
            this.a = o7Var;
            this.b = file;
        }

        @Override // com.huawei.hms.network.embedded.u7
        public long contentLength() {
            return this.b.length();
        }

        @Override // com.huawei.hms.network.embedded.u7
        @Nullable
        public o7 contentType() {
            return this.a;
        }

        @Override // com.huawei.hms.network.embedded.u7
        public void writeTo(cb cbVar) throws IOException {
            zb zbVarC = ob.c(this.b);
            try {
                cbVar.a(zbVarC);
                if (zbVarC != null) {
                    zbVarC.close();
                }
            } catch (Throwable th) {
                if (zbVarC != null) {
                    try {
                        zbVarC.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public static u7 create(@Nullable o7 o7Var, eb ebVar) {
        return new a(o7Var, ebVar);
    }

    public static u7 create(@Nullable o7 o7Var, File file) {
        if (file != null) {
            return new c(o7Var, file);
        }
        throw new NullPointerException("file == null");
    }

    public static u7 create(@Nullable o7 o7Var, String str) {
        Charset charsetA = StandardCharsets.UTF_8;
        if (o7Var != null && (charsetA = o7Var.a()) == null) {
            charsetA = StandardCharsets.UTF_8;
            o7Var = o7.b(o7Var + "; charset=utf-8");
        }
        return create(o7Var, str.getBytes(charsetA));
    }

    public static u7 create(@Nullable o7 o7Var, byte[] bArr) {
        return create(o7Var, bArr, 0, bArr.length);
    }

    public static u7 create(@Nullable o7 o7Var, byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException("content == null");
        }
        f8.a(bArr.length, i, i2);
        return new b(o7Var, i2, bArr, i);
    }

    public long contentLength() throws IOException {
        return -1L;
    }

    @Nullable
    public abstract o7 contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(cb cbVar) throws IOException;
}

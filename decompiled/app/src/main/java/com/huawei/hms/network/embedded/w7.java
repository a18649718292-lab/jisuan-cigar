package com.huawei.hms.network.embedded;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w7 implements Closeable {

    @Nullable
    public Reader a;

    public class a extends w7 {
        public final /* synthetic */ o7 b;
        public final /* synthetic */ long c;
        public final /* synthetic */ db d;

        public a(o7 o7Var, long j, db dbVar) {
            this.b = o7Var;
            this.c = j;
            this.d = dbVar;
        }

        @Override // com.huawei.hms.network.embedded.w7
        public long v() {
            return this.c;
        }

        @Override // com.huawei.hms.network.embedded.w7
        @Nullable
        public o7 w() {
            return this.b;
        }

        @Override // com.huawei.hms.network.embedded.w7
        public db x() {
            return this.d;
        }
    }

    public static final class b extends Reader {
        public final db a;
        public final Charset b;
        public boolean c;

        @Nullable
        public Reader d;

        public b(db dbVar, Charset charset) {
            this.a = dbVar;
            this.b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.c = true;
            Reader reader = this.d;
            if (reader != null) {
                reader.close();
            } else {
                this.a.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            if (this.c) {
                throw new IOException("Stream closed");
            }
            Reader reader = this.d;
            if (reader == null) {
                InputStreamReader inputStreamReader = new InputStreamReader(this.a.m(), f8.a(this.a, this.b));
                this.d = inputStreamReader;
                reader = inputStreamReader;
            }
            return reader.read(cArr, i, i2);
        }
    }

    public static w7 a(@Nullable o7 o7Var, long j, db dbVar) {
        if (dbVar != null) {
            return new a(o7Var, j, dbVar);
        }
        throw new NullPointerException("source == null");
    }

    public static w7 a(@Nullable o7 o7Var, eb ebVar) {
        return a(o7Var, ebVar.j(), new bb().a(ebVar));
    }

    public static w7 a(@Nullable o7 o7Var, String str) {
        Charset charsetA = StandardCharsets.UTF_8;
        if (o7Var != null && (charsetA = o7Var.a()) == null) {
            charsetA = StandardCharsets.UTF_8;
            o7Var = o7.b(o7Var + "; charset=utf-8");
        }
        bb bbVarA = new bb().a(str, charsetA);
        return a(o7Var, bbVarA.B(), bbVarA);
    }

    public static w7 a(@Nullable o7 o7Var, byte[] bArr) {
        return a(o7Var, bArr.length, new bb().write(bArr));
    }

    private Charset z() {
        o7 o7VarW = w();
        return o7VarW != null ? o7VarW.a(StandardCharsets.UTF_8) : StandardCharsets.UTF_8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        f8.a(x());
    }

    public final InputStream s() {
        return x().m();
    }

    public final byte[] t() throws IOException {
        long jV = v();
        if (jV > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jV);
        }
        db dbVarX = x();
        try {
            byte[] bArrQ = dbVarX.q();
            if (dbVarX != null) {
                dbVarX.close();
            }
            if (jV == -1 || jV == bArrQ.length) {
                return bArrQ;
            }
            throw new IOException("Content-Length (" + jV + ") and stream length (" + bArrQ.length + ") disagree");
        } catch (Throwable th) {
            if (dbVarX != null) {
                try {
                    dbVarX.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final Reader u() {
        Reader reader = this.a;
        if (reader != null) {
            return reader;
        }
        b bVar = new b(x(), z());
        this.a = bVar;
        return bVar;
    }

    public abstract long v();

    @Nullable
    public abstract o7 w();

    public abstract db x();

    public final String y() throws IOException {
        db dbVarX = x();
        try {
            String strA = dbVarX.a(f8.a(dbVarX, z()));
            if (dbVarX != null) {
                dbVarX.close();
            }
            return strA;
        } catch (Throwable th) {
            if (dbVarX != null) {
                try {
                    dbVarX.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}

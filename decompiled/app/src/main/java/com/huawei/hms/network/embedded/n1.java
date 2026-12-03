package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.CreateFileUtil;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.httpclient.Request;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class n1 implements v1 {
    public static final int ENTRY_METADATA = 0;
    public static final String b = "Cache";
    public static final String c = "\n";
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 80001316;
    public com.huawei.hms.network.embedded.a a;

    public final class b implements o1 {
        public static final String f = "CacheBodyImpl";
        public boolean a;
        public com.huawei.hms.network.embedded.a.c b;
        public OutputStream c;
        public OutputStream d;

        public class a extends C0243b {
            public final /* synthetic */ n1 c;
            public final /* synthetic */ com.huawei.hms.network.embedded.a.c d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OutputStream outputStream, n1 n1Var, com.huawei.hms.network.embedded.a.c cVar) {
                super(outputStream);
                this.c = n1Var;
                this.d = cVar;
            }

            @Override // com.huawei.hms.network.embedded.n1.b.C0243b, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                synchronized (n1.this) {
                    if (b.this.a) {
                        return;
                    }
                    b.this.a = true;
                    super.close();
                    this.d.c();
                }
            }
        }

        /* JADX INFO: renamed from: com.huawei.hms.network.embedded.n1$b$b, reason: collision with other inner class name */
        public class C0243b extends OutputStream {
            public final OutputStream a;

            public C0243b(OutputStream outputStream) {
                if (outputStream == null) {
                    throw new IllegalArgumentException("outputStream == null");
                }
                this.a = outputStream;
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.a.close();
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                this.a.flush();
            }

            @Override // java.io.OutputStream
            public void write(int i) throws IOException {
                this.a.write(i);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr) throws IOException {
                this.a.write(bArr);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                this.a.write(bArr, i, i2);
            }
        }

        public b(com.huawei.hms.network.embedded.a.c cVar) {
            this.b = cVar;
            try {
                this.c = new FileOutputStream(cVar.a(1));
                this.d = new a(this.c, n1.this, cVar);
            } catch (IOException unused) {
                Logger.w(f, "An exception occurred during the commit.");
                try {
                    cVar.a();
                } catch (IOException unused2) {
                    Logger.w(f, "An exception occurred during the commit, Terminating the cached file failed !");
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.o1
        public void abort() {
            synchronized (n1.this) {
                if (this.a) {
                    return;
                }
                this.a = true;
                IoUtils.closeSecure(this.c);
                try {
                    this.b.a();
                } catch (IOException unused) {
                    Logger.w(f, "Terminating the cached file failed !");
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.o1
        public void close() throws IOException {
            OutputStream outputStream = this.d;
            if (outputStream != null) {
                outputStream.close();
            }
        }

        @Override // com.huawei.hms.network.embedded.o1
        public void write(byte[] bArr) throws IOException {
            OutputStream outputStream = this.d;
            if (outputStream != null) {
                outputStream.write(bArr);
            }
        }
    }

    public static final class c {
        public final String a;
        public final int b;
        public final String c;
        public final Headers d;
        public final long e;
        public final long f;
        public final String g;

        public c(r1.c cVar) {
            this.a = s1.key(cVar.c().getUrl());
            this.b = cVar.d().getCode();
            this.c = cVar.d().getMessage();
            this.d = Headers.of(cVar.d().getHeaders());
            this.e = cVar.f();
            this.f = cVar.a();
            this.g = cVar.d().getUrl();
        }

        public c(File file) throws Throwable {
            Throwable th;
            InputStreamReader inputStreamReader;
            BufferedReader bufferedReader;
            if (file == null) {
                throw new IOException("Cached file is empty");
            }
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream2, Charset.forName("UTF-8"));
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                        try {
                            this.a = bufferedReader.readLine();
                            this.b = u1.stringToInteger(bufferedReader.readLine(), -1);
                            this.c = bufferedReader.readLine();
                            this.e = u1.stringToLong(bufferedReader.readLine(), -1L);
                            this.f = u1.stringToLong(bufferedReader.readLine(), -1L);
                            this.g = bufferedReader.readLine();
                            Headers.Builder builder = new Headers.Builder();
                            int iStringToInteger = u1.stringToInteger(bufferedReader.readLine(), -1);
                            for (int i = 0; i < iStringToInteger; i++) {
                                String line = bufferedReader.readLine();
                                if (line != null) {
                                    builder.addLenient(line);
                                }
                            }
                            this.d = builder.build();
                            IoUtils.closeSecure((Reader) bufferedReader);
                            IoUtils.closeSecure((Reader) inputStreamReader);
                            IoUtils.closeSecure((InputStream) fileInputStream2);
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream2;
                            IoUtils.closeSecure((Reader) bufferedReader);
                            IoUtils.closeSecure((Reader) inputStreamReader);
                            IoUtils.closeSecure((InputStream) fileInputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        bufferedReader = null;
                        fileInputStream = fileInputStream2;
                        th = th3;
                    }
                } catch (Throwable th4) {
                    bufferedReader = null;
                    fileInputStream = fileInputStream2;
                    th = th4;
                    inputStreamReader = null;
                }
            } catch (Throwable th5) {
                th = th5;
                inputStreamReader = null;
                bufferedReader = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(com.huawei.hms.network.embedded.a.c cVar) throws Throwable {
            BufferedWriter bufferedWriter;
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(cVar.a(0)), Charset.forName("UTF-8")));
                try {
                    bufferedWriter.write(this.a + '\n');
                    bufferedWriter.write(this.b + "\n");
                    bufferedWriter.write(this.c + '\n');
                    bufferedWriter.write(this.e + "\n");
                    bufferedWriter.write(this.f + "\n");
                    bufferedWriter.write(this.g + "\n");
                    int size = this.d.size();
                    bufferedWriter.write(size + "\n");
                    for (int i = 0; i < size; i++) {
                        bufferedWriter.write(this.d.name(i) + ":" + this.d.value(i) + '\n');
                    }
                    bufferedWriter.flush();
                    IoUtils.closeSecure((Writer) bufferedWriter);
                } catch (Throwable th) {
                    th = th;
                    IoUtils.closeSecure((Writer) bufferedWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(Request request) {
            return this.a.equals(s1.key(request.getUrl()));
        }

        public r1.c response(Request request, com.huawei.hms.network.embedded.a aVar, com.huawei.hms.network.embedded.a.e eVar) throws IOException {
            String str = this.d.get(x0.KEY_CONTENT_TYPE);
            long jStringToLong = u1.stringToLong(this.d.get("Content-Length"), -1L);
            return new r1.c(this.e, this.f, request, new u0.b().url(this.g).code(this.b).message(this.c).headers(this.d.toMultimap()).body(new h1.g(new f1.b().contentLength(jStringToLong).contentType(str).inputStream(new t1(aVar, this.a, new FileInputStream(eVar.a(1)))).build())).build());
        }
    }

    public n1(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File fileNewFile = CreateFileUtil.newFile(ContextHolder.getAppContext().getCacheDir().getPath() + File.separator + str);
        try {
            this.a = com.huawei.hms.network.embedded.a.a(fileNewFile.getCanonicalFile(), 80001316, 2, j);
        } catch (IOException unused) {
            CreateFileUtil.deleteSecure(fileNewFile);
            Logger.w(b, "DiskLruCache failed to create.");
            this.a = null;
        }
    }

    private void a(com.huawei.hms.network.embedded.a.c cVar) {
        if (cVar != null) {
            try {
                cVar.a();
            } catch (IOException unused) {
                Logger.w(b, "Terminating the cached file failed !");
            }
        }
    }

    @Override // com.huawei.hms.network.embedded.v1
    public r1.c get(Request request) {
        String strKey = s1.key(request.getUrl());
        if (TextUtils.isEmpty(strKey)) {
            return null;
        }
        try {
            com.huawei.hms.network.embedded.a.e eVarC = this.a.c(strKey);
            if (eVarC == null) {
                return null;
            }
            c cVar = new c(eVarC.a(0));
            r1.c cVarResponse = cVar.response(request, this.a, eVarC);
            if (cVar.a(request)) {
                return cVarResponse;
            }
            IoUtils.closeSecure(cVarResponse.d().getBody());
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    public boolean isInvalid() {
        return this.a == null;
    }

    @Override // com.huawei.hms.network.embedded.v1
    public o1 put(r1.c cVar) throws Throwable {
        com.huawei.hms.network.embedded.a.c cVarB;
        String strKey = s1.key(cVar.c().getUrl());
        if (TextUtils.isEmpty(strKey)) {
            return null;
        }
        c cVar2 = new c(cVar);
        try {
            cVarB = this.a.b(strKey);
            if (cVarB == null) {
                return null;
            }
            try {
                cVar2.a(cVarB);
                return new b(cVarB);
            } catch (IOException unused) {
                a(cVarB);
                return null;
            }
        } catch (IOException unused2) {
            cVarB = null;
        }
    }

    @Override // com.huawei.hms.network.embedded.v1
    public void remove(c1 c1Var) {
        if (c1Var == null) {
            return;
        }
        String strKey = s1.key(c1Var.getUrl());
        if (TextUtils.isEmpty(strKey)) {
            return;
        }
        try {
            this.a.d(strKey);
        } catch (IOException unused) {
            Logger.e(b, "remove cached files of the request failed.");
        }
    }

    @Override // com.huawei.hms.network.embedded.v1
    public void update(r1.c cVar) throws Throwable {
        com.huawei.hms.network.embedded.a.c cVarA;
        c cVar2 = new c(cVar);
        try {
            com.huawei.hms.network.embedded.a.e eVarC = this.a.c(s1.key(cVar.c().getUrl()));
            if (eVarC == null) {
                return;
            }
            try {
                cVarA = eVarC.a();
                if (cVarA != null) {
                    try {
                        cVar2.a(cVarA);
                        cVarA.c();
                    } catch (IOException unused) {
                        a(cVarA);
                    }
                }
            } catch (IOException unused2) {
                cVarA = null;
            }
        } catch (IOException unused3) {
        }
    }
}

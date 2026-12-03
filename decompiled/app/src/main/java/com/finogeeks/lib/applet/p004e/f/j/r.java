package com.finogeeks.lib.applet.p004e.f.j;

import android.content.Context;
import android.util.Base64OutputStream;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.p004e.e.d;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ResponseBodyFileManager.java */
/* JADX INFO: loaded from: classes.dex */
public class r {
    private final Context a;
    private final Map<String, com.finogeeks.lib.applet.p004e.f.j.a> b = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: compiled from: ResponseBodyFileManager.java */
    private class a implements Callable<String> {
        private final InputStream a;
        private final com.finogeeks.lib.applet.p004e.f.j.a b;

        public a(r rVar, InputStream inputStream, com.finogeeks.lib.applet.p004e.f.j.a aVar) {
            this.a = inputStream;
            this.b = aVar;
        }

        private String a(InputStream inputStream, com.finogeeks.lib.applet.p004e.f.j.a aVar) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            PrintWriter printWriter = new PrintWriter(byteArrayOutputStream);
            aVar.a(printWriter, inputStream);
            printWriter.flush();
            return byteArrayOutputStream.toString("UTF-8");
        }

        @Override // java.util.concurrent.Callable
        public String call() {
            return a(this.a, this.b);
        }
    }

    public r(Context context) {
        this.a = context;
    }

    private static String b(String str) {
        return "network-response-body-" + str;
    }

    public void a() {
        for (File file : this.a.getFilesDir().listFiles()) {
            if (file.getName().startsWith("network-response-body-") && !file.delete()) {
                FLog.w("ResponseBodyFileManager", "Failed to delete " + file.getAbsolutePath());
            }
        }
        FLog.i("ResponseBodyFileManager", "Cleaned up temporary network files.");
    }

    public q a(String str) throws IOException {
        FileInputStream fileInputStreamOpenFileInput = this.a.openFileInput(b(str));
        try {
            int i = fileInputStreamOpenFileInput.read();
            if (i != -1) {
                q qVar = new q();
                qVar.b = i != 0;
                com.finogeeks.lib.applet.p004e.f.j.a aVar = this.b.get(str);
                if (aVar != null) {
                    qVar.a = a(aVar, fileInputStreamOpenFileInput);
                } else {
                    qVar.a = d.a((InputStream) fileInputStreamOpenFileInput);
                }
                fileInputStreamOpenFileInput.close();
                return qVar;
            }
            throw new EOFException("Failed to read base64Encode byte");
        } catch (Throwable th) {
            fileInputStreamOpenFileInput.close();
            throw th;
        }
    }

    private String a(com.finogeeks.lib.applet.p004e.f.j.a aVar, InputStream inputStream) throws Throwable {
        a aVar2 = new a(this, inputStream, aVar);
        ExecutorService executorServiceB = b.b();
        if (executorServiceB == null) {
            return null;
        }
        Future futureSubmit = executorServiceB.submit(aVar2);
        try {
            return (String) d.a(futureSubmit, 10L, TimeUnit.SECONDS);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            com.finogeeks.lib.applet.p004e.e.a.a(cause, IOException.class);
            com.finogeeks.lib.applet.p004e.e.a.a(cause);
            throw null;
        } catch (TimeoutException unused) {
            futureSubmit.cancel(true);
            return "Time out after 10 seconds of attempting to pretty print\n" + d.a(inputStream);
        }
    }

    public OutputStream a(String str, boolean z) throws IOException {
        FileOutputStream fileOutputStreamOpenFileOutput = this.a.openFileOutput(b(str), 0);
        fileOutputStreamOpenFileOutput.write(z ? 1 : 0);
        return z ? new Base64OutputStream(fileOutputStreamOpenFileOutput, 0) : fileOutputStreamOpenFileOutput;
    }

    public void a(String str, com.finogeeks.lib.applet.p004e.f.j.a aVar) {
        if (this.b.put(str, aVar) == null) {
            return;
        }
        throw new IllegalArgumentException("cannot associate different pretty printers with the same request id: " + str);
    }
}

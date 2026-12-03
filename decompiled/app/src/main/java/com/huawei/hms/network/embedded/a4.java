package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class a4 extends u7 {
    public static final String b = "OkRequestBody";
    public final h1.e a;

    public a4(h1.e eVar) {
        this.a = eVar;
    }

    @Override // com.huawei.hms.network.embedded.u7
    public long contentLength() throws IOException {
        return this.a.contentLength();
    }

    @Override // com.huawei.hms.network.embedded.u7
    @Nullable
    public o7 contentType() {
        String strContentType = this.a.contentType();
        if (strContentType == null) {
            return null;
        }
        return o7.b(strContentType);
    }

    @Override // com.huawei.hms.network.embedded.u7
    public boolean isDuplex() {
        return this.a.isDuplex();
    }

    @Override // com.huawei.hms.network.embedded.u7
    public void writeTo(cb cbVar) throws IOException {
        b4 b4Var = new b4(cbVar);
        try {
            this.a.writeTo(b4Var);
            if (isDuplex()) {
                return;
            }
            b4Var.close();
        } catch (FileNotFoundException e) {
            Logger.w(b, "the requestBody with writeTo has error! and the FileNotFound must be changed to InterruptedIOException");
            IoUtils.closeSecure((OutputStream) b4Var);
            throw new InterruptedIOException(e.getMessage());
        } catch (IOException e2) {
            Logger.w(b, "the requestBody with writeTo has other error");
            IoUtils.closeSecure((OutputStream) b4Var);
            throw e2;
        }
    }
}

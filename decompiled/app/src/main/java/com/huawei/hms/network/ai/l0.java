package com.huawei.hms.network.ai;

import com.huawei.hms.framework.common.CreateFileUtil;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes2.dex */
public class l0 {
    public static final String a = "AIModelZipUtils";

    public static boolean a(String str, String str2, String str3) throws IOException {
        Logger.v(a, "model download write file success,unzip start");
        FileInputStream fileInputStreamNewSafeFileInputStream = CreateFileUtil.newSafeFileInputStream(str);
        ZipInputStream zipInputStream = new ZipInputStream(fileInputStreamNewSafeFileInputStream);
        File fileNewSafeFile = CreateFileUtil.newSafeFile(str2);
        if (!fileNewSafeFile.exists()) {
            fileNewSafeFile.mkdir();
        }
        int i = 0;
        boolean z = false;
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null || i >= 30) {
                break;
            }
            String name = nextEntry.getName();
            if (name.endsWith(".model")) {
                Logger.v(a, "unzip file model:" + name);
                FileOutputStream fileOutputStreamNewSafeFileOutputStream = CreateFileUtil.newSafeFileOutputStream(CreateFileUtil.newSafeFile(str2 + str3));
                byte[] bArr = new byte[2048];
                while (true) {
                    int i2 = zipInputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    fileOutputStreamNewSafeFileOutputStream.write(bArr, 0, i2);
                    fileOutputStreamNewSafeFileOutputStream.flush();
                }
                IoUtils.closeSecure((OutputStream) fileOutputStreamNewSafeFileOutputStream);
                z = true;
            }
            i++;
        }
        IoUtils.closeSecure((InputStream) fileInputStreamNewSafeFileInputStream);
        IoUtils.closeSecure((InputStream) zipInputStream);
        CreateFileUtil.deleteSecure(str);
        Logger.v(a, "unzip file success:" + z + " entries:" + i);
        return z;
    }
}

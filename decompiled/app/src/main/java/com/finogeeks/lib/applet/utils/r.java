package com.finogeeks.lib.applet.utils;

import com.finogeeks.lib.applet.modules.log.FLog;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: compiled from: FileSizeUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class r {
    public static long a(File file) {
        if (file.exists()) {
            return new FileInputStream(file).available();
        }
        FLog.w("获取文件大小", "文件不存在");
        return 0L;
    }
}

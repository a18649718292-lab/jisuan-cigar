package com.finogeeks.lib.applet.utils;

import android.os.Build;
import java.io.BufferedReader;
import java.io.FileReader;

/* JADX INFO: compiled from: CpuUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class n {
    public static String b() throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"), 8192);
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                bufferedReader.close();
                                break;
                            }
                            String[] strArrSplit = line.split(":");
                            if (strArrSplit.length > 1 && strArrSplit[0].trim().replace(" ", "_").contains("Hardware")) {
                                if (strArrSplit[1].contains("based on")) {
                                    String strTrim = strArrSplit[1].split("based on")[1].trim();
                                    try {
                                        bufferedReader.close();
                                    } catch (Throwable th) {
                                        th.printStackTrace();
                                    }
                                    return strTrim;
                                }
                                String strTrim2 = strArrSplit[1].trim();
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th2) {
                                    th2.printStackTrace();
                                }
                                return strTrim2;
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            bufferedReader.close();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        try {
                            bufferedReader2.close();
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th6) {
            th = th6;
        }
        return null;
    }

    public static String a() {
        return Build.SUPPORTED_ABIS[0];
    }
}

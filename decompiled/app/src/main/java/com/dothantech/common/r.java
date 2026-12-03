package com.dothantech.common;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.channels.FileChannel;
import java.util.Comparator;

/* JADX INFO: compiled from: DzFile.java */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final Comparator<String> a;
    private static w b = w.a("DzCommon");

    static {
        new s();
        a = new t();
    }

    private static String f(String str) {
        int iLastIndexOf;
        return (!ab.a((CharSequence) str) && (iLastIndexOf = str.lastIndexOf(File.separator)) >= 0) ? str.substring(iLastIndexOf + 1) : str;
    }

    private static String g(String str) {
        if (ab.a((CharSequence) str)) {
            return str;
        }
        int iLastIndexOf = str.lastIndexOf(File.separator);
        if (iLastIndexOf < 0) {
            return "";
        }
        return str.substring(0, iLastIndexOf + 1);
    }

    public static String b(String str) {
        if (ab.a((CharSequence) str) || str.endsWith(File.separator)) {
            return str;
        }
        return str + File.separator;
    }

    public static String a(String str, String str2, String str3) {
        int iLastIndexOf;
        if (str == null) {
            return null;
        }
        String strG = g(str);
        StringBuilder sb = new StringBuilder();
        sb.append(strG);
        String strF = f(str);
        if (!ab.a((CharSequence) strF) && (iLastIndexOf = strF.lastIndexOf(46)) >= 0) {
            strF = strF.substring(0, iLastIndexOf);
        }
        sb.append(strF);
        sb.append(str3);
        return sb.toString();
    }

    public static boolean c(String str) {
        if (ab.a((CharSequence) str)) {
            return false;
        }
        return a(new File(str));
    }

    private static boolean a(File file) {
        try {
            return file.exists() && file.isFile();
        } catch (Exception e) {
            b.d("DzFile.exists(%s) failed for %s", file.getName(), e.toString());
            return false;
        }
    }

    public static boolean a(InputStream inputStream, String str) {
        return a(inputStream, str, true);
    }

    private static boolean a(InputStream inputStream, String str, boolean z) throws Throwable {
        if (inputStream == null || ab.a((CharSequence) str)) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                try {
                    boolean zA = a(inputStream, fileOutputStream2);
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return zA;
                } catch (FileNotFoundException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    b.d("DzFile.copy(.., %s) failed for %s", str, e.toString());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e5) {
            e = e5;
        }
    }

    private static boolean a(InputStream inputStream, OutputStream outputStream) {
        if (inputStream == null) {
            return false;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStream.read(bArr);
                if (i > 0) {
                    outputStream.write(bArr, 0, i);
                } else {
                    outputStream.flush();
                    return true;
                }
            }
        } catch (IOException e) {
            b.d("DzFile.copy(.., ..) failed for %s", e.toString());
            return false;
        }
    }

    public static boolean d(String str) {
        if (ab.a((CharSequence) str)) {
            return false;
        }
        try {
            return b(new File(str));
        } catch (Exception e) {
            b.d("DzFile.delete(%s) failed for %s", str, e.toString());
            return false;
        }
    }

    private static boolean b(File file) {
        try {
            return a(file, true);
        } catch (Exception e) {
            b.d("DzFile.delete(%s) failed for %s", file.getName(), e.toString());
            return false;
        }
    }

    public static boolean a(File file, boolean z) {
        try {
            if (!file.exists()) {
                return false;
            }
            if (file.isFile()) {
                return file.delete();
            }
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    if (fileArrListFiles.length > 0 && !z) {
                        return false;
                    }
                    for (File file2 : fileArrListFiles) {
                        if (!a(file2, z)) {
                            return false;
                        }
                    }
                    return file.delete();
                }
                return file.delete();
            }
            return false;
        } catch (Exception e) {
            b.d("DzFile.delete(%s) failed for %s", file.getPath(), e.toString());
        }
    }

    public static boolean a(String str, String str2) {
        try {
            File file = new File(str);
            if (!a(file)) {
                return false;
            }
            File file2 = new File(str2);
            if (a(file2)) {
                return false;
            }
            if (str2.charAt(0) != File.separatorChar || p.c(g(str2))) {
                if (file.renameTo(file2)) {
                    return true;
                }
                return a(file, file2);
            }
        } catch (Exception e) {
            b.d("DzFile.move(%s, %s) failed for %s", str, str2, e.toString());
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[SYNTHETIC] */
    private static boolean a(File file, File file2) throws Throwable {
        FileChannel channel;
        Exception e;
        FileChannel channel2;
        FileChannel fileChannel = null;
        try {
            try {
                channel2 = new FileInputStream(file).getChannel();
                try {
                    channel = new FileOutputStream(file2).getChannel();
                    try {
                        channel2.transferTo(0L, channel2.size(), channel);
                        if (channel2 != null) {
                            channel2.close();
                        } else {
                            fileChannel = channel2;
                        }
                        try {
                            a(file, true);
                            if (fileChannel != null) {
                                try {
                                    fileChannel.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            return true;
                        } catch (Exception e4) {
                            channel2 = fileChannel;
                            e = e4;
                            b.d("DzFile.move(%s) failed from %s to %s", file.getPath(), file2.getPath(), e.toString());
                            if (channel2 != null) {
                                try {
                                    channel2.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (IOException e6) {
                                    e6.printStackTrace();
                                }
                            }
                            return false;
                        } catch (Throwable th) {
                            th = th;
                            if (fileChannel != null) {
                                try {
                                    fileChannel.close();
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                }
                            }
                            if (channel != null) {
                                try {
                                    channel.close();
                                    throw th;
                                } catch (IOException e8) {
                                    e8.printStackTrace();
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e9) {
                        e = e9;
                    }
                } catch (Exception e10) {
                    channel = null;
                    e = e10;
                } catch (Throwable th2) {
                    th = th2;
                    channel = null;
                    fileChannel = channel2;
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    if (channel != null) {
                        channel.close();
                        throw th;
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            channel = null;
            e = e11;
            channel2 = null;
        } catch (Throwable th4) {
            th = th4;
            channel = null;
        }
    }

    public static String e(String str) {
        if (ab.a((CharSequence) str)) {
            return null;
        }
        return c(new File(str));
    }

    private static String c(File file) {
        FileInputStream fileInputStream;
        if (file.exists() && !file.isDirectory()) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[(int) file.length()];
                    fileInputStream.read(bArr);
                    fileInputStream.close();
                    return new String(bArr, "UTF-8");
                } catch (Throwable unused) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    return null;
                }
            } catch (Throwable unused3) {
                fileInputStream = null;
            }
        }
        return null;
    }

    public static boolean b(String str, String str2) {
        return a(str, str2, true);
    }

    private static boolean a(String str, String str2, boolean z) {
        if (ab.a((CharSequence) str2)) {
            return false;
        }
        try {
            return a(str, str2.getBytes("UTF-8"), true);
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    private static boolean a(String str, byte[] bArr, boolean z) throws Throwable {
        if (bArr == null || bArr.length <= 0 || ab.a((CharSequence) str)) {
            return false;
        }
        if (c(str) && !z) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                try {
                    fileOutputStream2.write(bArr);
                    fileOutputStream2.flush();
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    b.d("DzFile.saveFile(%s) failed for %s", str, e.toString());
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    /* JADX INFO: compiled from: DzFile.java */
    public static class a {
        public final String a;
        public final int b;
        public final String c;

        public a(String str) {
            char cCharAt;
            if (ab.a((CharSequence) str)) {
                this.a = "";
                this.b = -1;
                this.c = "";
                return;
            }
            String strA = r.a(str);
            String strA2 = r.a(str, (String) null, "");
            if (strA2.length() > 0 && ((cCharAt = strA2.charAt(strA2.length() - 1)) == ')' || cCharAt == ']' || cCharAt == '}')) {
                strA = cCharAt + strA;
                strA2 = strA2.substring(0, strA2.length() - 1);
            }
            int i = 0;
            while (i < 9 && i < strA2.length() && Character.isDigit(strA2.charAt((strA2.length() - i) - 1))) {
                i++;
            }
            if (i > 0) {
                this.a = strA2.substring(0, strA2.length() - i);
                this.b = Integer.parseInt(strA2.substring(strA2.length() - i, strA2.length()));
            } else {
                this.a = strA2;
                this.b = -1;
            }
            this.c = strA;
        }
    }

    public static String a(String str) {
        String strF = f(str);
        if (ab.a((CharSequence) strF)) {
            return strF;
        }
        int iLastIndexOf = strF.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "";
        }
        return strF.substring(iLastIndexOf);
    }
}

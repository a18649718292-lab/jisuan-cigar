package com.finogeeks.lib.applet.utils;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.provider.FinAppletFileProvider;
import com.huawei.hms.network.embedded.g4;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.URLConnection;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.UByte;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FileUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public class s {
    private static final Pattern a = Pattern.compile("attachment;\\s*filename\\s*=\\s*(\"?)([^\"]*)\\1\\s*$", 2);

    public static String a() {
        return "__APP__.zip";
    }

    public static String a(Context context, Uri uri) {
        int columnIndex;
        String string = "";
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int columnIndex2 = cursorQuery.getColumnIndex("_display_name");
                        string = columnIndex2 >= 0 ? cursorQuery.getString(columnIndex2) : "";
                        if (TextUtils.isEmpty(string) && (columnIndex = cursorQuery.getColumnIndex("_data")) >= 0) {
                            String string2 = cursorQuery.getString(columnIndex);
                            if (!TextUtils.isEmpty(string2)) {
                                int iLastIndexOf = string2.lastIndexOf("/");
                                string = string2.substring(iLastIndexOf >= 0 ? iLastIndexOf + 1 : 0);
                            }
                        }
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e) {
            Log.e("FileUtil", "cursor.getString " + e.getMessage());
        }
        return string;
    }

    public static String b(Context context, Uri uri) {
        String path;
        if (uri != null) {
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
                if (cursorQuery == null) {
                    path = uri.getPath();
                } else {
                    cursorQuery.moveToFirst();
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    cursorQuery.close();
                    path = string;
                }
                return path.substring(path.lastIndexOf(".") + 1);
            } catch (Throwable th) {
                Log.e("FileUtil", Log.getStackTraceString(th));
            }
        }
        return null;
    }

    public static String c(Context context, Uri uri) {
        try {
            return e(a.a(context, uri));
        } catch (Exception e) {
            Log.e("FileUtil", "getFileType", e);
            return null;
        }
    }

    public static String d(Context context, Uri uri) {
        String strC;
        try {
            strC = c(context, uri);
            try {
                if (TextUtils.isEmpty(strC)) {
                    strC = context.getContentResolver().getType(uri);
                }
                if (TextUtils.isEmpty(strC)) {
                    String strA = uri.toString().startsWith("content://") ? a(context, uri) : uri.toString();
                    strC = MimeTypeMap.getSingleton().getMimeTypeFromExtension(strA.substring(strA.lastIndexOf(".") + 1));
                }
                return strC != null ? strC.toLowerCase() : strC;
            } catch (Exception e) {
                e = e;
                Log.e("FileUtil", "Failed to open resource input stream", e);
                return strC;
            }
        } catch (Exception e2) {
            e = e2;
            strC = null;
        }
    }

    public static String e(Context context, Uri uri) {
        return a.a(context, uri);
    }

    public static String f(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[4096];
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                int i = 0;
                while (i != -1) {
                    i = fileInputStream.read(bArr);
                    if (i > 0) {
                        messageDigest.update(bArr, 0, i);
                    }
                }
                String strA = a(messageDigest.digest());
                x.a(fileInputStream);
                return strA;
            } catch (Exception unused) {
                x.a(fileInputStream);
                return null;
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                x.a(fileInputStream2);
                throw th;
            }
        } catch (Exception unused2) {
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String g(String str) {
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
        return strGuessContentTypeFromName == null ? com.finogeeks.lib.applet.modules.ext.n.c(MimeTypeMap.getFileExtensionFromUrl(str).toLowerCase()) : strGuessContentTypeFromName;
    }

    public static boolean h(String str) {
        return b(a(str, 16));
    }

    public static boolean i(String str) throws Throwable {
        byte[] bArrA = a(str, 16);
        return d(bArrA) || e(bArrA) || b(bArrA) || c(bArrA);
    }

    public static boolean j(String str) {
        return c(a(str, 16));
    }

    static String k(String str) {
        try {
            Matcher matcher = a.matcher(str);
            if (matcher.find()) {
                return matcher.group(2);
            }
            return null;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public static String l(String str) {
        return Uri.fromFile(new File(str)).toString();
    }

    public static String e(String str) {
        byte[] bArrA = a(str, 16);
        if (d(bArrA)) {
            return "image/jpeg";
        }
        if (e(bArrA)) {
            return "image/png";
        }
        if (b(bArrA)) {
            return "image/bmp";
        }
        return c(bArrA) ? "image/gif" : "";
    }

    /* JADX INFO: compiled from: FileUtil.java */
    private static class a {
        public static String a(Context context, Uri uri) throws Throwable {
            String strB = b(context, uri);
            if (uri != null && TextUtils.isEmpty(strB)) {
                strB = uri.getPath();
            }
            FLog.d("FileUtil", "getPath uri: " + uri + ", path: " + strB);
            return strB;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static String b(Context context, Uri uri) throws Throwable {
            InputStream inputStream;
            InputStream inputStream2;
            Context context2;
            IOException e;
            FileOutputStream fileOutputStream;
            Uri uri2 = null;
            if (uri == null) {
                return null;
            }
            String scheme = uri.getScheme();
            if (DocumentsContract.isDocumentUri(context, uri)) {
                if (b(uri)) {
                    String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                    String str = strArrSplit[0];
                    if (!"primary".equalsIgnoreCase(str)) {
                        return "/storage/".concat(str).concat("/").concat(strArrSplit[1]);
                    }
                    return Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + strArrSplit[1];
                }
                if (a(uri)) {
                    String documentId = DocumentsContract.getDocumentId(uri);
                    if (documentId == null) {
                        return a(context, uri, null, null);
                    }
                    if (documentId.startsWith("raw:")) {
                        return documentId.replaceFirst("raw:", "");
                    }
                    if (!documentId.startsWith("msf:")) {
                        try {
                            uri = ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.parseLong(documentId));
                        } catch (NumberFormatException e2) {
                            e2.printStackTrace();
                        }
                        return a(context, uri, null, null);
                    }
                    try {
                        try {
                            File file = new File(context.getCacheDir(), "finapplet_" + documentId.replaceFirst(":", "_") + "." + ((String) Objects.requireNonNull(context.getContentResolver().getType(uri))).split("/")[1]);
                            if (file.exists() && file.length() > 0) {
                                String absolutePath = file.getAbsolutePath();
                                x.a(null, null);
                                return absolutePath;
                            }
                            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                            if (inputStreamOpenInputStream == null) {
                                x.a(inputStreamOpenInputStream, null);
                                return null;
                            }
                            try {
                                fileOutputStream = new FileOutputStream(file);
                                try {
                                    byte[] bArr = new byte[4096];
                                    while (true) {
                                        int i = inputStreamOpenInputStream.read(bArr);
                                        if (i == -1) {
                                            fileOutputStream.flush();
                                            String absolutePath2 = file.getAbsolutePath();
                                            x.a(inputStreamOpenInputStream, fileOutputStream);
                                            return absolutePath2;
                                        }
                                        fileOutputStream.write(bArr, 0, i);
                                    }
                                } catch (IOException e3) {
                                    e = e3;
                                    e.printStackTrace();
                                    x.a(inputStreamOpenInputStream, fileOutputStream);
                                    return null;
                                }
                            } catch (IOException e4) {
                                inputStream2 = inputStreamOpenInputStream;
                                e = e4;
                                e = e;
                                inputStreamOpenInputStream = inputStream2;
                                fileOutputStream = null;
                                e.printStackTrace();
                                x.a(inputStreamOpenInputStream, fileOutputStream);
                                return null;
                            } catch (Throwable th) {
                                inputStream = inputStreamOpenInputStream;
                                th = th;
                                th = th;
                                context2 = inputStream;
                                x.a(context2, uri2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            uri2 = uri;
                            context2 = context;
                            x.a(context2, uri2);
                            throw th;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        inputStream2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = null;
                    }
                } else if (c(uri)) {
                    String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(":");
                    String str2 = strArrSplit2[0];
                    if ("image".equals(str2)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str2)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(str2)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return a(context, uri2, "_id=?", new String[]{strArrSplit2[1]});
                }
            } else {
                if ("content".equalsIgnoreCase(scheme)) {
                    return a(context, uri, null, null);
                }
                if ("file".equalsIgnoreCase(scheme)) {
                    return uri.getPath();
                }
            }
            return null;
        }

        static boolean c(Uri uri) {
            return "com.android.providers.media.documents".equals(uri.getAuthority());
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0037 A[PHI: r8
  0x0037: PHI (r8v4 android.database.Cursor) = (r8v3 android.database.Cursor), (r8v5 android.database.Cursor) binds: [B:20:0x0035, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:26:0x003f  */
        static String a(Context context, Uri uri, String str, String[] strArr) throws Throwable {
            Cursor cursorQuery;
            Cursor cursor = null;
            try {
                cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
                if (cursorQuery != null) {
                    try {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                return string;
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            return null;
        }

        static boolean a(Uri uri) {
            return "com.android.providers.downloads.documents".equals(uri.getAuthority());
        }

        static boolean b(Uri uri) {
            return "com.android.externalstorage.documents".equals(uri.getAuthority());
        }
    }

    public static boolean c(byte[] bArr) {
        if (bArr == null || bArr.length <= 7 || (bArr[0] & UByte.MAX_VALUE) != 71 || (bArr[1] & UByte.MAX_VALUE) != 73 || (bArr[2] & UByte.MAX_VALUE) != 70 || (bArr[3] & UByte.MAX_VALUE) != 56) {
            return false;
        }
        byte b = bArr[4];
        return ((b & UByte.MAX_VALUE) == 55 || (b & UByte.MAX_VALUE) == 57) && (bArr[5] & UByte.MAX_VALUE) == 97;
    }

    public static String c(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        byte[] bArr = new byte[4096];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(FinAppConfig.ENCRYPTION_TYPE_MD5);
            fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    try {
                        int i = fileInputStream.read(bArr);
                        if (i >= 0) {
                            messageDigest.update(bArr, 0, i);
                        } else {
                            x.a(fileInputStream);
                            return a(messageDigest.digest());
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        x.a(fileInputStream);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                }
                th = th;
                fileInputStream2 = fileInputStream;
                x.a(fileInputStream2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean e(byte[] bArr) {
        return bArr != null && bArr.length > 7 && (bArr[0] & UByte.MAX_VALUE) == 137 && (bArr[1] & UByte.MAX_VALUE) == 80 && (bArr[2] & UByte.MAX_VALUE) == 78 && (bArr[3] & UByte.MAX_VALUE) == 71 && (bArr[4] & UByte.MAX_VALUE) == 13 && (bArr[5] & UByte.MAX_VALUE) == 10 && (bArr[6] & UByte.MAX_VALUE) == 26 && (bArr[7] & UByte.MAX_VALUE) == 10;
    }

    public static String e(File file) {
        FileInputStream fileInputStream;
        if (file == null || !file.exists()) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i >= 0) {
                            byteArrayOutputStream2.write(bArr, 0, i);
                        } else {
                            String str = new String(byteArrayOutputStream2.toByteArray());
                            x.a(byteArrayOutputStream2, fileInputStream);
                            return str;
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        Log.e("FileUtil", "read file content exception", e);
                        x.a(byteArrayOutputStream, fileInputStream);
                        return "";
                    } catch (Throwable th) {
                        th = th;
                        x.a(byteArrayOutputStream, fileInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    x.a(byteArrayOutputStream, fileInputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    public static byte[] b(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static boolean d(byte[] bArr) {
        return bArr != null && bArr.length > 7 && (bArr[0] & UByte.MAX_VALUE) == 255 && (bArr[1] & UByte.MAX_VALUE) == 216;
    }

    public static String d(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        byte[] bArr = new byte[4096];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    try {
                        int i = fileInputStream.read(bArr);
                        if (i >= 0) {
                            messageDigest.update(bArr, 0, i);
                        } else {
                            x.a(fileInputStream);
                            return a(messageDigest.digest());
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        x.a(fileInputStream);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                }
                th = th;
                fileInputStream2 = fileInputStream;
                x.a(fileInputStream2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String f(File file) {
        return Uri.fromFile(file).toString();
    }

    private static boolean b(byte[] bArr) {
        return bArr != null && bArr.length > 7 && (bArr[0] & UByte.MAX_VALUE) == 66 && (bArr[1] & UByte.MAX_VALUE) == 77;
    }

    public static boolean b(String str, String str2) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        Exception e;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str);
            if (!file.exists()) {
                FLog.e("FileUtil", "src file not exists");
                return false;
            }
            FileInputStream fileInputStream2 = null;
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    File file2 = new File(str2);
                    File parentFile = file2.getParentFile();
                    if (parentFile != null && !parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = fileInputStream.read(bArr);
                                if (i >= 0) {
                                    fileOutputStream.write(bArr, 0, i);
                                } else {
                                    x.a(fileInputStream, fileOutputStream);
                                    return true;
                                }
                                th = th;
                                fileInputStream2 = fileInputStream;
                                x.a(fileInputStream2, fileOutputStream);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            Log.d("FileUtil", "copyFile file exception", e);
                            x.a(fileInputStream, fileOutputStream);
                            return false;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    fileOutputStream = null;
                    e = e3;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            } catch (Exception e4) {
                fileInputStream = null;
                e = e4;
                fileOutputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        } else {
            FLog.e("FileUtil", "srcPath and dstPath can not be null");
            return false;
        }
    }

    public static long c(String str) {
        if (str == null || str.trim().length() == 0) {
            return -1L;
        }
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return file.length();
        }
        return -1L;
    }

    public static byte[] a(String str, int i) throws Throwable {
        RandomAccessFile randomAccessFile;
        byte[] bArr = new byte[24];
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(str, "r");
            try {
                randomAccessFile.read(bArr, 0, i);
                try {
                    randomAccessFile.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return bArr;
            } catch (Exception unused) {
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                randomAccessFile2 = randomAccessFile;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception unused2) {
            randomAccessFile = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Uri c(Context context, String str, String str2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", str2);
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            return context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        } catch (Exception e) {
            FLog.w("FileUtil", "getUriVideoQ error", e);
            return null;
        }
    }

    public static String d(String str) {
        int iLastIndexOf;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf2 = str.lastIndexOf("/");
        String strSubstring = iLastIndexOf2 != -1 ? str.substring(iLastIndexOf2) : null;
        return (TextUtils.isEmpty(strSubstring) || (iLastIndexOf = strSubstring.lastIndexOf(".")) == -1) ? "" : strSubstring.substring(iLastIndexOf);
    }

    public static boolean a(InputStream inputStream, String str) {
        Exception e;
        FileOutputStream fileOutputStream;
        Throwable th;
        if (inputStream == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            FLog.e("FileUtil", "dstPath can not be null");
            return false;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i >= 0) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        x.a(inputStream, fileOutputStream);
                        return true;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                try {
                    Log.d("FileUtil", "copyFile file exception", e);
                    x.a(inputStream, fileOutputStream);
                    return false;
                } catch (Throwable th2) {
                    fileOutputStream2 = fileOutputStream;
                    th = th2;
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    x.a(inputStream, fileOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                x.a(inputStream, fileOutputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            th = th;
            fileOutputStream = fileOutputStream2;
            x.a(inputStream, fileOutputStream);
            throw th;
        }
    }

    public static void b(String str) {
        a(str, (List<File>) null);
    }

    public static Uri b(Context context, String str, String str2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", str2);
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            return context.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        } catch (Exception e) {
            FLog.w("FileUtil", "getUriQ error", e);
            return null;
        }
    }

    public static void a(String str, List<File> list) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            if (file.isFile()) {
                if (a(list, file)) {
                    file.delete();
                    return;
                }
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        if (a(list, file2)) {
                            file2.delete();
                        }
                    } else {
                        a(file2.getAbsolutePath(), list);
                    }
                }
                File[] fileArrListFiles2 = file.listFiles();
                if ((fileArrListFiles2 == null || fileArrListFiles2.length == 0) && a(list, file)) {
                    file.delete();
                    return;
                }
                return;
            }
            if (a(list, file)) {
                file.delete();
            }
        }
    }

    private static boolean a(List<File> list, File file) {
        if (list != null && !list.isEmpty()) {
            Iterator<File> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().equals(file)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static String a(String str) {
        return str + ".zip";
    }

    public static String a(String str, Boolean bool) {
        if (bool.booleanValue()) {
            return str + ".ftpkg.z";
        }
        return str + ".zip";
    }

    public static String a(String str, String str2) {
        return StringsKt.removeSuffix(str, (CharSequence) "/") + g4.n + str2;
    }

    public static String a(File file) throws Throwable {
        FileInputStream fileInputStream;
        String strEncodeToString = null;
        strEncodeToString = null;
        strEncodeToString = null;
        strEncodeToString = null;
        strEncodeToString = null;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[fileInputStream.available()];
                        strEncodeToString = Base64.encodeToString(bArr, 0, fileInputStream.read(bArr), 2);
                        fileInputStream.close();
                    } catch (FileNotFoundException e) {
                        e = e;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return strEncodeToString;
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return strEncodeToString;
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (FileNotFoundException e4) {
                e = e4;
                fileInputStream = null;
            } catch (IOException e5) {
                e = e5;
                fileInputStream = null;
            } catch (Throwable th) {
                th = th;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
            return strEncodeToString;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
        }
    }

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & UByte.MAX_VALUE);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static Uri a(Context context, File file) {
        return FinAppletFileProvider.a(context, file);
    }

    public static boolean a(File file, Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i) throws Throwable {
        if (file == null || bitmap == null) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        } else if (file.exists()) {
            file.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    bitmap.compress(compressFormat, i, fileOutputStream2);
                    fileOutputStream2.flush();
                    try {
                        fileOutputStream2.close();
                        return true;
                    } catch (IOException e) {
                        e.printStackTrace();
                        return true;
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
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
        } catch (IOException e5) {
            e = e5;
        }
    }

    public static Uri a(Context context, String str, String str2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", str);
            contentValues.put("mime_type", str2);
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        } catch (Exception e) {
            FLog.w("FileUtil", "getUriImageQ error", e);
            return null;
        }
    }

    public static boolean a(Context context, File file, Uri uri) throws Throwable {
        Throwable th;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Exception e;
        FileInputStream fileInputStream;
        Exception e2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getApplicationContext().getContentResolver().openFileDescriptor(uri, "w");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                x.a(null, null, parcelFileDescriptorOpenFileDescriptor);
                return false;
            }
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        try {
                            byte[] bArr = new byte[10240];
                            while (true) {
                                int i = fileInputStream.read(bArr);
                                if (i != -1) {
                                    fileOutputStream.write(bArr, 0, i);
                                } else {
                                    fileOutputStream.flush();
                                    x.a(fileOutputStream, fileInputStream, parcelFileDescriptorOpenFileDescriptor);
                                    return true;
                                }
                                fileOutputStream2 = fileOutputStream;
                                th = th;
                                x.a(fileOutputStream2, fileInputStream, parcelFileDescriptorOpenFileDescriptor);
                                throw th;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            x.a(fileOutputStream, fileInputStream, parcelFileDescriptorOpenFileDescriptor);
                            return false;
                        }
                    } catch (Throwable th2) {
                        fileOutputStream2 = fileOutputStream;
                        th = th2;
                    }
                } catch (Exception e4) {
                    e2 = e4;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e5) {
                e = e5;
                fileInputStream = null;
                e2 = e;
                fileOutputStream = null;
                e2.printStackTrace();
                x.a(fileOutputStream, fileInputStream, parcelFileDescriptorOpenFileDescriptor);
                return false;
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
            }
        } catch (Exception e6) {
            e = e6;
            parcelFileDescriptorOpenFileDescriptor = null;
        } catch (Throwable th5) {
            th = th5;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
    }

    public static boolean a(Context context, byte[] bArr, Uri uri) throws Throwable {
        Throwable th;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Exception e;
        ByteArrayInputStream byteArrayInputStream;
        Exception e2;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getApplicationContext().getContentResolver().openFileDescriptor(uri, "w");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                x.a(null, null, parcelFileDescriptorOpenFileDescriptor);
                return false;
            }
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        try {
                            byte[] bArr2 = new byte[10240];
                            while (true) {
                                int i = byteArrayInputStream.read(bArr2);
                                if (i != -1) {
                                    fileOutputStream.write(bArr2, 0, i);
                                } else {
                                    fileOutputStream.flush();
                                    x.a(fileOutputStream, byteArrayInputStream, parcelFileDescriptorOpenFileDescriptor);
                                    return true;
                                }
                                fileOutputStream2 = fileOutputStream;
                                th = th;
                                x.a(fileOutputStream2, byteArrayInputStream, parcelFileDescriptorOpenFileDescriptor);
                                throw th;
                            }
                        } catch (Exception e3) {
                            e2 = e3;
                            e2.printStackTrace();
                            x.a(fileOutputStream, byteArrayInputStream, parcelFileDescriptorOpenFileDescriptor);
                            return false;
                        }
                    } catch (Throwable th2) {
                        fileOutputStream2 = fileOutputStream;
                        th = th2;
                    }
                } catch (Exception e4) {
                    e2 = e4;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e5) {
                e = e5;
                byteArrayInputStream = null;
                e2 = e;
                fileOutputStream = null;
                e2.printStackTrace();
                x.a(fileOutputStream, byteArrayInputStream, parcelFileDescriptorOpenFileDescriptor);
                return false;
            } catch (Throwable th4) {
                th = th4;
                byteArrayInputStream = null;
            }
        } catch (Exception e6) {
            e = e6;
            parcelFileDescriptorOpenFileDescriptor = null;
        } catch (Throwable th5) {
            th = th5;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
    }

    public static String a(Context context, File file, File file2, String str, String str2) throws Throwable {
        Uri uriB;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                if (str2.startsWith("image/")) {
                    uriB = a(context, str, str2);
                } else if (str2.startsWith("video/")) {
                    uriB = c(context, str, str2);
                } else {
                    uriB = b(context, str, str2);
                }
                if (uriB == null) {
                    return null;
                }
                a(context, file, uriB);
                return e(context, uriB);
            }
            if (file2 != null && file2.exists() && file2.isDirectory()) {
                String str3 = file2.getAbsolutePath() + File.separator + str;
                b(file.getAbsolutePath(), str3);
                return str3;
            }
            return null;
        } catch (Exception e) {
            FLog.e("FileUtil", "saveFile fail", e);
            return null;
        }
    }

    public static boolean a(Context context, byte[] bArr, File file, String str, String str2) {
        Uri uriB;
        if (Build.VERSION.SDK_INT >= 29) {
            if (str2.startsWith("image/")) {
                uriB = a(context, str, str2);
            } else if (str2.startsWith("video/")) {
                uriB = c(context, str, str2);
            } else {
                uriB = b(context, str, str2);
            }
            if (uriB == null) {
                return false;
            }
            a(context, bArr, uriB);
            return true;
        }
        if (file == null || !file.exists() || !file.isDirectory()) {
            return false;
        }
        a(new ByteArrayInputStream(bArr), file.getAbsolutePath() + File.separator + str);
        return true;
    }

    public static String a(InputStream inputStream, String str, String str2, String str3) {
        if (str2 == null) {
            str2 = "file" + System.currentTimeMillis();
            if (str3 != null) {
                String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str3);
                if (extensionFromMimeType == null && str3.lastIndexOf("/") >= 0) {
                    extensionFromMimeType = str3.substring(str3.lastIndexOf("/") + 1);
                }
                if (!TextUtils.isEmpty(extensionFromMimeType)) {
                    str2 = str2 + "." + extensionFromMimeType;
                }
            }
        }
        try {
            File file = new File(str, str2);
            if (file.exists()) {
                file.delete();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file.getPath());
            try {
                byte[] bArr = new byte[32768];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (Exception e) {
                Log.e("FileUtil", "saveMedia failed " + e.getMessage(), e);
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            inputStream.close();
            return file.getAbsolutePath();
        } catch (Exception e2) {
            Log.e("FileUtil", "saveMedia failed " + e2.getMessage(), e2);
            return null;
        }
    }

    public static final String a(String str, String str2, String str3) {
        String strSubstring;
        String strDecode;
        int iLastIndexOf;
        int iLastIndexOf2;
        String extensionFromMimeType = null;
        if (str2 != null) {
            strSubstring = k(str2);
            if (strSubstring != null && (iLastIndexOf2 = strSubstring.lastIndexOf(47) + 1) > 0) {
                strSubstring = strSubstring.substring(iLastIndexOf2);
            }
        } else {
            strSubstring = null;
        }
        if (strSubstring == null && (strDecode = Uri.decode(str)) != null) {
            int iIndexOf = strDecode.indexOf(63);
            if (iIndexOf > 0) {
                strDecode = strDecode.substring(0, iIndexOf);
            }
            if (!strDecode.endsWith("/") && (iLastIndexOf = strDecode.lastIndexOf(47) + 1) > 0) {
                strSubstring = strDecode.substring(iLastIndexOf);
            }
        }
        if (strSubstring == null) {
            strSubstring = "downloadfile";
        }
        if (strSubstring.indexOf(46) < 0) {
            if (str3 != null && (extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str3)) != null) {
                extensionFromMimeType = "." + extensionFromMimeType;
            }
            if (extensionFromMimeType == null) {
                if (str3 == null || !str3.toLowerCase(Locale.ROOT).startsWith("text/")) {
                    extensionFromMimeType = ".bin";
                } else {
                    extensionFromMimeType = str3.equalsIgnoreCase("text/html") ? ".html" : ".txt";
                }
            }
        } else {
            extensionFromMimeType = "";
        }
        return strSubstring + extensionFromMimeType;
    }

    public static boolean a(File file, File[] fileArr) throws Throwable {
        ZipOutputStream zipOutputStream = null;
        try {
            try {
                if (!file.exists()) {
                    file.getParentFile().mkdirs();
                    file.createNewFile();
                }
                ZipOutputStream zipOutputStream2 = new ZipOutputStream(new FileOutputStream(file));
                try {
                    for (File file2 : fileArr) {
                        a(zipOutputStream2, file2);
                    }
                    x.a(zipOutputStream2);
                    return true;
                } catch (Exception e) {
                    e = e;
                    zipOutputStream = zipOutputStream2;
                    FLog.e("addFilesToZipFile", e.getMessage());
                    x.a(zipOutputStream);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    zipOutputStream = zipOutputStream2;
                    x.a(zipOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static void a(ZipOutputStream zipOutputStream, File file) {
        try {
            zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[8192];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i > 0) {
                    zipOutputStream.write(bArr, 0, i);
                } else {
                    zipOutputStream.closeEntry();
                    fileInputStream.close();
                    return;
                }
            }
        } catch (Exception e) {
            FLog.e("addFileToZipFile", e.getMessage());
        }
    }
}

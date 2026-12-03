package com.finogeeks.lib.applet.utils;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.g4;
import com.umeng.analytics.pro.bx;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MediaExt.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 {
    private static final String a = Environment.DIRECTORY_PICTURES;

    private static final Uri b(ContentResolver contentResolver, String str, String str2, String str3, String str4, n0 n0Var) {
        File file;
        File file2;
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("mime_type", str2);
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
            contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
            contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
            String str5 = com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) str3) ? str3 : a;
            int i = 1;
            if (Build.VERSION.SDK_INT >= 29) {
                if (str4 != null) {
                    str5 = str5 + g4.n + str4;
                }
                contentValues.put("_display_name", str);
                contentValues.put("relative_path", str5);
                contentValues.put("is_pending", (Integer) 1);
                contentUri = MediaStore.Video.Media.getContentUri("external_primary");
            } else {
                File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(a);
                File file3 = str4 != null ? new File(externalStoragePublicDirectory, str4) : externalStoragePublicDirectory;
                if (!file3.exists() && !file3.mkdirs()) {
                    FLog.e$default("MediaExt", "save: error: can't create Pictures directory", null, 4, null);
                    return null;
                }
                if (FilesKt.getExtension(new File(file3, str)).length() == 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append('.');
                    file = file3;
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, "/", 0, false, 6, (Object) null) + 1;
                    if (str2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String strSubstring = str2.substring(iIndexOf$default);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    sb.append(strSubstring);
                    file2 = new File(file, sb.toString());
                } else {
                    file = file3;
                    file2 = new File(file, str);
                }
                String nameWithoutExtension = FilesKt.getNameWithoutExtension(file2);
                String extension = FilesKt.getExtension(file2);
                String absolutePath = file2.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "videoFile.absolutePath");
                Uri uriB = b(contentResolver, absolutePath);
                while (uriB != null) {
                    File file4 = new File(file, nameWithoutExtension + g4.k + i + ")." + extension);
                    String absolutePath2 = file4.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "videoFile.absolutePath");
                    i++;
                    uriB = b(contentResolver, absolutePath2);
                    file2 = file4;
                }
                contentValues.put("_display_name", file2.getName());
                String absolutePath3 = file2.getAbsolutePath();
                FLog.v$default("MediaExt", "save file: " + absolutePath3, null, 4, null);
                contentValues.put("_data", absolutePath3);
                if (n0Var != null) {
                    n0Var.a(file2);
                }
                contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            }
            return contentResolver.insert(contentUri, contentValues);
        } catch (Throwable th) {
            th.printStackTrace();
            FLog.e$default("MediaExt", "insertMediaVideo error:" + th, null, 4, null);
            return null;
        }
    }

    private static final String c(File file) {
        String strReplace$default;
        String strA = a(file);
        if (Intrinsics.areEqual(strA, ".mp4")) {
            return "video/mp4";
        }
        StringBuilder sb = new StringBuilder("mp4/");
        if (strA == null || (strReplace$default = StringsKt.replace$default(strA, ".", "", false, 4, (Object) null)) == null) {
            strReplace$default = "mp4";
        }
        sb.append(strReplace$default);
        return sb.toString();
    }

    public static final Uri a(File copyToAlbum, Context context, e1 e1Var, String str, String str2, String str3) {
        String strB;
        Intrinsics.checkParameterIsNotNull(copyToAlbum, "$this$copyToAlbum");
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (!copyToAlbum.canRead() || !copyToAlbum.exists()) {
            FLog.w$default("MediaExt", "check: read file error: " + copyToAlbum, null, 4, null);
            return null;
        }
        if (e1Var == null) {
            e1Var = e1.IMAGE;
        }
        e1 e1Var2 = e1Var;
        int i = c0.a[e1Var2.ordinal()];
        if (i == 1) {
            strB = b(copyToAlbum);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            strB = c(copyToAlbum);
        }
        String str4 = strB;
        FileInputStream fileInputStream = new FileInputStream(copyToAlbum);
        if (str == null) {
            try {
                str = copyToAlbum.getName();
                Intrinsics.checkExpressionValueIsNotNull(str, "this.name");
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        }
        Uri uriA = a(fileInputStream, context, e1Var2, str4, str, str2, str3);
        CloseableKt.closeFinally(fileInputStream, null);
        return uriA;
    }

    public static final Uri a(InputStream writeToAlbum, Context context, e1 type, String mimeType, String fileName, String str, String str2) {
        Uri uriA;
        Intrinsics.checkParameterIsNotNull(writeToAlbum, "$this$writeToAlbum");
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(mimeType, "mimeType");
        Intrinsics.checkParameterIsNotNull(fileName, "fileName");
        ContentResolver resolver = context.getContentResolver();
        n0 n0Var = new n0(null, 1, null);
        int i = c0.b[type.ordinal()];
        if (i == 1) {
            Intrinsics.checkExpressionValueIsNotNull(resolver, "resolver");
            uriA = a(resolver, fileName, mimeType, str, str2, n0Var);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            Intrinsics.checkExpressionValueIsNotNull(resolver, "resolver");
            uriA = b(resolver, fileName, mimeType, str, str2, n0Var);
        }
        if (uriA == null) {
            FLog.w$default("MediaExt", "insert: error: uri == null", null, 4, null);
            return null;
        }
        OutputStream outputStreamA = a(uriA, resolver);
        if (outputStreamA == null) {
            return null;
        }
        try {
            try {
                ByteStreamsKt.copyTo$default(writeToAlbum, outputStreamA, 0, 2, null);
                a(uriA, context, type, resolver, n0Var.a());
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(writeToAlbum, null);
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(outputStreamA, null);
                return uriA;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(outputStreamA, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(writeToAlbum, th3);
                throw th4;
            }
        }
    }

    public static /* synthetic */ Uri a(Bitmap bitmap, Context context, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        return a(bitmap, context, str, str2, str3, (i2 & 16) != 0 ? 75 : i);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0045  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5 A[Catch: all -> 0x00ca, TryCatch #0 {all -> 0x00ca, blocks: (B:21:0x0078, B:43:0x00b5, B:44:0x00b8, B:30:0x0091, B:32:0x0097, B:33:0x009a, B:41:0x00b0, B:36:0x00a1, B:38:0x00a7, B:39:0x00aa), top: B:54:0x0078 }] */
    public static final Uri a(Bitmap saveToAlbum, Context context, String fileName, String str, String str2, int i) {
        String str3;
        Bitmap.CompressFormat compressFormat;
        Intrinsics.checkParameterIsNotNull(saveToAlbum, "$this$saveToAlbum");
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(fileName, "fileName");
        if (StringsKt.endsWith(fileName, ".png", true)) {
            str3 = "png";
        } else if (StringsKt.endsWith(fileName, ".jpg", true)) {
            str3 = "jpg";
        } else if (StringsKt.endsWith(fileName, ".jpeg", true)) {
            str3 = "jpeg";
        } else if (StringsKt.endsWith(fileName, ".webp", true)) {
            str3 = "webp";
        } else {
            str3 = "png";
        }
        ContentResolver resolver = context.getContentResolver();
        n0 n0Var = new n0(null, 1, null);
        Intrinsics.checkExpressionValueIsNotNull(resolver, "resolver");
        Uri uriA = a(resolver, fileName, "image/".concat(str3), str, str2, n0Var);
        if (uriA == null) {
            FLog.w$default("MediaExt", "insert: error: uri == null", null, 4, null);
            return null;
        }
        OutputStream outputStreamA = a(uriA, resolver);
        if (outputStreamA == null) {
            return null;
        }
        try {
            int iHashCode = str3.hashCode();
            if (iHashCode != 105441) {
                if (iHashCode == 111145) {
                    if (str3.equals("png")) {
                        compressFormat = Bitmap.CompressFormat.PNG;
                    } else {
                        compressFormat = Bitmap.CompressFormat.PNG;
                    }
                } else {
                    if (iHashCode != 3268712) {
                        if (iHashCode == 3645340 && str3.equals("webp")) {
                            compressFormat = Bitmap.CompressFormat.WEBP;
                        }
                    } else if (str3.equals("jpeg")) {
                        compressFormat = Bitmap.CompressFormat.JPEG;
                    }
                    compressFormat = Bitmap.CompressFormat.PNG;
                }
            } else if (str3.equals("jpg")) {
                compressFormat = Bitmap.CompressFormat.JPEG;
            } else {
                compressFormat = Bitmap.CompressFormat.PNG;
            }
            saveToAlbum.compress(compressFormat, i, outputStreamA);
            a(uriA, context, e1.IMAGE, resolver, n0Var.a());
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(outputStreamA, null);
            return uriA;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(outputStreamA, th);
                throw th2;
            }
        }
    }

    private static final String b(File file) {
        String strReplace$default;
        String strA = a(file);
        if (Intrinsics.areEqual(strA, ".png")) {
            return "image/png";
        }
        if (Intrinsics.areEqual(strA, ".jpg") || Intrinsics.areEqual(strA, ".jpeg")) {
            return "image/jpeg";
        }
        if (Intrinsics.areEqual(strA, ".webp")) {
            return "image/webp";
        }
        if (Intrinsics.areEqual(strA, ".gif")) {
            return "image/gif";
        }
        String strE = s.e(file.getAbsolutePath());
        if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) strE)) {
            return strE;
        }
        StringBuilder sb = new StringBuilder("image/");
        if (strA == null || (strReplace$default = StringsKt.replace$default(strA, ".", "", false, 4, (Object) null)) == null) {
            strReplace$default = "png";
        }
        sb.append(strReplace$default);
        return sb.toString();
    }

    private static final Uri b(ContentResolver contentResolver, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return null;
        }
        File file = new File(str);
        if (file.canRead() && file.exists()) {
            FLog.v$default("MediaExt", "query: path: " + str + " exists", null, 4, null);
            return Uri.fromFile(file);
        }
        Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        Cursor cursorQuery = contentResolver.query(uri, new String[]{bx.d, "_data"}, "_data == ?", new String[]{str}, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToNext()) {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(uri, cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(bx.d)));
                    Intrinsics.checkExpressionValueIsNotNull(uriWithAppendedId, "ContentUris.withAppendedId(collection, id)");
                    FLog.v$default("MediaExt", "query: path: " + str + " exists uri: " + uriWithAppendedId, null, 4, null);
                    CloseableKt.closeFinally(cursorQuery, null);
                    return uriWithAppendedId;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        }
        return null;
    }

    private static final Uri a(ContentResolver contentResolver, String str, String str2, String str3, String str4, n0 n0Var) {
        File file;
        File file2;
        Uri contentUri;
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("mime_type", str2);
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
            contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
            contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
            String str5 = com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) str3) ? str3 : a;
            int i = 1;
            if (Build.VERSION.SDK_INT >= 29) {
                if (str4 != null) {
                    str5 = str5 + g4.n + str4;
                }
                contentValues.put("_display_name", str);
                contentValues.put("relative_path", str5);
                contentValues.put("is_pending", (Integer) 1);
                contentUri = MediaStore.Images.Media.getContentUri("external_primary");
            } else {
                File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(a);
                File file3 = str4 != null ? new File(externalStoragePublicDirectory, str4) : externalStoragePublicDirectory;
                if (!file3.exists() && !file3.mkdirs()) {
                    FLog.e$default("MediaExt", "save: error: can't create Pictures directory", null, 4, null);
                    return null;
                }
                if (FilesKt.getExtension(new File(file3, str)).length() == 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append('.');
                    file = file3;
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, "/", 0, false, 6, (Object) null) + 1;
                    if (str2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    String strSubstring = str2.substring(iIndexOf$default);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                    sb.append(strSubstring);
                    file2 = new File(file, sb.toString());
                } else {
                    file = file3;
                    file2 = new File(file, str);
                }
                String nameWithoutExtension = FilesKt.getNameWithoutExtension(file2);
                String extension = FilesKt.getExtension(file2);
                String absolutePath = file2.getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "imageFile.absolutePath");
                Uri uriA = a(contentResolver, absolutePath);
                while (uriA != null) {
                    File file4 = new File(file, nameWithoutExtension + g4.k + i + ")." + extension);
                    String absolutePath2 = file4.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "imageFile.absolutePath");
                    i++;
                    uriA = a(contentResolver, absolutePath2);
                    file2 = file4;
                }
                contentValues.put("_display_name", file2.getName());
                String absolutePath3 = file2.getAbsolutePath();
                FLog.v$default("MediaExt", "save file: " + absolutePath3, null, 4, null);
                contentValues.put("_data", absolutePath3);
                if (n0Var != null) {
                    n0Var.a(file2);
                }
                contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            }
            return contentResolver.insert(contentUri, contentValues);
        } catch (Throwable th) {
            th.printStackTrace();
            FLog.e$default("MediaExt", "insertMediaImage error:" + th, null, 4, null);
            return null;
        }
    }

    private static final void a(Uri uri, Context context, e1 e1Var, ContentResolver contentResolver, File file) {
        ContentValues contentValues = new ContentValues();
        if (Build.VERSION.SDK_INT < 29) {
            if (file != null) {
                int i = c0.c[e1Var.ordinal()];
                if (i != 1 && i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                contentValues.put("_size", Long.valueOf(file.length()));
            }
            contentResolver.update(uri, contentValues, null, null);
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri));
            return;
        }
        int i2 = c0.d[e1Var.ordinal()];
        if (i2 != 1 && i2 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        contentValues.put("is_pending", (Integer) 0);
        contentResolver.update(uri, contentValues, null, null);
    }

    private static final String a(File file) {
        String name = file.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "this.name");
        if (name != null) {
            String lowerCase = name.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) lowerCase, '.', 0, false, 6, (Object) null);
            if (iLastIndexOf$default < 0) {
                return null;
            }
            if (lowerCase == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring = lowerCase.substring(iLastIndexOf$default);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
            return strSubstring;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    private static final Uri a(ContentResolver contentResolver, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return null;
        }
        File file = new File(str);
        if (file.canRead() && file.exists()) {
            FLog.v$default("MediaExt", "query: path: " + str + " exists", null, 4, null);
            return Uri.fromFile(file);
        }
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Cursor cursorQuery = contentResolver.query(uri, new String[]{bx.d, "_data"}, "_data == ?", new String[]{str}, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToNext()) {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(uri, cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(bx.d)));
                    Intrinsics.checkExpressionValueIsNotNull(uriWithAppendedId, "ContentUris.withAppendedId(collection, id)");
                    FLog.v$default("MediaExt", "query: path: " + str + " exists uri: " + uriWithAppendedId, null, 4, null);
                    CloseableKt.closeFinally(cursorQuery, null);
                    return uriWithAppendedId;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        }
        return null;
    }

    private static final OutputStream a(Uri uri, ContentResolver contentResolver) {
        try {
            return contentResolver.openOutputStream(uri);
        } catch (FileNotFoundException e) {
            FLog.e$default("MediaExt", "save: open stream error: " + e, null, 4, null);
            return null;
        }
    }
}

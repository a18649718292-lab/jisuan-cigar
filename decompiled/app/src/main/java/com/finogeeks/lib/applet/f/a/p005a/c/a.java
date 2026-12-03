package com.finogeeks.lib.applet.f.a.p005a.c;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.models.album.entity.Photo;
import com.finogeeks.lib.applet.modules.ext.s;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EasyPhotosResultUtil.kt */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    static {
        new a();
    }

    private a() {
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:15:0x0029 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a A[Catch: Exception -> 0x007a, TryCatch #0 {Exception -> 0x007a, blocks: (B:17:0x002c, B:21:0x0042, B:23:0x004a, B:25:0x0054, B:27:0x0064, B:28:0x006c), top: B:50:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: Exception -> 0x007a, TryCatch #0 {Exception -> 0x007a, blocks: (B:17:0x002c, B:21:0x0042, B:23:0x004a, B:25:0x0054, B:27:0x0064, B:28:0x006c), top: B:50:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x0139  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00c6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x00d5, please report this as an issue */
    @JvmStatic
    public static final Photo a(Intent intent) {
        String stringExtra;
        String stringExtra2;
        File file;
        int iIntValue;
        String str;
        int i;
        boolean z;
        SimpleDateFormat simpleDateFormat;
        String name;
        int iLastIndexOf$default;
        String strSubstring;
        String str2;
        File file2;
        String strExtractMetadata;
        String strExtractMetadata2;
        Integer numValueOf;
        if (intent != null) {
            stringExtra = intent.getStringExtra("extraResultCaptureVideoPath");
            stringExtra2 = intent.getStringExtra("extraResultCaptureImagePath");
            if (stringExtra != null && stringExtra.length() > 0) {
            }
            if (stringExtra2 != null) {
                file = new File(stringExtra2);
            } else {
                file = null;
            }
            if (file == null) {
                return null;
            }
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(12);
                if (strExtractMetadata != null) {
                    strExtractMetadata = "";
                }
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
                if (strExtractMetadata2 != null) {
                    numValueOf = Integer.valueOf(Integer.parseInt(strExtractMetadata2));
                } else {
                    numValueOf = null;
                }
                int iIntValue2 = s.a(numValueOf).intValue();
                String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                iIntValue = s.a(strExtractMetadata3 != null ? Integer.valueOf(Integer.parseInt(strExtractMetadata3)) : null).intValue();
                str = strExtractMetadata;
                i = iIntValue2;
                z = true;
            } catch (Exception e) {
                e.printStackTrace();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                String str3 = options.outMimeType;
                String str4 = str3 != null ? str3 : "";
                int i2 = options.outWidth;
                iIntValue = options.outHeight;
                str = str4;
                i = i2;
                z = false;
            }
            simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HH_mm_ss", Locale.getDefault());
            name = file.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "tempFile.name");
            iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) name, ".", 0, false, 6, (Object) null);
            if (name != null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = name.substring(iLastIndexOf$default);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
            if (z) {
                str2 = "VIDEO_%s" + strSubstring;
            } else {
                str2 = "IMG_%s" + strSubstring;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str5 = String.format(str2, Arrays.copyOf(new Object[]{simpleDateFormat.format(new Date())}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str5, "java.lang.String.format(format, *args)");
            file2 = new File(file.getParentFile(), str5);
            if (!file2.exists() && file.renameTo(file2)) {
                file = file2;
            }
            return new Photo(file.getName(), file.getAbsolutePath(), file.lastModified() / ((long) 1000), i, iIntValue, file.length(), com.finogeeks.lib.applet.f.a.p005a.c.b.a.a(file.getAbsolutePath()), str);
        }
        stringExtra = null;
        stringExtra2 = stringExtra;
        if (stringExtra2 != null) {
            file = new File(stringExtra2);
        } else {
            file = null;
        }
        if (file == null) {
            return null;
        }
        MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
        mediaMetadataRetriever2.setDataSource(file.getAbsolutePath());
        strExtractMetadata = mediaMetadataRetriever2.extractMetadata(12);
        if (strExtractMetadata != null) {
            strExtractMetadata = "";
        }
        strExtractMetadata2 = mediaMetadataRetriever2.extractMetadata(18);
        if (strExtractMetadata2 != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(strExtractMetadata2));
        } else {
            numValueOf = null;
        }
        int iIntValue3 = s.a(numValueOf).intValue();
        String strExtractMetadata4 = mediaMetadataRetriever2.extractMetadata(19);
        iIntValue = s.a(strExtractMetadata4 != null ? Integer.valueOf(Integer.parseInt(strExtractMetadata4)) : null).intValue();
        str = strExtractMetadata;
        i = iIntValue3;
        z = true;
        simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HH_mm_ss", Locale.getDefault());
        name = file.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "tempFile.name");
        iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) name, ".", 0, false, 6, (Object) null);
        if (name != null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        strSubstring = name.substring(iLastIndexOf$default);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
        if (z) {
            str2 = "VIDEO_%s" + strSubstring;
        } else {
            str2 = "IMG_%s" + strSubstring;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str6 = String.format(str2, Arrays.copyOf(new Object[]{simpleDateFormat.format(new Date())}, 1));
        Intrinsics.checkExpressionValueIsNotNull(str6, "java.lang.String.format(format, *args)");
        file2 = new File(file.getParentFile(), str6);
        if (!file2.exists()) {
            file = file2;
        }
        return new Photo(file.getName(), file.getAbsolutePath(), file.lastModified() / ((long) 1000), i, iIntValue, file.length(), com.finogeeks.lib.applet.f.a.p005a.c.b.a.a(file.getAbsolutePath()), str);
    }
}

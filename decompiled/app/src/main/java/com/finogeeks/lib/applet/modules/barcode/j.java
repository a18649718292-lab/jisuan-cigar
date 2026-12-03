package com.finogeeks.lib.applet.modules.barcode;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.f1;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.LuminanceSource;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.common.GlobalHistogramBinarizer;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.multi.GenericMultipleBarcodeReader;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: ImageDecoderThread.java */
/* JADX INFO: loaded from: classes.dex */
public class j {
    private final Context a;
    private HandlerThread b;
    private Handler c;
    private final Uri d;
    private e e;
    private final Handler f;
    private final Handler.Callback g = new a();

    /* JADX INFO: compiled from: ImageDecoderThread.java */
    class a implements Handler.Callback {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.barcode.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ImageDecoderThread.java */
        class RunnableC0152a implements Runnable {
            RunnableC0152a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j.this.b();
            }
        }

        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) throws Throwable {
            if (message.what != 1001) {
                return true;
            }
            j.this.a((Uri) message.obj);
            f1.a().post(new RunnableC0152a());
            return true;
        }
    }

    public j(Context context, Uri uri, e eVar, Handler handler) {
        s.a();
        this.a = context;
        this.d = uri;
        this.e = eVar;
        this.f = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        s.a();
        this.c.removeCallbacksAndMessages(null);
        this.b.quit();
    }

    public void a() {
        s.a();
        HandlerThread handlerThread = new HandlerThread("ImageDecoderThread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.b.getLooper(), this.g);
        this.c = handler;
        handler.obtainMessage(1001, this.d).sendToTarget();
    }

    private Bitmap b(Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.a.getContentResolver().openFileDescriptor(uri, "r");
            FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
            options.inSampleSize = a(options);
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options);
            try {
                parcelFileDescriptorOpenFileDescriptor.close();
            } catch (IOException unused) {
            }
            return bitmapDecodeFileDescriptor;
        } catch (FileNotFoundException e) {
            FLog.e("ImageDecoderThread", "decodeFile error, file not found:" + e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Uri uri) throws Throwable {
        Bitmap bitmapB = b(uri);
        if (bitmapB == null) {
            FLog.e("ImageDecoderThread", "decode error, bitmap is null，imageUri:" + uri.toString());
            Handler handler = this.f;
            if (handler != null) {
                Message.obtain(handler, 1003).sendToTarget();
                return;
            }
            return;
        }
        int width = bitmapB.getWidth();
        int height = bitmapB.getHeight();
        int[] iArr = new int[width * height];
        bitmapB.getPixels(iArr, 0, width, 0, 0, width, height);
        RGBLuminanceSource rGBLuminanceSource = new RGBLuminanceSource(width, height, iArr);
        Result resultA = this.e.a(rGBLuminanceSource);
        if (resultA == null) {
            e eVar = this.e;
            if (eVar instanceof l) {
                resultA = eVar.a(rGBLuminanceSource);
            }
        }
        if (resultA == null) {
            EnumMap enumMap = new EnumMap(DecodeHintType.class);
            enumMap.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
            Result resultA2 = a(this.e, bitmapB, enumMap);
            StringBuilder sb = new StringBuilder("decode rotated attempt result=");
            sb.append(resultA2 != null);
            FLog.d("ImageDecoderThread", sb.toString());
            if (resultA2 == null) {
                resultA2 = a(this.e, rGBLuminanceSource, enumMap);
                StringBuilder sb2 = new StringBuilder("decode cropped regions attempt result=");
                sb2.append(resultA2 != null);
                FLog.d("ImageDecoderThread", sb2.toString());
            }
            if (resultA2 == null) {
                resultA2 = b(this.e, bitmapB, enumMap);
                StringBuilder sb3 = new StringBuilder("decode scaled attempt result=");
                sb3.append(resultA2 != null);
                FLog.d("ImageDecoderThread", sb3.toString());
            }
            if (resultA2 == null) {
                resultA2 = a(this.e, new BinaryBitmap(new HybridBinarizer(rGBLuminanceSource)));
                if (resultA2 == null) {
                    resultA2 = a(this.e, new BinaryBitmap(new GlobalHistogramBinarizer(rGBLuminanceSource)));
                }
                StringBuilder sb4 = new StringBuilder("decode multiple attempt result=");
                sb4.append(resultA2 != null);
                FLog.d("ImageDecoderThread", sb4.toString());
            }
            if (resultA2 == null) {
                resultA = a(this.e, uri, enumMap);
                StringBuilder sb5 = new StringBuilder("decode original resolution attempt result=");
                sb5.append(resultA != null);
                FLog.d("ImageDecoderThread", sb5.toString());
            } else {
                resultA = resultA2;
            }
        }
        if (resultA != null) {
            Handler handler2 = this.f;
            if (handler2 != null) {
                Message messageObtain = Message.obtain(handler2, 1004, resultA);
                messageObtain.setData(new Bundle());
                messageObtain.sendToTarget();
                return;
            }
            return;
        }
        FLog.e("ImageDecoderThread", "decode failed, all strategies exhausted, uri=" + uri);
        Handler handler3 = this.f;
        if (handler3 != null) {
            Message.obtain(handler3, 1003).sendToTarget();
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0102 A[PHI: r7
  0x0102: PHI (r7v5 android.graphics.Bitmap) = (r7v2 android.graphics.Bitmap), (r7v3 android.graphics.Bitmap), (r7v10 android.graphics.Bitmap) binds: [B:50:0x0100, B:42:0x00d7, B:19:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    private Result b(e eVar, Bitmap bitmap, Map<DecodeHintType, Object> map) throws Throwable {
        Bitmap bitmapCreateScaledBitmap;
        Bitmap bitmap2 = null;
        if (bitmap == null) {
            return null;
        }
        float[] fArr = {1.5f, 0.5f, 0.25f};
        int i = 0;
        for (int i2 = 3; i < i2; i2 = 3) {
            float f = fArr[i];
            try {
                int iRound = Math.round(bitmap.getWidth() * f);
                int iRound2 = Math.round(bitmap.getHeight() * f);
                if (iRound > 0 && iRound2 > 0) {
                    bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iRound, iRound2, true);
                    if (bitmapCreateScaledBitmap == null) {
                        eVar.b().reset();
                        if (bitmapCreateScaledBitmap != null && !bitmapCreateScaledBitmap.isRecycled() && bitmapCreateScaledBitmap != bitmap) {
                            bitmapCreateScaledBitmap.recycle();
                        }
                    } else {
                        try {
                            int width = bitmapCreateScaledBitmap.getWidth();
                            int height = bitmapCreateScaledBitmap.getHeight();
                            int[] iArr = new int[width * height];
                            bitmapCreateScaledBitmap.getPixels(iArr, 0, width, 0, 0, width, height);
                            RGBLuminanceSource rGBLuminanceSource = new RGBLuminanceSource(width, height, iArr);
                            Reader readerB = eVar.b();
                            readerB.reset();
                            try {
                                Result resultDecode = readerB.decode(new BinaryBitmap(new HybridBinarizer(rGBLuminanceSource)), map);
                                FLog.d("ImageDecoderThread", "tryDecodeScaled success at scale=" + f);
                                eVar.b().reset();
                                if (bitmapCreateScaledBitmap != null && !bitmapCreateScaledBitmap.isRecycled() && bitmapCreateScaledBitmap != bitmap) {
                                    bitmapCreateScaledBitmap.recycle();
                                }
                                return resultDecode;
                            } catch (Exception unused) {
                                eVar.b().reset();
                                if (bitmapCreateScaledBitmap != null && !bitmapCreateScaledBitmap.isRecycled() && bitmapCreateScaledBitmap != bitmap) {
                                    bitmapCreateScaledBitmap.recycle();
                                }
                                i++;
                            } catch (OutOfMemoryError unused2) {
                                try {
                                    FLog.w("ImageDecoderThread", "tryDecodeScaled OOM at scale=" + f);
                                    eVar.b().reset();
                                    if (bitmapCreateScaledBitmap != null && !bitmapCreateScaledBitmap.isRecycled() && bitmapCreateScaledBitmap != bitmap) {
                                        bitmapCreateScaledBitmap.recycle();
                                    }
                                    i++;
                                } catch (Throwable th) {
                                    th = th;
                                    bitmap2 = bitmapCreateScaledBitmap;
                                    eVar.b().reset();
                                    if (bitmap2 != null && !bitmap2.isRecycled() && bitmap2 != bitmap) {
                                        bitmap2.recycle();
                                    }
                                    throw th;
                                }
                            }
                        } catch (Exception unused3) {
                        } catch (OutOfMemoryError unused4) {
                        }
                    }
                } else {
                    eVar.b().reset();
                }
            } catch (Exception unused5) {
                bitmapCreateScaledBitmap = null;
            } catch (OutOfMemoryError unused6) {
                bitmapCreateScaledBitmap = null;
            } catch (Throwable th2) {
                th = th2;
                eVar.b().reset();
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                throw th;
            }
            i++;
        }
        return null;
    }

    private int a(BitmapFactory.Options options) {
        int i = options.outHeight;
        int i2 = options.outWidth;
        int i3 = 1;
        while (true) {
            i2 >>= 1;
            if (i2 < 1600 || (i = i >> 1) < 1600) {
                break;
            }
            i3 <<= 1;
        }
        return i3;
    }

    private Result a(e eVar, BinaryBitmap binaryBitmap) {
        try {
            Result[] resultArrDecodeMultiple = new GenericMultipleBarcodeReader(eVar.b()).decodeMultiple(binaryBitmap);
            if (resultArrDecodeMultiple == null || resultArrDecodeMultiple.length <= 0) {
                return null;
            }
            FLog.d("ImageDecoderThread", "tryDecodeMultiple found " + resultArrDecodeMultiple.length + " codes");
            return resultArrDecodeMultiple[0];
        } catch (Exception e) {
            FLog.w("ImageDecoderThread", "tryDecodeMultiple error", e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:98:0x0193 A[EXC_TOP_SPLITTER, PHI: r12
  0x0193: PHI (r12v4 android.os.ParcelFileDescriptor) = (r12v3 android.os.ParcelFileDescriptor), (r12v8 android.os.ParcelFileDescriptor) binds: [B:68:0x0191, B:50:0x0160] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private Result a(e eVar, Uri uri, Map<DecodeHintType, Object> map) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        Bitmap bitmapDecodeFileDescriptor;
        Bitmap bitmap = 0;
        bitmap = 0;
        try {
            try {
                parcelFileDescriptorOpenFileDescriptor = this.a.getContentResolver().openFileDescriptor(uri, "r");
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    eVar.b().reset();
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Exception unused) {
                        }
                    }
                    return null;
                }
                try {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                        FLog.d("ImageDecoderThread", "decodeWithOriginalResolution bounds: " + options.outWidth + "x" + options.outHeight);
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Exception unused2) {
                        }
                        parcelFileDescriptorOpenFileDescriptor = this.a.getContentResolver().openFileDescriptor(uri, "r");
                        if (parcelFileDescriptorOpenFileDescriptor == null) {
                            FLog.e("ImageDecoderThread", "decodeWithOriginalResolution pfd is null after reopen, uri=" + uri);
                            eVar.b().reset();
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                } catch (Exception unused3) {
                                }
                            }
                            return null;
                        }
                        int iMax = Math.max(options.outWidth, options.outHeight);
                        int i = iMax > 4000 ? 1 + (iMax / 4000) : 1;
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i;
                        bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                        try {
                            if (bitmapDecodeFileDescriptor == null) {
                                FLog.e("ImageDecoderThread", "decodeWithOriginalResolution bitmap is null after decode, uri=" + uri);
                                eVar.b().reset();
                                if (bitmapDecodeFileDescriptor != null && !bitmapDecodeFileDescriptor.isRecycled()) {
                                    bitmapDecodeFileDescriptor.recycle();
                                }
                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    try {
                                        parcelFileDescriptorOpenFileDescriptor.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                return null;
                            }
                            int width = bitmapDecodeFileDescriptor.getWidth();
                            int height = bitmapDecodeFileDescriptor.getHeight();
                            FLog.d("ImageDecoderThread", "decodeWithOriginalResolution decoded bitmap=" + width + "x" + height);
                            int[] iArr = new int[width * height];
                            bitmapDecodeFileDescriptor.getPixels(iArr, 0, width, 0, 0, width, height);
                            RGBLuminanceSource rGBLuminanceSource = new RGBLuminanceSource(width, height, iArr);
                            Reader readerB = eVar.b();
                            readerB.reset();
                            Result[] resultArrDecodeMultiple = new GenericMultipleBarcodeReader(readerB).decodeMultiple(new BinaryBitmap(new GlobalHistogramBinarizer(rGBLuminanceSource)), map);
                            if (resultArrDecodeMultiple != null && resultArrDecodeMultiple.length > 0) {
                                FLog.d("ImageDecoderThread", "decodeWithOriginalResolution found " + resultArrDecodeMultiple.length + " codes");
                                Result result = resultArrDecodeMultiple[0];
                                eVar.b().reset();
                                if (bitmapDecodeFileDescriptor != null && !bitmapDecodeFileDescriptor.isRecycled()) {
                                    bitmapDecodeFileDescriptor.recycle();
                                }
                                if (parcelFileDescriptorOpenFileDescriptor != null) {
                                    try {
                                        parcelFileDescriptorOpenFileDescriptor.close();
                                    } catch (Exception unused5) {
                                    }
                                }
                                return result;
                            }
                            eVar.b().reset();
                            if (bitmapDecodeFileDescriptor != null && !bitmapDecodeFileDescriptor.isRecycled()) {
                                bitmapDecodeFileDescriptor.recycle();
                            }
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                try {
                                    parcelFileDescriptorOpenFileDescriptor.close();
                                } catch (Exception unused6) {
                                }
                            }
                            return null;
                        } catch (Exception e) {
                            e = e;
                            FLog.w("ImageDecoderThread", "decodeWithOriginalResolution error, uri=" + uri, e);
                            eVar.b().reset();
                            if (bitmapDecodeFileDescriptor != null && !bitmapDecodeFileDescriptor.isRecycled()) {
                                bitmapDecodeFileDescriptor.recycle();
                            }
                            if (parcelFileDescriptorOpenFileDescriptor != null) {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        eVar.b().reset();
                        if (bitmap != 0 && !bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Exception unused7) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    bitmapDecodeFileDescriptor = null;
                }
            } catch (Throwable th2) {
                th = th2;
                bitmap = "decodeWithOriginalResolution pfd is null after reopen, uri=";
            }
        } catch (Exception e3) {
            e = e3;
            bitmapDecodeFileDescriptor = null;
            parcelFileDescriptorOpenFileDescriptor = null;
        } catch (Throwable th3) {
            th = th3;
            parcelFileDescriptorOpenFileDescriptor = null;
        }
    }

    private Result a(e eVar, Bitmap bitmap, Map<DecodeHintType, Object> map) throws Throwable {
        Bitmap bitmap2;
        Bitmap bitmapA;
        Result result = null;
        if (bitmap == null) {
            return null;
        }
        int[] iArr = {90, 180, 270};
        int i = 0;
        while (i < 3) {
            int i2 = iArr[i];
            try {
                bitmapA = a(bitmap, i2);
                if (bitmapA == null) {
                    eVar.b().reset();
                    if (bitmapA != null && !bitmapA.isRecycled()) {
                        bitmapA.recycle();
                    }
                    i++;
                    result = null;
                } else {
                    try {
                        try {
                            int width = bitmapA.getWidth();
                            int height = bitmapA.getHeight();
                            int[] iArr2 = new int[width * height];
                            bitmapA.getPixels(iArr2, 0, width, 0, 0, width, height);
                            RGBLuminanceSource rGBLuminanceSource = new RGBLuminanceSource(width, height, iArr2);
                            Reader readerB = eVar.b();
                            readerB.reset();
                            try {
                                Result resultDecode = readerB.decode(new BinaryBitmap(new GlobalHistogramBinarizer(rGBLuminanceSource)), map);
                                FLog.d("ImageDecoderThread", "tryDecodeRotated success at " + i2 + "°");
                                eVar.b().reset();
                                if (bitmapA != null && !bitmapA.isRecycled()) {
                                    bitmapA.recycle();
                                }
                                return resultDecode;
                            } catch (Exception e) {
                                e = e;
                                FLog.w("ImageDecoderThread", "tryDecodeRotated error at " + i2 + "°", e);
                                eVar.b().reset();
                                if (bitmapA != null && !bitmapA.isRecycled()) {
                                    bitmapA.recycle();
                                }
                                i++;
                                result = null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            bitmap2 = bitmapA;
                            eVar.b().reset();
                            if (bitmap2 != null && !bitmap2.isRecycled()) {
                                bitmap2.recycle();
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                bitmapA = null;
            } catch (Throwable th2) {
                th = th2;
                bitmap2 = null;
            }
        }
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00db A[Catch: all -> 0x0121, Exception -> 0x012a, TRY_ENTER, TRY_LEAVE, TryCatch #10 {Exception -> 0x012a, all -> 0x0121, blocks: (B:36:0x00cc, B:39:0x00db), top: B:85:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0137  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00db, please report this as an issue */
    private Result a(e eVar, RGBLuminanceSource rGBLuminanceSource, Map<DecodeHintType, Object> map) {
        int i;
        int i2;
        LuminanceSource luminanceSourceCrop;
        RGBLuminanceSource rGBLuminanceSource2 = rGBLuminanceSource;
        int width = rGBLuminanceSource.getWidth();
        int height = rGBLuminanceSource.getHeight();
        int i3 = width / 3;
        int i4 = height / 3;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i6 >= 3) {
                return null;
            }
            int i7 = 0;
            for (int i8 = 3; i7 < i8; i8 = 3) {
                int i9 = i7 * i3;
                int i10 = i6 * i4;
                int i11 = i7 == 2 ? width - i9 : i3;
                int i12 = i6 == 2 ? height - i10 : i4;
                int i13 = i11 / 5;
                int i14 = i12 / 5;
                int iMax = Math.max(i5, i9 - i13);
                int iMax2 = Math.max(i5, i10 - i14);
                int iMin = Math.min(width - iMax, i11 + (i13 * 2));
                int iMin2 = Math.min(height - iMax2, i12 + (i14 * 2));
                if (iMin > 0 && iMin2 > 0) {
                    try {
                        try {
                            LuminanceSource luminanceSourceCrop2 = rGBLuminanceSource2.crop(iMax, iMax2, iMin, iMin2);
                            if (luminanceSourceCrop2 == null) {
                                eVar.b().reset();
                            } else {
                                i = width;
                                try {
                                    Reader readerB = eVar.b();
                                    readerB.reset();
                                    i2 = height;
                                    try {
                                        try {
                                            Result resultDecode = readerB.decode(new BinaryBitmap(new HybridBinarizer(luminanceSourceCrop2)), map);
                                            FLog.d("ImageDecoderThread", "tryDecodeCroppedRegions success at [" + iMax + "," + iMax2 + "," + iMin + "," + iMin2 + "] (Hybrid)");
                                            eVar.b().reset();
                                            return resultDecode;
                                        } catch (Exception unused) {
                                            eVar.b().reset();
                                            try {
                                                luminanceSourceCrop = rGBLuminanceSource2.crop(iMax, iMax2, iMin, iMin2);
                                                if (luminanceSourceCrop == null) {
                                                    eVar.b().reset();
                                                } else {
                                                    Reader readerB2 = eVar.b();
                                                    readerB2.reset();
                                                    Result resultDecode2 = readerB2.decode(new BinaryBitmap(new GlobalHistogramBinarizer(luminanceSourceCrop)), map);
                                                    FLog.d("ImageDecoderThread", "tryDecodeCroppedRegions success at [" + iMax + "," + iMax2 + "," + iMin + "," + iMin2 + "] (Global)");
                                                    eVar.b().reset();
                                                    return resultDecode2;
                                                }
                                            } catch (Exception unused2) {
                                                eVar.b().reset();
                                                try {
                                                    try {
                                                        LuminanceSource luminanceSourceCrop3 = rGBLuminanceSource2.crop(iMax, iMax2, iMin, iMin2);
                                                        if (luminanceSourceCrop3 != null) {
                                                            Reader readerB3 = eVar.b();
                                                            readerB3.reset();
                                                            Result[] resultArrDecodeMultiple = new GenericMultipleBarcodeReader(readerB3).decodeMultiple(new BinaryBitmap(new HybridBinarizer(luminanceSourceCrop3)), map);
                                                            if (resultArrDecodeMultiple != null && resultArrDecodeMultiple.length > 0) {
                                                                FLog.d("ImageDecoderThread", "tryDecodeCroppedRegions multi-code success at [" + iMax + "," + iMax2 + "," + iMin + "," + iMin2 + "]");
                                                                try {
                                                                    Result result = resultArrDecodeMultiple[0];
                                                                    eVar.b().reset();
                                                                    return result;
                                                                } catch (Exception unused3) {
                                                                    eVar.b().reset();
                                                                    i7++;
                                                                    width = i;
                                                                    height = i2;
                                                                    i3 = i3;
                                                                    i5 = 0;
                                                                }
                                                            }
                                                        }
                                                    } catch (Exception unused4) {
                                                    }
                                                    eVar.b().reset();
                                                } catch (Throwable th) {
                                                    eVar.b().reset();
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                eVar.b().reset();
                                                throw th2;
                                            }
                                            i7++;
                                            width = i;
                                            height = i2;
                                            i3 = i3;
                                            i5 = 0;
                                        }
                                    } catch (Exception unused5) {
                                        eVar.b().reset();
                                        luminanceSourceCrop = rGBLuminanceSource2.crop(iMax, iMax2, iMin, iMin2);
                                        if (luminanceSourceCrop == null) {
                                            eVar.b().reset();
                                        } else {
                                            Reader readerB4 = eVar.b();
                                            readerB4.reset();
                                            Result resultDecode3 = readerB4.decode(new BinaryBitmap(new GlobalHistogramBinarizer(luminanceSourceCrop)), map);
                                            FLog.d("ImageDecoderThread", "tryDecodeCroppedRegions success at [" + iMax + "," + iMax2 + "," + iMin + "," + iMin2 + "] (Global)");
                                            eVar.b().reset();
                                            return resultDecode3;
                                        }
                                        i7++;
                                        width = i;
                                        height = i2;
                                        i3 = i3;
                                        i5 = 0;
                                    }
                                } catch (Exception unused6) {
                                    i2 = height;
                                    eVar.b().reset();
                                    luminanceSourceCrop = rGBLuminanceSource2.crop(iMax, iMax2, iMin, iMin2);
                                    if (luminanceSourceCrop == null) {
                                        eVar.b().reset();
                                    } else {
                                        Reader readerB5 = eVar.b();
                                        readerB5.reset();
                                        Result resultDecode4 = readerB5.decode(new BinaryBitmap(new GlobalHistogramBinarizer(luminanceSourceCrop)), map);
                                        FLog.d("ImageDecoderThread", "tryDecodeCroppedRegions success at [" + iMax + "," + iMax2 + "," + iMin + "," + iMin2 + "] (Global)");
                                        eVar.b().reset();
                                        return resultDecode4;
                                    }
                                    i7++;
                                    width = i;
                                    height = i2;
                                    i3 = i3;
                                    i5 = 0;
                                }
                            }
                        } catch (Exception unused7) {
                            i = width;
                        }
                    } catch (Throwable th3) {
                        eVar.b().reset();
                        throw th3;
                    }
                }
                i = width;
                i2 = height;
                i3 = i3;
                i7++;
                width = i;
                height = i2;
                i3 = i3;
                i5 = 0;
            }
            i6++;
            height = height;
            i5 = 0;
        }
    }

    private static Bitmap a(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }
}

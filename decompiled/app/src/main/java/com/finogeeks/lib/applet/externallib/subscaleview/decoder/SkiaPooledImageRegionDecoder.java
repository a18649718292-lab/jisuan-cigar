package com.finogeeks.lib.applet.externallib.subscaleview.decoder;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.network.embedded.q2;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class SkiaPooledImageRegionDecoder implements d {
    private static final String i = "SkiaPooledImageRegionDecoder";
    private static boolean j = false;
    private c a;
    private final ReadWriteLock b;
    private final Bitmap.Config c;
    private Context d;
    private Uri e;
    private long f;
    private final Point g;
    private final AtomicBoolean h;

    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (SkiaPooledImageRegionDecoder.this.a != null) {
                SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder = SkiaPooledImageRegionDecoder.this;
                if (!skiaPooledImageRegionDecoder.a(skiaPooledImageRegionDecoder.a.e(), SkiaPooledImageRegionDecoder.this.f)) {
                    return;
                }
                try {
                    if (SkiaPooledImageRegionDecoder.this.a != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        SkiaPooledImageRegionDecoder.this.a("Starting decoder");
                        SkiaPooledImageRegionDecoder.this.e();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        SkiaPooledImageRegionDecoder.this.a("Started decoder, took " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms");
                    }
                } catch (Exception e) {
                    SkiaPooledImageRegionDecoder.this.a("Failed to start decoder: " + e.getMessage());
                }
            }
        }
    }

    class b implements FileFilter {
        b(SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder) {
        }

        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return Pattern.matches("cpu[0-9]+", file.getName());
        }
    }

    private static class c {
        private final Semaphore a;
        private final Map<BitmapRegionDecoder, Boolean> b;

        private c() {
            this.a = new Semaphore(0, true);
            this.b = new ConcurrentHashMap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized int e() {
            return this.b.size();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized boolean c() {
            return this.b.isEmpty();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void d() {
            while (!this.b.isEmpty()) {
                BitmapRegionDecoder bitmapRegionDecoderA = a();
                bitmapRegionDecoderA.recycle();
                this.b.remove(bitmapRegionDecoderA);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public BitmapRegionDecoder a() {
            this.a.acquireUninterruptibly();
            return b();
        }

        private synchronized BitmapRegionDecoder b() {
            for (Map.Entry<BitmapRegionDecoder, Boolean> entry : this.b.entrySet()) {
                if (!entry.getValue().booleanValue()) {
                    entry.setValue(true);
                    return entry.getKey();
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(BitmapRegionDecoder bitmapRegionDecoder) {
            if (b(bitmapRegionDecoder)) {
                this.a.release();
            }
        }

        /* synthetic */ c(a aVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void a(BitmapRegionDecoder bitmapRegionDecoder) {
            this.b.put(bitmapRegionDecoder, false);
            this.a.release();
        }

        private synchronized boolean b(BitmapRegionDecoder bitmapRegionDecoder) {
            for (Map.Entry<BitmapRegionDecoder, Boolean> entry : this.b.entrySet()) {
                if (bitmapRegionDecoder == entry.getKey()) {
                    if (!entry.getValue().booleanValue()) {
                        return false;
                    }
                    entry.setValue(false);
                    return true;
                }
            }
            return false;
        }
    }

    public SkiaPooledImageRegionDecoder() {
        this(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() throws IOException {
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        int identifier;
        String string = this.e.toString();
        long length = Long.MAX_VALUE;
        if (string.startsWith("android.resource://")) {
            String authority = this.e.getAuthority();
            Resources resources = this.d.getPackageName().equals(authority) ? this.d.getResources() : this.d.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = this.e.getPathSegments();
            int size = pathSegments.size();
            if (size == 2 && pathSegments.get(0).equals("drawable")) {
                identifier = resources.getIdentifier(pathSegments.get(1), "drawable", authority);
            } else if (size == 1 && TextUtils.isDigitsOnly(pathSegments.get(0))) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    identifier = 0;
                }
            } else {
                identifier = 0;
            }
            try {
                length = this.d.getResources().openRawResourceFd(identifier).getLength();
            } catch (Exception unused2) {
            }
            bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(this.d.getResources().openRawResource(identifier), false);
        } else if (string.startsWith("file:///android_asset/")) {
            String strSubstring = string.substring(22);
            try {
                length = this.d.getAssets().openFd(strSubstring).getLength();
            } catch (Exception unused3) {
            }
            bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(this.d.getAssets().open(strSubstring, 1), false);
        } else if (string.startsWith("file://")) {
            BitmapRegionDecoder bitmapRegionDecoderNewInstance2 = BitmapRegionDecoder.newInstance(string.substring(7), false);
            try {
                File file = new File(string);
                if (file.exists()) {
                    length = file.length();
                }
            } catch (Exception unused4) {
            }
            bitmapRegionDecoderNewInstance = bitmapRegionDecoderNewInstance2;
        } else {
            InputStream inputStreamOpenInputStream = null;
            try {
                ContentResolver contentResolver = this.d.getContentResolver();
                inputStreamOpenInputStream = contentResolver.openInputStream(this.e);
                BitmapRegionDecoder bitmapRegionDecoderNewInstance3 = BitmapRegionDecoder.newInstance(inputStreamOpenInputStream, false);
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(this.e, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                    }
                } catch (Exception unused5) {
                }
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Exception unused6) {
                    }
                }
                bitmapRegionDecoderNewInstance = bitmapRegionDecoderNewInstance3;
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (Exception unused7) {
                    }
                }
                throw th;
            }
        }
        this.f = length;
        this.g.set(bitmapRegionDecoderNewInstance.getWidth(), bitmapRegionDecoderNewInstance.getHeight());
        this.b.writeLock().lock();
        try {
            c cVar = this.a;
            if (cVar != null) {
                cVar.a(bitmapRegionDecoderNewInstance);
            }
        } finally {
            this.b.writeLock().unlock();
        }
    }

    private boolean f() {
        ActivityManager activityManager = (ActivityManager) this.d.getSystemService(q2.b);
        if (activityManager == null) {
            return true;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.lowMemory;
    }

    private void g() {
        if (!this.h.compareAndSet(false, true) || this.f >= Long.MAX_VALUE) {
            return;
        }
        a("Starting lazy init of additional decoders");
        new a().start();
    }

    public static void setDebug(boolean z) {
        j = z;
    }

    public SkiaPooledImageRegionDecoder(Bitmap.Config config) {
        this.a = new c(null);
        this.b = new ReentrantReadWriteLock(true);
        this.f = Long.MAX_VALUE;
        this.g = new Point(0, 0);
        this.h = new AtomicBoolean(false);
        Bitmap.Config preferredBitmapConfig = com.finogeeks.lib.applet.externallib.subscaleview.c.getPreferredBitmapConfig();
        if (config != null) {
            this.c = config;
        } else if (preferredBitmapConfig != null) {
            this.c = preferredBitmapConfig;
        } else {
            this.c = Bitmap.Config.RGB_565;
        }
    }

    private int c() {
        try {
            return new File("/sys/devices/system/cpu/").listFiles(new b(this)).length;
        } catch (Exception unused) {
            return 1;
        }
    }

    private int d() {
        return Runtime.getRuntime().availableProcessors();
    }

    @Override // com.finogeeks.lib.applet.externallib.subscaleview.decoder.d
    public synchronized void b() {
        this.b.writeLock().lock();
        try {
            c cVar = this.a;
            if (cVar != null) {
                cVar.d();
                this.a = null;
                this.d = null;
                this.e = null;
            }
            this.b.writeLock().unlock();
        } catch (Throwable th) {
            this.b.writeLock().unlock();
            throw th;
        }
    }

    @Override // com.finogeeks.lib.applet.externallib.subscaleview.decoder.d
    public Point a(Context context, Uri uri) throws IOException {
        this.d = context;
        this.e = uri;
        e();
        return this.g;
    }

    @Override // com.finogeeks.lib.applet.externallib.subscaleview.decoder.d
    public Bitmap a(Rect rect, int i2) {
        a("Decode region " + rect + " on thread " + Thread.currentThread().getName());
        if (rect.width() < this.g.x || rect.height() < this.g.y) {
            g();
        }
        this.b.readLock().lock();
        try {
            c cVar = this.a;
            if (cVar != null) {
                BitmapRegionDecoder bitmapRegionDecoderA = cVar.a();
                if (bitmapRegionDecoderA != null) {
                    try {
                        if (!bitmapRegionDecoderA.isRecycled()) {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = i2;
                            options.inPreferredConfig = this.c;
                            Bitmap bitmapDecodeRegion = bitmapRegionDecoderA.decodeRegion(rect, options);
                            if (bitmapDecodeRegion != null) {
                                if (bitmapRegionDecoderA != null) {
                                    this.a.c(bitmapRegionDecoderA);
                                }
                                this.b.readLock().unlock();
                                return bitmapDecodeRegion;
                            }
                            throw new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");
                        }
                    } catch (Throwable th) {
                        if (bitmapRegionDecoderA != null) {
                            this.a.c(bitmapRegionDecoderA);
                        }
                        throw th;
                    }
                }
                if (bitmapRegionDecoderA != null) {
                    this.a.c(bitmapRegionDecoderA);
                }
            }
            throw new IllegalStateException("Cannot decode region after decoder has been recycled");
        } catch (Throwable th2) {
            this.b.readLock().unlock();
            throw th2;
        }
    }

    @Override // com.finogeeks.lib.applet.externallib.subscaleview.decoder.d
    public synchronized boolean a() {
        c cVar;
        cVar = this.a;
        return (cVar == null || cVar.c()) ? false : true;
    }

    protected boolean a(int i2, long j2) {
        if (i2 >= 4) {
            a("No additional decoders allowed, reached hard limit (4)");
            return false;
        }
        long j3 = ((long) i2) * j2;
        if (j3 > 20971520) {
            a("No additional encoders allowed, reached hard memory limit (20Mb)");
            return false;
        }
        if (i2 >= d()) {
            a("No additional encoders allowed, limited by CPU cores (" + d() + ")");
            return false;
        }
        if (f()) {
            a("No additional encoders allowed, memory is low");
            return false;
        }
        a("Additional decoder allowed, current count is " + i2 + ", estimated native memory " + (j3 / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) + "Mb");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (j) {
            Log.d(i, str);
        }
    }
}

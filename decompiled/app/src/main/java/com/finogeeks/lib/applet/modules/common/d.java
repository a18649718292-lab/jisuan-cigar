package com.finogeeks.lib.applet.modules.common;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.WindowManager;
import com.finogeeks.lib.applet.modules.log.FLog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ScreenShotListenManager.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private static Point h;
    private Context a;
    private b b;
    private a c;
    private a d;
    private final Handler e = new Handler(Looper.getMainLooper());
    private static final String[] f = {"_data", "datetaken", "width", "height"};
    private static final String[] g = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap"};
    private static final List<String> i = new ArrayList();

    /* JADX INFO: compiled from: ScreenShotListenManager.java */
    private class a extends ContentObserver {
        private Uri a;

        a(Uri uri, Handler handler) {
            super(handler);
            this.a = uri;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            FLog.i("ScreenShotListenManager", "MediaContentObserver onChange");
            d.this.a(this.a);
        }
    }

    /* JADX INFO: compiled from: ScreenShotListenManager.java */
    public interface b {
        void a(String str);
    }

    private d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("The context must not be null.");
        }
        this.a = context;
        if (h == null) {
            Point pointD = d();
            h = pointD;
            if (pointD != null) {
                FLog.d("ScreenShotListenManager", "Screen Real Size: " + h.x + " * " + h.y);
            }
        }
    }

    private static void c() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            throw new IllegalStateException("Call the method must be in main thread: " + (stackTrace.length >= 4 ? stackTrace[3].toString() : null));
        }
    }

    private Point d() {
        Exception e;
        Point point;
        try {
            point = new Point();
            try {
                ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay().getRealSize(point);
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (Exception e3) {
            e = e3;
            point = null;
        }
        return point;
    }

    public void b() {
        c();
        if (this.c != null) {
            try {
                try {
                    this.a.getApplicationContext().getContentResolver().unregisterContentObserver(this.c);
                    this.c = null;
                } catch (Exception e) {
                    e.printStackTrace();
                    this.c = null;
                }
            } catch (Throwable th) {
                this.c = null;
                throw th;
            }
        }
        if (this.d != null) {
            try {
                try {
                    this.a.getApplicationContext().getContentResolver().unregisterContentObserver(this.d);
                    this.d = null;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    this.d = null;
                }
            } catch (Throwable th2) {
                this.d = null;
                throw th2;
            }
        }
        this.b = null;
    }

    public static d a(Context context) {
        c();
        return new d(context);
    }

    public void a() {
        c();
        System.currentTimeMillis();
        this.c = new a(MediaStore.Images.Media.INTERNAL_CONTENT_URI, this.e);
        this.d = new a(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this.e);
        boolean z = Build.VERSION.SDK_INT >= 29;
        this.a.getApplicationContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.INTERNAL_CONTENT_URI, z, this.c);
        this.a.getApplicationContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z, this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Uri uri) {
        boolean zIsClosed;
        Cursor cursorQuery;
        int i2;
        int i3;
        Cursor cursor = null;
        try {
            String[] strArr = {String.valueOf(System.currentTimeMillis() / 1000)};
            if (Build.VERSION.SDK_INT > 29) {
                FLog.i("ScreenShotListenManager", "query with bundle");
                Bundle bundle = new Bundle();
                bundle.putString("android:query-arg-sql-selection", "date_modified<=?");
                bundle.putStringArray("android:query-arg-sql-selection-args", strArr);
                bundle.putString("android:query-arg-sql-sort-order", "date_modified desc");
                bundle.putInt("android:query-arg-limit", 1);
                cursorQuery = this.a.getContentResolver().query(uri, f, bundle, null);
            } else {
                FLog.i("ScreenShotListenManager", "query with sql statement");
                cursorQuery = this.a.getContentResolver().query(uri, f, "date_modified<=?", strArr, "date_modified desc limit 1");
            }
            cursor = cursorQuery;
            if (cursor == null) {
                FLog.i("ScreenShotListenManager", "cursor is null");
                if (cursor != null) {
                    if (zIsClosed) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (!cursor.moveToFirst()) {
                FLog.i("ScreenShotListenManager", "cursor is empty");
                if (cursor != null) {
                    if (zIsClosed) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            int columnIndex = cursor.getColumnIndex("_data");
            int columnIndex2 = cursor.getColumnIndex("datetaken");
            int columnIndex3 = cursor.getColumnIndex("width");
            int columnIndex4 = cursor.getColumnIndex("height");
            String string = cursor.getString(columnIndex);
            long j = cursor.getLong(columnIndex2);
            if (columnIndex3 >= 0 && columnIndex4 >= 0) {
                i3 = cursor.getInt(columnIndex3);
                i2 = cursor.getInt(columnIndex4);
            } else {
                Point pointB = b(string);
                int i4 = pointB.x;
                i2 = pointB.y;
                i3 = i4;
            }
            b(string, j, i3, i2);
        } catch (Exception e) {
            FLog.e("ScreenShotListenManager", e.getLocalizedMessage());
            e.printStackTrace();
        } finally {
            if (0 != 0 && !cursor.isClosed()) {
                cursor.close();
            }
        }
    }

    private Point b(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        return new Point(options.outWidth, options.outHeight);
    }

    private void b(String str, long j, int i2, int i3) {
        if (a(str, j, i2, i3)) {
            FLog.i("ScreenShotListenManager", "ScreenShot: path = " + str + "; ts = " + j);
            if (this.b == null) {
                FLog.w("ScreenShotListenManager", "mListener is null.");
            }
            if (this.b == null || a(str)) {
                return;
            }
            FLog.i("ScreenShotListenManager", "result: " + str);
            this.b.a(str);
            return;
        }
        FLog.w("ScreenShotListenManager", "Media content changed, but not screenshot: path = " + str + "; ts = " + j);
    }

    private boolean a(String str, long j, int i2, int i3) {
        Point point = h;
        if (point != null && (i2 > point.x || i3 > point.y)) {
            Point point2 = h;
            if (i3 > point2.x || i2 > point2.y) {
                FLog.i("ScreenShotListenManager", "If the picture size exceeds the screen");
                return false;
            }
        }
        if (TextUtils.isEmpty(str)) {
            FLog.i("ScreenShotListenManager", "The path is empty");
            return false;
        }
        String lowerCase = str.toLowerCase();
        for (String str2 : g) {
            if (lowerCase.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(String str) {
        List<String> list = i;
        if (list.contains(str)) {
            return true;
        }
        if (list.size() >= 20) {
            list.subList(0, 5).clear();
        }
        list.add(str);
        return false;
    }

    public void a(b bVar) {
        this.b = bVar;
    }
}

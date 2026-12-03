package com.finogeeks.lib.applet.modules.barcode.u.a.a;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Vibrator;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import java.io.IOException;

/* JADX INFO: compiled from: BeepManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    private final Context a;
    private boolean b = true;
    private boolean c = true;

    /* JADX INFO: compiled from: BeepManager.java */
    class a implements MediaPlayer.OnCompletionListener {
        a(b bVar) {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            mediaPlayer.stop();
            mediaPlayer.reset();
            mediaPlayer.release();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.barcode.u.a.a.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BeepManager.java */
    class C0157b implements MediaPlayer.OnErrorListener {
        C0157b(b bVar) {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            FLog.w("BeepManager", "Failed to beep " + i + ", " + i2);
            mediaPlayer.stop();
            mediaPlayer.reset();
            mediaPlayer.release();
            return true;
        }
    }

    public b(Activity activity) {
        activity.setVolumeControlStream(3);
        this.a = activity.getApplicationContext();
    }

    public void a(boolean z) {
        this.b = z;
    }

    public synchronized void b() {
        Vibrator vibrator;
        if (this.b) {
            a();
        }
        if (this.c && PermissionKt.isPermissionGranted(this.a, "android.permission.VIBRATE") && (vibrator = (Vibrator) this.a.getSystemService("vibrator")) != null) {
            vibrator.vibrate(150L);
        }
    }

    public MediaPlayer a() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
        mediaPlayer.setOnCompletionListener(new a(this));
        mediaPlayer.setOnErrorListener(new C0157b(this));
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.a.getResources().openRawResourceFd(R.raw.beep);
            try {
                mediaPlayer.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                mediaPlayer.setVolume(0.1f, 0.1f);
                mediaPlayer.prepare();
                mediaPlayer.start();
                return mediaPlayer;
            } catch (Throwable th) {
                assetFileDescriptorOpenRawResourceFd.close();
                throw th;
            }
        } catch (IOException e) {
            FLog.w("BeepManager", null, e);
            mediaPlayer.reset();
            mediaPlayer.release();
            return null;
        }
    }
}

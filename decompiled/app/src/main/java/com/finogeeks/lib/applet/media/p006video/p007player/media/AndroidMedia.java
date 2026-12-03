package com.finogeeks.lib.applet.media.p006video.p007player.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.google.android.gms.common.internal.ImagesContract;
import com.umeng.analytics.pro.f;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AndroidMedia.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 E2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0001EB\r\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016JM\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001c2\u0016\u0010\u001d\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001f0\u001e\"\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\rH\u0016J\b\u0010\"\u001a\u00020\rH\u0016J\b\u0010#\u001a\u00020\rH\u0016J\b\u0010$\u001a\u00020\rH\u0016J\b\u0010%\u001a\u00020\u000fH\u0016J\u0018\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\rH\u0016J\u0010\u0010)\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0011H\u0016J \u0010*\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0016J \u0010-\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0016J\u0010\u0010.\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0011H\u0016J\u0010\u0010/\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0011H\u0016J \u00100\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00112\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\rH\u0016J\b\u00103\u001a\u00020\u0014H\u0016J\b\u00104\u001a\u00020\u0014H\u0002J\u0010\u00105\u001a\u00020\u00142\u0006\u00106\u001a\u00020\rH\u0016J\u0012\u00107\u001a\u00020\u00142\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0010\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u000fH\u0016J\u0010\u0010<\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020>H\u0016J\u0012\u0010?\u001a\u00020\u00142\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u0018\u0010B\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020>2\u0006\u0010D\u001a\u00020>H\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/media/AndroidMedia;", "Lcom/finogeeks/lib/applet/media/video/player/media/BaseMedia;", "Landroid/media/MediaPlayer$OnPreparedListener;", "Landroid/media/MediaPlayer$OnCompletionListener;", "Landroid/media/MediaPlayer$OnBufferingUpdateListener;", "Landroid/media/MediaPlayer$OnSeekCompleteListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "Landroid/media/MediaPlayer$OnInfoListener;", "Landroid/media/MediaPlayer$OnVideoSizeChangedListener;", "iMediaCallback", "Lcom/finogeeks/lib/applet/media/video/player/media/IMediaCallback;", "(Lcom/finogeeks/lib/applet/media/video/player/media/IMediaCallback;)V", "authoritativePosition", "", "isSeeking", "", "mediaPlayer", "Landroid/media/MediaPlayer;", "seekTarget", "doPause", "", "doPlay", "doPrepare", f.X, "Landroid/content/Context;", ImagesContract.URL, "", "headers", "", "objects", "", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/Object;)Z", "getCurrentPosition", "getDuration", "getVideoHeight", "getVideowidth", "isPlaying", "onBufferingUpdate", "mp", "percent", "onCompletion", "onError", "what", "extra", "onInfo", "onPrepared", "onSeekComplete", "onVideoSizeChanged", "width", "height", "release", "resetMediaPlayer", "seekTo", "duration", "setDisplay", "surfaceHolder", "Landroid/view/SurfaceHolder;", "setLooping", "isLooping", "setSpeed", "rate", "", "setSurface", "surface", "Landroid/view/Surface;", "setVolume", "leftVol", "rightVol", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class AndroidMedia extends BaseMedia implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnVideoSizeChangedListener {
    public static final String TAG = "AndroidMedia";
    private int authoritativePosition;
    private boolean isSeeking;
    private MediaPlayer mediaPlayer;
    private int seekTarget;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidMedia(IMediaCallback iMediaCallback) {
        super(iMediaCallback);
        Intrinsics.checkParameterIsNotNull(iMediaCallback, "iMediaCallback");
    }

    private final void resetMediaPlayer() {
        setPrepared(false);
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.mediaPlayer = null;
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public void doPause() {
        MediaPlayer mediaPlayer;
        FLog.i$default(TAG, "doPause isPrepared: " + getIsPrepared(), null, 4, null);
        if (getIsPrepared() && (mediaPlayer = this.mediaPlayer) != null) {
            mediaPlayer.pause();
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public void doPlay() {
        MediaPlayer mediaPlayer;
        FLog.i$default(TAG, "doPlay isPrepared: " + getIsPrepared(), null, 4, null);
        if (getIsPrepared() && (mediaPlayer = this.mediaPlayer) != null) {
            mediaPlayer.start();
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public boolean doPrepare(Context context, String url, Map<String, String> headers, Object... objects) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(objects, "objects");
        try {
            resetMediaPlayer();
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.mediaPlayer = mediaPlayer;
            mediaPlayer.setAudioStreamType(3);
            if (StringsKt.startsWith$default(url, "content", false, 2, (Object) null) || StringsKt.startsWith$default(url, "android.resource", false, 2, (Object) null)) {
                MediaPlayer mediaPlayer2 = this.mediaPlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setDataSource(context, Uri.parse(url));
                }
            } else if (StringsKt.startsWith$default(url, "file", false, 2, (Object) null)) {
                Uri uri = Uri.parse(url);
                Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
                String path = uri.getPath();
                if (path == null) {
                    return false;
                }
                MediaPlayer mediaPlayer3 = this.mediaPlayer;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.setDataSource(path);
                }
            } else {
                MediaPlayer mediaPlayer4 = this.mediaPlayer;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.setDataSource(url);
                }
            }
            MediaPlayer mediaPlayer5 = this.mediaPlayer;
            if (mediaPlayer5 != null) {
                mediaPlayer5.setLooping(this.isLoop);
            }
            MediaPlayer mediaPlayer6 = this.mediaPlayer;
            if (mediaPlayer6 != null) {
                mediaPlayer6.setOnPreparedListener(this);
            }
            MediaPlayer mediaPlayer7 = this.mediaPlayer;
            if (mediaPlayer7 != null) {
                mediaPlayer7.setOnCompletionListener(this);
            }
            MediaPlayer mediaPlayer8 = this.mediaPlayer;
            if (mediaPlayer8 != null) {
                mediaPlayer8.setOnBufferingUpdateListener(this);
            }
            MediaPlayer mediaPlayer9 = this.mediaPlayer;
            if (mediaPlayer9 != null) {
                mediaPlayer9.setScreenOnWhilePlaying(true);
            }
            MediaPlayer mediaPlayer10 = this.mediaPlayer;
            if (mediaPlayer10 != null) {
                mediaPlayer10.setOnSeekCompleteListener(this);
            }
            MediaPlayer mediaPlayer11 = this.mediaPlayer;
            if (mediaPlayer11 != null) {
                mediaPlayer11.setOnErrorListener(this);
            }
            MediaPlayer mediaPlayer12 = this.mediaPlayer;
            if (mediaPlayer12 != null) {
                mediaPlayer12.setOnInfoListener(this);
            }
            MediaPlayer mediaPlayer13 = this.mediaPlayer;
            if (mediaPlayer13 != null) {
                mediaPlayer13.setOnVideoSizeChangedListener(this);
            }
            MediaPlayer mediaPlayer14 = this.mediaPlayer;
            if (mediaPlayer14 != null) {
                mediaPlayer14.setSurface(this.innerSurface);
            }
            MediaPlayer mediaPlayer15 = this.mediaPlayer;
            if (mediaPlayer15 != null) {
                mediaPlayer15.prepareAsync();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            MediaPlayer mediaPlayer16 = this.mediaPlayer;
            if (mediaPlayer16 != null) {
                onError(mediaPlayer16, 1, 1);
            }
            return false;
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public int getCurrentPosition() {
        if (!getIsPrepared()) {
            return 0;
        }
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                return mediaPlayer.getCurrentPosition();
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public int getDuration() {
        if (!getIsPrepared()) {
            return 0;
        }
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                return mediaPlayer.getDuration();
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public int getVideoHeight() {
        MediaPlayer mediaPlayer;
        if (getIsPrepared() && (mediaPlayer = this.mediaPlayer) != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public int getVideowidth() {
        MediaPlayer mediaPlayer;
        if (getIsPrepared() && (mediaPlayer = this.mediaPlayer) != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public boolean isPlaying() {
        MediaPlayer mediaPlayer;
        if (getIsPrepared() && (mediaPlayer = this.mediaPlayer) != null) {
            return mediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mp, int percent) {
        Intrinsics.checkParameterIsNotNull(mp, "mp");
        getIMediaCallback().onBufferingUpdate(this, percent / 100.0f);
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        Intrinsics.checkParameterIsNotNull(mp, "mp");
        getIMediaCallback().onCompletion(this);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        Intrinsics.checkParameterIsNotNull(mp, "mp");
        getIMediaCallback().onError(this, what, extra);
        setPrepared(false);
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mp, int what, int extra) {
        Intrinsics.checkParameterIsNotNull(mp, "mp");
        getIMediaCallback().onInfo(this, what, extra);
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        Intrinsics.checkParameterIsNotNull(mp, "mp");
        setPrepared(true);
        getIMediaCallback().onPrepared(this);
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mp) {
        Intrinsics.checkParameterIsNotNull(mp, "mp");
        getIMediaCallback().onSeekComplete(this);
        this.isSeeking = false;
        this.authoritativePosition = this.seekTarget;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mp, int width, int height) {
        Intrinsics.checkParameterIsNotNull(mp, "mp");
        getIMediaCallback().onVideoSizeChanged(this, width, height);
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public void release() {
        setPrepared(false);
        this.innerSurface = null;
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.mediaPlayer = null;
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public void seekTo(int duration) {
        if (getIsPrepared()) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    MediaPlayer mediaPlayer = this.mediaPlayer;
                    if (mediaPlayer != null) {
                        mediaPlayer.seekTo(duration, 3);
                    }
                } else {
                    MediaPlayer mediaPlayer2 = this.mediaPlayer;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.seekTo(duration);
                    }
                }
                this.isSeeking = true;
                this.seekTarget = duration;
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public void setDisplay(SurfaceHolder surfaceHolder) {
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setDisplay(surfaceHolder);
            }
            this.innerSurface = surfaceHolder != null ? surfaceHolder.getSurface() : null;
        } catch (Exception e) {
            e.printStackTrace();
            MediaPlayer mediaPlayer2 = this.mediaPlayer;
            if (mediaPlayer2 != null) {
                onError(mediaPlayer2, 1, 1);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public void setLooping(boolean isLooping) {
        this.isLoop = isLooping;
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(isLooping);
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public boolean setSpeed(float rate) {
        MediaPlayer mediaPlayer;
        if (Build.VERSION.SDK_INT >= 23 && getIsPrepared() && (mediaPlayer = this.mediaPlayer) != null) {
            boolean zIsPlaying = mediaPlayer.isPlaying();
            try {
                mediaPlayer.setPlaybackParams(mediaPlayer.getPlaybackParams().setSpeed(rate));
                if (zIsPlaying) {
                    return true;
                }
                mediaPlayer.pause();
                return true;
            } catch (IllegalArgumentException e) {
                FLog.e(TAG, "Failed to set playback speed: " + rate, e);
            } catch (Exception e2) {
                FLog.e(TAG, "Unexpected error setting playback speed: " + rate, e2);
                return false;
            }
        }
        return false;
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public void setSurface(Surface surface) {
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setSurface(surface);
            }
            this.innerSurface = surface;
        } catch (Exception e) {
            FLog.e(TAG, "setSurface error", e);
            MediaPlayer mediaPlayer2 = this.mediaPlayer;
            if (mediaPlayer2 != null) {
                onError(mediaPlayer2, 1, 1);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl
    public boolean setVolume(float leftVol, float rightVol) {
        MediaPlayer mediaPlayer;
        float f = 0;
        if (leftVol >= f && rightVol >= f) {
            float f2 = 1;
            if (leftVol <= f2 && rightVol <= f2) {
                if (getIsPrepared() && (mediaPlayer = this.mediaPlayer) != null) {
                    mediaPlayer.setVolume(leftVol, rightVol);
                }
                return true;
            }
        }
        return false;
    }
}

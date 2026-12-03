package com.finogeeks.lib.applet.modules.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.Toast;
import android.widget.VideoView;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.huawei.hms.network.embedded.c0;
import java.io.File;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: AbsVideoPlayer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u0000 f*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002fgB\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0016\u0010G\u001a\u00020H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020H0JH\u0002J\u0010\u0010K\u001a\u00020H2\u0006\u0010L\u001a\u00020MH\u0016J\u0010\u00109\u001a\u00020H2\u0006\u0010L\u001a\u00020MH\u0016J\b\u0010N\u001a\u00020HH\u0002J\u0006\u0010O\u001a\u00020HJ\u0006\u0010P\u001a\u00020HJ\b\u0010Q\u001a\u00020HH\u0016J\b\u0010R\u001a\u00020HH\u0016J\u0006\u0010S\u001a\u00020HJ\b\u0010T\u001a\u00020HH\u0016J\b\u0010U\u001a\u00020HH\u0014J\u0006\u0010V\u001a\u00020HJ\u0006\u0010W\u001a\u00020HJ\b\u0010X\u001a\u00020HH\u0016J4\u0010Y\u001a\u00020H2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000,2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010Q\u001a\u00020\r2\b\b\u0002\u0010R\u001a\u00020\rH\u0016J\b\u0010[\u001a\u00020HH\u0002J\b\u0010\\\u001a\u00020HH\u0003J\u0006\u0010]\u001a\u00020HJ\u000e\u0010^\u001a\u00020H2\u0006\u0010_\u001a\u00020`J\u0006\u0010a\u001a\u00020HJ\b\u0010b\u001a\u00020HH\u0002J\u0006\u0010c\u001a\u00020HJ\b\u0010d\u001a\u00020HH\u0002J\b\u0010e\u001a\u00020HH\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u0002X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001a\u0010\u001f\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\"\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR\u001a\u0010%\u001a\u00020&X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010+\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00101\u001a\u0004\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0010\u00107\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00108\u001a\u0004\u0018\u000102X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00104\"\u0004\b:\u00106R\u001a\u0010;\u001a\u00020<X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010A\u001a\u00020BX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010F¨\u0006h"}, d2 = {"Lcom/finogeeks/lib/applet/modules/media/AbsVideoPlayer;", "T", "Landroid/widget/FrameLayout;", com.umeng.analytics.pro.f.X, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "autoPlay", "", "controllerLayout", "getControllerLayout", "()Landroid/widget/FrameLayout;", "setControllerLayout", "(Landroid/widget/FrameLayout;)V", "hidingControllerRunnable", "Ljava/lang/Runnable;", "isPlayingBeforeTracking", "ivBottomPlayPause", "Landroid/widget/ImageView;", "getIvBottomPlayPause", "()Landroid/widget/ImageView;", "setIvBottomPlayPause", "(Landroid/widget/ImageView;)V", "ivCenterPlay", "getIvCenterPlay", "setIvCenterPlay", "ivClose", "getIvClose", "setIvClose", "ivThumbnail", "getIvThumbnail", "setIvThumbnail", "progressBar", "Landroid/widget/ProgressBar;", "getProgressBar", "()Landroid/widget/ProgressBar;", "setProgressBar", "(Landroid/widget/ProgressBar;)V", c0.j, "Lcom/finogeeks/lib/applet/modules/media/VideoSource;", "getSource", "()Lcom/finogeeks/lib/applet/modules/media/VideoSource;", "setSource", "(Lcom/finogeeks/lib/applet/modules/media/VideoSource;)V", "thumbnailFile", "Ljava/io/File;", "getThumbnailFile", "()Ljava/io/File;", "setThumbnailFile", "(Ljava/io/File;)V", "updatingProgressRunnable", "videoFile", "getVideoFile", "setVideoFile", "videoSeekBar", "Lcom/finogeeks/lib/applet/modules/media/VideoSeekBar;", "getVideoSeekBar", "()Lcom/finogeeks/lib/applet/modules/media/VideoSeekBar;", "setVideoSeekBar", "(Lcom/finogeeks/lib/applet/modules/media/VideoSeekBar;)V", "videoView", "Landroid/widget/VideoView;", "getVideoView", "()Landroid/widget/VideoView;", "setVideoView", "(Landroid/widget/VideoView;)V", "checkVideo", "", "isValid", "Lkotlin/Function0;", "downloadVideo", "callback", "Lcom/finogeeks/lib/applet/modules/media/AbsVideoPlayer$VideoPlayerCallback;", "hideController", "hideLoading", "initView", "loadThumbnail", "loadVideo", "onBackPressed", "onClose", "onDetachedFromWindow", "pause", "play", "release", "setVideoSource", "videoSource", "showController", "showControllerForDuration", "showLoading", "start", "path", "", "startOnVideoFileExist", "startUpdatingProgress", "stop", "stopHidingController", "stopUpdatingProgress", "Companion", "VideoPlayerCallback", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class AbsVideoPlayer<T> extends FrameLayout {
    private static final String LOG_TAG = "AbsVideoPlayer";
    private static final int SHOW_CONTROLLER_DURATION = 4000;
    private HashMap _$_findViewCache;
    private boolean autoPlay;
    public FrameLayout controllerLayout;
    private Runnable hidingControllerRunnable;
    private boolean isPlayingBeforeTracking;
    public ImageView ivBottomPlayPause;
    public ImageView ivCenterPlay;
    public ImageView ivClose;
    public ImageView ivThumbnail;
    public ProgressBar progressBar;
    private com.finogeeks.lib.applet.modules.media.c<T> source;
    private File thumbnailFile;
    private Runnable updatingProgressRunnable;
    private File videoFile;
    public VideoSeekBar videoSeekBar;
    public VideoView videoView;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$b */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    public interface b {
        void onFailure();

        void onSuccess(File file);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$c */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class c implements MediaPlayer.OnCompletionListener {
        c() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer mediaPlayer) {
            AbsVideoPlayer.this.loadThumbnail();
            AbsVideoPlayer.this.getIvBottomPlayPause().setImageResource(R.drawable.fin_applet_video_player_ic_play);
            AbsVideoPlayer.this.getIvCenterPlay().setVisibility(0);
            AbsVideoPlayer.this.stopHidingController();
            AbsVideoPlayer.this.stopUpdatingProgress();
            AbsVideoPlayer.this.getVideoSeekBar().setProgress(AbsVideoPlayer.this.getVideoView().getDuration());
            AbsVideoPlayer.this.showController();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$d */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class d implements MediaPlayer.OnInfoListener {
        d() {
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            FLog.d$default(AbsVideoPlayer.LOG_TAG, "onInfo " + mediaPlayer + ", " + i + ", " + i2, null, 4, null);
            if (i != 3) {
                return false;
            }
            AbsVideoPlayer.this.hideLoading();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$e */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class e implements MediaPlayer.OnErrorListener {
        e() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            FLog.d$default(AbsVideoPlayer.LOG_TAG, "onError " + mediaPlayer + ", " + i + ", " + i2, null, 4, null);
            AbsVideoPlayer.this.loadThumbnail();
            AbsVideoPlayer.this.stopHidingController();
            AbsVideoPlayer.this.stopUpdatingProgress();
            AbsVideoPlayer.this.getVideoSeekBar().setProgress(AbsVideoPlayer.this.getVideoView().getDuration());
            return false;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$f */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class f implements MediaPlayer.OnPreparedListener {
        final /* synthetic */ Context c;

        f(Context context) {
            this.c = context;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public final void onPrepared(MediaPlayer mediaPlayer) {
            AbsVideoPlayer.this.hideLoading();
            AbsVideoPlayer.this.getVideoView().setBackgroundColor(ContextCompat.getColor(this.c, android.R.color.transparent));
            AbsVideoPlayer.this.getVideoSeekBar().setProgress(AbsVideoPlayer.this.getVideoView().getCurrentPosition());
            AbsVideoPlayer.this.getVideoSeekBar().setMax(AbsVideoPlayer.this.getVideoView().getDuration());
            AbsVideoPlayer.this.startUpdatingProgress();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$g */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "T", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$g$a */
        /* JADX INFO: compiled from: AbsVideoPlayer.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AbsVideoPlayer.this.play();
            }
        }

        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (AbsVideoPlayer.this.getVideoView().isPlaying()) {
                return;
            }
            AbsVideoPlayer.this.postDelayed(new a(), 100L);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$h */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (AbsVideoPlayer.this.getVideoView().isPlaying()) {
                AbsVideoPlayer.this.pause();
            } else {
                AbsVideoPlayer.this.play();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$i */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    public static final class i implements SeekBar.OnSeekBarChangeListener {
        i() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            Intrinsics.checkParameterIsNotNull(seekBar, "seekBar");
            if (z) {
                AbsVideoPlayer.this.getVideoView().seekTo(i);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            Intrinsics.checkParameterIsNotNull(seekBar, "seekBar");
            AbsVideoPlayer.this.stopHidingController();
            AbsVideoPlayer absVideoPlayer = AbsVideoPlayer.this;
            absVideoPlayer.isPlayingBeforeTracking = absVideoPlayer.getVideoView().isPlaying();
            AbsVideoPlayer.this.getVideoView().pause();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            Intrinsics.checkParameterIsNotNull(seekBar, "seekBar");
            AbsVideoPlayer.this.getVideoView().seekTo(seekBar.getProgress());
            if (AbsVideoPlayer.this.isPlayingBeforeTracking) {
                AbsVideoPlayer.this.getVideoView().start();
            }
            AbsVideoPlayer.this.showControllerForDuration();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$j */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AbsVideoPlayer.this.onClose();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$k */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (AbsVideoPlayer.this.getControllerLayout().getVisibility() == 0) {
                AbsVideoPlayer.this.hideController();
            } else {
                AbsVideoPlayer.this.showControllerForDuration();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$l */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbsVideoPlayer.this.hideController();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$m */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbsVideoPlayer.this.play();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$n */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class n extends Lambda implements Function0<Unit> {
        n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AbsVideoPlayer absVideoPlayer = AbsVideoPlayer.this;
            File videoFile = absVideoPlayer.getVideoFile();
            String absolutePath = videoFile != null ? videoFile.getAbsolutePath() : null;
            if (absolutePath == null) {
                absolutePath = "";
            }
            absVideoPlayer.start(absolutePath);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.media.a$o */
    /* JADX INFO: compiled from: AbsVideoPlayer.kt */
    static final class o implements Runnable {
        o() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (AbsVideoPlayer.this.getVideoView().isPlaying() && AbsVideoPlayer.this.getProgressBar().getVisibility() == 0) {
                AbsVideoPlayer.this.hideLoading();
            }
            AbsVideoPlayer.this.getVideoSeekBar().setProgress(AbsVideoPlayer.this.getVideoView().getCurrentPosition());
            AbsVideoPlayer absVideoPlayer = AbsVideoPlayer.this;
            Runnable runnable = absVideoPlayer.updatingProgressRunnable;
            if (runnable == null) {
                Intrinsics.throwNpe();
            }
            absVideoPlayer.postDelayed(runnable, 20L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsVideoPlayer(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        initView();
    }

    private final void checkVideo(Function0<Unit> isValid) {
        File file = this.videoFile;
        if (file == null || !file.exists()) {
            Toast.makeText(getContext(), R.string.fin_applet_get_video_failed, 0).show();
            return;
        }
        File file2 = this.videoFile;
        if ((file2 != null ? file2.length() : 0L) > 0) {
            isValid.invoke();
        } else {
            Toast.makeText(getContext(), R.string.fin_applet_get_video_failed, 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideController() {
        FrameLayout frameLayout = this.controllerLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerLayout");
        }
        frameLayout.setVisibility(8);
    }

    public static /* synthetic */ void setVideoSource$default(AbsVideoPlayer absVideoPlayer, com.finogeeks.lib.applet.modules.media.c cVar, boolean z, boolean z2, boolean z3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setVideoSource");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        if ((i2 & 8) != 0) {
            z3 = true;
        }
        absVideoPlayer.setVideoSource(cVar, z, z2, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showController() {
        FrameLayout frameLayout = this.controllerLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerLayout");
        }
        frameLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showControllerForDuration() {
        stopHidingController();
        FrameLayout frameLayout = this.controllerLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerLayout");
        }
        frameLayout.setVisibility(0);
        if (this.hidingControllerRunnable == null) {
            this.hidingControllerRunnable = new l();
        }
        Runnable runnable = this.hidingControllerRunnable;
        if (runnable == null) {
            Intrinsics.throwNpe();
        }
        postDelayed(runnable, 4000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startUpdatingProgress() {
        stopUpdatingProgress();
        if (this.updatingProgressRunnable == null) {
            this.updatingProgressRunnable = new o();
        }
        Runnable runnable = this.updatingProgressRunnable;
        if (runnable == null) {
            Intrinsics.throwNpe();
        }
        postDelayed(runnable, 20L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopHidingController() {
        Runnable runnable = this.hidingControllerRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopUpdatingProgress() {
        Runnable runnable = this.updatingProgressRunnable;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i2) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i2);
        this._$_findViewCache.put(Integer.valueOf(i2), viewFindViewById);
        return viewFindViewById;
    }

    public void downloadVideo(b callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
    }

    public final FrameLayout getControllerLayout() {
        FrameLayout frameLayout = this.controllerLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerLayout");
        }
        return frameLayout;
    }

    public final ImageView getIvBottomPlayPause() {
        ImageView imageView = this.ivBottomPlayPause;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBottomPlayPause");
        }
        return imageView;
    }

    public final ImageView getIvCenterPlay() {
        ImageView imageView = this.ivCenterPlay;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCenterPlay");
        }
        return imageView;
    }

    public final ImageView getIvClose() {
        ImageView imageView = this.ivClose;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
        }
        return imageView;
    }

    public final ImageView getIvThumbnail() {
        ImageView imageView = this.ivThumbnail;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivThumbnail");
        }
        return imageView;
    }

    public final ProgressBar getProgressBar() {
        ProgressBar progressBar = this.progressBar;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        return progressBar;
    }

    public final com.finogeeks.lib.applet.modules.media.c<T> getSource() {
        return this.source;
    }

    public final File getThumbnailFile() {
        return this.thumbnailFile;
    }

    public final File getVideoFile() {
        return this.videoFile;
    }

    public void getVideoFile(b callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
    }

    public final VideoSeekBar getVideoSeekBar() {
        VideoSeekBar videoSeekBar = this.videoSeekBar;
        if (videoSeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSeekBar");
        }
        return videoSeekBar;
    }

    public final VideoView getVideoView() {
        VideoView videoView = this.videoView;
        if (videoView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        return videoView;
    }

    public final void hideLoading() {
        ProgressBar progressBar = this.progressBar;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        progressBar.setVisibility(8);
    }

    public final void initView() {
        Context context = getContext();
        LayoutInflater.from(context).inflate(R.layout.fin_applet_video_player, this);
        View viewFindViewById = findViewById(R.id.videoView);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.videoView)");
        VideoView videoView = (VideoView) viewFindViewById;
        this.videoView = videoView;
        if (videoView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView.setBackgroundColor(ContextCompat.getColor(context, android.R.color.black));
        VideoView videoView2 = this.videoView;
        if (videoView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView2.setVisibility(8);
        View viewFindViewById2 = findViewById(R.id.ivCenterPlay);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "findViewById(R.id.ivCenterPlay)");
        this.ivCenterPlay = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ivThumbnail);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "findViewById(R.id.ivThumbnail)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.ivThumbnail = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivThumbnail");
        }
        imageView.setVisibility(8);
        View viewFindViewById4 = findViewById(R.id.ivClose);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "findViewById(R.id.ivClose)");
        this.ivClose = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.ivBottomPlayPause);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById5, "findViewById(R.id.ivBottomPlayPause)");
        this.ivBottomPlayPause = (ImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.progressBar);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById6, "findViewById(R.id.progressBar)");
        this.progressBar = (ProgressBar) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.videoSeekBar);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById7, "findViewById(R.id.videoSeekBar)");
        this.videoSeekBar = (VideoSeekBar) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.rlController);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById8, "findViewById(R.id.rlController)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById8;
        this.controllerLayout = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerLayout");
        }
        frameLayout.setVisibility(8);
        VideoView videoView3 = this.videoView;
        if (videoView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView3.setOnCompletionListener(new c());
        VideoView videoView4 = this.videoView;
        if (videoView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView4.setOnInfoListener(new d());
        VideoView videoView5 = this.videoView;
        if (videoView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView5.setOnErrorListener(new e());
        VideoView videoView6 = this.videoView;
        if (videoView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView6.setOnPreparedListener(new f(context));
        ImageView imageView2 = this.ivCenterPlay;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCenterPlay");
        }
        imageView2.setOnClickListener(new g());
        ImageView imageView3 = this.ivBottomPlayPause;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBottomPlayPause");
        }
        imageView3.setOnClickListener(new h());
        VideoSeekBar videoSeekBar = this.videoSeekBar;
        if (videoSeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSeekBar");
        }
        videoSeekBar.setOnSeekBarChangeListener(new i());
        ImageView imageView4 = this.ivClose;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
        }
        imageView4.setOnClickListener(new j());
        VideoView videoView7 = this.videoView;
        if (videoView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        Object parent = videoView7.getParent();
        if (parent == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
        ((View) parent).setOnClickListener(new k());
    }

    public void loadThumbnail() {
        ImageView imageView = this.ivThumbnail;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivThumbnail");
        }
        imageView.setVisibility(0);
    }

    public void loadVideo() {
    }

    public final void onBackPressed() {
        ImageView imageView = this.ivCenterPlay;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCenterPlay");
        }
        imageView.setVisibility(8);
        FrameLayout frameLayout = this.controllerLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controllerLayout");
        }
        frameLayout.setVisibility(8);
    }

    public void onClose() {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        FLog.d$default(LOG_TAG, "onDetachedFromWindow", null, 4, null);
        release();
    }

    public final void pause() {
        VideoView videoView = this.videoView;
        if (videoView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView.pause();
        ImageView imageView = this.ivCenterPlay;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCenterPlay");
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        imageView.setVisibility(progressBar.getVisibility() == 0 ? 8 : 0);
        ImageView imageView2 = this.ivBottomPlayPause;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBottomPlayPause");
        }
        imageView2.setImageResource(R.drawable.fin_applet_video_player_ic_play);
    }

    public final void play() {
        showLoading();
        ImageView imageView = this.ivCenterPlay;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCenterPlay");
        }
        imageView.setVisibility(8);
        ImageView imageView2 = this.ivThumbnail;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivThumbnail");
        }
        imageView2.setVisibility(8);
        ImageView imageView3 = this.ivBottomPlayPause;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBottomPlayPause");
        }
        imageView3.setImageResource(R.drawable.fin_applet_video_player_ic_pause);
        showControllerForDuration();
        startUpdatingProgress();
        VideoView videoView = this.videoView;
        if (videoView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView.start();
        VideoView videoView2 = this.videoView;
        if (videoView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView2.setVisibility(0);
    }

    public void release() {
        stopHidingController();
        stopUpdatingProgress();
    }

    public final void setControllerLayout(FrameLayout frameLayout) {
        Intrinsics.checkParameterIsNotNull(frameLayout, "<set-?>");
        this.controllerLayout = frameLayout;
    }

    public final void setIvBottomPlayPause(ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.ivBottomPlayPause = imageView;
    }

    public final void setIvCenterPlay(ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.ivCenterPlay = imageView;
    }

    public final void setIvClose(ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.ivClose = imageView;
    }

    public final void setIvThumbnail(ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.ivThumbnail = imageView;
    }

    public final void setProgressBar(ProgressBar progressBar) {
        Intrinsics.checkParameterIsNotNull(progressBar, "<set-?>");
        this.progressBar = progressBar;
    }

    public final void setSource(com.finogeeks.lib.applet.modules.media.c<T> cVar) {
        this.source = cVar;
    }

    public final void setThumbnailFile(File file) {
        this.thumbnailFile = file;
    }

    public final void setVideoFile(File file) {
        this.videoFile = file;
    }

    public final void setVideoSeekBar(VideoSeekBar videoSeekBar) {
        Intrinsics.checkParameterIsNotNull(videoSeekBar, "<set-?>");
        this.videoSeekBar = videoSeekBar;
    }

    public void setVideoSource(com.finogeeks.lib.applet.modules.media.c<T> videoSource, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkParameterIsNotNull(videoSource, "videoSource");
        this.source = videoSource;
        this.autoPlay = z;
        if (z2) {
            loadThumbnail();
        }
        if (z3) {
            loadVideo();
        }
    }

    public final void setVideoView(VideoView videoView) {
        Intrinsics.checkParameterIsNotNull(videoView, "<set-?>");
        this.videoView = videoView;
    }

    public final void showLoading() {
        ProgressBar progressBar = this.progressBar;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        progressBar.setVisibility(0);
        ImageView imageView = this.ivCenterPlay;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCenterPlay");
        }
        imageView.setVisibility(8);
    }

    public final void start(String path) {
        Intrinsics.checkParameterIsNotNull(path, "path");
        VideoView videoView = this.videoView;
        if (videoView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView.setVideoPath(path);
        VideoSeekBar videoSeekBar = this.videoSeekBar;
        if (videoSeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSeekBar");
        }
        VideoView videoView2 = this.videoView;
        if (videoView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoSeekBar.setMax(videoView2.getDuration());
        VideoSeekBar videoSeekBar2 = this.videoSeekBar;
        if (videoSeekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoSeekBar");
        }
        VideoView videoView3 = this.videoView;
        if (videoView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoSeekBar2.setProgress(videoView3.getCurrentPosition());
        hideController();
        if (this.autoPlay) {
            postDelayed(new m(), 100L);
            return;
        }
        ImageView imageView = this.ivCenterPlay;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCenterPlay");
        }
        imageView.setVisibility(0);
    }

    public final void startOnVideoFileExist() {
        checkVideo(new n());
    }

    public final void stop() {
        VideoView videoView = this.videoView;
        if (videoView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView.stopPlayback();
        VideoView videoView2 = this.videoView;
        if (videoView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoView");
        }
        videoView2.setVisibility(8);
        loadThumbnail();
        ImageView imageView = this.ivCenterPlay;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCenterPlay");
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        imageView.setVisibility(progressBar.getVisibility() != 0 ? 0 : 8);
        ImageView imageView2 = this.ivBottomPlayPause;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivBottomPlayPause");
        }
        imageView2.setImageResource(R.drawable.fin_applet_video_player_ic_play);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkParameterIsNotNull(context, "context");
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsVideoPlayer(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkParameterIsNotNull(context, "context");
        initView();
    }
}

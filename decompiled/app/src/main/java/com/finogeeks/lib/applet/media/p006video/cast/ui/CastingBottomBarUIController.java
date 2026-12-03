package com.finogeeks.lib.applet.media.p006video.cast.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.media.p006video.cast.DLNACastHandlerHelper;
import com.finogeeks.lib.applet.media.p006video.cast.bean.CastPositionInfo;
import com.finogeeks.lib.applet.modules.ext.s;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastingBottomBarUIController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 -2\u00020\u0001:\u0001-B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u0019\u001a\u00020\u0017J\u0006\u0010\u001a\u001a\u00020\u0017J\b\u0010\u001b\u001a\u00020\u0017H\u0002J\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u0017H\u0002J\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\bJ\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\u0017J\u0006\u0010$\u001a\u00020\u0017J\u0006\u0010%\u001a\u00020\u0017J\u0016\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"J\u000e\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingBottomBarUIController;", "", f.X, "Landroid/content/Context;", "(Landroid/content/Context;)V", "actionListener", "Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingUIActionListener;", "castingStatusView", "Landroid/view/View;", "getContext", "()Landroid/content/Context;", "duration_tv", "Landroid/widget/TextView;", "fullscreenBtn", "Landroid/widget/ImageView;", "iv_cast_status", "muteBtn", "playBtn", "position_tv", "seekBar", "Landroid/widget/SeekBar;", "tv_cast_status", "castConnectingUIShow", "", "castFailedUIShow", "castingUIShow", "clearPosition", "configBar", "getCastPosition", "", "initListener", "injectCastingView", "view", "isCastingStatusViewHide", "", "onCastPause", "onCastPlay", "onCastStop", "setCastingStatusViewHide", "isGone", "isClick", "setDuration", "info", "Lcom/finogeeks/lib/applet/media/video/cast/bean/CastPositionInfo;", "setOnCastingUIActionListener", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class CastingBottomBarUIController {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static boolean isCasting;
    private CastingUIActionListener actionListener;
    private View castingStatusView;
    private final Context context;
    private TextView duration_tv;
    private ImageView fullscreenBtn;
    private ImageView iv_cast_status;
    private ImageView muteBtn;
    private ImageView playBtn;
    private TextView position_tv;
    private SeekBar seekBar;
    private TextView tv_cast_status;

    /* JADX INFO: compiled from: CastingBottomBarUIController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingBottomBarUIController$Companion;", "", "()V", "isCasting", "", "()Z", "setCasting", "(Z)V", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }

        public final boolean isCasting() {
            return CastingBottomBarUIController.isCasting;
        }

        public final void setCasting(boolean z) {
            CastingBottomBarUIController.isCasting = z;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CastingBottomBarUIController(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.context = context;
    }

    private final void initListener() {
        final ImageView imageView = this.playBtn;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playBtn");
        }
        final long j = 500;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastingBottomBarUIController$initListener$$inlined$clickWithTrigger$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View it) {
                imageView.setClickable(false);
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (it.isSelected()) {
                    DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().pause();
                } else {
                    DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().play();
                }
                imageView.postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastingBottomBarUIController$initListener$$inlined$clickWithTrigger$1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView.setClickable(true);
                    }
                }, j);
            }
        });
        final ImageView imageView2 = this.muteBtn;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("muteBtn");
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastingBottomBarUIController$initListener$$inlined$clickWithTrigger$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View it) {
                imageView2.setClickable(false);
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                boolean z = !it.isSelected();
                it.setSelected(z);
                DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().setMute(z);
                imageView2.postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastingBottomBarUIController$initListener$$inlined$clickWithTrigger$2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView2.setClickable(true);
                    }
                }, j);
            }
        });
        final ImageView imageView3 = this.fullscreenBtn;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullscreenBtn");
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastingBottomBarUIController$initListener$$inlined$clickWithTrigger$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View it) {
                imageView3.setClickable(false);
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                CastingUIActionListener castingUIActionListener = this.actionListener;
                if (castingUIActionListener != null) {
                    castingUIActionListener.onFullscreenAction();
                }
                imageView3.postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastingBottomBarUIController$initListener$$inlined$clickWithTrigger$3.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView3.setClickable(true);
                    }
                }, j);
            }
        });
        SeekBar seekBar = this.seekBar;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
        }
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastingBottomBarUIController.initListener.4
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int progress, boolean fromUser) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
                DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().seekTo(s.a(seekBar2 != null ? Integer.valueOf(seekBar2.getProgress()) : null).intValue());
            }
        });
    }

    public final void castConnectingUIShow() {
        ImageView imageView = this.iv_cast_status;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_cast_status");
        }
        imageView.setVisibility(8);
        TextView textView = this.tv_cast_status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_cast_status");
        }
        textView.setText(this.context.getString(R.string.fin_applet_cast_status_connecting));
    }

    public final void castFailedUIShow() {
        ImageView imageView = this.iv_cast_status;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_cast_status");
        }
        imageView.setVisibility(0);
        ImageView imageView2 = this.iv_cast_status;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_cast_status");
        }
        imageView2.setImageResource(R.drawable.cast_red_dot);
        TextView textView = this.tv_cast_status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_cast_status");
        }
        textView.setText(this.context.getString(R.string.fin_applet_cast_status_fail));
    }

    public final void castingUIShow() {
        ImageView imageView = this.iv_cast_status;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_cast_status");
        }
        imageView.setVisibility(0);
        ImageView imageView2 = this.iv_cast_status;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iv_cast_status");
        }
        imageView2.setImageResource(R.drawable.cast_green_dot);
        TextView textView = this.tv_cast_status;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_cast_status");
        }
        textView.setText(this.context.getString(R.string.fin_applet_cast_status_connected));
    }

    public final void clearPosition() {
        SeekBar seekBar = this.seekBar;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
        }
        seekBar.setProgress(0);
    }

    public final int getCastPosition() {
        SeekBar seekBar = this.seekBar;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
        }
        return seekBar.getProgress();
    }

    public final Context getContext() {
        return this.context;
    }

    public final void injectCastingView(View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.castingStatusView = view;
        final View viewFindViewById = view.findViewById(R.id.cast_switch);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "view.findViewById<View>(R.id.cast_switch)");
        final long j = 500;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastingBottomBarUIController$injectCastingView$$inlined$clickWithTrigger$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View it) {
                viewFindViewById.setClickable(false);
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                CastingUIActionListener castingUIActionListener = this.actionListener;
                if (castingUIActionListener != null) {
                    castingUIActionListener.onSwitchCastDevice();
                }
                viewFindViewById.postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastingBottomBarUIController$injectCastingView$$inlined$clickWithTrigger$1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewFindViewById.setClickable(true);
                    }
                }, j);
            }
        });
        final View viewFindViewById2 = view.findViewById(R.id.cast_quit);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "view.findViewById<View>(R.id.cast_quit)");
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastingBottomBarUIController$injectCastingView$$inlined$clickWithTrigger$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View it) {
                viewFindViewById2.setClickable(false);
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                DLNACastHandlerHelper.INSTANCE.getDLNACastHandler().stop();
                this.setCastingStatusViewHide(true, true);
                viewFindViewById2.postDelayed(new Runnable() { // from class: com.finogeeks.lib.applet.media.video.cast.ui.CastingBottomBarUIController$injectCastingView$$inlined$clickWithTrigger$2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewFindViewById2.setClickable(true);
                    }
                }, j);
            }
        });
        View viewFindViewById3 = view.findViewById(R.id.iv_cast_status);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "view.findViewById(R.id.iv_cast_status)");
        this.iv_cast_status = (ImageView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.tv_cast_status);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "view.findViewById(R.id.tv_cast_status)");
        this.tv_cast_status = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.video_controller_bottom_play_btn_cast);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById5, "view.findViewById(R.id.v…ler_bottom_play_btn_cast)");
        this.playBtn = (ImageView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.video_controller_position_tv_cast);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById6, "view.findViewById(R.id.v…troller_position_tv_cast)");
        this.position_tv = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.video_controller_duration_tv_cast);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById7, "view.findViewById(R.id.v…troller_duration_tv_cast)");
        this.duration_tv = (TextView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.video_controller_seekBar_cast);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById8, "view.findViewById(R.id.v…_controller_seekBar_cast)");
        this.seekBar = (SeekBar) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R.id.video_controller_muted_btn_cast);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById9, "view.findViewById(R.id.v…ontroller_muted_btn_cast)");
        this.muteBtn = (ImageView) viewFindViewById9;
        View viewFindViewById10 = view.findViewById(R.id.video_controller_fullscreen_btn_cast);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById10, "view.findViewById(R.id.v…ller_fullscreen_btn_cast)");
        this.fullscreenBtn = (ImageView) viewFindViewById10;
        configBar();
        initListener();
    }

    public final boolean isCastingStatusViewHide() {
        View view = this.castingStatusView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castingStatusView");
        }
        return view.getVisibility() == 8;
    }

    public final void onCastPause() {
        ImageView imageView = this.playBtn;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playBtn");
        }
        if (imageView.isSelected()) {
            ImageView imageView2 = this.playBtn;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playBtn");
            }
            imageView2.setSelected(false);
        }
    }

    public final void onCastPlay() {
        ImageView imageView = this.playBtn;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playBtn");
        }
        if (imageView.isSelected()) {
            return;
        }
        ImageView imageView2 = this.playBtn;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playBtn");
        }
        imageView2.setSelected(true);
    }

    public final void onCastStop() {
        ImageView imageView = this.playBtn;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playBtn");
        }
        if (imageView.isSelected()) {
            ImageView imageView2 = this.playBtn;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playBtn");
            }
            imageView2.setSelected(false);
        }
    }

    public final void setCastingStatusViewHide(boolean isGone, boolean isClick) {
        View view = this.castingStatusView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("castingStatusView");
        }
        view.setVisibility(isGone ? 8 : 0);
        if (isGone) {
            isCasting = false;
            CastingUIActionListener castingUIActionListener = this.actionListener;
            if (castingUIActionListener != null) {
                castingUIActionListener.onCastingStatusViewHide(isClick);
                return;
            }
            return;
        }
        isCasting = true;
        CastingUIActionListener castingUIActionListener2 = this.actionListener;
        if (castingUIActionListener2 != null) {
            castingUIActionListener2.onCastingStatusViewShow(isClick);
        }
    }

    public final void setDuration(CastPositionInfo info) {
        Intrinsics.checkParameterIsNotNull(info, "info");
        long j = 1000;
        int trackDurationSeconds = (int) (info.getTrackDurationSeconds() * j);
        int trackElapsedSeconds = (int) (info.getTrackElapsedSeconds() * j);
        if (trackDurationSeconds > 0) {
            SeekBar seekBar = this.seekBar;
            if (seekBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seekBar");
            }
            if (seekBar.getProgress() != trackElapsedSeconds) {
                SeekBar seekBar2 = this.seekBar;
                if (seekBar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                }
                seekBar2.setProgress(trackElapsedSeconds);
                SeekBar seekBar3 = this.seekBar;
                if (seekBar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("seekBar");
                }
                seekBar3.setMax(trackDurationSeconds);
                TextView textView = this.position_tv;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("position_tv");
                }
                textView.setText(info.getRelTime());
                TextView textView2 = this.duration_tv;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("duration_tv");
                }
                textView2.setText(info.getTrackDuration());
            }
        }
    }

    public final void setOnCastingUIActionListener(CastingUIActionListener actionListener) {
        Intrinsics.checkParameterIsNotNull(actionListener, "actionListener");
        this.actionListener = actionListener;
    }

    private final void configBar() {
        SeekBar seekBar = this.seekBar;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("seekBar");
        }
        Context context = seekBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        seekBar.setThumbTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.finColorAccent)));
        Context context2 = seekBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        seekBar.setProgressTintList(ColorStateList.valueOf(context2.getResources().getColor(R.color.finColorAccent)));
        Context context3 = seekBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
        seekBar.setSecondaryProgressTintList(ColorStateList.valueOf(context3.getResources().getColor(R.color.fin_applet_grey_55)));
        Context context4 = seekBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context4, "context");
        seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(context4.getResources().getColor(R.color.fin_applet_grey_35)));
    }
}

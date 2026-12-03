package com.finogeeks.lib.applet.media.p006video.cast.ui;

import kotlin.Metadata;

/* JADX INFO: compiled from: CastingBottomBarUIController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingUIActionListener;", "", "onCastingStatusViewHide", "", "isClick", "", "onCastingStatusViewShow", "onFullscreenAction", "onPopupHide", "onPopupShow", "onSwitchCastDevice", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface CastingUIActionListener {
    void onCastingStatusViewHide(boolean isClick);

    void onCastingStatusViewShow(boolean isClick);

    void onFullscreenAction();

    void onPopupHide();

    void onPopupShow();

    void onSwitchCastDevice();
}

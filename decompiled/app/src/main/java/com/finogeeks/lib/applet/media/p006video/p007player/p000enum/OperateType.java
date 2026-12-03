package com.finogeeks.lib.applet.media.p006video.p007player.p000enum;

import kotlin.Metadata;

/* JADX INFO: compiled from: OperateType.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/enum/OperateType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PLAY", "PAUSE", "STOP", "SEEK", "SEND_DANMU", "PLAYBACK_RATE", "REQUEST_FULL_SCREEN", "EXIT_FULL_SCREEN", "EXIT_PICTURE_IN_PICTURE", "REQUEST_BACKGROUND_PLAYBACK", "EXIT_BACKGROUND_PLAYBACK", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public enum OperateType {
    PLAY("play"),
    PAUSE("pause"),
    STOP("stop"),
    SEEK("seek"),
    SEND_DANMU("sendDanmu"),
    PLAYBACK_RATE("playbackRate"),
    REQUEST_FULL_SCREEN("requestFullScreen"),
    EXIT_FULL_SCREEN("exitFullScreen"),
    EXIT_PICTURE_IN_PICTURE("exitPictureInPicture"),
    REQUEST_BACKGROUND_PLAYBACK("requestBackgroundPlayback"),
    EXIT_BACKGROUND_PLAYBACK("exitBackgroundPlayback");

    private final String value;

    OperateType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}

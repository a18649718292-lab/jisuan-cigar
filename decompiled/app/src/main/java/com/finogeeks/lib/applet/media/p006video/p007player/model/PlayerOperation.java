package com.finogeeks.lib.applet.media.p006video.p007player.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerOperation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JV\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0006HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000e¨\u0006)"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOperation;", "", "videoPlayerId", "", "type", "position", "", "rate", "", "direction", "text", TypedValues.Custom.S_COLOR, "(Ljava/lang/String;Ljava/lang/String;IFLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getColor", "()Ljava/lang/String;", "getDirection", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPosition", "()I", "getRate", "()F", "getText", "getType", "setType", "(Ljava/lang/String;)V", "getVideoPlayerId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;IFLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOperation;", "equals", "", "other", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class PlayerOperation {
    private final String color;
    private final Integer direction;
    private final int position;
    private final float rate;
    private final String text;
    private String type;
    private final String videoPlayerId;

    public PlayerOperation(String videoPlayerId, String type, int i, float f, Integer num, String text, String color) {
        Intrinsics.checkParameterIsNotNull(videoPlayerId, "videoPlayerId");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(color, "color");
        this.videoPlayerId = videoPlayerId;
        this.type = type;
        this.position = i;
        this.rate = f;
        this.direction = num;
        this.text = text;
        this.color = color;
    }

    public static /* synthetic */ PlayerOperation copy$default(PlayerOperation playerOperation, String str, String str2, int i, float f, Integer num, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = playerOperation.videoPlayerId;
        }
        if ((i2 & 2) != 0) {
            str2 = playerOperation.type;
        }
        String str5 = str2;
        if ((i2 & 4) != 0) {
            i = playerOperation.position;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            f = playerOperation.rate;
        }
        float f2 = f;
        if ((i2 & 16) != 0) {
            num = playerOperation.direction;
        }
        Integer num2 = num;
        if ((i2 & 32) != 0) {
            str3 = playerOperation.text;
        }
        String str6 = str3;
        if ((i2 & 64) != 0) {
            str4 = playerOperation.color;
        }
        return playerOperation.copy(str, str5, i3, f2, num2, str6, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVideoPlayerId() {
        return this.videoPlayerId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getRate() {
        return this.rate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    public final PlayerOperation copy(String videoPlayerId, String type, int position, float rate, Integer direction, String text, String color) {
        Intrinsics.checkParameterIsNotNull(videoPlayerId, "videoPlayerId");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(color, "color");
        return new PlayerOperation(videoPlayerId, type, position, rate, direction, text, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerOperation)) {
            return false;
        }
        PlayerOperation playerOperation = (PlayerOperation) other;
        return Intrinsics.areEqual(this.videoPlayerId, playerOperation.videoPlayerId) && Intrinsics.areEqual(this.type, playerOperation.type) && this.position == playerOperation.position && Float.compare(this.rate, playerOperation.rate) == 0 && Intrinsics.areEqual(this.direction, playerOperation.direction) && Intrinsics.areEqual(this.text, playerOperation.text) && Intrinsics.areEqual(this.color, playerOperation.color);
    }

    public final String getColor() {
        return this.color;
    }

    public final Integer getDirection() {
        return this.direction;
    }

    public final int getPosition() {
        return this.position;
    }

    public final float getRate() {
        return this.rate;
    }

    public final String getText() {
        return this.text;
    }

    public final String getType() {
        return this.type;
    }

    public final String getVideoPlayerId() {
        return this.videoPlayerId;
    }

    public int hashCode() {
        String str = this.videoPlayerId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.type;
        int iHashCode2 = (((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.position) * 31) + Float.floatToIntBits(this.rate)) * 31;
        Integer num = this.direction;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        String str3 = this.text;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.color;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setType(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.type = str;
    }

    public String toString() {
        return "PlayerOperation(videoPlayerId=" + this.videoPlayerId + ", type=" + this.type + ", position=" + this.position + ", rate=" + this.rate + ", direction=" + this.direction + ", text=" + this.text + ", color=" + this.color + ")";
    }
}

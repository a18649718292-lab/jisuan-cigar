package com.finogeeks.lib.applet.model;

import com.finogeeks.lib.applet.config.AppConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivePlayer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\bH\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010%J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010H\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0011\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010M\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010N\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010P\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010<J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010S\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010%JÔ\u0001\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010UJ\u0013\u0010V\u001a\u00020\u00062\b\u0010W\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010X\u001a\u00020\nHÖ\u0001J\u0006\u0010Y\u001a\u00020\u0006J\u0006\u0010Z\u001a\u00020\u0006J\t\u0010[\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bR\u001e\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001bR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b#\u0010\u0019R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010,\"\u0004\b2\u0010.R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010,\"\u0004\b4\u0010.R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010,\"\u0004\b6\u0010.R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010?\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010,\"\u0004\bA\u0010.R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010,\"\u0004\bC\u0010.¨\u0006\\"}, d2 = {"Lcom/finogeeks/lib/applet/model/LivePlayerParams;", "", "src", "", "mode", "autoplay", "", "muted", "orientation", "rotate", "", "objectFit", "backgroundMute", "minCache", "", "maxCache", "soundMode", "autoPauseIfNavigate", "autoPauseIfOpenNative", "pictureInPictureMode", "", AppConfig.NAVIGATION_STYLE_HIDE, "oem", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;)V", "getAutoPauseIfNavigate", "()Ljava/lang/Boolean;", "setAutoPauseIfNavigate", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAutoPauseIfOpenNative", "setAutoPauseIfOpenNative", "getAutoplay", "setAutoplay", "getBackgroundMute", "setBackgroundMute", "getHide", "getMaxCache", "()Ljava/lang/Double;", "setMaxCache", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getMinCache", "setMinCache", "getMode", "()Ljava/lang/String;", "setMode", "(Ljava/lang/String;)V", "getMuted", "setMuted", "getObjectFit", "setObjectFit", "getOem", "setOem", "getOrientation", "setOrientation", "getPictureInPictureMode", "()Ljava/util/List;", "setPictureInPictureMode", "(Ljava/util/List;)V", "getRotate", "()Ljava/lang/Integer;", "setRotate", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSoundMode", "setSoundMode", "getSrc", "setSrc", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/LivePlayerParams;", "equals", "other", "hashCode", "isPopMode", "isPushMode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class LivePlayerParams {
    private Boolean autoPauseIfNavigate;
    private Boolean autoPauseIfOpenNative;
    private Boolean autoplay;
    private Boolean backgroundMute;
    private final Boolean hide;
    private Double maxCache;
    private Double minCache;
    private String mode;
    private Boolean muted;
    private String objectFit;
    private String oem;
    private String orientation;
    private List<String> pictureInPictureMode;
    private Integer rotate;
    private String soundMode;
    private String src;

    public LivePlayerParams(String str, String str2, Boolean bool, Boolean bool2, String str3, Integer num, String str4, Boolean bool3, Double d, Double d2, String str5, Boolean bool4, Boolean bool5, List<String> list, Boolean bool6, String str6) {
        this.src = str;
        this.mode = str2;
        this.autoplay = bool;
        this.muted = bool2;
        this.orientation = str3;
        this.rotate = num;
        this.objectFit = str4;
        this.backgroundMute = bool3;
        this.minCache = d;
        this.maxCache = d2;
        this.soundMode = str5;
        this.autoPauseIfNavigate = bool4;
        this.autoPauseIfOpenNative = bool5;
        this.pictureInPictureMode = list;
        this.hide = bool6;
        this.oem = str6;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getMaxCache() {
        return this.maxCache;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSoundMode() {
        return this.soundMode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getAutoPauseIfNavigate() {
        return this.autoPauseIfNavigate;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getAutoPauseIfOpenNative() {
        return this.autoPauseIfOpenNative;
    }

    public final List<String> component14() {
        return this.pictureInPictureMode;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getHide() {
        return this.hide;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getOem() {
        return this.oem;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getAutoplay() {
        return this.autoplay;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getMuted() {
        return this.muted;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getRotate() {
        return this.rotate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getObjectFit() {
        return this.objectFit;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getBackgroundMute() {
        return this.backgroundMute;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getMinCache() {
        return this.minCache;
    }

    public final LivePlayerParams copy(String src, String mode, Boolean autoplay, Boolean muted, String orientation, Integer rotate, String objectFit, Boolean backgroundMute, Double minCache, Double maxCache, String soundMode, Boolean autoPauseIfNavigate, Boolean autoPauseIfOpenNative, List<String> pictureInPictureMode, Boolean hide, String oem) {
        return new LivePlayerParams(src, mode, autoplay, muted, orientation, rotate, objectFit, backgroundMute, minCache, maxCache, soundMode, autoPauseIfNavigate, autoPauseIfOpenNative, pictureInPictureMode, hide, oem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LivePlayerParams)) {
            return false;
        }
        LivePlayerParams livePlayerParams = (LivePlayerParams) other;
        return Intrinsics.areEqual(this.src, livePlayerParams.src) && Intrinsics.areEqual(this.mode, livePlayerParams.mode) && Intrinsics.areEqual(this.autoplay, livePlayerParams.autoplay) && Intrinsics.areEqual(this.muted, livePlayerParams.muted) && Intrinsics.areEqual(this.orientation, livePlayerParams.orientation) && Intrinsics.areEqual(this.rotate, livePlayerParams.rotate) && Intrinsics.areEqual(this.objectFit, livePlayerParams.objectFit) && Intrinsics.areEqual(this.backgroundMute, livePlayerParams.backgroundMute) && Intrinsics.areEqual((Object) this.minCache, (Object) livePlayerParams.minCache) && Intrinsics.areEqual((Object) this.maxCache, (Object) livePlayerParams.maxCache) && Intrinsics.areEqual(this.soundMode, livePlayerParams.soundMode) && Intrinsics.areEqual(this.autoPauseIfNavigate, livePlayerParams.autoPauseIfNavigate) && Intrinsics.areEqual(this.autoPauseIfOpenNative, livePlayerParams.autoPauseIfOpenNative) && Intrinsics.areEqual(this.pictureInPictureMode, livePlayerParams.pictureInPictureMode) && Intrinsics.areEqual(this.hide, livePlayerParams.hide) && Intrinsics.areEqual(this.oem, livePlayerParams.oem);
    }

    public final Boolean getAutoPauseIfNavigate() {
        return this.autoPauseIfNavigate;
    }

    public final Boolean getAutoPauseIfOpenNative() {
        return this.autoPauseIfOpenNative;
    }

    public final Boolean getAutoplay() {
        return this.autoplay;
    }

    public final Boolean getBackgroundMute() {
        return this.backgroundMute;
    }

    public final Boolean getHide() {
        return this.hide;
    }

    public final Double getMaxCache() {
        return this.maxCache;
    }

    public final Double getMinCache() {
        return this.minCache;
    }

    public final String getMode() {
        return this.mode;
    }

    public final Boolean getMuted() {
        return this.muted;
    }

    public final String getObjectFit() {
        return this.objectFit;
    }

    public final String getOem() {
        return this.oem;
    }

    public final String getOrientation() {
        return this.orientation;
    }

    public final List<String> getPictureInPictureMode() {
        return this.pictureInPictureMode;
    }

    public final Integer getRotate() {
        return this.rotate;
    }

    public final String getSoundMode() {
        return this.soundMode;
    }

    public final String getSrc() {
        return this.src;
    }

    public int hashCode() {
        String str = this.src;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.mode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.autoplay;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.muted;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        String str3 = this.orientation;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num = this.rotate;
        int iHashCode6 = (iHashCode5 + (num != null ? num.hashCode() : 0)) * 31;
        String str4 = this.objectFit;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Boolean bool3 = this.backgroundMute;
        int iHashCode8 = (iHashCode7 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        Double d = this.minCache;
        int iHashCode9 = (iHashCode8 + (d != null ? d.hashCode() : 0)) * 31;
        Double d2 = this.maxCache;
        int iHashCode10 = (iHashCode9 + (d2 != null ? d2.hashCode() : 0)) * 31;
        String str5 = this.soundMode;
        int iHashCode11 = (iHashCode10 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Boolean bool4 = this.autoPauseIfNavigate;
        int iHashCode12 = (iHashCode11 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
        Boolean bool5 = this.autoPauseIfOpenNative;
        int iHashCode13 = (iHashCode12 + (bool5 != null ? bool5.hashCode() : 0)) * 31;
        List<String> list = this.pictureInPictureMode;
        int iHashCode14 = (iHashCode13 + (list != null ? list.hashCode() : 0)) * 31;
        Boolean bool6 = this.hide;
        int iHashCode15 = (iHashCode14 + (bool6 != null ? bool6.hashCode() : 0)) * 31;
        String str6 = this.oem;
        return iHashCode15 + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean isPopMode() {
        List<String> list = this.pictureInPictureMode;
        return Intrinsics.areEqual((Object) (list != null ? Boolean.valueOf(list.contains("pop")) : null), (Object) true);
    }

    public final boolean isPushMode() {
        List<String> list = this.pictureInPictureMode;
        return Intrinsics.areEqual((Object) (list != null ? Boolean.valueOf(list.contains("push")) : null), (Object) true);
    }

    public final void setAutoPauseIfNavigate(Boolean bool) {
        this.autoPauseIfNavigate = bool;
    }

    public final void setAutoPauseIfOpenNative(Boolean bool) {
        this.autoPauseIfOpenNative = bool;
    }

    public final void setAutoplay(Boolean bool) {
        this.autoplay = bool;
    }

    public final void setBackgroundMute(Boolean bool) {
        this.backgroundMute = bool;
    }

    public final void setMaxCache(Double d) {
        this.maxCache = d;
    }

    public final void setMinCache(Double d) {
        this.minCache = d;
    }

    public final void setMode(String str) {
        this.mode = str;
    }

    public final void setMuted(Boolean bool) {
        this.muted = bool;
    }

    public final void setObjectFit(String str) {
        this.objectFit = str;
    }

    public final void setOem(String str) {
        this.oem = str;
    }

    public final void setOrientation(String str) {
        this.orientation = str;
    }

    public final void setPictureInPictureMode(List<String> list) {
        this.pictureInPictureMode = list;
    }

    public final void setRotate(Integer num) {
        this.rotate = num;
    }

    public final void setSoundMode(String str) {
        this.soundMode = str;
    }

    public final void setSrc(String str) {
        this.src = str;
    }

    public String toString() {
        return "LivePlayerParams(src=" + this.src + ", mode=" + this.mode + ", autoplay=" + this.autoplay + ", muted=" + this.muted + ", orientation=" + this.orientation + ", rotate=" + this.rotate + ", objectFit=" + this.objectFit + ", backgroundMute=" + this.backgroundMute + ", minCache=" + this.minCache + ", maxCache=" + this.maxCache + ", soundMode=" + this.soundMode + ", autoPauseIfNavigate=" + this.autoPauseIfNavigate + ", autoPauseIfOpenNative=" + this.autoPauseIfOpenNative + ", pictureInPictureMode=" + this.pictureInPictureMode + ", hide=" + this.hide + ", oem=" + this.oem + ")";
    }
}

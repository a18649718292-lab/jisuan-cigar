package com.finogeeks.lib.applet.model;

import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivePusher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\bb\b\u0086\b\u0018\u00002\u00020\u0001B©\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0006\u0012\u0006\u0010\u0019\u001a\u00020\u0006\u0012\u0006\u0010\u001a\u001a\u00020\f\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u001c\u001a\u00020\u0006\u0012\u0006\u0010\u001d\u001a\u00020\u0006\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\f\u0012\u0006\u0010 \u001a\u00020\f\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010$\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010'J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010^\u001a\u00020\u0003HÆ\u0003J\t\u0010_\u001a\u00020\fHÆ\u0003J\t\u0010`\u001a\u00020\fHÆ\u0003J\t\u0010a\u001a\u00020\u0003HÆ\u0003J\t\u0010b\u001a\u00020\u0003HÆ\u0003J\t\u0010c\u001a\u00020\u0003HÆ\u0003J\t\u0010d\u001a\u00020\u0006HÆ\u0003J\t\u0010e\u001a\u00020\u0003HÆ\u0003J\t\u0010f\u001a\u00020\u0006HÆ\u0003J\t\u0010g\u001a\u00020\u0006HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0006HÆ\u0003J\t\u0010j\u001a\u00020\u0006HÆ\u0003J\t\u0010k\u001a\u00020\fHÆ\u0003J\u0010\u0010l\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00101J\t\u0010m\u001a\u00020\u0006HÆ\u0003J\t\u0010n\u001a\u00020\u0006HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\fHÆ\u0003J\t\u0010q\u001a\u00020\fHÆ\u0003J\t\u0010r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010s\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00101J\t\u0010t\u001a\u00020\u0003HÆ\u0003J\u0011\u0010u\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010$HÆ\u0003J\u0010\u0010v\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00101J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010x\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00101J\u0010\u0010y\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00101J\u0010\u0010z\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u00101J\t\u0010{\u001a\u00020\u0003HÆ\u0003J\t\u0010|\u001a\u00020\fHÆ\u0003J\t\u0010}\u001a\u00020\fHÆ\u0003Jð\u0002\u0010~\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\f2\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u007fJ\u0015\u0010\u0080\u0001\u001a\u00020\u00062\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\n\u0010\u0082\u0001\u001a\u00020\fHÖ\u0001J\u0007\u0010\u0083\u0001\u001a\u00020\u0006J\u0007\u0010\u0084\u0001\u001a\u00020\u0006J\n\u0010\u0085\u0001\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\u001a\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\b5\u00101\"\u0004\b6\u00103R\u0011\u0010\u0016\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b9\u0010.R\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010)\"\u0004\b<\u0010+R\u0011\u0010\u001c\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b=\u00108R\u0011\u0010\u001d\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b>\u00108R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\b?\u00101\"\u0004\b@\u00103R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\bA\u00101\"\u0004\bB\u00103R\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u0010)R\u0015\u0010%\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u00104\u001a\u0004\bD\u00101R\u0011\u0010\u0019\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bE\u00108R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bF\u0010.R\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bG\u0010.R\u0011\u0010\u0017\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bH\u00108R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010)\"\u0004\bJ\u0010+R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u00104\u001a\u0004\bK\u00101\"\u0004\bL\u00103R\u001c\u0010&\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010)\"\u0004\bN\u0010+R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010)R\"\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0011\u0010\u0018\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bT\u00108R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010)\"\u0004\bV\u0010+R\u0011\u0010 \u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bW\u0010.R\u0011\u0010\u001f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\bX\u0010.R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u0010)R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010)R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b[\u0010.R\u0011\u0010\u0014\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\\\u00108¨\u0006\u0086\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/model/LivePusherParams;", "", ImagesContract.URL, "", "mode", "autopush", "", "muted", "enableCamera", "autoFocus", "orientation", "beauty", "", "whiteness", "aspect", "minBitrate", "maxBitrate", "audioQuality", "waitingImage", "waitingImageHash", "zoom", "devicePosition", "backgroundMute", "mirror", "remoteMirror", "localMirror", "audioReverbType", "enableMic", "enableAgc", "enableAns", "audioVolumeType", "videoWidth", "videoHeight", "beautyStyle", "filter", "pictureInPictureMode", "", AppConfig.NAVIGATION_STYLE_HIDE, "oem", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZZILjava/lang/Boolean;ZZLjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;)V", "getAspect", "()Ljava/lang/String;", "setAspect", "(Ljava/lang/String;)V", "getAudioQuality", "getAudioReverbType", "()I", "getAudioVolumeType", "getAutoFocus", "()Ljava/lang/Boolean;", "setAutoFocus", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getAutopush", "setAutopush", "getBackgroundMute", "()Z", "getBeauty", "getBeautyStyle", "getDevicePosition", "setDevicePosition", "getEnableAgc", "getEnableAns", "getEnableCamera", "setEnableCamera", "getEnableMic", "setEnableMic", "getFilter", "getHide", "getLocalMirror", "getMaxBitrate", "getMinBitrate", "getMirror", "getMode", "setMode", "getMuted", "setMuted", "getOem", "setOem", "getOrientation", "getPictureInPictureMode", "()Ljava/util/List;", "setPictureInPictureMode", "(Ljava/util/List;)V", "getRemoteMirror", "getUrl", "setUrl", "getVideoHeight", "getVideoWidth", "getWaitingImage", "getWaitingImageHash", "getWhiteness", "getZoom", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component3", "component30", "component31", "component32", "component33", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZZILjava/lang/Boolean;ZZLjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/finogeeks/lib/applet/model/LivePusherParams;", "equals", "other", "hashCode", "isPopMode", "isPushMode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class LivePusherParams {
    private String aspect;
    private final String audioQuality;
    private final int audioReverbType;
    private final String audioVolumeType;
    private Boolean autoFocus;
    private Boolean autopush;
    private final boolean backgroundMute;
    private final int beauty;
    private final String beautyStyle;
    private String devicePosition;
    private final boolean enableAgc;
    private final boolean enableAns;
    private Boolean enableCamera;
    private Boolean enableMic;
    private final String filter;
    private final Boolean hide;
    private final boolean localMirror;
    private final int maxBitrate;
    private final int minBitrate;
    private final boolean mirror;
    private String mode;
    private Boolean muted;
    private String oem;
    private final String orientation;
    private List<String> pictureInPictureMode;
    private final boolean remoteMirror;
    private String url;
    private final int videoHeight;
    private final int videoWidth;
    private final String waitingImage;
    private final String waitingImageHash;
    private final int whiteness;
    private final boolean zoom;

    public LivePusherParams(String str, String mode, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String orientation, int i, int i2, String aspect, int i3, int i4, String audioQuality, String waitingImage, String waitingImageHash, boolean z, String devicePosition, boolean z2, boolean z3, boolean z4, boolean z5, int i5, Boolean bool5, boolean z6, boolean z7, String audioVolumeType, int i6, int i7, String beautyStyle, String filter, List<String> list, Boolean bool6, String str2) {
        Intrinsics.checkParameterIsNotNull(mode, "mode");
        Intrinsics.checkParameterIsNotNull(orientation, "orientation");
        Intrinsics.checkParameterIsNotNull(aspect, "aspect");
        Intrinsics.checkParameterIsNotNull(audioQuality, "audioQuality");
        Intrinsics.checkParameterIsNotNull(waitingImage, "waitingImage");
        Intrinsics.checkParameterIsNotNull(waitingImageHash, "waitingImageHash");
        Intrinsics.checkParameterIsNotNull(devicePosition, "devicePosition");
        Intrinsics.checkParameterIsNotNull(audioVolumeType, "audioVolumeType");
        Intrinsics.checkParameterIsNotNull(beautyStyle, "beautyStyle");
        Intrinsics.checkParameterIsNotNull(filter, "filter");
        this.url = str;
        this.mode = mode;
        this.autopush = bool;
        this.muted = bool2;
        this.enableCamera = bool3;
        this.autoFocus = bool4;
        this.orientation = orientation;
        this.beauty = i;
        this.whiteness = i2;
        this.aspect = aspect;
        this.minBitrate = i3;
        this.maxBitrate = i4;
        this.audioQuality = audioQuality;
        this.waitingImage = waitingImage;
        this.waitingImageHash = waitingImageHash;
        this.zoom = z;
        this.devicePosition = devicePosition;
        this.backgroundMute = z2;
        this.mirror = z3;
        this.remoteMirror = z4;
        this.localMirror = z5;
        this.audioReverbType = i5;
        this.enableMic = bool5;
        this.enableAgc = z6;
        this.enableAns = z7;
        this.audioVolumeType = audioVolumeType;
        this.videoWidth = i6;
        this.videoHeight = i7;
        this.beautyStyle = beautyStyle;
        this.filter = filter;
        this.pictureInPictureMode = list;
        this.hide = bool6;
        this.oem = str2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAspect() {
        return this.aspect;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getMinBitrate() {
        return this.minBitrate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getMaxBitrate() {
        return this.maxBitrate;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAudioQuality() {
        return this.audioQuality;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getWaitingImage() {
        return this.waitingImage;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getWaitingImageHash() {
        return this.waitingImageHash;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getZoom() {
        return this.zoom;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getDevicePosition() {
        return this.devicePosition;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getBackgroundMute() {
        return this.backgroundMute;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getMirror() {
        return this.mirror;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getRemoteMirror() {
        return this.remoteMirror;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getLocalMirror() {
        return this.localMirror;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getAudioReverbType() {
        return this.audioReverbType;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Boolean getEnableMic() {
        return this.enableMic;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final boolean getEnableAgc() {
        return this.enableAgc;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final boolean getEnableAns() {
        return this.enableAns;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getAudioVolumeType() {
        return this.audioVolumeType;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getVideoWidth() {
        return this.videoWidth;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final int getVideoHeight() {
        return this.videoHeight;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getBeautyStyle() {
        return this.beautyStyle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getAutopush() {
        return this.autopush;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getFilter() {
        return this.filter;
    }

    public final List<String> component31() {
        return this.pictureInPictureMode;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Boolean getHide() {
        return this.hide;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getOem() {
        return this.oem;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getMuted() {
        return this.muted;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getEnableCamera() {
        return this.enableCamera;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getAutoFocus() {
        return this.autoFocus;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBeauty() {
        return this.beauty;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getWhiteness() {
        return this.whiteness;
    }

    public final LivePusherParams copy(String url, String mode, Boolean autopush, Boolean muted, Boolean enableCamera, Boolean autoFocus, String orientation, int beauty, int whiteness, String aspect, int minBitrate, int maxBitrate, String audioQuality, String waitingImage, String waitingImageHash, boolean zoom, String devicePosition, boolean backgroundMute, boolean mirror, boolean remoteMirror, boolean localMirror, int audioReverbType, Boolean enableMic, boolean enableAgc, boolean enableAns, String audioVolumeType, int videoWidth, int videoHeight, String beautyStyle, String filter, List<String> pictureInPictureMode, Boolean hide, String oem) {
        Intrinsics.checkParameterIsNotNull(mode, "mode");
        Intrinsics.checkParameterIsNotNull(orientation, "orientation");
        Intrinsics.checkParameterIsNotNull(aspect, "aspect");
        Intrinsics.checkParameterIsNotNull(audioQuality, "audioQuality");
        Intrinsics.checkParameterIsNotNull(waitingImage, "waitingImage");
        Intrinsics.checkParameterIsNotNull(waitingImageHash, "waitingImageHash");
        Intrinsics.checkParameterIsNotNull(devicePosition, "devicePosition");
        Intrinsics.checkParameterIsNotNull(audioVolumeType, "audioVolumeType");
        Intrinsics.checkParameterIsNotNull(beautyStyle, "beautyStyle");
        Intrinsics.checkParameterIsNotNull(filter, "filter");
        return new LivePusherParams(url, mode, autopush, muted, enableCamera, autoFocus, orientation, beauty, whiteness, aspect, minBitrate, maxBitrate, audioQuality, waitingImage, waitingImageHash, zoom, devicePosition, backgroundMute, mirror, remoteMirror, localMirror, audioReverbType, enableMic, enableAgc, enableAns, audioVolumeType, videoWidth, videoHeight, beautyStyle, filter, pictureInPictureMode, hide, oem);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LivePusherParams)) {
            return false;
        }
        LivePusherParams livePusherParams = (LivePusherParams) other;
        return Intrinsics.areEqual(this.url, livePusherParams.url) && Intrinsics.areEqual(this.mode, livePusherParams.mode) && Intrinsics.areEqual(this.autopush, livePusherParams.autopush) && Intrinsics.areEqual(this.muted, livePusherParams.muted) && Intrinsics.areEqual(this.enableCamera, livePusherParams.enableCamera) && Intrinsics.areEqual(this.autoFocus, livePusherParams.autoFocus) && Intrinsics.areEqual(this.orientation, livePusherParams.orientation) && this.beauty == livePusherParams.beauty && this.whiteness == livePusherParams.whiteness && Intrinsics.areEqual(this.aspect, livePusherParams.aspect) && this.minBitrate == livePusherParams.minBitrate && this.maxBitrate == livePusherParams.maxBitrate && Intrinsics.areEqual(this.audioQuality, livePusherParams.audioQuality) && Intrinsics.areEqual(this.waitingImage, livePusherParams.waitingImage) && Intrinsics.areEqual(this.waitingImageHash, livePusherParams.waitingImageHash) && this.zoom == livePusherParams.zoom && Intrinsics.areEqual(this.devicePosition, livePusherParams.devicePosition) && this.backgroundMute == livePusherParams.backgroundMute && this.mirror == livePusherParams.mirror && this.remoteMirror == livePusherParams.remoteMirror && this.localMirror == livePusherParams.localMirror && this.audioReverbType == livePusherParams.audioReverbType && Intrinsics.areEqual(this.enableMic, livePusherParams.enableMic) && this.enableAgc == livePusherParams.enableAgc && this.enableAns == livePusherParams.enableAns && Intrinsics.areEqual(this.audioVolumeType, livePusherParams.audioVolumeType) && this.videoWidth == livePusherParams.videoWidth && this.videoHeight == livePusherParams.videoHeight && Intrinsics.areEqual(this.beautyStyle, livePusherParams.beautyStyle) && Intrinsics.areEqual(this.filter, livePusherParams.filter) && Intrinsics.areEqual(this.pictureInPictureMode, livePusherParams.pictureInPictureMode) && Intrinsics.areEqual(this.hide, livePusherParams.hide) && Intrinsics.areEqual(this.oem, livePusherParams.oem);
    }

    public final String getAspect() {
        return this.aspect;
    }

    public final String getAudioQuality() {
        return this.audioQuality;
    }

    public final int getAudioReverbType() {
        return this.audioReverbType;
    }

    public final String getAudioVolumeType() {
        return this.audioVolumeType;
    }

    public final Boolean getAutoFocus() {
        return this.autoFocus;
    }

    public final Boolean getAutopush() {
        return this.autopush;
    }

    public final boolean getBackgroundMute() {
        return this.backgroundMute;
    }

    public final int getBeauty() {
        return this.beauty;
    }

    public final String getBeautyStyle() {
        return this.beautyStyle;
    }

    public final String getDevicePosition() {
        return this.devicePosition;
    }

    public final boolean getEnableAgc() {
        return this.enableAgc;
    }

    public final boolean getEnableAns() {
        return this.enableAns;
    }

    public final Boolean getEnableCamera() {
        return this.enableCamera;
    }

    public final Boolean getEnableMic() {
        return this.enableMic;
    }

    public final String getFilter() {
        return this.filter;
    }

    public final Boolean getHide() {
        return this.hide;
    }

    public final boolean getLocalMirror() {
        return this.localMirror;
    }

    public final int getMaxBitrate() {
        return this.maxBitrate;
    }

    public final int getMinBitrate() {
        return this.minBitrate;
    }

    public final boolean getMirror() {
        return this.mirror;
    }

    public final String getMode() {
        return this.mode;
    }

    public final Boolean getMuted() {
        return this.muted;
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

    public final boolean getRemoteMirror() {
        return this.remoteMirror;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public final String getWaitingImage() {
        return this.waitingImage;
    }

    public final String getWaitingImageHash() {
        return this.waitingImageHash;
    }

    public final int getWhiteness() {
        return this.whiteness;
    }

    public final boolean getZoom() {
        return this.zoom;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v32, types: [int] */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v35, types: [int] */
    /* JADX WARN: Type inference failed for: r2v40, types: [int] */
    /* JADX WARN: Type inference failed for: r2v42, types: [int] */
    /* JADX WARN: Type inference failed for: r2v44, types: [int] */
    /* JADX WARN: Type inference failed for: r2v46, types: [int] */
    /* JADX WARN: Type inference failed for: r2v52, types: [int] */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        String str = this.url;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.mode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.autopush;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.muted;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.enableCamera;
        int iHashCode5 = (iHashCode4 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        Boolean bool4 = this.autoFocus;
        int iHashCode6 = (iHashCode5 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
        String str3 = this.orientation;
        int iHashCode7 = (((((iHashCode6 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.beauty) * 31) + this.whiteness) * 31;
        String str4 = this.aspect;
        int iHashCode8 = (((((iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.minBitrate) * 31) + this.maxBitrate) * 31;
        String str5 = this.audioQuality;
        int iHashCode9 = (iHashCode8 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.waitingImage;
        int iHashCode10 = (iHashCode9 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.waitingImageHash;
        int iHashCode11 = (iHashCode10 + (str7 != null ? str7.hashCode() : 0)) * 31;
        boolean z = this.zoom;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i = (iHashCode11 + r2) * 31;
        String str8 = this.devicePosition;
        int iHashCode12 = (i + (str8 != null ? str8.hashCode() : 0)) * 31;
        boolean z2 = this.backgroundMute;
        ?? r3 = z2;
        if (z2) {
            r3 = 1;
        }
        int i2 = (iHashCode12 + r3) * 31;
        boolean z3 = this.mirror;
        ?? r4 = z3;
        if (z3) {
            r4 = 1;
        }
        int i3 = (i2 + r4) * 31;
        boolean z4 = this.remoteMirror;
        ?? r5 = z4;
        if (z4) {
            r5 = 1;
        }
        int i4 = (i3 + r5) * 31;
        boolean z5 = this.localMirror;
        ?? r6 = z5;
        if (z5) {
            r6 = 1;
        }
        int i5 = (((i4 + r6) * 31) + this.audioReverbType) * 31;
        Boolean bool5 = this.enableMic;
        int iHashCode13 = (i5 + (bool5 != null ? bool5.hashCode() : 0)) * 31;
        boolean z6 = this.enableAgc;
        ?? r7 = z6;
        if (z6) {
            r7 = 1;
        }
        int i6 = (iHashCode13 + r7) * 31;
        boolean z7 = this.enableAns;
        int i7 = (i6 + (z7 ? 1 : z7)) * 31;
        String str9 = this.audioVolumeType;
        int iHashCode14 = (((((i7 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.videoWidth) * 31) + this.videoHeight) * 31;
        String str10 = this.beautyStyle;
        int iHashCode15 = (iHashCode14 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.filter;
        int iHashCode16 = (iHashCode15 + (str11 != null ? str11.hashCode() : 0)) * 31;
        List<String> list = this.pictureInPictureMode;
        int iHashCode17 = (iHashCode16 + (list != null ? list.hashCode() : 0)) * 31;
        Boolean bool6 = this.hide;
        int iHashCode18 = (iHashCode17 + (bool6 != null ? bool6.hashCode() : 0)) * 31;
        String str12 = this.oem;
        return iHashCode18 + (str12 != null ? str12.hashCode() : 0);
    }

    public final boolean isPopMode() {
        List<String> list = this.pictureInPictureMode;
        return Intrinsics.areEqual((Object) (list != null ? Boolean.valueOf(list.contains("pop")) : null), (Object) true);
    }

    public final boolean isPushMode() {
        List<String> list = this.pictureInPictureMode;
        return Intrinsics.areEqual((Object) (list != null ? Boolean.valueOf(list.contains("push")) : null), (Object) true);
    }

    public final void setAspect(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.aspect = str;
    }

    public final void setAutoFocus(Boolean bool) {
        this.autoFocus = bool;
    }

    public final void setAutopush(Boolean bool) {
        this.autopush = bool;
    }

    public final void setDevicePosition(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.devicePosition = str;
    }

    public final void setEnableCamera(Boolean bool) {
        this.enableCamera = bool;
    }

    public final void setEnableMic(Boolean bool) {
        this.enableMic = bool;
    }

    public final void setMode(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.mode = str;
    }

    public final void setMuted(Boolean bool) {
        this.muted = bool;
    }

    public final void setOem(String str) {
        this.oem = str;
    }

    public final void setPictureInPictureMode(List<String> list) {
        this.pictureInPictureMode = list;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public String toString() {
        return "LivePusherParams(url=" + this.url + ", mode=" + this.mode + ", autopush=" + this.autopush + ", muted=" + this.muted + ", enableCamera=" + this.enableCamera + ", autoFocus=" + this.autoFocus + ", orientation=" + this.orientation + ", beauty=" + this.beauty + ", whiteness=" + this.whiteness + ", aspect=" + this.aspect + ", minBitrate=" + this.minBitrate + ", maxBitrate=" + this.maxBitrate + ", audioQuality=" + this.audioQuality + ", waitingImage=" + this.waitingImage + ", waitingImageHash=" + this.waitingImageHash + ", zoom=" + this.zoom + ", devicePosition=" + this.devicePosition + ", backgroundMute=" + this.backgroundMute + ", mirror=" + this.mirror + ", remoteMirror=" + this.remoteMirror + ", localMirror=" + this.localMirror + ", audioReverbType=" + this.audioReverbType + ", enableMic=" + this.enableMic + ", enableAgc=" + this.enableAgc + ", enableAns=" + this.enableAns + ", audioVolumeType=" + this.audioVolumeType + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", beautyStyle=" + this.beautyStyle + ", filter=" + this.filter + ", pictureInPictureMode=" + this.pictureInPictureMode + ", hide=" + this.hide + ", oem=" + this.oem + ")";
    }

    public /* synthetic */ LivePusherParams(String str, String str2, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, String str3, int i, int i2, String str4, int i3, int i4, String str5, String str6, String str7, boolean z, String str8, boolean z2, boolean z3, boolean z4, boolean z5, int i5, Boolean bool5, boolean z6, boolean z7, String str9, int i6, int i7, String str10, String str11, List list, Boolean bool6, String str12, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, bool, bool2, bool3, bool4, str3, i, i2, (i8 & 512) != 0 ? ImageEditeActivity.EDITE_FIXED_SIZE_9X16 : str4, i3, i4, str5, str6, str7, z, (i8 & 65536) != 0 ? CameraParams.DEVICE_POSITION_FACING_FRONT : str8, z2, z3, z4, z5, i5, bool5, z6, z7, str9, i6, i7, str10, str11, list, bool6, str12);
    }
}

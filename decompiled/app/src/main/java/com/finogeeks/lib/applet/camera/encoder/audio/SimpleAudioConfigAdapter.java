package com.finogeeks.lib.applet.camera.encoder.audio;

import android.media.MediaCodecInfo;
import android.util.Range;
import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.d.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SimpleAudioConfigAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/finogeeks/lib/applet/camera/encoder/audio/SimpleAudioConfigAdapter;", "Lcom/finogeeks/lib/applet/camera/encoder/audio/AudioEncoder$OnConfigListener;", "Lorg/json/JSONObject;", "param", "<init>", "(Lorg/json/JSONObject;)V", "Landroid/media/MediaCodecInfo$AudioCapabilities;", "capabilities", "Lcom/finogeeks/lib/applet/camera/encoder/audio/AudioConfig;", "onConfig", "(Landroid/media/MediaCodecInfo$AudioCapabilities;)Lcom/finogeeks/lib/applet/camera/encoder/audio/AudioConfig;", "Lorg/json/JSONObject;", "getParam", "()Lorg/json/JSONObject;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class SimpleAudioConfigAdapter implements AudioEncoder.b {
    private final JSONObject a;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.e.d.d$a */
    /* JADX INFO: compiled from: SimpleAudioConfigAdapter.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public SimpleAudioConfigAdapter(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Override // com.finogeeks.lib.applet.camera.encoder.audio.AudioEncoder.b
    public b a(MediaCodecInfo.AudioCapabilities capabilities) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkParameterIsNotNull(capabilities, "capabilities");
        JSONObject jSONObject = this.a;
        int iOptInt = 64000;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("audioBitrate", 64000);
        }
        Range<Integer> bitrateRange = capabilities.getBitrateRange();
        Integer bitrate = (Integer) bitrateRange.clamp(Integer.valueOf(iOptInt));
        FLog.d$default("SimpleAudioConfig", "onConfig:bitrateRange:" + bitrateRange + ",bitrate:" + bitrate, null, 4, null);
        Intrinsics.checkExpressionValueIsNotNull(bitrate, "bitrate");
        return new b(1, 44100, 1, bitrate.intValue());
    }
}

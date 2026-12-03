package com.finogeeks.lib.applet.externallib.wheel.sound;

import android.content.Context;
import android.media.SoundPool;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.wheel.e.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SoundHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR*\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/finogeeks/lib/applet/externallib/wheel/sound/SoundHelper;", "", "<init>", "()V", "Landroid/content/Context;", f.X, "", "resId", "", "load", "(Landroid/content/Context;I)V", "playSoundEffect", "release", "soundId", "I", "", "value", "soundPlayVolume", "F", "getSoundPlayVolume", "()F", "setSoundPlayVolume", "(F)V", "Landroid/media/SoundPool;", "soundPool", "Landroid/media/SoundPool;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class SoundHelper {
    public static final a d = new a(null);
    private final SoundPool a;
    private int b;
    private float c;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.externallib.wheel.e.a$a */
    /* JADX INFO: compiled from: SoundHelper.kt */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final SoundHelper a() {
            return new SoundHelper(null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private SoundHelper() {
        SoundPool soundPoolBuild = new SoundPool.Builder().build();
        Intrinsics.checkExpressionValueIsNotNull(soundPoolBuild, "SoundPool.Builder().build()");
        this.a = soundPoolBuild;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getC() {
        return this.c;
    }

    public final void b() {
        int i = this.b;
        if (i != 0) {
            SoundPool soundPool = this.a;
            float f = this.c;
            soundPool.play(i, f, f, 1, 0, 1.0f);
        }
    }

    public final void c() {
        this.a.release();
    }

    public final void a(float f) {
        this.c = Math.min(1.0f, Math.max(f, 0.0f));
    }

    public final void a(Context context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.b = this.a.load(context, i, 1);
    }

    public /* synthetic */ SoundHelper(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

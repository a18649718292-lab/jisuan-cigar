package com.finogeeks.lib.applet.f.a.p005a;

import android.app.Activity;
import com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.ui.EasyCameraActivity;
import com.finogeeks.lib.applet.main.IntentsKt;
import com.huawei.hms.network.embedded.q2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.f.a.a.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: EasyPhotosRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bJ\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\tJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000eJ\u0018\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/finogeeks/lib/applet/externallib/easyphotos/easyphotos/EasyPhotosRequest;", "", q2.b, "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "setting", "Lcom/finogeeks/lib/applet/externallib/easyphotos/easyphotos/setting/Setting;", "kotlin.jvm.PlatformType", "captureType", "", "enableCameraTip", "", "initWithFrontCamera", "recordDuration", "", "recordingBitRate", "setStoredDirPath", "storedDirPath", "start", "", "appId", "requestCode", "startActivity", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class EasyPhotosRequest {
    private final com.finogeeks.lib.applet.f.a.p005a.b.a a;
    private final Activity b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.a.a.a$a */
    /* JADX INFO: compiled from: EasyPhotosRequest.kt */
    static final class a implements EasyCameraActivity.d {
        final /* synthetic */ String b;
        final /* synthetic */ int c;

        a(String str, int i) {
            this.b = str;
            this.c = i;
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.ui.EasyCameraActivity.d
        public final void a() {
            EasyPhotosRequest.this.b(this.b, this.c);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.f.a.a.a$b */
    /* JADX INFO: compiled from: EasyPhotosRequest.kt */
    static final class b implements EasyCameraActivity.d {
        public static final b a = new b();

        b() {
        }

        @Override // com.finogeeks.lib.applet.externallib.easyphotos.easyphotos.ui.EasyCameraActivity.d
        public final void a() {
        }
    }

    public EasyPhotosRequest(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        this.b = activity;
        this.a = com.finogeeks.lib.applet.f.a.p005a.b.a.b(activity);
    }

    public final EasyPhotosRequest b(String storedDirPath) {
        Intrinsics.checkParameterIsNotNull(storedDirPath, "storedDirPath");
        this.a.f = storedDirPath;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str, int i) {
        this.a.a(this.b);
        this.b.startActivityForResult(IntentsKt.a(this.b, str), i);
    }

    public final EasyPhotosRequest a(String captureType) {
        Intrinsics.checkParameterIsNotNull(captureType, "captureType");
        this.a.a = captureType;
        return this;
    }

    public final EasyPhotosRequest a(int i) {
        this.a.b = i;
        return this;
    }

    public final EasyPhotosRequest a(boolean z) {
        this.a.e = z;
        return this;
    }

    public final void a(String appId, int i) {
        Intrinsics.checkParameterIsNotNull(appId, "appId");
        if (EasyCameraActivity.c()) {
            EasyCameraActivity.a(new a(appId, i));
        } else {
            EasyCameraActivity.a(b.a);
            b(appId, i);
        }
    }
}

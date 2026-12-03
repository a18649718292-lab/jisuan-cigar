package com.finogeeks.lib.applet.camera.virtual;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.i.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IVirtualCamera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002)*J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H&¢\u0006\u0004\b\u0014\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00028\u00002\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH&¢\u0006\u0004\b \u0010\fR\u0014\u0010#\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u0005R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/finogeeks/lib/applet/camera/virtual/IVirtualCamera;", "ID", "", "", "isPaused", "()Z", "isPreviewing", "id", "isValidCameraId", "(Ljava/lang/Object;)Z", "", "pause", "()V", "resume", "", "flashMode", "setFlashMode", "(Ljava/lang/String;)V", "Landroid/graphics/SurfaceTexture;", "texture", "setPreview", "(Landroid/graphics/SurfaceTexture;)V", "Landroid/view/Surface;", "surface", "(Landroid/view/Surface;)V", "", "zoom", "setZoom", "(I)V", "config", "start", "(Ljava/lang/Object;Ljava/lang/Object;)V", "stop", "getCameraId", "()Ljava/lang/Object;", "cameraId", "isCameraIdValid", "Lcom/finogeeks/lib/applet/camera/virtual/IVirtualCamera$AvailableCameraIds;", "getSupportedCameraIds", "()Lcom/finogeeks/lib/applet/camera/virtual/IVirtualCamera$AvailableCameraIds;", "supportedCameraIds", "AvailableCameraIds", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public interface IVirtualCamera<ID> {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.i.a$a */
    /* JADX INFO: compiled from: IVirtualCamera.kt */
    public static final class a<ID> {
        private final ID a;
        private final ID b;

        public a(ID id, ID id2) {
            this.a = id;
            this.b = id2;
        }

        public final ID a() {
            return this.b;
        }

        public final ID b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.a, aVar.a) && Intrinsics.areEqual(this.b, aVar.b);
        }

        public int hashCode() {
            ID id = this.a;
            int iHashCode = (id != null ? id.hashCode() : 0) * 31;
            ID id2 = this.b;
            return iHashCode + (id2 != null ? id2.hashCode() : 0);
        }

        public String toString() {
            return "AvailableCameraIds(facingFront=" + this.a + ", facingBack=" + this.b + ")";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.i.a$b */
    /* JADX INFO: compiled from: IVirtualCamera.kt */
    public static final class b {
        static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.i.a$c */
    /* JADX INFO: compiled from: IVirtualCamera.kt */
    public static final class c {
        public static <ID> boolean a(IVirtualCamera<ID> iVirtualCamera) {
            return iVirtualCamera.a(iVirtualCamera.a());
        }

        public static <ID> boolean a(IVirtualCamera<ID> iVirtualCamera, ID id) {
            return Intrinsics.areEqual(iVirtualCamera.b().a(), id) || Intrinsics.areEqual(iVirtualCamera.b().b(), id);
        }
    }

    static {
        b bVar = b.a;
    }

    ID a();

    boolean a(ID id);

    a<ID> b();
}

package com.finogeeks.lib.applet.camera.realistic;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Display;
import android.view.Surface;
import android.view.WindowManager;
import com.finogeeks.lib.applet.camera.LightSensor;
import com.finogeeks.lib.applet.camera.encoder.AVEncoder;
import com.finogeeks.lib.applet.camera.encoder.audio.SimpleAudioConfigAdapter;
import com.finogeeks.lib.applet.camera.encoder.video.SimpleVideoConfigAdapter;
import com.finogeeks.lib.applet.camera.surface.CameraPreviewSurface;
import com.finogeeks.lib.applet.camera.surface.GLSurface;
import com.finogeeks.lib.applet.camera.surface.SharedSurface;
import com.finogeeks.lib.applet.camera.virtual.IVirtualCamera;
import com.finogeeks.lib.applet.camera.virtual.VirtualCamera1;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.z0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.zxing.Result;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.DebugKt;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: RealisticCamera1.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000õ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001s\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u009e\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u000bJ\u0017\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020!H\u0016¢\u0006\u0004\b&\u0010$J\u0019\u0010)\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\u0013H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J+\u00107\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u0001032\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108J+\u00109\u001a\u00020\t2\u0006\u00102\u001a\u00020\u00022\b\u00104\u001a\u0004\u0018\u0001032\b\u00106\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\b9\u00108J!\u0010>\u001a\u00020\t2\u0006\u0010;\u001a\u00020:2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\tH\u0002¢\u0006\u0004\b@\u0010\u000bJ\u000f\u0010A\u001a\u00020\tH\u0002¢\u0006\u0004\bA\u0010\u000bJ\u001f\u0010C\u001a\u00020\t2\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010BH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\tH\u0002¢\u0006\u0004\bE\u0010\u000bJ\u0017\u0010G\u001a\u00020\t2\u0006\u00106\u001a\u00020FH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\t2\u0006\u00102\u001a\u00020\u0002H\u0016¢\u0006\u0004\bI\u0010\u001fJ\u001d\u0010K\u001a\u00020\t2\f\u00106\u001a\b\u0012\u0004\u0012\u00020J0BH\u0016¢\u0006\u0004\bK\u0010DJ\u000f\u0010L\u001a\u00020\tH\u0002¢\u0006\u0004\bL\u0010\u000bJ\u0017\u0010M\u001a\u00020\t2\u0006\u00106\u001a\u00020FH\u0016¢\u0006\u0004\bM\u0010HR\u0014\u0010O\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u00102\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010UR\u001c\u0010X\u001a\n W*\u0004\u0018\u00010V0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010[\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020F0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010i\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010_R\u0016\u0010j\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u001b\u0010q\u001a\u00020l8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010bR\u0014\u0010t\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010v\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010\\R\u0018\u0010x\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010TR\u0018\u0010{\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0018\u0010}\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010hR\u001a\u0010\u0083\u0001\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\\R\u001b\u0010\u0084\u0001\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010bR\u0018\u0010\u0087\u0001\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010TR\u001a\u0010\u0088\u0001\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010hR\u001a\u0010\u0089\u0001\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010yR)\u0010\u008b\u0001\u001a\u0002032\u0007\u0010\u008a\u0001\u001a\u0002038\u0016@RX\u0096.¢\u0006\u000f\n\u0005\b\u008b\u0001\u0010~\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001e\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020\u00020\u008e\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010\u0092\u0001R\u001e\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\u00130\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R \u0010\u009d\u0001\u001a\u00030\u0099\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u009a\u0001\u0010n\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006\u009f\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/camera/realistic/RealisticCamera1;", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera;", "", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Lcom/finogeeks/lib/applet/camera/SurfaceProvider;", "surfaceProvider", "<init>", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/camera/SurfaceProvider;)V", "", "pause", "()V", "resume", "stop", "applyStatus", "flashOff", "flashOn", "flashOnIfNeed", "id", "", "getTag", "(I)Ljava/lang/Object;", "", "hasFrameSubscriptions", "()Z", "isPaused", "isPreviewing", "isRecording", "isScanMode", "isScanning", "removeTag", "(I)V", "restart", "", "flashMode", "setFlashMode", "(Ljava/lang/String;)V", "frameSize", "setFrameSize", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnScanListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setScanListener", "(Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnScanListener;)V", "tag", "setTag", "(ILjava/lang/Object;)V", "", "zoom", "setZoom", "(F)F", "cameraId", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$CameraStatus;", "startStatus", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnStartCallback;", "callback", "start", "(ILcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$CameraStatus;Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnStartCallback;)V", "startInternal", "Ljava/io/File;", "output", "Lorg/json/JSONObject;", "param", "startRecord", "(Ljava/io/File;Lorg/json/JSONObject;)V", "startScan", "stopFraming", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnTakenCallback;", "stopRecord", "(Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnTakenCallback;)V", "stopScan", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnFrameCallback;", "subscribeFrame", "(Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnFrameCallback;)V", "switchTo", "Landroid/graphics/Bitmap;", "takePhoto", "unsubscribeAllFrame", "unsubscribeFrame", "Lcom/finogeeks/lib/applet/camera/encoder/AVEncoder;", "avEncoder", "Lcom/finogeeks/lib/applet/camera/encoder/AVEncoder;", "getCameraId", "()Ljava/lang/Integer;", "cameraIdBeforeRestart", "I", "Landroid/content/Context;", "Landroid/view/Display;", "kotlin.jvm.PlatformType", "display", "Landroid/view/Display;", "Landroid/os/Handler;", "eventHandler", "Landroid/os/Handler;", "", "frameCache", "[B", "Landroid/media/ImageReader;", "frameReader", "Landroid/media/ImageReader;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "frameSubscriptions", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/finogeeks/lib/applet/camera/surface/SharedSurface;", "frameSurface", "Lcom/finogeeks/lib/applet/camera/surface/SharedSurface;", "frameTransCache", "isFlashOn", "Z", "Lcom/finogeeks/lib/applet/camera/LightSensor;", "lightSensor$delegate", "Lkotlin/Lazy;", "getLightSensor", "()Lcom/finogeeks/lib/applet/camera/LightSensor;", "lightSensor", "oldScanReader", "com/finogeeks/lib/applet/camera/realistic/RealisticCamera1$onConfigListener$1", "onConfigListener", "Lcom/finogeeks/lib/applet/camera/realistic/RealisticCamera1$onConfigListener$1;", "onFrameHandler", "Landroid/os/HandlerThread;", "onFrameThread", "Landroid/os/HandlerThread;", "pendingCameraId", "pendingStartCallback", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnStartCallback;", "pendingStartStatus", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$CameraStatus;", "Lcom/finogeeks/lib/applet/camera/surface/CameraPreviewSurface;", "previewSurface", "Lcom/finogeeks/lib/applet/camera/surface/CameraPreviewSurface;", "recordSurface", "scanHandler", "scanListener", "Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$OnScanListener;", "scanReader", "scanStartRetryTimes", "scanSurface", "scanThread", "<set-?>", "status", "getStatus", "()Lcom/finogeeks/lib/applet/camera/realistic/IRealisticCamera$CameraStatus;", "Lcom/finogeeks/lib/applet/camera/virtual/IVirtualCamera$AvailableCameraIds;", "getSupportedCameraIds", "()Lcom/finogeeks/lib/applet/camera/virtual/IVirtualCamera$AvailableCameraIds;", "supportedCameraIds", "Lcom/finogeeks/lib/applet/camera/SurfaceProvider;", "Landroid/util/SparseArray;", "tags", "Landroid/util/SparseArray;", "Lcom/finogeeks/lib/applet/camera/virtual/VirtualCamera1;", "vCamera", "Lcom/finogeeks/lib/applet/camera/virtual/VirtualCamera1;", "Lcom/finogeeks/lib/applet/camera/realistic/ZXingDecoder;", "zXingDecoder$delegate", "getZXingDecoder", "()Lcom/finogeeks/lib/applet/camera/realistic/ZXingDecoder;", "zXingDecoder", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class RealisticCamera1 implements IRealisticCamera<Integer> {
    static final /* synthetic */ KProperty[] G = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RealisticCamera1.class), "zXingDecoder", "getZXingDecoder()Lcom/finogeeks/lib/applet/camera/realistic/ZXingDecoder;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RealisticCamera1.class), "lightSensor", "getLightSensor()Lcom/finogeeks/lib/applet/camera/LightSensor;"))};
    private int A;
    private int B;
    private IRealisticCamera.a C;
    private IRealisticCamera.f D;
    private final Context E;
    private final com.finogeeks.lib.applet.camera.c F;
    private final Display a;
    private CameraPreviewSurface b;
    private SharedSurface c;
    private final AVEncoder d;
    private final VirtualCamera1 e;
    private IRealisticCamera.a f;
    private HandlerThread g;
    private Handler h;
    private final CopyOnWriteArrayList<IRealisticCamera.d> i;
    private ImageReader j;
    private SharedSurface k;
    private byte[] l;
    private byte[] m;
    private IRealisticCamera.e n;
    private HandlerThread o;
    private Handler p;
    private ImageReader q;
    private int r;
    private ImageReader s;
    private SharedSurface t;
    private final Lazy u;
    private final Lazy v;
    private boolean w;
    private final Handler x;
    private final SparseArray<Object> y;
    private final d z;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$a */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$b */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    public static final class b implements LightSensor.a {
        b() {
        }

        @Override // com.finogeeks.lib.applet.camera.LightSensor.a
        public void a(boolean z, float f) {
            if (z) {
                RealisticCamera1.this.m();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$c */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    static final class c extends Lambda implements Function0<LightSensor> {
        c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final LightSensor invoke() {
            return new LightSensor(RealisticCamera1.this.E, 50);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$d */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    public static final class d implements VirtualCamera1.b {
        d() {
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:41:0x0135  */
        /* JADX WARN: Code duplicated, block: B:42:0x0138  */
        /* JADX WARN: Code duplicated, block: B:44:0x0140  */
        /* JADX WARN: Code duplicated, block: B:47:0x0152  */
        @Override // com.finogeeks.lib.applet.camera.virtual.VirtualCamera1.b
        public void a(Camera.Parameters parameters) {
            int iMin;
            int iMin2;
            int i;
            CameraPreviewSurface cameraPreviewSurface;
            CameraPreviewSurface cameraPreviewSurface2;
            Intrinsics.checkParameterIsNotNull(parameters, "parameters");
            RealisticCamera1.this.d().a(parameters.getMaxZoom());
            parameters.setZoom(RealisticCamera1.this.d().getB());
            parameters.setPreviewFormat(17);
            z0 size = RealisticCamera1.this.F.getSize();
            Display display = RealisticCamera1.this.a;
            Intrinsics.checkExpressionValueIsNotNull(display, "display");
            int iA = com.finogeeks.lib.applet.camera.h.a.a(display, RealisticCamera1.this.a().intValue());
            List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
            Intrinsics.checkExpressionValueIsNotNull(supportedPreviewSizes, "parameters.supportedPreviewSizes");
            Camera.Size sizeA = com.finogeeks.lib.applet.camera.h.c.a(iA, supportedPreviewSizes, size.c().intValue(), size.b().intValue(), RealisticCamera1.this.d().getC());
            parameters.setPreviewSize(sizeA.width, sizeA.height);
            List<Integer> supportedPreviewFrameRates = parameters.getSupportedPreviewFrameRates();
            Intrinsics.checkExpressionValueIsNotNull(supportedPreviewFrameRates, "parameters.supportedPreviewFrameRates");
            Object objMax = CollectionsKt.max((Iterable) supportedPreviewFrameRates);
            if (objMax == null) {
                Intrinsics.throwNpe();
            }
            parameters.setPreviewFrameRate(((Number) objMax).intValue());
            if (iA == 90 || iA == 270) {
                iMin = sizeA.height;
                iMin2 = sizeA.width;
            } else {
                iMin = sizeA.width;
                iMin2 = sizeA.height;
            }
            String c = RealisticCamera1.this.d().getC();
            int iHashCode = c.hashCode();
            if (iHashCode != 107348) {
                if (iHashCode == 3202466 && c.equals("high")) {
                    i = 1080;
                } else {
                    i = 720;
                }
            } else if (c.equals("low")) {
                i = 480;
            } else {
                i = 720;
            }
            double d = iMin;
            double d2 = iMin2;
            double d3 = d / d2;
            double dIntValue = ((double) size.c().intValue()) / ((double) size.b().intValue());
            if (d3 > dIntValue) {
                iMin = Math.min((int) (d2 * dIntValue), iMin);
                if (iMin > i) {
                    iMin2 = (int) (((double) i) / dIntValue);
                    iMin = i;
                }
            } else {
                iMin2 = Math.min((int) (d / dIntValue), iMin2);
                if (iMin2 > i) {
                    iMin = (int) (((double) i) * dIntValue);
                    iMin2 = i;
                }
            }
            RealisticCamera1.this.F.a(iMin, iMin2);
            Display display2 = RealisticCamera1.this.a;
            Intrinsics.checkExpressionValueIsNotNull(display2, "display");
            int rotation = display2.getRotation();
            if (rotation == 0) {
                cameraPreviewSurface = RealisticCamera1.this.b;
                if (cameraPreviewSurface != null) {
                    cameraPreviewSurface.a(sizeA.height, sizeA.width);
                }
            } else if (rotation == 1) {
                cameraPreviewSurface2 = RealisticCamera1.this.b;
                if (cameraPreviewSurface2 != null) {
                    cameraPreviewSurface2.a(sizeA.width, sizeA.height);
                }
            } else if (rotation == 2) {
                cameraPreviewSurface = RealisticCamera1.this.b;
                if (cameraPreviewSurface != null) {
                    cameraPreviewSurface.a(sizeA.height, sizeA.width);
                }
            } else if (rotation == 3) {
                cameraPreviewSurface2 = RealisticCamera1.this.b;
                if (cameraPreviewSurface2 != null) {
                    cameraPreviewSurface2.a(sizeA.width, sizeA.height);
                }
            }
            CameraPreviewSurface cameraPreviewSurface3 = RealisticCamera1.this.b;
            if (cameraPreviewSurface3 != null) {
                cameraPreviewSurface3.b(size.c().intValue(), size.b().intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$e */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/finogeeks/lib/applet/camera/surface/GLSurface;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function1<GLSurface, Unit> {
        final /* synthetic */ int c;
        final /* synthetic */ IRealisticCamera.f d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$e$a */
        /* JADX INFO: compiled from: RealisticCamera1.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar = e.this;
                IRealisticCamera.f fVar = eVar.d;
                if (fVar != null) {
                    fVar.a(RealisticCamera1.this.d());
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(int i, IRealisticCamera.f fVar) {
            super(1);
            this.c = i;
            this.d = fVar;
        }

        public final void a(GLSurface receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            VirtualCamera1 virtualCamera1 = RealisticCamera1.this.e;
            CameraPreviewSurface cameraPreviewSurface = RealisticCamera1.this.b;
            SurfaceTexture m = cameraPreviewSurface != null ? cameraPreviewSurface.getM() : null;
            if (m == null) {
                Intrinsics.throwNpe();
            }
            virtualCamera1.a(m);
            RealisticCamera1.this.e.a(this.c, (Object) RealisticCamera1.this.z);
            RealisticCamera1.this.k();
            RealisticCamera1.this.x.post(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GLSurface gLSurface) {
            a(gLSurface);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$f */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "encoder", "Lcom/finogeeks/lib/applet/camera/encoder/AVEncoder;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class f extends Lambda implements Function1<AVEncoder, Unit> {
        final /* synthetic */ File c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$f$a */
        /* JADX INFO: compiled from: RealisticCamera1.kt */
        static final class a extends Lambda implements Function1<Surface, Unit> {
            a() {
                super(1);
            }

            public final void a(Surface inputSurface) {
                Intrinsics.checkParameterIsNotNull(inputSurface, "inputSurface");
                RealisticCamera1.this.c = new SharedSurface(inputSurface);
                SharedSurface sharedSurface = RealisticCamera1.this.c;
                if (sharedSurface != null) {
                    CameraPreviewSurface cameraPreviewSurface = RealisticCamera1.this.b;
                    if (cameraPreviewSurface == null) {
                        Intrinsics.throwNpe();
                    }
                    sharedSurface.a(cameraPreviewSurface, RealisticCamera1.this.F.getOutputSize());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Surface surface) {
                a(surface);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(File file) {
            super(1);
            this.c = file;
        }

        public final void a(AVEncoder encoder) {
            Intrinsics.checkParameterIsNotNull(encoder, "encoder");
            RealisticCamera1.this.n();
            encoder.a(this.c, new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AVEncoder aVEncoder) {
            a(aVEncoder);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$g */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    public static final class g extends HandlerThread {
        g(String str) {
            super(str);
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            ImageReader imageReader = RealisticCamera1.this.s;
            if (imageReader != null) {
                imageReader.close();
            }
            RealisticCamera1.this.s = null;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$h */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    static final class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RealisticCamera1.this.r++;
            RealisticCamera1.this.q();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$i */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"com/finogeeks/lib/applet/camera/realistic/RealisticCamera1$startScan$3", "Landroid/media/ImageReader$OnImageAvailableListener;", "argbPixels", "", "getArgbPixels", "()[I", "byteCache", "", "getByteCache", "()[B", "setByteCache", "([B)V", "onImageAvailable", "", "reader", "Landroid/media/ImageReader;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class i implements ImageReader.OnImageAvailableListener {
        private final int[] a;
        private byte[] b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$i$a */
        /* JADX INFO: compiled from: RealisticCamera1.kt */
        static final class a implements Runnable {
            final /* synthetic */ Result c;

            a(Result result) {
                this.c = result;
            }

            @Override // java.lang.Runnable
            public final void run() {
                IRealisticCamera.e eVar = RealisticCamera1.this.n;
                if (eVar != null) {
                    eVar.a(this.c);
                }
            }
        }

        i(z0 z0Var) {
            this.a = new int[z0Var.c().intValue() * z0Var.b().intValue()];
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader reader) {
            Image imageAcquireNextImage;
            if (!RealisticCamera1.this.j() || reader == null || (imageAcquireNextImage = reader.acquireNextImage()) == null) {
                return;
            }
            try {
                if (this.b == null) {
                    Image.Plane plane = imageAcquireNextImage.getPlanes()[0];
                    Intrinsics.checkExpressionValueIsNotNull(plane, "image.planes[0]");
                    this.b = new byte[plane.getBuffer().remaining()];
                }
                com.finogeeks.lib.applet.camera.h.b.a(imageAcquireNextImage, this.a, this.b);
                Result resultA = RealisticCamera1.this.p().a(imageAcquireNextImage.getWidth(), imageAcquireNextImage.getHeight(), this.a);
                if (resultA != null) {
                    RealisticCamera1.this.x.post(new a(resultA));
                }
                imageAcquireNextImage.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$j */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class j extends Lambda implements Function1<File, Unit> {
        final /* synthetic */ IRealisticCamera.g c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$j$a */
        /* JADX INFO: compiled from: RealisticCamera1.kt */
        static final class a implements Runnable {
            final /* synthetic */ File c;

            a(File file) {
                this.c = file;
            }

            @Override // java.lang.Runnable
            public final void run() {
                IRealisticCamera.g gVar = j.this.c;
                if (gVar != null) {
                    gVar.a(this.c);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(IRealisticCamera.g gVar) {
            super(1);
            this.c = gVar;
        }

        public final void a(File it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            RealisticCamera1.this.x.post(new a(it));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(File file) {
            a(file);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$k */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "reader", "Landroid/media/ImageReader;", "kotlin.jvm.PlatformType", "onImageAvailable"}, k = 3, mv = {1, 1, 16})
    static final class k implements ImageReader.OnImageAvailableListener {
        final /* synthetic */ z0 b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$k$a */
        /* JADX INFO: compiled from: RealisticCamera1.kt */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                for (IRealisticCamera.d dVar : RealisticCamera1.this.i) {
                    RealisticCamera1 realisticCamera1 = RealisticCamera1.this;
                    byte[] bArr = realisticCamera1.l;
                    if (bArr == null) {
                        Intrinsics.throwNpe();
                    }
                    dVar.a(realisticCamera1, bArr, k.this.b.c().intValue(), k.this.b.b().intValue());
                }
            }
        }

        k(z0 z0Var) {
            this.b = z0Var;
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public final void onImageAvailable(ImageReader imageReader) {
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            if (imageAcquireNextImage != null) {
                try {
                    if (RealisticCamera1.this.m == null) {
                        RealisticCamera1 realisticCamera1 = RealisticCamera1.this;
                        Image.Plane plane = imageAcquireNextImage.getPlanes()[0];
                        Intrinsics.checkExpressionValueIsNotNull(plane, "image.planes[0]");
                        realisticCamera1.m = new byte[plane.getBuffer().limit()];
                    }
                    byte[] bArr = RealisticCamera1.this.l;
                    if (bArr == null) {
                        Intrinsics.throwNpe();
                    }
                    com.finogeeks.lib.applet.camera.h.b.a(imageAcquireNextImage, bArr, RealisticCamera1.this.m);
                    RealisticCamera1.this.x.post(new a());
                    imageAcquireNextImage.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$l */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "reader", "Landroid/media/ImageReader;", "kotlin.jvm.PlatformType", "onImageAvailable"}, k = 3, mv = {1, 1, 16})
    static final class l implements ImageReader.OnImageAvailableListener {
        final /* synthetic */ SharedSurface b;
        final /* synthetic */ IRealisticCamera.g c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$l$a */
        /* JADX INFO: compiled from: RealisticCamera1.kt */
        static final class a implements Runnable {
            final /* synthetic */ Bitmap c;

            a(Bitmap bitmap) {
                this.c = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                l.this.c.a(this.c);
                this.c.recycle();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$l$b */
        /* JADX INFO: compiled from: RealisticCamera1.kt */
        static final class b implements Runnable {
            final /* synthetic */ Throwable c;

            b(Throwable th) {
                this.c = th;
            }

            @Override // java.lang.Runnable
            public final void run() {
                l.this.c.a(this.c);
            }
        }

        l(SharedSurface sharedSurface, IRealisticCamera.g gVar) {
            this.b = sharedSurface;
            this.c = gVar;
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public final void onImageAvailable(ImageReader imageReader) {
            Image imageAcquireNextImage;
            try {
                imageAcquireNextImage = imageReader.acquireNextImage();
                if (imageAcquireNextImage == null) {
                    this.b.a();
                    imageReader.close();
                    RealisticCamera1.this.l();
                    return;
                }
                try {
                    Bitmap bitmapB = com.finogeeks.lib.applet.camera.h.b.b(imageAcquireNextImage);
                    this.b.a();
                    if (imageAcquireNextImage != null) {
                        imageAcquireNextImage.close();
                    }
                    imageReader.close();
                    RealisticCamera1.this.l();
                    RealisticCamera1.this.x.post(new a(bitmapB));
                } catch (Throwable th) {
                    th = th;
                    try {
                        th.printStackTrace();
                        RealisticCamera1.this.x.post(new b(th));
                    } finally {
                        this.b.a();
                        if (imageAcquireNextImage != null) {
                            imageAcquireNextImage.close();
                        }
                        imageReader.close();
                        RealisticCamera1.this.l();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                imageAcquireNextImage = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.b.f.c$m */
    /* JADX INFO: compiled from: RealisticCamera1.kt */
    static final class m extends Lambda implements Function0<com.finogeeks.lib.applet.camera.realistic.d> {
        public static final m b = new m();

        m() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final com.finogeeks.lib.applet.camera.realistic.d invoke() {
            return new com.finogeeks.lib.applet.camera.realistic.d(true, true);
        }
    }

    static {
        new a(null);
    }

    public RealisticCamera1(Context context, com.finogeeks.lib.applet.camera.c surfaceProvider) {
        Handler handler;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(surfaceProvider, "surfaceProvider");
        this.E = context;
        this.F = surfaceProvider;
        Object systemService = context.getSystemService("window");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
        }
        this.a = ((WindowManager) systemService).getDefaultDisplay();
        this.d = new AVEncoder();
        this.e = new VirtualCamera1(context);
        this.i = new CopyOnWriteArrayList<>();
        this.u = LazyKt.lazy(m.b);
        this.v = LazyKt.lazy(new c());
        if (Looper.myLooper() == null) {
            handler = new Handler(Looper.getMainLooper());
        } else {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                Intrinsics.throwNpe();
            }
            handler = new Handler(looperMyLooper);
        }
        this.x = handler;
        this.y = new SparseArray<>();
        this.z = new d();
        this.A = -1;
        this.B = -1;
    }

    private final LightSensor o() {
        Lazy lazy = this.v;
        KProperty kProperty = G[1];
        return (LightSensor) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.finogeeks.lib.applet.camera.realistic.d p() {
        Lazy lazy = this.u;
        KProperty kProperty = G[0];
        return (com.finogeeks.lib.applet.camera.realistic.d) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public boolean isStarted() {
        return IRealisticCamera.c.a(this);
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public void pause() {
        if (j()) {
            s();
        }
        if (f()) {
            a((IRealisticCamera.g<File>) null);
        }
        if (i()) {
            t();
        }
        this.e.f();
        if (this.w) {
            l();
        }
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public void resume() {
        if (c()) {
            if (this.e.c()) {
                this.e.g();
                k();
            } else if (this.e.a(Integer.valueOf(this.B))) {
                b(this.B, this.C, this.D);
                this.B = -1;
                this.C = null;
                this.D = null;
            }
        }
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public void stop() {
        if (this.w) {
            l();
        }
        if (f()) {
            a((IRealisticCamera.g<File>) null);
        }
        if (j()) {
            s();
            this.n = null;
        }
        if (i()) {
            t();
        }
        this.e.h();
        CameraPreviewSurface cameraPreviewSurface = this.b;
        if (cameraPreviewSurface != null) {
            cameraPreviewSurface.f();
        }
        this.b = null;
        HandlerThread handlerThread = this.g;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        this.g = null;
        this.h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        b(d().getE());
        if (d().h()) {
            q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        if (this.w) {
            this.e.a(DebugKt.DEBUG_PROPERTY_VALUE_OFF);
            this.w = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        if (this.w) {
            return;
        }
        this.e.a("torch");
        this.w = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        String e2 = d().getE();
        int iHashCode = e2.hashCode();
        if (iHashCode != 3551) {
            if (iHashCode == 3005871) {
                if (e2.equals("auto")) {
                    o().a(new b());
                    return;
                }
                return;
            } else if (iHashCode != 110547964 || !e2.equals("torch")) {
                return;
            }
        } else if (!e2.equals(DebugKt.DEBUG_PROPERTY_VALUE_ON)) {
            return;
        }
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q() {
        if (!d().h()) {
            FLog.e$default("RealisticCamera1", "startScan reject not scan mode", null, 4, null);
            return;
        }
        if (!g()) {
            FLog.e$default("RealisticCamera1", "startScan reject not previewing", null, 4, null);
            return;
        }
        if (j()) {
            FLog.e$default("RealisticCamera1", "startScan reject scanning", null, 4, null);
            return;
        }
        if (this.o == null) {
            g gVar = new g("scan-decode");
            this.o = gVar;
            gVar.start();
            HandlerThread handlerThread = this.o;
            if (handlerThread == null) {
                Intrinsics.throwNpe();
            }
            this.p = new Handler(handlerThread.getLooper());
        }
        z0 size = this.F.getSize();
        if (size.d()) {
            if (this.r >= 10) {
                FLog.e$default("RealisticCamera1", "startScan reject view size 0", null, 4, null);
                this.r = 0;
                return;
            } else {
                Handler handler = this.p;
                if (handler != null) {
                    handler.post(new h());
                    return;
                }
                return;
            }
        }
        this.r = 0;
        if (this.q == null) {
            this.q = ImageReader.newInstance(size.c().intValue(), size.b().intValue(), 1, 1);
        }
        ImageReader imageReader = this.q;
        if (imageReader == null) {
            Intrinsics.throwNpe();
        }
        Surface surface = imageReader.getSurface();
        Intrinsics.checkExpressionValueIsNotNull(surface, "scanReader!!.surface");
        this.t = new SharedSurface(surface);
        ImageReader imageReader2 = this.q;
        if (imageReader2 != null) {
            i iVar = new i(size);
            Handler handler2 = this.p;
            if (handler2 == null) {
                Intrinsics.throwNpe();
            }
            imageReader2.setOnImageAvailableListener(iVar, handler2);
        }
        SharedSurface sharedSurface = this.t;
        if (sharedSurface != null) {
            CameraPreviewSurface cameraPreviewSurface = this.b;
            if (cameraPreviewSurface == null) {
                Intrinsics.throwNpe();
            }
            SharedSurface.a(sharedSurface, cameraPreviewSurface, null, 2, null);
        }
    }

    private final void r() {
        SharedSurface sharedSurface = this.k;
        if (sharedSurface != null) {
            sharedSurface.a();
        }
        this.k = null;
        ImageReader imageReader = this.j;
        if (imageReader != null) {
            imageReader.close();
        }
        this.j = null;
        this.m = null;
    }

    private final void s() {
        if (j()) {
            SharedSurface sharedSurface = this.t;
            if (sharedSurface != null) {
                sharedSurface.a();
            }
            this.t = null;
            ImageReader imageReader = this.q;
            if (imageReader != null) {
                imageReader.setOnImageAvailableListener(null, null);
            }
            this.s = this.q;
            this.q = null;
            HandlerThread handlerThread = this.o;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            this.o = null;
            this.p = null;
        }
    }

    private final void t() {
        this.i.clear();
        r();
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public IVirtualCamera.a<Integer> b() {
        return this.e.b();
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public boolean c() {
        return this.e.getG();
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public IRealisticCamera.a d() {
        IRealisticCamera.a aVar = this.f;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status");
        }
        return aVar;
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public void e() {
        if (isStarted()) {
            l();
            this.A = a().intValue();
            if (j()) {
                s();
            }
            this.e.h();
            this.e.a(this.A, (Object) this.z);
            k();
        }
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public boolean f() {
        return this.c != null;
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public boolean g() {
        return this.e.e();
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public boolean h() {
        return d().h();
    }

    public boolean i() {
        return !this.i.isEmpty();
    }

    public boolean j() {
        return this.t != null;
    }

    private final void b(int i2, IRealisticCamera.a aVar, IRealisticCamera.f fVar) {
        IRealisticCamera.a aVar2;
        if (aVar != null) {
            aVar2 = new IRealisticCamera.a(aVar.getC(), aVar.getD(), aVar.getE(), aVar.getF());
        } else {
            aVar2 = new IRealisticCamera.a(null, null, null, null, 15, null);
        }
        this.f = aVar2;
        CameraPreviewSurface cameraPreviewSurface = new CameraPreviewSurface(this.F.getSurface());
        this.b = cameraPreviewSurface;
        cameraPreviewSurface.e();
        CameraPreviewSurface cameraPreviewSurface2 = this.b;
        if (cameraPreviewSurface2 != null) {
            cameraPreviewSurface2.a(new e(i2, fVar));
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public Integer a() {
        return this.e.a();
    }

    public void a(int i2, IRealisticCamera.a aVar, IRealisticCamera.f fVar) {
        if (c()) {
            this.B = i2;
            this.C = aVar;
            this.D = fVar;
            return;
        }
        b(i2, aVar, fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return;
     */
    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "flashMode"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0)
            com.finogeeks.lib.applet.b.f.b$a r0 = r4.d()
            r0.a(r5)
            com.finogeeks.lib.applet.b.f.b$a r0 = r4.d()
            boolean r0 = r0.h()
            java.lang.String r1 = "torch"
            r2 = 110547964(0x696d3fc, float:5.673521E-35)
            if (r0 == 0) goto L3d
            int r0 = r5.hashCode()
            r3 = 3551(0xddf, float:4.976E-42)
            if (r0 == r3) goto L2d
            if (r0 == r2) goto L26
            goto L39
        L26:
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L39
            goto L35
        L2d:
            java.lang.String r0 = "on"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L39
        L35:
            r4.m()
            goto L51
        L39:
            r4.l()
            goto L51
        L3d:
            int r0 = r5.hashCode()
            if (r0 == r2) goto L44
            goto L4e
        L44:
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L4e
            r4.m()
            goto L51
        L4e:
            r4.l()
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.camera.realistic.RealisticCamera1.b(java.lang.String):void");
    }

    public void a(int i2) {
        if (a().intValue() == i2) {
            return;
        }
        l();
        this.e.h();
        this.e.a(i2, (Object) this.z);
        k();
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public float a(float f2) {
        int iA = d().a(f2);
        this.e.b(iA);
        return d().b(iA);
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public void b(IRealisticCamera.g<Bitmap> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        z0 z0VarA = d().a(this.E, this.F.getSize());
        ImageReader imageReaderNewInstance = ImageReader.newInstance(z0VarA.c().intValue(), z0VarA.b().intValue(), 1, 1);
        Intrinsics.checkExpressionValueIsNotNull(imageReaderNewInstance, "ImageReader.newInstance(…PixelFormat.RGBA_8888, 1)");
        Surface surface = imageReaderNewInstance.getSurface();
        Intrinsics.checkExpressionValueIsNotNull(surface, "imageReader.surface");
        SharedSurface sharedSurface = new SharedSurface(surface);
        n();
        CameraPreviewSurface cameraPreviewSurface = this.b;
        if (cameraPreviewSurface == null) {
            Intrinsics.throwNpe();
        }
        imageReaderNewInstance.setOnImageAvailableListener(new l(sharedSurface, callback), sharedSurface.a(cameraPreviewSurface, new z0(imageReaderNewInstance.getWidth(), imageReaderNewInstance.getHeight())));
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public void a(String frameSize) {
        Intrinsics.checkParameterIsNotNull(frameSize, "frameSize");
        d().b(frameSize);
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public void a(File output, JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(output, "output");
        this.d.a(new SimpleAudioConfigAdapter(jSONObject), new SimpleVideoConfigAdapter(this.F, 0, 2, null), new f(output));
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public void a(IRealisticCamera.g<File> gVar) {
        try {
            l();
            SharedSurface sharedSurface = this.c;
            if (sharedSurface != null) {
                sharedSurface.a();
            }
            this.c = null;
            this.d.a(new j(gVar));
        } catch (Throwable th) {
            if (gVar != null) {
                gVar.a(th);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public void b(IRealisticCamera.d callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.i.remove(callback);
        if (this.i.isEmpty()) {
            r();
        }
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public void a(IRealisticCamera.d callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        boolean zIsEmpty = this.i.isEmpty();
        if (this.i.contains(callback)) {
            return;
        }
        this.i.add(callback);
        if (zIsEmpty) {
            if (this.g == null) {
                HandlerThread handlerThread = new HandlerThread("on-frame");
                this.g = handlerThread;
                handlerThread.start();
                HandlerThread handlerThread2 = this.g;
                if (handlerThread2 == null) {
                    Intrinsics.throwNpe();
                }
                this.h = new Handler(handlerThread2.getLooper());
            }
            z0 z0VarA = d().a(this.E);
            if (this.j == null) {
                this.j = ImageReader.newInstance(z0VarA.c().intValue(), z0VarA.b().intValue(), 1, 3);
                ImageReader imageReader = this.j;
                if (imageReader == null) {
                    Intrinsics.throwNpe();
                }
                Surface surface = imageReader.getSurface();
                Intrinsics.checkExpressionValueIsNotNull(surface, "frameReader!!.surface");
                this.k = new SharedSurface(surface);
                this.l = new byte[z0VarA.c().intValue() * z0VarA.b().intValue() * 4];
                ImageReader imageReader2 = this.j;
                if (imageReader2 == null) {
                    Intrinsics.throwNpe();
                }
                imageReader2.setOnImageAvailableListener(new k(z0VarA), this.h);
                SharedSurface sharedSurface = this.k;
                if (sharedSurface != null) {
                    CameraPreviewSurface cameraPreviewSurface = this.b;
                    if (cameraPreviewSurface == null) {
                        Intrinsics.throwNpe();
                    }
                    SharedSurface.a(sharedSurface, cameraPreviewSurface, null, 2, null);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Create repeat frameReader");
        }
    }

    @Override // com.finogeeks.lib.applet.camera.realistic.IRealisticCamera
    public void a(IRealisticCamera.e eVar) {
        this.n = eVar;
        if (!j() && this.n != null) {
            q();
        } else if (this.n == null) {
            s();
        }
    }

    public void a(int i2, Object tag) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        this.y.put(i2, tag);
    }
}

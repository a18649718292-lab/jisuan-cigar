package com.finogeeks.lib.applet.media.p006video.p007player.videoview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.FrameMetricsAggregator;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.h.video.AbsVideoPlayer;
import com.finogeeks.lib.applet.h.video.player.PlayListener;
import com.finogeeks.lib.applet.h.video.player.danmu.DMTextureView;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOptions;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.modules.applet_scope.AppletScopeManager;
import com.finogeeks.lib.applet.modules.applet_scope.ScopeRequest;
import com.finogeeks.lib.applet.modules.applet_scope.bean.AppletScopeBean;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.n;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.w;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.provider.FinAppletFileProvider;
import com.finogeeks.lib.applet.p009page.components.p010coverview.model.Position;
import com.finogeeks.lib.applet.page.Page;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.n.coverview.ICover;
import com.finogeeks.lib.applet.page.n.embed.CommonEmbeddedWidgetClient;
import com.finogeeks.lib.applet.page.n.i.embed.VideoControllerEmbeddedClientV2;
import com.finogeeks.lib.applet.page.n.i.embed.VideoEmbeddedClientsV2;
import com.finogeeks.lib.applet.utils.b0;
import com.finogeeks.lib.applet.utils.d0;
import com.finogeeks.lib.applet.utils.h;
import com.finogeeks.lib.applet.utils.u0;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.k;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoPlayer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0011\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u0002»\u0001B\u001b\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0017J\r\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u0017J\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010\u0017J\r\u0010 \u001a\u00020\u0015¢\u0006\u0004\b \u0010\u0017J\u0015\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010%\u001a\u00020\t¢\u0006\u0004\b&\u0010'J¥\u0001\u00105\u001a\u00020\u00122\b\b\u0002\u0010(\u001a\u00020\u000e2\u008b\u0001\u00104\u001a\u0086\u0001\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110-¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110/¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(0\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(1\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(3\u0012\u0004\u0012\u00020\u00120)¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u000e¢\u0006\u0004\b7\u00108J\u001f\u0010=\u001a\u00020\u00122\u0006\u0010:\u001a\u0002092\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020\u0012¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0012¢\u0006\u0004\bA\u0010@J\u0015\u0010C\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u0015¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0012¢\u0006\u0004\bE\u0010@J\u000f\u0010F\u001a\u00020\u0012H\u0002¢\u0006\u0004\bF\u0010@J\r\u0010G\u001a\u00020\u000e¢\u0006\u0004\bG\u00108J\u000f\u0010H\u001a\u00020\u000eH\u0002¢\u0006\u0004\bH\u00108J\r\u0010I\u001a\u00020\u000e¢\u0006\u0004\bI\u00108J\r\u0010J\u001a\u00020\u000e¢\u0006\u0004\bJ\u00108J\r\u0010K\u001a\u00020\u000e¢\u0006\u0004\bK\u00108J\u0017\u0010M\u001a\u00020\u00122\u0006\u0010L\u001a\u00020\u0000H\u0002¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020\u0012¢\u0006\u0004\bO\u0010@J/\u0010S\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\u00152\u0016\u0010R\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00150Q\"\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\u00122\u0006\u0010U\u001a\u00020\u0015H\u0016¢\u0006\u0004\bV\u0010DJ\u0017\u0010X\u001a\u00020\u00122\u0006\u0010W\u001a\u00020\u0015H\u0016¢\u0006\u0004\bX\u0010DJ\u0015\u0010Y\u001a\u00020\u00122\u0006\u0010<\u001a\u00020;¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\u0012¢\u0006\u0004\b[\u0010@J\u001d\u0010^\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020\u00152\u0006\u0010]\u001a\u00020\u0015¢\u0006\u0004\b^\u0010_J\u001f\u0010c\u001a\u00020\u00122\u0006\u0010+\u001a\u00020`2\b\u0010b\u001a\u0004\u0018\u00010a¢\u0006\u0004\bc\u0010dJ\r\u0010e\u001a\u00020\u0012¢\u0006\u0004\be\u0010@J\r\u0010f\u001a\u00020\u0012¢\u0006\u0004\bf\u0010@J\u0015\u0010h\u001a\u00020\u00122\u0006\u00104\u001a\u00020g¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020\u0012¢\u0006\u0004\bj\u0010@J\u001f\u0010m\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u00152\b\b\u0002\u0010l\u001a\u00020\u000e¢\u0006\u0004\bm\u0010nJ\u0015\u0010q\u001a\u00020\u00122\u0006\u0010p\u001a\u00020o¢\u0006\u0004\bq\u0010rJ!\u0010v\u001a\u00020\u00122\b\u0010t\u001a\u0004\u0018\u00010s2\u0006\u0010u\u001a\u00020`H\u0002¢\u0006\u0004\bv\u0010wJ\u001f\u0010y\u001a\u00020\u00122\u0006\u0010x\u001a\u00020`2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020\u000e2\b\u0010B\u001a\u0004\u0018\u00010{¢\u0006\u0004\b|\u0010}J\r\u0010~\u001a\u00020\u000e¢\u0006\u0004\b~\u00108J\u0017\u0010\u0080\u0001\u001a\u00020\u00122\u0006\u0010\u007f\u001a\u00020\u000e¢\u0006\u0005\b\u0080\u0001\u0010\u0014J\u0018\u0010\u0082\u0001\u001a\u00020\u00122\u0007\u0010\u0081\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u0082\u0001\u0010\u0014J\u000f\u0010\u0083\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0083\u0001\u0010@J\u000f\u0010\u0084\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0084\u0001\u0010@J\u000f\u0010\u0085\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0085\u0001\u0010@J\u000f\u0010\u0086\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u0086\u0001\u0010@J\u001c\u0010\u0088\u0001\u001a\u00020\u00122\t\b\u0002\u0010\u0087\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0014J\u0011\u0010\u0089\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0089\u0001\u0010@J\u000f\u0010\u008a\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u008a\u0001\u0010@J\u0017\u0010\u008b\u0001\u001a\u00020\u00122\u0006\u00104\u001a\u00020g¢\u0006\u0005\b\u008b\u0001\u0010iJ\u001c\u0010\u008c\u0001\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001R'\u0010\u0087\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0087\u0001\u0010\u008e\u0001\u001a\u0005\b\u0087\u0001\u00108\"\u0005\b\u008f\u0001\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\u000f\n\u0005\b\u0004\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R'\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0006\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001d\u0010\u0099\u0001\u001a\u00030\u0098\u00018\u0006¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0018\u0010\u009e\u0001\u001a\u00030\u009d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0019\u0010 \u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u008e\u0001R\u0019\u0010¡\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0018\u0010¤\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020g0¦\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0019\u0010<\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b<\u0010«\u0001R,\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¬\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001\"\u0006\b±\u0001\u0010²\u0001R*\u0010³\u0001\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0005\b·\u0001\u0010$R\u001b\u0010¸\u0001\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0019\u0010º\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010¢\u0001¨\u0006¼\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "Lcom/finogeeks/lib/applet/media/video/AbsVideoPlayer;", "Lcom/finogeeks/lib/applet/media/video/player/PlayListener;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;", "playerOption", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;)V", "", "getRenderSessionToken", "()Ljava/lang/Long;", "Landroid/view/MotionEvent;", "event", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", TypedValues.Custom.S_BOOLEAN, "", "setMute", "(Z)V", "", "getCurrentRotation", "()I", "getVideoWidth", "getVideoHeight", "getPosition", "getDuration", "Landroid/graphics/Bitmap;", "getCurrentFrame", "()Landroid/graphics/Bitmap;", "getCurrentMode", "getCurrentStatus", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayerService;", "playerService", "bindPlayerService", "(Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayerService;)V", "sessionToken", "bindPlayerServiceWithChangeVideoPlayer", "(Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayerService;J)V", "saveTempFile", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", "bitmap", "Ljava/io/File;", "file", "Landroid/net/Uri;", "uri", "width", "height", "isTempFile", "callback", "capture", "(ZLkotlin/jvm/functions/Function6;)V", "checkReady", "()Z", "Landroid/graphics/Canvas;", "canvas", "Landroid/view/Surface;", "surface", "drawEmbeddedClient", "(Landroid/graphics/Canvas;Landroid/view/Surface;)V", "enterWindowFullscreen", "()V", "handlePlayAction", "position", "handlePositionChange", "(I)V", "hideRenderView", "initOptionsToVideoPlay", "isBeforePlayed", "isDanmuEnable", "isFullScreen", "isInBackgroundPlayback", "isPlaying", "oldVideoPlayer", "keepCoverView", "(Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;)V", "markExitFullscreen", "what", "", "extra", "onEvent", "(I[Ljava/lang/Integer;)V", "mode", "onMode", "status", "onStatus", "onSurfaceAvailable", "(Landroid/view/Surface;)V", "onSurfaceDestroyed", "videoWidth", "videoHeight", "onVideoObjectFit", "(II)V", "", "", "value", "optionsValueChanged", "(Ljava/lang/String;Ljava/lang/Object;)V", "quitWindowFullscreen", "refreshUIInSameLayer", "Lcom/finogeeks/lib/applet/media/video/player/pip/OnPositionChangeCallback;", "registerPositionChangeCallback", "(Lcom/finogeeks/lib/applet/media/video/player/pip/OnPositionChangeCallback;)V", "release", "duration", "isSendEvent", "seekTo", "(IZ)V", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$DanmakuItem;", "danmuItem", "sendDanmu", "(Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions$DanmakuItem;)V", "Lcom/finogeeks/lib/applet/page/PageCore;", "pageCore", "playerId", "sendOnVideoWaitingEvent", "(Lcom/finogeeks/lib/applet/page/PageCore;Ljava/lang/String;)V", "type", "sendVideoTapEvent", "(Ljava/lang/String;Landroid/view/MotionEvent;)V", "Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;", "shouldIgnoreTransientPositionUpdate", "(Lcom/finogeeks/lib/applet/page/components/coverview/model/Position;)Z", "shouldInterceptEvent", "isShow", "showBottomControlBar", k.g, "showDanmu", "showRenderView", "start", "startBackgroundPlayback", "stopBackgroundPlayback", "isSameLayer", "toggleSameLayer", "triggerX5Redraw", "unBindMediaPlayService", "unregisterPositionChangeCallback", "updateRenderSessionToken", "(Ljava/lang/Long;)V", "Z", "setSameLayer", "Lcom/finogeeks/lib/applet/main/host/Host;", "getHost", "()Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;", "getPlayerOption", "()Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;", "setPlayerOption", "(Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;)V", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoControlView;", "controlView", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoControlView;", "getControlView", "()Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoControlView;", "Lcom/finogeeks/lib/applet/media/video/player/danmu/DMTextureView;", "dmView", "Lcom/finogeeks/lib/applet/media/video/player/danmu/DMTextureView;", "hasSentLongTap", "lastExitFullscreenAtMs", "J", "Lcom/finogeeks/lib/applet/media/video/player/videoview/MediaVideoView;", "mediaVideoView", "Lcom/finogeeks/lib/applet/media/video/player/videoview/MediaVideoView;", "", "positionChangeCallbacks", "Ljava/util/List;", "renderSessionToken", "Ljava/lang/Long;", "Landroid/view/Surface;", "Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;", "videoPlayerContext", "Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;", "getVideoPlayerContext", "()Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;", "setVideoPlayerContext", "(Lcom/finogeeks/lib/applet/media/video/player/pip/VideoPlayerContext;)V", "videoPlayerService", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayerService;", "getVideoPlayerService", "()Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayerService;", "setVideoPlayerService", "videoTouchDownEvent", "Landroid/view/MotionEvent;", "videoTouchDownTime", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VideoPlayer extends AbsVideoPlayer implements PlayListener {
    private com.finogeeks.lib.applet.h.video.player.pip.c d;
    private VideoPlayerService e;
    private final MediaVideoView f;
    private final VideoControlView g;
    private boolean h;
    private final DMTextureView i;
    private Surface j;
    private final List<com.finogeeks.lib.applet.h.video.player.pip.a> k;
    private long l;
    private Long m;
    private long n;
    private MotionEvent o;
    private boolean p;
    private final Host q;
    private PlayerOptions r;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$a */
    /* JADX INFO: compiled from: VideoPlayer.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$b */
    /* JADX INFO: compiled from: VideoPlayer.kt */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            MediaVideoView.a(VideoPlayer.this.f, null, true, 1, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$c */
    /* JADX INFO: compiled from: VideoPlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"saveToTemp", "", "invoke", "com/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer$capture$1$1"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ Bitmap b;
        final /* synthetic */ VideoPlayer c;
        final /* synthetic */ Function6 d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$c$a */
        /* JADX INFO: compiled from: VideoPlayer.kt */
        static final class a extends Lambda implements Function1<u0, File> {
            final /* synthetic */ File c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(File file) {
                super(1);
                this.c = file;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final File invoke(u0 it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                n.e(this.c.getParentFile());
                c.this.b.compress(Bitmap.CompressFormat.PNG, 75, new FileOutputStream(this.c));
                return this.c;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$c$b */
        /* JADX INFO: compiled from: VideoPlayer.kt */
        static final class b extends Lambda implements Function1<File, Unit> {
            final /* synthetic */ File c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(File file) {
                super(1);
                this.c = file;
            }

            public final void a(File it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                Uri uri = FinAppletFileProvider.a(c.this.c.getContext(), it);
                c cVar = c.this;
                Function6 function6 = cVar.d;
                Bitmap bitmap = cVar.b;
                File file = this.c;
                Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                function6.invoke(bitmap, file, uri, Integer.valueOf(c.this.b.getWidth()), Integer.valueOf(c.this.b.getHeight()), true);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(File file) {
                a(file);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Bitmap bitmap, VideoPlayer videoPlayer, Function6 function6, boolean z) {
            super(0);
            this.b = bitmap;
            this.c = videoPlayer;
            this.d = function6;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppletTempDirProvider.Companion companion = AppletTempDirProvider.INSTANCE;
            Context context = this.c.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            File file = new File(companion.createByAppConfig(context, this.c.getQ().getAppConfig()).getDirForWrite(), "tmp_" + b0.a(UUID.randomUUID().toString()) + ".png");
            h.a(new a(file)).b(new b(file)).a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$d */
    /* JADX INFO: compiled from: VideoPlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"saveToGallery", "", "invoke", "com/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer$capture$1$2"}, k = 3, mv = {1, 1, 16})
    static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ Bitmap b;
        final /* synthetic */ VideoPlayer c;
        final /* synthetic */ Function6 d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$d$a */
        /* JADX INFO: compiled from: VideoPlayer.kt */
        static final class a extends Lambda implements Function1<u0, Pair<? extends File, ? extends Uri>> {
            a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Pair<File, Uri> invoke(u0 it) throws PackageManager.NameNotFoundException {
                String string;
                Intrinsics.checkParameterIsNotNull(it, "it");
                Context context = d.this.c.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                try {
                    string = d.this.c.getContext().getString(context.getApplicationInfo().labelRes);
                } catch (Throwable unused) {
                    Context context2 = d.this.c.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                    PackageManager packageManager = context2.getPackageManager();
                    Context context3 = d.this.c.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                    ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context3.getPackageName(), 0);
                    Intrinsics.checkExpressionValueIsNotNull(applicationInfo, "pkgManager.getApplicatio…o(context.packageName, 0)");
                    string = packageManager.getApplicationLabel(applicationInfo).toString();
                    if (string == null) {
                        string = "ScreenShots";
                    }
                }
                String str = string;
                File file = new File(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), str), System.currentTimeMillis() + ".jpg");
                d dVar = d.this;
                Bitmap bitmap = dVar.b;
                Context context4 = dVar.c.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                Uri uriA = d0.a(bitmap, context4, System.currentTimeMillis() + ".jpg", Environment.DIRECTORY_PICTURES, str, 0, 16, (Object) null);
                d.this.c.getContext().sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriA));
                if (Build.VERSION.SDK_INT < 29) {
                    MediaScannerConnection.scanFile(d.this.c.getContext(), new String[]{file.getAbsolutePath()}, new String[]{"image/jpeg"}, com.finogeeks.lib.applet.media.p006video.p007player.videoview.d.a);
                }
                return new Pair<>(file, uriA);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$d$b */
        /* JADX INFO: compiled from: VideoPlayer.kt */
        static final class b extends Lambda implements Function1<Pair<? extends File, ? extends Uri>, Unit> {
            b() {
                super(1);
            }

            public final void a(Pair<? extends File, ? extends Uri> it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                Uri second = it.getSecond();
                if (second == null) {
                    FLog.d$default("VideoPlayer", "capture onError uri is null", null, 4, null);
                } else {
                    d dVar = d.this;
                    dVar.d.invoke(dVar.b, it.getFirst(), second, Integer.valueOf(d.this.b.getWidth()), Integer.valueOf(d.this.b.getHeight()), false);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends File, ? extends Uri> pair) {
                a(pair);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Bitmap bitmap, VideoPlayer videoPlayer, Function6 function6, boolean z) {
            super(0);
            this.b = bitmap;
            this.c = videoPlayer;
            this.d = function6;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            h.a(new a()).b(new b()).a(com.finogeeks.lib.applet.media.p006video.p007player.videoview.e.b).a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$e */
    /* JADX INFO: compiled from: VideoPlayer.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "", "allow", "", "invoke", "com/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer$capture$1$3"}, k = 3, mv = {1, 1, 16})
    static final class e extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ AppletScopeManager b;
        final /* synthetic */ d c;
        final /* synthetic */ c d;
        final /* synthetic */ VideoPlayer e;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$e$a */
        /* JADX INFO: compiled from: VideoPlayer.kt */
        static final class a extends Lambda implements Function0<Unit> {
            a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                e.this.b.authResultCallback(AppletScopeBean.SCOPE_WRITE_PHOTOS_ALBUM, true);
                e.this.c.invoke2();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$e$b */
        /* JADX INFO: compiled from: VideoPlayer.kt */
        static final class b extends Lambda implements Function1<String[], Unit> {
            b() {
                super(1);
            }

            public final void a(String[] it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                e.this.b.authResultCallback(AppletScopeBean.SCOPE_WRITE_PHOTOS_ALBUM, false);
                e.this.d.invoke2();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
                a(strArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$e$c */
        /* JADX INFO: compiled from: VideoPlayer.kt */
        static final class c extends Lambda implements Function0<Unit> {
            c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                e.this.b.authResultCallback(AppletScopeBean.SCOPE_WRITE_PHOTOS_ALBUM, false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(AppletScopeManager appletScopeManager, d dVar, c cVar, VideoPlayer videoPlayer, Function6 function6, boolean z) {
            super(1);
            this.b = appletScopeManager;
            this.c = dVar;
            this.d = cVar;
            this.e = videoPlayer;
        }

        public final void a(boolean z) {
            if (!z) {
                this.b.authResultCallback(AppletScopeBean.SCOPE_WRITE_PHOTOS_ALBUM, false);
                return;
            }
            Context context = this.e.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            com.finogeeks.lib.applet.modules.ext.a.a((Activity) com.finogeeks.lib.applet.modules.ext.c.a(context), new a(), new b(), new c());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$f */
    /* JADX INFO: compiled from: VideoPlayer.kt */
    static final class f implements Runnable {
        final /* synthetic */ PageCore b;
        final /* synthetic */ String c;

        f(PageCore pageCore, String str) {
            this.b = pageCore;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PageCore.a(this.b, "custom_event_onVideoEvent", this.c, null, null, 12, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.c$g */
    /* JADX INFO: compiled from: VideoPlayer.kt */
    static final class g implements Runnable {
        final /* synthetic */ VideoControllerEmbeddedClientV2 b;

        g(VideoControllerEmbeddedClientV2 videoControllerEmbeddedClientV2) {
            this.b = videoControllerEmbeddedClientV2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            CommonEmbeddedWidgetClient.a(this.b, null, 1, null);
        }
    }

    static {
        new a(null);
    }

    public /* synthetic */ VideoPlayer(Host host, PlayerOptions playerOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(host, (i & 2) != 0 ? new PlayerOptions(false, "default", null, null, null, 0L, false, false, false, 0.0f, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, false, null, null, false, false, null, false, null, null, null, -15, FrameMetricsAggregator.EVERY_DURATION, null) : playerOptions);
    }

    private final void b(VideoPlayer videoPlayer) {
        int childCount = videoPlayer.getChildCount();
        ArrayList<View> arrayList = new ArrayList();
        for (int i = 0; i < childCount; i++) {
            View childAt = videoPlayer.getChildAt(i);
            if (childAt instanceof ICover) {
                arrayList.add(childAt);
            }
        }
        for (View view : arrayList) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            videoPlayer.removeView(view);
            addView(view, layoutParams);
        }
    }

    private final void s() throws JSONException {
        Float borderRadius;
        PlayerOptions.Style style = this.r.getStyle();
        if (style != null && (borderRadius = style.getBorderRadius()) != null) {
            float fFloatValue = borderRadius.floatValue();
            if (fFloatValue >= 0) {
                w.a(this, s.b(Float.valueOf(fFloatValue), this.q.getF0()));
            }
        }
        this.g.c();
    }

    private final void t() {
        PageCore pageCore;
        try {
            Page pageR = this.q.r();
            if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
                return;
            }
            String videoPlayerId = this.r.getVideoPlayerId();
            VideoEmbeddedClientsV2 videoEmbeddedClientsV2A = pageCore.getE().a().a(videoPlayerId);
            VideoControllerEmbeddedClientV2 c2 = videoEmbeddedClientsV2A != null ? videoEmbeddedClientsV2A.getC() : null;
            if (c2 == null) {
                FLog.w$default("VideoPlayer", "triggerX5Redraw failed: videoControllerClient is null for videoPlayerId: " + videoPlayerId, null, 4, null);
            } else {
                pageCore.post(new g(c2));
                FLog.d$default("VideoPlayer", "triggerX5Redraw success for videoPlayerId: " + videoPlayerId, null, 4, null);
            }
        } catch (Exception e2) {
            FLog.e("VideoPlayer", "triggerX5Redraw error", e2);
        }
    }

    @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
    public void a(int i) {
    }

    public final void c() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            VideoPlayerService.a(videoPlayerService, false, 1, (Object) null);
        }
    }

    public final void d() {
        this.f.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        if (Intrinsics.areEqual(getTag(), "FullscreenPlayer") && !this.h && event != null) {
            int action = event.getAction();
            if (action == 0) {
                this.n = SystemClock.uptimeMillis();
                this.p = false;
                this.o = MotionEvent.obtain(event);
            } else if (action == 1) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.n;
                MotionEvent motionEvent = this.o;
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
                this.o = null;
                if (!this.p && jUptimeMillis >= 250) {
                    a("longtap", event);
                }
                a("tap", event);
            } else if (action == 3) {
                MotionEvent motionEvent2 = this.o;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                this.o = null;
            }
        }
        return super.dispatchTouchEvent(event);
    }

    public final boolean e() {
        return getCurrentStatus() <= 2;
    }

    public final boolean f() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            return videoPlayerService.s();
        }
        return false;
    }

    public final boolean g() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            return videoPlayerService.getZ();
        }
        return false;
    }

    /* JADX INFO: renamed from: getControlView, reason: from getter */
    public final VideoControlView getG() {
        return this.g;
    }

    public final Bitmap getCurrentFrame() {
        return this.f.getCurrentFrame();
    }

    public final int getCurrentMode() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            return videoPlayerService.getI();
        }
        return 100;
    }

    public final int getCurrentRotation() {
        if (this.q.getF0().getRequestedOrientation() == 0) {
            return 90;
        }
        return this.q.getF0().getRequestedOrientation() == 8 ? -90 : 0;
    }

    public final int getCurrentStatus() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            return videoPlayerService.getH();
        }
        return 0;
    }

    public final int getDuration() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            return videoPlayerService.h();
        }
        return 0;
    }

    /* JADX INFO: renamed from: getHost, reason: from getter */
    public final Host getQ() {
        return this.q;
    }

    /* JADX INFO: renamed from: getPlayerOption, reason: from getter */
    public final PlayerOptions getR() {
        return this.r;
    }

    public final int getPosition() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            return videoPlayerService.n();
        }
        return 0;
    }

    /* JADX INFO: renamed from: getRenderSessionToken, reason: from getter */
    public final Long getM() {
        return this.m;
    }

    public final int getVideoHeight() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            return videoPlayerService.getN();
        }
        return 0;
    }

    /* JADX INFO: renamed from: getVideoPlayerContext, reason: from getter */
    public final com.finogeeks.lib.applet.h.video.player.pip.c getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: getVideoPlayerService, reason: from getter */
    public final VideoPlayerService getE() {
        return this.e;
    }

    public final int getVideoWidth() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            return videoPlayerService.getM();
        }
        return 0;
    }

    public final boolean h() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            return videoPlayerService.v();
        }
        return false;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    public final void j() {
        this.l = SystemClock.uptimeMillis();
    }

    public final void k() {
        this.j = null;
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            videoPlayerService.z();
        }
    }

    public final void l() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            videoPlayerService.c();
        }
    }

    public final void m() {
        if (this.r.isSameLayer()) {
            t();
        }
    }

    public final void n() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            videoPlayerService.b(this.i);
            videoPlayerService.b(this.f);
            videoPlayerService.b(this.g);
            videoPlayerService.b((PlayListener) this);
        }
        this.e = null;
        this.j = null;
        removeView(this.f);
        removeView(this.g);
        removeView(this.i);
        ViewParent parent = getParent();
        ViewGroup viewGroup = (ViewGroup) (parent instanceof ViewGroup ? parent : null);
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    public final boolean o() {
        return this.r.getVslideGesture();
    }

    public final void p() {
        this.f.c();
    }

    public final void q() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            videoPlayerService.J();
        }
    }

    public final void r() {
        a((Long) null);
        this.e = null;
    }

    public final void setMute(boolean z) {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            videoPlayerService.m228c(z);
            videoPlayerService.m().setMuted(z);
        }
    }

    public final void setPlayerOption(PlayerOptions playerOptions) {
        Intrinsics.checkParameterIsNotNull(playerOptions, "<set-?>");
        this.r = playerOptions;
    }

    public final void setSameLayer(boolean z) {
        this.h = z;
    }

    public final void setVideoPlayerContext(com.finogeeks.lib.applet.h.video.player.pip.c cVar) {
        this.d = cVar;
    }

    public final void setVideoPlayerService(VideoPlayerService videoPlayerService) {
        this.e = videoPlayerService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoPlayer(Host host, PlayerOptions playerOption) throws JSONException {
        super(host.getF0(), null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(playerOption, "playerOption");
        this.q = host;
        this.r = playerOption;
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        int i = 12;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i2 = 0;
        MediaVideoView mediaVideoView = new MediaVideoView(this, context, 0 == true ? 1 : 0, i2, i, defaultConstructorMarker);
        this.f = mediaVideoView;
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        VideoControlView videoControlView = new VideoControlView(this, context2, 0 == true ? 1 : 0, i2, i, defaultConstructorMarker);
        this.g = videoControlView;
        this.h = this.r.isSameLayer();
        Context context3 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
        DMTextureView dMTextureView = new DMTextureView(this, context3, 0 == true ? 1 : 0, i2, i, defaultConstructorMarker);
        this.i = dMTextureView;
        this.k = new ArrayList();
        addView(mediaVideoView, new FrameLayout.LayoutParams(-1, -1));
        dMTextureView.setIsSameLayer(this.h);
        dMTextureView.setVisibility(0);
        addView(dMTextureView, new FrameLayout.LayoutParams(-1, -1));
        addView(videoControlView, new FrameLayout.LayoutParams(-1, -1));
        if (this.h) {
            mediaVideoView.setVisibility(4);
            videoControlView.setVisibility(4);
        } else {
            setBackgroundColor(-16777216);
            mediaVideoView.setVisibility(0);
            videoControlView.setVisibility(0);
        }
        s();
    }

    private final void c(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        if (z) {
            setBackgroundColor(0);
            this.f.setVisibility(4);
            this.g.setVisibility(4);
        } else {
            setBackgroundColor(-16777216);
            this.f.setVisibility(0);
            this.g.setVisibility(0);
        }
    }

    public final void a(int i, int i2) throws JSONException {
        PageCore pageCore;
        boolean zF = f();
        Context context = getContext();
        if (context != null) {
            float density = ContextKt.getDensity(context);
            String string = new JSONObject().put("eventName", "onVideoObjectfit").put("videoPlayerId", this.r.getVideoPlayerId()).put("fullScreen", zF).put("width", (int) (i / density)).put("height", (int) (i2 / density)).toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …)\n            .toString()");
            Page pageR = this.q.r();
            if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
                return;
            }
            FLog.d$default("VideoPlayer", "onVideoObjectFit json = " + string, null, 4, null);
            pageCore.post(new f(pageCore, string));
        }
    }

    public final void a(VideoPlayerService playerService) {
        Intrinsics.checkParameterIsNotNull(playerService, "playerService");
        this.r = playerService.getC();
        playerService.b();
        playerService.a((PlayListener) this);
        playerService.a(this.g);
        playerService.a(this.i);
        playerService.a(this.f);
        playerService.a(this);
        this.e = playerService;
        a((Long) null);
    }

    private final void a(Long l) {
        if (Intrinsics.areEqual(this.m, l)) {
            return;
        }
        this.m = l;
        this.f.b();
    }

    public final void a(VideoPlayerService playerService, long j) {
        Boolean boolValueOf;
        Intrinsics.checkParameterIsNotNull(playerService, "playerService");
        VideoPlayer e2 = playerService.getE();
        if (e2 != null) {
            boolValueOf = Boolean.valueOf(e2.g.getR());
            e2.g.a();
            b(e2);
        } else {
            boolValueOf = null;
        }
        this.r = playerService.getC();
        playerService.b();
        playerService.a((PlayListener) this);
        playerService.a(this.g);
        playerService.a(this.i);
        playerService.a(this.f);
        playerService.a(this);
        this.e = playerService;
        a(Long.valueOf(j));
        c(this.r.isSameLayer());
        if (!this.r.isSameLayer()) {
            VideoPlayerService videoPlayerService = this.e;
            if (videoPlayerService != null) {
                videoPlayerService.c(this.j);
            }
            a(getPosition(), false);
        }
        this.g.a(boolValueOf);
        this.i.a();
        postDelayed(new b(), 100L);
        MediaVideoView.a(this.f, 0L, 1, null);
    }

    private final void a(String str, MotionEvent motionEvent) {
        PageCore pageCore;
        VideoPlayerService videoPlayerService = this.e;
        PlayerOptions playerOptionsM = videoPlayerService != null ? videoPlayerService.m() : null;
        Page pageR = this.q.r();
        if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
            return;
        }
        String string = new JSONObject().put("type", str).put("videoPlayerId", playerOptionsM != null ? playerOptionsM.getVideoPlayerId() : null).put("touches", new JSONArray().put(new JSONObject().put("clientX", Float.valueOf(motionEvent.getX())).put("clientY", Float.valueOf(motionEvent.getY())).put("pageX", Float.valueOf(motionEvent.getRawX())).put("pageY", Float.valueOf(motionEvent.getRawY())).put("force", Float.valueOf(motionEvent.getPressure())).put("identifier", 0))).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …)\n            .toString()");
        PageCore.a(pageCore, "onVideoTapEvent", string, null, null, 12, null);
    }

    public final void a(Canvas canvas, Surface surface) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        if (this.e == null) {
            return;
        }
        if (this.r.getEnableDanmu() && h()) {
            DMTextureView dMTextureView = this.i;
            if (surface == null) {
                Intrinsics.throwNpe();
            }
            dMTextureView.a(surface);
            com.finogeeks.lib.applet.h.video.player.danmu.h.a controller = this.i.getC();
            if (controller != null) {
                controller.a(canvas);
            }
        }
        this.g.draw(canvas);
    }

    public final void a(com.finogeeks.lib.applet.h.video.player.pip.a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (this.k.contains(callback)) {
            return;
        }
        this.k.add(callback);
    }

    public final void a(Surface surface) {
        Intrinsics.checkParameterIsNotNull(surface, "surface");
        this.j = surface;
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            videoPlayerService.a(surface);
        }
    }

    public final boolean a() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            return videoPlayerService.w();
        }
        return false;
    }

    public static /* synthetic */ void a(VideoPlayer videoPlayer, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        videoPlayer.a(i, z);
    }

    public final void a(int i, boolean z) {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            videoPlayerService.a(i, z);
        }
    }

    public final void a(boolean z) throws JSONException {
        PageCore pageCore;
        if (e()) {
            return;
        }
        String string = new JSONObject().put("eventName", "onVideoControlsToggle").put("show", z).put("videoPlayerId", this.r.getVideoPlayerId()).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …)\n            .toString()");
        Page pageR = this.q.r();
        if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
            return;
        }
        PageCore.a(pageCore, "custom_event_onVideoEvent", string, null, null, 12, null);
    }

    public static /* synthetic */ void a(VideoPlayer videoPlayer, boolean z, Function6 function6, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        videoPlayer.a(z, (Function6<? super Bitmap, ? super File, ? super Uri, ? super Integer, ? super Integer, ? super Boolean, Unit>) function6);
    }

    public final void a(boolean z, Function6<? super Bitmap, ? super File, ? super Uri, ? super Integer, ? super Integer, ? super Boolean, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Bitmap currentFrame = getCurrentFrame();
        if (currentFrame != null) {
            c cVar = new c(currentFrame, this, callback, z);
            if (z) {
                cVar.invoke2();
                return;
            }
            d dVar = new d(currentFrame, this, callback, z);
            ScopeRequest scopeRequest = new ScopeRequest();
            scopeRequest.addScope(AppletScopeBean.SCOPE_WRITE_PHOTOS_ALBUM);
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            AppletScopeManager appletScopeManager = new AppletScopeManager(context, this.q.getAppId());
            appletScopeManager.requestScope(this.q, scopeRequest, new e(appletScopeManager, dVar, cVar, this, callback, z));
        }
    }

    public final boolean a(Position position) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Float top;
        Float left;
        Float height;
        Float width;
        if (f() || this.l <= 0 || SystemClock.uptimeMillis() - this.l > 1500) {
            return false;
        }
        if (position == null || (width = position.getWidth()) == null) {
            numValueOf = null;
        } else {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            numValueOf = Integer.valueOf(s.a(width, context));
        }
        int iIntValue = s.a(numValueOf).intValue();
        if (position == null || (height = position.getHeight()) == null) {
            numValueOf2 = null;
        } else {
            Context context2 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            numValueOf2 = Integer.valueOf(s.a(height, context2));
        }
        int iIntValue2 = s.a(numValueOf2).intValue();
        if (position == null || (left = position.getLeft()) == null) {
            numValueOf3 = null;
        } else {
            Context context3 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context3, "context");
            numValueOf3 = Integer.valueOf(s.a(left, context3));
        }
        int iIntValue3 = s.a(numValueOf3).intValue();
        if (position == null || (top = position.getTop()) == null) {
            numValueOf4 = null;
        } else {
            Context context4 = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context4, "context");
            numValueOf4 = Integer.valueOf(s.a(top, context4));
        }
        int iIntValue4 = s.a(numValueOf4).intValue();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) (layoutParams instanceof FrameLayout.LayoutParams ? layoutParams : null);
        return (Math.abs(iIntValue - com.finogeeks.lib.applet.modules.ext.k.a(this.q.getF0())) <= 4 && iIntValue > com.finogeeks.lib.applet.modules.ext.k.b(this.q.getF0())) || (layoutParams2 != null && PlayerWindowManager.INSTANCE.isNearInlinePlayerLayout(getWidth(), getHeight(), layoutParams2.leftMargin, layoutParams2.topMargin, (16 & 16) != 0 ? 8 : 0) && !PlayerWindowManager.INSTANCE.isNearInlinePlayerLayout(iIntValue, iIntValue2, iIntValue3, iIntValue4, (16 & 16) != 0 ? 8 : 0) && iIntValue > getWidth() + 4);
    }

    private final void a(PageCore pageCore, String str) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("eventName", "onVideoWaiting");
        jSONObjectPut.put("videoPlayerId", str);
        if (pageCore != null) {
            PageCore.a(pageCore, "custom_event_onVideoEvent", jSONObjectPut.toString(), null, null, 12, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x00a0, code lost:
    
        r0 = "";
     */
    @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(int r20, java.lang.Integer... r21) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 872
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.media.p006video.p007player.videoview.VideoPlayer.a(int, java.lang.Integer[]):void");
    }

    public final void a(PlayerOptions.DanmakuItem danmuItem) {
        Intrinsics.checkParameterIsNotNull(danmuItem, "danmuItem");
        this.i.getMyDanmuList().add(danmuItem);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(String name, Object obj) throws JSONException {
        PlayerOptions.Style style;
        Float borderRadius;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Float top;
        Float left;
        Float height;
        Float width;
        Intrinsics.checkParameterIsNotNull(name, "name");
        FLog.d$default("VideoPlayer", "dispatchOptionsValueChanged(name=" + name + ", value=" + obj + g4.l, null, 4, null);
        switch (name.hashCode()) {
            case -1992012396:
                if (name.equals("duration")) {
                    VideoControlView.b(this.g, 0, 1, null);
                    return;
                }
                return;
            case -1489619886:
                if (name.equals("objectFit")) {
                    if (obj != null) {
                        MediaVideoView.a(this.f, (String) obj, false, 2, null);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
                return;
            case -1454320330:
                if (name.equals("enableDanmu")) {
                    if (obj != null) {
                        this.i.setDanmuEnable(((Boolean) obj).booleanValue());
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                }
                return;
            case -1030753993:
                if (name.equals("danmuList")) {
                    this.i.b();
                    return;
                }
                return;
            case -982450867:
                if (name.equals("poster")) {
                    this.g.a(true);
                    return;
                }
                return;
            case -566933834:
                if (name.equals("controls")) {
                    VideoControlView.b(this.g, true, false, false, 6, null);
                    return;
                }
                return;
            case 109780401:
                if (!name.equals("style") || f() || this.h || (style = (PlayerOptions.Style) obj) == null || (borderRadius = style.getBorderRadius()) == null) {
                    return;
                }
                float fFloatValue = borderRadius.floatValue();
                if (fFloatValue >= 0) {
                    w.a(this, s.b(Float.valueOf(fFloatValue), this.q.getF0()));
                    return;
                }
                return;
            case 747804969:
                if (!name.equals("position") || f()) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                    layoutParams = null;
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (layoutParams2 != null) {
                    Position position = (Position) obj;
                    if (position == null || (width = position.getWidth()) == null) {
                        numValueOf = null;
                    } else {
                        Context context = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        numValueOf = Integer.valueOf(s.a(width, context));
                    }
                    int iIntValue = s.a(numValueOf).intValue();
                    if (position == null || (height = position.getHeight()) == null) {
                        numValueOf2 = null;
                    } else {
                        Context context2 = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                        numValueOf2 = Integer.valueOf(s.a(height, context2));
                    }
                    int iIntValue2 = s.a(numValueOf2).intValue();
                    if (position == null || (left = position.getLeft()) == null) {
                        numValueOf3 = null;
                    } else {
                        Context context3 = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                        numValueOf3 = Integer.valueOf(s.a(left, context3));
                    }
                    int iIntValue3 = s.a(numValueOf3).intValue();
                    if (position == null || (top = position.getTop()) == null) {
                        numValueOf4 = null;
                    } else {
                        Context context4 = getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                        numValueOf4 = Integer.valueOf(s.a(top, context4));
                    }
                    int iIntValue4 = s.a(numValueOf4).intValue();
                    if (iIntValue == layoutParams2.width && iIntValue2 == layoutParams2.height && iIntValue3 == layoutParams2.leftMargin && iIntValue4 == layoutParams2.topMargin) {
                        return;
                    }
                    layoutParams2.width = iIntValue;
                    layoutParams2.height = iIntValue2;
                    layoutParams2.leftMargin = iIntValue3;
                    layoutParams2.topMargin = iIntValue4;
                    FLog.d$default("VideoPlayer", "applyOptionUpdates position = " + this.r.getPosition(), null, 4, null);
                    requestLayout();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void b() {
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService != null) {
            videoPlayerService.I();
        }
    }

    public final void b(com.finogeeks.lib.applet.h.video.player.pip.a callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        this.k.remove(callback);
    }

    public final void b(boolean z) {
        PlayerOptions playerOptionsM;
        this.i.setDanmuEnable(z);
        VideoPlayerService videoPlayerService = this.e;
        if (videoPlayerService == null || (playerOptionsM = videoPlayerService.m()) == null) {
            return;
        }
        playerOptionsM.setEnableDanmu(z);
    }

    public final void b(int i) throws JSONException {
        PageCore pageCore;
        Iterator<T> it = this.k.iterator();
        while (it.hasNext()) {
            ((com.finogeeks.lib.applet.h.video.player.pip.a) it.next()).a(this, i, getDuration());
        }
        this.i.b(i);
        if (i <= 0) {
            return;
        }
        String string = new JSONObject().put("eventName", "onVideoTimeUpdate").put("duration", Float.valueOf(getDuration() / 1000.0f)).put("currentTime", Float.valueOf(i / 1000.0f)).put("videoPlayerId", this.r.getVideoPlayerId()).toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject()\n           …)\n            .toString()");
        Page pageR = this.q.r();
        if (pageR == null || (pageCore = pageR.getPageCore()) == null) {
            return;
        }
        PageCore.a(pageCore, "custom_event_onVideoEvent", string, null, null, 12, null);
    }
}

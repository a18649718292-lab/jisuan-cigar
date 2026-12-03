package com.finogeeks.lib.applet.media.p006video.p007player.videoview;

import android.app.Activity;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.os.Build;
import android.view.Surface;
import android.webkit.URLUtil;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.finogeeks.lib.applet.h.video.player.PlayListener;
import com.finogeeks.lib.applet.h.video.player.service.BackgroundPlaybackManager;
import com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.media.p006video.p007player.factory.AndroidMediaFactory;
import com.finogeeks.lib.applet.media.p006video.p007player.factory.MediaFactory;
import com.finogeeks.lib.applet.media.p006video.p007player.media.AndroidMedia;
import com.finogeeks.lib.applet.media.p006video.p007player.media.BaseMedia;
import com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaCallback;
import com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaControl;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOptions;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.permission.PermissionKt;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.finogeeks.lib.applet.utils.f1;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.q2;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.f, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoPlayerService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001:\u0002æ\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J'\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\u000eJ\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u001eJ\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u00020\f2\u0006\u0010.\u001a\u00020)2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\f¢\u0006\u0004\b3\u0010\u001eJ\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u00020)H\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\n\u0012\u0006\b\u0001\u0012\u00020:092\u0006\u00108\u001a\u00020)H\u0002¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0004¢\u0006\u0004\b=\u0010>J\u001b\u0010@\u001a\u00020\u00042\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020+2\u0006\u00108\u001a\u00020)H\u0002¢\u0006\u0004\bB\u0010-J\r\u0010C\u001a\u00020\u0006¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0004¢\u0006\u0004\bE\u0010>J\u000f\u0010G\u001a\u0004\u0018\u00010F¢\u0006\u0004\bG\u0010HJ0\u0010G\u001a\u00020\f2!\u0010L\u001a\u001d\u0012\u0013\u0012\u00110F¢\u0006\f\bJ\u0012\b\b.\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\f0I¢\u0006\u0004\bG\u0010MJ\u0017\u0010N\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020\f2\b\b\u0002\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\u001f\u0010T\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\fH\u0002¢\u0006\u0004\bV\u0010\u001eJ\r\u0010W\u001a\u00020P¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020PH\u0002¢\u0006\u0004\bY\u0010XJ\r\u0010Z\u001a\u00020P¢\u0006\u0004\bZ\u0010XJ\r\u0010[\u001a\u00020P¢\u0006\u0004\b[\u0010XJ\r\u0010\\\u001a\u00020P¢\u0006\u0004\b\\\u0010XJ\r\u0010]\u001a\u00020P¢\u0006\u0004\b]\u0010XJ\u0017\u0010_\u001a\u00020\f2\u0006\u0010^\u001a\u00020\u0004H\u0002¢\u0006\u0004\b_\u0010OJ)\u0010a\u001a\u00020\n2\u0006\u0010`\u001a\u00020\u00012\u0010\b\u0002\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020:09H\u0002¢\u0006\u0004\ba\u0010bJ\r\u0010c\u001a\u00020\f¢\u0006\u0004\bc\u0010\u001eJ\r\u0010d\u001a\u00020\f¢\u0006\u0004\bd\u0010\u001eJ\u0015\u0010e\u001a\u00020\f2\u0006\u0010K\u001a\u00020F¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\f¢\u0006\u0004\bg\u0010\u001eJ\u000f\u0010h\u001a\u00020\fH\u0002¢\u0006\u0004\bh\u0010\u001eJ\r\u0010i\u001a\u00020\f¢\u0006\u0004\bi\u0010\u001eJ\r\u0010j\u001a\u00020\f¢\u0006\u0004\bj\u0010\u001eJ\u000f\u0010k\u001a\u00020\fH\u0002¢\u0006\u0004\bk\u0010\u001eJ\r\u0010Q\u001a\u00020\f¢\u0006\u0004\bQ\u0010\u001eJ\u0017\u0010l\u001a\u00020\f2\u0006\u0010Q\u001a\u00020PH\u0002¢\u0006\u0004\bl\u0010SJ\u0015\u0010n\u001a\u00020\f2\u0006\u0010m\u001a\u00020\u0019¢\u0006\u0004\bn\u0010oJ\r\u0010p\u001a\u00020\f¢\u0006\u0004\bp\u0010\u001eJ\u000f\u0010q\u001a\u00020\fH\u0002¢\u0006\u0004\bq\u0010\u001eJ\u000f\u0010r\u001a\u00020\fH\u0002¢\u0006\u0004\br\u0010\u001eJ\r\u0010s\u001a\u00020\f¢\u0006\u0004\bs\u0010\u001eJ\r\u0010t\u001a\u00020\f¢\u0006\u0004\bt\u0010\u001eJ\r\u0010u\u001a\u00020\f¢\u0006\u0004\bu\u0010\u001eJ\u0015\u0010v\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\bv\u0010\"J\r\u0010w\u001a\u00020\f¢\u0006\u0004\bw\u0010\u001eJ\r\u0010x\u001a\u00020\f¢\u0006\u0004\bx\u0010\u001eJ\u0017\u0010x\u001a\u00020\f2\b\u0010?\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bx\u0010yJ\u000f\u0010z\u001a\u00020\fH\u0002¢\u0006\u0004\bz\u0010\u001eJ\u0017\u0010}\u001a\u00020\f2\u0006\u0010|\u001a\u00020{H\u0002¢\u0006\u0004\b}\u0010~J\u000f\u0010\u007f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u007f\u0010\u001eJ\u0011\u0010\u0080\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0080\u0001\u0010\u001eJ\u0018\u0010\u0082\u0001\u001a\u00020\f2\u0007\u0010\u0081\u0001\u001a\u00020\u0004¢\u0006\u0005\b\u0082\u0001\u0010OJ$\u0010\u0085\u0001\u001a\u00020\f2\u0007\u0010\u0083\u0001\u001a\u00020\u00042\t\b\u0002\u0010\u0084\u0001\u001a\u00020P¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\"\u0010\u0089\u0001\u001a\u00020\f2\u0007\u0010\u0087\u0001\u001a\u00020)2\u0007\u0010\u0088\u0001\u001a\u00020)¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0019\u0010\u008b\u0001\u001a\u00020\f2\b\u0010K\u001a\u0004\u0018\u00010F¢\u0006\u0005\b\u008b\u0001\u0010fJ\u0019\u0010\u008d\u0001\u001a\u00020P2\u0007\u0010\u008c\u0001\u001a\u00020P¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001b\u0010\u0090\u0001\u001a\u00020P2\u0007\u0010\u008f\u0001\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0019\u0010\u0092\u0001\u001a\u00020\f2\u0006\u0010^\u001a\u00020\u0004H\u0002¢\u0006\u0005\b\u0092\u0001\u0010OJ\u0019\u0010\u0093\u0001\u001a\u00020\f2\b\u0010K\u001a\u0004\u0018\u00010F¢\u0006\u0005\b\u0093\u0001\u0010fJ\u001b\u0010\u0095\u0001\u001a\u00020\f2\u0007\u0010\u0094\u0001\u001a\u00020)H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\"\u0010\u0097\u0001\u001a\u00020P2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001c\u0010\u009a\u0001\u001a\u00020\f2\t\b\u0002\u0010\u0099\u0001\u001a\u00020PH\u0002¢\u0006\u0005\b\u009a\u0001\u0010SJ\u0011\u0010\u009b\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b\u009b\u0001\u0010\u001eJ\u000f\u0010\u009c\u0001\u001a\u00020\f¢\u0006\u0005\b\u009c\u0001\u0010\u001eJ\u000f\u0010\u009d\u0001\u001a\u00020\f¢\u0006\u0005\b\u009d\u0001\u0010\u001eJ\u000f\u0010\u009e\u0001\u001a\u00020\f¢\u0006\u0005\b\u009e\u0001\u0010\u001eJ\u000f\u0010\u009f\u0001\u001a\u00020\f¢\u0006\u0005\b\u009f\u0001\u0010\u001eJ\u000f\u0010 \u0001\u001a\u00020\f¢\u0006\u0005\b \u0001\u0010\u001eJ\u000f\u0010¡\u0001\u001a\u00020\f¢\u0006\u0005\b¡\u0001\u0010\u001eJ\u0011\u0010¢\u0001\u001a\u00020\fH\u0002¢\u0006\u0005\b¢\u0001\u0010\u001eJ\u000f\u0010£\u0001\u001a\u00020\f¢\u0006\u0005\b£\u0001\u0010\u001eR\u001a\u0010¥\u0001\u001a\u00030¤\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001a\u0010¨\u0001\u001a\u00030§\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R'\u0010ª\u0001\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bª\u0001\u0010«\u0001\u001a\u0005\b¬\u0001\u0010X\"\u0005\b\u00ad\u0001\u0010SR\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R,\u0010²\u0001\u001a\u0005\u0018\u00010±\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R\u0019\u0010¸\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R'\u0010º\u0001\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bº\u0001\u0010»\u0001\u001a\u0005\b¼\u0001\u0010>\"\u0005\b½\u0001\u0010OR)\u0010¿\u0001\u001a\u00020\u00042\u0007\u0010¾\u0001\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b¿\u0001\u0010»\u0001\u001a\u0005\bÀ\u0001\u0010>R\u001b\u0010Á\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u001a\u0010Ä\u0001\u001a\u00030Ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u000f\n\u0005\b\u0003\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R)\u0010É\u0001\u001a\u00020P2\u0007\u0010¾\u0001\u001a\u00020P8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÉ\u0001\u0010«\u0001\u001a\u0005\bÉ\u0001\u0010XR\u0019\u0010Ê\u0001\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010«\u0001R)\u0010Ë\u0001\u001a\u00020P2\u0007\u0010¾\u0001\u001a\u00020P8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bË\u0001\u0010«\u0001\u001a\u0005\bË\u0001\u0010XR(\u0010\u008c\u0001\u001a\u00020P2\u0006\u00100\u001a\u00020P8\u0002@BX\u0082\u000e¢\u0006\u000f\n\u0006\b\u008c\u0001\u0010«\u0001\"\u0005\b\u008d\u0001\u0010SR\u0019\u0010Ì\u0001\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010«\u0001R\u0019\u0010\u0084\u0001\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010«\u0001R\u001d\u0010Î\u0001\u001a\u00030Í\u00018\u0006¢\u0006\u0010\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R\u0019\u0010Ò\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R4\u0010e\u001a\u001f\u0012\u0013\u0012\u00110F¢\u0006\f\bJ\u0012\b\b.\u0012\u0004\b\b(K\u0012\u0004\u0012\u00020\f\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\be\u0010Ô\u0001R*\u0010Õ\u0001\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001\"\u0005\bÙ\u0001\u0010&R\u0019\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\u000e\n\u0005\b\u0005\u0010»\u0001\u001a\u0005\bÚ\u0001\u0010>R\u0019\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0005\b\u0007\u0010Û\u0001\u001a\u0005\bÜ\u0001\u0010DR\u0019\u0010\u008f\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010¹\u0001R\u0019\u0010Ý\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010»\u0001R\u0019\u0010Þ\u0001\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010»\u0001R)\u0010ß\u0001\u001a\u00020\u00042\u0007\u0010¾\u0001\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bß\u0001\u0010»\u0001\u001a\u0005\bà\u0001\u0010>R,\u0010$\u001a\u0004\u0018\u00010#2\t\u0010¾\u0001\u001a\u0004\u0018\u00010#8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b$\u0010Ö\u0001\u001a\u0006\bá\u0001\u0010Ø\u0001R)\u0010â\u0001\u001a\u00020\u00042\u0007\u0010¾\u0001\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bâ\u0001\u0010»\u0001\u001a\u0005\bã\u0001\u0010>R\u001b\u0010ä\u0001\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001¨\u0006ç\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayerService;", "Lcom/finogeeks/lib/applet/media/video/player/media/IMediaCallback;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "", "pageId", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;", "playerOptions", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;ILcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;)V", "Lcom/finogeeks/lib/applet/media/video/player/media/IMediaControl;", "iMediaControl", "", "onPrepared", "(Lcom/finogeeks/lib/applet/media/video/player/media/IMediaControl;)V", "onCompletion", "onSeekComplete", "what", "extra", "onInfo", "(Lcom/finogeeks/lib/applet/media/video/player/media/IMediaControl;II)V", "width", "height", "onVideoSizeChanged", "onError", "", "percent", "onBufferingUpdate", "(Lcom/finogeeks/lib/applet/media/video/player/media/IMediaControl;F)V", "abandonAudioFocus", "()V", "Lcom/finogeeks/lib/applet/media/video/player/PlayListener;", "playListener", "addPlayListener", "(Lcom/finogeeks/lib/applet/media/video/player/PlayListener;)V", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "videoPlayer", "bindVideoPlayer", "(Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;)V", "cancelCVBG", "cleanPlayListener", "", "factoryClassName", "Lcom/finogeeks/lib/applet/media/video/player/factory/MediaFactory;", "createFactoryByReflection", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/media/video/player/factory/MediaFactory;", "name", "", "value", "dispatchOptionsValueChanged", "(Ljava/lang/String;Ljava/lang/Object;)V", "exitFullScreenAction", "versionString", "", "extractHarmonyOSVersion", "(Ljava/lang/String;)D", "className", "Ljava/lang/Class;", "Lcom/finogeeks/lib/applet/media/video/player/media/BaseMedia;", "getDecoderClass", "(Ljava/lang/String;)Ljava/lang/Class;", "getDuration", "()I", "direction", "getFullscreenOrientation", "(Ljava/lang/Integer;)I", "getMediaFactory", "getPlayerOption", "()Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;", "getPosition", "Landroid/view/Surface;", "getSurface", "()Landroid/view/Surface;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "surface", "callback", "(Lkotlin/jvm/functions/Function1;)V", "handleBufferingEvents", "(I)V", "", "play", "handlePlayerAction", "(Z)V", "handleStreamInterruption", "(II)V", "initAudioFocus", "isFullScreenMode", "()Z", "isHarmonyOS_4_2_orHigher", "isOtherAppPlayingAudio", "isPaused", "isPlaying", "isReadyForPlay", "status", "manageScreenOnFeature", "iMediaCallback", "newMediaControl", "(Lcom/finogeeks/lib/applet/media/video/player/media/IMediaCallback;Ljava/lang/Class;)Lcom/finogeeks/lib/applet/media/video/player/media/IMediaControl;", "onPagePause", "onPageResume", "onSurfaceAvailable", "(Landroid/view/Surface;)V", "onSurfaceDestroyed", "openAppSettings", "pause", "pauseOperation", "pausePlayback", "playAfterPrepared", "speed", "playBackRateAction", "(F)V", "playOperation", "prepareMediaPlayer", "prepareMediaPlayerWithChecks", "reanchorSeekToInAdvance", "release", "releaseAll", "removePlayListener", "requestAudioFocus", "requestFullScreenAction", "(Ljava/lang/Integer;)V", "requestNotificationPermission", "Landroid/app/Activity;", q2.b, "requestPermissionWithFramework", "(Landroid/app/Activity;)V", "resetParameters", "resumePlayback", "position", "seekAction", "duration", "isSendEvent", "seekTo", "(IZ)V", "text", TypedValues.Custom.S_COLOR, "sendDanmuAction", "(Ljava/lang/String;Ljava/lang/String;)V", "setControlSurface", "isMute", "setMute", "(Z)Z", "rate", "setSpeed", "(F)Z", "setState", "setSurface", ImagesContract.URL, "setup", "(Ljava/lang/String;)V", "shouldIgnoreError", "(II)Z", "isRetry", "showBackgroundPlaybackNotification", "showBackgroundView", "start", "startBackgroundPlayback", "startBackgroundView", "stopBackgroundPlayback", "stopBackgroundView", "stopOperation", "stopPlayback", "updatePlaybackState", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "audioFocusChangeListener", "Landroid/media/AudioManager$OnAudioFocusChangeListener;", "Landroid/media/AudioManager;", "audioManager", "Landroid/media/AudioManager;", "autoPlayIfResumeNative", "Z", "getAutoPlayIfResumeNative", "setAutoPlayIfResumeNative", "Lcom/finogeeks/lib/applet/media/video/player/service/BackgroundPlaybackManager;", "backgroundPlaybackManager", "Lcom/finogeeks/lib/applet/media/video/player/service/BackgroundPlaybackManager;", "Landroid/graphics/Bitmap;", "backgroundPlayingCover", "Landroid/graphics/Bitmap;", "getBackgroundPlayingCover", "()Landroid/graphics/Bitmap;", "setBackgroundPlayingCover", "(Landroid/graphics/Bitmap;)V", "bufferedPercent", "F", "currentMode", "I", "getCurrentMode", "setCurrentMode", "<set-?>", "currentState", "getCurrentState", "directionForFullScreen", "Ljava/lang/Integer;", "Lcom/finogeeks/lib/applet/media/video/player/HandlePlayListener;", "handlePlayListener", "Lcom/finogeeks/lib/applet/media/video/player/HandlePlayListener;", "Lcom/finogeeks/lib/applet/main/host/Host;", "getHost", "()Lcom/finogeeks/lib/applet/main/host/Host;", "isActivityPaused", "isExternalAudioPlaying", "isInBackgroundPlayback", "isPagePaused", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleObserverAdapter;", "lifecycleObserver", "Lcom/finogeeks/lib/applet/lifecycle/LifecycleObserverAdapter;", "getLifecycleObserver", "()Lcom/finogeeks/lib/applet/lifecycle/LifecycleObserverAdapter;", "mediaControl", "Lcom/finogeeks/lib/applet/media/video/player/media/IMediaControl;", "Lkotlin/jvm/functions/Function1;", "originVideoPlayer", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "getOriginVideoPlayer", "()Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "setOriginVideoPlayer", "getPageId", "Lcom/finogeeks/lib/applet/media/video/player/model/PlayerOptions;", "getPlayerOptions", "seekToInAdvance", "urlMode", "videoHeight", "getVideoHeight", "getVideoPlayer", "videoWidth", "getVideoWidth", "vpSurface", "Landroid/view/Surface;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VideoPlayerService implements IMediaCallback {
    private final Host A;
    private final int B;
    private final PlayerOptions C;
    private Surface a;
    private IMediaControl b;
    private Function1<? super Surface, Unit> c;
    private Bitmap d;
    private VideoPlayer e;
    private VideoPlayer f;
    private int g;
    private int h;
    private int i;
    private com.finogeeks.lib.applet.h.video.player.a j;
    private boolean k;
    private float l;
    private int m;
    private int n;
    private boolean o;
    private boolean p;
    private boolean q;
    private boolean r;
    private Integer s;
    private final LifecycleObserverAdapter t;
    private float u;
    private AudioManager v;
    private AudioManager.OnAudioFocusChangeListener w;
    private boolean x;
    private BackgroundPlaybackManager y;
    private boolean z;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.f$a */
    /* JADX INFO: compiled from: VideoPlayerService.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.f$b */
    /* JADX INFO: compiled from: VideoPlayerService.kt */
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoControlView g;
            VideoPlayer f = VideoPlayerService.this.getF();
            if (f != null && (g = f.getG()) != null) {
                g.setBackgroundColor(0);
            }
            VideoPlayer f2 = VideoPlayerService.this.getF();
            if (f2 != null) {
                f2.m();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.f$c */
    /* JADX INFO: compiled from: VideoPlayerService.kt */
    public static final class c implements PlayListener {
        c() {
        }

        @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
        public void a(int i, Integer... extra) {
            Intrinsics.checkParameterIsNotNull(extra, "extra");
            PlayListener.a.a(this, i, extra);
        }

        @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
        public void a(int i) {
            if (i == 2) {
                VideoPlayerService.this.d(true);
                VideoPlayerService.this.b(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.f$d */
    /* JADX INFO: compiled from: VideoPlayerService.kt */
    public static final class d implements AudioManager.OnAudioFocusChangeListener {
        d() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            if (i == -3 || i == -2) {
                VideoPlayerService.this.x = true;
                return;
            }
            if (i == -1) {
                VideoPlayerService.this.x = true;
            } else if (i == 1 || i == 2) {
                VideoPlayerService.this.x = false;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.f$e */
    /* JADX INFO: compiled from: VideoPlayerService.kt */
    public static final class e extends LifecycleObserverAdapter {
        e() {
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onDestroy() {
            super.onDestroy();
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onPause() {
            super.onPause();
            FLog.d$default("VideoPlayerService", "Activity onPause...", null, 4, null);
            VideoPlayerService.this.o = true;
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onResume() {
            super.onResume();
            FLog.d$default("VideoPlayerService", "Activity onResume...", null, 4, null);
            VideoPlayerService.this.o = false;
            if (VideoPlayerService.this.getZ()) {
                VideoPlayerService.this.M();
                if (!VideoPlayerService.this.v() && VideoPlayerService.this.getP()) {
                    VideoPlayerService.a(VideoPlayerService.this, false, 1, (Object) null);
                }
            } else if (VideoPlayerService.this.getP() && VideoPlayerService.this.getH() == 4) {
                VideoPlayerService.a(VideoPlayerService.this, false, 1, (Object) null);
            }
            VideoPlayerService.this.b(false);
        }

        @Override // com.finogeeks.lib.applet.lifecycle.LifecycleObserverAdapter, com.finogeeks.lib.applet.lifecycle.LifecycleObserver
        public void onStop() {
            super.onStop();
            FLog.d$default("VideoPlayerService", "Activity onStop...", null, 4, null);
            if (!VideoPlayerService.this.getZ() && VideoPlayerService.this.v()) {
                if (com.finogeeks.lib.applet.utils.f.f(VideoPlayerService.this.getA().getL()) || VideoPlayerService.this.m().getAutoPauseIfOpenNative()) {
                    VideoPlayerService.a(VideoPlayerService.this, false, 1, (Object) null);
                    VideoPlayerService.this.b(true);
                }
                VideoPlayerService.this.a();
            }
            VideoPlayerService.this.K();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.f$f */
    /* JADX INFO: compiled from: VideoPlayerService.kt */
    static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoPlayerService.this.a(true);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.f$g */
    /* JADX INFO: compiled from: VideoPlayerService.kt */
    static final class g extends Lambda implements Function0<Unit> {
        g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FLog.d$default("VideoPlayerService", "Notification permission granted via framework", null, 4, null);
            VideoPlayerService.this.Y();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.f$h */
    /* JADX INFO: compiled from: VideoPlayerService.kt */
    static final class h extends Lambda implements Function1<String[], Unit> {
        h() {
            super(1);
        }

        public final void a(String[] deniedPermissions) {
            Intrinsics.checkParameterIsNotNull(deniedPermissions, "deniedPermissions");
            FLog.w$default("VideoPlayerService", "Notification permission denied via framework: " + deniedPermissions, null, 4, null);
            VideoPlayerService.this.Y();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String[] strArr) {
            a(strArr);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.f$i */
    /* JADX INFO: compiled from: VideoPlayerService.kt */
    static final class i extends Lambda implements Function1<Boolean, Unit> {
        i() {
            super(1);
        }

        public final void a(boolean z) {
            if (!z) {
                VideoPlayerService.this.b(true);
            }
            VideoPlayerService.a(VideoPlayerService.this, false, 1, (Object) null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    public VideoPlayerService(Host host, int i2, PlayerOptions playerOptions) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(playerOptions, "playerOptions");
        this.A = host;
        this.B = i2;
        this.C = playerOptions;
        this.i = 100;
        this.j = new com.finogeeks.lib.applet.h.video.player.a();
        this.k = playerOptions.getMuted();
        this.l = 1.0f;
        this.r = true;
        this.s = playerOptions.getDirection();
        e eVar = new e();
        this.t = eVar;
        int i3 = com.finogeeks.lib.applet.media.p006video.p007player.videoview.g.a[playerOptions.getDecoderType().ordinal()];
        this.b = a(this, i3 != 1 ? i3 != 2 ? AndroidMedia.class : c("com.finogeeks.finclip.plugins.media.player.ijk.IjkMedia") : c("com.finogeeks.finclip.plugins.media.player.ijk.ExoMedia"));
        this.g = (int) (playerOptions.getInitialTime() * 1000);
        Q();
        host.getLifecycleRegistry().addObserver(eVar);
        this.x = true;
    }

    private final void Q() {
        Object systemService = this.A.getL().getSystemService("audio");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.media.AudioManager");
        }
        this.v = (AudioManager) systemService;
        this.w = new d();
    }

    private final boolean R() {
        try {
            String str = Build.MANUFACTURER;
            Intrinsics.checkExpressionValueIsNotNull(str, "Build.MANUFACTURER");
            if (str == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = str.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
            if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "huawei", false, 2, (Object) null)) {
                return false;
            }
            String version = Build.VERSION.INCREMENTAL;
            Intrinsics.checkExpressionValueIsNotNull(version, "version");
            double dB = b(version);
            FLog.d$default("VideoPlayerService", "HarmonyOS detected, version: " + dB + ", INCREMENTAL: " + version, null, 4, null);
            return dB >= 4.2d;
        } catch (Exception e2) {
            FLog.e("VideoPlayerService", "Failed to detect HarmonyOS version", e2);
            return false;
        }
    }

    private final void S() {
        this.b.doPause();
        e(4);
        this.j.a(13, new Integer[0]);
    }

    private final void T() {
        VideoPlayer videoPlayer;
        VideoControlView g2;
        VideoPlayer videoPlayer2 = this.f;
        if (Intrinsics.areEqual((Object) (videoPlayer2 != null ? Boolean.valueOf(videoPlayer2.getH()) : null), (Object) true) && (videoPlayer = this.f) != null && (g2 = videoPlayer.getG()) != null) {
            g2.setBackgroundColor(-16777216);
        }
        this.b.setSurface(this.a);
        if (this.b.doPrepare(this.A.getL(), this.C.getSrc(), null, null)) {
            e(1);
            this.j.a(10, new Integer[0]);
        }
    }

    private final void U() {
        T();
    }

    private final void V() {
        FLog.d$default("VideoPlayerService", "requestNotificationPermission called", null, 4, null);
        try {
            if (ActivityCompat.shouldShowRequestPermissionRationale(this.A.getL(), "android.permission.POST_NOTIFICATIONS")) {
                Y();
            } else {
                a(this.A.getL());
            }
        } catch (Exception e2) {
            FLog.e("VideoPlayerService", "Failed to request notification permission", e2);
        }
    }

    private final void W() {
        this.m = 0;
        this.n = 0;
        this.g = (int) (this.C.getInitialTime() * 1000);
    }

    private final void X() {
        this.b.doPlay();
        e(3);
        this.j.a(12, new Integer[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y() {
        this.z = true;
        this.j.a(24, new Integer[0]);
    }

    private final void Z() {
        if (this.h == 5 && n() == 0) {
            return;
        }
        if (v()) {
            this.b.doPause();
        }
        a(0, false);
        e(5);
        this.j.a(14, new Integer[0]);
    }

    private final boolean b(int i2, int i3) {
        return i2 == 38 || i2 == -38 || i2 == -19;
    }

    public final void A() {
        if (this.h == 3) {
            a(this, false, 1, (Object) null);
        }
    }

    public final void B() {
        if (v()) {
            a(this, false, 1, (Object) null);
        }
    }

    public final void C() {
        if (this.h != 3) {
            a(this, false, 1, (Object) null);
        }
    }

    public final void D() {
        if (v()) {
            return;
        }
        a(this, false, 1, (Object) null);
    }

    public final void E() {
        this.g = (int) (this.C.getInitialTime() * 1000);
    }

    public final void F() {
        BackgroundPlaybackManager backgroundPlaybackManager = this.y;
        if (backgroundPlaybackManager != null) {
            backgroundPlaybackManager.b();
        }
        this.y = null;
        this.b.release();
        W();
        this.j.a(88, new Integer[0]);
        this.d = null;
    }

    public final void G() {
        F();
        this.j.a();
        this.e = null;
        this.A.getLifecycleRegistry().removeObserver(this.t);
    }

    public final void H() {
        AudioManager audioManager = this.v;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
        }
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.w;
        if (onAudioFocusChangeListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioFocusChangeListener");
        }
        int iRequestAudioFocus = audioManager.requestAudioFocus(onAudioFocusChangeListener, 3, 1);
        if (iRequestAudioFocus == 1) {
            FLog.i$default("VideoPlayerService", "requestAudioFocus result:" + iRequestAudioFocus, null, 4, null);
        }
    }

    public final void I() {
        FLog.d$default("VideoPlayerService", "requestFullScreenAction currentPosition = " + n(), null, 4, null);
        PlayerWindowManager.INSTANCE.startFullscreenMode(this.A, this.B, this.C.getVideoPlayerId(), a(this, (Integer) null, 1, (Object) null));
    }

    public final void J() {
        if (this.C.getSrc().length() == 0) {
            FLog.i$default("VideoPlayerService", "Video URL is null or empty, skipping playback", null, 4, null);
            e(7);
        } else if (StringsKt.startsWith$default(this.C.getSrc(), PlayerOptions.SRC_NOT_EXISTS, false, 2, (Object) null)) {
            e(7);
            this.j.a(17, 1000);
        } else {
            e(this.C.getSrc());
            U();
        }
    }

    public final void K() {
        if (this.z) {
            b(this, false, 1, null);
        }
    }

    public final void L() {
        if (Build.VERSION.SDK_INT >= 28 && this.A.getL().getApplicationInfo().targetSdkVersion >= 28 && !ContextKt.isPermissionDeclared(this.A.getL(), "android.permission.FOREGROUND_SERVICE")) {
            FLog.e$default("VideoPlayerService", "No permission(Manifest.permission.FOREGROUND_SERVICE) declared in manifest file", null, 4, null);
            this.j.a(17, 1001);
            return;
        }
        boolean z = Build.VERSION.SDK_INT >= 33 || R();
        StringBuilder sb = new StringBuilder("needRequestPermission = ");
        sb.append(z);
        sb.append(" (Android13+: ");
        sb.append(Build.VERSION.SDK_INT >= 33);
        sb.append(", HarmonyOS4.2+: ");
        sb.append(R());
        sb.append(g4.l);
        FLog.d$default("VideoPlayerService", sb.toString(), null, 4, null);
        if (!z || ContextCompat.checkSelfPermission(this.A.getL(), "android.permission.POST_NOTIFICATIONS") == 0) {
            Y();
        } else {
            FLog.w$default("VideoPlayerService", "POST_NOTIFICATIONS permission not granted", null, 4, null);
            V();
        }
    }

    public final void M() {
        BackgroundPlaybackManager backgroundPlaybackManager;
        if (!this.z || (backgroundPlaybackManager = this.y) == null) {
            return;
        }
        backgroundPlaybackManager.a();
    }

    public final void N() {
        this.z = false;
        this.j.a(25, new Integer[0]);
        this.d = null;
    }

    public final void O() {
        Z();
    }

    public final void P() {
        BackgroundPlaybackManager backgroundPlaybackManager;
        if (!this.z || (backgroundPlaybackManager = this.y) == null) {
            return;
        }
        backgroundPlaybackManager.a(v(), this.C.getTitle(), this.C.getBackgroundPoster(this.A));
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getP() {
        return this.p;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Bitmap getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getI() {
        return this.i;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getH() {
        return this.h;
    }

    public final int h() {
        return this.b.getDuration();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Host getA() {
        return this.A;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final VideoPlayer getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getB() {
        return this.B;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final PlayerOptions getC() {
        return this.C;
    }

    public final PlayerOptions m() {
        return this.C;
    }

    public final int n() {
        return this.b.getCurrentPosition();
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Surface getA() {
        return this.a;
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaCallback
    public void onBufferingUpdate(IMediaControl iMediaControl, float percent) {
        Intrinsics.checkParameterIsNotNull(iMediaControl, "iMediaControl");
        FLog.d$default("VideoPlayerService", "onBufferingUpdate... percent = " + percent, null, 4, null);
        if (this.u == percent) {
            return;
        }
        this.u = percent;
        this.j.a(20, Integer.valueOf((int) (percent * 100)));
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaCallback
    public void onCompletion(IMediaControl iMediaControl) {
        Intrinsics.checkParameterIsNotNull(iMediaControl, "iMediaControl");
        FLog.d$default("VideoPlayerService", "Completion Background:" + this.z + ", isActivityPaused:" + this.o, null, 4, null);
        if (this.C.getLoop()) {
            e(6);
            this.j.a(19, new Integer[0]);
            a(this, 0, false, 2, null);
            this.b.doPlay();
            e(3);
            this.j.a(12, new Integer[0]);
            return;
        }
        if (this.z && !this.o) {
            M();
        }
        a(this, 0, false, 2, null);
        e(6);
        this.j.a(19, new Integer[0]);
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaCallback
    public void onError(IMediaControl iMediaControl, int what, int extra) {
        Intrinsics.checkParameterIsNotNull(iMediaControl, "iMediaControl");
        FLog.e$default("VideoPlayerService", "onError what:" + what + " extra:" + extra, null, 4, null);
        if (b(what, extra)) {
            return;
        }
        this.g = n();
        e(7);
        this.j.a(17, Integer.valueOf(what), Integer.valueOf(extra));
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaCallback
    public void onInfo(IMediaControl iMediaControl, int what, int extra) {
        Intrinsics.checkParameterIsNotNull(iMediaControl, "iMediaControl");
        FLog.d$default("VideoPlayerService", "onInfo what=" + what + " extra=" + extra, null, 4, null);
        a(what, extra);
        c(what);
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaCallback
    public void onPrepared(IMediaControl iMediaControl) {
        Intrinsics.checkParameterIsNotNull(iMediaControl, "iMediaControl");
        e(2);
        this.j.a(11, new Integer[0]);
        m228c(this.k);
        a(this.g, false);
        d(false);
        a(iMediaControl);
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaCallback
    public void onSeekComplete(IMediaControl iMediaControl) {
        Intrinsics.checkParameterIsNotNull(iMediaControl, "iMediaControl");
        FLog.d$default("VideoPlayerService", "onSeekComplete", null, 4, null);
        if (this.r) {
            this.j.a(21, Integer.valueOf(iMediaControl.getCurrentPosition()));
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.p007player.media.IMediaCallback
    public void onVideoSizeChanged(IMediaControl iMediaControl, int width, int height) {
        Intrinsics.checkParameterIsNotNull(iMediaControl, "iMediaControl");
        FLog.d$default("VideoPlayerService", "onVideoSizeChanged width:" + width + " height:" + height, null, 4, null);
        this.m = width;
        this.n = height;
        this.j.a(18, Integer.valueOf(width), Integer.valueOf(height));
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getN() {
        return this.n;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final VideoPlayer getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getM() {
        return this.m;
    }

    public final boolean s() {
        return this.i == 101;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getZ() {
        return this.z;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getX() {
        return this.x;
    }

    public final boolean v() {
        return this.b.isPlaying();
    }

    public final boolean w() {
        int i2 = this.h;
        return i2 >= 2 && i2 != 7;
    }

    public final void x() {
        this.q = true;
        if (v() && this.C.getAutoPauseIfNavigate()) {
            a(this, false, 1, (Object) null);
            this.p = true;
        }
    }

    public final void y() {
        this.q = false;
        if (this.p && this.h == 4 && this.C.getAutoPauseIfNavigate()) {
            a(this, false, 1, (Object) null);
        }
        this.p = false;
    }

    public final void z() {
        this.a = null;
        VideoPlayer videoPlayer = this.e;
        if (Intrinsics.areEqual((Object) (videoPlayer != null ? Boolean.valueOf(ViewAttachLifecycleListener.b.a(videoPlayer, null, 1, null)) : null), (Object) true)) {
            return;
        }
        this.b.setSurface(null);
    }

    private final void c(boolean z) {
        this.k = z;
        float f2 = z ? 0.0f : 1.0f;
        this.b.setVolume(f2, f2);
    }

    private final void d(int i2) {
        if (i2 == 3) {
            com.finogeeks.lib.applet.h.video.player.d.a.c(this.A.getL());
        } else {
            com.finogeeks.lib.applet.h.video.player.d.a.b(this.A.getL());
        }
    }

    private final void e(String str) {
        com.finogeeks.lib.applet.h.video.player.d.a.a(str);
        e(0);
    }

    public final void b(VideoPlayer videoPlayer) {
        this.f = videoPlayer;
    }

    public final void a(Bitmap bitmap) {
        this.d = bitmap;
    }

    public final void b(int i2) {
        this.i = i2;
    }

    private final void e(int i2) {
        FLog.d$default("VideoPlayerService", "updateVideoPlayerState status:" + i2, null, 4, null);
        d(i2);
        this.h = i2;
        this.j.a(i2);
    }

    public final void a(VideoPlayer videoPlayer) {
        Intrinsics.checkParameterIsNotNull(videoPlayer, "videoPlayer");
        this.e = videoPlayer;
    }

    public final void b(boolean z) {
        this.p = z;
    }

    public static /* synthetic */ void a(VideoPlayerService videoPlayerService, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        videoPlayerService.a(z);
    }

    private final boolean b(float f2) {
        float fCoerceIn = RangesKt.coerceIn(f2, 0.25f, 2.0f);
        this.l = fCoerceIn;
        if (fCoerceIn == 1.0f) {
            return this.b.setSpeed(fCoerceIn);
        }
        boolean speed = this.b.setSpeed(fCoerceIn);
        if (!speed) {
            this.l = 1.0f;
            this.b.setSpeed(1.0f);
        }
        return speed;
    }

    private final MediaFactory d(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1314211938) {
            if (iHashCode == 1707395856 && str.equals("com.finogeeks.finclip.plugins.media.player.ijk.IjkMedia")) {
                return a("com.finogeeks.finclip.plugins.media.player.ijk.IjkMediaFactory");
            }
        } else if (str.equals("com.finogeeks.finclip.plugins.media.player.ijk.ExoMedia")) {
            return a("com.finogeeks.finclip.plugins.media.player.ijk.IjkExoMediaFactory");
        }
        return new AndroidMediaFactory();
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public final boolean m228c(boolean z) {
        c(z);
        float f2 = z ? 0.0f : 1.0f;
        return this.b.setVolume(f2, f2);
    }

    public final void a(boolean z) {
        PlayerOptions r;
        switch (this.h) {
            case 0:
                U();
                break;
            case 1:
                a(new c());
                break;
            case 2:
            case 4:
            case 5:
            case 6:
                X();
                break;
            case 3:
                if (!z) {
                    S();
                }
                break;
            case 7:
                T();
                break;
        }
        StringBuilder sb = new StringBuilder();
        VideoPlayer videoPlayer = this.e;
        sb.append((videoPlayer == null || (r = videoPlayer.getR()) == null) ? null : r.getVideoPlayerId());
        sb.append(" handlePlayerAction currentState : ");
        sb.append(this.h);
        FLog.d$default("VideoPlayerService", sb.toString(), null, 4, null);
    }

    private final void e(boolean z) {
        if (this.y == null) {
            this.y = new BackgroundPlaybackManager(this.A, this.C.getVideoPlayerId());
        }
        String title = this.C.getTitle();
        String backgroundPoster = this.C.getBackgroundPoster(this.A);
        int iH = h();
        BackgroundPlaybackManager backgroundPlaybackManager = this.y;
        if (backgroundPlaybackManager != null) {
            backgroundPlaybackManager.a(title, backgroundPoster, iH, v(), new i());
        }
        this.z = true;
        this.j.a(24, new Integer[0]);
        FLog.d$default("VideoPlayerService", "Background playback started successfully", null, 4, null);
    }

    public final void c(Surface surface) {
        this.a = surface;
        this.b.setSurface(surface);
    }

    private final void c(int i2) {
        if (i2 == 3) {
            FLog.d$default("VideoPlayerService", "MEDIA_INFO_VIDEO_RENDERING_START", null, 4, null);
            this.j.a(23, new Integer[0]);
        } else if (i2 == 701) {
            this.j.a(15, Integer.valueOf(n()));
        } else {
            if (i2 != 702) {
                return;
            }
            this.j.a(16, Integer.valueOf(n()));
        }
    }

    private final Class<? extends BaseMedia> c(String str) {
        try {
            Class cls = Class.forName(str);
            if (cls != null) {
                return cls;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<out com.finogeeks.lib.applet.media.video.player.media.BaseMedia>");
        } catch (ClassNotFoundException unused) {
            FLog.w$default("VideoPlayerService", "解码器类 " + str + " 不存在，使用默认AndroidMedia", null, 4, null);
            return AndroidMedia.class;
        }
    }

    public final void b(PlayListener playListener) {
        Intrinsics.checkParameterIsNotNull(playListener, "playListener");
        this.j.b(playListener);
    }

    public final void b() {
        this.j.a();
    }

    public final void b(Surface surface) {
        this.b.setSurface(surface);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002c  */
    private final int b(Integer num) {
        int i2;
        if (num != null && num.intValue() == 0) {
            i2 = 1;
        } else if (num != null && num.intValue() == 90) {
            i2 = 0;
        } else if (num != null && num.intValue() == -90) {
            i2 = 8;
        } else if (this.m < this.n) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        FLog.d$default("VideoPlayerService", "getFullscreenOrientation  direction = " + num + ", result = " + i2, null, 4, null);
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(boolean z) {
        if (this.C.getAutoplay() || z) {
            if (this.o && this.C.getAutoPauseIfOpenNative()) {
                return;
            }
            if (this.q && this.C.getAutoPauseIfNavigate()) {
                return;
            }
            f1.a().postDelayed(new f(), 500L);
        }
    }

    public final void c() {
        FLog.d$default("VideoPlayerService", "exitFullScreenAction currentPosition = " + n(), null, 4, null);
        PlayerWindowManager.INSTANCE.stopFullscreenMode(this.A);
    }

    static /* synthetic */ void b(VideoPlayerService videoPlayerService, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        videoPlayerService.e(z);
    }

    private final double b(String str) {
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) new Regex("^10+").replaceFirst(str, ""), new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() < 2) {
                return 0.0d;
            }
            Double doubleOrNull = StringsKt.toDoubleOrNull((String) listSplit$default.get(0));
            double dDoubleValue = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
            Double doubleOrNull2 = StringsKt.toDoubleOrNull((String) listSplit$default.get(1));
            return ((doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d) / 10.0d) + dDoubleValue;
        } catch (Exception e2) {
            FLog.e("VideoPlayerService", "Failed to extract HarmonyOS version", e2);
            return 0.0d;
        }
    }

    public static /* synthetic */ void a(VideoPlayerService videoPlayerService, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = true;
        }
        videoPlayerService.a(i2, z);
    }

    public final void a(int i2, boolean z) {
        if (w()) {
            if (URLUtil.isNetworkUrl(this.C.getSrc()) && !com.finogeeks.lib.applet.modules.common.c.b(this.A.getL()) && this.u > 0 && i2 > h() * this.u) {
                FLog.d$default("VideoPlayerService", "seekTo " + i2 + " returned", null, 4, null);
                return;
            }
            this.r = z;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(i2, 0);
            this.b.seekTo(iCoerceAtLeast);
            this.j.a(22, Integer.valueOf(iCoerceAtLeast));
            FLog.d$default("VideoPlayerService", "seekTo " + iCoerceAtLeast, null, 4, null);
        }
    }

    public final void a(PlayListener playListener) {
        Intrinsics.checkParameterIsNotNull(playListener, "playListener");
        this.j.a(playListener);
    }

    public final void a(Surface surface) {
        Intrinsics.checkParameterIsNotNull(surface, "surface");
        this.a = surface;
        this.b.setSurface(surface);
        Function1<? super Surface, Unit> function1 = this.c;
        if (function1 != null) {
            function1.invoke(surface);
        }
        this.c = null;
    }

    public final void a(Function1<? super Surface, Unit> callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Surface surface = this.a;
        if (surface == null) {
            this.c = callback;
            return;
        }
        if (surface == null) {
            Intrinsics.throwNpe();
        }
        callback.invoke(surface);
    }

    private final IMediaControl a(IMediaCallback iMediaCallback, Class<? extends BaseMedia> cls) {
        String name = cls.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "className.name");
        BaseMedia baseMediaCreateMedia = d(name).createMedia(iMediaCallback);
        if (baseMediaCreateMedia != null) {
            return baseMediaCreateMedia;
        }
        AndroidMedia androidMedia = new AndroidMedia(iMediaCallback);
        FLog.e$default("VideoPlayerService", "Factory failed for " + cls.getName() + ", fallback to AndroidMedia", null, 4, null);
        return androidMedia;
    }

    private final MediaFactory a(String str) {
        try {
            Object objNewInstance = Class.forName(str).newInstance();
            if (objNewInstance != null) {
                return (MediaFactory) objNewInstance;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.media.video.player.factory.MediaFactory");
        } catch (Exception e2) {
            FLog.e$default("VideoPlayerService", "Failed to create factory " + str + ": " + e2.getMessage(), null, 4, null);
            return new AndroidMediaFactory();
        }
    }

    private final void a(IMediaControl iMediaControl) {
        VideoPlayer videoPlayer = this.f;
        if (Intrinsics.areEqual((Object) (videoPlayer != null ? Boolean.valueOf(videoPlayer.getH()) : null), (Object) true)) {
            if (iMediaControl.getVideowidth() > 0 || iMediaControl.getVideoHeight() > 0) {
                f1.a().postDelayed(new b(), 500L);
            }
        }
    }

    private final void a(int i2, int i3) {
        if ((i2 == 804 || i2 == 805) && i3 == -1004) {
            onError(this.b, i2, i3);
        }
    }

    public final void a(String name, Object obj) throws JSONException {
        BackgroundPlaybackManager backgroundPlaybackManager;
        Intrinsics.checkParameterIsNotNull(name, "name");
        FLog.d$default("VideoPlayerService", "dispatchOptionsValueChanged(name=" + name + ", value=" + obj + g4.l, null, 4, null);
        switch (name.hashCode()) {
            case -1992012396:
                if (!name.equals("duration")) {
                    return;
                }
                break;
            case -1489619886:
                if (!name.equals("objectFit")) {
                    return;
                }
                break;
            case -1454320330:
                if (!name.equals("enableDanmu")) {
                    return;
                }
                break;
            case -1030753993:
                if (!name.equals("danmuList")) {
                    return;
                }
                break;
            case -982450867:
                if (!name.equals("poster")) {
                    return;
                }
                break;
            case -962590849:
                if (name.equals("direction")) {
                    this.s = this.C.getDirection();
                    return;
                }
                return;
            case -566933834:
                if (!name.equals("controls")) {
                    return;
                }
                break;
            case 114148:
                if (name.equals("src")) {
                    J();
                    return;
                }
                return;
            case 3327652:
                name.equals("loop");
                return;
            case 104264043:
                if (name.equals("muted")) {
                    if (obj != null) {
                        m228c(((Boolean) obj).booleanValue());
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                }
                return;
            case 109780401:
                if (!name.equals("style")) {
                    return;
                }
                break;
            case 747804969:
                if (!name.equals("position")) {
                    return;
                }
                break;
            case 1233378353:
                if (name.equals("initialTime")) {
                    if (!(obj instanceof Float)) {
                        obj = null;
                    }
                    Float f2 = (Float) obj;
                    int iFloatValue = f2 != null ? (int) (f2.floatValue() * 1000) : 0;
                    if (iFloatValue > 0) {
                        this.g = iFloatValue;
                        if (this.h == 2) {
                            a(this, iFloatValue, false, 2, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1439562083:
                if (name.equals("autoplay")) {
                    if (obj != null) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        if (v() || !zBooleanValue) {
                            return;
                        }
                        a(this, false, 1, (Object) null);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                }
                return;
            case 1618551835:
                if (name.equals("backgroundPoster") && this.z && (backgroundPlaybackManager = this.y) != null) {
                    backgroundPlaybackManager.a(false, this.C.getTitle(), this.C.getBackgroundPoster(this.A));
                    return;
                }
                return;
            case 1964605296:
                name.equals("enableAutoRotation");
                return;
            default:
                return;
        }
        VideoPlayer videoPlayer = this.e;
        if (videoPlayer != null) {
            videoPlayer.a(name, obj);
        }
    }

    public final void a(int i2) {
        FLog.d$default("VideoPlayerService", "seekAction position= " + i2, null, 4, null);
        a(this, i2 * 1000, false, 2, null);
    }

    public final void a(String text, String color) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        Intrinsics.checkParameterIsNotNull(color, "color");
        PlayerOptions.DanmakuItem danmakuItem = new PlayerOptions.DanmakuItem(text, s.a(Integer.valueOf(n())).intValue() / 1000, color);
        VideoPlayer videoPlayer = this.e;
        if (videoPlayer != null) {
            videoPlayer.a(danmakuItem);
        }
    }

    public final void a(float f2) {
        b(f2);
    }

    public final void a(Integer num) {
        PlayerWindowManager.INSTANCE.startFullscreenMode(this.A, this.B, this.C.getVideoPlayerId(), b(num));
    }

    static /* synthetic */ int a(VideoPlayerService videoPlayerService, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0 && (num = videoPlayerService.s) == null) {
            num = videoPlayerService.C.getDirection();
        }
        return videoPlayerService.b(num);
    }

    public final void a() {
        AudioManager audioManager = this.v;
        if (audioManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioManager");
        }
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.w;
        if (onAudioFocusChangeListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioFocusChangeListener");
        }
        audioManager.abandonAudioFocus(onAudioFocusChangeListener);
        this.x = true;
    }

    private final void a(Activity activity) {
        try {
            PermissionKt.askForPermissions(activity, null, "android.permission.POST_NOTIFICATIONS").onGranted(new g()).onDenied(new h()).go();
        } catch (Exception e2) {
            FLog.e("VideoPlayerService", "Failed to request permission with framework", e2);
        }
    }
}

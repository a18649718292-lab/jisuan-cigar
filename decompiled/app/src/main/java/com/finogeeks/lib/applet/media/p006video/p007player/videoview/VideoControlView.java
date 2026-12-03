package com.finogeeks.lib.applet.media.p006video.p007player.videoview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.h.video.player.HandleTouchEvent;
import com.finogeeks.lib.applet.h.video.player.PlayListener;
import com.finogeeks.lib.applet.media.p006video.cast.ui.CastPopupUIController;
import com.finogeeks.lib.applet.media.p006video.cast.ui.CastingBottomBarUIController;
import com.finogeeks.lib.applet.media.p006video.cast.ui.CastingUIActionListener;
import com.finogeeks.lib.applet.media.p006video.cast.ui.VideoData;
import com.finogeeks.lib.applet.media.p006video.p007player.model.PlayerOptions;
import com.finogeeks.lib.applet.media.p006video.server.PlayerWindowManager;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.ext.w;
import com.finogeeks.lib.applet.modules.imageloader.BitmapCallback;
import com.finogeeks.lib.applet.modules.imageloader.ImageLoader;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.page.PageCore;
import com.finogeeks.lib.applet.page.ViewAttachLifecycleListener;
import com.finogeeks.lib.applet.utils.f1;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: VideoControlView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0017*\u0002©\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002â\u0001B/\b\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J'\u0010(\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"2\u0006\u0010&\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u001bH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b*\u0010%J\u0017\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u001bH\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u001bH\u0016¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\u0012H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0012H\u0016¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0012H\u0016¢\u0006\u0004\b2\u00100J\u000f\u00103\u001a\u00020\u0012H\u0016¢\u0006\u0004\b3\u00100J\u000f\u00104\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u00100J\u000f\u00105\u001a\u00020\u0012H\u0002¢\u0006\u0004\b5\u00100J\u000f\u00106\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u00100J\r\u00107\u001a\u00020\u0012¢\u0006\u0004\b7\u00100J\u0017\u0010:\u001a\u00020\u00122\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0012H\u0002¢\u0006\u0004\b<\u00100J\u0017\u0010>\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\rH\u0002¢\u0006\u0004\b>\u0010\u0014J\u001f\u0010@\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\r2\u0006\u0010?\u001a\u000208H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0012H\u0002¢\u0006\u0004\bB\u00100J\u0017\u0010C\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u0012H\u0002¢\u0006\u0004\bE\u00100J\u000f\u0010F\u001a\u00020\u0012H\u0002¢\u0006\u0004\bF\u00100J\u000f\u0010G\u001a\u00020\u0012H\u0002¢\u0006\u0004\bG\u00100J\u0019\u0010I\u001a\u00020\u00122\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0012H\u0002¢\u0006\u0004\bK\u00100J\r\u0010L\u001a\u00020\u001b¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u001bH\u0002¢\u0006\u0004\bN\u0010MJ\u000f\u0010O\u001a\u00020\u001bH\u0002¢\u0006\u0004\bO\u0010MJ/\u0010S\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\r2\u0016\u0010R\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0Q\"\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\rH\u0016¢\u0006\u0004\bU\u0010\u0014J\u001f\u0010V\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\r2\u0006\u0010?\u001a\u000208H\u0016¢\u0006\u0004\bV\u0010AJ\u001f\u0010W\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\r2\u0006\u0010?\u001a\u000208H\u0016¢\u0006\u0004\bW\u0010AJ\u0017\u0010Y\u001a\u00020\u00122\u0006\u0010X\u001a\u00020\rH\u0016¢\u0006\u0004\bY\u0010\u0014J\u0017\u0010[\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\rH\u0016¢\u0006\u0004\b[\u0010\u0014J\u000f\u0010\\\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\\\u00100J\u001f\u0010_\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u001b2\b\b\u0002\u0010^\u001a\u00020\u001b¢\u0006\u0004\b_\u0010`J\u001e\u0010c\u001a\u00020\u00122\f\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00120aH\u0082\b¢\u0006\u0004\bc\u0010dJ/\u0010g\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\r2\u0016\u0010f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010e0Q\"\u0004\u0018\u00010eH\u0002¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\u0012H\u0002¢\u0006\u0004\bi\u00100J\u0017\u0010k\u001a\u00020\u001b2\u0006\u0010j\u001a\u00020\u001bH\u0002¢\u0006\u0004\bk\u0010lJ\u0017\u0010m\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u001bH\u0002¢\u0006\u0004\bm\u0010-J\u0017\u0010n\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u001bH\u0002¢\u0006\u0004\bn\u0010-J\u000f\u0010o\u001a\u00020\u0012H\u0002¢\u0006\u0004\bo\u00100J\u0017\u0010q\u001a\u00020\u00122\u0006\u0010p\u001a\u00020\u001bH\u0002¢\u0006\u0004\bq\u0010-J\u0017\u0010r\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u001bH\u0002¢\u0006\u0004\br\u0010-J+\u0010t\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u001b2\b\b\u0002\u0010^\u001a\u00020\u001b2\b\b\u0002\u0010s\u001a\u00020\u001bH\u0002¢\u0006\u0004\bt\u0010uJ)\u0010v\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u001b2\b\b\u0002\u0010^\u001a\u00020\u001b2\b\b\u0002\u0010s\u001a\u00020\u001b¢\u0006\u0004\bv\u0010uJ\u000f\u0010w\u001a\u00020\u0012H\u0002¢\u0006\u0004\bw\u00100J\u000f\u0010x\u001a\u00020\u0012H\u0002¢\u0006\u0004\bx\u00100J\u0017\u0010y\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u001bH\u0002¢\u0006\u0004\by\u0010-J\u000f\u0010z\u001a\u00020\u0012H\u0002¢\u0006\u0004\bz\u00100J\u000f\u0010{\u001a\u00020\u0012H\u0002¢\u0006\u0004\b{\u00100J\u0017\u0010|\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u001bH\u0002¢\u0006\u0004\b|\u0010-J\u0015\u0010}\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u001b¢\u0006\u0004\b}\u0010-J\u0017\u0010~\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b~\u0010\u0014J\u0017\u0010\u007f\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u007f\u0010-J\u0019\u0010\u0080\u0001\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u001bH\u0002¢\u0006\u0005\b\u0080\u0001\u0010-J\u0011\u0010\u0081\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0081\u0001\u00100J\u0011\u0010\u0082\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0082\u0001\u00100J\u001c\u0010\u0084\u0001\u001a\u00020\u00122\t\b\u0002\u0010\u0083\u0001\u001a\u00020\rH\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u0014J\u0011\u0010\u0085\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0085\u0001\u00100J\u0011\u0010\u0086\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0086\u0001\u00100J\u0011\u0010\u0087\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0087\u0001\u00100J\u0019\u0010\u0088\u0001\u001a\u00020\u00122\b\b\u0002\u0010\u0011\u001a\u00020\r¢\u0006\u0005\b\u0088\u0001\u0010\u0014J\u0011\u0010\u0089\u0001\u001a\u00020\u0012H\u0002¢\u0006\u0005\b\u0089\u0001\u00100J\u000f\u0010\u008a\u0001\u001a\u00020\u0012¢\u0006\u0005\b\u008a\u0001\u00100J\u0019\u0010\u008b\u0001\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\rH\u0002¢\u0006\u0005\b\u008b\u0001\u0010\u0014J\u001a\u0010\u008d\u0001\u001a\u00020\u00122\u0007\u0010\u008c\u0001\u001a\u000208H\u0002¢\u0006\u0005\b\u008d\u0001\u0010;R!\u0010\u0093\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R!\u0010\u0098\u0001\u001a\u00030\u0094\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0090\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001a\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0017\u0010\u009c\u0001\u001a\u00020\r8\u0002X\u0082D¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001a\u0010¢\u0001\u001a\u00030¡\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0017\u0010¤\u0001\u001a\u00020\r8\u0002X\u0082D¢\u0006\b\n\u0006\b¤\u0001\u0010\u009d\u0001R\u0017\u0010j\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010¥\u0001R\u0019\u0010¦\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010¥\u0001R\u0017\u0010§\u0001\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010\u009d\u0001R\u0017\u0010¨\u0001\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010\u009d\u0001R\u0018\u0010ª\u0001\u001a\u00030©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0019\u0010¬\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010¥\u0001R\u0019\u0010\u00ad\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010\u009d\u0001R\u0019\u0010®\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010\u009d\u0001R\u0019\u0010¯\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010\u009d\u0001R\u0018\u0010±\u0001\u001a\u00030°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0018\u0010³\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010 \u0001R\u001a\u0010µ\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001a\u0010·\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b·\u0001\u0010¶\u0001R\u001a\u0010¹\u0001\u001a\u00030¸\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001a\u0010¼\u0001\u001a\u00030»\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u0019\u0010¾\u0001\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u001a\u0010À\u0001\u001a\u00030»\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÀ\u0001\u0010½\u0001R\u001a\u0010Á\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÁ\u0001\u0010¶\u0001R\u0019\u0010Â\u0001\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u001a\u0010Ä\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÄ\u0001\u0010¶\u0001R\u0019\u0010Å\u0001\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÅ\u0001\u0010¿\u0001R\u001a\u0010Æ\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÆ\u0001\u0010¶\u0001R\u001a\u0010Ç\u0001\u001a\u00030»\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÇ\u0001\u0010½\u0001R\u001a\u0010È\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÈ\u0001\u0010¶\u0001R\u001a\u0010É\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÉ\u0001\u0010¶\u0001R\u001a\u0010Ê\u0001\u001a\u00030¸\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÊ\u0001\u0010º\u0001R\u001a\u0010Ë\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bË\u0001\u0010¶\u0001R\u001a\u0010Í\u0001\u001a\u00030Ì\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001a\u0010Ï\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÏ\u0001\u0010¶\u0001R\u001a\u0010Ð\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÐ\u0001\u0010¶\u0001R\u001a\u0010Ñ\u0001\u001a\u00030¸\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÑ\u0001\u0010º\u0001R\u001a\u0010Ò\u0001\u001a\u00030»\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÒ\u0001\u0010½\u0001R\u0019\u0010Ó\u0001\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001a\u0010Õ\u0001\u001a\u00030¸\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÕ\u0001\u0010º\u0001R\u001a\u0010Ö\u0001\u001a\u00030¸\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÖ\u0001\u0010º\u0001R\u001a\u0010×\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b×\u0001\u0010¶\u0001R\u001a\u0010Ø\u0001\u001a\u00030»\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bØ\u0001\u0010½\u0001R\u001a\u0010Ù\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÙ\u0001\u0010¶\u0001R\u001a\u0010Ú\u0001\u001a\u00030¸\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÚ\u0001\u0010º\u0001R\u001a\u0010Û\u0001\u001a\u00030»\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÛ\u0001\u0010½\u0001R\u001a\u0010Ü\u0001\u001a\u00030»\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÜ\u0001\u0010½\u0001R\u001a\u0010Ý\u0001\u001a\u00030»\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÝ\u0001\u0010½\u0001R\u001a\u0010Þ\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÞ\u0001\u0010¶\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010ß\u0001R\u0017\u0010à\u0001\u001a\u0002088\u0002X\u0082\u0004¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001¨\u0006ã\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoControlView;", "Landroid/widget/FrameLayout;", "Lcom/finogeeks/lib/applet/media/video/player/HandleTouchEvent$GestureEvent;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingUIActionListener;", "Lcom/finogeeks/lib/applet/media/video/player/PlayListener;", "Lcom/finogeeks/lib/applet/page/ViewAttachLifecycleListener;", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "videoPlayer", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;Landroid/content/Context;Landroid/util/AttributeSet;I)V", "position", "", "setProgressAndText", "(I)V", "Landroid/graphics/Bitmap;", "bitmap", "setMaskView", "(Landroid/graphics/Bitmap;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "fitMode", "setObjectFitMode", "(Ljava/lang/String;)V", "Landroid/widget/SeekBar;", "seekBar", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "progress", "fromUser", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "onStopTrackingTouch", "isClick", "onCastingStatusViewHide", "(Z)V", "onCastingStatusViewShow", "onFullscreenAction", "()V", "onSwitchCastDevice", "onPopupShow", "onPopupHide", "onDetachedFromWindowByDestroy", "cancelDismissControlViewTimer", "cancelProgressTimer", "cancelTimer", "", "percentDelta", "changeBrightnessDialog", "(F)V", "closePipWhenPlaying", "type", "handleBrightAndVoiceAtGestureBegin", "level", "handleBrightAndVoiceAtGestureChange", "(IF)V", "handleBrightAndVoiceAtGestureEnd", "handleViewPadding", "(Landroid/content/Context;)V", "hidePlaybackMaskOnly", "hideSeekingIndicator", "hideVolumeOrBrightnessDialog", "previousControlsVisible", "initForChangePlayerService", "(Ljava/lang/Boolean;)V", "initViews", "isControlsViewVisible", "()Z", "isLockFullScreen", "isScreenAnyViewsShow", "what", "", "extra", "onEvent", "(I[Ljava/lang/Integer;)V", "onGestureBegin", "onGestureChange", "onGestureEnd", "mode", "onMode", "status", "onStatus", "resetProgressAndTime", "isShow", "withHideTask", "restoreControlsView", "(ZZ)V", "Lkotlin/Function0;", "block", "runWithoutControlsToggleEvent", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/widget/ProgressBar;", "progressBars", "setProgressBar", "(I[Landroid/widget/ProgressBar;)V", "setupViewListeners", "isControlsVisible", "shouldAutoHideControlsAfterRestore", "(Z)Z", "showBottomBar", "showBottomBtnView", "showBrightnessDialog", "isBuffering", "showBufferingLoading", "showCenterBtnView", "notifyEvent", "showControlsLockSnapshotView", "(ZZZ)V", "showControlsView", "showDanmuBtn", "showFullScreenBtn", "showLockBtn", "showMuteBtn", "showPlayBtnView", "showPlaybackMask", "showPoster", "showSeekingIndicator", "showSnapshotBtn", "showStartView", "showTopBar", "showVolumeDialog", "delay", "startDismissControlViewTimer", "startProgressTimer", "startSameLayerBufferingRedraw", "stopSameLayerBufferingRedraw", "updateProgressAndText", "updateProgressTask", "updateUIWithOptions", "updateUIWithState", "percent", "volumeChange", "Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingBottomBarUIController;", "castBBarUIController$delegate", "Lkotlin/Lazy;", "getCastBBarUIController", "()Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingBottomBarUIController;", "castBBarUIController", "Lcom/finogeeks/lib/applet/media/video/cast/ui/CastPopupUIController;", "castUIController$delegate", "getCastUIController", "()Lcom/finogeeks/lib/applet/media/video/cast/ui/CastPopupUIController;", "castUIController", "Landroid/media/AudioManager;", "audioManager", "Landroid/media/AudioManager;", "brightnessStep", "I", "Ljava/lang/Runnable;", "dismissControlsAndLockRunnable", "Ljava/lang/Runnable;", "Lcom/finogeeks/lib/applet/media/video/player/HandleTouchEvent;", "handleTouchEvent", "Lcom/finogeeks/lib/applet/media/video/player/HandleTouchEvent;", "indicatorMax", "Z", "isPlayingBeforeCasting", "maxVolume", "minVolume", "com/finogeeks/lib/applet/media/video/player/videoview/VideoControlView$sameLayerBufferingRedrawRunnable$1", "sameLayerBufferingRedrawRunnable", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoControlView$sameLayerBufferingRedrawRunnable$1;", "suppressControlsToggleEvent", "tempBrightness", "tempPosition", "tempVolume", "Landroid/os/Handler;", "uiHandler", "Landroid/os/Handler;", "updateProgressRunnable", "Landroid/widget/ImageView;", "videoControllerBackBtn", "Landroid/widget/ImageView;", "videoControllerBackgroundPlayback", "Landroid/widget/TextView;", "videoControllerBackgroundPlaybackExit", "Landroid/widget/TextView;", "Landroid/widget/LinearLayout;", "videoControllerBackgroundPlaybackMask", "Landroid/widget/LinearLayout;", "videoControllerBarsContainer", "Landroid/widget/FrameLayout;", "videoControllerBottomBar", "videoControllerBottomPlayBtn", "videoControllerBuffering", "Landroid/widget/ProgressBar;", "videoControllerCaptureBtn", "videoControllerCaptureResult", "videoControllerCaptureResultImg", "videoControllerCaptureView", "videoControllerCenterPlayBtn", "videoControllerDanmuBtn", "videoControllerDurationTv", "videoControllerFullscreenBtn", "Lcom/finogeeks/lib/applet/media/video/player/videoview/IndicatorView;", "videoControllerIndicator", "Lcom/finogeeks/lib/applet/media/video/player/videoview/IndicatorView;", "videoControllerLockBtn", "videoControllerMutedBtn", "videoControllerPositionTv", "videoControllerProgressLayout", "videoControllerSeekBar", "Landroid/widget/SeekBar;", "videoControllerSeekingIndicator", "videoControllerStartDuration", "videoControllerStartPlayBtn", "videoControllerStartView", "videoControllerThumb", "videoControllerTitle", "videoControllerTitleBar", "videoControllerTopBar", "videoControllerTopRight", "videoControllerTvCast", "Lcom/finogeeks/lib/applet/media/video/player/videoview/VideoPlayer;", "volumeStep", "F", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class VideoControlView extends FrameLayout implements HandleTouchEvent.b, SeekBar.OnSeekBarChangeListener, CastingUIActionListener, PlayListener, ViewAttachLifecycleListener {
    static final /* synthetic */ KProperty[] d0 = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(VideoControlView.class), "castBBarUIController", "getCastBBarUIController()Lcom/finogeeks/lib/applet/media/video/cast/ui/CastingBottomBarUIController;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(VideoControlView.class), "castUIController", "getCastUIController()Lcom/finogeeks/lib/applet/media/video/cast/ui/CastPopupUIController;"))};
    private ImageView A;
    private TextView B;
    private IndicatorView C;
    private ProgressBar D;
    private LinearLayout E;
    private TextView F;
    private AudioManager G;
    private HandleTouchEvent H;
    private final Handler I;
    private final Lazy J;
    private final Lazy K;
    private int L;
    private int M;
    private int N;
    private final Runnable O;
    private final Runnable P;
    private final f Q;
    private boolean R;
    private boolean S;
    private final int T;
    private final int U;
    private final int V;
    private final float W;
    private final int a0;
    private ImageView b;
    private boolean b0;
    private FrameLayout c;
    private final VideoPlayer c0;
    private LinearLayout d;
    private LinearLayout e;
    private ImageView f;
    private TextView g;
    private ImageView h;
    private ImageView i;
    private LinearLayout j;
    private ImageView k;
    private TextView l;
    private SeekBar m;
    private LinearLayout n;
    private TextView o;
    private ImageView p;
    private ImageView q;
    private ImageView r;
    private ImageView s;
    private TextView t;
    private ImageView u;
    private LinearLayout v;
    private ImageView w;
    private LinearLayout x;
    private FrameLayout y;
    private ImageView z;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$a */
    /* JADX INFO: compiled from: VideoControlView.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$b */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class b extends Lambda implements Function0<CastingBottomBarUIController> {
        final /* synthetic */ Context b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context) {
            super(0);
            this.b = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CastingBottomBarUIController invoke() {
            return new CastingBottomBarUIController(this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$c */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class c extends Lambda implements Function0<CastPopupUIController> {
        final /* synthetic */ Context c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context) {
            super(0);
            this.c = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CastPopupUIController invoke() {
            return new CastPopupUIController(this.c, VideoControlView.this.c0.getQ(), VideoControlView.this.getCastBBarUIController());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$d */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            VideoControlView.a(VideoControlView.this, false, false, false, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$e */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class e implements OnApplyWindowInsetsListener {
        final /* synthetic */ Context b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;
        final /* synthetic */ ViewGroup.MarginLayoutParams e;
        final /* synthetic */ int f;

        e(Context context, int i, int i2, ViewGroup.MarginLayoutParams marginLayoutParams, int i3) {
            this.b = context;
            this.c = i;
            this.d = i2;
            this.e = marginLayoutParams;
            this.f = i3;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public final WindowInsetsCompat onApplyWindowInsets(View v, WindowInsetsCompat insets) {
            int stableInsetTop;
            int iMax = 0;
            if (VideoControlView.this.c0.f()) {
                Intrinsics.checkExpressionValueIsNotNull(insets, "insets");
                int iMax2 = Math.max(insets.getStableInsetLeft(), insets.getStableInsetRight());
                if (com.finogeeks.lib.applet.h.video.player.d.a.a(this.b)) {
                    iMax = iMax2;
                    stableInsetTop = insets.getStableInsetTop();
                } else {
                    iMax = Math.max(com.finogeeks.lib.applet.modules.ext.m.a((View) VideoControlView.this, 60.0f), iMax2);
                    stableInsetTop = 0;
                }
            } else {
                stableInsetTop = 0;
            }
            Intrinsics.checkExpressionValueIsNotNull(v, "v");
            v.setPadding(iMax, stableInsetTop, iMax, v.getPaddingBottom());
            VideoControlView.f(VideoControlView.this).setPadding(this.c + iMax, VideoControlView.f(VideoControlView.this).getPaddingTop(), this.d + iMax, VideoControlView.f(VideoControlView.this).getPaddingBottom());
            this.e.leftMargin = this.f + iMax;
            VideoControlView.l(VideoControlView.this).setLayoutParams(this.e);
            VideoControlView.j(VideoControlView.this).setPadding(VideoControlView.j(VideoControlView.this).getPaddingLeft(), VideoControlView.j(VideoControlView.this).getPaddingTop(), iMax, VideoControlView.j(VideoControlView.this).getPaddingBottom());
            return insets;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$f */
    /* JADX INFO: compiled from: VideoControlView.kt */
    public static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VideoControlView.this.c0.getH() && VideoControlView.g(VideoControlView.this).getVisibility() == 0) {
                VideoControlView.this.c0.m();
                VideoControlView.this.I.postDelayed(this, 33L);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$g */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            it.setSelected(!it.isSelected());
            VideoControlView.this.c0.b(it.isSelected());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$h */
    /* JADX INFO: compiled from: VideoControlView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$h$a */
        /* JADX INFO: compiled from: VideoControlView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\n¢\u0006\u0002\b\r"}, d2 = {"<anonymous>", "", "bitmap", "Landroid/graphics/Bitmap;", "file", "Ljava/io/File;", "uri", "Landroid/net/Uri;", "width", "", "height", "<anonymous parameter 5>", "", "invoke"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function6<Bitmap, File, Uri, Integer, Integer, Boolean, Unit> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: VideoControlView.kt */
            static final class RunnableC0147a implements Runnable {
                RunnableC0147a() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    VideoControlView.h(VideoControlView.this).setVisibility(8);
                    VideoControlView.i(VideoControlView.this).setImageDrawable(null);
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$h$a$b */
            /* JADX INFO: compiled from: VideoControlView.kt */
            static final class b implements View.OnClickListener {
                final /* synthetic */ Uri c;

                b(Uri uri) {
                    this.c = uri;
                }

                @Override // android.view.View.OnClickListener
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final void onClick(View view) {
                    Context context = VideoControlView.this.getContext();
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.putExtra("android.intent.extra.STREAM", this.c);
                    intent.setType("image/jpeg");
                    context.startActivity(intent);
                }
            }

            a() {
                super(6);
            }

            public final void a(Bitmap bitmap, File file, Uri uri, int i, int i2, boolean z) {
                Intrinsics.checkParameterIsNotNull(bitmap, "bitmap");
                Intrinsics.checkParameterIsNotNull(file, "file");
                Intrinsics.checkParameterIsNotNull(uri, "uri");
                if (file.exists()) {
                    Toast.makeText(VideoControlView.this.getContext(), VideoControlView.this.getContext().getString(R.string.fin_applet_media_toast_capture_result, file.getParent()), 0).show();
                    Context context = VideoControlView.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    int iDp2pixels = ContextKt.dp2pixels(context, 120);
                    int i3 = (i2 * iDp2pixels) / i;
                    ViewGroup.LayoutParams layoutParams = VideoControlView.h(VideoControlView.this).getLayoutParams();
                    if (layoutParams == null) {
                        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                    layoutParams.width = iDp2pixels;
                    layoutParams.height = i3;
                    VideoControlView.h(VideoControlView.this).requestLayout();
                    VideoControlView.i(VideoControlView.this).setImageBitmap(bitmap);
                    VideoControlView.h(VideoControlView.this).setVisibility(0);
                    w.a(VideoControlView.h(VideoControlView.this), 6000L, new RunnableC0147a());
                    VideoControlView.i(VideoControlView.this).setOnClickListener(new b(uri));
                }
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, File file, Uri uri, Integer num, Integer num2, Boolean bool) {
                a(bitmap, file, uri, num.intValue(), num2.intValue(), bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoPlayer.a(VideoControlView.this.c0, false, (Function6) new a(), 1, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$i */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String src = VideoControlView.this.c0.getR().getSrc();
            String title = VideoControlView.this.c0.getR().getTitle();
            CastPopupUIController castUIController = VideoControlView.this.getCastUIController();
            if (title.length() == 0) {
                title = "Video";
            }
            castUIController.createDevicesPopup(true, new VideoData(src, title, VideoControlView.m(VideoControlView.this).getProgress()));
            VideoControlView.this.getCastUIController().showPopup();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$j */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoPlayerService e = VideoControlView.this.c0.getE();
            if (e != null) {
                e.L();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$k */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws JSONException {
            VideoPlayerService e = VideoControlView.this.c0.getE();
            if (e != null) {
                e.N();
            }
            if (VideoControlView.this.c0.e()) {
                VideoControlView.this.i(true);
            } else {
                VideoControlView videoControlView = VideoControlView.this;
                VideoControlView.a(videoControlView, true, videoControlView.c0.getCurrentStatus() == 3, false, 4, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$l */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class l implements View.OnTouchListener {
        l() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent event) {
            HandleTouchEvent handleTouchEvent = VideoControlView.this.H;
            VideoControlView videoControlView = VideoControlView.this;
            Intrinsics.checkExpressionValueIsNotNull(event, "event");
            handleTouchEvent.a(videoControlView, event);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$m */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoControlView.this.c0.c();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$n */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class n implements View.OnClickListener {
        n() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoControlView.this.c0.c();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$o */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class o implements View.OnClickListener {
        o() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            VideoControlView.this.c0.c();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$p */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class p implements View.OnClickListener {
        p() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            it.setSelected(!it.isSelected());
            VideoControlView.this.c0.setMute(it.isSelected());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$q */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class q implements View.OnClickListener {
        q() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (VideoControlView.k(VideoControlView.this).isSelected() && VideoControlView.this.c0.f()) {
                VideoControlView.this.c0.l();
            } else {
                if (VideoControlView.k(VideoControlView.this).isSelected() || VideoControlView.this.c0.f()) {
                    return;
                }
                VideoControlView.this.c0.b();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$r */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class r implements View.OnClickListener {
        r() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (VideoControlView.this.c0.f()) {
                VideoControlView.this.c0.l();
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$s */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class s implements View.OnClickListener {
        s() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View it) throws JSONException {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            it.setSelected(!it.isSelected());
            boolean zIsSelected = it.isSelected();
            boolean z = !zIsSelected;
            VideoControlView.b(VideoControlView.this, z, false, false, 6, null);
            VideoControlView.this.h(z);
            if (zIsSelected) {
                VideoControlView.a(VideoControlView.this, 0, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$t */
    /* JADX INFO: compiled from: VideoControlView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/finogeeks/lib/applet/media/video/player/videoview/VideoControlView$showPoster$1", "Lcom/finogeeks/lib/applet/modules/imageloader/BitmapCallback;", "onLoadFailure", "", "onLoadSuccess", "r", "Landroid/graphics/Bitmap;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class t implements BitmapCallback {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$t$a */
        /* JADX INFO: compiled from: VideoControlView.kt */
        static final class a implements Runnable {
            final /* synthetic */ Bitmap c;

            a(Bitmap bitmap) {
                this.c = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (VideoControlView.this.c0.h()) {
                    return;
                }
                VideoControlView.n(VideoControlView.this).setImageBitmap(this.c);
                VideoControlView.n(VideoControlView.this).setVisibility(0);
                VideoControlView.this.c0.m();
            }
        }

        t() {
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadSuccess(Bitmap r) {
            Intrinsics.checkParameterIsNotNull(r, "r");
            f1.a().post(new a(r));
        }

        @Override // com.finogeeks.lib.applet.modules.imageloader.ImageLoaderCallback
        public void onLoadFailure() {
            FLog.w$default("VideoControlView", "poster image onLoadFailure", null, 4, null);
            VideoControlView.n(VideoControlView.this).setVisibility(8);
            VideoControlView.this.c0.m();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.media.video.player.videoview.b$u */
    /* JADX INFO: compiled from: VideoControlView.kt */
    static final class u implements Runnable {
        u() {
        }

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            VideoControlView.this.y();
        }
    }

    static {
        new a(null);
    }

    public /* synthetic */ VideoControlView(VideoPlayer videoPlayer, Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(videoPlayer, context, (i3 & 4) != 0 ? null : attributeSet, (i3 & 8) != 0 ? 0 : i2);
    }

    public static final /* synthetic */ LinearLayout f(VideoControlView videoControlView) {
        LinearLayout linearLayout = videoControlView.j;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBottomBar");
        }
        return linearLayout;
    }

    public static final /* synthetic */ ProgressBar g(VideoControlView videoControlView) {
        ProgressBar progressBar = videoControlView.D;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBuffering");
        }
        return progressBar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CastingBottomBarUIController getCastBBarUIController() {
        Lazy lazy = this.J;
        KProperty kProperty = d0[0];
        return (CastingBottomBarUIController) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CastPopupUIController getCastUIController() {
        Lazy lazy = this.K;
        KProperty kProperty = d0[1];
        return (CastPopupUIController) lazy.getValue();
    }

    public static final /* synthetic */ FrameLayout h(VideoControlView videoControlView) {
        FrameLayout frameLayout = videoControlView.y;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerCaptureResult");
        }
        return frameLayout;
    }

    public static final /* synthetic */ ImageView i(VideoControlView videoControlView) {
        ImageView imageView = videoControlView.z;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerCaptureResultImg");
        }
        return imageView;
    }

    public static final /* synthetic */ LinearLayout j(VideoControlView videoControlView) {
        LinearLayout linearLayout = videoControlView.x;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerCaptureView");
        }
        return linearLayout;
    }

    public static final /* synthetic */ ImageView k(VideoControlView videoControlView) {
        ImageView imageView = videoControlView.r;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerFullscreenBtn");
        }
        return imageView;
    }

    public static final /* synthetic */ ImageView l(VideoControlView videoControlView) {
        ImageView imageView = videoControlView.w;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerLockBtn");
        }
        return imageView;
    }

    public static final /* synthetic */ SeekBar m(VideoControlView videoControlView) {
        SeekBar seekBar = videoControlView.m;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekBar");
        }
        return seekBar;
    }

    public static final /* synthetic */ ImageView n(VideoControlView videoControlView) {
        ImageView imageView = videoControlView.b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerThumb");
        }
        return imageView;
    }

    private final void q() {
        ImageView imageView = this.r;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerFullscreenBtn");
        }
        imageView.setVisibility(this.c0.getR().getShowFullscreenBtn() ? 0 : 8);
        ImageView imageView2 = this.r;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerFullscreenBtn");
        }
        imageView2.setSelected(this.c0.f());
    }

    private final void r() {
        ImageView imageView = this.q;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerMutedBtn");
        }
        imageView.setSelected(this.c0.getR().getMuted());
        ImageView imageView2 = this.q;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerMutedBtn");
        }
        imageView2.setVisibility(this.c0.getR().getShowMuteBtn() ? 0 : 8);
    }

    private final void s() {
        String playBtnPosition = this.c0.getR().getPlayBtnPosition();
        boolean showPlayBtn = this.c0.getR().getShowPlayBtn();
        if (Intrinsics.areEqual(playBtnPosition, PlayerOptions.PlayBtnPosition.BOTTOM.getValue())) {
            c(showPlayBtn);
            e(false);
        } else if (Intrinsics.areEqual(playBtnPosition, PlayerOptions.PlayBtnPosition.CENTER.getValue())) {
            c(false);
            e(showPlayBtn);
        }
    }

    private final void setMaskView(Bitmap bitmap) {
        String objectFit = this.c0.getR().getObjectFit();
        if (Intrinsics.areEqual(objectFit, PlayerOptions.ObjectFit.CONTAIN.getValue())) {
            ImageView imageView = this.b;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControllerThumb");
            }
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else if (Intrinsics.areEqual(objectFit, PlayerOptions.ObjectFit.FILL.getValue())) {
            ImageView imageView2 = this.b;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControllerThumb");
            }
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        } else if (Intrinsics.areEqual(objectFit, PlayerOptions.ObjectFit.COVER.getValue())) {
            ImageView imageView3 = this.b;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControllerThumb");
            }
            imageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        ImageView imageView4 = this.b;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerThumb");
        }
        imageView4.setImageBitmap(bitmap);
    }

    private final void setProgressAndText(int position) {
        int duration = this.c0.getDuration();
        if (duration <= 0) {
            duration = 1;
        }
        if (this.c0.getR().getDuration() > 0) {
            duration = ((int) this.c0.getR().getDuration()) * 1000;
        }
        ProgressBar[] progressBarArr = new ProgressBar[1];
        SeekBar seekBar = this.m;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekBar");
        }
        progressBarArr[0] = seekBar;
        a(position, progressBarArr);
        f();
        TextView textView = this.l;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerPositionTv");
        }
        textView.setText(com.finogeeks.lib.applet.h.video.player.d.a.a(position));
        TextView textView2 = this.o;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerDurationTv");
        }
        textView2.setText(duration > 1 ? com.finogeeks.lib.applet.h.video.player.d.a.a(duration) : "00:00");
    }

    private final void t() {
        if (this.c0.f()) {
            LinearLayout linearLayout = this.e;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControllerTitleBar");
            }
            linearLayout.setVisibility(0);
            return;
        }
        LinearLayout linearLayout2 = this.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerTitleBar");
        }
        linearLayout2.setVisibility(4);
    }

    private final void u() {
        IndicatorView indicatorView = this.C;
        if (indicatorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerIndicator");
        }
        indicatorView.a(R.drawable.fin_ic_volume_indicator, this.V);
        indicatorView.setProgress((int) (this.G.getStreamVolume(3) / this.W));
    }

    private final void v() {
        e();
        this.I.post(this.O);
    }

    private final void w() {
        this.I.removeCallbacks(this.Q);
        this.I.post(this.Q);
    }

    private final void x() {
        this.I.removeCallbacks(this.Q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() throws JSONException {
        this.I.postDelayed(this.O, 250L);
        b(this, 0, 1, null);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onAttachedToWindowByFirstAdd() {
        ViewAttachLifecycleListener.b.a(this);
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.ui.CastingUIActionListener
    public void onCastingStatusViewHide(boolean isClick) {
        if (isClick) {
            getCastUIController().quitCast();
            VideoPlayer.a(this.c0, getCastBBarUIController().getCastPosition(), false, 2, (Object) null);
            if (!this.c0.h()) {
                this.c0.c();
            }
            getCastBBarUIController().clearPosition();
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.ui.CastingUIActionListener
    public void onCastingStatusViewShow(boolean isClick) {
        if (this.c0.h()) {
            this.c0.c();
        }
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public void onDetachedFromWindowByDestroy() {
        a();
        x();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.ui.CastingUIActionListener
    public void onFullscreenAction() {
        ImageView imageView = this.r;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerFullscreenBtn");
        }
        imageView.performClick();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.ui.CastingUIActionListener
    public void onPopupHide() {
        if (CastingBottomBarUIController.INSTANCE.isCasting() || !this.b0 || this.c0.h()) {
            return;
        }
        this.c0.c();
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.ui.CastingUIActionListener
    public void onPopupShow() {
        if (!this.c0.h()) {
            this.b0 = false;
        } else {
            this.b0 = true;
            this.c0.c();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        Intrinsics.checkParameterIsNotNull(seekBar, "seekBar");
        if (!fromUser || this.c0.getDuration() <= 1) {
            return;
        }
        TextView textView = this.l;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerPositionTv");
        }
        textView.setText(com.finogeeks.lib.applet.h.video.player.d.a.a(progress));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        Intrinsics.checkParameterIsNotNull(seekBar, "seekBar");
        e();
        d();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        Intrinsics.checkParameterIsNotNull(seekBar, "seekBar");
        if (this.c0.getDuration() > 1) {
            VideoPlayer.a(this.c0, com.finogeeks.lib.applet.modules.ext.s.a(Integer.valueOf(seekBar.getProgress())).intValue(), false, 2, (Object) null);
        }
        if (this.c0.h()) {
            v();
            a(this, 0, 1, null);
        }
    }

    @Override // com.finogeeks.lib.applet.media.p006video.cast.ui.CastingUIActionListener
    public void onSwitchCastDevice() {
        ImageView imageView = this.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerTvCast");
        }
        imageView.performClick();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        if (this.c0.f()) {
            return true;
        }
        return this.c0.getR().getVslideGesture();
    }

    public final void setObjectFitMode(String fitMode) {
        Intrinsics.checkParameterIsNotNull(fitMode, "fitMode");
        int iHashCode = fitMode.hashCode();
        if (iHashCode != 3143043) {
            if (iHashCode != 94852023) {
                if (iHashCode == 951526612 && fitMode.equals("contain")) {
                    ImageView imageView = this.b;
                    if (imageView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoControllerThumb");
                    }
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    return;
                }
            } else if (fitMode.equals("cover")) {
                ImageView imageView2 = this.b;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoControllerThumb");
                }
                imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                return;
            }
        } else if (fitMode.equals("fill")) {
            ImageView imageView3 = this.b;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControllerThumb");
            }
            imageView3.setScaleType(ImageView.ScaleType.FIT_XY);
            return;
        }
        ImageView imageView4 = this.b;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerThumb");
        }
        imageView4.setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    @Override // com.finogeeks.lib.applet.page.ViewAttachLifecycleListener
    public boolean shouldKeepAlive(PageCore pageCore) {
        return ViewAttachLifecycleListener.b.a(this, pageCore);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoControlView(VideoPlayer videoPlayer, Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkParameterIsNotNull(videoPlayer, "videoPlayer");
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.c0 = videoPlayer;
        Object systemService = context.getSystemService("audio");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.media.AudioManager");
        }
        this.G = (AudioManager) systemService;
        this.H = new HandleTouchEvent(this);
        this.I = new Handler(Looper.getMainLooper());
        this.J = LazyKt.lazy(new b(context));
        this.K = LazyKt.lazy(new c(context));
        this.O = new u();
        this.P = new d();
        this.Q = new f();
        int streamMaxVolume = this.G.getStreamMaxVolume(3);
        this.T = streamMaxVolume;
        int streamMinVolume = Build.VERSION.SDK_INT >= 28 ? this.G.getStreamMinVolume(3) : 0;
        this.U = streamMinVolume;
        this.V = 20;
        this.W = (streamMaxVolume - streamMinVolume) / 20;
        this.a0 = 255 / 20;
        LayoutInflater.from(context).inflate(R.layout.fin_applet_layout_video_controller, (ViewGroup) this, true);
        j();
        a(context);
        getCastUIController().init();
        CastingBottomBarUIController castBBarUIController = getCastBBarUIController();
        View viewFindViewById = findViewById(R.id.fin_applet_layout_casting_video);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.fin_applet_layout_casting_video)");
        castBBarUIController.injectCastingView(viewFindViewById);
        getCastBBarUIController().setOnCastingUIActionListener(this);
        getCastUIController().setOnCastingUIActionListener(this);
        n();
    }

    private final void d(boolean z) {
        ProgressBar progressBar = this.D;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBuffering");
        }
        progressBar.setVisibility(z ? 0 : 8);
        if (this.c0.getH()) {
            if (z) {
                w();
            } else {
                x();
            }
            this.c0.m();
        }
    }

    private final void e(boolean z) {
        ImageView imageView = this.s;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerCenterPlayBtn");
        }
        imageView.setSelected(this.c0.h());
        ImageView imageView2 = this.s;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerCenterPlayBtn");
        }
        imageView2.setVisibility(z ? 0 : 8);
    }

    private final void f(boolean z) {
        boolean z2 = z && this.c0.f() && this.c0.getR().getShowScreenLockButton();
        ImageView imageView = this.w;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerLockBtn");
        }
        imageView.setVisibility(z2 ? 0 : 8);
    }

    private final void g(int i2) throws JSONException {
        FLog.i$default("VideoControlView", "updateUIWithState status:" + i2 + ' ', null, 4, null);
        d();
        b(this, 0, 1, null);
        if (i2 == 3) {
            v();
        } else {
            e();
        }
        s();
        i(false);
        if (this.c0.g()) {
            this.c0.d();
            g(true);
        } else {
            this.c0.p();
            g(false);
            a(false);
        }
        switch (i2) {
            case 0:
            case 1:
                m();
                a(this, false, false, false, 6, null);
                break;
            case 2:
                a(true);
                i(true);
                break;
            case 3:
                a(this, true, false, false, 6, null);
                break;
            case 4:
                a(this, true, false, false, 4, null);
                break;
            case 5:
                a(this, true, false, false, 4, null);
                if (!this.c0.g()) {
                    a(true);
                }
                break;
            case 6:
                a(this, true, false, false, 4, null);
                if (!this.c0.g()) {
                    g(false);
                    a(true);
                }
                break;
            case 7:
                d(false);
                break;
        }
        if (this.c0.getH() && i2 == 4) {
            FLog.d$default("VideoControlView", "updateUIWithState triggering forceDraw for pause state", null, 4, null);
            this.c0.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(boolean z) {
        boolean z2 = z && this.c0.f() && this.c0.getR().getShowSnapshotButton();
        ImageView imageView = this.A;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerCaptureBtn");
        }
        imageView.setVisibility(z2 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(boolean z) throws JSONException {
        LinearLayout linearLayout = this.v;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerStartView");
        }
        linearLayout.setVisibility((z && this.c0.getR().getShowCenterPlayBtn()) ? 0 : 8);
        if (z) {
            if (!this.c0.getR().getShowCenterPlayBtn()) {
                if (this.c0.getR().getControls()) {
                    a(this, true, false, false, 4, null);
                }
            } else {
                String strA = this.c0.getR().getDuration() > 0 ? com.finogeeks.lib.applet.h.video.player.d.a.a(((int) this.c0.getR().getDuration()) * 1000) : com.finogeeks.lib.applet.h.video.player.d.a.a(this.c0.getDuration());
                TextView textView = this.t;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoControllerStartDuration");
                }
                textView.setText(strA);
                a(this, false, false, false, 4, null);
            }
        }
    }

    private final void j() {
        View viewFindViewById = findViewById(R.id.video_controller_thumb);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "this.findViewById(R.id.video_controller_thumb)");
        this.b = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.video_controller_bars_container);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById2, "this.findViewById(R.id.v…ontroller_bars_container)");
        this.c = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.video_controller_top_bar);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById3, "this.findViewById(R.id.video_controller_top_bar)");
        this.d = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.video_controller_top_right);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById4, "this.findViewById(R.id.video_controller_top_right)");
        View viewFindViewById5 = findViewById(R.id.video_controller_title_bar);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById5, "this.findViewById(R.id.video_controller_title_bar)");
        this.e = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.video_controller_back_btn);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById6, "this.findViewById(R.id.video_controller_back_btn)");
        this.f = (ImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.video_controller_title);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById7, "this.findViewById(R.id.video_controller_title)");
        this.g = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.video_controller_background_playback);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById8, "this.findViewById(R.id.v…ller_background_playback)");
        this.h = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.video_controller_tv_cast);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById9, "this.findViewById(R.id.video_controller_tv_cast)");
        this.i = (ImageView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.video_controller_bottom_bar);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById10, "this.findViewById(R.id.v…eo_controller_bottom_bar)");
        this.j = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.video_controller_bottom_play_btn);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById11, "this.findViewById(R.id.v…ntroller_bottom_play_btn)");
        this.k = (ImageView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.video_controller_position_tv);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById12, "this.findViewById(R.id.v…o_controller_position_tv)");
        this.l = (TextView) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.video_controller_seekBar);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById13, "this.findViewById(R.id.video_controller_seekBar)");
        this.m = (SeekBar) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.video_controller_progress_layout);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById14, "this.findViewById(R.id.v…ntroller_progress_layout)");
        this.n = (LinearLayout) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.video_controller_duration_tv);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById15, "this.findViewById(R.id.v…o_controller_duration_tv)");
        this.o = (TextView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.video_controller_danmu_btn);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById16, "this.findViewById(R.id.video_controller_danmu_btn)");
        this.p = (ImageView) viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.video_controller_muted_btn);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById17, "this.findViewById(R.id.video_controller_muted_btn)");
        this.q = (ImageView) viewFindViewById17;
        View viewFindViewById18 = findViewById(R.id.video_controller_fullscreen_btn);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById18, "this.findViewById(R.id.v…ontroller_fullscreen_btn)");
        this.r = (ImageView) viewFindViewById18;
        View viewFindViewById19 = findViewById(R.id.video_controller_center_play_btn);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById19, "this.findViewById(R.id.v…ntroller_center_play_btn)");
        this.s = (ImageView) viewFindViewById19;
        View viewFindViewById20 = findViewById(R.id.video_controller_start_view);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById20, "this.findViewById(R.id.v…eo_controller_start_view)");
        this.v = (LinearLayout) viewFindViewById20;
        View viewFindViewById21 = findViewById(R.id.video_controller_start_play_btn);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById21, "this.findViewById(R.id.v…ontroller_start_play_btn)");
        this.u = (ImageView) viewFindViewById21;
        View viewFindViewById22 = findViewById(R.id.video_controller_start_duration);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById22, "this.findViewById(R.id.v…ontroller_start_duration)");
        this.t = (TextView) viewFindViewById22;
        View viewFindViewById23 = findViewById(R.id.video_controller_lock_btn);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById23, "this.findViewById(R.id.video_controller_lock_btn)");
        this.w = (ImageView) viewFindViewById23;
        View viewFindViewById24 = findViewById(R.id.video_controller_capture_view);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById24, "this.findViewById(R.id.v…_controller_capture_view)");
        this.x = (LinearLayout) viewFindViewById24;
        View viewFindViewById25 = findViewById(R.id.video_controller_capture_result);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById25, "this.findViewById(R.id.v…ontroller_capture_result)");
        this.y = (FrameLayout) viewFindViewById25;
        View viewFindViewById26 = findViewById(R.id.video_controller_capture_result_img);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById26, "this.findViewById(R.id.v…oller_capture_result_img)");
        this.z = (ImageView) viewFindViewById26;
        View viewFindViewById27 = findViewById(R.id.video_controller_capture_btn);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById27, "this.findViewById(R.id.v…o_controller_capture_btn)");
        this.A = (ImageView) viewFindViewById27;
        View viewFindViewById28 = findViewById(R.id.video_controller_seeking_indicator);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById28, "this.findViewById(R.id.v…roller_seeking_indicator)");
        this.B = (TextView) viewFindViewById28;
        View viewFindViewById29 = findViewById(R.id.video_controller_indicator);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById29, "this.findViewById(R.id.video_controller_indicator)");
        this.C = (IndicatorView) viewFindViewById29;
        View viewFindViewById30 = findViewById(R.id.video_controller_buffering);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById30, "this.findViewById(R.id.video_controller_buffering)");
        this.D = (ProgressBar) viewFindViewById30;
        View viewFindViewById31 = findViewById(R.id.video_controller_background_playback_mask);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById31, "this.findViewById(R.id.v…background_playback_mask)");
        this.E = (LinearLayout) viewFindViewById31;
        View viewFindViewById32 = findViewById(R.id.video_controller_background_playback_exit);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById32, "this.findViewById(R.id.v…background_playback_exit)");
        this.F = (TextView) viewFindViewById32;
        SeekBar seekBar = this.m;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekBar");
        }
        Context context = seekBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        seekBar.setThumbTintList(ColorStateList.valueOf(context.getResources().getColor(R.color.finColorAccent)));
        Context context2 = seekBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        seekBar.setProgressTintList(ColorStateList.valueOf(context2.getResources().getColor(R.color.color_4285f4)));
        seekBar.setSecondaryProgressTintMode(PorterDuff.Mode.SRC);
        Context context3 = seekBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context3, "context");
        seekBar.setSecondaryProgressTintList(ColorStateList.valueOf(context3.getResources().getColor(R.color.fin_color_66ffffff)));
        Context context4 = seekBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context4, "context");
        seekBar.setProgressBackgroundTintList(ColorStateList.valueOf(context4.getResources().getColor(R.color.fin_color_ccffffff)));
        ProgressBar progressBar = this.D;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBuffering");
        }
        Context context5 = progressBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context5, "context");
        progressBar.setProgressTintList(ColorStateList.valueOf(context5.getResources().getColor(R.color.finColorAccent)));
        Context context6 = progressBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context6, "context");
        progressBar.setProgressBackgroundTintList(ColorStateList.valueOf(context6.getResources().getColor(R.color.finColorAccent)));
        Context context7 = progressBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context7, "context");
        progressBar.setSecondaryProgressTintList(ColorStateList.valueOf(context7.getResources().getColor(R.color.finColorAccent)));
        Context context8 = progressBar.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context8, "context");
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(context8.getResources().getColor(R.color.finColorAccent)));
    }

    private final boolean k() {
        ImageView imageView = this.w;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerLockBtn");
        }
        return imageView.isSelected();
    }

    private final boolean l() {
        FrameLayout frameLayout = this.c;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBarsContainer");
        }
        if (frameLayout.getVisibility() == 0) {
            return true;
        }
        ImageView imageView = this.w;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerLockBtn");
        }
        if (imageView.getVisibility() == 0) {
            return true;
        }
        ImageView imageView2 = this.A;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerCaptureBtn");
        }
        return imageView2.getVisibility() == 0;
    }

    private final void m() {
        ProgressBar[] progressBarArr = new ProgressBar[1];
        SeekBar seekBar = this.m;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekBar");
        }
        progressBarArr[0] = seekBar;
        a(0, progressBarArr);
        TextView textView = this.l;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerPositionTv");
        }
        textView.setText(com.finogeeks.lib.applet.h.video.player.d.a.a(0));
        TextView textView2 = this.o;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerDurationTv");
        }
        textView2.setText(com.finogeeks.lib.applet.h.video.player.d.a.a(0));
    }

    private final void n() {
        SeekBar seekBar = this.m;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekBar");
        }
        seekBar.setOnSeekBarChangeListener(this);
        setOnTouchListener(new l());
        ImageView imageView = this.k;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBottomPlayBtn");
        }
        imageView.setOnClickListener(new m());
        ImageView imageView2 = this.s;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerCenterPlayBtn");
        }
        imageView2.setOnClickListener(new n());
        ImageView imageView3 = this.u;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerStartPlayBtn");
        }
        imageView3.setOnClickListener(new o());
        ImageView imageView4 = this.q;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerMutedBtn");
        }
        imageView4.setOnClickListener(new p());
        ImageView imageView5 = this.r;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerFullscreenBtn");
        }
        imageView5.setOnClickListener(new q());
        ImageView imageView6 = this.f;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBackBtn");
        }
        imageView6.setOnClickListener(new r());
        ImageView imageView7 = this.w;
        if (imageView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerLockBtn");
        }
        imageView7.setOnClickListener(new s());
        ImageView imageView8 = this.p;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerDanmuBtn");
        }
        imageView8.setOnClickListener(new g());
        ImageView imageView9 = this.A;
        if (imageView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerCaptureBtn");
        }
        imageView9.setOnClickListener(new h());
        ImageView imageView10 = this.i;
        if (imageView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerTvCast");
        }
        imageView10.setOnClickListener(new i());
        ImageView imageView11 = this.h;
        if (imageView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBackgroundPlayback");
        }
        imageView11.setOnClickListener(new j());
        TextView textView = this.F;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBackgroundPlaybackExit");
        }
        textView.setOnClickListener(new k());
    }

    private final void o() {
        IndicatorView indicatorView = this.C;
        if (indicatorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerIndicator");
        }
        indicatorView.a(R.drawable.fin_ic_brightness, this.V);
        Context context = indicatorView.getContext();
        if (context == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
        Window window = ((Activity) context).getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window, "(context as Activity).window");
        indicatorView.setProgress((int) (window.getAttributes().screenBrightness / this.a0));
    }

    private final void p() {
        ImageView imageView = this.p;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerDanmuBtn");
        }
        imageView.setVisibility(this.c0.getR().getDanmuBtn() ? 0 : 8);
        ImageView imageView2 = this.p;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerDanmuBtn");
        }
        imageView2.setSelected(this.c0.getR().getEnableDanmu());
    }

    private final void a(Context context) {
        LinearLayout linearLayout = this.j;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBottomBar");
        }
        int paddingLeft = linearLayout.getPaddingLeft();
        LinearLayout linearLayout2 = this.j;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBottomBar");
        }
        int paddingRight = linearLayout2.getPaddingRight();
        ImageView imageView = this.w;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerLockBtn");
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i2 = marginLayoutParams.leftMargin;
            LinearLayout linearLayout3 = this.d;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControllerTopBar");
            }
            ViewCompat.setOnApplyWindowInsetsListener(linearLayout3, new e(context, paddingLeft, paddingRight, marginLayoutParams, i2));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static /* synthetic */ void b(VideoControlView videoControlView, boolean z, boolean z2, boolean z3, int i2, Object obj) throws JSONException {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            z3 = true;
        }
        videoControlView.a(z, z2, z3);
    }

    public final void c() throws JSONException {
        FLog.i$default("VideoControlView", "updateUIWithOptions....", null, 4, null);
        p();
        r();
        q();
        s();
        i(this.c0.getCurrentStatus() == 2);
        f(true);
        h(true);
        LinearLayout linearLayout = this.n;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerProgressLayout");
        }
        linearLayout.setVisibility(this.c0.getR().getShowProgress() ? 0 : 4);
        ImageView imageView = this.i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerTvCast");
        }
        imageView.setVisibility(this.c0.getR().getShowCastingButton() ? 0 : 8);
        ImageView imageView2 = this.h;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBackgroundPlayback");
        }
        imageView2.setVisibility(this.c0.getR().getShowBackgroundPlaybackButton() ? 0 : 8);
        TextView textView = this.g;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerTitle");
        }
        textView.setText(this.c0.getR().getTitle());
    }

    private final void b(boolean z, boolean z2, boolean z3) throws JSONException {
        if (k() && this.c0.f()) {
            f(z);
            b(this, false, false, z3, 2, null);
            h(false);
            if (z) {
                a(this, 0, 1, null);
                return;
            }
            return;
        }
        if (z && this.c0.g()) {
            return;
        }
        a(z, z2, z3);
        f(z);
        h(z);
    }

    private final void e() {
        this.I.removeCallbacks(this.O);
    }

    private final void f() {
        if (this.c0.h() && PlayerWindowManager.INSTANCE.isInPipMode(this.c0.getQ()) && (!Intrinsics.areEqual(PlayerWindowManager.INSTANCE.getVideoPlayerInPipMode(), this.c0.getD()))) {
            PlayerWindowManager.INSTANCE.closeAllPipMode(this.c0.getQ());
        }
    }

    private final void h() {
        TextView textView = this.B;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekingIndicator");
        }
        textView.setVisibility(8);
    }

    private final void e(int i2) throws JSONException {
        TextView textView = this.B;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekingIndicator");
        }
        textView.setVisibility(0);
        TextView textView2 = this.B;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekingIndicator");
        }
        textView2.setText(com.finogeeks.lib.applet.h.video.player.d.a.a(i2));
        c(i2);
    }

    public final void a(Boolean bool) {
        int duration;
        FLog.i$default("VideoControlView", "initForChangePlayerService...", null, 4, null);
        SeekBar seekBar = this.m;
        if (seekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekBar");
        }
        if (this.c0.getR().getDuration() > 0) {
            duration = ((int) this.c0.getR().getDuration()) * 1000;
        } else {
            duration = this.c0.getDuration();
        }
        seekBar.setMax(duration);
        boolean z = this.S;
        this.S = true;
        try {
            c();
            g(this.c0.getCurrentStatus());
            d(false);
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                a(zBooleanValue, b(zBooleanValue));
            }
        } finally {
            this.S = z;
        }
    }

    private final void d() {
        this.I.removeCallbacks(this.P);
    }

    private final void f(int i2) {
        d();
        this.I.postDelayed(this.P, i2);
    }

    private final void d(int i2) {
        if (i2 == 2) {
            com.finogeeks.lib.applet.h.video.player.d dVar = com.finogeeks.lib.applet.h.video.player.d.a;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Window window = dVar.d(context).getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "Util.scanForActivity(context).window");
            int i3 = (int) (window.getAttributes().screenBrightness * 255);
            this.M = i3;
            if (i3 < 0) {
                try {
                    Context context2 = getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                    this.M = Settings.System.getInt(context2.getContentResolver(), "screen_brightness");
                } catch (Settings.SettingNotFoundException e2) {
                    e2.printStackTrace();
                    this.M = 0;
                }
            }
            o();
        }
        if (i2 == 3) {
            u();
            this.N = this.G.getStreamVolume(3);
        }
    }

    private final void i() {
        IndicatorView indicatorView = this.C;
        if (indicatorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerIndicator");
        }
        indicatorView.a();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getR() {
        return this.R;
    }

    private final boolean b(boolean z) {
        return z && this.c0.getCurrentStatus() == 3;
    }

    public static /* synthetic */ void b(VideoControlView videoControlView, int i2, int i3, Object obj) throws JSONException {
        if ((i3 & 1) != 0) {
            i2 = RangesKt.coerceAtLeast(videoControlView.c0.getPosition(), 0);
        }
        videoControlView.c(i2);
    }

    @Override // com.finogeeks.lib.applet.h.video.player.HandleTouchEvent.b
    public void b(int i2) throws JSONException {
        if (k()) {
            if (i2 == 5) {
                a(this, !l(), false, false, 6, null);
                return;
            }
            return;
        }
        if (i2 == 5) {
            LinearLayout linearLayout = this.v;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControllerStartView");
            }
            if (linearLayout.getVisibility() != 0) {
                a(this, !l(), false, false, 6, null);
            }
        }
        if ((this.c0.a() & (i2 == 1)) && this.c0.getR().getEnableProgressGesture()) {
            this.L = this.c0.getPosition();
            if (!this.c0.e()) {
                a(this, true, false, false, 4, null);
            }
        }
        if (this.c0.f()) {
            if (this.c0.getR().getVslideGestureInFullscreen()) {
                d(i2);
            }
        } else if (this.c0.getR().getVslideGesture()) {
            d(i2);
        }
    }

    private final void c(boolean z) {
        boolean zH = this.c0.h();
        FLog.d$default("VideoControlView", "showBottomBtnView isPlaying=" + zH, null, 4, null);
        ImageView imageView = this.k;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBottomPlayBtn");
        }
        imageView.setSelected(zH);
        ImageView imageView2 = this.k;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBottomPlayBtn");
        }
        imageView2.setVisibility(z ? 0 : 8);
    }

    public final void c(int i2) throws JSONException {
        setProgressAndText(i2);
        this.c0.b(i2);
    }

    private final void c(int i2, float f2) {
        if (i2 == 2) {
            a(f2);
        }
        if (i2 == 3) {
            b(f2);
        }
    }

    @Override // com.finogeeks.lib.applet.h.video.player.HandleTouchEvent.b
    public void b(int i2, float f2) {
        int duration;
        if (k()) {
            return;
        }
        h();
        g();
        if (this.c0.getR().getEnablePlayGesture() & (i2 == 4)) {
            this.c0.c();
            return;
        }
        a(this, 0, 1, null);
        if ((!(this.c0.getR().getEnableProgressGesture() & (i2 == 1)) || !this.c0.a()) || (duration = this.c0.getDuration()) <= 0) {
            return;
        }
        double d2 = f2;
        int iAbs = this.L + ((int) (d2 * Math.abs(d2) * ((double) duration)));
        this.L = iAbs;
        if (iAbs > duration) {
            this.L = duration;
        }
        if (this.L < 0) {
            this.L = 0;
        }
        this.c0.a(this.L, false);
    }

    private final void b(float f2) {
        int i2 = this.N;
        int i3 = this.T;
        int iMax = Math.max(Math.min(i2 + ((int) (f2 * (i3 - this.U))), i3), this.U);
        this.G.setStreamVolume(3, iMax, 0);
        IndicatorView indicatorView = this.C;
        if (indicatorView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerIndicator");
        }
        indicatorView.setProgress((int) (iMax / this.W));
    }

    private final void g(boolean z) throws JSONException {
        Bitmap d2;
        if (z) {
            LinearLayout linearLayout = this.E;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControllerBackgroundPlaybackMask");
            }
            if (linearLayout.getVisibility() == 0) {
                return;
            }
        }
        LinearLayout linearLayout2 = this.E;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBackgroundPlaybackMask");
        }
        linearLayout2.setVisibility(z ? 0 : 8);
        ImageView imageView = this.b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerThumb");
        }
        imageView.setVisibility(z ? 0 : 8);
        if (z) {
            b(this, false, false, false, 6, null);
            f(false);
            h(false);
            VideoPlayerService e2 = this.c0.getE();
            if ((e2 != null ? e2.getD() : null) != null) {
                VideoPlayerService e3 = this.c0.getE();
                if (e3 == null || (d2 = e3.getD()) == null) {
                    return;
                }
                setMaskView(d2);
                return;
            }
            Bitmap currentFrame = this.c0.getCurrentFrame();
            if (currentFrame != null) {
                setMaskView(currentFrame);
                VideoPlayerService e4 = this.c0.getE();
                if (e4 != null) {
                    e4.a(currentFrame);
                    return;
                }
                return;
            }
            return;
        }
        VideoPlayerService e5 = this.c0.getE();
        if (e5 != null) {
            e5.a((Bitmap) null);
        }
    }

    private final void g() {
        i();
    }

    public final void a(boolean z) {
        String poster;
        ImageView imageView = this.b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerThumb");
        }
        imageView.setVisibility(8);
        if (!z || (poster = this.c0.getR().getPoster(this.c0.getQ())) == null || poster.length() == 0 || this.c0.h()) {
            return;
        }
        if ((this.c0.e() || this.c0.getCurrentStatus() == 5 || this.c0.getCurrentStatus() == 6) && this.c0.getR().getControls() && this.c0.getR().getPoster().length() > 0) {
            ImageLoader.Companion companion = ImageLoader.INSTANCE;
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            companion.get(context).loadWithReferer(poster, this.c0.getQ().getC(), new t());
        }
    }

    public final void a(boolean z, boolean z2, boolean z3) throws JSONException {
        d();
        boolean z4 = z && this.c0.getR().getControls();
        boolean z5 = this.R != z4;
        this.R = z4;
        FrameLayout frameLayout = this.c;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoControllerBarsContainer");
        }
        frameLayout.setVisibility(z4 ? 0 : 8);
        if (z5 && z3 && !this.S) {
            this.c0.a(z4);
        }
        if (z4) {
            t();
            q();
            s();
            if (z2) {
                a(this, 0, 1, null);
            }
        }
    }

    static /* synthetic */ void a(VideoControlView videoControlView, boolean z, boolean z2, boolean z3, int i2, Object obj) throws JSONException {
        if ((i2 & 2) != 0) {
            z2 = true;
        }
        if ((i2 & 4) != 0) {
            z3 = true;
        }
        videoControlView.b(z, z2, z3);
    }

    public final void a(boolean z, boolean z2) throws JSONException {
        b(z, z2, false);
    }

    public final void a() {
        d();
        e();
    }

    static /* synthetic */ void a(VideoControlView videoControlView, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = 4000;
        }
        videoControlView.f(i2);
    }

    @Override // com.finogeeks.lib.applet.h.video.player.HandleTouchEvent.b
    public void a(int i2, float f2) throws JSONException {
        if (k()) {
            return;
        }
        if (this.c0.getR().getEnableProgressGesture() & (i2 == 1) & this.c0.a()) {
            int duration = this.c0.getDuration();
            if (duration <= 1 || this.L >= duration) {
                return;
            }
            double d2 = f2;
            int iAbs = (int) (d2 * Math.abs(d2) * ((double) duration));
            int i3 = this.L;
            RangesKt.coerceIn(iAbs, -i3, duration - i3);
            int i4 = this.L + iAbs;
            if (i4 <= duration) {
                duration = i4;
            }
            e(duration >= 0 ? duration : 0);
        }
        if (this.c0.f()) {
            if (this.c0.getR().getVslideGestureInFullscreen()) {
                c(i2, f2);
            }
        } else if (this.c0.getR().getVslideGesture()) {
            c(i2, f2);
        }
    }

    private final void a(float f2) {
        Context context = getContext();
        if (context != null) {
            Window window = ((Activity) context).getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "(context as Activity).window");
            WindowManager.LayoutParams attributes = window.getAttributes();
            float f3 = 255;
            int iMax = Math.max(Math.min(255, this.M + ((int) (f2 * f3))), 1);
            attributes.screenBrightness = iMax / f3;
            Context context2 = getContext();
            if (context2 != null) {
                Window window2 = ((Activity) context2).getWindow();
                Intrinsics.checkExpressionValueIsNotNull(window2, "(context as Activity).window");
                window2.setAttributes(attributes);
                IndicatorView indicatorView = this.C;
                if (indicatorView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoControllerIndicator");
                }
                indicatorView.setProgress(iMax / this.a0);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
    }

    @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
    public void a(int i2) throws JSONException {
        g(i2);
    }

    @Override // com.finogeeks.lib.applet.h.video.player.PlayListener
    public void a(int i2, Integer... extra) throws JSONException {
        int duration;
        Intrinsics.checkParameterIsNotNull(extra, "extra");
        switch (i2) {
            case 10:
            case 15:
                d(true);
                break;
            case 11:
                d(false);
                SeekBar seekBar = this.m;
                if (seekBar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekBar");
                }
                if (this.c0.getR().getDuration() > 0) {
                    duration = ((int) this.c0.getR().getDuration()) * 1000;
                } else {
                    duration = this.c0.getDuration();
                }
                seekBar.setMax(duration);
                break;
            case 16:
                d(false);
                break;
            case 17:
            case 23:
                d(false);
                break;
            case 20:
                Integer num = extra[0];
                if (num != null) {
                    int iIntValue = num.intValue();
                    SeekBar seekBar2 = this.m;
                    if (seekBar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekBar");
                    }
                    SeekBar seekBar3 = this.m;
                    if (seekBar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoControllerSeekBar");
                    }
                    seekBar2.setSecondaryProgress((iIntValue * seekBar3.getMax()) / 100);
                }
                break;
            case 22:
                setProgressAndText(RangesKt.coerceAtLeast(this.c0.getPosition(), 0));
                break;
            case 24:
                g(true);
                break;
            case 25:
                g(false);
                break;
        }
    }

    private final void a(int i2, ProgressBar... progressBarArr) {
        for (ProgressBar progressBar : progressBarArr) {
            if (progressBar != null) {
                progressBar.setProgress(i2);
            }
        }
    }
}

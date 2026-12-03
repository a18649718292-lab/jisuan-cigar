package com.finogeeks.lib.applet.canvas.context;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.RectF;
import android.os.Looper;
import android.util.Base64;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.canvas._2d.ICanvas2D;
import com.finogeeks.lib.applet.canvas._2d.paint.FontDelegate;
import com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint;
import com.finogeeks.lib.applet.canvas._2d.paint.Style;
import com.finogeeks.lib.applet.canvas.image.IWebImage;
import com.finogeeks.lib.applet.canvas.image.ImageData;
import com.finogeeks.lib.applet.canvas.offscreen.OffscreenCanvas2D;
import com.finogeeks.lib.applet.canvas.painter.Painter2D;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.main.FinAppHomeActivity;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.FileDownloader;
import com.umeng.analytics.pro.bt;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: WebCanvasContext2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0014\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b+\b\u0016\u0018\u00002\u00020\u0001:\u001c¢\u0002£\u0002¤\u0002¥\u0002¦\u0002§\u0002¨\u0002©\u0002ª\u0002«\u0002¬\u0002\u00ad\u0002®\u0002¯\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JB\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J@\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ0\u0010!\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b#\u0010\u0018J\u0010\u0010$\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b$\u0010\u0018J0\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b(\u0010)J \u0010/\u001a\u00020.2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0096\u0001¢\u0006\u0004\b/\u00100J@\u00104\u001a\u0002032\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b4\u00105J(\u00109\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u000206H\u0096\u0001¢\u0006\u0004\b9\u0010:J8\u00109\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\u0006\u0010;\u001a\u0002062\u0006\u0010<\u001a\u000206H\u0096\u0001¢\u0006\u0004\b9\u0010=JX\u00109\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*2\u0006\u0010>\u001a\u0002062\u0006\u0010?\u001a\u0002062\u0006\u0010@\u001a\u0002062\u0006\u0010A\u001a\u0002062\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\u0006\u0010;\u001a\u0002062\u0006\u0010<\u001a\u000206H\u0096\u0001¢\u0006\u0004\b9\u0010BJ)\u0010H\u001a\u00020G\"\u0004\b\u0000\u0010C2\u0012\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000E0DH\u0002¢\u0006\u0004\bH\u0010IJv\u0010H\u001a\u00020G\"\u0004\b\u0000\u0010C2'\u0010P\u001a#\u0012\u0013\u0012\u00110K¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(N\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000O0J26\u0010T\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(R\u0012\u0013\u0012\u00118\u0000¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(S\u0012\u0004\u0012\u00020\u000e0QH\u0002¢\u0006\u0004\bH\u0010UJ\u0010\u0010V\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\bV\u0010\u0018J0\u0010W\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\bW\u0010\"J(\u0010Y\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020,2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\bY\u0010ZJG\u0010\\\u001a\u00020G26\u0010T\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(R\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b([\u0012\u0004\u0012\u00020\u000e0QH\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010_\u001a\u00020^H\u0002¢\u0006\u0004\b_\u0010`J\u0019\u0010c\u001a\u0004\u0018\u00010b2\u0006\u0010a\u001a\u00020,H\u0002¢\u0006\u0004\bc\u0010dJ/\u0010g\u001a\u00020^2\u0006\u0010>\u001a\u0002062\u0006\u0010?\u001a\u0002062\u0006\u0010e\u001a\u0002062\u0006\u0010f\u001a\u000206H\u0016¢\u0006\u0004\bg\u0010hJ8\u0010g\u001a\u00020^2\u0006\u0010>\u001a\u0002062\u0006\u0010?\u001a\u0002062\u0006\u0010e\u001a\u0002062\u0006\u0010f\u001a\u0002062\u0006\u0010j\u001a\u00020iH\u0096\u0001¢\u0006\u0004\bg\u0010kJ\u0010\u0010m\u001a\u00020lH\u0096\u0001¢\u0006\u0004\bm\u0010nJ \u0010o\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\bo\u0010pJ\u0018\u0010r\u001a\u00020q2\u0006\u0010X\u001a\u00020,H\u0096\u0001¢\u0006\u0004\br\u0010sJ \u0010t\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\bt\u0010pJ\r\u0010u\u001a\u00020\u000e¢\u0006\u0004\bu\u0010\u0018J\u0019\u0010x\u001a\u0004\u0018\u00010,2\u0006\u0010w\u001a\u00020vH\u0016¢\u0006\u0004\bx\u0010yJ(\u0010{\u001a\u00020\u000e2\u0006\u0010z\u001a\u00020^2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u000206H\u0096\u0001¢\u0006\u0004\b{\u0010|JJ\u0010{\u001a\u00020\u000e2\u0006\u0010z\u001a\u00020^2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u0002062\u0006\u0010}\u001a\u0002062\u0006\u0010~\u001a\u0002062\u0006\u0010\u007f\u001a\u0002062\u0007\u0010\u0080\u0001\u001a\u000206H\u0096\u0001¢\u0006\u0005\b{\u0010\u0081\u0001J4\u0010\u0084\u0001\u001a\u00020\u000e2\u0007\u0010\u0082\u0001\u001a\u00020\u00062\u0007\u0010\u0083\u0001\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0005\b\u0084\u0001\u0010\"J2\u0010\u0085\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0096\u0001¢\u0006\u0005\b\u0085\u0001\u0010\"J\u001b\u0010\u0087\u0001\u001a\u00020\u000e2\t\b\u0002\u0010\u0086\u0001\u001a\u00020\f¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0012\u0010\u0089\u0001\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0005\b\u0089\u0001\u0010\u0018J\u0012\u0010\u008a\u0001\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0005\b\u008a\u0001\u0010\u0018J\u0012\u0010\u008b\u0001\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0005\b\u008b\u0001\u0010\u0018J\u000f\u0010\u008c\u0001\u001a\u00020\u000e¢\u0006\u0005\b\u008c\u0001\u0010\u0018J\u001c\u0010\u008e\u0001\u001a\u00020\u000e2\u0007\u0010\u008d\u0001\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J=\u0010\u0092\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\b\u0010\u0091\u0001\u001a\u00030\u0090\u0001H\u0096\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0012\u0010\u0094\u0001\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0005\b\u0094\u0001\u0010\u0018J\"\u0010\u0095\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0005\b\u0095\u0001\u0010pJ\u001c\u0010\u0097\u0001\u001a\u00020\u000e2\u0007\u0010\u0096\u0001\u001a\u00020lH\u0096\u0001¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001JH\u0010\u0097\u0001\u001a\u00020\u000e2\u0007\u0010\u0099\u0001\u001a\u00020\u00062\u0007\u0010\u009a\u0001\u001a\u00020\u00062\u0007\u0010\u009b\u0001\u001a\u00020\u00062\u0007\u0010\u009c\u0001\u001a\u00020\u00062\u0007\u0010\u009d\u0001\u001a\u00020\u00062\u0007\u0010\u009e\u0001\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0005\b\u0097\u0001\u0010\u001eJK\u0010¡\u0001\u001a\u00020G28\u0010T\u001a4\u0012\u0013\u0012\u00110\u0001¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(R\u0012\u0015\u0012\u00130\u009f\u0001¢\u0006\r\bL\u0012\t\bM\u0012\u0005\b\b( \u0001\u0012\u0004\u0012\u00020\u000e0QH\u0002¢\u0006\u0005\b¡\u0001\u0010]JI\u0010¢\u0001\u001a\u00020G26\u0010T\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(R\u0012\u0013\u0012\u00110,¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b([\u0012\u0004\u0012\u00020\u000e0QH\u0002¢\u0006\u0005\b¢\u0001\u0010]J\u0012\u0010£\u0001\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0005\b£\u0001\u0010\u0018J2\u0010¤\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0096\u0001¢\u0006\u0005\b¤\u0001\u0010\"J*\u0010¥\u0001\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020,2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0005\b¥\u0001\u0010ZJH\u0010¦\u0001\u001a\u00020\u000e2\u0007\u0010\u0099\u0001\u001a\u00020\u00062\u0007\u0010\u009a\u0001\u001a\u00020\u00062\u0007\u0010\u009b\u0001\u001a\u00020\u00062\u0007\u0010\u009c\u0001\u001a\u00020\u00062\u0007\u0010\u009d\u0001\u001a\u00020\u00062\u0007\u0010\u009e\u0001\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0005\b¦\u0001\u0010\u001eJ\"\u0010§\u0001\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0005\b§\u0001\u0010pJ(\u0010ª\u0001\u001a\u0006\u0012\u0002\b\u00030O2\u0007\u0010¨\u0001\u001a\u00020K2\u0007\u0010©\u0001\u001a\u00020\fH\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001JJ\u0010\u00ad\u0001\u001a\u00020G27\u0010T\u001a3\u0012\u0013\u0012\u00110\u0001¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(R\u0012\u0014\u0012\u00120\u000e¢\u0006\r\bL\u0012\t\bM\u0012\u0005\b\b(¬\u0001\u0012\u0004\u0012\u00020\u000e0QH\u0002¢\u0006\u0005\b\u00ad\u0001\u0010]JK\u0010°\u0001\u001a\u00020G28\u0010T\u001a4\u0012\u0013\u0012\u00110\u0001¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(R\u0012\u0015\u0012\u00130®\u0001¢\u0006\r\bL\u0012\t\bM\u0012\u0005\b\b(¯\u0001\u0012\u0004\u0012\u00020\u000e0QH\u0002¢\u0006\u0005\b°\u0001\u0010]JJ\u0010²\u0001\u001a\u00020G27\u0010T\u001a3\u0012\u0013\u0012\u00110\u0001¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(R\u0012\u0014\u0012\u00120±\u0001¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(X\u0012\u0004\u0012\u00020\u000e0QH\u0002¢\u0006\u0005\b²\u0001\u0010]JK\u0010µ\u0001\u001a\u00020G28\u0010T\u001a4\u0012\u0013\u0012\u00110\u0001¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(R\u0012\u0015\u0012\u00130³\u0001¢\u0006\r\bL\u0012\t\bM\u0012\u0005\b\b(´\u0001\u0012\u0004\u0012\u00020\u000e0QH\u0002¢\u0006\u0005\bµ\u0001\u0010]J\u0016\u0010¶\u0001\u001a\u00020\f*\u00020KH\u0002¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u0016\u0010¸\u0001\u001a\u000206*\u00020KH\u0002¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u0017\u0010º\u0001\u001a\u00030\u0090\u0001*\u00020KH\u0002¢\u0006\u0006\bº\u0001\u0010»\u0001R>\u0010Â\u0001\u001a \u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020G0¼\u0001j\u000f\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020G`½\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010Ã\u0001R-\u0010È\u0001\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020G0Ä\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÅ\u0001\u0010¿\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u0018\u0010Ì\u0001\u001a\u00030É\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bÊ\u0001\u0010Ë\u0001R\"\u0010Ñ\u0001\u001a\u00030\u009f\u00018\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R#\u0010Ö\u0001\u001a\u0004\u0018\u00010,8\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R\"\u0010Ü\u0001\u001a\u00030×\u00018\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R!\u0010à\u0001\u001a\u00020\u00068\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010\u008f\u0001R!\u0010ã\u0001\u001a\u00020,8\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bá\u0001\u0010Ó\u0001\"\u0006\bâ\u0001\u0010Õ\u0001R!\u0010æ\u0001\u001a\u00020,8\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bä\u0001\u0010Ó\u0001\"\u0006\bå\u0001\u0010Õ\u0001R$\u0010ì\u0001\u001a\u0005\u0018\u00010ç\u00018\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010ë\u0001R!\u0010ï\u0001\u001a\u00020,8\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bí\u0001\u0010Ó\u0001\"\u0006\bî\u0001\u0010Õ\u0001R!\u0010ò\u0001\u001a\u00020\u00068\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bð\u0001\u0010Þ\u0001\"\u0006\bñ\u0001\u0010\u008f\u0001R!\u0010õ\u0001\u001a\u00020\u00068\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bó\u0001\u0010Þ\u0001\"\u0006\bô\u0001\u0010\u008f\u0001R-\u0010ø\u0001\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020G0Ä\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bö\u0001\u0010¿\u0001\u001a\u0006\b÷\u0001\u0010Ç\u0001R-\u0010û\u0001\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020G0Ä\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bù\u0001\u0010¿\u0001\u001a\u0006\bú\u0001\u0010Ç\u0001R3\u0010ÿ\u0001\u001a\u001e\u0012\t\u0012\u0007\u0012\u0002\b\u00030ý\u00010ü\u0001j\u000e\u0012\t\u0012\u0007\u0012\u0002\b\u00030ý\u0001`þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R3\u0010\u0081\u0002\u001a\u001e\u0012\t\u0012\u0007\u0012\u0002\b\u00030ý\u00010ü\u0001j\u000e\u0012\t\u0012\u0007\u0012\u0002\b\u00030ý\u0001`þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0080\u0002R!\u0010\u0084\u0002\u001a\u00020\u00068\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u0082\u0002\u0010Þ\u0001\"\u0006\b\u0083\u0002\u0010\u008f\u0001R\u001a\u0010\u0088\u0002\u001a\u0005\u0018\u00010\u0085\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001c\u0010\u0089\u0002\u001a\u0005\u0018\u00010\u0085\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R!\u0010\u008f\u0002\u001a\u0002068\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u008b\u0002\u0010\u008c\u0002\"\u0006\b\u008d\u0002\u0010\u008e\u0002R!\u0010\u0092\u0002\u001a\u00020\u00068\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u0090\u0002\u0010Þ\u0001\"\u0006\b\u0091\u0002\u0010\u008f\u0001R!\u0010\u0095\u0002\u001a\u00020\u00068\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u0093\u0002\u0010Þ\u0001\"\u0006\b\u0094\u0002\u0010\u008f\u0001R\"\u0010\u0098\u0002\u001a\u00030\u009f\u00018\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u0096\u0002\u0010Î\u0001\"\u0006\b\u0097\u0002\u0010Ð\u0001R!\u0010\u009b\u0002\u001a\u00020,8\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u0099\u0002\u0010Ó\u0001\"\u0006\b\u009a\u0002\u0010Õ\u0001R!\u0010\u009e\u0002\u001a\u00020,8\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u009c\u0002\u0010Ó\u0001\"\u0006\b\u009d\u0002\u0010Õ\u0001R-\u0010¡\u0002\u001a\u000f\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020G0Ä\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009f\u0002\u0010¿\u0001\u001a\u0006\b \u0002\u0010Ç\u0001¨\u0006°\u0002"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D;", "Lcom/finogeeks/lib/applet/canvas/context/IWebCanvasContext2D;", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", "canvas", "<init>", "(Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;)V", "", "x", "y", "radius", "startAngle", "endAngle", "", "counterclockwise", "", "arc", "(FFFFFZ)V", "x1", "y1", "x2", "y2", "arcTo", "(FFFFF)V", "beginPath", "()V", "cp1x", "cp1y", "cp2x", "cp2y", "bezierCurveTo", "(FFFFFF)V", "width", "height", "clearRect", "(FFFF)V", "clip", "closePath", "x0", "y0", "Lcom/finogeeks/lib/applet/canvas/_2d/gradient/LinearGradient;", "createLinearGradient", "(FFFF)Lcom/finogeeks/lib/applet/canvas/_2d/gradient/LinearGradient;", "Lcom/finogeeks/lib/applet/canvas/image/IWebImage;", "image", "", "repetition", "Lcom/finogeeks/lib/applet/canvas/_2d/gradient/CanvasPattern;", "createPattern", "(Lcom/finogeeks/lib/applet/canvas/image/IWebImage;Ljava/lang/String;)Lcom/finogeeks/lib/applet/canvas/_2d/gradient/CanvasPattern;", "r0", "r1", "Lcom/finogeeks/lib/applet/canvas/_2d/gradient/RadialGradient;", "createRadialGradient", "(FFFFFF)Lcom/finogeeks/lib/applet/canvas/_2d/gradient/RadialGradient;", "", "dx", "dy", "drawImage", "(Lcom/finogeeks/lib/applet/canvas/image/IWebImage;II)V", "dWidth", "dHeight", "(Lcom/finogeeks/lib/applet/canvas/image/IWebImage;IIII)V", "sx", "sy", "sWidth", "sHeight", "(Lcom/finogeeks/lib/applet/canvas/image/IWebImage;IIIIIIII)V", "T", "Lkotlin/Function0;", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawAction;", "creator", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionFactory;", "factoryOf", "(Lkotlin/jvm/functions/Function0;)Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionFactory;", "Lkotlin/Function1;", "Lorg/json/JSONArray;", "Lkotlin/ParameterName;", "name", "data", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionResult;", "onParse", "Lkotlin/Function2;", "context2D", bt.aG, "onDraw", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionFactory;", "fill", "fillRect", "text", "fillText", "(Ljava/lang/String;FF)V", "value", "floatAction", "(Lkotlin/jvm/functions/Function2;)Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionFactory;", "Lcom/finogeeks/lib/applet/canvas/image/ImageData;", "getFailImageDataMayDebug", "()Lcom/finogeeks/lib/applet/canvas/image/ImageData;", "path", "Ljava/io/File;", "getFileSync", "(Ljava/lang/String;)Ljava/io/File;", "sw", "sh", "getImageData", "(IIII)Lcom/finogeeks/lib/applet/canvas/image/ImageData;", "Landroid/graphics/ColorSpace;", "colorSpace", "(IIIILandroid/graphics/ColorSpace;)Lcom/finogeeks/lib/applet/canvas/image/ImageData;", "Landroid/graphics/Matrix;", "getTransform", "()Landroid/graphics/Matrix;", "lineTo", "(FF)V", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/TextMetrics;", "measureText", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/canvas/_2d/paint/TextMetrics;", "moveTo", "onLogicSizeChanged", "Lorg/json/JSONObject;", "params", "performDraw", "(Lorg/json/JSONObject;)Ljava/lang/String;", "imageData", "putImageData", "(Lcom/finogeeks/lib/applet/canvas/image/ImageData;II)V", "dirtyX", "dirtyY", "dirtyWidth", "dirtyHeight", "(Lcom/finogeeks/lib/applet/canvas/image/ImageData;IIIIII)V", "cpx", "cpy", "quadraticCurveTo", "rect", "renderNow", "redraw", "(Z)V", "reset", "resetTransform", "restore", "resumeDraw", "angle", "rotate", "(F)V", "", "radii", "roundRect", "(FFFF[F)V", "save", "scale", "matrix", "setTransform", "(Landroid/graphics/Matrix;)V", bt.at, "b", bt.aD, "d", "e", "f", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;", "style", "setXStyle", "stringAction", "stroke", "strokeRect", "strokeText", "transform", "translate", "actions", "reserve", "travelDraw", "(Lorg/json/JSONArray;Z)Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionResult;", "nothing", "unitAction", "Landroid/graphics/RectF;", "rectF", "xRect", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$Text;", "xText", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$To;", "o", "xTo", "isAllNull", "(Lorg/json/JSONArray;)Z", "toColor", "(Lorg/json/JSONArray;)I", "toFloatArray", "(Lorg/json/JSONArray;)[F", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "actions2dMap$delegate", "Lkotlin/Lazy;", "getActions2dMap", "()Ljava/util/HashMap;", "actions2dMap", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", "", "canvasActionsMap$delegate", "getCanvasActionsMap", "()Ljava/util/Map;", "canvasActionsMap", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", com.umeng.analytics.pro.f.X, "getFillStyle", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;", "setFillStyle", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;)V", "fillStyle", "getFilter", "()Ljava/lang/String;", "setFilter", "(Ljava/lang/String;)V", "filter", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;", "getFont", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;", "setFont", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;)V", "font", "getGlobalAlpha", "()F", "setGlobalAlpha", "globalAlpha", "getGlobalCompositeOperation", "setGlobalCompositeOperation", "globalCompositeOperation", "getLineCap", "setLineCap", "lineCap", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;", "getLineDash", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;", "setLineDash", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;)V", "lineDash", "getLineJoin", "setLineJoin", "lineJoin", "getLineWidth", "setLineWidth", "lineWidth", "getMiterLimit", "setMiterLimit", "miterLimit", "paintActionsMap$delegate", "getPaintActionsMap", "paintActionsMap", "pathActionsMap$delegate", "getPathActionsMap", "pathActionsMap", "Ljava/util/ArrayList;", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$HistoryDrawAction;", "Lkotlin/collections/ArrayList;", "persistentDrawActions", "Ljava/util/ArrayList;", "resumeDrawActions", "getShadowBlur", "setShadowBlur", "shadowBlur", "Lcom/finogeeks/lib/applet/canvas/offscreen/OffscreenCanvas2D;", "getShadowCanvas", "()Lcom/finogeeks/lib/applet/canvas/offscreen/OffscreenCanvas2D;", "shadowCanvas", "shadowCanvasInner", "Lcom/finogeeks/lib/applet/canvas/offscreen/OffscreenCanvas2D;", "getShadowColor", "()I", "setShadowColor", "(I)V", "shadowColor", "getShadowOffsetX", "setShadowOffsetX", "shadowOffsetX", "getShadowOffsetY", "setShadowOffsetY", "shadowOffsetY", "getStrokeStyle", "setStrokeStyle", "strokeStyle", "getTextAlign", "setTextAlign", "textAlign", "getTextBaseline", "setTextBaseline", "textBaseline", "transformActionsMap$delegate", "getTransformActionsMap", "transformActionsMap", "Arc", "ArcTo", "BezierCurveTo", "Companion", "DrawAction", "DrawActionFactory", "DrawActionResult", "DrawImage", "HistoryDrawAction", "ImageDataWrapper", "QuadraticCurveTo", "ShadowBlur", "Text", "To", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public class WebCanvasContext2D implements com.finogeeks.lib.applet.canvas.context.a {
    static final /* synthetic */ KProperty[] k = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebCanvasContext2D.class), "transformActionsMap", "getTransformActionsMap()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebCanvasContext2D.class), "canvasActionsMap", "getCanvasActionsMap()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebCanvasContext2D.class), "paintActionsMap", "getPaintActionsMap()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebCanvasContext2D.class), "pathActionsMap", "getPathActionsMap()Ljava/util/Map;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(WebCanvasContext2D.class), "actions2dMap", "getActions2dMap()Ljava/util/HashMap;"))};
    private final Lazy a;
    private final Lazy b;
    private final Lazy c;
    private final Lazy d;
    private final ArrayList<i<?>> e;
    private final ArrayList<i<?>> f;
    private final Lazy g;
    private OffscreenCanvas2D h;
    private final ICanvas2D i;
    private final /* synthetic */ Painter2D j;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$a */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    private static final class a {
        private float a;
        private float b;
        private float c;
        private float d;
        private float e;
        private boolean f;

        public a() {
            this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 63, null);
        }

        public a(float f, float f2, float f3, float f4, float f5, boolean z) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f = z;
        }

        public final boolean a() {
            return this.f;
        }

        public final float b() {
            return this.e;
        }

        public final float c() {
            return this.c;
        }

        public final float d() {
            return this.d;
        }

        public final float e() {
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
            return Float.compare(this.a, aVar.a) == 0 && Float.compare(this.b, aVar.b) == 0 && Float.compare(this.c, aVar.c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.e, aVar.e) == 0 && this.f == aVar.f;
        }

        public final float f() {
            return this.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v9, types: [int] */
        public int hashCode() {
            int iFloatToIntBits = ((((((((Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + Float.floatToIntBits(this.d)) * 31) + Float.floatToIntBits(this.e)) * 31;
            boolean z = this.f;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iFloatToIntBits + r1;
        }

        public String toString() {
            return "Arc(x=" + this.a + ", y=" + this.b + ", r=" + this.c + ", startAngle=" + this.d + ", endAngle=" + this.e + ", counterclockwise=" + this.f + ")";
        }

        public /* synthetic */ a(float f, float f2, float f3, float f4, float f5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4, (i & 16) == 0 ? f5 : 0.0f, (i & 32) != 0 ? false : z);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$a0 */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$unitAction$1$1", "invoke", "()Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$unitAction$1$1;"}, k = 3, mv = {1, 1, 16})
    static final class a0 extends Lambda implements Function0<a> {
        final /* synthetic */ Function2 b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$a0$a */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        public static final class a implements e<Unit> {
            a() {
            }

            @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.e
            public g<Unit> a(JSONArray data) {
                Intrinsics.checkParameterIsNotNull(data, "data");
                return g.d.a(Unit.INSTANCE);
            }

            @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.e
            public void a(com.finogeeks.lib.applet.canvas.context.a context2D, Unit params) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(params, "params");
                a0.this.b.invoke(context2D, params);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a0(Function2 function2) {
            super(0);
            this.b = function2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$b */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    private static final class b {
        private float a;
        private float b;
        private float c;
        private float d;
        private float e;

        public b() {
            this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 31, null);
        }

        public b(float f, float f2, float f3, float f4, float f5) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
        }

        public final float a() {
            return this.e;
        }

        public final float b() {
            return this.a;
        }

        public final float c() {
            return this.c;
        }

        public final float d() {
            return this.b;
        }

        public final float e() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Float.compare(this.a, bVar.a) == 0 && Float.compare(this.b, bVar.b) == 0 && Float.compare(this.c, bVar.c) == 0 && Float.compare(this.d, bVar.d) == 0 && Float.compare(this.e, bVar.e) == 0;
        }

        public int hashCode() {
            return (((((((Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + Float.floatToIntBits(this.d)) * 31) + Float.floatToIntBits(this.e);
        }

        public String toString() {
            return "ArcTo(x1=" + this.a + ", y1=" + this.b + ", x2=" + this.c + ", y2=" + this.d + ", radius=" + this.e + ")";
        }

        public /* synthetic */ b(float f, float f2, float f3, float f4, float f5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4, (i & 16) != 0 ? 0.0f : f5);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$b0 */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    static final class b0 extends Lambda implements Function1<JSONArray, g<RectF>> {
        public static final b0 b = new b0();

        b0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g<RectF> invoke(JSONArray data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            float fOptDouble = (float) data.optDouble(0, 0.0d);
            float fOptDouble2 = (float) data.optDouble(1, 0.0d);
            return g.d.a(new RectF(fOptDouble, fOptDouble2, ((float) data.optDouble(2, 0.0d)) + fOptDouble, ((float) data.optDouble(3, 0.0d)) + fOptDouble2));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$c */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    private static final class c {
        private float a;
        private float b;
        private float c;
        private float d;
        private float e;
        private float f;

        public c() {
            this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 63, null);
        }

        public c(float f, float f2, float f3, float f4, float f5, float f6) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f = f6;
        }

        public final float a() {
            return this.a;
        }

        public final float b() {
            return this.b;
        }

        public final float c() {
            return this.c;
        }

        public final float d() {
            return this.d;
        }

        public final float e() {
            return this.e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.a, cVar.a) == 0 && Float.compare(this.b, cVar.b) == 0 && Float.compare(this.c, cVar.c) == 0 && Float.compare(this.d, cVar.d) == 0 && Float.compare(this.e, cVar.e) == 0 && Float.compare(this.f, cVar.f) == 0;
        }

        public final float f() {
            return this.f;
        }

        public int hashCode() {
            return (((((((((Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + Float.floatToIntBits(this.d)) * 31) + Float.floatToIntBits(this.e)) * 31) + Float.floatToIntBits(this.f);
        }

        public String toString() {
            return "BezierCurveTo(cp1x=" + this.a + ", cp1y=" + this.b + ", cp2x=" + this.c + ", cp2y=" + this.d + ", x=" + this.e + ", y=" + this.f + ")";
        }

        public /* synthetic */ c(float f, float f2, float f3, float f4, float f5, float f6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4, (i & 16) != 0 ? 0.0f : f5, (i & 32) != 0 ? 0.0f : f6);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$c0 */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    static final class c0 extends Lambda implements Function1<JSONArray, g<m>> {
        public static final c0 b = new c0();

        c0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g<m> invoke(JSONArray data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            return g.d.a(new m(com.finogeeks.lib.applet.modules.ext.u.g(data.optString(0)), com.finogeeks.lib.applet.modules.ext.s.a(Float.valueOf((float) data.optDouble(1))).floatValue(), com.finogeeks.lib.applet.modules.ext.s.a(Float.valueOf((float) data.optDouble(2))).floatValue()));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$d */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$d0 */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    static final class d0 extends Lambda implements Function1<JSONArray, g<n>> {
        public static final d0 b = new d0();

        d0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g<n> invoke(JSONArray data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            return data.length() < 2 ? g.d.a() : g.d.a(new n((float) data.optDouble(0, 0.0d), (float) data.optDouble(1, 0.0d)));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$e */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bb\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001d\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawAction;", "T", "", "draw", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionResult;", "context2D", "Lcom/finogeeks/lib/applet/canvas/context/IWebCanvasContext2D;", "data", "Lorg/json/JSONArray;", "onDraw", "", "params", "(Lcom/finogeeks/lib/applet/canvas/context/IWebCanvasContext2D;Ljava/lang/Object;)V", "onParse", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    private interface e<T> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$e$a */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        public static final class a {
            public static <T> g<T> a(e<T> eVar, com.finogeeks.lib.applet.canvas.context.a context2D, JSONArray data) {
                g<T> gVar;
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(data, "data");
                try {
                    gVar = eVar.a(data);
                } catch (Throwable th) {
                    th.printStackTrace();
                    gVar = new g<>(null, th.getMessage(), false, 4, null);
                }
                if (gVar.c() != null) {
                    eVar.a(context2D, gVar.c());
                }
                return gVar;
            }
        }

        g<T> a(JSONArray jSONArray);

        void a(com.finogeeks.lib.applet.canvas.context.a aVar, T t);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$f */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    private interface f {
        e<?> a();
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$g */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0013B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionResult;", "T", "", "value", "", "errorMsg", "", "drawn", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Z)V", "Z", "getDrawn", "()Z", "Ljava/lang/String;", "getErrorMsg", "()Ljava/lang/String;", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
    private static final class g<T> {
        public static final a d = new a(null);
        private final T a;
        private final String b;
        private final boolean c;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$g$a */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        public static final class a {
            private a() {
            }

            public final <T> g<T> a(T t) {
                return new g<>(t, null, true);
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final <T> g<T> a(String errorMsg) {
                Intrinsics.checkParameterIsNotNull(errorMsg, "errorMsg");
                return new g<>(null, errorMsg, false);
            }

            public final <T> g<T> a() {
                return a("");
            }
        }

        public g(T t, String str, boolean z) {
            this.a = t;
            this.b = str;
            this.c = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getC() {
            return this.c;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getB() {
            return this.b;
        }

        public final T c() {
            return this.a;
        }

        public /* synthetic */ g(Object obj, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, str, (i & 4) != 0 ? false : z);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$h */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    private static final class h {
        private final ImageData a;
        private final int b;
        private final int c;
        private final int d;
        private final int e;
        private final int f;
        private final int g;
        private final int h;
        private final int i;

        public h(ImageData imageData, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.a = imageData;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.h = i7;
            this.i = i8;
        }

        public final int a() {
            return this.i;
        }

        public final int b() {
            return this.h;
        }

        public final int c() {
            return this.f;
        }

        public final int d() {
            return this.g;
        }

        public final ImageData e() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Intrinsics.areEqual(this.a, hVar.a) && this.b == hVar.b && this.c == hVar.c && this.d == hVar.d && this.e == hVar.e && this.f == hVar.f && this.g == hVar.g && this.h == hVar.h && this.i == hVar.i;
        }

        public final int f() {
            return this.e;
        }

        public final int g() {
            return this.d;
        }

        public final int h() {
            return this.b;
        }

        public int hashCode() {
            ImageData imageData = this.a;
            return ((((((((((((((((imageData != null ? imageData.hashCode() : 0) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i;
        }

        public final int i() {
            return this.c;
        }

        public String toString() {
            return "DrawImage(image=" + this.a + ", sx=" + this.b + ", sy=" + this.c + ", sWidth=" + this.d + ", sHeight=" + this.e + ", dx=" + this.f + ", dy=" + this.g + ", dWidth=" + this.h + ", dHeight=" + this.i + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ h(ImageData imageData, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            int iIntValue;
            int iIntValue2;
            int iIntValue3;
            int iIntValue4;
            int i10 = (i9 & 2) != 0 ? 0 : i;
            int i11 = (i9 & 4) != 0 ? 0 : i2;
            if ((i9 & 8) != 0) {
                iIntValue = com.finogeeks.lib.applet.modules.ext.s.a(imageData != null ? Integer.valueOf(imageData.getWidth()) : null).intValue();
            } else {
                iIntValue = i3;
            }
            if ((i9 & 16) != 0) {
                iIntValue2 = com.finogeeks.lib.applet.modules.ext.s.a(imageData != null ? Integer.valueOf(imageData.getHeight()) : null).intValue();
            } else {
                iIntValue2 = i4;
            }
            if ((i9 & 128) != 0) {
                iIntValue3 = com.finogeeks.lib.applet.modules.ext.s.a(imageData != null ? Integer.valueOf(imageData.getWidth()) : null).intValue();
            } else {
                iIntValue3 = i7;
            }
            if ((i9 & 256) != 0) {
                iIntValue4 = com.finogeeks.lib.applet.modules.ext.s.a(imageData != null ? Integer.valueOf(imageData.getHeight()) : null).intValue();
            } else {
                iIntValue4 = i8;
            }
            this(imageData, i10, i11, iIntValue, iIntValue2, i5, i6, iIntValue3, iIntValue4);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$i */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    private static final class i<T> implements e<T> {
        private g<T> a;
        private final e<T> b;

        public i(e<T> drawAction) {
            Intrinsics.checkParameterIsNotNull(drawAction, "drawAction");
            this.b = drawAction;
        }

        public g<T> a(com.finogeeks.lib.applet.canvas.context.a context2D, JSONArray data) {
            Intrinsics.checkParameterIsNotNull(context2D, "context2D");
            Intrinsics.checkParameterIsNotNull(data, "data");
            return e.a.a(this, context2D, data);
        }

        @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.e
        public g<T> a(JSONArray data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            g<T> gVarA = this.b.a(data);
            this.a = gVarA;
            if (gVarA == null) {
                Intrinsics.throwNpe();
            }
            return gVarA;
        }

        @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.e
        public void a(com.finogeeks.lib.applet.canvas.context.a context2D, T t) {
            Intrinsics.checkParameterIsNotNull(context2D, "context2D");
            this.b.a(context2D, t);
        }

        public final void a(com.finogeeks.lib.applet.canvas.context.a context2D) {
            Intrinsics.checkParameterIsNotNull(context2D, "context2D");
            g<T> gVar = this.a;
            if ((gVar != null ? gVar.c() : null) != null) {
                g<T> gVar2 = this.a;
                if (gVar2 == null) {
                    Intrinsics.throwNpe();
                }
                T tC = gVar2.c();
                if (tC == null) {
                    Intrinsics.throwNpe();
                }
                a(context2D, tC);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$j */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    private static final class j {
        private final ImageData a;
        private final float b;
        private final float c;
        private final int d;
        private final int e;
        private final int f;
        private final int g;

        public j(ImageData imageData, float f, float f2, int i, int i2, int i3, int i4) {
            Intrinsics.checkParameterIsNotNull(imageData, "imageData");
            this.a = imageData;
            this.b = f;
            this.c = f2;
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
        }

        public final int a() {
            return this.g;
        }

        public final int b() {
            return this.f;
        }

        public final int c() {
            return this.d;
        }

        public final int d() {
            return this.e;
        }

        public final ImageData e() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Intrinsics.areEqual(this.a, jVar.a) && Float.compare(this.b, jVar.b) == 0 && Float.compare(this.c, jVar.c) == 0 && this.d == jVar.d && this.e == jVar.e && this.f == jVar.f && this.g == jVar.g;
        }

        public final float f() {
            return this.b;
        }

        public final float g() {
            return this.c;
        }

        public int hashCode() {
            ImageData imageData = this.a;
            return ((((((((((((imageData != null ? imageData.hashCode() : 0) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g;
        }

        public String toString() {
            return "ImageDataWrapper(imageData=" + this.a + ", x=" + this.b + ", y=" + this.c + ", dirtyX=" + this.d + ", dirtyY=" + this.e + ", dirtyWidth=" + this.f + ", dirtyHeight=" + this.g + ")";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$k */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    private static final class k {
        private float a;
        private float b;
        private float c;
        private float d;

        public k() {
            this(0.0f, 0.0f, 0.0f, 0.0f, 15, null);
        }

        public k(float f, float f2, float f3, float f4) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        public final float a() {
            return this.a;
        }

        public final float b() {
            return this.b;
        }

        public final float c() {
            return this.c;
        }

        public final float d() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Float.compare(this.a, kVar.a) == 0 && Float.compare(this.b, kVar.b) == 0 && Float.compare(this.c, kVar.c) == 0 && Float.compare(this.d, kVar.d) == 0;
        }

        public int hashCode() {
            return (((((Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + Float.floatToIntBits(this.d);
        }

        public String toString() {
            return "QuadraticCurveTo(cpx=" + this.a + ", cpy=" + this.b + ", x=" + this.c + ", y=" + this.d + ")";
        }

        public /* synthetic */ k(float f, float f2, float f3, float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2, (i & 4) != 0 ? 0.0f : f3, (i & 8) != 0 ? 0.0f : f4);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$l */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    private static final class l {
        private float a;
        private float b;
        private float c;
        private int d;

        public l() {
            this(0.0f, 0.0f, 0.0f, 0, 15, null);
        }

        public l(float f, float f2, float f3, int i) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = i;
        }

        public final float a() {
            return this.c;
        }

        public final int b() {
            return this.d;
        }

        public final float c() {
            return this.a;
        }

        public final float d() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return Float.compare(this.a, lVar.a) == 0 && Float.compare(this.b, lVar.b) == 0 && Float.compare(this.c, lVar.c) == 0 && this.d == lVar.d;
        }

        public int hashCode() {
            return (((((Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + this.d;
        }

        public String toString() {
            return "ShadowBlur(offsetX=" + this.a + ", offsetY=" + this.b + ", blur=" + this.c + ", color=" + this.d + ")";
        }

        public /* synthetic */ l(float f, float f2, float f3, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0.0f : f, (i2 & 2) != 0 ? 0.0f : f2, (i2 & 4) != 0 ? 0.0f : f3, (i2 & 8) != 0 ? 0 : i);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$m */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    private static final class m {
        private String a;
        private float b;
        private float c;

        public m() {
            this(null, 0.0f, 0.0f, 7, null);
        }

        public m(String text, float f, float f2) {
            Intrinsics.checkParameterIsNotNull(text, "text");
            this.a = text;
            this.b = f;
            this.c = f2;
        }

        public final String a() {
            return this.a;
        }

        public final float b() {
            return this.b;
        }

        public final float c() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return Intrinsics.areEqual(this.a, mVar.a) && Float.compare(this.b, mVar.b) == 0 && Float.compare(this.c, mVar.c) == 0;
        }

        public int hashCode() {
            String str = this.a;
            return ((((str != null ? str.hashCode() : 0) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c);
        }

        public String toString() {
            return "Text(text=" + this.a + ", x=" + this.b + ", y=" + this.c + ")";
        }

        public /* synthetic */ m(String str, float f, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$n */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    private static final class n {
        private float a;
        private float b;

        /* JADX WARN: Illegal instructions before constructor call */
        public n() {
            float f = 0.0f;
            this(f, f, 3, null);
        }

        public n(float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        public final float a() {
            return this.a;
        }

        public final float b() {
            return this.b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return Float.compare(this.a, nVar.a) == 0 && Float.compare(this.b, nVar.b) == 0;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
        }

        public String toString() {
            return "To(x=" + this.a + ", y=" + this.b + ")";
        }

        public /* synthetic */ n(float f, float f2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0.0f : f, (i & 2) != 0 ? 0.0f : f2);
        }

        public final void a(float f) {
            this.a = f;
        }

        public final void b(float f) {
            this.b = f;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$o */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionFactory;", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class o extends Lambda implements Function0<HashMap<String, f>> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$o$a */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class a extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, n, Unit> {
            a() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a aVar, n o) {
                Intrinsics.checkParameterIsNotNull(aVar, "<anonymous parameter 0>");
                Intrinsics.checkParameterIsNotNull(o, "o");
                WebCanvasContext2D.this.i.a(o.a(), o.b());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, n nVar) {
                a(aVar, nVar);
                return Unit.INSTANCE;
            }
        }

        o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<String, f> invoke() {
            HashMap<String, f> map = new HashMap<>();
            map.putAll(WebCanvasContext2D.this.s());
            map.putAll(WebCanvasContext2D.this.m());
            map.putAll(WebCanvasContext2D.this.p());
            map.putAll(WebCanvasContext2D.this.q());
            map.put("setSize", WebCanvasContext2D.this.g(new a()));
            return map;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionFactory;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class p extends Lambda implements Function0<Map<String, ? extends f>> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p$a */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class a extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Unit, Unit> {
            public static final a b = new a();

            a() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, Unit unit) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(unit, "<anonymous parameter 1>");
                context2D.e();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Unit unit) {
                a(aVar, unit);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p$b */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class b extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, RectF, Unit> {
            public static final b b = new b();

            b() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, RectF rectF) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(rectF, "rectF");
                context2D.a(rectF.left, rectF.top, rectF.width(), rectF.height());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, RectF rectF) {
                a(aVar, rectF);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p$c */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class c extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, RectF, Unit> {
            public static final c b = new c();

            c() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, RectF rectF) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(rectF, "rectF");
                context2D.e(rectF.left, rectF.top, rectF.width(), rectF.height());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, RectF rectF) {
                a(aVar, rectF);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p$d */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class d extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, RectF, Unit> {
            public static final d b = new d();

            d() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, RectF rectF) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(rectF, "rectF");
                context2D.c(rectF.left, rectF.top, rectF.width(), rectF.height());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, RectF rectF) {
                a(aVar, rectF);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p$e */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class e extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, m, Unit> {
            public static final e b = new e();

            e() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, m text) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(text, "text");
                context2D.b(text.a(), text.b(), text.c());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, m mVar) {
                a(aVar, mVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p$f */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class f extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, m, Unit> {
            public static final f b = new f();

            f() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, m text) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(text, "text");
                context2D.a(text.a(), text.b(), text.c());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, m mVar) {
                a(aVar, mVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p$g */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class g extends Lambda implements Function1<JSONArray, g<h>> {
            g() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g<h> invoke(JSONArray data) {
                ImageData imageDataO;
                Intrinsics.checkParameterIsNotNull(data, "data");
                String path = data.optString(0);
                WebCanvasContext2D webCanvasContext2D = WebCanvasContext2D.this;
                Intrinsics.checkExpressionValueIsNotNull(path, "path");
                File fileG = webCanvasContext2D.g(path);
                if (fileG == null || !fileG.exists()) {
                    imageDataO = WebCanvasContext2D.this.o();
                } else {
                    Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(fileG.getAbsolutePath());
                    Intrinsics.checkExpressionValueIsNotNull(bitmapDecodeFile, "BitmapFactory.decodeFile(file.absolutePath)");
                    imageDataO = new ImageData(bitmapDecodeFile);
                }
                ImageData imageData = imageDataO;
                int length = data.length();
                if (length == 3) {
                    return g.d.a(new h(imageData, 0, 0, 0, 0, data.optInt(1), data.optInt(2), 0, 0, 414, null));
                }
                if (length == 5) {
                    return g.d.a(new h(imageData, 0, 0, 0, 0, data.optInt(1), data.optInt(2), data.optInt(3), data.optInt(4), 30, null));
                }
                if (length != 9) {
                    return g.d.a("drawImage error");
                }
                return g.d.a(new h(imageData, data.optInt(1), data.optInt(2), data.optInt(3), data.optInt(4), data.optInt(5), data.optInt(6), data.optInt(7), data.optInt(8)));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p$h */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class h extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, h, Unit> {
            public static final h b = new h();

            h() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, h t) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(t, "t");
                if (t.e() != null) {
                    context2D.a(t.e(), t.h(), t.i(), t.g(), t.f(), t.c(), t.d(), t.b(), t.a());
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, h hVar) {
                a(aVar, hVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p$i */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$canvasActionsMap$2$8$1", "invoke", "()Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$canvasActionsMap$2$8$1;"}, k = 3, mv = {1, 1, 16})
        static final class i extends Lambda implements Function0<a> {
            public static final i b = new i();

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p$i$a */
            /* JADX INFO: compiled from: WebCanvasContext2D.kt */
            public static final class a implements e<j> {
                a() {
                }

                @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.e
                public g<j> a(JSONArray data) throws JSONException {
                    Intrinsics.checkParameterIsNotNull(data, "data");
                    JSONObject jSONObjectOptJSONObject = data.optJSONObject(0);
                    JSONObject jSONObject = jSONObjectOptJSONObject.getJSONObject("imgData");
                    int i = jSONObject.getInt("width");
                    int i2 = jSONObject.getInt("height");
                    String string = jSONObject.getString("data");
                    double d = jSONObjectOptJSONObject.getDouble("x");
                    Double dValueOf = Double.valueOf(0.0d);
                    float fA = (float) com.finogeeks.lib.applet.modules.ext.s.a(d, dValueOf);
                    float fA2 = (float) com.finogeeks.lib.applet.modules.ext.s.a(jSONObjectOptJSONObject.getDouble("y"), dValueOf);
                    int iOptInt = jSONObjectOptJSONObject.optInt("dirtyX", 0);
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("dirtyY", 0);
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("dirtyWidth", i);
                    int iOptInt4 = jSONObjectOptJSONObject.optInt("dirtyHeight", i2);
                    byte[] bArrDecode = Base64.decode(string, 2);
                    Bitmap originalBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    originalBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArrDecode));
                    g.a aVar = g.d;
                    Intrinsics.checkExpressionValueIsNotNull(originalBitmap, "originalBitmap");
                    return aVar.a(new j(new ImageData(originalBitmap), fA, fA2, iOptInt, iOptInt2, iOptInt3, iOptInt4));
                }

                @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.e
                public void a(com.finogeeks.lib.applet.canvas.context.a context2D, j params) {
                    Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                    Intrinsics.checkParameterIsNotNull(params, "params");
                    context2D.a(params.e(), (int) params.f(), (int) params.g(), params.c(), params.d(), params.b(), params.a());
                }
            }

            i() {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final a invoke() {
                return new a();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$p$j */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class j extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Unit, Unit> {
            public static final j b = new j();

            j() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, Unit unit) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(unit, "<anonymous parameter 1>");
                context2D.g();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Unit unit) {
                a(aVar, unit);
                return Unit.INSTANCE;
            }
        }

        p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<String, ? extends f> invoke() {
            return MapsKt.mapOf(TuplesKt.to("fillRect", WebCanvasContext2D.this.e(b.b)), TuplesKt.to("strokeRect", WebCanvasContext2D.this.e(c.b)), TuplesKt.to("clearRect", WebCanvasContext2D.this.e(d.b)), TuplesKt.to("fillText", WebCanvasContext2D.this.f(e.b)), TuplesKt.to("strokeText", WebCanvasContext2D.this.f(f.b)), TuplesKt.to("drawImage", WebCanvasContext2D.this.a(new g(), h.b)), TuplesKt.to("putImageData", WebCanvasContext2D.this.a(i.b)), TuplesKt.to("save", WebCanvasContext2D.this.d(j.b)), TuplesKt.to("restore", WebCanvasContext2D.this.d(a.b)));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$q */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\f\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$factoryOf$1", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionFactory;", "createDrawAction", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawAction;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class q implements f {
        final /* synthetic */ Function1 a;
        final /* synthetic */ Function2 b;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$q$a */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        public static final class a<T> implements e<T> {
            a() {
            }

            @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.e
            public g<T> a(JSONArray data) {
                Intrinsics.checkParameterIsNotNull(data, "data");
                return (g) q.this.a.invoke(data);
            }

            @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.e
            public void a(com.finogeeks.lib.applet.canvas.context.a context2D, T t) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                q.this.b.invoke(context2D, t);
            }
        }

        q(Function1 function1, Function2 function2) {
            this.a = function1;
            this.b = function2;
        }

        @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.f
        public e<?> a() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$r */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    public static final class r implements f {
        final /* synthetic */ Function0 a;

        r(Function0 function0) {
            this.a = function0;
        }

        @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.f
        public e<?> a() {
            return (e) this.a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$s */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    static final class s extends Lambda implements Function1<JSONArray, g<Float>> {
        public static final s b = new s();

        s() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g<Float> invoke(JSONArray data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            return g.d.a(Float.valueOf((float) data.optDouble(0, 0.0d)));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$t */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    static final class t extends Lambda implements Function1<File, File> {
        final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(String str) {
            super(1);
            this.b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke(File output) {
            Intrinsics.checkParameterIsNotNull(output, "output");
            return new FileDownloader().a(this.b, output.getParent(), output.getName());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$u */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    static final class u<V> implements Callable<File> {
        final /* synthetic */ t a;
        final /* synthetic */ File b;

        u(t tVar, File file) {
            this.a = tVar;
            this.b = file;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public final File call() {
            return this.a.invoke(this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionFactory;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class v extends Lambda implements Function0<Map<String, ? extends f>> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$a */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class a extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, String, Unit> {
            public static final a b = new a();

            a() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, String value) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(value, "value");
                context2D.c(value);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, String str) {
                a(aVar, str);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$b */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class b extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, String, Unit> {
            public static final b b = new b();

            b() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, String value) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(value, "value");
                context2D.f(value);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, String str) {
                a(aVar, str);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$c */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$paintActionsMap$2$12$1", "invoke", "()Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$paintActionsMap$2$12$1;"}, k = 3, mv = {1, 1, 16})
        static final class c extends Lambda implements Function0<a> {
            public static final c b = new c();

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$c$a */
            /* JADX INFO: compiled from: WebCanvasContext2D.kt */
            public static final class a implements e<Float> {
                a() {
                }

                @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.e
                public /* bridge */ /* synthetic */ void a(com.finogeeks.lib.applet.canvas.context.a aVar, Float f) {
                    a(aVar, f.floatValue());
                }

                @Override // com.finogeeks.lib.applet.canvas.context.WebCanvasContext2D.e
                public g<Float> a(JSONArray data) {
                    Intrinsics.checkParameterIsNotNull(data, "data");
                    return g.d.a(Float.valueOf(((float) data.optDouble(0)) / 255));
                }

                public void a(com.finogeeks.lib.applet.canvas.context.a context2D, float f) {
                    Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                    context2D.c(f);
                }
            }

            c() {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final a invoke() {
                return new a();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$d */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class d extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, String, Unit> {
            public static final d b = new d();

            d() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, String value) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(value, "value");
                context2D.e(value);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, String str) {
                a(aVar, str);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$e */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class e extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Float, Unit> {
            public static final e b = new e();

            e() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, float f) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                context2D.e(f);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Float f) {
                a(aVar, f.floatValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$f */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class f extends Lambda implements Function1<JSONArray, g<IWebPaint.a>> {
            f() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g<IWebPaint.a> invoke(JSONArray it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                g.a aVar = g.d;
                FontDelegate.a aVar2 = FontDelegate.p;
                String strOptString = it.optString(0);
                Intrinsics.checkExpressionValueIsNotNull(strOptString, "it.optString(0)");
                return aVar.a(aVar2.a(strOptString).b(WebCanvasContext2D.this.n()));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$g */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class g extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, IWebPaint.a, Unit> {
            public static final g b = new g();

            g() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, IWebPaint.a t) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(t, "t");
                context2D.a(t);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, IWebPaint.a aVar2) {
                a(aVar, aVar2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$h */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class h extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Float, Unit> {
            public static final h b = new h();

            h() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, float f) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                context2D.a(context2D.b().a(f));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Float f) {
                a(aVar, f.floatValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$i */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class i extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Style, Unit> {
            public static final i b = new i();

            i() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, Style style) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(style, "style");
                context2D.b(style);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Style style) {
                a(aVar, style);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$j */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class j extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Style, Unit> {
            public static final j b = new j();

            j() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, Style style) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(style, "style");
                context2D.a(style);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Style style) {
                a(aVar, style);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$k */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class k extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, String, Unit> {
            public static final k b = new k();

            k() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, String value) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(value, "value");
                context2D.a(value);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, String str) {
                a(aVar, str);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$l */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class l extends Lambda implements Function1<JSONArray, g<IWebPaint.b>> {
            l() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g<IWebPaint.b> invoke(JSONArray data) {
                Intrinsics.checkParameterIsNotNull(data, "data");
                WebCanvasContext2D webCanvasContext2D = WebCanvasContext2D.this;
                JSONArray jSONArrayOptJSONArray = data.optJSONArray(0);
                Intrinsics.checkExpressionValueIsNotNull(jSONArrayOptJSONArray, "data.optJSONArray(0)");
                return g.d.a(new IWebPaint.b(webCanvasContext2D.c(jSONArrayOptJSONArray), (float) data.optDouble(1, 0.0d)));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$m */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class m extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, IWebPaint.b, Unit> {
            public static final m b = new m();

            m() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, IWebPaint.b t) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(t, "t");
                if (t.a().length >= 2) {
                    context2D.a(t);
                } else {
                    FLog.w$default("WebCanvasContext2D", "lineDash illegal arguments", null, 4, null);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, IWebPaint.b bVar) {
                a(aVar, bVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$n */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class n extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, String, Unit> {
            public static final n b = new n();

            n() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, String value) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(value, "value");
                context2D.b(value);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, String str) {
                a(aVar, str);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$o */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class o extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Float, Unit> {
            public static final o b = new o();

            o() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, float f) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                context2D.f(f);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Float f) {
                a(aVar, f.floatValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$p */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class p extends Lambda implements Function1<JSONArray, g<l>> {
            p() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g<l> invoke(JSONArray data) {
                int iB;
                Intrinsics.checkParameterIsNotNull(data, "data");
                if (WebCanvasContext2D.this.a(data)) {
                    return g.d.a();
                }
                float fOptDouble = (float) data.optDouble(0, 0.0d);
                float fOptDouble2 = (float) data.optDouble(1, 0.0d);
                float fOptDouble3 = (float) data.optDouble(2, 0.0d);
                if (data.isNull(3)) {
                    iB = -16777216;
                } else {
                    WebCanvasContext2D webCanvasContext2D = WebCanvasContext2D.this;
                    JSONArray jSONArrayOptJSONArray = data.optJSONArray(3);
                    Intrinsics.checkExpressionValueIsNotNull(jSONArrayOptJSONArray, "data.optJSONArray(3)");
                    iB = webCanvasContext2D.b(jSONArrayOptJSONArray);
                }
                return g.d.a(new l(fOptDouble, fOptDouble2, fOptDouble3, iB));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$v$q */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class q extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, l, Unit> {
            public static final q b = new q();

            q() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, l t) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(t, "t");
                context2D.a(t.b());
                context2D.g(t.a());
                context2D.b(t.c());
                context2D.d(t.d());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, l lVar) {
                a(aVar, lVar);
                return Unit.INSTANCE;
            }
        }

        v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<String, ? extends f> invoke() {
            return MapsKt.mapOf(TuplesKt.to("setFillStyle", WebCanvasContext2D.this.b(i.b)), TuplesKt.to("setStrokeStyle", WebCanvasContext2D.this.b(j.b)), TuplesKt.to("setLineCap", WebCanvasContext2D.this.c(k.b)), TuplesKt.to("setLineDash", WebCanvasContext2D.this.a(new l(), m.b)), TuplesKt.to("setLineJoin", WebCanvasContext2D.this.c(n.b)), TuplesKt.to("setLineWidth", WebCanvasContext2D.this.a(o.b)), TuplesKt.to("setShadow", WebCanvasContext2D.this.a(new p(), q.b)), TuplesKt.to("setTextAlign", WebCanvasContext2D.this.c(a.b)), TuplesKt.to("setTextBaseline", WebCanvasContext2D.this.c(b.b)), TuplesKt.to("setGlobalAlpha", WebCanvasContext2D.this.a(c.b)), TuplesKt.to("setGlobalCompositeOperation", WebCanvasContext2D.this.c(d.b)), TuplesKt.to("setMiterLimit", WebCanvasContext2D.this.a(e.b)), TuplesKt.to("setFont", WebCanvasContext2D.this.a(new f(), g.b)), TuplesKt.to("setFontSize", WebCanvasContext2D.this.a(h.b)));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionFactory;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class w extends Lambda implements Function0<Map<String, ? extends f>> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$a */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class a extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, n, Unit> {
            public static final a b = new a();

            a() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, n o) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(o, "o");
                context2D.b(o.a(), o.b());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, n nVar) {
                a(aVar, nVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$b */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class b extends Lambda implements Function1<JSONArray, g<k>> {
            public static final b b = new b();

            b() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g<k> invoke(JSONArray data) {
                Intrinsics.checkParameterIsNotNull(data, "data");
                return g.d.a(new k((float) data.optDouble(0, 0.0d), (float) data.optDouble(1, 0.0d), (float) data.optDouble(2, 0.0d), (float) data.optDouble(3, 0.0d)));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$c */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class c extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, k, Unit> {
            public static final c b = new c();

            c() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, k t) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(t, "t");
                context2D.d(t.a(), t.b(), t.c(), t.d());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, k kVar) {
                a(aVar, kVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$d */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class d extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, RectF, Unit> {
            public static final d b = new d();

            d() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, RectF rectF) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(rectF, "rectF");
                context2D.b(rectF.left, rectF.top, rectF.width(), rectF.height());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, RectF rectF) {
                a(aVar, rectF);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$e */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class e extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Unit, Unit> {
            public static final e b = new e();

            e() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, Unit unit) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(unit, "<anonymous parameter 1>");
                context2D.a();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Unit unit) {
                a(aVar, unit);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$f */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class f extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Unit, Unit> {
            public static final f b = new f();

            f() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, Unit unit) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(unit, "<anonymous parameter 1>");
                context2D.d();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Unit unit) {
                a(aVar, unit);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$g */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class g extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Unit, Unit> {
            public static final g b = new g();

            g() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, Unit unit) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(unit, "<anonymous parameter 1>");
                context2D.c();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Unit unit) {
                a(aVar, unit);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$h */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class h extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Unit, Unit> {
            public static final h b = new h();

            h() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, Unit unit) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(unit, "<anonymous parameter 1>");
                context2D.f();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Unit unit) {
                a(aVar, unit);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$i */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class i extends Lambda implements Function1<JSONArray, g<a>> {
            public static final i b = new i();

            i() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g<a> invoke(JSONArray data) {
                Intrinsics.checkParameterIsNotNull(data, "data");
                return g.d.a(new a((float) data.optDouble(0, 0.0d), (float) data.optDouble(1, 0.0d), (float) data.optDouble(2, 0.0d), (float) data.optDouble(3, 0.0d), (float) data.optDouble(4, 0.0d), data.optBoolean(5, false)));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$j */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class j extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, a, Unit> {
            public static final j b = new j();

            j() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, a t) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(t, "t");
                context2D.a(t.e(), t.f(), t.c(), t.d(), t.b(), t.a());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, a aVar2) {
                a(aVar, aVar2);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$k */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class k extends Lambda implements Function1<JSONArray, g<b>> {
            public static final k b = new k();

            k() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g<b> invoke(JSONArray data) {
                Intrinsics.checkParameterIsNotNull(data, "data");
                return g.d.a(new b((float) data.optDouble(0, 0.0d), (float) data.optDouble(1, 0.0d), (float) data.optDouble(2, 0.0d), (float) data.optDouble(3, 0.0d), (float) data.optDouble(4, 0.0d)));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$l */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class l extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, b, Unit> {
            public static final l b = new l();

            l() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, b t) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(t, "t");
                context2D.a(t.b(), t.d(), t.c(), t.e(), t.a());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, b bVar) {
                a(aVar, bVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$m */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class m extends Lambda implements Function1<JSONArray, g<c>> {
            public static final m b = new m();

            m() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g<c> invoke(JSONArray data) {
                Intrinsics.checkParameterIsNotNull(data, "data");
                return g.d.a(new c((float) data.optDouble(0, 0.0d), (float) data.optDouble(1, 0.0d), (float) data.optDouble(2, 0.0d), (float) data.optDouble(3, 0.0d), (float) data.optDouble(4, 0.0d), (float) data.optDouble(5, 0.0d)));
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$n */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class n extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, c, Unit> {
            public static final n b = new n();

            n() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, c t) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(t, "t");
                context2D.c(t.a(), t.b(), t.c(), t.d(), t.e(), t.f());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, c cVar) {
                a(aVar, cVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$o */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class o extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Unit, Unit> {
            public static final o b = new o();

            o() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, Unit unit) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(unit, "<anonymous parameter 1>");
                context2D.h();
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Unit unit) {
                a(aVar, unit);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$w$p */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class p extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, n, Unit> {
            public static final p b = new p();

            p() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, n o) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(o, "o");
                context2D.d(o.a(), o.b());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, n nVar) {
                a(aVar, nVar);
                return Unit.INSTANCE;
            }
        }

        w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<String, ? extends f> invoke() {
            return MapsKt.mapOf(TuplesKt.to("beginPath", WebCanvasContext2D.this.d(h.b)), TuplesKt.to("arc", WebCanvasContext2D.this.a(i.b, j.b)), TuplesKt.to("arcTo", WebCanvasContext2D.this.a(k.b, l.b)), TuplesKt.to("bezierCurveTo", WebCanvasContext2D.this.a(m.b, n.b)), TuplesKt.to("clip", WebCanvasContext2D.this.d(o.b)), TuplesKt.to("lineTo", WebCanvasContext2D.this.g(p.b)), TuplesKt.to("moveTo", WebCanvasContext2D.this.g(a.b)), TuplesKt.to("quadraticCurveTo", WebCanvasContext2D.this.a(b.b, c.b)), TuplesKt.to("rect", WebCanvasContext2D.this.e(d.b)), TuplesKt.to("closePath", WebCanvasContext2D.this.d(e.b)), TuplesKt.to("fill", WebCanvasContext2D.this.d(f.b)), TuplesKt.to("stroke", WebCanvasContext2D.this.d(g.b)));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$x */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    static final class x extends Lambda implements Function1<JSONArray, g<Style>> {
        x() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g<Style> invoke(JSONArray data) {
            ImageData imageDataO;
            Intrinsics.checkParameterIsNotNull(data, "data");
            String strOptString = data.optString(0);
            if (Intrinsics.areEqual(strOptString, "normal")) {
                g.a aVar = g.d;
                WebCanvasContext2D webCanvasContext2D = WebCanvasContext2D.this;
                JSONArray jSONArrayOptJSONArray = data.optJSONArray(1);
                Intrinsics.checkExpressionValueIsNotNull(jSONArrayOptJSONArray, "data.optJSONArray(1)");
                return aVar.a(new Style.a(webCanvasContext2D.b(jSONArrayOptJSONArray)));
            }
            if (Intrinsics.areEqual(strOptString, "linear")) {
                JSONArray rect = data.optJSONArray(1);
                if (rect.length() == 4) {
                    WebCanvasContext2D webCanvasContext2D2 = WebCanvasContext2D.this;
                    Intrinsics.checkExpressionValueIsNotNull(rect, "rect");
                    if (!webCanvasContext2D2.a(rect)) {
                        com.finogeeks.lib.applet.canvas._2d.gradient.c cVar = new com.finogeeks.lib.applet.canvas._2d.gradient.c(com.finogeeks.lib.applet.modules.ext.s.a(Float.valueOf((float) rect.optDouble(0, 0.0d))).floatValue(), com.finogeeks.lib.applet.modules.ext.s.a(Float.valueOf((float) rect.optDouble(1, 0.0d))).floatValue(), com.finogeeks.lib.applet.modules.ext.s.a(Float.valueOf((float) rect.optDouble(2, 0.0d))).floatValue(), com.finogeeks.lib.applet.modules.ext.s.a(Float.valueOf((float) rect.optDouble(3, 0.0d))).floatValue());
                        JSONArray jSONArrayOptJSONArray2 = data.optJSONArray(2);
                        int length = jSONArrayOptJSONArray2.length();
                        for (int i = 0; i < length; i++) {
                            JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.optJSONArray(i);
                            float fOptDouble = (float) jSONArrayOptJSONArray3.optDouble(0);
                            WebCanvasContext2D webCanvasContext2D3 = WebCanvasContext2D.this;
                            JSONArray jSONArrayOptJSONArray4 = jSONArrayOptJSONArray3.optJSONArray(1);
                            Intrinsics.checkExpressionValueIsNotNull(jSONArrayOptJSONArray4, "stop.optJSONArray(1)");
                            cVar.a(fOptDouble, webCanvasContext2D3.b(jSONArrayOptJSONArray4));
                        }
                        return g.d.a(new Style.b(cVar));
                    }
                }
                return g.d.a("4 arguments required, but only " + rect.length() + " present");
            }
            if (Intrinsics.areEqual(strOptString, "radial")) {
                JSONArray jSONArrayOptJSONArray5 = data.optJSONArray(1);
                com.finogeeks.lib.applet.canvas._2d.gradient.d dVar = new com.finogeeks.lib.applet.canvas._2d.gradient.d((float) jSONArrayOptJSONArray5.optDouble(0), (float) jSONArrayOptJSONArray5.optDouble(1), (float) jSONArrayOptJSONArray5.optDouble(2), (float) jSONArrayOptJSONArray5.optDouble(3), (float) jSONArrayOptJSONArray5.optDouble(4), (float) jSONArrayOptJSONArray5.optDouble(5));
                JSONArray jSONArrayOptJSONArray6 = data.optJSONArray(2);
                int length2 = jSONArrayOptJSONArray6.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONArray jSONArrayOptJSONArray7 = jSONArrayOptJSONArray6.optJSONArray(i2);
                    float fOptDouble2 = (float) jSONArrayOptJSONArray7.optDouble(0);
                    WebCanvasContext2D webCanvasContext2D4 = WebCanvasContext2D.this;
                    JSONArray jSONArrayOptJSONArray8 = jSONArrayOptJSONArray7.optJSONArray(1);
                    Intrinsics.checkExpressionValueIsNotNull(jSONArrayOptJSONArray8, "stop.optJSONArray(1)");
                    dVar.a(fOptDouble2, webCanvasContext2D4.b(jSONArrayOptJSONArray8));
                }
                return g.d.a(new Style.b(dVar));
            }
            if (!Intrinsics.areEqual(strOptString, "pattern")) {
                throw new NotImplementedError("An operation is not implemented: " + ("Not implemented for setFillStyle for type=" + strOptString));
            }
            String path = data.optString(1);
            String repeat = data.optString(2);
            WebCanvasContext2D webCanvasContext2D5 = WebCanvasContext2D.this;
            Intrinsics.checkExpressionValueIsNotNull(path, "path");
            File fileG = webCanvasContext2D5.g(path);
            if (fileG == null || !fileG.exists()) {
                imageDataO = WebCanvasContext2D.this.o();
            } else {
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(fileG.getAbsolutePath());
                Intrinsics.checkExpressionValueIsNotNull(bitmapDecodeFile, "BitmapFactory.decodeFile(file.absolutePath)");
                imageDataO = new ImageData(bitmapDecodeFile);
            }
            g.a aVar2 = g.d;
            Intrinsics.checkExpressionValueIsNotNull(repeat, "repeat");
            return aVar2.a(new Style.b(new com.finogeeks.lib.applet.canvas._2d.gradient.b(imageDataO, repeat)));
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$y */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    static final class y extends Lambda implements Function1<JSONArray, g<String>> {
        public static final y b = new y();

        y() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final g<String> invoke(JSONArray data) {
            Intrinsics.checkParameterIsNotNull(data, "data");
            g.a aVar = g.d;
            String strOptString = data.optString(0);
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "data.optString(0)");
            return aVar.a(strOptString);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$z */
    /* JADX INFO: compiled from: WebCanvasContext2D.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "", "Lcom/finogeeks/lib/applet/canvas/context/WebCanvasContext2D$DrawActionFactory;", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class z extends Lambda implements Function0<Map<String, ? extends f>> {

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$z$a */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class a extends Lambda implements Function1<JSONArray, g<float[]>> {
            public static final a b = new a();

            a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g<float[]> invoke(JSONArray data) {
                Intrinsics.checkParameterIsNotNull(data, "data");
                g.a aVar = g.d;
                float[] fArr = {(float) data.optDouble(0, 1.0d), (float) data.optDouble(1, 0.0d), (float) data.optDouble(2, 0.0d), (float) data.optDouble(3, 1.0d), (float) data.optDouble(4, 0.0d), (float) data.optDouble(5, 0.0d)};
                if (fArr[0] == 0.0f) {
                    fArr[0] = 1.0f;
                }
                if (fArr[3] == 0.0f) {
                    fArr[3] = 1.0f;
                }
                return aVar.a(fArr);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$z$b */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class b extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, float[], Unit> {
            public static final b b = new b();

            b() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, float[] t) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(t, "t");
                context2D.a(t[0], t[1], t[2], t[3], t[4], t[5]);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, float[] fArr) {
                a(aVar, fArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$z$c */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class c extends Lambda implements Function1<JSONArray, g<float[]>> {
            public static final c b = new c();

            c() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g<float[]> invoke(JSONArray data) {
                Intrinsics.checkParameterIsNotNull(data, "data");
                return g.d.a(new float[]{(float) data.optDouble(0, 1.0d), (float) data.optDouble(1, 0.0d), (float) data.optDouble(2, 0.0d), (float) data.optDouble(3, 1.0d), (float) data.optDouble(4, 0.0d), (float) data.optDouble(5, 0.0d)});
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$z$d */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class d extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, float[], Unit> {
            public static final d b = new d();

            d() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, float[] t) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(t, "t");
                context2D.b(t[0], t[1], t[2], t[3], t[4], t[5]);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, float[] fArr) {
                a(aVar, fArr);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$z$e */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class e extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, Float, Unit> {
            public static final e b = new e();

            e() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, float f) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                context2D.a(f);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, Float f) {
                a(aVar, f.floatValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$z$f */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class f extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, n, Unit> {
            public static final f b = new f();

            f() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, n o) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(o, "o");
                if (o.a() == 0.0f) {
                    o.a(1.0f);
                }
                if (o.b() == 0.0f) {
                    o.b(1.0f);
                }
                context2D.a(o.a(), o.b());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, n nVar) {
                a(aVar, nVar);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.c.b$z$g */
        /* JADX INFO: compiled from: WebCanvasContext2D.kt */
        static final class g extends Lambda implements Function2<com.finogeeks.lib.applet.canvas.context.a, n, Unit> {
            public static final g b = new g();

            g() {
                super(2);
            }

            public final void a(com.finogeeks.lib.applet.canvas.context.a context2D, n o) {
                Intrinsics.checkParameterIsNotNull(context2D, "context2D");
                Intrinsics.checkParameterIsNotNull(o, "o");
                context2D.c(o.a(), o.b());
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.canvas.context.a aVar, n nVar) {
                a(aVar, nVar);
                return Unit.INSTANCE;
            }
        }

        z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<String, ? extends f> invoke() {
            return MapsKt.mapOf(TuplesKt.to("transform", WebCanvasContext2D.this.a(a.b, b.b)), TuplesKt.to("setTransform", WebCanvasContext2D.this.a(c.b, d.b)), TuplesKt.to("rotate", WebCanvasContext2D.this.a(e.b)), TuplesKt.to("scale", WebCanvasContext2D.this.g(f.b)), TuplesKt.to("translate", WebCanvasContext2D.this.g(g.b)));
        }
    }

    static {
        new d(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebCanvasContext2D(ICanvas2D canvas) {
        Intrinsics.checkParameterIsNotNull(canvas, "canvas");
        this.j = new Painter2D(canvas, null, 2, 0 == true ? 1 : 0);
        this.i = canvas;
        this.a = LazyKt.lazy(new z());
        this.b = LazyKt.lazy(new p());
        this.c = LazyKt.lazy(new v());
        this.d = LazyKt.lazy(new w());
        this.e = new ArrayList<>();
        this.f = new ArrayList<>();
        this.g = LazyKt.lazy(new o());
    }

    private final HashMap<String, f> l() {
        Lazy lazy = this.g;
        KProperty kProperty = k[4];
        return (HashMap) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, f> m() {
        Lazy lazy = this.b;
        KProperty kProperty = k[1];
        return (Map) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context n() {
        return this.i.getF();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageData o() {
        Bitmap bmp = Bitmap.createBitmap(100, 40, Bitmap.Config.ARGB_8888);
        Intrinsics.checkExpressionValueIsNotNull(bmp, "bmp");
        return new ImageData(bmp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, f> p() {
        Lazy lazy = this.c;
        KProperty kProperty = k[2];
        return (Map) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, f> q() {
        Lazy lazy = this.d;
        KProperty kProperty = k[3];
        return (Map) lazy.getValue();
    }

    private final OffscreenCanvas2D r() {
        if (this.i.getScreenType() == 0 && this.h == null) {
            this.h = new OffscreenCanvas2D(this.i);
        }
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, f> s() {
        Lazy lazy = this.a;
        KProperty kProperty = k[0];
        return (Map) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a() {
        this.j.a();
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2) {
        this.j.a(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2, float f3) {
        this.j.a(f2, f3);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2, float f3, float f4, float f5) {
        this.j.a(f2, f3, f4, f5);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2, float f3, float f4, float f5, float f6) {
        this.j.a(f2, f3, f4, f5, f6);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.j.a(f2, f3, f4, f5, f6, f7);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2, float f3, float f4, float f5, float f6, boolean z2) {
        this.j.a(f2, f3, f4, f5, f6, z2);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(int i2) {
        this.j.a(i2);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(IWebPaint.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.j.a(aVar);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(IWebPaint.b bVar) {
        this.j.a(bVar);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(Style style) {
        Intrinsics.checkParameterIsNotNull(style, "<set-?>");
        this.j.a(style);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(IWebImage image, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Intrinsics.checkParameterIsNotNull(image, "image");
        this.j.a(image, i2, i3, i4, i5, i6, i7, i8, i9);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(ImageData imageData, int i2, int i3, int i4, int i5, int i6, int i7) {
        Intrinsics.checkParameterIsNotNull(imageData, "imageData");
        this.j.a(imageData, i2, i3, i4, i5, i6, i7);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.j.a(str);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(String text, float f2, float f3) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        this.j.a(text, f2, f3);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public IWebPaint.a b() {
        return this.j.b();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void b(float f2) {
        this.j.b(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void b(float f2, float f3) {
        this.j.b(f2, f3);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void b(float f2, float f3, float f4, float f5) {
        this.j.b(f2, f3, f4, f5);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void b(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.j.b(f2, f3, f4, f5, f6, f7);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void b(Style style) {
        Intrinsics.checkParameterIsNotNull(style, "<set-?>");
        this.j.b(style);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void b(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.j.b(str);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void b(String text, float f2, float f3) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        this.j.b(text, f2, f3);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void c() {
        this.j.c();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void c(float f2) {
        this.j.c(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void c(float f2, float f3) {
        this.j.c(f2, f3);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void c(float f2, float f3, float f4, float f5) {
        this.j.c(f2, f3, f4, f5);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void c(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.j.c(f2, f3, f4, f5, f6, f7);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void c(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.j.c(str);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public com.finogeeks.lib.applet.canvas._2d.paint.d d(String text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        return this.j.d(text);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void d() {
        this.j.d();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void d(float f2) {
        this.j.d(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void d(float f2, float f3) {
        this.j.d(f2, f3);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void d(float f2, float f3, float f4, float f5) {
        this.j.d(f2, f3, f4, f5);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void e() {
        this.j.e();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void e(float f2) {
        this.j.e(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void e(float f2, float f3, float f4, float f5) {
        this.j.e(f2, f3, f4, f5);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void e(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.j.e(str);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void f() {
        this.j.f();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void f(float f2) {
        this.j.f(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void f(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.j.f(str);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void g() {
        this.j.g();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void g(float f2) {
        this.j.g(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void h() {
        this.j.h();
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void i() {
        this.j.i();
    }

    public final void j() {
        if (this.i.getScreenType() == 0) {
            OffscreenCanvas2D offscreenCanvas2DR = r();
            if (offscreenCanvas2DR != null) {
                offscreenCanvas2DR.c();
            }
            this.h = null;
        }
    }

    public final void k() {
        if (!this.f.isEmpty()) {
            Iterator<T> it = this.f.iterator();
            while (it.hasNext()) {
                ((i) it.next()).a(this.i.getD());
            }
            this.i.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f d(Function2<? super com.finogeeks.lib.applet.canvas.context.a, ? super Unit, Unit> function2) {
        return a(new a0(function2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f e(Function2<? super com.finogeeks.lib.applet.canvas.context.a, ? super RectF, Unit> function2) {
        return a(b0.b, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f f(Function2<? super com.finogeeks.lib.applet.canvas.context.a, ? super m, Unit> function2) {
        return a(c0.b, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f g(Function2<? super com.finogeeks.lib.applet.canvas.context.a, ? super n, Unit> function2) {
        return a(d0.b, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f b(Function2<? super com.finogeeks.lib.applet.canvas.context.a, ? super Style, Unit> function2) {
        return a(new x(), function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f c(Function2<? super com.finogeeks.lib.applet.canvas.context.a, ? super String, Unit> function2) {
        return a(y.b, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File g(String str) {
        File fileInvoke;
        AppConfig appConfig = ((FinAppHomeActivity) com.finogeeks.lib.applet.modules.ext.c.a(this.i.getF())).a().getAppConfig();
        if (com.finogeeks.lib.applet.modules.ext.u.f(str)) {
            t tVar = new t(str);
            File fileCompat = AppletTempDirProvider.INSTANCE.createByAppConfig(n(), appConfig).getFileCompat("tmp_" + com.finogeeks.lib.applet.utils.b0.a(str));
            if (fileCompat.exists()) {
                return fileCompat;
            }
            File file = new File(fileCompat + ".tmp");
            try {
                if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                    fileInvoke = (File) Executors.newSingleThreadExecutor().submit(new u(tVar, file)).get(1L, TimeUnit.SECONDS);
                } else {
                    fileInvoke = tVar.invoke(file);
                }
                if (fileInvoke == null) {
                    return fileCompat;
                }
                fileInvoke.renameTo(fileCompat);
                return fileCompat;
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        return appConfig.getLocalFile(this.i.getF(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int b(JSONArray jSONArray) {
        return Color.argb(jSONArray.optInt(3), jSONArray.optInt(0), jSONArray.optInt(1), jSONArray.optInt(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float[] c(JSONArray jSONArray) {
        int length = jSONArray.length();
        float[] fArr = new float[length];
        for (int i2 = 0; i2 < length; i2++) {
            fArr[i2] = (float) jSONArray.optDouble(i2);
        }
        return fArr;
    }

    public final void a(boolean z2) {
        if (!this.e.isEmpty()) {
            i();
            Iterator<T> it = this.e.iterator();
            while (it.hasNext()) {
                ((i) it.next()).a(this.i.getD());
            }
        }
        if (z2) {
            this.i.b();
        }
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public String a(JSONObject params) throws JSONException {
        com.finogeeks.lib.applet.canvas.context.a canvasContext;
        Intrinsics.checkParameterIsNotNull(params, "params");
        JSONArray jSONArray = params.getJSONArray("actions");
        if (jSONArray == null) {
            return null;
        }
        boolean zOptBoolean = params.optBoolean("reserve", false);
        if (!zOptBoolean) {
            this.i.getD().i();
        }
        a(false);
        g<?> gVarA = a(jSONArray, zOptBoolean);
        if (gVarA.getC()) {
            this.i.b();
        }
        OffscreenCanvas2D offscreenCanvas2DR = r();
        if (offscreenCanvas2DR != null && (canvasContext = offscreenCanvas2DR.getD()) != null) {
            canvasContext.a(params);
        }
        return gVarA.getB();
    }

    private final g<?> a(JSONArray jSONArray, boolean z2) {
        String strOptString;
        String b2;
        boolean c2;
        if (jSONArray.length() > 0) {
            this.f.clear();
        }
        int length = jSONArray.length();
        String str = null;
        boolean z3 = false;
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("method")) != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("data");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                f fVar = l().get(strOptString);
                if (fVar != null) {
                    i<?> iVar = new i<>(fVar.a());
                    if (z2) {
                        this.e.add(iVar);
                    } else {
                        this.f.add(iVar);
                    }
                    g<?> gVarA = iVar.a(this.i.getD(), jSONArrayOptJSONArray);
                    b2 = gVarA.getB();
                    if (com.finogeeks.lib.applet.modules.ext.u.b((CharSequence) b2)) {
                        str = b2;
                        break;
                    }
                    c2 = gVarA.getC();
                } else {
                    FLog.w$default("WebCanvasContext2D", "travelDraw action(" + jSONObjectOptJSONObject + ") is not supported", null, 4, null);
                    b2 = str;
                    c2 = false;
                }
                z3 |= c2;
                str = b2;
            }
        }
        return new g<>(null, str, z3);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public ImageData a(int i2, int i3, int i4, int i5) {
        OffscreenCanvas2D offscreenCanvas2DR = r();
        if (offscreenCanvas2DR != null) {
            return offscreenCanvas2DR.getD().a(i2, i3, i4, i5);
        }
        throw new IllegalStateException("ShadowCanvas is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f a(Function2<? super com.finogeeks.lib.applet.canvas.context.a, ? super Float, Unit> function2) {
        return a(s.b, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(JSONArray jSONArray) {
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!jSONArray.isNull(i2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> f a(Function1<? super JSONArray, g<T>> function1, Function2<? super com.finogeeks.lib.applet.canvas.context.a, ? super T, Unit> function2) {
        return new q(function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> f a(Function0<? extends e<T>> function0) {
        return new r(function0);
    }
}

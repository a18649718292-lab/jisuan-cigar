package com.finogeeks.lib.applet.canvas.painter;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import com.finogeeks.lib.applet.canvas._2d.ICanvas2D;
import com.finogeeks.lib.applet.canvas._2d.geometry.WebPath;
import com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint;
import com.finogeeks.lib.applet.canvas._2d.paint.Style;
import com.finogeeks.lib.applet.canvas._2d.paint.WebPaint;
import com.finogeeks.lib.applet.canvas.image.IWebImage;
import com.finogeeks.lib.applet.canvas.image.ImageData;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.bt;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: Painter2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0014\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002:\u0002æ\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ?\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010 \u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010!J2\u0010(\u001a\u00020\u00112!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00110\"H\u0002¢\u0006\u0004\b(\u0010)J/\u0010,\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0011H\u0016¢\u0006\u0004\b.\u0010\u001bJ\u000f\u0010/\u001a\u00020\u0011H\u0016¢\u0006\u0004\b/\u0010\u001bJ/\u00103\u001a\u0002022\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u00104J\u001f\u0010:\u001a\u0002092\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b:\u0010;J?\u0010?\u001a\u00020>2\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010=\u001a\u00020\tH\u0016¢\u0006\u0004\b?\u0010@J'\u0010D\u001a\u00020\u00112\u0006\u00106\u001a\u0002052\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020AH\u0016¢\u0006\u0004\bD\u0010EJ7\u0010D\u001a\u00020\u00112\u0006\u00106\u001a\u0002052\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020A2\u0006\u0010F\u001a\u00020A2\u0006\u0010G\u001a\u00020AH\u0016¢\u0006\u0004\bD\u0010HJW\u0010D\u001a\u00020\u00112\u0006\u00106\u001a\u0002052\u0006\u0010I\u001a\u00020A2\u0006\u0010J\u001a\u00020A2\u0006\u0010K\u001a\u00020A2\u0006\u0010L\u001a\u00020A2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020A2\u0006\u0010F\u001a\u00020A2\u0006\u0010G\u001a\u00020AH\u0016¢\u0006\u0004\bD\u0010MJ\u000f\u0010N\u001a\u00020\u0011H\u0016¢\u0006\u0004\bN\u0010\u001bJ/\u0010O\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\bO\u0010-J'\u0010Q\u001a\u00020\u00112\u0006\u0010P\u001a\u0002072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\bQ\u0010RJ/\u0010V\u001a\u00020U2\u0006\u0010I\u001a\u00020A2\u0006\u0010J\u001a\u00020A2\u0006\u0010S\u001a\u00020A2\u0006\u0010T\u001a\u00020AH\u0016¢\u0006\u0004\bV\u0010WJ7\u0010V\u001a\u00020U2\u0006\u0010I\u001a\u00020A2\u0006\u0010J\u001a\u00020A2\u0006\u0010S\u001a\u00020A2\u0006\u0010T\u001a\u00020A2\u0006\u0010Y\u001a\u00020XH\u0016¢\u0006\u0004\bV\u0010ZJ\u000f\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b\\\u0010]J\u001f\u0010^\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b^\u0010_J(\u0010c\u001a\u00020\u00112\u0017\u0010b\u001a\u0013\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020\u00110\"¢\u0006\u0002\baH\u0002¢\u0006\u0004\bc\u0010)J\u0017\u0010e\u001a\u00020d2\u0006\u0010P\u001a\u000207H\u0016¢\u0006\u0004\be\u0010fJ\u001f\u0010g\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\bg\u0010_J\u0019\u0010j\u001a\u0004\u0018\u0001072\u0006\u0010i\u001a\u00020hH\u0016¢\u0006\u0004\bj\u0010kJ'\u0010m\u001a\u00020\u00112\u0006\u0010l\u001a\u00020U2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020AH\u0016¢\u0006\u0004\bm\u0010nJG\u0010m\u001a\u00020\u00112\u0006\u0010l\u001a\u00020U2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020A2\u0006\u0010o\u001a\u00020A2\u0006\u0010p\u001a\u00020A2\u0006\u0010q\u001a\u00020A2\u0006\u0010r\u001a\u00020AH\u0016¢\u0006\u0004\bm\u0010sJ/\u0010v\u001a\u00020\u00112\u0006\u0010t\u001a\u00020\t2\u0006\u0010u\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\bv\u0010-J/\u0010w\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\bw\u0010-J\u000f\u0010x\u001a\u00020\u0011H\u0016¢\u0006\u0004\bx\u0010\u001bJ\u000f\u0010y\u001a\u00020\u0011H\u0016¢\u0006\u0004\by\u0010\u001bJ\u000f\u0010z\u001a\u00020\u0011H\u0016¢\u0006\u0004\bz\u0010\u001bJ\u0017\u0010|\u001a\u00020\u00112\u0006\u0010{\u001a\u00020\tH\u0016¢\u0006\u0004\b|\u0010}J:\u0010\u0080\u0001\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\t2\u0006\u0010\u007f\u001a\u00020~H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0011\u0010\u0082\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u0082\u0001\u0010\u001bJ!\u0010\u0083\u0001\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0083\u0001\u0010_J\u001b\u0010\u0085\u0001\u001a\u00020\u00112\u0007\u0010\u0084\u0001\u001a\u00020[H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001JG\u0010\u0085\u0001\u001a\u00020\u00112\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t2\u0007\u0010\u008a\u0001\u001a\u00020\t2\u0007\u0010\u008b\u0001\u001a\u00020\t2\u0007\u0010\u008c\u0001\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0085\u0001\u0010!J\u0011\u0010\u008d\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0005\b\u008d\u0001\u0010\u001bJ1\u0010\u008e\u0001\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020\tH\u0016¢\u0006\u0005\b\u008e\u0001\u0010-J)\u0010\u008f\u0001\u001a\u00020\u00112\u0006\u0010P\u001a\u0002072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0005\b\u008f\u0001\u0010RJG\u0010\u0090\u0001\u001a\u00020\u00112\u0007\u0010\u0087\u0001\u001a\u00020\t2\u0007\u0010\u0088\u0001\u001a\u00020\t2\u0007\u0010\u0089\u0001\u001a\u00020\t2\u0007\u0010\u008a\u0001\u001a\u00020\t2\u0007\u0010\u008b\u0001\u001a\u00020\t2\u0007\u0010\u008c\u0001\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0090\u0001\u0010!J!\u0010\u0091\u0001\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0091\u0001\u0010_R\u0016\u0010&\u001a\u00020#8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0097\u0001\u001a\u00030\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0096\u0001R\"\u0010\u009d\u0001\u001a\u00030\u0098\u00018\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R#\u0010¢\u0001\u001a\u0004\u0018\u0001078\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R\"\u0010¨\u0001\u001a\u00030£\u00018\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R \u0010¬\u0001\u001a\u00020\t8\u0016@\u0016X\u0096\u000f¢\u0006\u000f\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0005\b«\u0001\u0010}R!\u0010¯\u0001\u001a\u0002078\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b\u00ad\u0001\u0010\u009f\u0001\"\u0006\b®\u0001\u0010¡\u0001R!\u0010²\u0001\u001a\u0002078\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b°\u0001\u0010\u009f\u0001\"\u0006\b±\u0001\u0010¡\u0001R$\u0010¸\u0001\u001a\u0005\u0018\u00010³\u00018\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R!\u0010»\u0001\u001a\u0002078\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b¹\u0001\u0010\u009f\u0001\"\u0006\bº\u0001\u0010¡\u0001R \u0010¾\u0001\u001a\u00020\t8\u0016@\u0016X\u0096\u000f¢\u0006\u000f\u001a\u0006\b¼\u0001\u0010ª\u0001\"\u0005\b½\u0001\u0010}R \u0010Á\u0001\u001a\u00020\t8\u0016@\u0016X\u0096\u000f¢\u0006\u000f\u001a\u0006\b¿\u0001\u0010ª\u0001\"\u0005\bÀ\u0001\u0010}R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010Â\u0001R\u0019\u0010Ã\u0001\u001a\u00020`8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R \u0010Æ\u0001\u001a\t\u0012\u0004\u0012\u00020`0Å\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010È\u0001R \u0010Ë\u0001\u001a\u00020\t8\u0016@\u0016X\u0096\u000f¢\u0006\u000f\u001a\u0006\bÉ\u0001\u0010ª\u0001\"\u0005\bÊ\u0001\u0010}R!\u0010Ð\u0001\u001a\u00020A8\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bÌ\u0001\u0010Í\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R \u0010Ó\u0001\u001a\u00020\t8\u0016@\u0016X\u0096\u000f¢\u0006\u000f\u001a\u0006\bÑ\u0001\u0010ª\u0001\"\u0005\bÒ\u0001\u0010}R \u0010Ö\u0001\u001a\u00020\t8\u0016@\u0016X\u0096\u000f¢\u0006\u000f\u001a\u0006\bÔ\u0001\u0010ª\u0001\"\u0005\bÕ\u0001\u0010}R\"\u0010Ù\u0001\u001a\u00030\u0098\u00018\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\b×\u0001\u0010\u009a\u0001\"\u0006\bØ\u0001\u0010\u009c\u0001R\u0017\u0010Ú\u0001\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Ä\u0001R\u0018\u0010Ü\u0001\u001a\u00030Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R!\u0010à\u0001\u001a\u0002078\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bÞ\u0001\u0010\u009f\u0001\"\u0006\bß\u0001\u0010¡\u0001R!\u0010ã\u0001\u001a\u0002078\u0016@\u0016X\u0096\u000f¢\u0006\u0010\u001a\u0006\bá\u0001\u0010\u009f\u0001\"\u0006\bâ\u0001\u0010¡\u0001R\u0017\u0010ä\u0001\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001¨\u0006ç\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/canvas/painter/Painter2D;", "Lcom/finogeeks/lib/applet/canvas/context/IWebCanvasContext2D;", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint;", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", com.umeng.analytics.pro.f.M, "Lcom/finogeeks/lib/applet/canvas/_2d/paint/WebPaint;", "paint", "<init>", "(Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;Lcom/finogeeks/lib/applet/canvas/_2d/paint/WebPaint;)V", "", "x", "y", "radius", "startAngle", "endAngle", "", "counterclockwise", "", "arc", "(FFFFFZ)V", "x1", "y1", "x2", "y2", "arcTo", "(FFFFF)V", "beginPath", "()V", "cp1x", "cp1y", "cp2x", "cp2y", "bezierCurveTo", "(FFFFFF)V", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "callback", "canvasRun", "(Lkotlin/jvm/functions/Function1;)V", "width", "height", "clearRect", "(FFFF)V", "clip", "closePath", "x0", "y0", "Lcom/finogeeks/lib/applet/canvas/_2d/gradient/LinearGradient;", "createLinearGradient", "(FFFF)Lcom/finogeeks/lib/applet/canvas/_2d/gradient/LinearGradient;", "Lcom/finogeeks/lib/applet/canvas/image/IWebImage;", "image", "", "repetition", "Lcom/finogeeks/lib/applet/canvas/_2d/gradient/CanvasPattern;", "createPattern", "(Lcom/finogeeks/lib/applet/canvas/image/IWebImage;Ljava/lang/String;)Lcom/finogeeks/lib/applet/canvas/_2d/gradient/CanvasPattern;", "r0", "r1", "Lcom/finogeeks/lib/applet/canvas/_2d/gradient/RadialGradient;", "createRadialGradient", "(FFFFFF)Lcom/finogeeks/lib/applet/canvas/_2d/gradient/RadialGradient;", "", "dx", "dy", "drawImage", "(Lcom/finogeeks/lib/applet/canvas/image/IWebImage;II)V", "dWidth", "dHeight", "(Lcom/finogeeks/lib/applet/canvas/image/IWebImage;IIII)V", "sx", "sy", "sWidth", "sHeight", "(Lcom/finogeeks/lib/applet/canvas/image/IWebImage;IIIIIIII)V", "fill", "fillRect", "text", "fillText", "(Ljava/lang/String;FF)V", "sw", "sh", "Lcom/finogeeks/lib/applet/canvas/image/ImageData;", "getImageData", "(IIII)Lcom/finogeeks/lib/applet/canvas/image/ImageData;", "Landroid/graphics/ColorSpace;", "colorSpace", "(IIIILandroid/graphics/ColorSpace;)Lcom/finogeeks/lib/applet/canvas/image/ImageData;", "Landroid/graphics/Matrix;", "getTransform", "()Landroid/graphics/Matrix;", "lineTo", "(FF)V", "Lcom/finogeeks/lib/applet/canvas/_2d/geometry/WebPath;", "Lkotlin/ExtensionFunctionType;", "with", "mayAddTempPath", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/TextMetrics;", "measureText", "(Ljava/lang/String;)Lcom/finogeeks/lib/applet/canvas/_2d/paint/TextMetrics;", "moveTo", "Lorg/json/JSONObject;", "params", "performDraw", "(Lorg/json/JSONObject;)Ljava/lang/String;", "imageData", "putImageData", "(Lcom/finogeeks/lib/applet/canvas/image/ImageData;II)V", "dirtyX", "dirtyY", "dirtyWidth", "dirtyHeight", "(Lcom/finogeeks/lib/applet/canvas/image/ImageData;IIIIII)V", "cpx", "cpy", "quadraticCurveTo", "rect", "reset", "resetTransform", "restore", "angle", "rotate", "(F)V", "", "radii", "roundRect", "(FFFF[F)V", "save", "scale", "matrix", "setTransform", "(Landroid/graphics/Matrix;)V", bt.at, "b", bt.aD, "d", "e", "f", "stroke", "strokeRect", "strokeText", "transform", "translate", "getCanvas", "()Landroid/graphics/Canvas;", "Landroid/graphics/Rect;", "drawImageDstRect", "Landroid/graphics/Rect;", "drawImageSrcRect", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;", "getFillStyle", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;", "setFillStyle", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/Style;)V", "fillStyle", "getFilter", "()Ljava/lang/String;", "setFilter", "(Ljava/lang/String;)V", "filter", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;", "getFont", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;", "setFont", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$Font;)V", "font", "getGlobalAlpha", "()F", "setGlobalAlpha", "globalAlpha", "getGlobalCompositeOperation", "setGlobalCompositeOperation", "globalCompositeOperation", "getLineCap", "setLineCap", "lineCap", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;", "getLineDash", "()Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;", "setLineDash", "(Lcom/finogeeks/lib/applet/canvas/_2d/paint/IWebPaint$LineDash;)V", "lineDash", "getLineJoin", "setLineJoin", "lineJoin", "getLineWidth", "setLineWidth", "lineWidth", "getMiterLimit", "setMiterLimit", "miterLimit", "Lcom/finogeeks/lib/applet/canvas/_2d/paint/WebPaint;", "path", "Lcom/finogeeks/lib/applet/canvas/_2d/geometry/WebPath;", "Ljava/util/Stack;", "pathStack", "Ljava/util/Stack;", "Lcom/finogeeks/lib/applet/canvas/_2d/ICanvas2D;", "getShadowBlur", "setShadowBlur", "shadowBlur", "getShadowColor", "()I", "setShadowColor", "(I)V", "shadowColor", "getShadowOffsetX", "setShadowOffsetX", "shadowOffsetX", "getShadowOffsetY", "setShadowOffsetY", "shadowOffsetY", "getStrokeStyle", "setStrokeStyle", "strokeStyle", "tempPath", "Landroid/graphics/RectF;", "tempRectF", "Landroid/graphics/RectF;", "getTextAlign", "setTextAlign", "textAlign", "getTextBaseline", "setTextBaseline", "textBaseline", "transformMatrix", "Landroid/graphics/Matrix;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class Painter2D implements com.finogeeks.lib.applet.canvas.context.a, IWebPaint {
    private WebPath a;
    private Stack<WebPath> b;
    private final WebPath c;
    private final RectF d;
    private final Rect e;
    private final Rect f;
    private final Matrix g;
    private final ICanvas2D h;
    private final WebPaint i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$a */
    /* JADX INFO: compiled from: Painter2D.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$b */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class b extends Lambda implements Function1<Canvas, Unit> {
        final /* synthetic */ float b;
        final /* synthetic */ float c;
        final /* synthetic */ float d;
        final /* synthetic */ float e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f, float f2, float f3, float f4) {
            super(1);
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = f4;
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            canvas.save();
            float f = this.b;
            float f2 = this.c;
            canvas.clipRect(f, f2, this.d + f, this.e + f2);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            canvas.restore();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$c */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class c extends Lambda implements Function1<Canvas, Unit> {
        c() {
            super(1);
        }

        public final void a(Canvas it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            it.clipPath(Painter2D.this.a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$d */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class d extends Lambda implements Function1<Canvas, Unit> {
        final /* synthetic */ IWebImage c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;
        final /* synthetic */ int f;
        final /* synthetic */ int g;
        final /* synthetic */ int h;
        final /* synthetic */ int i;
        final /* synthetic */ int j;
        final /* synthetic */ int k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(IWebImage iWebImage, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            super(1);
            this.c = iWebImage;
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = i6;
            this.j = i7;
            this.k = i8;
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            Bitmap b = this.c.getB();
            if (b != null) {
                Rect rect = Painter2D.this.e;
                int i = this.d;
                rect.set(i, this.e, Math.min(this.f + i, this.c.getWidth()), Math.min(this.e + this.g, this.c.getHeight()));
                Rect rect2 = Painter2D.this.f;
                int i2 = this.h;
                int i3 = this.i;
                rect2.set(i2, i3, this.j + i2, this.k + i3);
                canvas.drawBitmap(b, Painter2D.this.e, Painter2D.this.f, Painter2D.this.i.getB());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$e */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class e extends Lambda implements Function1<Canvas, Unit> {
        e() {
            super(1);
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            canvas.drawPath(Painter2D.this.a, Painter2D.this.i.k());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$f */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class f extends Lambda implements Function1<Canvas, Unit> {
        final /* synthetic */ float c;
        final /* synthetic */ float d;
        final /* synthetic */ float e;
        final /* synthetic */ float f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(float f, float f2, float f3, float f4) {
            super(1);
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = f4;
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            float f = this.c;
            float f2 = this.d;
            canvas.drawRect(f, f2, f + this.e, f2 + this.f, Painter2D.this.i.k());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$g */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class g extends Lambda implements Function1<Canvas, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ float d;
        final /* synthetic */ float e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, float f, float f2) {
            super(1);
            this.c = str;
            this.d = f;
            this.e = f2;
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            canvas.drawText(this.c, this.d, Painter2D.this.i.h(this.e), Painter2D.this.i.k());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$h */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class h extends Lambda implements Function1<Canvas, Unit> {
        final /* synthetic */ ImageData c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ImageData imageData) {
            super(1);
            this.c = imageData;
        }

        public final void a(Canvas it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            it.drawBitmap(this.c.getB(), Painter2D.this.e, Painter2D.this.f, Painter2D.this.i.getB());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$i */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class i extends Lambda implements Function1<WebPath, Unit> {
        final /* synthetic */ float b;
        final /* synthetic */ float c;
        final /* synthetic */ float d;
        final /* synthetic */ float e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(float f, float f2, float f3, float f4) {
            super(1);
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = f4;
        }

        public final void a(WebPath receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            receiver.a(this.b, this.c, this.d, this.e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(WebPath webPath) {
            a(webPath);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$j */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class j extends Lambda implements Function1<Canvas, Unit> {
        j() {
            super(1);
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            canvas.restoreToCount(canvas.getSaveCount());
            Painter2D.this.i.i();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$k */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class k extends Lambda implements Function1<Canvas, Unit> {
        k() {
            super(1);
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            if (canvas.getSaveCount() <= 1) {
                return;
            }
            canvas.restore();
            Painter2D.this.i.e();
            Painter2D painter2D = Painter2D.this;
            Object objPop = painter2D.b.pop();
            Intrinsics.checkExpressionValueIsNotNull(objPop, "pathStack.pop()");
            painter2D.a = (WebPath) objPop;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$l */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class l extends Lambda implements Function1<Canvas, Unit> {
        final /* synthetic */ float b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(float f) {
            super(1);
            this.b = f;
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            canvas.rotate((float) ((((double) this.b) / 3.141592653589793d) * ((double) 180)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$m */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class m extends Lambda implements Function1<Canvas, Unit> {
        m() {
            super(1);
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            canvas.save();
            Painter2D.this.i.g();
            Painter2D.this.b.push(Painter2D.this.a);
            Painter2D.this.a = new WebPath();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$n */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class n extends Lambda implements Function1<Canvas, Unit> {
        final /* synthetic */ float b;
        final /* synthetic */ float c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(float f, float f2) {
            super(1);
            this.b = f;
            this.c = f2;
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            canvas.scale(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$o */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class o extends Lambda implements Function1<Canvas, Unit> {
        o() {
            super(1);
        }

        public final void a(Canvas it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            it.setMatrix(Painter2D.this.g);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$p */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class p extends Lambda implements Function1<Canvas, Unit> {
        p() {
            super(1);
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            canvas.drawPath(Painter2D.this.a, Painter2D.this.i.u());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$q */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class q extends Lambda implements Function1<Canvas, Unit> {
        final /* synthetic */ float c;
        final /* synthetic */ float d;
        final /* synthetic */ float e;
        final /* synthetic */ float f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(float f, float f2, float f3, float f4) {
            super(1);
            this.c = f;
            this.d = f2;
            this.e = f3;
            this.f = f4;
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            float f = this.c;
            float f2 = this.d;
            canvas.drawRect(f, f2, f + this.e, f2 + this.f, Painter2D.this.i.u());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$r */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class r extends Lambda implements Function1<Canvas, Unit> {
        final /* synthetic */ String c;
        final /* synthetic */ float d;
        final /* synthetic */ float e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(String str, float f, float f2) {
            super(1);
            this.c = str;
            this.d = f;
            this.e = f2;
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            canvas.drawText(this.c, this.d, Painter2D.this.i.h(this.e), Painter2D.this.i.u());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$s */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class s extends Lambda implements Function1<Canvas, Unit> {
        s() {
            super(1);
        }

        public final void a(Canvas it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            it.getMatrix(Painter2D.this.g);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$t */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class t extends Lambda implements Function1<Canvas, Unit> {
        t() {
            super(1);
        }

        public final void a(Canvas it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            it.setMatrix(Painter2D.this.g);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.c.h.a$u */
    /* JADX INFO: compiled from: Painter2D.kt */
    static final class u extends Lambda implements Function1<Canvas, Unit> {
        final /* synthetic */ float b;
        final /* synthetic */ float c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(float f, float f2) {
            super(1);
            this.b = f;
            this.c = f2;
        }

        public final void a(Canvas canvas) {
            Intrinsics.checkParameterIsNotNull(canvas, "canvas");
            canvas.translate(this.b, this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
            a(canvas);
            return Unit.INSTANCE;
        }
    }

    static {
        new a(null);
    }

    public Painter2D(ICanvas2D provider, WebPaint paint) {
        Intrinsics.checkParameterIsNotNull(provider, "provider");
        Intrinsics.checkParameterIsNotNull(paint, "paint");
        this.h = provider;
        this.i = paint;
        this.a = new WebPath();
        this.b = new Stack<>();
        this.c = new WebPath();
        this.d = new RectF();
        this.e = new Rect();
        this.f = new Rect();
        this.g = new Matrix();
    }

    private final Canvas j() {
        return this.h.getC();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(int i2) {
        this.i.a(i2);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(IWebPaint.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.i.a(aVar);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(IWebPaint.b bVar) {
        this.i.a(bVar);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(Style style) {
        Intrinsics.checkParameterIsNotNull(style, "<set-?>");
        this.i.a(style);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void a(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.i.a(str);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public IWebPaint.a b() {
        return this.i.b();
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void b(float f2) {
        this.i.b(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void b(Style style) {
        Intrinsics.checkParameterIsNotNull(style, "<set-?>");
        this.i.b(style);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void b(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.i.b(str);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void c(float f2) {
        this.i.c(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void c(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.i.c(str);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void d(float f2) {
        this.i.d(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void e(float f2) {
        this.i.e(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void e(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.i.e(str);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void f(float f2) {
        this.i.f(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void f(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.i.f(str);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void g() {
        a(new m());
    }

    @Override // com.finogeeks.lib.applet.canvas._2d.paint.IWebPaint
    public void g(float f2) {
        this.i.g(f2);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void h() {
        a(new c());
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void i() {
        a(new j());
    }

    private final void b(Function1<? super WebPath, Unit> function1) {
        this.c.reset();
        WebPath webPath = this.a;
        WebPath webPath2 = this.c;
        function1.invoke(webPath2);
        webPath.addPath(webPath2);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void c(float f2, float f3, float f4, float f5) {
        a(new b(f2, f3, f4, f5));
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void d() {
        a(new e());
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void e() {
        a(new k());
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void f() {
        this.a.reset();
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public String a(JSONObject params) {
        Intrinsics.checkParameterIsNotNull(params, "params");
        throw new UnsupportedOperationException("Do not call this method. This method only available in WebCanvasContext2D");
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void c() {
        a(new p());
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public com.finogeeks.lib.applet.canvas._2d.paint.d d(String text) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        return this.i.d(text);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void e(float f2, float f3, float f4, float f5) {
        a(new q(f2, f3, f4, f5));
    }

    private final synchronized void a(Function1<? super Canvas, Unit> function1) {
        if (this.h.getE()) {
            try {
                function1.invoke(j());
            } catch (Throwable th) {
                th.printStackTrace();
                FLog.w("Painter2D", null, th);
            }
        }
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void b(String text, float f2, float f3) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        a(new g(text, f2, f3));
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void c(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.a.cubicTo(f2, f3, f4, f5, f6, f7);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void d(float f2, float f3) {
        this.a.lineTo(f2, f3);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void b(float f2, float f3) {
        this.a.moveTo(f2, f3);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void c(float f2, float f3) {
        a(new u(f2, f3));
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void d(float f2, float f3, float f4, float f5) {
        this.a.quadTo(f2, f3, f4, f5);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void b(float f2, float f3, float f4, float f5) {
        b(new i(f2, f3, f4, f5));
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void b(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.g.reset();
        this.g.postScale(f2 * this.h.getDensityY(), f5 * this.h.getDensityY());
        this.g.postSkew(f4, f3);
        this.g.postTranslate(f6 * this.h.getDensityX(), f7 * this.h.getDensityY());
        a(new o());
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2, float f3, float f4, float f5) {
        a(new f(f2, f3, f4, f5));
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(String text, float f2, float f3) {
        Intrinsics.checkParameterIsNotNull(text, "text");
        a(new r(text, f2, f3));
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2, float f3, float f4, float f5, float f6, boolean z) {
        double d2 = 180;
        float f7 = (float) ((((double) f5) / 3.141592653589793d) * d2);
        float f8 = (float) ((((double) f6) / 3.141592653589793d) * d2);
        this.d.set(f2 - f4, f3 - f4, f2 + f4, f3 + f4);
        float f9 = f8 - f7;
        if (f9 != 0.0f && f9 % 360.0f == 0.0f) {
            float f10 = f9 < ((float) 0) ? -180.0f : 180.0f;
            this.a.arcTo(this.d, f7, f10);
            this.a.arcTo(this.d, f7 + f10, f10);
        } else {
            if (z) {
                if (f8 > f7) {
                    f9 -= 360;
                }
            } else if (f8 < f7) {
                f9 = (f8 + 360) - f7;
            }
            this.a.arcTo(this.d, f7, f9);
        }
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2, float f3, float f4, float f5, float f6) {
        this.a.a(f2, f3, f4, f5, f6);
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a() {
        this.a.close();
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2) {
        a(new l(f2));
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2, float f3) {
        a(new n(f2, f3));
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(float f2, float f3, float f4, float f5, float f6, float f7) {
        a(new s());
        this.g.preScale(f2, f5);
        this.g.preSkew(f4 / f2, f3 / f5);
        if (f4 != 0.0f) {
            f6 *= f4;
        }
        if (f3 != 0.0f) {
            f7 *= f3;
        }
        this.g.preTranslate(f6, f7);
        a(new t());
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(IWebImage image, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        Intrinsics.checkParameterIsNotNull(image, "image");
        a(new d(image, i2, i3, i4, i5, i6, i7, i8, i9));
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public ImageData a(int i2, int i3, int i4, int i5) {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.finogeeks.lib.applet.canvas.context.a
    public void a(ImageData imageData, int i2, int i3, int i4, int i5, int i6, int i7) {
        Intrinsics.checkParameterIsNotNull(imageData, "imageData");
        this.e.set(i4, i5, i4 + i6, i5 + i7);
        this.f.set(i2 + i4, i3 + i5, i2 + i6 + i4, i3 + i7 + i5);
        a(new h(imageData));
    }

    public /* synthetic */ Painter2D(ICanvas2D iCanvas2D, WebPaint webPaint, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iCanvas2D, (i2 & 2) != 0 ? new WebPaint() : webPaint);
    }
}

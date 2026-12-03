package com.finogeeks.lib.applet.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Picture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ClientCertRequest;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.WebBackForwardList;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import com.finogeeks.lib.applet.modules.ext.ContextKt;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.utils.f1;
import com.finogeeks.lib.applet.utils.m1;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.huawei.hms.network.embedded.w9;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.export.external.extension.proxy.ProxyWebViewClientExtension;
import com.tencent.smtt.export.external.interfaces.ConsoleMessage;
import com.tencent.smtt.export.external.interfaces.GeolocationPermissionsCallback;
import com.tencent.smtt.export.external.interfaces.IX5WebChromeClient;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.DownloadListener;
import com.tencent.smtt.sdk.ValueCallback;
import com.tencent.smtt.sdk.WebViewCallbackClient;
import com.wsjsq_rn_app.privacysupport.ProtocolActivity;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: TbsWebView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0002ã\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0011\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0017J\u000f\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010\u0017J'\u0010,\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u001dH\u0016¢\u0006\u0004\b,\u0010-J7\u0010/\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u001d2\b\u0010+\u001a\u0004\u0018\u00010\u001d2\b\u0010.\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b/\u00100J+\u00102\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u0010&J\u0019\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00109\u001a\u000208H\u0016¢\u0006\u0004\b;\u0010<J\u0019\u0010>\u001a\u0004\u0018\u00010:2\u0006\u0010=\u001a\u000208H\u0016¢\u0006\u0004\b>\u0010<J+\u0010B\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\u001d2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010B\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\u001dH\u0016¢\u0006\u0004\bB\u0010DJ\u001f\u0010G\u001a\u00020\u00102\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ+\u0010L\u001a\u00020\u00102\u0006\u0010I\u001a\u00020\u001d2\b\u0010J\u001a\u0004\u0018\u00010\u001d2\b\u0010K\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bL\u0010-J?\u0010O\u001a\u00020\u00102\b\u0010M\u001a\u0004\u0018\u00010\u001d2\u0006\u0010I\u001a\u00020\u001d2\b\u0010J\u001a\u0004\u0018\u00010\u001d2\b\u0010K\u001a\u0004\u0018\u00010\u001d2\b\u0010N\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00102\u0006\u0010Q\u001a\u00020\u001dH\u0016¢\u0006\u0004\bR\u0010DJ/\u0010R\u001a\u00020\u00102\u0006\u0010S\u001a\u00020\u001d2\u0006\u0010T\u001a\u00020\u00042\u000e\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0UH\u0016¢\u0006\u0004\bR\u0010WJ\u000f\u0010X\u001a\u00020\u0010H\u0016¢\u0006\u0004\bX\u00105J\u000f\u0010Y\u001a\u00020\u0010H\u0016¢\u0006\u0004\bY\u00105J\u000f\u0010Z\u001a\u00020\u0004H\u0016¢\u0006\u0004\bZ\u0010\u0017J\u000f\u0010[\u001a\u00020\u0010H\u0016¢\u0006\u0004\b[\u00105J\u000f\u0010\\\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\\\u0010\u0017J\u000f\u0010]\u001a\u00020\u0010H\u0016¢\u0006\u0004\b]\u00105J\u0017\u0010_\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\rH\u0016¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\u00102\u0006\u0010^\u001a\u00020\rH\u0016¢\u0006\u0004\ba\u0010$J\u0017\u0010c\u001a\u00020\u00042\u0006\u0010b\u001a\u00020\u0004H\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020\u00042\u0006\u0010e\u001a\u00020\u0004H\u0016¢\u0006\u0004\bf\u0010dJ\u000f\u0010g\u001a\u00020\u0010H\u0016¢\u0006\u0004\bg\u00105J\u0011\u0010i\u001a\u0004\u0018\u00010hH\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u00102\u0006\u0010k\u001a\u00020\rH\u0016¢\u0006\u0004\bl\u0010$J\u000f\u0010m\u001a\u00020\u0010H\u0016¢\u0006\u0004\bm\u00105J\u0019\u0010o\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010nH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020nH\u0016¢\u0006\u0004\bq\u0010pJ\u001f\u0010r\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010*\u001a\u00020\u0004H\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u0010H\u0016¢\u0006\u0004\bt\u00105J\u000f\u0010u\u001a\u00020\u0010H\u0016¢\u0006\u0004\bu\u00105J\u000f\u0010v\u001a\u00020\u0010H\u0016¢\u0006\u0004\bv\u00105J\u000f\u0010w\u001a\u00020\u0010H\u0016¢\u0006\u0004\bw\u00105J\u000f\u0010x\u001a\u00020\u0010H\u0016¢\u0006\u0004\bx\u00105J\u0017\u0010z\u001a\u00020\u00102\u0006\u0010y\u001a\u00020\u0004H\u0016¢\u0006\u0004\bz\u0010&J\u000f\u0010{\u001a\u00020\u0010H\u0016¢\u0006\u0004\b{\u00105J\u000f\u0010|\u001a\u00020\u0010H\u0016¢\u0006\u0004\b|\u00105J\u000f\u0010}\u001a\u00020\u0010H\u0016¢\u0006\u0004\b}\u00105J\u000f\u0010~\u001a\u00020:H\u0016¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0081\u0001\u001a\u00020\u00102\u0007\u0010\u0080\u0001\u001a\u00020nH\u0016¢\u0006\u0005\b\u0081\u0001\u0010pJ\u001e\u0010\u0084\u0001\u001a\u00020\u00102\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001e\u0010\u0087\u0001\u001a\u00020\u00102\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J$\u0010\u008b\u0001\u001a\u00020\u00102\u0007\u0010\u0089\u0001\u001a\u00020\u001f2\u0007\u0010\u008a\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001a\u0010\u008d\u0001\u001a\u00020\u00102\u0007\u0010\u008a\u0001\u001a\u00020\u001dH\u0016¢\u0006\u0005\b\u008d\u0001\u0010DJ\u0019\u0010\u008e\u0001\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u008e\u0001\u0010&J\"\u0010\u008f\u0001\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010*\u001a\u00020\rH\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0011\u0010\u0091\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u0017J\u0011\u0010\u0092\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u0092\u0001\u0010\u0017J\u0011\u0010\u0093\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u0093\u0001\u0010\u0017J\u0011\u0010\u0094\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b\u0094\u0001\u0010\u0017J.\u0010\u0097\u0001\u001a\u00020\u00102\u0007\u0010\u0095\u0001\u001a\u00020\u001d2\u0011\u0010\u0096\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010UH\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0013\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001e\u0010\u009d\u0001\u001a\u00020\u00102\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u009c\u0001H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001R \u0010£\u0001\u001a\u00030\u009f\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b \u0001\u0010¡\u0001\u001a\u0005\b\t\u0010¢\u0001R'\u0010¤\u0001\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0005\b¤\u0001\u0010\u0017\"\u0005\b¦\u0001\u0010&R\u0017\u0010©\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001R\u0017\u0010«\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\b\u001a\u0006\bª\u0001\u0010¨\u0001R\u0017\u0010\u00ad\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\b\u001a\u0006\b¬\u0001\u0010¨\u0001R0\u0010´\u0001\u001a\u0005\u0018\u00010®\u00012\n\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R\u0018\u0010¸\u0001\u001a\u00030µ\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010?\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\b\u001a\u0006\b¹\u0001\u0010º\u0001R\u0019\u0010¼\u0001\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\b\u001a\u0006\b»\u0001\u0010º\u0001R\u0019\u0010¾\u0001\u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\b\u001a\u0006\b½\u0001\u0010º\u0001R\u001a\u0010Â\u0001\u001a\u0005\u0018\u00010¿\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u0017\u0010Ä\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010¨\u0001R\u0016\u0010Æ\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÅ\u0001\u0010\u0017R0\u0010Ì\u0001\u001a\u0005\u0018\u00010Ç\u00012\n\u0010¯\u0001\u001a\u0005\u0018\u00010Ç\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R8\u0010Î\u0001\u001a\u0005\u0018\u00010Í\u00012\n\u0010¯\u0001\u001a\u0005\u0018\u00010Í\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R\u0017\u0010Õ\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÔ\u0001\u0010¨\u0001R\u0017\u0010×\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÖ\u0001\u0010¨\u0001R\u0018\u0010Û\u0001\u001a\u00030Ø\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÙ\u0001\u0010Ú\u0001R\u0016\u0010Ü\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÜ\u0001\u0010\u0017R'\u0010Ý\u0001\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0016\n\u0006\bÝ\u0001\u0010¥\u0001\u001a\u0005\bÝ\u0001\u0010\u0017\"\u0005\bÞ\u0001\u0010&R\u001c\u0010ß\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u001c\u0010á\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001¨\u0006ä\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/webview/TbsWebView;", "Lcom/finogeeks/lib/applet/webview/IWebView;", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "", "forShowComponent", "<init>", "(Landroid/content/Context;Z)V", "Landroid/view/View;", "getWebView", "()Landroid/view/View;", "getInnerView", "view", "", "width", "height", "", "addToInnerView", "(Landroid/view/View;II)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "isTbsWebView", "()Z", "isUseX5Core", "horizontalEnabled", "verticalEnabled", "setScrollBarEnabled", "(ZZ)V", "", "var1", "", "createPrintDocumentAdapter", "(Ljava/lang/String;)Ljava/lang/Object;", "style", "setScrollBarStyle", "(I)V", "setHorizontalScrollbarOverlay", "(Z)V", "setVerticalScrollbarOverlay", "overlayHorizontalScrollbar", "overlayVerticalScrollbar", "var2", "var3", "savePassword", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "var4", "setHttpAuthUsernamePassword", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getHttpAuthUsernamePassword", "(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "destroy", "()V", "networkUp", "setNetworkAvailable", "Landroid/os/Bundle;", "outState", "Landroid/webkit/WebBackForwardList;", "saveState", "(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;", "inState", "restoreState", ImagesContract.URL, "", "extraHeaders", "loadUrl", "(Ljava/lang/String;Ljava/util/Map;)V", "(Ljava/lang/String;)V", "", "postData", "postUrl", "(Ljava/lang/String;[B)V", "data", "mimeType", w9.n, "loadData", "baseUrl", "historyUrl", "loadDataWithBaseURL", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "filename", "saveWebArchive", "basename", "autoname", "Landroid/webkit/ValueCallback;", "callback", "(Ljava/lang/String;ZLandroid/webkit/ValueCallback;)V", "stopLoading", "reload", "canGoBack", "goBack", "canGoForward", "goForward", "steps", "canGoBackOrForward", "(I)Z", "goBackOrForward", "top", "pageUp", "(Z)Z", "bottom", "pageDown", "clearView", "Landroid/graphics/Picture;", "capturePicture", "()Landroid/graphics/Picture;", "scaleInPercent", "setInitialScale", "invokeZoomPicker", "Landroid/os/Message;", "requestFocusNodeHref", "(Landroid/os/Message;)V", "requestImageRef", "setRendererPriorityPolicy", "(IZ)V", "pauseTimers", "resumeTimers", "onPause", "onResume", "freeMemory", "includeDiskFiles", "clearCache", "clearFormData", "clearHistory", "clearSslPreferences", "copyBackForwardList", "()Landroid/webkit/WebBackForwardList;", "response", "documentHasImages", "Landroid/webkit/DownloadListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setDownloadListener", "(Landroid/webkit/DownloadListener;)V", "Landroid/webkit/WebView$PictureListener;", "setPictureListener", "(Landroid/webkit/WebView$PictureListener;)V", "obj", "interfaceName", "addJavascriptInterface", "(Ljava/lang/Object;Ljava/lang/String;)V", "removeJavascriptInterface", "setMapTrackballToArrowKeys", "flingScroll", "(II)V", "canZoomIn", "canZoomOut", "zoomIn", "zoomOut", "script", "valueCallback", "executeJavaScript", "(Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "Lcom/finogeeks/lib/applet/webview/HitTestResult;", "hitTestResult", "()Lcom/finogeeks/lib/applet/webview/HitTestResult;", "Lcom/finogeeks/lib/applet/webview/IWebView$OnScrollListener;", "setOnScrollListener", "(Lcom/finogeeks/lib/applet/webview/IWebView$OnScrollListener;)V", "Lcom/tencent/smtt/sdk/WebView;", "webView$delegate", "Lkotlin/Lazy;", "()Lcom/tencent/smtt/sdk/WebView;", "webView", "isDestroyed", "Z", "setDestroyed", "getWebScrollX", "()I", "webScrollX", "getWebScrollY", "webScrollY", "getVisibleTitleHeight", "visibleTitleHeight", "Landroid/net/http/SslCertificate;", "value", "getCertificate", "()Landroid/net/http/SslCertificate;", "setCertificate", "(Landroid/net/http/SslCertificate;)V", "certificate", "", "getScale", "()F", "scale", "getUrl", "()Ljava/lang/String;", "getOriginalUrl", "originalUrl", "getTitle", ProtocolActivity.EXTRA_TITLE, "Landroid/graphics/Bitmap;", "getFavicon", "()Landroid/graphics/Bitmap;", "favicon", "getRendererRequestedPriority", "rendererRequestedPriority", "getRendererPriorityWaivedWhenNotVisible", "rendererPriorityWaivedWhenNotVisible", "Lcom/finogeeks/lib/applet/webview/WebChromeClient;", "getWebChromeClient", "()Lcom/finogeeks/lib/applet/webview/WebChromeClient;", "setWebChromeClient", "(Lcom/finogeeks/lib/applet/webview/WebChromeClient;)V", "webChromeClient", "Lcom/finogeeks/lib/applet/webview/WebViewClient;", "webViewClient", "Lcom/finogeeks/lib/applet/webview/WebViewClient;", "getWebViewClient", "()Lcom/finogeeks/lib/applet/webview/WebViewClient;", "setWebViewClient", "(Lcom/finogeeks/lib/applet/webview/WebViewClient;)V", "getProgress", "progress", "getContentHeight", "contentHeight", "Landroid/webkit/WebSettings;", "getSettings", "()Landroid/webkit/WebSettings;", "settings", "isPrivateBrowsingEnabled", "isWebViewShouldBeTouched", "setWebViewShouldBeTouched", "mWebChromeClient", "Lcom/finogeeks/lib/applet/webview/WebChromeClient;", "onWebViewScrollListener", "Lcom/finogeeks/lib/applet/webview/IWebView$OnScrollListener;", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class TbsWebView implements IWebView {
    static final /* synthetic */ KProperty[] h = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TbsWebView.class), "webView", "getWebView()Lcom/tencent/smtt/sdk/WebView;"))};
    private boolean b;
    private final Lazy c;
    private IWebView.b d;
    private WebChromeClient e;
    private WebViewClient f;
    private boolean g;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$a */
    /* JADX INFO: compiled from: TbsWebView.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$b */
    /* JADX INFO: compiled from: TbsWebView.kt */
    static final class b<T> implements ValueCallback<String> {
        final /* synthetic */ android.webkit.ValueCallback a;

        b(android.webkit.ValueCallback valueCallback) {
            this.a = valueCallback;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(String str) {
            android.webkit.ValueCallback valueCallback = this.a;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$c */
    /* JADX INFO: compiled from: TbsWebView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    static final class c implements Runnable {
        final /* synthetic */ String c;
        final /* synthetic */ android.webkit.ValueCallback d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$c$a */
        /* JADX INFO: compiled from: TbsWebView.kt */
        static final class a<T> implements ValueCallback<String> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void onReceiveValue(String str) {
                android.webkit.ValueCallback valueCallback = c.this.d;
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(str);
                }
            }
        }

        c(String str, android.webkit.ValueCallback valueCallback) {
            this.c = str;
            this.d = valueCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!TbsWebView.this.getB()) {
                TbsWebView.this.getWebView().evaluateJavascript(this.c, new a());
                return;
            }
            FLog.w$default("TbsWebView", "executeJavaScript return, webView destroyed, script=" + this.c, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$d */
    /* JADX INFO: compiled from: TbsWebView.kt */
    static final class d<T> implements ValueCallback<String> {
        final /* synthetic */ android.webkit.ValueCallback a;

        d(android.webkit.ValueCallback valueCallback) {
            this.a = valueCallback;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onReceiveValue(String str) {
            this.a.onReceiveValue(str);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$e */
    /* JADX INFO: compiled from: TbsWebView.kt */
    static final class e implements DownloadListener {
        final /* synthetic */ android.webkit.DownloadListener a;

        e(android.webkit.DownloadListener downloadListener) {
            this.a = downloadListener;
        }

        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            android.webkit.DownloadListener downloadListener = this.a;
            if (downloadListener != null) {
                downloadListener.onDownloadStart(str, str2, str3, str4, j);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$f */
    /* JADX INFO: compiled from: TbsWebView.kt */
    static final class f implements com.tencent.smtt.sdk.WebView.PictureListener {
        final /* synthetic */ android.webkit.WebView.PictureListener a;

        f(android.webkit.WebView.PictureListener pictureListener) {
            this.a = pictureListener;
        }

        public final void onNewPicture(com.tencent.smtt.sdk.WebView webView, Picture picture) {
            android.webkit.WebView.PictureListener pictureListener = this.a;
            if (pictureListener != null) {
                pictureListener.onNewPicture(null, picture);
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$h */
    /* JADX INFO: compiled from: TbsWebView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/webview/TbsWebView$webView$2$1$1", "invoke", "()Lcom/finogeeks/lib/applet/webview/TbsWebView$webView$2$1$1;"}, k = 3, mv = {1, 1, 16})
    static final class h extends Lambda implements Function0<a.C0214a> {
        final /* synthetic */ Context c;
        final /* synthetic */ boolean d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$h$a */
        /* JADX INFO: compiled from: TbsWebView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "com/finogeeks/lib/applet/webview/TbsWebView$webView$2$1$1", "it", "Landroid/content/Context;", "invoke", "(Landroid/content/Context;)Lcom/finogeeks/lib/applet/webview/TbsWebView$webView$2$1$1;"}, k = 3, mv = {1, 1, 16})
        static final class a extends Lambda implements Function1<Context, C0214a> {

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TbsWebView.kt */
            public static final class C0214a extends com.tencent.smtt.sdk.WebView {
                C0214a(Context context) {
                    super(context);
                }

                public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                    if (TbsWebView.this.getG()) {
                        return true;
                    }
                    return super.onInterceptTouchEvent(motionEvent);
                }

                protected void onScrollChanged(int i, int i2, int i3, int i4) {
                    super.onScrollChanged(i, i2, i3, i4);
                    IWebView.b bVar = TbsWebView.this.d;
                    if (bVar != null) {
                        bVar.onScrollChanged(i, i2, i3, i4);
                    }
                }

                public boolean onTouchEvent(MotionEvent motionEvent) {
                    if (TbsWebView.this.getG()) {
                        getView().onTouchEvent(motionEvent);
                    }
                    Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
                    if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
                        TbsWebView.this.setWebViewShouldBeTouched(false);
                    }
                    return super.onTouchEvent(motionEvent);
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$h$a$b */
            /* JADX INFO: compiled from: TbsWebView.kt */
            public static final class b extends ProxyWebViewClientExtension {
                final /* synthetic */ c a;

                b(c cVar) {
                    this.a = cVar;
                }

                public void computeScroll(View view) {
                    this.a.computeScroll(view);
                }

                public boolean dispatchTouchEvent(MotionEvent motionEvent, View view) {
                    return this.a.dispatchTouchEvent(motionEvent, view);
                }

                public boolean onInterceptTouchEvent(MotionEvent motionEvent, View view) {
                    return this.a.onInterceptTouchEvent(motionEvent, view);
                }

                public void onOverScrolled(int i, int i2, boolean z, boolean z2, View view) {
                    this.a.onOverScrolled(i, i2, z, z2, view);
                }

                public void onScrollChanged(int i, int i2, int i3, int i4, View view) {
                    this.a.onScrollChanged(i, i2, i3, i4, view);
                }

                public boolean onTouchEvent(MotionEvent motionEvent, View view) {
                    return this.a.onTouchEvent(motionEvent, view);
                }

                public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, View view) {
                    return this.a.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z, view);
                }
            }

            /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$h$a$c */
            /* JADX INFO: compiled from: TbsWebView.kt */
            public static final class c implements WebViewCallbackClient {
                final /* synthetic */ C0214a a;

                c(C0214a c0214a) {
                    this.a = c0214a;
                }

                public void computeScroll(View view) {
                    this.a.super_computeScroll();
                }

                public boolean dispatchTouchEvent(MotionEvent motionEvent, View view) {
                    return this.a.super_dispatchTouchEvent(motionEvent);
                }

                public void invalidate() {
                }

                public boolean onInterceptTouchEvent(MotionEvent motionEvent, View view) {
                    return this.a.super_onInterceptTouchEvent(motionEvent);
                }

                public void onOverScrolled(int i, int i2, boolean z, boolean z2, View view) {
                    ViewParent viewParentA;
                    if (z && (viewParentA = m1.a(this.a)) != null) {
                        viewParentA.requestDisallowInterceptTouchEvent(false);
                    }
                    this.a.super_onOverScrolled(i, i2, z, z2);
                }

                public void onScrollChanged(int i, int i2, int i3, int i4, View view) {
                    this.a.super_onScrollChanged(i, i2, i3, i4);
                }

                public boolean onTouchEvent(MotionEvent motionEvent, View view) {
                    return this.a.super_onTouchEvent(motionEvent);
                }

                public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, View view) {
                    return this.a.super_overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
                }
            }

            a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C0214a invoke(Context it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                C0214a c0214a = new C0214a(h.this.c);
                if (h.this.d) {
                    c cVar = new c(c0214a);
                    c0214a.setWebViewCallbackClient(cVar);
                    IX5WebViewExtension x5WebViewExtension = c0214a.getX5WebViewExtension();
                    if (x5WebViewExtension != null) {
                        x5WebViewExtension.setWebViewClientExtension(new b(cVar));
                    }
                }
                return c0214a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Context context, boolean z) {
            super(0);
            this.c = context;
            this.d = z;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final a.C0214a invoke() {
            return (a.C0214a) ContextKt.createWithConfigurationRestore(this.c, new a());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$i */
    /* JADX INFO: compiled from: TbsWebView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000{\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J$\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u000bH\u0016J\u001c\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\r\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u000e\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\u000f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0012H\u0017J$\u0010\u0013\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010\u0015H\u0017J.\u0010\u0013\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00162\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u0016J0\u0010\u0018\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00192\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u0016J\"\u0010\u001a\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u001bH\u0017J0\u0010\u001c\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H\u0016J$\u0010\u001d\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\b\u001a\u00020\u001fH\u0016J\u001c\u0010 \u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010!H\u0016J\"\u0010\"\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020#2\u0006\u0010\b\u001a\u00020#H\u0016J&\u0010$\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u000bH\u0016J\u001c\u0010%\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010&H\u0016J\u001c\u0010'\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0014H\u0017J&\u0010'\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010(H\u0017J\u001e\u0010'\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0017J\u001c\u0010)\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010&H\u0016J\u001a\u0010*\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0014H\u0017J\u001c\u0010*\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006+"}, d2 = {"com/finogeeks/lib/applet/webview/TbsWebView$webViewClient$1", "Lcom/tencent/smtt/sdk/WebViewClient;", "doUpdateVisitedHistory", "", "p0", "Lcom/tencent/smtt/sdk/WebView;", "p1", "", "p2", "", "onFormResubmission", "Landroid/os/Message;", "onLoadResource", "onPageCommitVisible", "onPageFinished", "onPageStarted", "Landroid/graphics/Bitmap;", "onReceivedClientCertRequest", "Lcom/tencent/smtt/export/external/interfaces/ClientCertRequest;", "onReceivedError", "Lcom/tencent/smtt/export/external/interfaces/WebResourceRequest;", "Lcom/tencent/smtt/export/external/interfaces/WebResourceError;", "", "p3", "onReceivedHttpAuthRequest", "Lcom/tencent/smtt/export/external/interfaces/HttpAuthHandler;", "onReceivedHttpError", "Lcom/tencent/smtt/export/external/interfaces/WebResourceResponse;", "onReceivedLoginRequest", "onReceivedSslError", "Lcom/tencent/smtt/export/external/interfaces/SslErrorHandler;", "Lcom/tencent/smtt/export/external/interfaces/SslError;", "onRenderProcessGone", "Lcom/tencent/smtt/sdk/WebViewClient$RenderProcessGoneDetail;", "onScaleChanged", "", "onTooManyRedirects", "onUnhandledKeyEvent", "Landroid/view/KeyEvent;", "shouldInterceptRequest", "Landroid/os/Bundle;", "shouldOverrideKeyEvent", "shouldOverrideUrlLoading", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class i extends com.tencent.smtt.sdk.WebViewClient {
        final /* synthetic */ WebViewClient b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$i$a */
        /* JADX INFO: compiled from: TbsWebView.kt */
        public static final class a extends ClientCertRequest {
            final /* synthetic */ com.tencent.smtt.export.external.interfaces.ClientCertRequest a;

            a(com.tencent.smtt.export.external.interfaces.ClientCertRequest clientCertRequest) {
                this.a = clientCertRequest;
            }

            @Override // android.webkit.ClientCertRequest
            public void cancel() {
                this.a.cancel();
            }

            @Override // android.webkit.ClientCertRequest
            public String getHost() {
                String host = this.a.getHost();
                Intrinsics.checkExpressionValueIsNotNull(host, "p1.host");
                return host;
            }

            @Override // android.webkit.ClientCertRequest
            public String[] getKeyTypes() {
                return this.a.getKeyTypes();
            }

            @Override // android.webkit.ClientCertRequest
            public int getPort() {
                return this.a.getPort();
            }

            @Override // android.webkit.ClientCertRequest
            public Principal[] getPrincipals() {
                return this.a.getPrincipals();
            }

            @Override // android.webkit.ClientCertRequest
            public void ignore() {
                this.a.ignore();
            }

            @Override // android.webkit.ClientCertRequest
            public void proceed(PrivateKey privateKey, X509Certificate[] x509CertificateArr) {
                this.a.proceed(privateKey, x509CertificateArr);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$i$b */
        /* JADX INFO: compiled from: TbsWebView.kt */
        public static final class b extends WebResourceError {
            final /* synthetic */ com.tencent.smtt.export.external.interfaces.WebResourceError a;

            b(com.tencent.smtt.export.external.interfaces.WebResourceError webResourceError) {
                this.a = webResourceError;
            }

            @Override // com.finogeeks.lib.applet.webview.WebResourceError
            public CharSequence getDescription() {
                com.tencent.smtt.export.external.interfaces.WebResourceError webResourceError = this.a;
                if (webResourceError != null) {
                    return webResourceError.getDescription();
                }
                return null;
            }

            @Override // com.finogeeks.lib.applet.webview.WebResourceError
            public int getErrorCode() {
                com.tencent.smtt.export.external.interfaces.WebResourceError webResourceError = this.a;
                if (webResourceError != null) {
                    return webResourceError.getErrorCode();
                }
                return 0;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$i$c */
        /* JADX INFO: compiled from: TbsWebView.kt */
        public static final class c implements HttpAuthHandler {
            final /* synthetic */ com.tencent.smtt.export.external.interfaces.HttpAuthHandler a;

            c(com.tencent.smtt.export.external.interfaces.HttpAuthHandler httpAuthHandler) {
                this.a = httpAuthHandler;
            }

            @Override // com.finogeeks.lib.applet.webview.HttpAuthHandler
            public void cancel() {
                com.tencent.smtt.export.external.interfaces.HttpAuthHandler httpAuthHandler = this.a;
                if (httpAuthHandler != null) {
                    httpAuthHandler.cancel();
                }
            }

            @Override // com.finogeeks.lib.applet.webview.HttpAuthHandler
            public void proceed(String username, String password) {
                Intrinsics.checkParameterIsNotNull(username, "username");
                Intrinsics.checkParameterIsNotNull(password, "password");
                com.tencent.smtt.export.external.interfaces.HttpAuthHandler httpAuthHandler = this.a;
                if (httpAuthHandler != null) {
                    httpAuthHandler.proceed(username, password);
                }
            }

            @Override // com.finogeeks.lib.applet.webview.HttpAuthHandler
            public boolean useHttpAuthUsernamePassword() {
                com.tencent.smtt.export.external.interfaces.HttpAuthHandler httpAuthHandler = this.a;
                if (httpAuthHandler != null) {
                    return httpAuthHandler.useHttpAuthUsernamePassword();
                }
                return false;
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$i$d */
        /* JADX INFO: compiled from: TbsWebView.kt */
        public static final class d implements SslErrorHandler {
            final /* synthetic */ com.tencent.smtt.export.external.interfaces.SslErrorHandler a;

            d(com.tencent.smtt.export.external.interfaces.SslErrorHandler sslErrorHandler) {
                this.a = sslErrorHandler;
            }

            @Override // com.finogeeks.lib.applet.webview.SslErrorHandler
            public void cancel() {
                com.tencent.smtt.export.external.interfaces.SslErrorHandler sslErrorHandler = this.a;
                if (sslErrorHandler != null) {
                    sslErrorHandler.cancel();
                }
            }

            @Override // com.finogeeks.lib.applet.webview.SslErrorHandler
            public void proceed() {
                com.tencent.smtt.export.external.interfaces.SslErrorHandler sslErrorHandler = this.a;
                if (sslErrorHandler != null) {
                    sslErrorHandler.proceed();
                }
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$i$e */
        /* JADX INFO: compiled from: TbsWebView.kt */
        public static final class e implements WebViewClient.RenderProcessGoneDetail {
            final /* synthetic */ com.tencent.smtt.sdk.WebViewClient.RenderProcessGoneDetail a;

            e(com.tencent.smtt.sdk.WebViewClient.RenderProcessGoneDetail renderProcessGoneDetail) {
                this.a = renderProcessGoneDetail;
            }

            @Override // com.finogeeks.lib.applet.webview.WebViewClient.RenderProcessGoneDetail
            public boolean didCrash() {
                com.tencent.smtt.sdk.WebViewClient.RenderProcessGoneDetail renderProcessGoneDetail = this.a;
                if (renderProcessGoneDetail != null) {
                    return renderProcessGoneDetail.didCrash();
                }
                return false;
            }
        }

        i(WebViewClient webViewClient) {
            this.b = webViewClient;
        }

        public void doUpdateVisitedHistory(com.tencent.smtt.sdk.WebView p0, String p1, boolean p2) {
            this.b.doUpdateVisitedHistory(TbsWebView.this, p1, p2);
        }

        public void onFormResubmission(com.tencent.smtt.sdk.WebView p0, Message p1, Message p2) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            this.b.onFormResubmission(TbsWebView.this, p1, p2);
        }

        public void onLoadResource(com.tencent.smtt.sdk.WebView p0, String p1) {
            this.b.onLoadResource(TbsWebView.this, p1);
        }

        public void onPageCommitVisible(com.tencent.smtt.sdk.WebView p0, String p1) {
            this.b.onPageCommitVisible(TbsWebView.this, p1);
        }

        public void onPageFinished(com.tencent.smtt.sdk.WebView p0, String p1) {
            this.b.onPageFinished(TbsWebView.this, p1);
        }

        public void onPageStarted(com.tencent.smtt.sdk.WebView p0, String p1, Bitmap p2) {
            this.b.onPageStarted(TbsWebView.this, p1, p2);
        }

        public void onReceivedClientCertRequest(com.tencent.smtt.sdk.WebView p0, com.tencent.smtt.export.external.interfaces.ClientCertRequest p1) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            this.b.onReceivedClientCertRequest(TbsWebView.this, new a(p1));
        }

        public void onReceivedError(com.tencent.smtt.sdk.WebView p0, int p1, String p2, String p3) {
            this.b.onReceivedError(TbsWebView.this, p1, p2, p3);
        }

        public void onReceivedHttpAuthRequest(com.tencent.smtt.sdk.WebView p0, com.tencent.smtt.export.external.interfaces.HttpAuthHandler p1, String p2, String p3) {
            this.b.onReceivedHttpAuthRequest(TbsWebView.this, new c(p1), p2, p3);
        }

        public void onReceivedHttpError(com.tencent.smtt.sdk.WebView p0, WebResourceRequest p1, WebResourceResponse p2) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            Intrinsics.checkParameterIsNotNull(p2, "p2");
            try {
                this.b.onReceivedHttpError(TbsWebView.this, com.finogeeks.lib.applet.webview.f.a(p1), com.finogeeks.lib.applet.webview.f.a(p2));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public void onReceivedLoginRequest(com.tencent.smtt.sdk.WebView p0, String p1, String p2, String p3) {
            this.b.onReceivedLoginRequest(TbsWebView.this, p1, p2, p3);
        }

        public void onReceivedSslError(com.tencent.smtt.sdk.WebView p0, com.tencent.smtt.export.external.interfaces.SslErrorHandler p1, SslError p2) {
            Intrinsics.checkParameterIsNotNull(p2, "p2");
            this.b.onReceivedSslError(TbsWebView.this, new d(p1), new android.net.http.SslError(p2.getPrimaryError(), p2.getCertificate(), p2.getUrl()));
        }

        public boolean onRenderProcessGone(com.tencent.smtt.sdk.WebView p0, com.tencent.smtt.sdk.WebViewClient.RenderProcessGoneDetail p1) {
            return this.b.onRenderProcessGone(TbsWebView.this, new e(p1));
        }

        public void onScaleChanged(com.tencent.smtt.sdk.WebView p0, float p1, float p2) {
            this.b.onScaleChanged(TbsWebView.this, p1, p2);
        }

        public void onTooManyRedirects(com.tencent.smtt.sdk.WebView p0, Message p1, Message p2) {
            this.b.onTooManyRedirects(TbsWebView.this, p1, p2);
        }

        public void onUnhandledKeyEvent(com.tencent.smtt.sdk.WebView p0, KeyEvent p1) {
            this.b.onUnhandledKeyEvent(TbsWebView.this, p1);
        }

        public WebResourceResponse shouldInterceptRequest(com.tencent.smtt.sdk.WebView p0, String p1) {
            android.webkit.WebResourceResponse webResourceResponseShouldInterceptRequest = this.b.shouldInterceptRequest(TbsWebView.this, p1);
            if (webResourceResponseShouldInterceptRequest != null) {
                return com.finogeeks.lib.applet.webview.f.a(webResourceResponseShouldInterceptRequest);
            }
            return null;
        }

        public boolean shouldOverrideKeyEvent(com.tencent.smtt.sdk.WebView p0, KeyEvent p1) {
            return this.b.shouldOverrideKeyEvent(TbsWebView.this, p1);
        }

        public boolean shouldOverrideUrlLoading(com.tencent.smtt.sdk.WebView p0, String p1) {
            return this.b.shouldOverrideUrlLoading(TbsWebView.this, p1);
        }

        public void onReceivedError(com.tencent.smtt.sdk.WebView p0, WebResourceRequest p1, com.tencent.smtt.export.external.interfaces.WebResourceError p2) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            this.b.onReceivedError(TbsWebView.this, com.finogeeks.lib.applet.webview.f.a(p1), new b(p2));
        }

        public boolean shouldOverrideUrlLoading(com.tencent.smtt.sdk.WebView p0, WebResourceRequest p1) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            return this.b.shouldOverrideUrlLoading(TbsWebView.this, com.finogeeks.lib.applet.webview.f.a(p1));
        }

        public WebResourceResponse shouldInterceptRequest(com.tencent.smtt.sdk.WebView p0, WebResourceRequest p1) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            android.webkit.WebResourceResponse webResourceResponseShouldInterceptRequest = this.b.shouldInterceptRequest(TbsWebView.this, com.finogeeks.lib.applet.webview.f.a(p1));
            if (webResourceResponseShouldInterceptRequest != null) {
                return com.finogeeks.lib.applet.webview.f.a(webResourceResponseShouldInterceptRequest);
            }
            return null;
        }

        public WebResourceResponse shouldInterceptRequest(com.tencent.smtt.sdk.WebView p0, WebResourceRequest p1, Bundle p2) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            android.webkit.WebResourceResponse webResourceResponseShouldInterceptRequest = this.b.shouldInterceptRequest(TbsWebView.this, com.finogeeks.lib.applet.webview.f.a(p1), p2);
            if (webResourceResponseShouldInterceptRequest != null) {
                return com.finogeeks.lib.applet.webview.f.a(webResourceResponseShouldInterceptRequest);
            }
            return null;
        }
    }

    static {
        new a(null);
    }

    public TbsWebView(Context context, boolean z) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.c = LazyKt.lazy(new h(context, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.tencent.smtt.sdk.WebView getWebView() {
        Lazy lazy = this.c;
        KProperty kProperty = h[0];
        return (com.tencent.smtt.sdk.WebView) lazy.getValue();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void addJavascriptInterface(Object obj, String interfaceName) {
        Intrinsics.checkParameterIsNotNull(obj, "obj");
        Intrinsics.checkParameterIsNotNull(interfaceName, "interfaceName");
        getWebView().addJavascriptInterface(obj, interfaceName);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void addToInnerView(View view, int width, int height) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        View innerView = getInnerView();
        if (innerView == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ((ViewGroup) innerView).addView(view, width, height);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean canGoBack() {
        return getWebView().canGoBack();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean canGoBackOrForward(int steps) {
        return getWebView().canGoBackOrForward(steps);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean canGoForward() {
        return getWebView().canGoForward();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean canZoomIn() {
        return getWebView().canZoomIn();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean canZoomOut() {
        return getWebView().canZoomOut();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public Picture capturePicture() {
        return getWebView().capturePicture();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void clearCache(boolean includeDiskFiles) {
        getWebView().clearCache(includeDiskFiles);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void clearFormData() {
        getWebView().clearFormData();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void clearHistory() {
        getWebView().clearHistory();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void clearSslPreferences() {
        getWebView().clearSslPreferences();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void clearView() {
        getWebView().clearView();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public WebBackForwardList copyBackForwardList() {
        com.tencent.smtt.sdk.WebBackForwardList webBackForwardListCopyBackForwardList = getWebView().copyBackForwardList();
        Intrinsics.checkExpressionValueIsNotNull(webBackForwardListCopyBackForwardList, "webView.copyBackForwardList()");
        return com.finogeeks.lib.applet.webview.f.a(webBackForwardListCopyBackForwardList);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public Object createPrintDocumentAdapter(String var1) {
        Intrinsics.checkParameterIsNotNull(var1, "var1");
        return getWebView().createPrintDocumentAdapter(var1);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void destroy() {
        getWebView().destroy();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void documentHasImages(Message response) {
        Intrinsics.checkParameterIsNotNull(response, "response");
        getWebView().documentHasImages(response);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSExecutor
    public void executeJavaScript(String script, android.webkit.ValueCallback<String> valueCallback) {
        Intrinsics.checkParameterIsNotNull(script, "script");
        if (getB()) {
            FLog.w$default("TbsWebView", "executeJavaScript return, webView destroyed, script=" + script, null, 4, null);
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            getWebView().evaluateJavascript(script, new b(valueCallback));
        } else {
            f1.a().post(new c(script, valueCallback));
        }
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void flingScroll(int var1, int var2) {
        getWebView().flingScroll(var1, var2);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void freeMemory() {
        getWebView().freeMemory();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public SslCertificate getCertificate() {
        return getWebView().getCertificate();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getContentHeight() {
        return getWebView().getContentHeight();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public Bitmap getFavicon() {
        return getWebView().getFavicon();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public String[] getHttpAuthUsernamePassword(String var1, String var2) {
        return getWebView().getHttpAuthUsernamePassword(var1, var2);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public View getInnerView() {
        View view = getWebView().getView();
        Intrinsics.checkExpressionValueIsNotNull(view, "webView.view");
        return view;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public String getOriginalUrl() {
        return getWebView().getOriginalUrl();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getProgress() {
        return getWebView().getProgress();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean getRendererPriorityWaivedWhenNotVisible() {
        return getWebView().getRendererPriorityWaivedWhenNotVisible();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getRendererRequestedPriority() {
        return getWebView().getRendererRequestedPriority();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public float getScale() {
        return getWebView().getScale();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public WebSettings getSettings() {
        com.tencent.smtt.sdk.WebSettings settings = getWebView().getSettings();
        Intrinsics.checkExpressionValueIsNotNull(settings, "webView.settings");
        return com.finogeeks.lib.applet.webview.f.a(settings, getWebView());
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public String getTitle() {
        return getWebView().getTitle();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public String getUrl() {
        return getWebView().getUrl();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getViewId() {
        return IWebView.a.a(this);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getVisibleTitleHeight() {
        return getWebView().getVisibleTitleHeight();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    /* JADX INFO: renamed from: getWebChromeClient, reason: from getter */
    public WebChromeClient getE() {
        return this.e;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getWebScrollX() {
        return getWebView().getWebScrollX();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public int getWebScrollY() {
        return getWebView().getWebScrollY();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    /* JADX INFO: renamed from: getWebView, reason: collision with other method in class */
    public View mo229getWebView() {
        return getWebView();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    /* JADX INFO: renamed from: getWebViewClient, reason: from getter */
    public WebViewClient getF() {
        return this.f;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void goBack() {
        getWebView().goBack();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void goBackOrForward(int steps) {
        getWebView().goBackOrForward(steps);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void goForward() {
        getWebView().goForward();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public com.finogeeks.lib.applet.webview.a hitTestResult() {
        com.tencent.smtt.sdk.WebView.HitTestResult hitTestResult = getWebView().getHitTestResult();
        Intrinsics.checkExpressionValueIsNotNull(hitTestResult, "hitTestResult");
        return new com.finogeeks.lib.applet.webview.a(hitTestResult.getType(), hitTestResult.getExtra());
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void invokeZoomPicker() {
        getWebView().invokeZoomPicker();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    /* JADX INFO: renamed from: isDestroyed, reason: from getter */
    public boolean getB() {
        return this.b;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean isPrivateBrowsingEnabled() {
        return getWebView().isPrivateBrowsingEnabled();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean isTbsWebView() {
        return true;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean isUseX5Core() {
        return getWebView().getX5WebViewExtension() != null;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    /* JADX INFO: renamed from: isWebViewShouldBeTouched, reason: from getter */
    public boolean getG() {
        return this.g;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void loadData(String data, String mimeType, String encoding) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        getWebView().loadData(data, mimeType, encoding);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void loadDataWithBaseURL(String baseUrl, String data, String mimeType, String encoding, String historyUrl) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        getWebView().loadDataWithBaseURL(baseUrl, data, mimeType, encoding, historyUrl);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void loadUrl(String url, Map<String, String> extraHeaders) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(extraHeaders, "extraHeaders");
        getWebView().loadUrl(url, extraHeaders);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void onPause() {
        getWebView().onPause();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void onResume() {
        getWebView().onResume();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean overlayHorizontalScrollbar() {
        return getWebView().overlayHorizontalScrollbar();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean overlayVerticalScrollbar() {
        return getWebView().overlayVerticalScrollbar();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean pageDown(boolean bottom) {
        return getWebView().pageDown(bottom);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean pageUp(boolean top) {
        return getWebView().pageUp(top);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void pauseTimers() {
        getWebView().pauseTimers();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void postUrl(String url, byte[] postData) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(postData, "postData");
        getWebView().postUrl(url, postData);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void reload() {
        getWebView().reload();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void removeJavascriptInterface(String interfaceName) {
        Intrinsics.checkParameterIsNotNull(interfaceName, "interfaceName");
        getWebView().removeJavascriptInterface(interfaceName);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void requestFocusNodeHref(Message var1) {
        getWebView().requestFocusNodeHref(var1);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void requestImageRef(Message var1) {
        Intrinsics.checkParameterIsNotNull(var1, "var1");
        getWebView().requestImageRef(var1);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public WebBackForwardList restoreState(Bundle inState) {
        Intrinsics.checkParameterIsNotNull(inState, "inState");
        com.tencent.smtt.sdk.WebBackForwardList webBackForwardListRestoreState = getWebView().restoreState(inState);
        Intrinsics.checkExpressionValueIsNotNull(webBackForwardListRestoreState, "webView.restoreState(inState)");
        return com.finogeeks.lib.applet.webview.f.a(webBackForwardListRestoreState);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void resumeTimers() {
        getWebView().resumeTimers();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void savePassword(String var1, String var2, String var3) {
        Intrinsics.checkParameterIsNotNull(var1, "var1");
        Intrinsics.checkParameterIsNotNull(var2, "var2");
        Intrinsics.checkParameterIsNotNull(var3, "var3");
        getWebView().savePassword(var1, var2, var3);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public WebBackForwardList saveState(Bundle outState) {
        Intrinsics.checkParameterIsNotNull(outState, "outState");
        com.tencent.smtt.sdk.WebBackForwardList webBackForwardListSaveState = getWebView().saveState(outState);
        Intrinsics.checkExpressionValueIsNotNull(webBackForwardListSaveState, "webView.saveState(outState)");
        return com.finogeeks.lib.applet.webview.f.a(webBackForwardListSaveState);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void saveWebArchive(String filename) {
        Intrinsics.checkParameterIsNotNull(filename, "filename");
        getWebView().saveWebArchive(filename);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToPageJSBridge(String str, String str2, Integer num, android.webkit.ValueCallback<String> valueCallback) {
        IWebView.a.a(this, str, str2, num, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToServiceJSBridge(String str, String str2, Integer num, android.webkit.ValueCallback<String> valueCallback) {
        IWebView.a.b(this, str, str2, num, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.jsbridge.IJSBridgeEventSender
    public void sendToWebJSBridge(String str, String str2, Integer num, android.webkit.ValueCallback<String> valueCallback) {
        IWebView.a.c(this, str, str2, num, valueCallback);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setCertificate(SslCertificate sslCertificate) {
        getWebView().setCertificate(sslCertificate);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setDestroyed(boolean z) {
        this.b = z;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setDownloadListener(android.webkit.DownloadListener listener) {
        getWebView().setDownloadListener(new e(listener));
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setHorizontalScrollbarOverlay(boolean var1) {
        getWebView().setHorizontalScrollbarOverlay(var1);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setHttpAuthUsernamePassword(String var1, String var2, String var3, String var4) {
        getWebView().setHttpAuthUsernamePassword(var1, var2, var3, var4);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setInitialScale(int scaleInPercent) {
        getWebView().setInitialScale(scaleInPercent);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setMapTrackballToArrowKeys(boolean var1) {
        getWebView().setMapTrackballToArrowKeys(var1);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setNetworkAvailable(boolean networkUp) {
        getWebView().setNetworkAvailable(networkUp);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setOnScrollListener(IWebView.b bVar) {
        this.d = bVar;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setPictureListener(android.webkit.WebView.PictureListener listener) {
        getWebView().setPictureListener(new f(listener));
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setRendererPriorityPolicy(int var1, boolean var2) {
        getWebView().setRendererPriorityPolicy(var1, var2);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setScrollBarEnabled(boolean horizontalEnabled, boolean verticalEnabled) {
        View viewMo229getWebView = mo229getWebView();
        viewMo229getWebView.setHorizontalScrollBarEnabled(horizontalEnabled);
        viewMo229getWebView.setVerticalScrollBarEnabled(verticalEnabled);
        IX5WebViewExtension ix5WebViewExtension = getWebView().getX5WebViewExtension();
        if (getWebView().getX5WebViewExtension() == null) {
            FLog.d$default("TbsWebView", "setScrollBarEnabled ix5WebViewExtension is null", null, 4, null);
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(ix5WebViewExtension, "ix5WebViewExtension");
        ix5WebViewExtension.setHorizontalScrollBarEnabled(horizontalEnabled);
        ix5WebViewExtension.setVerticalScrollBarEnabled(verticalEnabled);
        ix5WebViewExtension.setHorizontalTrackDrawable((Drawable) null);
        ix5WebViewExtension.setVerticalTrackDrawable((Drawable) null);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setScrollBarStyle(int style) {
        getWebView().setScrollBarStyle(style);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setVerticalScrollbarOverlay(boolean var1) {
        getWebView().setVerticalScrollbarOverlay(var1);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.e = webChromeClient;
        getWebView().setWebChromeClient(webChromeClient == null ? null : new g(webChromeClient));
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (webViewClient == null) {
            getWebView().setWebViewClient((com.tencent.smtt.sdk.WebViewClient) null);
            this.f = webViewClient;
        } else {
            getWebView().setWebViewClient(new i(webViewClient));
            this.f = webViewClient;
        }
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void setWebViewShouldBeTouched(boolean z) {
        this.g = z;
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void stopLoading() {
        getWebView().stopLoading();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean zoomIn() {
        return getWebView().zoomIn();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public boolean zoomOut() {
        return getWebView().zoomOut();
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void addToInnerView(View view, ViewGroup.LayoutParams params) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(params, "params");
        View innerView = getInnerView();
        if (innerView == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ((ViewGroup) innerView).addView(view, params);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void loadUrl(String url) {
        Intrinsics.checkParameterIsNotNull(url, "url");
        getWebView().loadUrl(url);
    }

    @Override // com.finogeeks.lib.applet.webview.IWebView
    public void saveWebArchive(String basename, boolean autoname, android.webkit.ValueCallback<String> callback) {
        Intrinsics.checkParameterIsNotNull(basename, "basename");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        getWebView().saveWebArchive(basename, autoname, new d(callback));
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$g */
    /* JADX INFO: compiled from: TbsWebView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008d\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001e\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\tH\u0016J\u0012\u0010\f\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0010H\u0016J*\u0010\u0011\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J<\u0010\u0016\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0007H\u0016J\u001a\u0010\u001c\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0007H\u0016J.\u0010\u001f\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020 H\u0016J.\u0010!\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020 H\u0016J.\u0010\"\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0014\u001a\u00020 H\u0016J8\u0010#\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u000fH\u0016J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020'H\u0016J\u001a\u0010)\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020*H\u0016J\u001a\u0010+\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016J\u001a\u0010,\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016J\"\u0010-\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016J\u0012\u0010.\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\rH\u0016J\u0018\u0010/\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u000200H\u0016J \u0010/\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020*2\u0006\u0010\u0013\u001a\u000200H\u0016J0\u00101\u001a\u00020\u000f2\b\u0010\b\u001a\u0004\u0018\u00010\r2\u0014\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001020\n0\t2\u0006\u0010\u0013\u001a\u000203H\u0016J&\u00104\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002020\t2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0016¨\u00065"}, d2 = {"com/finogeeks/lib/applet/webview/TbsWebView$webChromeClient$1", "Lcom/tencent/smtt/sdk/WebChromeClient;", "getDefaultVideoPoster", "Landroid/graphics/Bitmap;", "getVideoLoadingProgressView", "Landroid/view/View;", "getVisitedHistory", "", "p0", "Lcom/tencent/smtt/sdk/ValueCallback;", "", "", "onCloseWindow", "Lcom/tencent/smtt/sdk/WebView;", "onConsoleMessage", "", "Lcom/tencent/smtt/export/external/interfaces/ConsoleMessage;", "onCreateWindow", "p1", "p2", "p3", "Landroid/os/Message;", "onExceededDatabaseQuota", "", "p4", "p5", "Lcom/tencent/smtt/sdk/WebStorage$QuotaUpdater;", "onGeolocationPermissionsHidePrompt", "onGeolocationPermissionsShowPrompt", "Lcom/tencent/smtt/export/external/interfaces/GeolocationPermissionsCallback;", "onHideCustomView", "onJsAlert", "Lcom/tencent/smtt/export/external/interfaces/JsResult;", "onJsBeforeUnload", "onJsConfirm", "onJsPrompt", "Lcom/tencent/smtt/export/external/interfaces/JsPromptResult;", "onJsTimeout", "onPermissionRequest", "Lcom/tencent/smtt/export/external/interfaces/PermissionRequest;", "onPermissionRequestCanceled", "onProgressChanged", "", "onReceivedIcon", "onReceivedTitle", "onReceivedTouchIconUrl", "onRequestFocus", "onShowCustomView", "Lcom/tencent/smtt/export/external/interfaces/IX5WebChromeClient$CustomViewCallback;", "onShowFileChooser", "Landroid/net/Uri;", "Lcom/tencent/smtt/sdk/WebChromeClient$FileChooserParams;", "openFileChooser", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class g extends com.tencent.smtt.sdk.WebChromeClient {
        final /* synthetic */ WebChromeClient b;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$g$a */
        /* JADX INFO: compiled from: TbsWebView.kt */
        static final class a<T> implements android.webkit.ValueCallback<String[]> {
            final /* synthetic */ ValueCallback a;

            a(ValueCallback valueCallback) {
                this.a = valueCallback;
            }

            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void onReceiveValue(String[] strArr) {
                this.a.onReceiveValue(strArr);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$g$b */
        /* JADX INFO: compiled from: TbsWebView.kt */
        static final class b implements WebStorage.QuotaUpdater {
            final /* synthetic */ com.tencent.smtt.sdk.WebStorage.QuotaUpdater a;

            b(com.tencent.smtt.sdk.WebStorage.QuotaUpdater quotaUpdater) {
                this.a = quotaUpdater;
            }

            @Override // android.webkit.WebStorage.QuotaUpdater
            public final void updateQuota(long j) {
                this.a.updateQuota(j);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$g$c */
        /* JADX INFO: compiled from: TbsWebView.kt */
        static final class c implements GeolocationPermissions.Callback {
            final /* synthetic */ GeolocationPermissionsCallback a;

            c(GeolocationPermissionsCallback geolocationPermissionsCallback) {
                this.a = geolocationPermissionsCallback;
            }

            @Override // android.webkit.GeolocationPermissions.Callback
            public final void invoke(String str, boolean z, boolean z2) {
                this.a.invoke(str, z, z2);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$g$d */
        /* JADX INFO: compiled from: TbsWebView.kt */
        public static final class d extends PermissionRequest {
            final /* synthetic */ com.tencent.smtt.export.external.interfaces.PermissionRequest a;

            d(com.tencent.smtt.export.external.interfaces.PermissionRequest permissionRequest) {
                this.a = permissionRequest;
            }

            @Override // android.webkit.PermissionRequest
            public void deny() {
                this.a.deny();
            }

            @Override // android.webkit.PermissionRequest
            public Uri getOrigin() {
                Uri origin = this.a.getOrigin();
                Intrinsics.checkExpressionValueIsNotNull(origin, "p0.origin");
                return origin;
            }

            @Override // android.webkit.PermissionRequest
            public String[] getResources() {
                String[] resources = this.a.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources, "p0.resources");
                return resources;
            }

            @Override // android.webkit.PermissionRequest
            public void grant(String[] strArr) {
                this.a.grant(strArr);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$g$e */
        /* JADX INFO: compiled from: TbsWebView.kt */
        public static final class e extends PermissionRequest {
            final /* synthetic */ com.tencent.smtt.export.external.interfaces.PermissionRequest a;

            e(com.tencent.smtt.export.external.interfaces.PermissionRequest permissionRequest) {
                this.a = permissionRequest;
            }

            @Override // android.webkit.PermissionRequest
            public void deny() {
                this.a.deny();
            }

            @Override // android.webkit.PermissionRequest
            public Uri getOrigin() {
                Uri origin = this.a.getOrigin();
                Intrinsics.checkExpressionValueIsNotNull(origin, "p0.origin");
                return origin;
            }

            @Override // android.webkit.PermissionRequest
            public String[] getResources() {
                String[] resources = this.a.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources, "p0.resources");
                return resources;
            }

            @Override // android.webkit.PermissionRequest
            public void grant(String[] strArr) {
                this.a.grant(strArr);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$g$f */
        /* JADX INFO: compiled from: TbsWebView.kt */
        static final class f implements android.webkit.WebChromeClient.CustomViewCallback {
            final /* synthetic */ IX5WebChromeClient.CustomViewCallback a;

            f(IX5WebChromeClient.CustomViewCallback customViewCallback) {
                this.a = customViewCallback;
            }

            @Override // android.webkit.WebChromeClient.CustomViewCallback
            public final void onCustomViewHidden() {
                this.a.onCustomViewHidden();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$g$g, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TbsWebView.kt */
        static final class C0213g implements android.webkit.WebChromeClient.CustomViewCallback {
            final /* synthetic */ IX5WebChromeClient.CustomViewCallback a;

            C0213g(IX5WebChromeClient.CustomViewCallback customViewCallback) {
                this.a = customViewCallback;
            }

            @Override // android.webkit.WebChromeClient.CustomViewCallback
            public final void onCustomViewHidden() {
                this.a.onCustomViewHidden();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$g$h */
        /* JADX INFO: compiled from: TbsWebView.kt */
        static final class h<T> implements android.webkit.ValueCallback<Uri[]> {
            final /* synthetic */ ValueCallback a;

            h(ValueCallback valueCallback) {
                this.a = valueCallback;
            }

            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void onReceiveValue(Uri[] uriArr) {
                this.a.onReceiveValue(uriArr);
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$g$i */
        /* JADX INFO: compiled from: TbsWebView.kt */
        public static final class i extends android.webkit.WebChromeClient.FileChooserParams {
            final /* synthetic */ com.tencent.smtt.sdk.WebChromeClient.FileChooserParams a;

            i(com.tencent.smtt.sdk.WebChromeClient.FileChooserParams fileChooserParams) {
                this.a = fileChooserParams;
            }

            @Override // android.webkit.WebChromeClient.FileChooserParams
            public Intent createIntent() {
                Intent intentCreateIntent = this.a.createIntent();
                Intrinsics.checkExpressionValueIsNotNull(intentCreateIntent, "p2.createIntent()");
                return intentCreateIntent;
            }

            @Override // android.webkit.WebChromeClient.FileChooserParams
            public String[] getAcceptTypes() {
                String[] acceptTypes = this.a.getAcceptTypes();
                Intrinsics.checkExpressionValueIsNotNull(acceptTypes, "p2.acceptTypes");
                return acceptTypes;
            }

            @Override // android.webkit.WebChromeClient.FileChooserParams
            public String getFilenameHint() {
                return this.a.getFilenameHint();
            }

            @Override // android.webkit.WebChromeClient.FileChooserParams
            public int getMode() {
                return this.a.getMode();
            }

            @Override // android.webkit.WebChromeClient.FileChooserParams
            public CharSequence getTitle() {
                return this.a.getTitle();
            }

            @Override // android.webkit.WebChromeClient.FileChooserParams
            public boolean isCaptureEnabled() {
                return this.a.isCaptureEnabled();
            }
        }

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.webview.c$g$j */
        /* JADX INFO: compiled from: TbsWebView.kt */
        static final class j<T> implements android.webkit.ValueCallback<Uri> {
            final /* synthetic */ ValueCallback a;

            j(ValueCallback valueCallback) {
                this.a = valueCallback;
            }

            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final void onReceiveValue(Uri uri) {
                this.a.onReceiveValue(uri);
            }
        }

        g(WebChromeClient webChromeClient) {
            this.b = webChromeClient;
        }

        public Bitmap getDefaultVideoPoster() {
            return this.b.getDefaultVideoPoster();
        }

        public View getVideoLoadingProgressView() {
            return this.b.getVideoLoadingProgressView();
        }

        public void getVisitedHistory(ValueCallback<String[]> p0) {
            Intrinsics.checkParameterIsNotNull(p0, "p0");
            this.b.getVisitedHistory(new a(p0));
        }

        public void onCloseWindow(com.tencent.smtt.sdk.WebView p0) {
            this.b.onCloseWindow(TbsWebView.this);
        }

        public boolean onConsoleMessage(ConsoleMessage p0) {
            android.webkit.ConsoleMessage.MessageLevel messageLevel;
            Intrinsics.checkParameterIsNotNull(p0, "p0");
            WebChromeClient webChromeClient = this.b;
            String strMessage = p0.message();
            String strSourceId = p0.sourceId();
            int iLineNumber = p0.lineNumber();
            ConsoleMessage.MessageLevel messageLevel2 = p0.messageLevel();
            if (messageLevel2 != null) {
                int i2 = com.finogeeks.lib.applet.webview.d.a[messageLevel2.ordinal()];
                if (i2 == 1) {
                    messageLevel = android.webkit.ConsoleMessage.MessageLevel.WARNING;
                } else if (i2 == 2) {
                    messageLevel = android.webkit.ConsoleMessage.MessageLevel.TIP;
                } else if (i2 == 3) {
                    messageLevel = android.webkit.ConsoleMessage.MessageLevel.LOG;
                } else if (i2 == 4) {
                    messageLevel = android.webkit.ConsoleMessage.MessageLevel.DEBUG;
                } else if (i2 == 5) {
                    messageLevel = android.webkit.ConsoleMessage.MessageLevel.ERROR;
                }
                return webChromeClient.onConsoleMessage(new android.webkit.ConsoleMessage(strMessage, strSourceId, iLineNumber, messageLevel));
            }
            throw new NoWhenBranchMatchedException();
        }

        public boolean onCreateWindow(com.tencent.smtt.sdk.WebView p0, boolean p1, boolean p2, Message p3) {
            Intrinsics.checkParameterIsNotNull(p3, "p3");
            return this.b.onCreateWindow(TbsWebView.this, p1, p2, p3);
        }

        public void onExceededDatabaseQuota(String p0, String p1, long p2, long p3, long p4, com.tencent.smtt.sdk.WebStorage.QuotaUpdater p5) {
            Intrinsics.checkParameterIsNotNull(p5, "p5");
            this.b.onExceededDatabaseQuota(p0, p1, p2, p3, p4, new b(p5));
        }

        public void onGeolocationPermissionsHidePrompt() {
            this.b.onGeolocationPermissionsHidePrompt();
        }

        public void onGeolocationPermissionsShowPrompt(String p0, GeolocationPermissionsCallback p1) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            this.b.onGeolocationPermissionsShowPrompt(p0, new c(p1));
        }

        public void onHideCustomView() {
            this.b.onHideCustomView();
        }

        public boolean onJsAlert(com.tencent.smtt.sdk.WebView p0, String p1, String p2, com.tencent.smtt.export.external.interfaces.JsResult p3) {
            Intrinsics.checkParameterIsNotNull(p3, "p3");
            return this.b.onJsAlert(TbsWebView.this, p1, p2, com.finogeeks.lib.applet.webview.f.a(p3));
        }

        public boolean onJsBeforeUnload(com.tencent.smtt.sdk.WebView p0, String p1, String p2, com.tencent.smtt.export.external.interfaces.JsResult p3) {
            Intrinsics.checkParameterIsNotNull(p3, "p3");
            return this.b.onJsBeforeUnload(TbsWebView.this, p1, p2, com.finogeeks.lib.applet.webview.f.a(p3));
        }

        public boolean onJsConfirm(com.tencent.smtt.sdk.WebView p0, String p1, String p2, com.tencent.smtt.export.external.interfaces.JsResult p3) {
            Intrinsics.checkParameterIsNotNull(p3, "p3");
            return this.b.onJsConfirm(TbsWebView.this, p1, p2, com.finogeeks.lib.applet.webview.f.a(p3));
        }

        public boolean onJsPrompt(com.tencent.smtt.sdk.WebView p0, String p1, String p2, String p3, com.tencent.smtt.export.external.interfaces.JsPromptResult p4) {
            Intrinsics.checkParameterIsNotNull(p4, "p4");
            return this.b.onJsPrompt(TbsWebView.this, p1, p2, p3, com.finogeeks.lib.applet.webview.f.a(p4));
        }

        public boolean onJsTimeout() {
            return this.b.onJsTimeout();
        }

        public void onPermissionRequest(com.tencent.smtt.export.external.interfaces.PermissionRequest p0) {
            Intrinsics.checkParameterIsNotNull(p0, "p0");
            this.b.onPermissionRequest(new d(p0));
        }

        public void onPermissionRequestCanceled(com.tencent.smtt.export.external.interfaces.PermissionRequest p0) {
            Intrinsics.checkParameterIsNotNull(p0, "p0");
            this.b.onPermissionRequestCanceled(new e(p0));
        }

        public void onProgressChanged(com.tencent.smtt.sdk.WebView p0, int p1) {
            this.b.onProgressChanged(TbsWebView.this, p1);
        }

        public void onReceivedIcon(com.tencent.smtt.sdk.WebView p0, Bitmap p1) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            this.b.onReceivedIcon(TbsWebView.this, p1);
        }

        public void onReceivedTitle(com.tencent.smtt.sdk.WebView p0, String p1) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            this.b.onReceivedTitle(TbsWebView.this, p1);
        }

        public void onReceivedTouchIconUrl(com.tencent.smtt.sdk.WebView p0, String p1, boolean p2) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            this.b.onReceivedTouchIconUrl(TbsWebView.this, p1, p2);
        }

        public void onRequestFocus(com.tencent.smtt.sdk.WebView p0) {
            this.b.onRequestFocus(TbsWebView.this);
        }

        public void onShowCustomView(View p0, IX5WebChromeClient.CustomViewCallback p1) {
            Intrinsics.checkParameterIsNotNull(p0, "p0");
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            this.b.onShowCustomView(p0, new f(p1));
        }

        public boolean onShowFileChooser(com.tencent.smtt.sdk.WebView p0, ValueCallback<Uri[]> p1, com.tencent.smtt.sdk.WebChromeClient.FileChooserParams p2) {
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            Intrinsics.checkParameterIsNotNull(p2, "p2");
            return this.b.onShowFileChooser(TbsWebView.this, new h(p1), new i(p2));
        }

        public void openFileChooser(ValueCallback<Uri> p0, String p1, String p2) {
            Intrinsics.checkParameterIsNotNull(p0, "p0");
            Intrinsics.checkParameterIsNotNull(p1, "p1");
            Intrinsics.checkParameterIsNotNull(p2, "p2");
            this.b.openFileChooser(new j(p0), p1, p2);
        }

        public void onShowCustomView(View p0, int p1, IX5WebChromeClient.CustomViewCallback p2) {
            Intrinsics.checkParameterIsNotNull(p0, "p0");
            Intrinsics.checkParameterIsNotNull(p2, "p2");
            this.b.onShowCustomView(p0, p1, new C0213g(p2));
        }
    }
}

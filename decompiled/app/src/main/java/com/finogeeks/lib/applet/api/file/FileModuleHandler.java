package com.finogeeks.lib.applet.api.file;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.appletdir.AbsAppletDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletStoreDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletTempDirProvider;
import com.finogeeks.lib.applet.appletdir.AppletUsrDirProvider;
import com.finogeeks.lib.applet.config.AppConfig;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.service.IJSEngine;
import com.finogeeks.lib.applet.service.j2v8.J2V8Engine;
import com.finogeeks.lib.applet.utils.FinFileResourceUtil;
import com.finogeeks.lib.applet.utils.d1;
import com.finogeeks.lib.applet.utils.l1;
import com.finogeeks.lib.applet.utils.r;
import com.finogeeks.lib.applet.utils.s;
import com.finogeeks.lib.applet.utils.u0;
import com.finogeeks.lib.applet.utils.x0;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.network.embedded.a2;
import com.huawei.hms.network.embedded.c0;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.w9;
import com.umeng.analytics.pro.bt;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FileModuleHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002¨\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJA\u0010%\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J%\u0010'\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b'\u0010\u0010J\u001f\u0010+\u001a\u00020\u00012\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J%\u00101\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b1\u0010\u0010J\u001d\u00102\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b2\u0010\u0012J+\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b4\u00105J+\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b6\u00105J+\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b7\u00105J+\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b8\u00105J+\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u00105J+\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b:\u00105J5\u0010<\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b0;2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b<\u0010=J+\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b>\u00105J+\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b?\u00105J3\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u0016H\u0002¢\u0006\u0004\bB\u0010CJ+\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bD\u00105J+\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bE\u00105J+\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bF\u00105J+\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n032\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bG\u00105J\u001d\u0010H\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bH\u0010IJ\u0019\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\bK\u0010LJ%\u0010M\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bM\u0010\u0010J\u0017\u0010O\u001a\u00020\b2\u0006\u0010N\u001a\u00020\bH\u0002¢\u0006\u0004\bO\u0010PJ\u001d\u0010Q\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bQ\u0010IJ\u0015\u0010R\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020-2\u0006\u0010N\u001a\u00020\bH\u0002¢\u0006\u0004\bT\u0010UJ%\u0010Y\u001a\u00020\u000e2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020W0V2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bY\u0010ZJ%\u0010[\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b[\u0010\u0010J\u001d\u0010\\\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\\\u0010\u0012J/\u0010a\u001a\u00020\u000e2\u0006\u0010]\u001a\u00020\"2\u0006\u0010^\u001a\u00020\"2\b\u0010`\u001a\u0004\u0018\u00010_2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\ba\u0010bJ\u001d\u0010c\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bc\u0010IJ%\u0010d\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bd\u0010\u0010J\u001d\u0010e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\be\u0010\u0012J%\u0010f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bf\u0010\u0010J\u001d\u0010g\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bg\u0010\u0012JO\u0010o\u001a\u00020\b2\u0006\u0010h\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u001e\u0010j\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0;0i2\u0006\u0010l\u001a\u00020k2\u0006\u0010n\u001a\u00020mH\u0002¢\u0006\u0004\bo\u0010pJC\u0010s\u001a\u00020\u000e2\u0006\u0010h\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010q2\u0006\u0010l\u001a\u00020k2\u0006\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\bs\u0010tJ%\u0010u\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bu\u0010\u0010J%\u0010v\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bv\u0010\u0010J%\u0010w\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bw\u0010\u0010J\u001d\u0010x\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bx\u0010\u0012J%\u0010y\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\by\u0010\u0010J\u001d\u0010z\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bz\u0010\u0012J%\u0010{\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b{\u0010\u0010J\u001d\u0010|\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b|\u0010\u0012J%\u0010}\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b}\u0010\u0010J%\u0010~\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b~\u0010\u0010J\u001d\u0010\u007f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u007f\u0010\u0012J'\u0010\u0080\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0005\b\u0080\u0001\u0010\u0010J%\u0010\u0082\u0001\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J'\u0010\u0084\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0005\b\u0084\u0001\u0010\u0010J\u001f\u0010\u0085\u0001\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0005\b\u0085\u0001\u0010\u0012R!\u0010\u008b\u0001\u001a\u00030\u0086\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0019\u0010\u008c\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010\u008e\u0001R\"\u0010\u0091\u0001\u001a\r \u0090\u0001*\u0005\u0018\u00010\u008f\u00010\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0093\u0001R!\u0010\u0098\u0001\u001a\u00030\u0094\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0088\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R'\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\b0\u0099\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u0088\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R!\u0010¢\u0001\u001a\u00030\u009e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0088\u0001\u001a\u0006\b \u0001\u0010¡\u0001R!\u0010§\u0001\u001a\u00030£\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u0088\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001¨\u0006©\u0001"}, d2 = {"Lcom/finogeeks/lib/applet/api/file/FileModuleHandler;", "", "Landroid/content/Context;", com.umeng.analytics.pro.f.X, "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Landroid/content/Context;Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", bt.Q, "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "accessSync", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "appendFile", "appendFileSync", "path", "", "checkIsStoreScheme", "(Ljava/lang/String;)Z", "checkIsTempScheme", "checkIsUserScheme", "checkStoreDir", "()Ljava/lang/String;", "checkUserDir", "resultEntry", "Ljava/util/zip/ZipEntry;", "zipEntry", "relativePath", "", "position", "length", "checkZipEntry", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/util/zip/ZipEntry;Ljava/lang/String;II)Z", "chooseFile", "", "byteArray", w9.n, "convertStringToOtherFormat", "([BLjava/lang/String;)Ljava/lang/Object;", "Ljava/io/File;", "file", "convertToFinFile", "(Ljava/io/File;)Ljava/lang/String;", "copyFile", "copyFileSync", "Lkotlin/Pair;", "deReadZipEntryForJ2V8", "(Ljava/lang/String;Lorg/json/JSONObject;)Lkotlin/Pair;", "doAccess", "doAppendFile", "doCopyFile", "doMkdir", "doReadDir", "Lkotlin/Triple;", "doReadFile", "(Ljava/lang/String;Lorg/json/JSONObject;)Lkotlin/Triple;", "doReadZipEntry", "doRename", "dirPath", "recursive", "doRmFile", "(Ljava/lang/String;Ljava/lang/String;Z)Lkotlin/Pair;", "doSaveFile", "doUnlink", "doUnzip", "doWriteFile", "fileToBase64", "(Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Ljava/nio/charset/Charset;", "getCharset", "(Ljava/lang/String;)Ljava/nio/charset/Charset;", "getFileInfo", ImageEditeActivity.EXTRA_FILE_PATH, "getLocalFilePath", "(Ljava/lang/String;)Ljava/lang/String;", "getSavedFileInfo", "getSavedFileList", "(Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "guessFile", "(Ljava/lang/String;)Ljava/io/File;", "", "Lcom/finogeeks/lib/applet/modules/media/MediaDataItem;", "mediaDataItems", "handleChooseFileResult", "(Ljava/util/List;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "mkdir", "mkdirSync", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "openDocument", "readDir", "readDirSync", "readFile", "readFileSync", "resultEntries", "", "tripleList", "Ljava/util/zip/ZipFile;", "zipFile", "Lorg/json/JSONArray;", "entries", "readPartFileIntoMap", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/util/List;Ljava/util/zip/ZipFile;Lorg/json/JSONArray;)Ljava/lang/String;", "", "map", "readWholeFileIntoMap", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/util/Map;Ljava/util/zip/ZipFile;Ljava/lang/String;)V", "readZipEntry", "removeSavedFile", "rename", "renameSync", "rmdir", "rmdirSync", "saveFile", "saveFileSync", "saveFileToDisk", "unlink", "unlinkSync", "unzip", "mimeType", "viewFile", "(Ljava/io/File;Ljava/lang/String;)V", "writeFile", "writeFileSync", "Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig$delegate", "Lkotlin/Lazy;", "getAppConfig", "()Lcom/finogeeks/lib/applet/config/AppConfig;", "appConfig", "chooseCount", "I", "Landroid/content/Context;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "executorService", "Ljava/util/concurrent/ExecutorService;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;", "storeDirProvider$delegate", "getStoreDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;", "storeDirProvider", "", "supportExtensions$delegate", "getSupportExtensions", "()Ljava/util/Set;", "supportExtensions", "Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider$delegate", "getTempDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;", "tempDirProvider", "Lcom/finogeeks/lib/applet/appletdir/AppletUsrDirProvider;", "usrDirProvider$delegate", "getUsrDirProvider", "()Lcom/finogeeks/lib/applet/appletdir/AppletUsrDirProvider;", "usrDirProvider", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FileModuleHandler {
    static final /* synthetic */ KProperty[] j = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FileModuleHandler.class), "supportExtensions", "getSupportExtensions()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FileModuleHandler.class), "appConfig", "getAppConfig()Lcom/finogeeks/lib/applet/config/AppConfig;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FileModuleHandler.class), "usrDirProvider", "getUsrDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletUsrDirProvider;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FileModuleHandler.class), "tempDirProvider", "getTempDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletTempDirProvider;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FileModuleHandler.class), "storeDirProvider", "getStoreDirProvider()Lcom/finogeeks/lib/applet/appletdir/AppletStoreDirProvider;"))};
    private final ExecutorService a;
    private int b;
    private final Lazy c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;
    private final Lazy g;
    private final Context h;
    private final Host i;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$a */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$b */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class b extends Lambda implements Function0<AppConfig> {
        b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppConfig invoke() {
            return FileModuleHandler.this.i.getAppConfig();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$c */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class c implements com.finogeeks.lib.applet.widget.e.f {
        final /* synthetic */ Intent b;
        final /* synthetic */ ICallback c;
        final /* synthetic */ String d;

        c(Intent intent, ICallback iCallback, String str) {
            this.b = intent;
            this.c = iCallback;
            this.d = str;
        }

        @Override // com.finogeeks.lib.applet.widget.e.f
        public final void a(String str, boolean z) {
            try {
                ((Activity) FileModuleHandler.this.h).startActivityForResult(this.b, 1);
            } catch (Exception e) {
                e.printStackTrace();
                this.c.onFail(CallbackHandlerKt.apiFail(this.d));
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$d */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class d extends Lambda implements Function1<String, String> {
        public static final d b = new d();

        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String str) {
            FLog.d$default("FileModuleHandler", "doReadFile empty encoding", null, 4, null);
            return "binary";
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$e */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class e extends Lambda implements Function1<u0, JSONObject> {
        final /* synthetic */ File b;
        final /* synthetic */ Ref.ObjectRef c;
        final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(File file, Ref.ObjectRef objectRef, String str) {
            super(1);
            this.b = file;
            this.c = objectRef;
            this.d = str;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JSONObject invoke(u0 it) throws Throwable {
            String strC;
            Intrinsics.checkParameterIsNotNull(it, "it");
            long jA = r.a(this.b);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("size", jA);
            String str = (String) this.c.element;
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -903629273) {
                    if (iHashCode == 3528965 && str.equals("sha1")) {
                        strC = s.f(this.d);
                    } else {
                        strC = s.c(this.b);
                    }
                } else if (str.equals("sha256")) {
                    strC = s.d(this.b);
                } else {
                    strC = s.c(this.b);
                }
            } else {
                strC = s.c(this.b);
            }
            return jSONObject.put("digest", strC);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$f */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class f extends Lambda implements Function1<JSONObject, Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(ICallback iCallback) {
            super(1);
            this.b = iCallback;
        }

        public final void a(JSONObject jSONObject) {
            this.b.onSuccess(jSONObject);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
            a(jSONObject);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$g */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class g extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(ICallback iCallback, String str) {
            super(1);
            this.b = iCallback;
            this.c = str;
        }

        public final void a(Throwable it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            this.b.onFail(CallbackHandlerKt.apiFail(this.c, it));
            FLog.e("FileModuleHandler", null, it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$h */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class h extends Lambda implements Function1<Context, Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(ICallback iCallback) {
            super(1);
            this.b = iCallback;
        }

        public final void a(Context receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            this.b.onFail();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Context context) {
            a(context);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$i */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class i extends Lambda implements Function1<Context, Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ JSONObject c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(ICallback iCallback, JSONObject jSONObject) {
            super(1);
            this.b = iCallback;
            this.c = jSONObject;
        }

        public final void a(Context receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            this.b.onSuccess(this.c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Context context) {
            a(context);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$j */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class j extends Lambda implements Function1<Context, Unit> {
        final /* synthetic */ ICallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(ICallback iCallback) {
            super(1);
            this.b = iCallback;
        }

        public final void a(Context receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            this.b.onFail();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Context context) {
            a(context);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$k */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class k implements Runnable {
        final /* synthetic */ Ref.ObjectRef c;
        final /* synthetic */ ICallback d;

        k(Ref.ObjectRef objectRef, ICallback iCallback) {
            this.c = objectRef;
            this.d = iCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List items;
            FileModuleHandler fileModuleHandler = FileModuleHandler.this;
            if (fileModuleHandler.b > 0) {
                List items2 = (List) this.c.element;
                Intrinsics.checkExpressionValueIsNotNull(items2, "items");
                items = CollectionsKt.take(items2, FileModuleHandler.this.b);
            } else {
                items = (List) this.c.element;
                Intrinsics.checkExpressionValueIsNotNull(items, "items");
            }
            fileModuleHandler.a((List<? extends com.finogeeks.lib.applet.modules.media.b>) items, this.d);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$l */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class l extends Lambda implements Function2<u0, JSONObject, Triple<? extends Boolean, ? extends String, ? extends String>> {
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str) {
            super(2);
            this.c = str;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Triple<Boolean, String, String> invoke(u0 u0Var, JSONObject input) {
            Intrinsics.checkParameterIsNotNull(u0Var, "<anonymous parameter 0>");
            Intrinsics.checkParameterIsNotNull(input, "input");
            return FileModuleHandler.this.r(this.c, input);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$m */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class m extends Lambda implements Function1<Triple<? extends Boolean, ? extends String, ? extends String>, Unit> {
        final /* synthetic */ ICallback b;
        final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(ICallback iCallback, String str) {
            super(1);
            this.b = iCallback;
            this.c = str;
        }

        public final void a(Triple<Boolean, String, String> it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            if (!it.getFirst().booleanValue()) {
                this.b.onFail(CallbackHandlerKt.apiFail(this.c, u.g(it.getSecond())));
                return;
            }
            try {
                ICallback iCallback = this.b;
                JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(this.c);
                String third = it.getThird();
                if (third != null) {
                    jSONObjectApiOk.put(ImagesContract.URL, third);
                } else {
                    jSONObjectApiOk.put("data", it.getSecond());
                }
                iCallback.onSuccess(jSONObjectApiOk);
            } catch (Throwable th) {
                th.printStackTrace();
                this.b.onFail(CallbackHandlerKt.apiFail(this.c, th.getClass().getName() + g4.k + th.getLocalizedMessage() + g4.l));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Triple<? extends Boolean, ? extends String, ? extends String> triple) {
            a(triple);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$n */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class n extends Lambda implements Function0<AppletStoreDirProvider> {
        n() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletStoreDirProvider invoke() {
            return AppletStoreDirProvider.INSTANCE.createByAppConfig(FileModuleHandler.this.h, FileModuleHandler.this.c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$o */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class o extends Lambda implements Function0<Set<? extends String>> {
        public static final o b = new o();

        o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            return SetsKt.setOf((Object[]) new String[]{"doc", "docx", "xls", "xlsx", "ppt", "pptx", "pdf"});
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$p */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class p extends Lambda implements Function0<AppletTempDirProvider> {
        p() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletTempDirProvider invoke() {
            return AppletTempDirProvider.INSTANCE.createByAppConfig(FileModuleHandler.this.h, FileModuleHandler.this.c());
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.c$q */
    /* JADX INFO: compiled from: FileModuleHandler.kt */
    static final class q extends Lambda implements Function0<AppletUsrDirProvider> {
        q() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final AppletUsrDirProvider invoke() {
            return AppletUsrDirProvider.INSTANCE.createByAppConfig(FileModuleHandler.this.h, FileModuleHandler.this.c());
        }
    }

    static {
        new a(null);
    }

    public FileModuleHandler(Context context, Host host) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.h = context;
        this.i = host;
        this.a = Executors.newSingleThreadExecutor();
        this.c = LazyKt.lazy(o.b);
        this.d = LazyKt.lazy(new b());
        this.e = LazyKt.lazy(new q());
        this.f = LazyKt.lazy(new p());
        this.g = LazyKt.lazy(new n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppConfig c() {
        Lazy lazy = this.d;
        KProperty kProperty = j[1];
        return (AppConfig) lazy.getValue();
    }

    private final AppletStoreDirProvider d() {
        Lazy lazy = this.g;
        KProperty kProperty = j[4];
        return (AppletStoreDirProvider) lazy.getValue();
    }

    private final String e(String str) {
        String localFileAbsolutePath = c().getLocalFileAbsolutePath(this.h, str);
        Intrinsics.checkExpressionValueIsNotNull(localFileAbsolutePath, "appConfig.getLocalFileAb…tePath(context, filePath)");
        return localFileAbsolutePath;
    }

    private final Set<String> e() {
        Lazy lazy = this.c;
        KProperty kProperty = j[0];
        return (Set) lazy.getValue();
    }

    private final AppletTempDirProvider f() {
        Lazy lazy = this.f;
        KProperty kProperty = j[3];
        return (AppletTempDirProvider) lazy.getValue();
    }

    private final AppletUsrDirProvider g() {
        Lazy lazy = this.e;
        KProperty kProperty = j[2];
        return (AppletUsrDirProvider) lazy.getValue();
    }

    private final Pair<Boolean, JSONObject> o(String str, JSONObject jSONObject) {
        String message;
        String srcPath = jSONObject.optString("srcPath");
        String destPath = jSONObject.optString("destPath");
        Intrinsics.checkExpressionValueIsNotNull(srcPath, "srcPath");
        if (!c(srcPath) && !b(srcPath) && !a(srcPath)) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, copyFile " + srcPath + " -> " + destPath));
        }
        Intrinsics.checkExpressionValueIsNotNull(destPath, "destPath");
        if (!c(destPath)) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, copyFile " + srcPath + " -> " + destPath));
        }
        if (Intrinsics.areEqual(srcPath, destPath)) {
            return TuplesKt.to(true, CallbackHandlerKt.apiOk(str));
        }
        String strE = e(srcPath);
        if (strE.length() == 0) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, copyFile " + srcPath + " -> " + destPath));
        }
        File file = new File(strE);
        String strE2 = e(destPath);
        if (strE2.length() == 0) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, copyFile " + srcPath + " -> " + destPath));
        }
        File file2 = new File(strE2);
        if (!file.exists()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory, copyFile " + srcPath + " -> " + destPath));
        }
        if (file.isDirectory()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "illegal operation on a directory, open " + srcPath));
        }
        File parentFile = file2.getParentFile();
        if (parentFile == null || !parentFile.exists() || !parentFile.isDirectory()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory, copyFile " + srcPath + " -> " + destPath));
        }
        if (file2.exists()) {
            s.b(file2.getAbsolutePath());
        }
        try {
            FilesKt.copyTo$default(file, file2, false, 0, 6, null);
            return new Pair<>(true, CallbackHandlerKt.apiOk(str));
        } catch (Exception e2) {
            e2.printStackTrace();
            if ((e2 instanceof IOException) && (message = e2.getMessage()) != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "No space left on device", false, 2, (Object) null)) {
                return new Pair<>(false, CallbackHandlerKt.apiFail(str, "the maximum size of the file storage limit is exceeded"));
            }
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = "Unknown error";
            }
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, message2));
        }
    }

    private final Pair<Boolean, JSONObject> p(String str, JSONObject jSONObject) {
        Pair<Boolean, JSONObject> pair;
        String dirPath = jSONObject.optString("dirPath");
        String recursiveStr = jSONObject.optString("recursive", "");
        boolean z = false;
        if (!Intrinsics.areEqual(recursiveStr, "false") && !Intrinsics.areEqual(recursiveStr, "null")) {
            Intrinsics.checkExpressionValueIsNotNull(recursiveStr, "recursiveStr");
            if (recursiveStr.length() != 0) {
                z = true;
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(dirPath, "dirPath");
        if (!c(dirPath)) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + dirPath));
        }
        String strE = e(dirPath);
        if (strE.length() == 0) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str));
        }
        File file = new File(strE);
        if (file.exists()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "file already exists " + dirPath));
        }
        try {
            if (z) {
                pair = file.mkdirs() ? new Pair<>(true, CallbackHandlerKt.apiOk(str)) : new Pair<>(false, CallbackHandlerKt.apiFail(str));
            } else {
                File parentFile = file.getParentFile();
                if (parentFile == null || !parentFile.exists()) {
                    pair = new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory " + dirPath));
                } else {
                    pair = file.mkdir() ? new Pair<>(true, CallbackHandlerKt.apiOk(str)) : new Pair<>(false, CallbackHandlerKt.apiFail(str));
                }
            }
            return pair;
        } catch (Exception e2) {
            e2.printStackTrace();
            return new Pair<>(false, CallbackHandlerKt.apiFail(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:83:0x01f4 A[Catch: all -> 0x021a, TryCatch #2 {all -> 0x021a, blocks: (B:81:0x01ee, B:83:0x01f4, B:84:0x01f9, B:87:0x0203, B:88:0x0219), top: B:109:0x01ee }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0203 A[Catch: all -> 0x021a, TRY_ENTER, TryCatch #2 {all -> 0x021a, blocks: (B:81:0x01ee, B:83:0x01f4, B:84:0x01f9, B:87:0x0203, B:88:0x0219), top: B:109:0x01ee }] */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x0203, please report this as an issue */
    public final Triple<Boolean, String, String> r(String str, JSONObject jSONObject) throws JSONException, IOException {
        FileInputStream fileInputStream;
        String strEncodeToString;
        String str2;
        Charset charsetD;
        String filePath = jSONObject.getString(ImageEditeActivity.EXTRA_FILE_PATH);
        FLog.d$default("FileModuleHandler", "doReadFile filePath=" + filePath, null, 4, null);
        if (u.f(filePath)) {
            return new Triple<>(false, "permission denied, open " + filePath, null);
        }
        Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
        File localFile = (StringsKt.startsWith$default(filePath, FinFileResourceUtil.SCHEME, false, 2, (Object) null) || com.finogeeks.lib.applet.m.a.a.a(this.i.getAppId())) ? c().getLocalFile(this.h, filePath) : c().getMiniAppSourcePendingFile(this.h, filePath);
        StringBuilder sb = new StringBuilder("doReadFile guessLocalFile=");
        sb.append(localFile != null ? localFile.getAbsolutePath() : null);
        FLog.d$default("FileModuleHandler", sb.toString(), null, 4, null);
        if (localFile == null || !localFile.exists()) {
            return new Triple<>(false, "no such file or directory, open " + filePath, null);
        }
        int length = (int) localFile.length();
        FLog.d$default("FileModuleHandler", "doReadFile fileSize=" + length, null, 4, null);
        double dOptDouble = jSONObject.optDouble("position", 0.0d);
        double d2 = (double) 0;
        if (dOptDouble < d2) {
            return new Triple<>(false, "the value of \"position\" is out of range", null);
        }
        double d3 = length;
        if (dOptDouble >= d3) {
            return new Triple<>(false, "the value of \"position\" is out of range", null);
        }
        double d4 = 1;
        if (dOptDouble % d4 != 0.0d) {
            return new Triple<>(false, "the value of \"position\" is out of range", null);
        }
        double dOptDouble2 = jSONObject.optDouble("length", d3);
        if (dOptDouble2 <= d2) {
            return new Triple<>(false, "the value of \"length\" is out of range", null);
        }
        if (dOptDouble + dOptDouble2 > d3) {
            return new Triple<>(false, "the value of \"length\" is out of range", null);
        }
        if (dOptDouble2 % d4 != 0.0d) {
            return new Triple<>(false, "the value of \"length\" is out of range", null);
        }
        int i2 = (int) dOptDouble2;
        if (i2 > (Intrinsics.areEqual(str, "readFile") ? 104857600 : 31457280)) {
            return new Triple<>(false, "convert native buffer parameter fail. native buffer exceed size limit", null);
        }
        String strOptString = jSONObject.optString("originalEncoding");
        String strA = u.a(jSONObject.optString(w9.n), d.b);
        if (Intrinsics.areEqual(strOptString, "binary")) {
            return new Triple<>(true, null, FinFileResourceUtil.createTempUrl(localFile, TuplesKt.to("path", localFile.getAbsolutePath()), TuplesKt.to("position", String.valueOf((int) dOptDouble)), TuplesKt.to("length", String.valueOf(i2)), TuplesKt.to("event", str)));
        }
        try {
            fileInputStream = new FileInputStream(localFile);
            try {
                byte[] bArr = new byte[i2];
                if (dOptDouble > d2) {
                    fileInputStream.skip((long) dOptDouble);
                }
                fileInputStream.read(bArr);
                int iHashCode = strA.hashCode();
                if (iHashCode != -1396204209) {
                    if (iHashCode != -1388966911) {
                        if (iHashCode == 103195 && strA.equals("hex")) {
                            strEncodeToString = com.finogeeks.lib.applet.rest.c.a(bArr);
                            str2 = strEncodeToString;
                        }
                    } else if (strA.equals("binary")) {
                        str2 = new String(bArr, Charsets.UTF_8);
                    }
                    try {
                        charsetD = d(strA);
                        if (charsetD != null) {
                            throw new IllegalCharsetNameException("Unknown charset for encoding(" + strA + g4.l);
                        }
                        str2 = new String(bArr, charsetD);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            th.printStackTrace();
                            return new Triple<>(false, th.getClass().getName() + g4.k + th.getLocalizedMessage() + g4.l, null);
                        } finally {
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                        }
                    }
                } else if (strA.equals("base64")) {
                    strEncodeToString = Base64.encodeToString(bArr, 2);
                    str2 = strEncodeToString;
                } else {
                    charsetD = d(strA);
                    if (charsetD != null) {
                        throw new IllegalCharsetNameException("Unknown charset for encoding(" + strA + g4.l);
                    }
                    str2 = new String(bArr, charsetD);
                }
                Triple<Boolean, String, String> triple = new Triple<>(true, str2, null);
                fileInputStream.close();
                return triple;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    private final Pair<Boolean, JSONObject> s(String str, JSONObject jSONObject) throws JSONException {
        Object obj;
        int i2;
        String str2;
        String str3;
        ZipFile zipFile;
        String str4;
        JSONObject jSONObject2;
        String str5;
        String str6;
        String str7;
        String str8;
        Boolean bool;
        String str9;
        String filePath = jSONObject.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
        Boolean bool2 = false;
        if (!c(filePath) && !b(filePath) && !a(filePath)) {
            return new Pair<>(bool2, CallbackHandlerKt.apiFail(str, "permission denied, open " + filePath));
        }
        String strE = e(filePath);
        if (strE.length() == 0) {
            return TuplesKt.to(bool2, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + filePath));
        }
        try {
            ZipFile zipFile2 = new ZipFile(new File(strE));
            JSONObject jSONObject3 = new JSONObject();
            Object objOpt = jSONObject.opt("entries");
            boolean z = objOpt instanceof JSONArray;
            String str10 = ImagesContract.URL;
            String str11 = "&encoding=";
            String str12 = "&path=";
            String str13 = "&event=";
            String str14 = "?_type=finfile";
            String str15 = "../";
            String str16 = "binary";
            String str17 = "zipEntry.name";
            String str18 = w9.n;
            if (z) {
                JSONArray jSONArray = (JSONArray) objOpt;
                int length = jSONArray.length();
                JSONObject jSONObject4 = jSONObject3;
                int i3 = 0;
                while (i3 < length) {
                    JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
                    int i4 = length;
                    JSONObject jSONObject5 = jSONArray.getJSONObject(i3);
                    JSONArray jSONArray2 = jSONArray;
                    String relativePath = jSONObject5.optString("path");
                    int i5 = i3;
                    String strOptString = jSONObject5.optString(str18, str16);
                    String str19 = str14;
                    String str20 = str13;
                    int iOptInt = jSONObject5.optInt("position", 0);
                    int iOptInt2 = jSONObject5.optInt("length", -1);
                    try {
                        ZipEntry entry = zipFile2.getEntry(relativePath);
                        if (entry == null) {
                            i2 = i4;
                            str2 = str10;
                            str3 = str16;
                            zipFile = zipFile2;
                            str4 = str17;
                            jSONObject2 = jSONObject4;
                            str5 = str12;
                            str6 = str11;
                            str7 = str15;
                            str8 = str20;
                            bool = bool2;
                            str9 = str19;
                            jSONObject2.put(relativePath, CallbackHandlerKt.apiFail(str, "fail no such file"));
                        } else if (entry.getName() != null) {
                            String name = entry.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name, str17);
                            String str21 = str12;
                            String str22 = str11;
                            if (StringsKt.contains$default((CharSequence) name, (CharSequence) str15, false, 2, (Object) null) || entry.isDirectory()) {
                                i2 = i4;
                                str2 = str10;
                                str4 = str17;
                                jSONObject2 = jSONObject4;
                                str5 = str21;
                                zipFile = zipFile2;
                                str3 = str16;
                                str6 = str22;
                                str7 = str15;
                                str8 = str20;
                                bool = bool2;
                                str9 = str19;
                            } else {
                                if (iOptInt2 > ((int) entry.getSize())) {
                                    return TuplesKt.to(bool2, CallbackHandlerKt.apiFail(str, "readZipEntry:fail the value of \"length\" is out of range"));
                                }
                                Intrinsics.checkExpressionValueIsNotNull(relativePath, "relativePath");
                                i2 = i4;
                                bool = bool2;
                                str9 = str19;
                                str7 = str15;
                                str8 = str20;
                                str4 = str17;
                                str5 = str21;
                                zipFile = zipFile2;
                                str3 = str16;
                                str6 = str22;
                                String str23 = str10;
                                if (a(str, jSONObjectApiOk, entry, relativePath, iOptInt, iOptInt2)) {
                                    jSONObject2 = jSONObject4;
                                    jSONObjectApiOk.put(str18, strOptString);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(StringsKt.replace$default(filePath, FinFileResourceUtil.SCHEME, "https://", false, 4, (Object) null));
                                    sb.append(str9);
                                    sb.append(str8 + str);
                                    sb.append(str5 + relativePath);
                                    sb.append(str6 + strOptString);
                                    sb.append("&position=" + iOptInt);
                                    sb.append("&length=" + iOptInt2);
                                    str2 = str23;
                                    jSONObjectApiOk.put(str2, sb);
                                    jSONObject2.put(relativePath, jSONObjectApiOk);
                                } else {
                                    jSONObject2 = jSONObject4;
                                    jSONObject2.put(relativePath, jSONObjectApiOk);
                                    str2 = str23;
                                }
                            }
                        } else {
                            i2 = i4;
                            str2 = str10;
                            str3 = str16;
                            zipFile = zipFile2;
                            str4 = str17;
                            jSONObject2 = jSONObject4;
                            str5 = str12;
                            str6 = str11;
                            str7 = str15;
                            str8 = str20;
                            bool = bool2;
                            str9 = str19;
                        }
                    } catch (Exception e2) {
                        i2 = i4;
                        str2 = str10;
                        str3 = str16;
                        zipFile = zipFile2;
                        str4 = str17;
                        jSONObject2 = jSONObject4;
                        str5 = str12;
                        str6 = str11;
                        str7 = str15;
                        str8 = str20;
                        bool = bool2;
                        str9 = str19;
                        e2.printStackTrace();
                    }
                    jSONObject4 = jSONObject2;
                    str11 = str6;
                    str13 = str8;
                    str14 = str9;
                    str10 = str2;
                    str12 = str5;
                    jSONArray = jSONArray2;
                    bool2 = bool;
                    str15 = str7;
                    str17 = str4;
                    zipFile2 = zipFile;
                    str16 = str3;
                    length = i2;
                    str18 = str18;
                    i3 = i5 + 1;
                }
                obj = jSONObject4;
            } else {
                CharSequence charSequence = "../";
                JSONObject jSONObject6 = jSONObject3;
                String str24 = "zipEntry.name";
                String strOptString2 = jSONObject.optString(w9.n, "binary");
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                Intrinsics.checkExpressionValueIsNotNull(enumerationEntries, "zipFile.entries()");
                Iterator it = CollectionsKt.iterator(enumerationEntries);
                while (it.hasNext()) {
                    ZipEntry zipEntry = (ZipEntry) it.next();
                    Intrinsics.checkExpressionValueIsNotNull(zipEntry, "zipEntry");
                    if (zipEntry.getName() != null) {
                        String name2 = zipEntry.getName();
                        String str25 = str24;
                        Intrinsics.checkExpressionValueIsNotNull(name2, str25);
                        Iterator it2 = it;
                        CharSequence charSequence2 = charSequence;
                        if (!StringsKt.contains$default((CharSequence) name2, charSequence2, false, 2, (Object) null)) {
                            JSONObject jSONObjectApiOk2 = CallbackHandlerKt.apiOk(str);
                            if (!zipEntry.isDirectory()) {
                                String name3 = zipEntry.getName();
                                Intrinsics.checkExpressionValueIsNotNull(name3, str25);
                                jSONObject6 = jSONObject6;
                                str24 = str25;
                                if (a(str, jSONObjectApiOk2, zipEntry, name3, 0, -1)) {
                                    jSONObjectApiOk2.put(str18, strOptString2);
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(StringsKt.replace$default(filePath, FinFileResourceUtil.SCHEME, "https://", false, 4, (Object) null));
                                    sb2.append("?_type=finfile");
                                    sb2.append("&event=" + str);
                                    sb2.append("&path=" + zipEntry.getName());
                                    sb2.append("&encoding=" + strOptString2);
                                    sb2.append("&position=0");
                                    sb2.append("&length=-1");
                                    jSONObjectApiOk2.put(ImagesContract.URL, sb2);
                                    jSONObject6.put(zipEntry.getName(), jSONObjectApiOk2);
                                    str18 = str18;
                                } else {
                                    jSONObject6.put(zipEntry.getName(), jSONObjectApiOk2);
                                }
                                it = it2;
                                charSequence = charSequence2;
                            }
                        }
                        it = it2;
                        charSequence = charSequence2;
                        str24 = str25;
                    }
                }
                obj = jSONObject6;
            }
            JSONObject jSONObjectApiOk3 = CallbackHandlerKt.apiOk(str);
            jSONObjectApiOk3.put("entries", obj);
            return TuplesKt.to(true, jSONObjectApiOk3);
        } catch (Exception e3) {
            e3.printStackTrace();
            return TuplesKt.to(bool2, CallbackHandlerKt.apiFail(str, "Invalid or unsupported zip format"));
        }
    }

    private final Pair<Boolean, JSONObject> t(String str, JSONObject jSONObject) {
        String oldPath = jSONObject.optString("oldPath");
        String newPath = jSONObject.optString("fatNewPath");
        Intrinsics.checkExpressionValueIsNotNull(oldPath, "oldPath");
        if (!c(oldPath)) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, rename " + oldPath + " -> " + newPath));
        }
        Intrinsics.checkExpressionValueIsNotNull(newPath, "newPath");
        if (!c(newPath)) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, rename " + oldPath + " -> " + newPath));
        }
        String strE = e(oldPath);
        if (strE.length() == 0) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, rename " + oldPath + " -> " + newPath));
        }
        File file = new File(strE);
        String strE2 = e(newPath);
        if (strE2.length() == 0) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, rename " + oldPath + " -> " + newPath));
        }
        File file2 = new File(strE2);
        if (!file.exists()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory, rename " + oldPath + " -> " + newPath));
        }
        File parentFile = file2.getParentFile();
        if (parentFile == null || !parentFile.exists()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory, rename " + oldPath + " -> " + newPath));
        }
        if (file2.exists()) {
            s.b(file2.getAbsolutePath());
        }
        try {
            file.renameTo(file2);
            return new Pair<>(true, CallbackHandlerKt.apiOk(str));
        } catch (Exception e2) {
            e2.printStackTrace();
            return new Pair<>(false, CallbackHandlerKt.apiFail(str));
        }
    }

    private final Pair<Boolean, JSONObject> u(String str, JSONObject jSONObject) {
        String strSubstring;
        String str2;
        String strOptString = jSONObject.optString(ImageEditeActivity.EXTRA_TEMP_FILE_PATH);
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "tempFilePath is empty"));
        }
        if (!b(strOptString)) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "it is not a tempFilePath"));
        }
        String strOptString2 = jSONObject.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        if (StringsKt.startsWith$default(strOptString, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
            strOptString = new File(AbsAppletDirProvider.INSTANCE.convertFinFilePath(this.h, c(), strOptString)).getAbsolutePath();
        } else if (StringsKt.startsWith$default(strOptString, "file:", false, 2, (Object) null)) {
            if (strOptString == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            strOptString = strOptString.substring(5);
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "(this as java.lang.String).substring(startIndex)");
        }
        File file = new File(strOptString);
        if (TextUtils.isEmpty(strOptString) || !file.exists() || !file.isFile()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "tempFilePath file not exist"));
        }
        if (strOptString2 == null || strOptString2.length() == 0) {
            String strA = a();
            strSubstring = "store_" + s.c(file) + System.currentTimeMillis() + s.d(strOptString);
            str2 = strA + File.separator + strSubstring;
        } else {
            if (!StringsKt.startsWith$default(strOptString2, "finfile://usr/", false, 2, (Object) null)) {
                return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + strOptString2));
            }
            if (StringsKt.endsWith$default(strOptString2, "/", false, 2, (Object) null) && strOptString2.length() > 14) {
                strOptString2 = StringsKt.substringBeforeLast$default(strOptString2, "/", (String) null, 2, (Object) null);
            }
            Integer numValueOf = Integer.valueOf(StringsKt.lastIndexOf$default((CharSequence) strOptString2, "/", 0, false, 6, (Object) null));
            if (numValueOf.intValue() <= 14) {
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 14;
            if (strOptString2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String strSubstring2 = strOptString2.substring(14, iIntValue);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String str3 = b() + "/" + strSubstring2;
            File file2 = new File(str3);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            int iLastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) strOptString2, "/", 0, false, 6, (Object) null);
            if (strOptString2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = strOptString2.substring(iLastIndexOf$default);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
            str2 = str3 + File.separator + strSubstring;
        }
        if (s.b(strOptString, str2) && new File(str2).exists()) {
            file.delete();
            try {
                JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
                if (strOptString2 == null || strOptString2.length() == 0) {
                    strOptString2 = FinFileResourceUtil.SCHEME + strSubstring;
                }
                jSONObjectApiOk.put("savedFilePath", strOptString2);
                return new Pair<>(true, jSONObjectApiOk);
            } catch (Exception unused) {
                FLog.e$default("FileModuleHandler", "saveFile assemble result exception!", null, 4, null);
            }
        }
        return new Pair<>(false, CallbackHandlerKt.apiFail(str));
    }

    private final Pair<Boolean, JSONObject> v(String str, JSONObject jSONObject) {
        String filePath = jSONObject.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
        if (!c(filePath) && !a(filePath) && !b(filePath)) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + filePath));
        }
        String strE = e(filePath);
        if (strE.length() == 0) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str));
        }
        File file = new File(strE);
        if (!file.exists()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory " + filePath));
        }
        if (!file.isDirectory()) {
            return file.delete() ? new Pair<>(true, CallbackHandlerKt.apiOk(str)) : new Pair<>(true, CallbackHandlerKt.apiFail(str));
        }
        return new Pair<>(false, CallbackHandlerKt.apiFail(str, "operation not permitted, unlink " + filePath));
    }

    private final Pair<Boolean, JSONObject> w(String str, JSONObject jSONObject) {
        String zipFilePath = jSONObject.optString("zipFilePath");
        String targetPath = jSONObject.optString("targetPath");
        Intrinsics.checkExpressionValueIsNotNull(zipFilePath, "zipFilePath");
        if (!c(zipFilePath) && !b(zipFilePath) && !a(zipFilePath)) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "permission denied, unzip " + zipFilePath + " -> " + targetPath));
        }
        Intrinsics.checkExpressionValueIsNotNull(targetPath, "targetPath");
        if (!c(targetPath) && (!Intrinsics.areEqual(targetPath, "finfile://usr/")) && (!Intrinsics.areEqual(targetPath, "finfile://usr"))) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "permission denied, unzip " + zipFilePath + " -> " + targetPath));
        }
        String strE = e(zipFilePath);
        String strE2 = e(targetPath);
        if (strE.length() == 0 || strE2.length() == 0) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str));
        }
        File file = new File(strE);
        File file2 = new File(strE2);
        if (!file.exists()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory, unzip " + zipFilePath + " -> " + targetPath));
        }
        File parentFile = file2.getParentFile();
        if (parentFile == null || !parentFile.exists() || !parentFile.isDirectory()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory, unzip " + zipFilePath + " -> " + targetPath));
        }
        try {
            file2.mkdirs();
            ZipFile zipFile = new ZipFile(file);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            Intrinsics.checkExpressionValueIsNotNull(enumerationEntries, "zipFile.entries()");
            Iterator it = CollectionsKt.iterator(enumerationEntries);
            while (it.hasNext()) {
                ZipEntry zipEntry = (ZipEntry) it.next();
                Intrinsics.checkExpressionValueIsNotNull(zipEntry, "zipEntry");
                String name = zipEntry.getName();
                if (name != null && !StringsKt.contains$default((CharSequence) name, (CharSequence) "../", false, 2, (Object) null)) {
                    try {
                        File fileA = l1.a(file2, zipEntry);
                        if (zipEntry.isDirectory()) {
                            fileA.mkdirs();
                        } else {
                            InputStream inputStream = zipFile.getInputStream(zipEntry);
                            File parentFile2 = fileA.getParentFile();
                            if (parentFile2 != null && !parentFile2.exists()) {
                                parentFile2.mkdirs();
                            }
                            fileA.createNewFile();
                            FileOutputStream fileOutputStream = new FileOutputStream(fileA);
                            Intrinsics.checkExpressionValueIsNotNull(inputStream, "inputStream");
                            fileOutputStream.write(ByteStreamsKt.readBytes(inputStream));
                            fileOutputStream.flush();
                            inputStream.close();
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
            return new Pair<>(true, CallbackHandlerKt.apiOk(str));
        } catch (Exception e2) {
            e2.printStackTrace();
            return e2 instanceof ZipException ? new Pair<>(false, CallbackHandlerKt.apiFail(str, "Invalid or unsupported zip format")) : new Pair<>(false, CallbackHandlerKt.apiFail(str));
        }
    }

    private final Pair<Boolean, JSONObject> x(String str, JSONObject jSONObject) {
        String message;
        String filePath = jSONObject.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        String data = jSONObject.optString("data");
        String encoding = jSONObject.optString(w9.n, "utf8");
        Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
        if (!c(filePath)) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + filePath));
        }
        String strE = e(filePath);
        if (strE.length() == 0) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + filePath));
        }
        try {
            File file = new File(strE);
            File parentFile = file.getParentFile();
            if (parentFile == null) {
                return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + filePath));
            }
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            if (!parentFile.isDirectory()) {
                return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + filePath));
            }
            if (file.isDirectory()) {
                return new Pair<>(false, CallbackHandlerKt.apiFail(str, "illegal operation on a directory, open " + filePath));
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            if (encoding != null) {
                int iHashCode = encoding.hashCode();
                if (iHashCode != -1396204209) {
                    if (iHashCode != -1388966911) {
                        if (iHashCode == 103195 && encoding.equals("hex")) {
                            byte[] bArrA = com.finogeeks.lib.applet.rest.c.a(data);
                            Intrinsics.checkExpressionValueIsNotNull(bArrA, "FinSSLSocketUtil.hexToBytes(data)");
                            FilesKt.writeBytes(file, bArrA);
                        }
                    } else if (encoding.equals("binary")) {
                        Intrinsics.checkExpressionValueIsNotNull(data, "data");
                        Charset charset = Charsets.UTF_8;
                        if (data == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        byte[] bytes = data.getBytes(charset);
                        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                        FilesKt.writeBytes(file, bytes);
                    }
                } else if (encoding.equals("base64")) {
                    byte[] bArrDecode = Base64.decode(data, 2);
                    Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(data, Base64.NO_WRAP)");
                    FilesKt.writeBytes(file, bArrDecode);
                }
                return new Pair<>(true, CallbackHandlerKt.apiOk(str));
            }
            Intrinsics.checkExpressionValueIsNotNull(encoding, "encoding");
            Charset charsetD = d(encoding);
            if (charsetD != null) {
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                FilesKt.writeText(file, data, charsetD);
                return new Pair<>(true, CallbackHandlerKt.apiOk(str));
            }
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "invalid coding " + encoding));
        } catch (Exception e2) {
            e2.printStackTrace();
            if ((e2 instanceof IOException) && (message = e2.getMessage()) != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "No space left on device", false, 2, (Object) null)) {
                return new Pair<>(false, CallbackHandlerKt.apiFail(str, "the maximum size of the file storage limit is exceeded"));
            }
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = "Unknown error";
            }
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, message2));
        }
    }

    public final String f(String event, JSONObject param) throws JSONException, IOException {
        JSONObject jSONObjectApiFail;
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Triple<Boolean, String, String> tripleR = r(event, param);
        String strG = u.g(tripleR.getSecond());
        if (tripleR.getFirst().booleanValue()) {
            jSONObjectApiFail = CallbackHandlerKt.apiOk(event);
            jSONObjectApiFail.put("data", strG);
        } else {
            jSONObjectApiFail = CallbackHandlerKt.apiFail(event, strG);
        }
        String string = jSONObjectApiFail.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "if (result.first) {\n    …msg)\n        }.toString()");
        return string;
    }

    public final String g(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String string = t(event, param).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    public final void h(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        com.finogeeks.lib.applet.utils.h.a(param, new l(event)).b(new m(callback, event)).a(this.i).a();
    }

    public final String i(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String string = u(event, param).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    public final void j(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String filepath = param.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        Intrinsics.checkExpressionValueIsNotNull(filepath, "filepath");
        if (!a(filepath)) {
            callback.onFail(CallbackHandlerKt.apiFail(event, "not a store filePath"));
            return;
        }
        File file = new File(e(filepath));
        if (!file.exists()) {
            callback.onFail(CallbackHandlerKt.apiFail(event, "file not exists"));
        } else {
            file.delete();
            callback.onSuccess(CallbackHandlerKt.apiOk(event));
        }
    }

    public final String k(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String string = x(event, param).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    public final void l(String event, JSONObject param, ICallback callback) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String dirPath = param.optString("dirPath");
        String recursiveStr = param.optString("recursive", "");
        if (Intrinsics.areEqual(recursiveStr, "false") || Intrinsics.areEqual(recursiveStr, "null")) {
            z = false;
        } else {
            Intrinsics.checkExpressionValueIsNotNull(recursiveStr, "recursiveStr");
            if (recursiveStr.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(dirPath, "dirPath");
        if (!c(dirPath)) {
            callback.onFail(CallbackHandlerKt.apiFail(event, "permission denied, open " + dirPath));
        } else {
            Pair<Boolean, JSONObject> pairA = a(event, dirPath, z);
            if (pairA.getFirst().booleanValue()) {
                callback.onSuccess(pairA.getSecond());
            } else {
                callback.onFail(pairA.getSecond());
            }
        }
    }

    public final void m(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairU = u(event, param);
        if (pairU.getFirst().booleanValue()) {
            callback.onSuccess(pairU.getSecond());
        } else {
            callback.onFail(pairU.getSecond());
        }
    }

    public final void n(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        callback.onFail(CallbackHandlerKt.apiFail(event, a2.d));
    }

    public final void q(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairX = x(event, param);
        if (pairX.getFirst().booleanValue()) {
            callback.onSuccess(pairX.getSecond());
        } else {
            callback.onFail(pairX.getSecond());
        }
    }

    private final Pair<Boolean, JSONObject> n(String str, JSONObject jSONObject) {
        String message;
        String filePath = jSONObject.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        String data = jSONObject.optString("data");
        String encoding = jSONObject.optString(w9.n, "utf8");
        Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
        if (!c(filePath)) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + filePath));
        }
        String strE = e(filePath);
        if (strE.length() == 0) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str));
        }
        try {
            File file = new File(strE);
            if (!file.exists()) {
                return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + filePath));
            }
            if (file.isDirectory()) {
                return new Pair<>(false, CallbackHandlerKt.apiFail(str, "illegal operation on a directory, open " + filePath));
            }
            if (encoding != null) {
                int iHashCode = encoding.hashCode();
                if (iHashCode != -1396204209) {
                    if (iHashCode != -1388966911) {
                        if (iHashCode == 103195 && encoding.equals("hex")) {
                            byte[] bArrA = com.finogeeks.lib.applet.rest.c.a(data);
                            Intrinsics.checkExpressionValueIsNotNull(bArrA, "FinSSLSocketUtil.hexToBytes(data)");
                            FilesKt.appendBytes(file, bArrA);
                        }
                    } else if (encoding.equals("binary")) {
                        Intrinsics.checkExpressionValueIsNotNull(data, "data");
                        Charset charset = Charsets.UTF_8;
                        if (data == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        byte[] bytes = data.getBytes(charset);
                        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                        FilesKt.appendBytes(file, bytes);
                    }
                } else if (encoding.equals("base64")) {
                    byte[] bArrDecode = Base64.decode(data, 2);
                    Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(data, Base64.NO_WRAP)");
                    FilesKt.appendBytes(file, bArrDecode);
                }
                return new Pair<>(true, CallbackHandlerKt.apiOk(str));
            }
            Intrinsics.checkExpressionValueIsNotNull(encoding, "encoding");
            Charset charsetD = d(encoding);
            if (charsetD != null) {
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                FilesKt.appendText(file, data, charsetD);
                return new Pair<>(true, CallbackHandlerKt.apiOk(str));
            }
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "invalid coding " + encoding));
        } catch (Exception e2) {
            e2.printStackTrace();
            if ((e2 instanceof IOException) && (message = e2.getMessage()) != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "No space left on device", false, 2, (Object) null)) {
                return new Pair<>(false, CallbackHandlerKt.apiFail(str, "the maximum size of the file storage limit is exceeded"));
            }
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = "Unknown error";
            }
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, message2));
        }
    }

    public final void b(JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String strOptString = param.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        if (strOptString == null || strOptString.length() == 0) {
            callback.onFail(CallbackHandlerKt.apiFail("getSavedFileInfo", "filePath is empty"));
            return;
        }
        String strE = e(strOptString);
        if (!new File(strE).exists()) {
            callback.onFail(CallbackHandlerKt.apiFail("getSavedFileInfo", "file not exist"));
            return;
        }
        try {
            long jA = r.a(new File(strE));
            long jLastModified = new File(strE).lastModified() / ((long) 1000);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("size", jA);
            jSONObject.put(c0.e, jLastModified);
            callback.onSuccess(jSONObject);
        } catch (Exception unused) {
            FLog.e$default("FileModuleHandler", "getSavedFileInfo assemble result exception!", null, 4, null);
            callback.onFail();
        }
    }

    public final void c(JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String strOptString = param.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        if (strOptString == null || StringsKt.isBlank(strOptString)) {
            callback.onFail(CallbackHandlerKt.apiFail("openDocument", "invalid data"));
            return;
        }
        String strE = e(strOptString);
        File file = new File(strE);
        if (!file.exists()) {
            File file2 = new File(StringsKt.replace$default(strE, "store", "temp", false, 4, (Object) null));
            if (!file2.exists()) {
                callback.onFail(CallbackHandlerKt.apiFail("openDocument", "invalid data"));
                return;
            }
            file = file2;
        }
        String strOptString2 = param.optString("fileType");
        String strB = strOptString2.length() == 0 ? com.finogeeks.lib.applet.modules.ext.n.b(file) : strOptString2;
        Intrinsics.checkExpressionValueIsNotNull(strB, "fileType.ifEmpty { localFile.getFileExtension() }");
        Locale locale = Locale.getDefault();
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
        if (strB == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = strB.toLowerCase(locale);
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        if (!e().contains(lowerCase)) {
            callback.onFail(CallbackHandlerKt.apiFail("openDocument", "fileType not supported"));
            return;
        }
        String strC = com.finogeeks.lib.applet.modules.ext.n.c(strOptString2);
        if (strC == null) {
            strC = com.finogeeks.lib.applet.modules.ext.n.d(file);
        }
        a(file, strC);
        callback.onSuccess(null);
    }

    public final String d(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String string = p(event, param).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, java.lang.String] */
    public final void e(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String filePath = param.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = param.optString("digestAlgorithm");
        String str = (String) objectRef.element;
        if (str == null || StringsKt.isBlank(str)) {
            objectRef.element = "md5";
        }
        if (TextUtils.isEmpty(filePath)) {
            CallbackHandlerKt.fail(callback, "filePath is empty");
            return;
        }
        Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
        String strE = e(filePath);
        File file = new File(strE);
        if (file.exists()) {
            com.finogeeks.lib.applet.utils.h.a(new e(file, objectRef, strE)).b(new f(callback)).a(new g(callback, event)).a();
        } else {
            CallbackHandlerKt.fail(callback, "file not exists");
        }
    }

    public final void g(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairQ = q(event, param);
        if (pairQ.getFirst().booleanValue()) {
            callback.onSuccess(pairQ.getSecond());
        } else {
            callback.onFail(pairQ.getSecond());
        }
    }

    public final void i(String event, JSONObject param, ICallback callback) throws JSONException, IOException {
        Pair<Boolean, JSONObject> pairS;
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (this.i.u().m().getC()) {
            pairS = l(event, param);
        } else {
            pairS = s(event, param);
        }
        if (pairS.getFirst().booleanValue()) {
            callback.onSuccess(pairS.getSecond());
        } else {
            callback.onFail(pairS.getSecond());
        }
    }

    public final void k(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairT = t(event, param);
        if (pairT.getFirst().booleanValue()) {
            callback.onSuccess(pairT.getSecond());
        } else {
            callback.onFail(pairT.getSecond());
        }
    }

    public final void a(ICallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        File file = new File(a());
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList<File> arrayList = new ArrayList();
            for (File it : fileArrListFiles) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                if (it.isFile()) {
                    arrayList.add(it);
                }
            }
            for (File file2 : arrayList) {
                Intrinsics.checkExpressionValueIsNotNull(file2, "file");
                String strA = a(file2);
                jSONArray.put(new JSONObject().put(ImageEditeActivity.EXTRA_FILE_PATH, strA).put("size", r.a(file2)).put(c0.e, file2.lastModified() / ((long) 1000)));
            }
        }
        try {
            jSONObject.put("fileList", jSONArray);
            callback.onSuccess(jSONObject);
        } catch (JSONException unused) {
            FLog.e$default("FileModuleHandler", "getSavedFileList assemble result exception!", null, 4, null);
            callback.onFail();
        }
    }

    public final void d(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairO = o(event, param);
        if (pairO.getFirst().booleanValue()) {
            callback.onSuccess(pairO.getSecond());
        } else {
            callback.onFail(pairO.getSecond());
        }
    }

    private final Pair<Boolean, JSONObject> m(String str, JSONObject jSONObject) {
        File localFile;
        String path = jSONObject.optString("path");
        Intrinsics.checkExpressionValueIsNotNull(path, "path");
        if (!c(path) && !b(path) && !a(path) && (!Intrinsics.areEqual(path, "finfile://usr")) && (!Intrinsics.areEqual(path, "finfile://temp")) && (!Intrinsics.areEqual(path, "finfile://store"))) {
            if (com.finogeeks.lib.applet.m.a.a.a(this.i.getAppId())) {
                localFile = d1.c(this.i, path);
            } else {
                localFile = c().getMiniAppSourcePendingFile(this.h, path);
            }
        } else {
            localFile = c().getLocalFile(this.h, path);
        }
        if (!localFile.exists()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory " + path));
        }
        if (localFile.exists()) {
            return new Pair<>(true, CallbackHandlerKt.apiOk(str));
        }
        return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory " + path));
    }

    private final Pair<Boolean, JSONObject> q(String str, JSONObject jSONObject) {
        String dirPath = jSONObject.optString("dirPath");
        Intrinsics.checkExpressionValueIsNotNull(dirPath, "dirPath");
        if (!c(dirPath) && !b(dirPath) && !a(dirPath) && (!Intrinsics.areEqual(dirPath, "finfile://usr")) && (!Intrinsics.areEqual(dirPath, "finfile://temp")) && (!Intrinsics.areEqual(dirPath, "finfile://store"))) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + dirPath));
        }
        String strE = e(dirPath);
        if (strE.length() == 0) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str));
        }
        File file = new File(strE);
        if (!file.exists()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory " + dirPath));
        }
        if (!file.isDirectory()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "not a directory " + dirPath));
        }
        try {
            JSONArray jSONArray = new JSONArray();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File childFile : fileArrListFiles) {
                    Intrinsics.checkExpressionValueIsNotNull(childFile, "childFile");
                    jSONArray.put(childFile.getName());
                }
            }
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
            jSONObjectApiOk.put("files", jSONArray);
            return new Pair<>(true, jSONObjectApiOk);
        } catch (Exception e2) {
            e2.printStackTrace();
            return new Pair<>(false, CallbackHandlerKt.apiFail(str));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (r2.equals("ucs-2") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        if (r2.equals("ascii") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r2.equals("utf8") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        if (r2.equals("ucs2") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if (r2.equals("utf16le") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
    
        if (r2.equals("latin1") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return kotlin.text.Charsets.UTF_16LE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return java.nio.charset.Charset.forName(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (r2.equals("utf-16le") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        if (r2.equals("utf-8") != false) goto L28;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.nio.charset.Charset d(java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case -1109877331: goto L49;
                case -119555963: goto L3e;
                case 3584301: goto L35;
                case 3600241: goto L2c;
                case 93106001: goto L23;
                case 111113226: goto L1a;
                case 111607186: goto L11;
                case 584837828: goto L8;
                default: goto L7;
            }
        L7:
            goto L56
        L8:
            java.lang.String r0 = "utf-16le"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L56
            goto L46
        L11:
            java.lang.String r0 = "utf-8"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L56
            goto L51
        L1a:
            java.lang.String r0 = "ucs-2"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L56
            goto L46
        L23:
            java.lang.String r0 = "ascii"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L56
            goto L51
        L2c:
            java.lang.String r0 = "utf8"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L56
            goto L51
        L35:
            java.lang.String r0 = "ucs2"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L56
            goto L46
        L3e:
            java.lang.String r0 = "utf16le"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L56
        L46:
            java.nio.charset.Charset r2 = kotlin.text.Charsets.UTF_16LE
            goto L57
        L49:
            java.lang.String r0 = "latin1"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L56
        L51:
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)
            goto L57
        L56:
            r2 = 0
        L57:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.api.file.FileModuleHandler.d(java.lang.String):java.nio.charset.Charset");
    }

    public final void f(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairP = p(event, param);
        if (pairP.getFirst().booleanValue()) {
            callback.onSuccess(pairP.getSecond());
        } else {
            callback.onFail(pairP.getSecond());
        }
    }

    public final String j(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String string = v(event, param).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    private final Pair<Boolean, JSONObject> l(String str, JSONObject jSONObject) throws JSONException, IOException {
        String filePath = jSONObject.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
        if (!c(filePath) && !b(filePath) && !a(filePath)) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + filePath));
        }
        String strE = e(filePath);
        if (strE.length() == 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + filePath));
        }
        try {
            ZipFile zipFile = new ZipFile(new File(strE));
            JSONObject jSONObject2 = new JSONObject();
            Object objOpt = jSONObject.opt("entries");
            String id = jSONObject.optString("id");
            IJSEngine jSEngine = this.i.getJSEngine();
            if (jSEngine != null) {
                J2V8Engine j2V8Engine = (J2V8Engine) jSEngine;
                if (objOpt instanceof JSONArray) {
                    ArrayList arrayList = new ArrayList();
                    String strA = a(jSONObject2, str, arrayList, zipFile, (JSONArray) objOpt);
                    if (!TextUtils.isEmpty(strA)) {
                        return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, strA));
                    }
                    Intrinsics.checkExpressionValueIsNotNull(id, "id");
                    j2V8Engine.a("readZipEntry", arrayList, id);
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String encoding = jSONObject.optString(w9.n, "binary");
                    Intrinsics.checkExpressionValueIsNotNull(encoding, "encoding");
                    a(jSONObject2, str, linkedHashMap, zipFile, encoding);
                    Intrinsics.checkExpressionValueIsNotNull(id, "id");
                    j2V8Engine.a("readZipEntry", linkedHashMap, encoding, id);
                }
                JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
                jSONObjectApiOk.put("entries", jSONObject2);
                return TuplesKt.to(true, jSONObjectApiOk);
            }
            throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.service.j2v8.J2V8Engine");
        } catch (Exception e2) {
            e2.printStackTrace();
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "Invalid or unsupported zip format"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    public final String h(String event, JSONObject param) {
        boolean z;
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String dirPath = param.optString("dirPath");
        String recursiveStr = param.optString("recursive", "");
        if (Intrinsics.areEqual(recursiveStr, "false") || Intrinsics.areEqual(recursiveStr, "null")) {
            z = false;
        } else {
            Intrinsics.checkExpressionValueIsNotNull(recursiveStr, "recursiveStr");
            if (recursiveStr.length() == 0) {
                z = false;
            } else {
                z = true;
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(dirPath, "dirPath");
        if (!c(dirPath)) {
            return CallbackHandlerKt.apiFailString(event, "permission denied, open " + dirPath);
        }
        String string = a(event, dirPath, z).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    private final String b() {
        String absolutePath = g().getDirForWrite().getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "usrDirProvider.getDirForWrite().absolutePath");
        return absolutePath;
    }

    public final void b(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairN = n(event, param);
        if (pairN.getFirst().booleanValue()) {
            callback.onSuccess(pairN.getSecond());
        } else {
            callback.onFail(pairN.getSecond());
        }
    }

    public final void c(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (!(this.h instanceof Activity)) {
            callback.onFail(CallbackHandlerKt.apiFail(event));
            return;
        }
        this.b = param.optInt("count", 100);
        String strOptString = param.optString("type");
        JSONArray jSONArrayOptJSONArray = param.optJSONArray("extension");
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        String str = "application/*";
        String str2 = Build.VERSION.SDK_INT > 28 ? "*/*" : "application/*";
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", this.b > 1);
        if (strOptString != null) {
            int iHashCode = strOptString.hashCode();
            if (iHashCode == 96673) {
                strOptString.equals(AppConfig.PRELOAD_RULE_NETWORK_ALL);
            } else if (iHashCode != 3143036) {
                if (iHashCode != 100313435) {
                    if (iHashCode == 112202875 && strOptString.equals("video")) {
                        str = "video/*";
                    }
                } else if (strOptString.equals("image")) {
                    str = "image/*";
                }
            } else if (!strOptString.equals("file")) {
            }
            str = str2;
        } else {
            str = str2;
        }
        intent.setType(str);
        if (Intrinsics.areEqual(strOptString, "file") && jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            if (jSONArrayOptJSONArray.length() == 1) {
                String strC = com.finogeeks.lib.applet.modules.ext.n.c(jSONArrayOptJSONArray.getString(0));
                if (strC == null) {
                    strC = "*/*";
                }
                intent.setType(strC);
            } else {
                intent.setType("*/*");
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i2 = 0; i2 < length; i2++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i2));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String strC2 = com.finogeeks.lib.applet.modules.ext.n.c((String) it.next());
                    if (strC2 != null) {
                        arrayList2.add(strC2);
                    }
                }
                Object[] array = arrayList2.toArray(new String[0]);
                if (array != null) {
                    Intrinsics.checkExpressionValueIsNotNull(intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) array), "intent.putExtra(Intent.E…Ext(it) }.toTypedArray())");
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
        }
        if (Intrinsics.areEqual(strOptString, "file") && (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0)) {
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/*", "text/*", "audio/*", "font/*", "message/*", "model/*", "multipart/*", "x-world/*", "chemical/*", "x-conference/*", "x-epoc/*", "x-music/*", "x-world/*", "x-shader/*", "drawing/*", "example/*", "javascript/*", "xml/*"});
        }
        if (this.b > 1) {
            com.finogeeks.lib.applet.widget.e eVar = new com.finogeeks.lib.applet.widget.e(this.h);
            eVar.setCancelable(false);
            eVar.setCanceledOnTouchOutside(false);
            eVar.d(this.h.getString(R.string.finapplet_choose_file_count_notice_title));
            eVar.a(this.h.getString(R.string.finapplet_choose_file_count_notice, Integer.valueOf(this.b)), false, "");
            eVar.b();
            eVar.a(this.h.getString(R.string.fin_applet_confirm), new c(intent, callback, event));
            eVar.show();
            return;
        }
        try {
            ((Activity) this.h).startActivityForResult(intent, 1);
        } catch (Exception e2) {
            e2.printStackTrace();
            callback.onFail(CallbackHandlerKt.apiFail(event));
        }
    }

    public final String b(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String string = n(event, param).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    private final boolean b(String str) {
        return StringsKt.startsWith$default(str, "finfile://temp/", false, 2, (Object) null) || StringsKt.startsWith$default(str, "finfile://tmp_", false, 2, (Object) null);
    }

    public final String e(String event, JSONObject param) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        JSONObject second = q(event, param).getSecond();
        if (second.has("files")) {
            second.put("data", second.opt("files"));
            second.remove("files");
        }
        String string = second.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "jsonObject.toString()");
        return string;
    }

    public final void p(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairW = w(event, param);
        if (pairW.getFirst().booleanValue()) {
            callback.onSuccess(pairW.getSecond());
        } else {
            callback.onFail(pairW.getSecond());
        }
    }

    public final void o(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairV = v(event, param);
        if (pairV.getFirst().booleanValue()) {
            callback.onSuccess(pairV.getSecond());
        } else {
            callback.onFail(pairV.getSecond());
        }
    }

    private final void a(File file, String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        Uri uriA = s.a(this.h, file);
        intent.addFlags(1);
        intent.addFlags(268435456);
        intent.setDataAndType(uriA, str);
        Context context = this.h;
        context.startActivity(Intent.createChooser(intent, context.getString(R.string.fin_applet_open_file)));
    }

    private final String a(File file) {
        return FinFileResourceUtil.SCHEME + file.getName();
    }

    private final String a() {
        String absolutePath = d().getDirForWrite().getAbsolutePath();
        Intrinsics.checkExpressionValueIsNotNull(absolutePath, "storeDirProvider.getDirForWrite().absolutePath");
        return absolutePath;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v9, types: [T, java.util.ArrayList] */
    public final void a(int i2, int i3, Intent intent, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (i2 == 1) {
            if (i3 == -1) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = com.finogeeks.lib.applet.modules.media.b.a(intent);
                List list = (List) objectRef.element;
                if (list == null || list.isEmpty()) {
                    objectRef.element = com.finogeeks.lib.applet.modules.media.b.a(intent != null ? intent.getExtras() : null);
                }
                objectRef.element = com.finogeeks.lib.applet.modules.media.b.a(this.h, (List) objectRef.element);
                this.a.execute(new k(objectRef, callback));
                return;
            }
            CallbackHandlerKt.cancelAsFail(callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(List<? extends com.finogeeks.lib.applet.modules.media.b> list, ICallback iCallback) {
        x0.a aVar;
        String str;
        Boolean bool = null;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (com.finogeeks.lib.applet.modules.media.b bVar : list) {
                String mimeType = bVar.c(this.h);
                String str2 = "image";
                if (!Intrinsics.areEqual((Object) (mimeType != null ? Boolean.valueOf(StringsKt.startsWith$default(mimeType, "image", false, 2, (Object) bool)) : bool), (Object) true)) {
                    str2 = "video";
                    if (!Intrinsics.areEqual((Object) (mimeType != null ? Boolean.valueOf(StringsKt.startsWith$default(mimeType, "video", false, 2, (Object) bool)) : bool), (Object) true)) {
                        str2 = "file";
                    }
                }
                String str3 = str2;
                x0.a aVarA = x0.a(this.h, bVar.a(), mimeType);
                String str4 = "tmp_" + System.currentTimeMillis();
                String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType);
                if (extensionFromMimeType == null || StringsKt.isBlank(extensionFromMimeType)) {
                    Intrinsics.checkExpressionValueIsNotNull(mimeType, "mimeType");
                    aVar = aVarA;
                    str = str3;
                    if (StringsKt.lastIndexOf$default((CharSequence) mimeType, "/", 0, false, 6, (Object) null) >= 0) {
                        extensionFromMimeType = mimeType.substring(StringsKt.lastIndexOf$default((CharSequence) mimeType, "/", 0, false, 6, (Object) null) + 1);
                        Intrinsics.checkExpressionValueIsNotNull(extensionFromMimeType, "(this as java.lang.String).substring(startIndex)");
                    }
                } else {
                    aVar = aVarA;
                    str = str3;
                }
                String name = bVar.a(this.h);
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(name, ".", (String) null, 2, (Object) null);
                if ((!StringsKt.isBlank(strSubstringAfterLast$default)) && Intrinsics.areEqual(extensionFromMimeType, "bin")) {
                    str4 = str4 + '.' + strSubstringAfterLast$default;
                } else if (extensionFromMimeType != null && !StringsKt.isBlank(extensionFromMimeType)) {
                    str4 = str4 + '.' + extensionFromMimeType;
                }
                x0.a aVar2 = aVar;
                String strA = s.a(aVar2 != null ? aVar2.a : null, f().getDirForWrite().getAbsolutePath(), str4, mimeType);
                File file = new File(strA);
                boolean zExists = file.exists();
                FLog.e$default("FileModuleHandler", "handleChooseFileResult savedFile exists : " + zExists, null, 4, null);
                if (zExists) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("path", FinFileResourceUtil.SCHEME + str4);
                    jSONObject2.put("size", s.c(strA));
                    jSONObject2.put("name", name);
                    jSONObject2.put("type", str);
                    jSONObject2.put("time", file.lastModified());
                    jSONArray.put(jSONObject2);
                } else {
                    com.finogeeks.lib.applet.modules.ext.d.a(this.h, new h(iCallback));
                }
                bool = null;
            }
            jSONObject.put("tempFiles", jSONArray);
            FLog.d$default("FileModuleHandler", "handleMessageFileResult : " + jSONArray, null, 4, null);
            com.finogeeks.lib.applet.modules.ext.d.a(this.h, new i(iCallback, jSONObject));
        } catch (Exception e2) {
            FLog.e$default("FileModuleHandler", "handleChooseFileResult : " + e2.getLocalizedMessage(), null, 4, null);
            com.finogeeks.lib.applet.modules.ext.d.a(this.h, new j(iCallback));
        }
    }

    public final String c(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String string = o(event, param).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    private final boolean c(String str) {
        return StringsKt.startsWith$default(str, "finfile://usr/", false, 2, (Object) null);
    }

    public final void a(JSONObject param, ICallback callback) throws Throwable {
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        String strOptString = param.optString(ImagesContract.URL);
        if (strOptString != null && strOptString.length() != 0 && (StringsKt.startsWith$default(strOptString, "finfile://usr/", false, 2, (Object) null) || StringsKt.startsWith$default(strOptString, FinFileResourceUtil.SCHEME, false, 2, (Object) null) || StringsKt.startsWith$default(strOptString, "file:", false, 2, (Object) null))) {
            if (StringsKt.startsWith$default(strOptString, FinFileResourceUtil.SCHEME, false, 2, (Object) null)) {
                strOptString = AbsAppletDirProvider.INSTANCE.convertFinFilePath(this.h, c(), strOptString);
            }
            String strA = s.a(new File(strOptString));
            if (strA != null && strA.length() != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("data", strA);
                callback.onSuccess(jSONObject);
                return;
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("errMsg", "fail");
                callback.onFail(jSONObject2);
                return;
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("errMsg", "url is empty or invalid");
        callback.onFail(jSONObject3);
    }

    public final void a(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairM = m(event, param);
        if (pairM.getFirst().booleanValue()) {
            callback.onSuccess(pairM.getSecond());
        } else {
            callback.onFail(pairM.getSecond());
        }
    }

    public final String a(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String string = m(event, param).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    private final Pair<Boolean, JSONObject> a(String str, String str2, boolean z) {
        boolean z2;
        String strE = e(str2);
        boolean zDelete = false;
        if (strE.length() == 0) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory " + str2));
        }
        File file = new File(strE);
        if (!file.exists()) {
            return new Pair<>(false, CallbackHandlerKt.apiFail(str, "no such file or directory " + str2));
        }
        if (file.isFile()) {
            try {
                zDelete = file.delete();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (zDelete) {
                return new Pair<>(true, CallbackHandlerKt.apiOk(str));
            }
            return new Pair<>(false, CallbackHandlerKt.apiFail(str));
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (!z) {
                if (fileArrListFiles == null) {
                    z2 = true;
                } else if (fileArrListFiles.length == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    return new Pair<>(false, CallbackHandlerKt.apiFail(str, "directory not empty"));
                }
            }
            if (fileArrListFiles != null) {
                for (File childFile : fileArrListFiles) {
                    Intrinsics.checkExpressionValueIsNotNull(childFile, "childFile");
                    String absolutePath = childFile.getAbsolutePath();
                    Intrinsics.checkExpressionValueIsNotNull(absolutePath, "childFile.absolutePath");
                    a(str, absolutePath, z);
                }
            }
            try {
                zDelete = file.delete();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            if (zDelete) {
                return new Pair<>(true, CallbackHandlerKt.apiOk(str));
            }
            return new Pair<>(false, CallbackHandlerKt.apiFail(str));
        }
        return new Pair<>(false, CallbackHandlerKt.apiFail(str));
    }

    private final void a(JSONObject jSONObject, String str, Map<String, Object> map, ZipFile zipFile, String str2) throws JSONException, IOException {
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        Intrinsics.checkExpressionValueIsNotNull(enumerationEntries, "zipFile.entries()");
        Iterator it = CollectionsKt.iterator(enumerationEntries);
        while (it.hasNext()) {
            ZipEntry zipEntry = (ZipEntry) it.next();
            JSONObject jSONObject2 = new JSONObject();
            Intrinsics.checkExpressionValueIsNotNull(zipEntry, "zipEntry");
            if (zipEntry.getName() != null) {
                String name = zipEntry.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "zipEntry.name");
                if (!StringsKt.contains$default((CharSequence) name, (CharSequence) "../", false, 2, (Object) null) && !zipEntry.isDirectory()) {
                    String name2 = zipEntry.getName();
                    Intrinsics.checkExpressionValueIsNotNull(name2, "zipEntry.name");
                    if (!a(str, jSONObject2, zipEntry, name2, 0, -1)) {
                        jSONObject.put(zipEntry.getName(), jSONObject2);
                    } else {
                        InputStream inputStream = zipFile.getInputStream(zipEntry);
                        byte[] bArr = new byte[(int) zipEntry.getSize()];
                        byte[] bArr2 = new byte[1024];
                        int i2 = 0;
                        int i3 = 0;
                        while (i2 != -1) {
                            i2 = inputStream.read(bArr2);
                            if (i2 != -1) {
                                System.arraycopy(bArr2, 0, bArr, i3, i2);
                                i3 += i2;
                            }
                        }
                        inputStream.close();
                        jSONObject2.put(w9.n, str2);
                        Object objA = a(bArr, str2);
                        String name3 = zipEntry.getName();
                        Intrinsics.checkExpressionValueIsNotNull(name3, "zipEntry.name");
                        map.put(name3, objA);
                        jSONObject.put(zipEntry.getName(), jSONObject2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    private final Object a(byte[] bArr, String str) {
        String strEncodeToString;
        Charset charset;
        if (Intrinsics.areEqual(str, "binary")) {
            return bArr;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1396204209) {
            if (iHashCode == 103195 && str.equals("hex")) {
                strEncodeToString = com.finogeeks.lib.applet.rest.c.a(bArr);
            } else {
                charset = FinFileResourceUtil.INSTANCE.getCharset(str);
                if (charset != null) {
                    strEncodeToString = new String(bArr, charset);
                } else {
                    strEncodeToString = "";
                }
            }
        } else if (str.equals("base64")) {
            strEncodeToString = Base64.encodeToString(bArr, 2);
        } else {
            charset = FinFileResourceUtil.INSTANCE.getCharset(str);
            if (charset != null) {
                strEncodeToString = new String(bArr, charset);
            } else {
                strEncodeToString = "";
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(strEncodeToString, "when (encoding) {\n      …          }\n            }");
        return strEncodeToString;
    }

    private final String a(JSONObject jSONObject, String str, List<Triple<String, Object, String>> list, ZipFile zipFile, JSONArray jSONArray) throws JSONException, IOException {
        byte[] bArr;
        int i2;
        int length = jSONArray.length();
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = jSONArray.getJSONObject(i4);
            String relativePath = jSONObject3.optString("path");
            String subEncoding = jSONObject3.optString(w9.n, "binary");
            int iOptInt = jSONObject3.optInt("position", i3);
            try {
                ZipEntry zipEntry = zipFile.getEntry(relativePath);
                Intrinsics.checkExpressionValueIsNotNull(zipEntry, "zipEntry");
                if (!zipEntry.isDirectory()) {
                    int iOptInt2 = jSONObject3.optInt("length", -1);
                    if (iOptInt2 > ((int) zipEntry.getSize())) {
                        return "readZipEntry:fail the value of \"length\" is out of range";
                    }
                    Intrinsics.checkExpressionValueIsNotNull(relativePath, "relativePath");
                    if (!a(str, jSONObject2, zipEntry, relativePath, iOptInt, iOptInt2)) {
                        jSONObject.put(relativePath, jSONObject2);
                        i3 = 0;
                    } else {
                        int size = (int) zipEntry.getSize();
                        int i5 = iOptInt2;
                        if (i5 == -1) {
                            i5 = size;
                        }
                        int i6 = iOptInt + i5;
                        if (i6 > size) {
                            i5 = size - (i6 - size);
                        }
                        InputStream inputStream = zipFile.getInputStream(zipEntry);
                        byte[] bArr2 = new byte[i5];
                        byte[] bArr3 = new byte[1024];
                        inputStream.skip(iOptInt);
                        int i7 = 0;
                        int i8 = 0;
                        for (int i9 = -1; i7 != i9 && i8 < i5 - 1; i9 = -1) {
                            int i10 = i5 - i8;
                            if (i10 > 1024) {
                                bArr = bArr3;
                                i2 = 0;
                                i7 = inputStream.read(bArr, 0, 1024);
                            } else {
                                bArr = bArr3;
                                i2 = 0;
                                i7 = inputStream.read(bArr, 0, i10);
                            }
                            if (i7 != -1) {
                                System.arraycopy(bArr, i2, bArr2, i8, i7);
                                i8 += i7;
                            }
                            bArr3 = bArr;
                        }
                        i3 = 0;
                        inputStream.close();
                        Intrinsics.checkExpressionValueIsNotNull(subEncoding, "subEncoding");
                        Object objA = a(bArr2, subEncoding);
                        jSONObject2.put(w9.n, subEncoding);
                        jSONObject.put(relativePath, jSONObject2);
                        list.add(new Triple<>(relativePath, objA, subEncoding));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return "";
    }

    private final boolean a(String str, JSONObject jSONObject, ZipEntry zipEntry, String str2, int i2, int i3) throws JSONException {
        if (zipEntry == null) {
            jSONObject.put("errMsg", str + ":fail no such file or directory, open " + str2);
            return false;
        }
        if (i3 > 52428800 || (i3 == -1 && zipEntry.getSize() > 52428800)) {
            jSONObject.put("errMsg", str + ":fail the data read is greater than 50M, open " + str2);
            return false;
        }
        if (i2 + i3 <= zipEntry.getSize()) {
            return true;
        }
        jSONObject.put("errMsg", str + ":fail the value of \"length\" is out of range, open " + str2);
        return false;
    }

    private final boolean a(String str) {
        return StringsKt.startsWith$default(str, "finfile://store/", false, 2, (Object) null) || StringsKt.startsWith$default(str, "finfile://store_", false, 2, (Object) null);
    }
}

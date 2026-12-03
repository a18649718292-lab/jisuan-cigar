package com.finogeeks.lib.applet.api.file;

import android.system.Os;
import android.system.StructStat;
import android.util.Base64;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.api.CallbackHandlerKt;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.ext.q;
import com.finogeeks.lib.applet.modules.mediaviewer.ImageEditeActivity;
import com.finogeeks.lib.applet.utils.d1;
import com.huawei.hms.network.embedded.g4;
import com.huawei.hms.network.embedded.w9;
import com.umeng.analytics.pro.bt;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.a, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FileDescriptorHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002HIB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J+\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0019J+\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0019J+\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0019J+\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0019J+\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u0019J+\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0019J%\u0010!\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\u0012J\u001d\u0010\"\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u0014J%\u0010#\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u0012J\u001d\u0010$\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b$\u0010\u0014J\u0019\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\f2\u0006\u00102\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u00104J)\u00106\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00062\u0006\u00105\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u00107J%\u00108\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b8\u0010\u0012J\u001d\u00109\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b9\u0010\u0014J%\u0010:\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b:\u0010\u0012J\u001d\u0010;\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b;\u0010\u0014J%\u0010<\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b<\u0010\u0012J\u001d\u0010=\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b=\u0010\u0014J%\u0010>\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b>\u0010\u0012J\u001d\u0010?\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b?\u0010\u0014J%\u0010@\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b@\u0010\u0012J\u001d\u0010A\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bA\u0010\u0014R8\u0010E\u001a&\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060CR\u00020\u00000Bj\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060CR\u00020\u0000`D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010G¨\u0006J"}, d2 = {"Lcom/finogeeks/lib/applet/api/file/FileDescriptorHandler;", "", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "flag", "", "checkFlagValid", "(Ljava/lang/String;)Z", "event", "Lorg/json/JSONObject;", "param", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "close", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "closeSync", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "createFdId", "()Ljava/lang/String;", "Lkotlin/Pair;", "doClose", "(Ljava/lang/String;Lorg/json/JSONObject;)Lkotlin/Pair;", "doFStat", "doFTruncate", "doOpen", "doRead", "doStat", "doTruncate", "doWrite", "fstat", "fstatSync", "ftruncate", "ftruncateSync", w9.n, "Ljava/nio/charset/Charset;", "getCharset", "(Ljava/lang/String;)Ljava/nio/charset/Charset;", "Ljava/io/File;", "file", "targetDirPath", "Lorg/json/JSONArray;", "getChildFileStat", "(Ljava/io/File;Ljava/lang/String;)Lorg/json/JSONArray;", ImageEditeActivity.EXTRA_FILE_PATH, "getLocalFilePath", "(Ljava/lang/String;)Ljava/lang/String;", "path", "getSingleFileStat", "(Ljava/lang/String;)Lorg/json/JSONObject;", "recursive", "getStatFromStreamLoad", "(Ljava/lang/String;Ljava/lang/String;Z)Lorg/json/JSONObject;", "open", "openSync", "read", "readSync", "stat", "statSync", "truncate", "truncateSync", "write", "writeSync", "Ljava/util/HashMap;", "Lcom/finogeeks/lib/applet/api/file/FileDescriptorHandler$FileDescriptorBean;", "Lkotlin/collections/HashMap;", "fdMap", "Ljava/util/HashMap;", "Lcom/finogeeks/lib/applet/main/host/Host;", "Companion", "FileDescriptorBean", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FileDescriptorHandler {
    public static final a c = new a(null);
    private final HashMap<String, b> a;
    private final Host b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.a$a */
    /* JADX INFO: compiled from: FileDescriptorHandler.kt */
    public static final class a {
        private a() {
        }

        public final boolean a(String path) {
            Intrinsics.checkParameterIsNotNull(path, "path");
            return Intrinsics.areEqual(path, "finfile://store") || StringsKt.startsWith$default(path, "finfile://store/", false, 2, (Object) null) || StringsKt.startsWith$default(path, "finfile://store_", false, 2, (Object) null);
        }

        public final boolean b(String path) {
            Intrinsics.checkParameterIsNotNull(path, "path");
            return Intrinsics.areEqual(path, "finfile://temp") || StringsKt.startsWith$default(path, "finfile://temp/", false, 2, (Object) null) || StringsKt.startsWith$default(path, "finfile://tmp_", false, 2, (Object) null);
        }

        public final boolean c(String path) {
            Intrinsics.checkParameterIsNotNull(path, "path");
            return Intrinsics.areEqual(path, "finfile://usr") || StringsKt.startsWith$default(path, "finfile://usr/", false, 2, (Object) null);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.a$b */
    /* JADX INFO: compiled from: FileDescriptorHandler.kt */
    private final class b {
        private final RandomAccessFile a;
        private final String b;
        private final String c;
        private final String d;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
        public b(FileDescriptorHandler fileDescriptorHandler, String flag, String localPath, String finFilePath) {
            RandomAccessFile randomAccessFile;
            Intrinsics.checkParameterIsNotNull(flag, "flag");
            Intrinsics.checkParameterIsNotNull(localPath, "localPath");
            Intrinsics.checkParameterIsNotNull(finFilePath, "finFilePath");
            this.b = flag;
            this.c = localPath;
            this.d = finFilePath;
            if (!new File(localPath).isDirectory()) {
                switch (flag) {
                    case "a":
                        randomAccessFile = new RandomAccessFile(localPath, "rw");
                        break;
                    case "r":
                        randomAccessFile = new RandomAccessFile(localPath, "r");
                        break;
                    case "w":
                    case "a+":
                    case "as":
                    case "ax":
                    case "r+":
                    case "w+":
                    case "wx":
                    case "as+":
                    case "ax+":
                    case "wx+":
                        randomAccessFile = new RandomAccessFile(localPath, "rw");
                        break;
                    default:
                        randomAccessFile = new RandomAccessFile(localPath, "r");
                        break;
                }
            } else {
                randomAccessFile = null;
            }
            this.a = randomAccessFile;
        }

        public final String a() {
            return this.d;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.c;
        }

        public final RandomAccessFile d() {
            return this.a;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.a$c */
    /* JADX INFO: compiled from: FileDescriptorHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"flattenDir", "Lorg/json/JSONArray;", "jsonObject", "Lorg/json/JSONObject;", "amTime", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class c extends Lambda implements Function2<JSONObject, Long, JSONArray> {
        public static final c b = new c();

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.a$c$a */
        /* JADX INFO: compiled from: FileDescriptorHandler.kt */
        static final class a extends Lambda implements Function3<String, JSONObject, JSONArray, Unit> {
            final /* synthetic */ long b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(long j) {
                super(3);
                this.b = j;
            }

            public final void a(String prefix, JSONObject jsonObject, JSONArray result) throws JSONException {
                Intrinsics.checkParameterIsNotNull(prefix, "prefix");
                Intrinsics.checkParameterIsNotNull(jsonObject, "jsonObject");
                Intrinsics.checkParameterIsNotNull(result, "result");
                if (!jsonObject.has("files")) {
                    result.put(new JSONObject().put("path", prefix).put("stats", new JSONObject().put("mode", 33060).put("size", jsonObject.getInt("size")).put("lastAccessedTime", this.b).put("lastModifiedTime", this.b).put("isFile", true).put("isDirectory", false)));
                    return;
                }
                result.put(new JSONObject().put("path", prefix).put("stats", new JSONObject().put("mode", 16676).put("size", 0).put("lastAccessedTime", this.b).put("lastModifiedTime", this.b).put("isFile", false).put("isDirectory", true)));
                JSONObject jSONObject = jsonObject.getJSONObject("files");
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkExpressionValueIsNotNull(itKeys, "files.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String str = prefix + g4.n + next;
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    Intrinsics.checkExpressionValueIsNotNull(jSONObject2, "files.getJSONObject(key)");
                    a(str, jSONObject2, result);
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(String str, JSONObject jSONObject, JSONArray jSONArray) throws JSONException {
                a(str, jSONObject, jSONArray);
                return Unit.INSTANCE;
            }
        }

        c() {
            super(2);
        }

        public final JSONArray a(JSONObject jsonObject, long j) throws JSONException {
            Intrinsics.checkParameterIsNotNull(jsonObject, "jsonObject");
            a aVar = new a(j);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObjectPut = new JSONObject().put("path", "/");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mode", 16676);
            jSONObject.put("size", 0);
            jSONObject.put("lastAccessedTime", j);
            jSONObject.put("lastModifiedTime", j);
            jSONObject.put("isFile", false);
            jSONObject.put("isDirectory", true);
            jSONArray.put(jSONObjectPut.put("stats", jSONObject));
            JSONObject jSONObject2 = jsonObject.getJSONObject("files");
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "files.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String str = "/" + next;
                JSONObject jSONObject3 = jSONObject2.getJSONObject(next);
                Intrinsics.checkExpressionValueIsNotNull(jSONObject3, "files.getJSONObject(key)");
                aVar.a(str, jSONObject3, jSONArray);
            }
            return jSONArray;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ JSONArray invoke(JSONObject jSONObject, Long l) {
            return a(jSONObject, l.longValue());
        }
    }

    public FileDescriptorHandler(Host host) {
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.b = host;
        this.a = new HashMap<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:40:0x0075 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0077 A[ORIG_RETURN, RETURN] */
    private final boolean a(String str) {
        switch (str) {
            case "a":
            case "r":
            case "w":
            case "a+":
            case "as":
            case "ax":
            case "r+":
            case "w+":
            case "wx":
            case "as+":
            case "ax+":
            case "wx+":
                return true;
            default:
                return false;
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
    private final java.nio.charset.Charset b(java.lang.String r2) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.finogeeks.lib.applet.api.file.FileDescriptorHandler.b(java.lang.String):java.nio.charset.Charset");
    }

    private final String c(String str) {
        String localFileAbsolutePath = this.b.getAppConfig().getLocalFileAbsolutePath(this.b.getL(), str);
        Intrinsics.checkExpressionValueIsNotNull(localFileAbsolutePath, "host.appConfig.getLocalF…(host.activity, filePath)");
        return localFileAbsolutePath;
    }

    private final Pair<Boolean, JSONObject> i(String str, JSONObject jSONObject) {
        b bVarRemove = this.a.remove(jSONObject.optString("fd"));
        if (bVarRemove == null) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "bad file descriptor"));
        }
        try {
            RandomAccessFile randomAccessFileD = bVarRemove.d();
            if (randomAccessFileD != null) {
                randomAccessFileD.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return TuplesKt.to(true, CallbackHandlerKt.apiOk(str));
    }

    private final Pair<Boolean, JSONObject> j(String str, JSONObject jSONObject) throws JSONException {
        b bVar = this.a.get(jSONObject.optString("fd"));
        if (bVar == null) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "bad file descriptor"));
        }
        Intrinsics.checkExpressionValueIsNotNull(bVar, "fdMap[fd] ?: return fals…t, \"bad file descriptor\")");
        String strA = bVar.a();
        a aVar = c;
        if (!aVar.c(strA) && !aVar.b(strA) && !aVar.a(strA)) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "permission denied"));
        }
        JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
        jSONObjectApiOk.putOpt("stats", d(bVar.c()));
        return TuplesKt.to(true, jSONObjectApiOk);
    }

    private final Pair<Boolean, JSONObject> k(String str, JSONObject jSONObject) {
        String message;
        String strOptString = jSONObject.optString("fd");
        long jOptLong = jSONObject.optLong("length");
        b bVar = this.a.get(strOptString);
        if (bVar == null) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "bad file descriptor"));
        }
        Intrinsics.checkExpressionValueIsNotNull(bVar, "fdMap[fd] ?: return fals…t, \"bad file descriptor\")");
        if (jOptLong < 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "illegal length \"" + jOptLong + Typography.quote));
        }
        String strA = bVar.a();
        if (!c.c(strA)) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + strA));
        }
        String strC = c(strA);
        if (strC.length() == 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + strA));
        }
        File file = new File(strC);
        File parentFile = file.getParentFile();
        if (parentFile == null || !parentFile.exists()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + strA));
        }
        if (!file.exists()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + strA));
        }
        if (file.isDirectory()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "illegal operation on a directory, open \"" + strA + Typography.quote));
        }
        try {
            if (file.length() < jOptLong) {
                FilesKt.appendBytes(file, new byte[(int) (jOptLong - file.length())]);
            } else {
                FilesKt.writeBytes(file, CollectionsKt.toByteArray(ArraysKt.take(FilesKt.readBytes(file), (int) jOptLong)));
            }
            return TuplesKt.to(true, CallbackHandlerKt.apiOk(str));
        } catch (Exception e) {
            e.printStackTrace();
            if ((e instanceof IOException) && (message = e.getMessage()) != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "No space left on device", false, 2, (Object) null)) {
                return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "the maximum size of the file storage limit is exceeded"));
            }
            String message2 = e.getMessage();
            if (message2 == null) {
                message2 = "Unknown error";
            }
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, message2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00f6 A[Catch: Exception -> 0x01b7, TryCatch #0 {Exception -> 0x01b7, blocks: (B:3:0x000e, B:6:0x0023, B:8:0x0029, B:10:0x002f, B:12:0x0048, B:14:0x0053, B:16:0x006f, B:18:0x0079, B:20:0x0092, B:22:0x009d, B:26:0x00a8, B:27:0x00ac, B:75:0x0171, B:76:0x0175, B:78:0x017d, B:79:0x0182, B:29:0x00b1, B:49:0x00f0, B:51:0x00f6, B:32:0x00ba, B:35:0x00c3, B:72:0x0168, B:74:0x016e, B:38:0x00cd, B:41:0x00d6, B:61:0x012c, B:63:0x0132, B:44:0x00df, B:66:0x013e, B:68:0x0144, B:47:0x00e8, B:53:0x0112, B:56:0x011b, B:59:0x0124, B:64:0x0138, B:70:0x0160, B:25:0x00a5, B:81:0x019e), top: B:97:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0132 A[Catch: Exception -> 0x01b7, TryCatch #0 {Exception -> 0x01b7, blocks: (B:3:0x000e, B:6:0x0023, B:8:0x0029, B:10:0x002f, B:12:0x0048, B:14:0x0053, B:16:0x006f, B:18:0x0079, B:20:0x0092, B:22:0x009d, B:26:0x00a8, B:27:0x00ac, B:75:0x0171, B:76:0x0175, B:78:0x017d, B:79:0x0182, B:29:0x00b1, B:49:0x00f0, B:51:0x00f6, B:32:0x00ba, B:35:0x00c3, B:72:0x0168, B:74:0x016e, B:38:0x00cd, B:41:0x00d6, B:61:0x012c, B:63:0x0132, B:44:0x00df, B:66:0x013e, B:68:0x0144, B:47:0x00e8, B:53:0x0112, B:56:0x011b, B:59:0x0124, B:64:0x0138, B:70:0x0160, B:25:0x00a5, B:81:0x019e), top: B:97:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0144 A[Catch: Exception -> 0x01b7, TryCatch #0 {Exception -> 0x01b7, blocks: (B:3:0x000e, B:6:0x0023, B:8:0x0029, B:10:0x002f, B:12:0x0048, B:14:0x0053, B:16:0x006f, B:18:0x0079, B:20:0x0092, B:22:0x009d, B:26:0x00a8, B:27:0x00ac, B:75:0x0171, B:76:0x0175, B:78:0x017d, B:79:0x0182, B:29:0x00b1, B:49:0x00f0, B:51:0x00f6, B:32:0x00ba, B:35:0x00c3, B:72:0x0168, B:74:0x016e, B:38:0x00cd, B:41:0x00d6, B:61:0x012c, B:63:0x0132, B:44:0x00df, B:66:0x013e, B:68:0x0144, B:47:0x00e8, B:53:0x0112, B:56:0x011b, B:59:0x0124, B:64:0x0138, B:70:0x0160, B:25:0x00a5, B:81:0x019e), top: B:97:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:74:0x016e A[Catch: Exception -> 0x01b7, TryCatch #0 {Exception -> 0x01b7, blocks: (B:3:0x000e, B:6:0x0023, B:8:0x0029, B:10:0x002f, B:12:0x0048, B:14:0x0053, B:16:0x006f, B:18:0x0079, B:20:0x0092, B:22:0x009d, B:26:0x00a8, B:27:0x00ac, B:75:0x0171, B:76:0x0175, B:78:0x017d, B:79:0x0182, B:29:0x00b1, B:49:0x00f0, B:51:0x00f6, B:32:0x00ba, B:35:0x00c3, B:72:0x0168, B:74:0x016e, B:38:0x00cd, B:41:0x00d6, B:61:0x012c, B:63:0x0132, B:44:0x00df, B:66:0x013e, B:68:0x0144, B:47:0x00e8, B:53:0x0112, B:56:0x011b, B:59:0x0124, B:64:0x0138, B:70:0x0160, B:25:0x00a5, B:81:0x019e), top: B:97:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:78:0x017d A[Catch: Exception -> 0x01b7, LOOP:0: B:76:0x0175->B:78:0x017d, LOOP_END, TryCatch #0 {Exception -> 0x01b7, blocks: (B:3:0x000e, B:6:0x0023, B:8:0x0029, B:10:0x002f, B:12:0x0048, B:14:0x0053, B:16:0x006f, B:18:0x0079, B:20:0x0092, B:22:0x009d, B:26:0x00a8, B:27:0x00ac, B:75:0x0171, B:76:0x0175, B:78:0x017d, B:79:0x0182, B:29:0x00b1, B:49:0x00f0, B:51:0x00f6, B:32:0x00ba, B:35:0x00c3, B:72:0x0168, B:74:0x016e, B:38:0x00cd, B:41:0x00d6, B:61:0x012c, B:63:0x0132, B:44:0x00df, B:66:0x013e, B:68:0x0144, B:47:0x00e8, B:53:0x0112, B:56:0x011b, B:59:0x0124, B:64:0x0138, B:70:0x0160, B:25:0x00a5, B:81:0x019e), top: B:97:0x000e }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00f6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x0144, please report this as an issue */
    private final Pair<Boolean, JSONObject> l(String str, JSONObject jSONObject) {
        String message;
        String strA;
        try {
            String filePath = jSONObject.optString(ImageEditeActivity.EXTRA_FILE_PATH);
            String flag = jSONObject.optString("flag", "r");
            a aVar = c;
            Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
            if (!aVar.c(filePath) && !aVar.b(filePath) && !aVar.a(filePath)) {
                return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + filePath));
            }
            Intrinsics.checkExpressionValueIsNotNull(flag, "flag");
            if (!a(flag)) {
                return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "invalid flag \"" + flag + Typography.quote));
            }
            String strC = c(filePath);
            if (strC.length() == 0) {
                return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + filePath));
            }
            File file = new File(strC);
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.exists()) {
                if (parentFile == null) {
                    return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + filePath));
                }
                parentFile.mkdirs();
            }
            switch (flag.hashCode()) {
                case 97:
                    if (flag.equals(bt.at)) {
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk);
                case 114:
                    if (flag.equals("r")) {
                        if (!file.exists()) {
                            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory \"" + filePath + Typography.quote));
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk2 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk2.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk2);
                case 119:
                    if (flag.equals("w")) {
                        if (file.exists()) {
                            FilesKt.writeBytes(file, new byte[0]);
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk3 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk3.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk3);
                case 3050:
                    if (flag.equals("a+")) {
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk4 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk4.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk4);
                case 3122:
                    if (flag.equals("as")) {
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk5 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk5.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk5);
                case 3127:
                    if (flag.equals("ax")) {
                        if (file.exists()) {
                            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "file already exists, open \"" + filePath + Typography.quote));
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk6 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk6.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk6);
                case 3577:
                    if (flag.equals("r+")) {
                        if (!file.exists()) {
                            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory \"" + filePath + Typography.quote));
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk7 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk7.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk7);
                case 3732:
                    if (flag.equals("w+")) {
                        if (file.exists()) {
                            FilesKt.writeBytes(file, new byte[0]);
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk8 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk8.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk8);
                case 3809:
                    if (flag.equals("wx")) {
                        if (file.exists()) {
                            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "file already exists, open \"" + filePath + Typography.quote));
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk9 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk9.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk9);
                case 96825:
                    if (flag.equals("as+")) {
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk10 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk10.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk10);
                case 96980:
                    if (flag.equals("ax+")) {
                        if (file.exists()) {
                            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "file already exists, open \"" + filePath + Typography.quote));
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk11 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk11.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk11);
                case 118122:
                    if (flag.equals("wx+")) {
                        if (file.exists()) {
                            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "file already exists, open \"" + filePath + Typography.quote));
                        }
                    }
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk12 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk12.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk12);
                default:
                    strA = a();
                    while (this.a.containsKey(strA)) {
                        strA = a();
                    }
                    this.a.put(strA, new b(this, flag, strC, filePath));
                    JSONObject jSONObjectApiOk13 = CallbackHandlerKt.apiOk(str);
                    jSONObjectApiOk13.put("fd", strA);
                    return TuplesKt.to(true, jSONObjectApiOk13);
            }
        } catch (Exception e) {
            if ((e instanceof IOException) && (message = e.getMessage()) != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "No space left on device", false, 2, (Object) null)) {
                return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "the maximum size of the file storage limit is exceeded"));
            }
            String message2 = e.getMessage();
            if (message2 == null) {
                message2 = "Unknown error";
            }
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, message2));
        }
    }

    private final Pair<Boolean, JSONObject> m(String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("fd");
        int iOptInt = jSONObject.optInt("arrayBufferLength");
        byte[] bArr = new byte[iOptInt];
        int iOptInt2 = jSONObject.optInt(TypedValues.CycleType.S_WAVE_OFFSET);
        int iOptInt3 = jSONObject.optInt("length");
        long jOptLong = jSONObject.optLong("position");
        b bVar = this.a.get(strOptString);
        int i = 0;
        if (bVar == null) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "bad file descriptor"));
        }
        Intrinsics.checkExpressionValueIsNotNull(bVar, "fdMap[fd] ?: return fals…t, \"bad file descriptor\")");
        if (iOptInt2 < 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "The value of \"offset\" is out of range."));
        }
        if (iOptInt3 < 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "The value of \"length\" is out of range."));
        }
        if (jOptLong < 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "The value of \"position\" is out of range."));
        }
        String strA = bVar.a();
        String strC = c(strA);
        if (strC.length() == 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "permission denied"));
        }
        File file = new File(strC);
        File parentFile = file.getParentFile();
        if (parentFile == null || !parentFile.exists()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory, read " + strA));
        }
        if (file.isDirectory()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "illegal operation on a directory, read \"" + strA + Typography.quote));
        }
        String strB = bVar.b();
        if ((!Intrinsics.areEqual(strB, "a+")) && (!Intrinsics.areEqual(strB, "ax+")) && (!Intrinsics.areEqual(strB, "as+")) && (!Intrinsics.areEqual(strB, "r+")) && (!Intrinsics.areEqual(strB, "r")) && (!Intrinsics.areEqual(strB, "w+")) && (!Intrinsics.areEqual(strB, "wx+"))) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "operation not permitted, read"));
        }
        if (iOptInt2 + iOptInt3 > iOptInt) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "The value of \"length\" or \"offset\" is out of range."));
        }
        try {
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
            RandomAccessFile randomAccessFileD = bVar.d();
            if (iOptInt3 == 0) {
                jSONObjectApiOk.putOpt("bytesRead", 0);
                jSONObjectApiOk.putOpt("base64", Base64.encodeToString(bArr, 2));
            } else {
                if (jSONObject.has("position") && randomAccessFileD != null) {
                    randomAccessFileD.seek(jOptLong);
                }
                int i2 = randomAccessFileD != null ? randomAccessFileD.read(bArr, iOptInt2, iOptInt3) : -1;
                if (i2 != -1) {
                    i = i2;
                }
                jSONObjectApiOk.putOpt("bytesRead", Integer.valueOf(i));
                jSONObjectApiOk.putOpt("base64", Base64.encodeToString(bArr, 2));
            }
            return TuplesKt.to(true, jSONObjectApiOk);
        } catch (Exception e) {
            e.printStackTrace();
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str));
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0033  */
    private final Pair<Boolean, JSONObject> n(String str, JSONObject jSONObject) throws JSONException {
        boolean z;
        String path = jSONObject.optString("path");
        String recursiveStr = jSONObject.optString("recursive", "");
        if (!Intrinsics.areEqual(recursiveStr, "false") && !Intrinsics.areEqual(recursiveStr, "null")) {
            Intrinsics.checkExpressionValueIsNotNull(recursiveStr, "recursiveStr");
            z = recursiveStr.length() != 0;
        }
        Intrinsics.checkExpressionValueIsNotNull(path, "path");
        JSONObject jSONObjectA = a(str, path, z);
        if (jSONObjectA != null) {
            return TuplesKt.to(true, jSONObjectA);
        }
        String strC = c(path);
        if (strC.length() == 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + path));
        }
        File file = new File(strC);
        if (!file.exists()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory " + path));
        }
        JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
        if (z && file.isDirectory()) {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("path", "/");
            jSONObject2.put("stats", d(strC));
            jSONArray.put(jSONObject2);
            JSONArray jSONArrayA = a(file, strC);
            int length = jSONArrayA.length();
            for (int i = 0; i < length; i++) {
                jSONArray.put(jSONArrayA.get(i));
            }
            jSONObjectApiOk.putOpt("stats", jSONArray);
        } else {
            jSONObjectApiOk.putOpt("stats", d(strC));
        }
        return TuplesKt.to(true, jSONObjectApiOk);
    }

    private final Pair<Boolean, JSONObject> o(String str, JSONObject jSONObject) {
        String message;
        String filePath = jSONObject.optString(ImageEditeActivity.EXTRA_FILE_PATH);
        long jOptLong = jSONObject.optLong("length");
        if (jOptLong < 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "illegal length \"" + jOptLong + Typography.quote));
        }
        a aVar = c;
        Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
        if (!aVar.c(filePath)) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + filePath));
        }
        String strC = c(filePath);
        if (strC.length() == 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "permission denied, open " + filePath));
        }
        File file = new File(strC);
        File parentFile = file.getParentFile();
        if (parentFile == null || !parentFile.exists()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + filePath));
        }
        if (!file.exists()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory, open " + filePath));
        }
        if (file.isDirectory()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "illegal operation on a directory, open \"" + filePath + Typography.quote));
        }
        try {
            if (file.length() < jOptLong) {
                FilesKt.appendBytes(file, new byte[(int) (jOptLong - file.length())]);
            } else {
                FilesKt.writeBytes(file, CollectionsKt.toByteArray(ArraysKt.take(FilesKt.readBytes(file), (int) jOptLong)));
            }
            return TuplesKt.to(true, CallbackHandlerKt.apiOk(str));
        } catch (Exception e) {
            e.printStackTrace();
            if ((e instanceof IOException) && (message = e.getMessage()) != null && StringsKt.contains$default((CharSequence) message, (CharSequence) "No space left on device", false, 2, (Object) null)) {
                return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "the maximum size of the file storage limit is exceeded"));
            }
            String message2 = e.getMessage();
            if (message2 == null) {
                message2 = "Unknown error";
            }
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, message2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0157  */
    /* JADX WARN: Code duplicated, block: B:64:0x0160  */
    /* JADX WARN: Code duplicated, block: B:66:0x0165  */
    /* JADX WARN: Code duplicated, block: B:88:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e5  */
    /* JADX WARN: Instruction removed from duplicated block: B:90:0x01e5, please report this as an issue */
    private final Pair<Boolean, JSONObject> p(String str, JSONObject jSONObject) {
        Charset charsetB;
        byte[] bytes;
        String strOptString = jSONObject.optString("fd");
        String data = jSONObject.optString("data");
        long jOptLong = jSONObject.optLong(TypedValues.CycleType.S_WAVE_OFFSET);
        long jOptLong2 = jSONObject.optLong("length");
        String encoding = jSONObject.optString(w9.n);
        long jOptLong3 = jSONObject.optLong("position");
        b bVar = this.a.get(strOptString);
        if (bVar == null) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "bad file descriptor"));
        }
        Intrinsics.checkExpressionValueIsNotNull(bVar, "fdMap[fd] ?: return fals…t, \"bad file descriptor\")");
        if (jOptLong < 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "The value of \"offset\" is out of range."));
        }
        if (jOptLong2 < 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "The value of \"length\" is out of range."));
        }
        if (jOptLong3 < 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "The value of \"position\" is out of range."));
        }
        String strA = bVar.a();
        if (!c.c(strA)) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "permission denied"));
        }
        String strC = c(strA);
        if (strC.length() == 0) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "permission denied"));
        }
        File file = new File(strC);
        File parentFile = file.getParentFile();
        if (parentFile == null || !parentFile.exists()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "no such file or directory, write " + strA));
        }
        if (file.isDirectory()) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "illegal operation on a directory, write \"" + strA + Typography.quote));
        }
        if (encoding != null) {
            int iHashCode = encoding.hashCode();
            if (iHashCode != -1396204209) {
                if (iHashCode != -1388966911) {
                    if (iHashCode == 103195 && encoding.equals("hex")) {
                        bytes = com.finogeeks.lib.applet.rest.c.a(data);
                    } else {
                        Intrinsics.checkExpressionValueIsNotNull(encoding, "encoding");
                        charsetB = b(encoding);
                        if (charsetB != null) {
                            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "invalid coding " + encoding));
                        }
                        Intrinsics.checkExpressionValueIsNotNull(data, "data");
                        if (data != null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }
                        bytes = data.getBytes(charsetB);
                        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                    }
                } else if (encoding.equals("binary")) {
                    byte[] fullByteArray = Base64.decode(data, 2);
                    if (fullByteArray.length <= jOptLong) {
                        return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "the value of \"offset\" is out of range"));
                    }
                    if (jOptLong2 <= 0) {
                        Intrinsics.checkExpressionValueIsNotNull(fullByteArray, "fullByteArray");
                        bytes = CollectionsKt.toByteArray(ArraysKt.drop(fullByteArray, (int) jOptLong));
                    } else {
                        if (((long) fullByteArray.length) - jOptLong < jOptLong2) {
                            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "the value of \"length\" is out of range"));
                        }
                        Intrinsics.checkExpressionValueIsNotNull(fullByteArray, "fullByteArray");
                        bytes = CollectionsKt.toByteArray(CollectionsKt.take(ArraysKt.drop(fullByteArray, (int) jOptLong), (int) jOptLong2));
                    }
                } else {
                    Intrinsics.checkExpressionValueIsNotNull(encoding, "encoding");
                    charsetB = b(encoding);
                    if (charsetB != null) {
                        return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "invalid coding " + encoding));
                    }
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    if (data != null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    bytes = data.getBytes(charsetB);
                    Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                }
            } else if (encoding.equals("base64")) {
                bytes = Base64.decode(data, 2);
            } else {
                Intrinsics.checkExpressionValueIsNotNull(encoding, "encoding");
                charsetB = b(encoding);
                if (charsetB != null) {
                    return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "invalid coding " + encoding));
                }
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                if (data != null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                bytes = data.getBytes(charsetB);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            }
        } else {
            Intrinsics.checkExpressionValueIsNotNull(encoding, "encoding");
            charsetB = b(encoding);
            if (charsetB != null) {
                return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "invalid coding " + encoding));
            }
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            if (data != null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            bytes = data.getBytes(charsetB);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        }
        if (Intrinsics.areEqual(bVar.b(), "r")) {
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str, "operation not permitted, write"));
        }
        try {
            RandomAccessFile randomAccessFileD = bVar.d();
            if (StringsKt.startsWith$default(bVar.b(), bt.at, false, 2, (Object) null)) {
                if (randomAccessFileD != null) {
                    randomAccessFileD.seek(file.length());
                }
            } else if (jSONObject.has("position") && randomAccessFileD != null) {
                randomAccessFileD.seek(jOptLong3);
            }
            if (randomAccessFileD != null) {
                randomAccessFileD.write(bytes);
            }
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
            jSONObjectApiOk.putOpt("bytesWritten", Integer.valueOf(bytes.length));
            return TuplesKt.to(true, jSONObjectApiOk);
        } catch (Exception e) {
            e.printStackTrace();
            return TuplesKt.to(false, CallbackHandlerKt.apiFail(str));
        }
    }

    public final void d(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairL = l(event, param);
        if (pairL.getFirst().booleanValue()) {
            callback.onSuccess(pairL.getSecond());
        } else {
            callback.onFail(pairL.getSecond());
        }
    }

    public final void e(String event, JSONObject param, ICallback callback) {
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

    public final void f(String event, JSONObject param, ICallback callback) throws JSONException {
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

    public final void g(String event, JSONObject param, ICallback callback) {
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

    public final void h(String event, JSONObject param, ICallback callback) {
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

    public final void c(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairK = k(event, param);
        if (pairK.getFirst().booleanValue()) {
            callback.onSuccess(pairK.getSecond());
        } else {
            callback.onFail(pairK.getSecond());
        }
    }

    private final String a() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= 15; i++) {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(Random.INSTANCE.nextInt(0, 61)));
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "randomDateSB.toString()");
        return string;
    }

    public final String d(String event, JSONObject param) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Pair<Boolean, JSONObject> pairL = l(event, param);
        JSONObject second = pairL.getSecond();
        if (second.has("fd")) {
            second.put("data", second.optString("fd"));
            second.remove("fd");
        }
        String string = pairL.getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    public final String e(String event, JSONObject param) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Pair<Boolean, JSONObject> pairM = m(event, param);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errMsg", pairM.getSecond().opt("errMsg"));
        JSONObject jSONObject2 = new JSONObject();
        if (pairM.getSecond().has("bytesRead")) {
            jSONObject2.put("bytesRead", pairM.getSecond().opt("bytesRead"));
        }
        if (pairM.getSecond().has("bytesRead")) {
            jSONObject2.put("base64", pairM.getSecond().opt("base64"));
        }
        if (!q.a(jSONObject2)) {
            jSONObject.put("data", jSONObject2);
        }
        String string = jSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "jsonObject.toString()");
        return string;
    }

    public final String f(String event, JSONObject param) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Pair<Boolean, JSONObject> pairN = n(event, param);
        JSONObject second = pairN.getSecond();
        if (second.has("stats")) {
            second.put("data", second.opt("stats"));
            second.remove("stats");
        }
        String string = pairN.getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    public final String g(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String string = o(event, param).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    public final String h(String event, JSONObject param) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        JSONObject second = p(event, param).getSecond();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errMsg", second.opt("errMsg"));
        second.remove("errMsg");
        if (!q.a(second)) {
            jSONObject.put("data", second);
        }
        String string = jSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "dataJsonObject.toString()");
        return string;
    }

    public final String c(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String string = k(event, param).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    public final void a(String event, JSONObject param, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairI = i(event, param);
        if (pairI.getFirst().booleanValue()) {
            callback.onSuccess(pairI.getSecond());
        } else {
            callback.onFail(pairI.getSecond());
        }
    }

    private final JSONObject d(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            StructStat structStatStat = Os.stat(str);
            jSONObject.putOpt("mode", Integer.valueOf(structStatStat.st_mode));
            jSONObject.putOpt("size", Long.valueOf(structStatStat.st_size));
            jSONObject.putOpt("lastAccessedTime", Long.valueOf(structStatStat.st_atime));
            jSONObject.putOpt("lastModifiedTime", Long.valueOf(structStatStat.st_mtime));
            File file = new File(str);
            jSONObject.putOpt("isFile", Boolean.valueOf(file.isFile()));
            jSONObject.putOpt("isDirectory", Boolean.valueOf(file.isDirectory()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public final String a(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        String string = i(event, param).getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    private final JSONObject a(String str, String str2, boolean z) {
        String strB;
        c cVar = c.b;
        try {
            String strA = d1.a(this.b, str2);
            String strA2 = d1.a(this.b.getL(), str2, this.b.getAppConfig());
            if (strA2 == null || (strB = d1.b(this.b, strA2)) == null) {
                return null;
            }
            Intrinsics.checkExpressionValueIsNotNull(strB, "StreamLoadUtil.getFtPkgP…ativePath) ?: return null");
            long jLastModified = new File(strB).lastModified() / ((long) 1000);
            JSONObject jSONObjectApiOk = CallbackHandlerKt.apiOk(str);
            JSONObject jSONObject = new JSONObject(strA);
            if (!jSONObject.has("files")) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("mode", 33060);
                jSONObject2.putOpt("size", jSONObject.opt("size"));
                jSONObject2.putOpt("lastAccessedTime", Long.valueOf(jLastModified));
                jSONObject2.putOpt("lastModifiedTime", Long.valueOf(jLastModified));
                jSONObject2.putOpt("isFile", true);
                jSONObject2.putOpt("isDirectory", false);
                jSONObjectApiOk.putOpt("stats", jSONObject2);
                return jSONObjectApiOk;
            }
            if (z) {
                jSONObjectApiOk.putOpt("stats", cVar.a(jSONObject, jLastModified));
            } else {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.putOpt("mode", 16676);
                jSONObject3.putOpt("size", 0);
                jSONObject3.putOpt("lastAccessedTime", Long.valueOf(jLastModified));
                jSONObject3.putOpt("lastModifiedTime", Long.valueOf(jLastModified));
                jSONObject3.putOpt("isFile", true);
                jSONObject3.putOpt("isDirectory", false);
                jSONObjectApiOk.putOpt("stats", jSONObject3);
            }
            return jSONObjectApiOk;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void b(String event, JSONObject param, ICallback callback) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        Pair<Boolean, JSONObject> pairJ = j(event, param);
        if (pairJ.getFirst().booleanValue()) {
            callback.onSuccess(pairJ.getSecond());
        } else {
            callback.onFail(pairJ.getSecond());
        }
    }

    public final String b(String event, JSONObject param) throws JSONException {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Pair<Boolean, JSONObject> pairJ = j(event, param);
        JSONObject second = pairJ.getSecond();
        if (second.has("stats")) {
            second.put("data", second.opt("stats"));
            second.remove("stats");
        }
        String string = pairJ.getSecond().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "resultPair.second.toString()");
        return string;
    }

    private final JSONArray a(File file, String str) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return jSONArray;
            }
            for (File childFile : fileArrListFiles) {
                Intrinsics.checkExpressionValueIsNotNull(childFile, "childFile");
                JSONArray jSONArrayA = a(childFile, str);
                int length = jSONArrayA.length();
                for (int i = 0; i < length; i++) {
                    jSONArray.put(jSONArrayA.get(i));
                }
            }
        } else {
            JSONObject jSONObject = new JSONObject();
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "absolutePath");
            int length2 = str.length() + 1;
            if (absolutePath != null) {
                String strSubstring = absolutePath.substring(length2);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                if (!StringsKt.startsWith$default(strSubstring, "/", false, 2, (Object) null)) {
                    strSubstring = "/" + strSubstring;
                }
                jSONObject.putOpt("path", strSubstring);
                jSONObject.putOpt("stats", d(absolutePath));
                jSONArray.put(jSONObject);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        }
        return jSONArray;
    }
}

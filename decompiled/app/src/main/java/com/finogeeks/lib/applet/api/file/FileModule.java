package com.finogeeks.lib.applet.api.file;

import android.content.Context;
import android.content.Intent;
import com.finogeeks.lib.applet.api.SyncApi;
import com.finogeeks.lib.applet.interfaces.ICallback;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.log.FLog;
import com.umeng.analytics.pro.bt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.b, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FileModule.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ \u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\r\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u0012J1\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/finogeeks/lib/applet/api/file/FileModule;", "Lcom/finogeeks/lib/applet/api/SyncApi;", "Lcom/finogeeks/lib/applet/main/host/Host;", "host", "<init>", "(Lcom/finogeeks/lib/applet/main/host/Host;)V", "", "", "apis", "()[Ljava/lang/String;", "event", "Lorg/json/JSONObject;", "param", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;", "Lcom/finogeeks/lib/applet/interfaces/ICallback;", "callback", "", "(Ljava/lang/String;Lorg/json/JSONObject;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;Lcom/finogeeks/lib/applet/interfaces/ICallback;)V", "Lcom/finogeeks/lib/applet/api/file/FileDescriptorHandler;", "fileDescriptorHandler$delegate", "Lkotlin/Lazy;", "getFileDescriptorHandler", "()Lcom/finogeeks/lib/applet/api/file/FileDescriptorHandler;", "fileDescriptorHandler", "Lcom/finogeeks/lib/applet/api/file/FileModuleHandler;", "fileModuleHandler$delegate", "getFileModuleHandler", "()Lcom/finogeeks/lib/applet/api/file/FileModuleHandler;", "fileModuleHandler", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class FileModule extends SyncApi {
    static final /* synthetic */ KProperty[] c = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FileModule.class), "fileModuleHandler", "getFileModuleHandler()Lcom/finogeeks/lib/applet/api/file/FileModuleHandler;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FileModule.class), "fileDescriptorHandler", "getFileDescriptorHandler()Lcom/finogeeks/lib/applet/api/file/FileDescriptorHandler;"))};
    private final Lazy a;
    private final Lazy b;

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.b$a */
    /* JADX INFO: compiled from: FileModule.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.b$b */
    /* JADX INFO: compiled from: FileModule.kt */
    static final class b extends Lambda implements Function0<FileDescriptorHandler> {
        final /* synthetic */ Host b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Host host) {
            super(0);
            this.b = host;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FileDescriptorHandler invoke() {
            return new FileDescriptorHandler(this.b);
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.api.l.b$c */
    /* JADX INFO: compiled from: FileModule.kt */
    static final class c extends Lambda implements Function0<FileModuleHandler> {
        final /* synthetic */ Host c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Host host) {
            super(0);
            this.c = host;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FileModuleHandler invoke() {
            Context context = FileModule.this.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            return new FileModuleHandler(context, this.c);
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileModule(Host host) {
        super(host.getL());
        Intrinsics.checkParameterIsNotNull(host, "host");
        this.a = LazyKt.lazy(new c(host));
        this.b = LazyKt.lazy(new b(host));
    }

    private final FileDescriptorHandler b() {
        Lazy lazy = this.b;
        KProperty kProperty = c[1];
        return (FileDescriptorHandler) lazy.getValue();
    }

    private final FileModuleHandler c() {
        Lazy lazy = this.a;
        KProperty kProperty = c[0];
        return (FileModuleHandler) lazy.getValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.api.SyncApi
    public String invoke(String event, JSONObject param) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        FLog.d$default("FileModule", "invoke(sync) event=" + event + " param=" + param, null, 4, null);
        switch (event.hashCode()) {
            case -1574561970:
                if (event.equals("unlinkSync")) {
                    return c().j(event, param);
                }
                return "";
            case -1528590803:
                if (event.equals("rmdirSync")) {
                    return c().h(event, param);
                }
                return "";
            case -1406345446:
                if (event.equals("writeSync")) {
                    return b().h(event, param);
                }
                return "";
            case -1251412231:
                if (event.equals("renameSync")) {
                    return c().g(event, param);
                }
                return "";
            case -1142033889:
                if (event.equals("accessSync")) {
                    return c().a(event, param);
                }
                return "";
            case -996417679:
                if (event.equals("appendFileSync")) {
                    return c().b(event, param);
                }
                return "";
            case -867553967:
                if (event.equals("readSync")) {
                    return b().e(event, param);
                }
                return "";
            case -799949100:
                if (event.equals("saveFileSync")) {
                    return c().i(event, param);
                }
                return "";
            case -734079374:
                if (event.equals("readdirSync")) {
                    return c().e(event, param);
                }
                return "";
            case -504659963:
                if (event.equals("openSync")) {
                    return b().d(event, param);
                }
                return "";
            case -482496333:
                if (event.equals("closeSync")) {
                    return b().a(event, param);
                }
                return "";
            case -271906454:
                if (event.equals("mkdirSync")) {
                    return c().d(event, param);
                }
                return "";
            case 675854625:
                if (event.equals("truncateSync")) {
                    return b().g(event, param);
                }
                return "";
            case 813518983:
                if (event.equals("ftruncateSync")) {
                    return b().c(event, param);
                }
                return "";
            case 1317686031:
                if (event.equals("statSync")) {
                    return b().f(event, param);
                }
                return "";
            case 1431909580:
                if (event.equals("copyFileSync")) {
                    return c().c(event, param);
                }
                return "";
            case 1640924533:
                if (event.equals("fstatSync")) {
                    return b().b(event, param);
                }
                return "";
            case 1713034038:
                if (event.equals("writeFileSync")) {
                    return c().k(event, param);
                }
                return "";
            case 2112368109:
                if (event.equals("readFileSync")) {
                    return c().f(event, param);
                }
                return "";
            default:
                return "";
        }
    }

    @Override // com.finogeeks.lib.applet.api.AbsApi, com.finogeeks.lib.applet.interfaces.ILifecycle
    public void onActivityResult(int requestCode, int resultCode, Intent data, ICallback callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        c().a(requestCode, resultCode, data, callback);
    }

    @Override // com.finogeeks.lib.applet.interfaces.IApi
    public String[] apis() {
        return new String[]{"saveFile", "removeSavedFile", "getFileInfo", "getSavedFileList", "getSavedFileInfo", "openDocument", "chooseFile", "fileToBase64", "writeFileSync", "writeFile", "readFileSync", "readFile", bt.Q, "accessSync", "appendFile", "appendFileSync", "mkdir", "mkdirSync", "rmdir", "rmdirSync", "rename", "renameSync", "copyFile", "copyFileSync", "readdir", "readdirSync", "readZipEntry", "saveFileSync", "saveFileToDisk", "unlink", "unlinkSync", "unzip", "open", "openSync", "close", "closeSync", "stat", "statSync", "fstat", "fstatSync", "truncate", "truncateSync", "ftruncate", "ftruncateSync", "write", "writeSync", "read", "readSync"};
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.finogeeks.lib.applet.api.SyncApi, com.finogeeks.lib.applet.interfaces.IApi
    public void invoke(String event, JSONObject param, ICallback callback) throws Throwable {
        Intrinsics.checkParameterIsNotNull(event, "event");
        Intrinsics.checkParameterIsNotNull(param, "param");
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        FLog.d$default("FileModule", "invoke(async) event=" + event + " param=" + param, null, 4, null);
        switch (event.hashCode()) {
            case -2139808842:
                if (event.equals("appendFile")) {
                    c().b(event, param, callback);
                    return;
                }
                break;
            case -2118744116:
                if (event.equals("ftruncate")) {
                    b().c(event, param, callback);
                    return;
                }
                break;
            case -2073025383:
                if (event.equals("saveFile")) {
                    c().m(event, param, callback);
                    return;
                }
                break;
            case -1995982721:
                if (event.equals("removeSavedFile")) {
                    c().j(event, param, callback);
                    return;
                }
                break;
            case -1851209669:
                if (event.equals("getSavedFileInfo")) {
                    c().b(param, callback);
                    return;
                }
                break;
            case -1851124693:
                if (event.equals("getSavedFileList")) {
                    c().a(callback);
                    return;
                }
                break;
            case -1600367225:
                if (event.equals("readZipEntry")) {
                    c().i(event, param, callback);
                    return;
                }
                break;
            case -1423461020:
                if (event.equals(bt.Q)) {
                    c().a(event, param, callback);
                    return;
                }
                break;
            case -1406748165:
                if (event.equals("writeFile")) {
                    c().q(event, param, callback);
                    return;
                }
                break;
            case -944934523:
                if (event.equals("openDocument")) {
                    c().c(param, callback);
                    return;
                }
                break;
            case -934594754:
                if (event.equals("rename")) {
                    c().k(event, param, callback);
                    return;
                }
                break;
            case -867956686:
                if (event.equals("readFile")) {
                    c().h(event, param, callback);
                    return;
                }
                break;
            case -840447469:
                if (event.equals("unlink")) {
                    c().o(event, param, callback);
                    return;
                }
                break;
            case -506374511:
                if (event.equals("copyFile")) {
                    c().d(event, param, callback);
                    return;
                }
                break;
            case 3417674:
                if (event.equals("open")) {
                    b().d(event, param, callback);
                    return;
                }
                break;
            case 3496342:
                if (event.equals("read")) {
                    b().e(event, param, callback);
                    return;
                }
                break;
            case 3540564:
                if (event.equals("stat")) {
                    b().f(event, param, callback);
                    return;
                }
                break;
            case 66213041:
                if (event.equals("saveFileToDisk")) {
                    c().n(event, param, callback);
                    return;
                }
                break;
            case 94756344:
                if (event.equals("close")) {
                    b().a(event, param, callback);
                    return;
                }
                break;
            case 97739706:
                if (event.equals("fstat")) {
                    b().b(event, param, callback);
                    return;
                }
                break;
            case 103950895:
                if (event.equals("mkdir")) {
                    c().f(event, param, callback);
                    return;
                }
                break;
            case 108628082:
                if (event.equals("rmdir")) {
                    c().l(event, param, callback);
                    return;
                }
                break;
            case 111449576:
                if (event.equals("unzip")) {
                    c().p(event, param, callback);
                    return;
                }
                break;
            case 113399775:
                if (event.equals("write")) {
                    b().h(event, param, callback);
                    return;
                }
                break;
            case 745778502:
                if (event.equals("fileToBase64")) {
                    c().a(param, callback);
                    return;
                }
                break;
            case 1080408887:
                if (event.equals("readdir")) {
                    c().g(event, param, callback);
                    return;
                }
                break;
            case 1342041536:
                if (event.equals("getFileInfo")) {
                    c().e(event, param, callback);
                    return;
                }
                break;
            case 1852984678:
                if (event.equals("truncate")) {
                    b().g(event, param, callback);
                    return;
                }
                break;
            case 2023226419:
                if (event.equals("chooseFile")) {
                    c().c(event, param, callback);
                    return;
                }
                break;
        }
        callback.onFail();
    }
}

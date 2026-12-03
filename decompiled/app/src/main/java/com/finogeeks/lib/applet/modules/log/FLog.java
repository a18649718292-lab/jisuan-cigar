package com.finogeeks.lib.applet.modules.log;

import android.content.Context;
import android.widget.Toast;
import com.finogeeks.lib.applet.R;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.modules.log_delegate.LogDelegateManager;
import com.finogeeks.lib.applet.utils.s;
import com.finogeeks.xlog.XLogLevel;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.io.FileFilter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FLog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J&\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J5\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aJ#\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001c2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020 J\u001e\u0010!\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\"\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0010H\u0002J&\u0010$\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J'\u0010%\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010&\u001a\u00020'H\u0000¢\u0006\u0002\b(J\u0006\u0010)\u001a\u00020\u0012J=\u0010*\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020\u00192\u0006\u0010/\u001a\u000200H\u0000¢\u0006\u0002\b1J&\u00102\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J&\u00103\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J!\u00104\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u00105\u001a\u00020\u0019H\u0000¢\u0006\u0002\b6R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/finogeeks/lib/applet/modules/log/FLog;", "", "()V", "LOG_DIR", "", "MAIN_PROCESS_PREFIX", "TAG_PREFIX", "delegate", "Lcom/finogeeks/lib/applet/modules/log/IFLog;", "fLogConfig", "Lcom/finogeeks/lib/applet/modules/log/FLogConfig;", "d", "", "tag", "content", "e", "", "exportLogFile", "", f.X, "Landroid/content/Context;", "appId", "date", "Ljava/util/Date;", "exportDir", "Ljava/io/File;", "exportLogFile$finapplet_release", "getLogFiles", "", "getLogFiles$finapplet_release", "(Ljava/lang/String;)[Ljava/io/File;", "getLogLevel", "Lcom/finogeeks/xlog/XLogLevel;", "getMsg", "getStackTraceString", "tr", bt.aA, "init", "finAppConfig", "Lcom/finogeeks/lib/applet/client/FinAppConfig;", "init$finapplet_release", "isEnableLog", "updateLogConfig", "enableLog", "enableXLogConsole", "logLevel", "logDir", "logMaxAliveSec", "", "updateLogConfig$finapplet_release", bt.aC, "w", "zipCurrentAppLogFile", "uploadZipFile", "zipCurrentAppLogFile$finapplet_release", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FLog {
    private static final String LOG_DIR = "fino_log";
    private static final String MAIN_PROCESS_PREFIX = "mainProcess";
    private static final String TAG_PREFIX = "miniprogram";
    private static IFLog delegate;
    public static final FLog INSTANCE = new FLog();
    private static FLogConfig fLogConfig = new FLogConfig();

    private FLog() {
    }

    @JvmStatic
    public static final void d(String str, String str2) {
        d$default(str, str2, null, 4, null);
    }

    @JvmStatic
    public static final void d(String tag, String content, Throwable e) {
        IFLog iFLog;
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        FLog fLog = INSTANCE;
        if (fLog.isEnableLog() && fLog.getLogLevel().compareTo(XLogLevel.LEVEL_DEBUG) <= 0) {
            String msg = fLog.getMsg(content, e);
            if (LogDelegateManager.d.a("D", tag, msg) || (iFLog = delegate) == null) {
                return;
            }
            iFLog.d("miniprogram:" + tag, msg);
        }
    }

    public static /* synthetic */ void d$default(String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        d(str, str2, th);
    }

    @JvmStatic
    public static final void e(String str, String str2) {
        e$default(str, str2, null, 4, null);
    }

    @JvmStatic
    public static final void e(String tag, String content, Throwable e) {
        IFLog iFLog;
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        FLog fLog = INSTANCE;
        if (fLog.isEnableLog() && fLog.getLogLevel().compareTo(XLogLevel.LEVEL_ERROR) <= 0) {
            String msg = fLog.getMsg(content, e);
            if (LogDelegateManager.d.a("E", tag, msg) || (iFLog = delegate) == null) {
                return;
            }
            iFLog.e("miniprogram:" + tag, msg);
        }
    }

    public static /* synthetic */ void e$default(String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        e(str, str2, th);
    }

    public static /* synthetic */ boolean exportLogFile$finapplet_release$default(FLog fLog, Context context, String str, Date date, File file, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            date = null;
        }
        return fLog.exportLogFile$finapplet_release(context, str, date, file);
    }

    public static /* synthetic */ File[] getLogFiles$finapplet_release$default(FLog fLog, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return fLog.getLogFiles$finapplet_release(str);
    }

    private final String getMsg(String content, Throwable e) {
        if (content == null) {
            content = "";
        }
        if (e == null) {
            return content;
        }
        return content + "\n" + getStackTraceString(e);
    }

    static /* synthetic */ String getMsg$default(FLog fLog, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        return fLog.getMsg(str, th);
    }

    private final String getStackTraceString(Throwable tr) {
        if (tr == null) {
            return "";
        }
        for (Throwable cause = tr; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        tr.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sw.toString()");
        return string;
    }

    @JvmStatic
    public static final void i(String str, String str2) {
        i$default(str, str2, null, 4, null);
    }

    @JvmStatic
    public static final void i(String tag, String content, Throwable e) {
        IFLog iFLog;
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        FLog fLog = INSTANCE;
        if (fLog.isEnableLog() && fLog.getLogLevel().compareTo(XLogLevel.LEVEL_INFO) <= 0) {
            String msg = fLog.getMsg(content, e);
            if (LogDelegateManager.d.a("I", tag, msg) || (iFLog = delegate) == null) {
                return;
            }
            iFLog.i("miniprogram:" + tag, msg);
        }
    }

    public static /* synthetic */ void i$default(String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        i(str, str2, th);
    }

    @JvmStatic
    public static final void v(String str, String str2) {
        v$default(str, str2, null, 4, null);
    }

    @JvmStatic
    public static final void v(String tag, String content, Throwable e) {
        IFLog iFLog;
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        FLog fLog = INSTANCE;
        if (fLog.isEnableLog() && fLog.getLogLevel().compareTo(XLogLevel.LEVEL_VERBOSE) <= 0) {
            String msg = fLog.getMsg(content, e);
            if (LogDelegateManager.d.a("V", tag, msg) || (iFLog = delegate) == null) {
                return;
            }
            iFLog.v("miniprogram:" + tag, msg);
        }
    }

    public static /* synthetic */ void v$default(String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        v(str, str2, th);
    }

    @JvmStatic
    public static final void w(String str, String str2) {
        w$default(str, str2, null, 4, null);
    }

    @JvmStatic
    public static final void w(String tag, String content, Throwable e) {
        IFLog iFLog;
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        FLog fLog = INSTANCE;
        if (fLog.isEnableLog() && fLog.getLogLevel().compareTo(XLogLevel.LEVEL_WARNING) <= 0) {
            String msg = fLog.getMsg(content, e);
            if (LogDelegateManager.d.a("W", tag, msg) || (iFLog = delegate) == null) {
                return;
            }
            iFLog.w("miniprogram:" + tag, msg);
        }
    }

    public static /* synthetic */ void w$default(String str, String str2, Throwable th, int i, Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        w(str, str2, th);
    }

    public static /* synthetic */ boolean zipCurrentAppLogFile$finapplet_release$default(FLog fLog, String str, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return fLog.zipCurrentAppLogFile$finapplet_release(str, file);
    }

    public final /* synthetic */ boolean exportLogFile$finapplet_release(Context context, final String appId, Date date, File exportDir) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(exportDir, "exportDir");
        try {
            String logPath = fLogConfig.getLogPath();
            if (logPath != null && logPath.length() != 0) {
                File file = new File(logPath);
                if (file.exists() && !file.isFile()) {
                    if (!exportDir.exists()) {
                        exportDir.mkdirs();
                    }
                    if (exportDir.isFile()) {
                        Toast.makeText(context, context.getString(R.string.fin_applet_output_dir_err), 0).show();
                        return false;
                    }
                    if (appId == null || appId.length() == 0) {
                        appId = MAIN_PROCESS_PREFIX;
                    }
                    if (date != null) {
                        File file2 = new File(file, appId + '_' + new SimpleDateFormat("yyyyMMdd", Locale.CHINA).format(date) + ".xlog");
                        if (!file2.exists()) {
                            return false;
                        }
                        File file3 = new File(exportDir, file2.getName());
                        if (file3.exists()) {
                            file3.delete();
                        }
                        FilesKt.copyTo$default(file2, file3, false, 0, 6, null);
                        return true;
                    }
                    File[] fileArrListFiles = file.listFiles(new FileFilter() { // from class: com.finogeeks.lib.applet.modules.log.FLog$exportLogFile$filterFileList$1
                        @Override // java.io.FileFilter
                        public final boolean accept(File file4) {
                            Intrinsics.checkExpressionValueIsNotNull(file4, "file");
                            String name = file4.getName();
                            Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
                            return StringsKt.startsWith$default(name, appId, false, 2, (Object) null);
                        }
                    });
                    if (fileArrListFiles == null) {
                        fileArrListFiles = new File[0];
                    }
                    if (fileArrListFiles.length == 0) {
                        return false;
                    }
                    for (File file4 : fileArrListFiles) {
                        Intrinsics.checkExpressionValueIsNotNull(file4, "file");
                        File file5 = new File(exportDir, file4.getName());
                        if (file5.exists()) {
                            file5.delete();
                        }
                        FilesKt.copyTo$default(file4, file5, false, 0, 6, null);
                    }
                    return true;
                }
                Toast.makeText(context, context.getString(R.string.fin_applet_log_dir_err), 0).show();
                return false;
            }
            Toast.makeText(context, context.getString(R.string.fin_applet_log_dir_err), 0).show();
        } catch (Exception unused) {
        }
        return false;
    }

    public final /* synthetic */ File[] getLogFiles$finapplet_release(final String appId) {
        try {
            String logPath = fLogConfig.getLogPath();
            if (logPath != null && logPath.length() != 0) {
                File file = new File(logPath);
                if (file.exists() && !file.isFile()) {
                    return file.listFiles(new FileFilter() { // from class: com.finogeeks.lib.applet.modules.log.FLog$getLogFiles$1
                        /* JADX WARN: Code duplicated, block: B:13:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Code duplicated, block: B:9:0x0024  */
                        @Override // java.io.FileFilter
                        public final boolean accept(File file2) {
                            String name;
                            String str = appId;
                            if (str == null || str.length() == 0) {
                                Intrinsics.checkExpressionValueIsNotNull(file2, "file");
                                name = file2.getName();
                                Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
                                if (StringsKt.startsWith$default(name, "mainProcess", false, 2, (Object) null)) {
                                    return false;
                                }
                            } else {
                                Intrinsics.checkExpressionValueIsNotNull(file2, "file");
                                String name2 = file2.getName();
                                Intrinsics.checkExpressionValueIsNotNull(name2, "file.name");
                                if (!StringsKt.startsWith$default(name2, appId, false, 2, (Object) null)) {
                                    Intrinsics.checkExpressionValueIsNotNull(file2, "file");
                                    name = file2.getName();
                                    Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
                                    if (StringsKt.startsWith$default(name, "mainProcess", false, 2, (Object) null)) {
                                        return false;
                                    }
                                }
                            }
                            return true;
                        }
                    });
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final XLogLevel getLogLevel() {
        return fLogConfig.getLogLevel();
    }

    public final /* synthetic */ void init$finapplet_release(Context context, String appId, FinAppConfig finAppConfig) {
        boolean zInit;
        IFLog fLogImpl;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(finAppConfig, "finAppConfig");
        fLogConfig.setAppId(appId);
        fLogConfig.setEnableLog(finAppConfig.isEnableLog());
        fLogConfig.setEnableXLogConsole(finAppConfig.isEnableXLogConsole());
        FLogConfig fLogConfig2 = fLogConfig;
        XLogLevel logLevel = finAppConfig.getLogLevel();
        Intrinsics.checkExpressionValueIsNotNull(logLevel, "finAppConfig.logLevel");
        fLogConfig2.setLogLevel(logLevel);
        String xLogDir = finAppConfig.getXLogDir();
        FLogConfig fLogConfig3 = fLogConfig;
        if (xLogDir == null || xLogDir.length() == 0) {
            xLogDir = new File(context.getFilesDir(), LOG_DIR).getAbsolutePath();
        }
        fLogConfig3.setLogPath(xLogDir);
        fLogConfig.setLogMaxAliveSec(finAppConfig.getLogMaxAliveSec());
        if (delegate == null) {
            try {
                Object objNewInstance = Class.forName("com.finogeeks.mop.xlog.FLogXLogImpl").newInstance();
                if (objNewInstance == null) {
                    throw new TypeCastException("null cannot be cast to non-null type com.finogeeks.lib.applet.modules.log.IFLog");
                }
                fLogImpl = (IFLog) objNewInstance;
                delegate = fLogImpl;
            } catch (Exception unused) {
                fLogImpl = new FLogImpl();
            }
        }
        IFLog iFLog = delegate;
        if (iFLog != null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkExpressionValueIsNotNull(applicationContext, "context.applicationContext");
            zInit = iFLog.init(applicationContext, fLogConfig);
        } else {
            zInit = false;
        }
        if ((delegate instanceof FLogImpl) || zInit) {
            return;
        }
        FLogImpl fLogImpl2 = new FLogImpl();
        delegate = fLogImpl2;
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext2, "context.applicationContext");
        fLogImpl2.init(applicationContext2, fLogConfig);
        w$default("Flog", context.getString(R.string.fin_xlog_downgrade), null, 4, null);
    }

    public final boolean isEnableLog() {
        return fLogConfig.getEnableLog();
    }

    public final /* synthetic */ void updateLogConfig$finapplet_release(Context context, boolean enableLog, boolean enableXLogConsole, XLogLevel logLevel, File logDir, long logMaxAliveSec) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(logLevel, "logLevel");
        Intrinsics.checkParameterIsNotNull(logDir, "logDir");
        fLogConfig.setEnableLog(enableLog);
        fLogConfig.setEnableXLogConsole(enableXLogConsole);
        fLogConfig.setLogLevel(logLevel);
        fLogConfig.setLogPath(logDir.getAbsolutePath());
        fLogConfig.setLogMaxAliveSec(logMaxAliveSec);
        IFLog iFLog = delegate;
        if (iFLog != null) {
            iFLog.updateConfig(context, fLogConfig);
        }
    }

    public final /* synthetic */ boolean zipCurrentAppLogFile$finapplet_release(String appId, File uploadZipFile) {
        Intrinsics.checkParameterIsNotNull(uploadZipFile, "uploadZipFile");
        try {
            File[] logFiles$finapplet_release = getLogFiles$finapplet_release(appId);
            if (logFiles$finapplet_release != null && logFiles$finapplet_release.length != 0) {
                return s.a(uploadZipFile, logFiles$finapplet_release);
            }
        } catch (Exception unused) {
        }
        return false;
    }
}

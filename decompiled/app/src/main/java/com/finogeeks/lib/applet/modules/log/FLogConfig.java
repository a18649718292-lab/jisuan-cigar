package com.finogeeks.lib.applet.modules.log;

import com.finogeeks.xlog.XLogLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FLogConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006!"}, d2 = {"Lcom/finogeeks/lib/applet/modules/log/FLogConfig;", "", "()V", "appId", "", "getAppId", "()Ljava/lang/String;", "setAppId", "(Ljava/lang/String;)V", "enableLog", "", "getEnableLog", "()Z", "setEnableLog", "(Z)V", "enableXLogConsole", "getEnableXLogConsole", "setEnableXLogConsole", "logLevel", "Lcom/finogeeks/xlog/XLogLevel;", "getLogLevel", "()Lcom/finogeeks/xlog/XLogLevel;", "setLogLevel", "(Lcom/finogeeks/xlog/XLogLevel;)V", "logMaxAliveSec", "", "getLogMaxAliveSec", "()J", "setLogMaxAliveSec", "(J)V", "logPath", "getLogPath", "setLogPath", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FLogConfig {
    private String appId;
    private boolean enableLog;
    private boolean enableXLogConsole = true;
    private XLogLevel logLevel = XLogLevel.LEVEL_NONE;
    private long logMaxAliveSec;
    private String logPath;

    public final String getAppId() {
        return this.appId;
    }

    public final boolean getEnableLog() {
        return this.enableLog;
    }

    public final boolean getEnableXLogConsole() {
        return this.enableXLogConsole;
    }

    public final XLogLevel getLogLevel() {
        return this.logLevel;
    }

    public final long getLogMaxAliveSec() {
        return this.logMaxAliveSec;
    }

    public final String getLogPath() {
        return this.logPath;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setEnableLog(boolean z) {
        this.enableLog = z;
    }

    public final void setEnableXLogConsole(boolean z) {
        this.enableXLogConsole = z;
    }

    public final void setLogLevel(XLogLevel xLogLevel) {
        Intrinsics.checkParameterIsNotNull(xLogLevel, "<set-?>");
        this.logLevel = xLogLevel;
    }

    public final void setLogMaxAliveSec(long j) {
        this.logMaxAliveSec = j;
    }

    public final void setLogPath(String str) {
        this.logPath = str;
    }
}

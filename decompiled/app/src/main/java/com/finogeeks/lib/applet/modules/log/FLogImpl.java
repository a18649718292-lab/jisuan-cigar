package com.finogeeks.lib.applet.modules.log;

import android.content.Context;
import android.util.Log;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FLogImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/modules/log/FLogImpl;", "Lcom/finogeeks/lib/applet/modules/log/IFLog;", "()V", "d", "", "tag", "", "content", "e", bt.aA, "init", "", f.X, "Landroid/content/Context;", "fLogConfig", "Lcom/finogeeks/lib/applet/modules/log/FLogConfig;", "updateConfig", bt.aC, "w", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FLogImpl implements IFLog {
    @Override // com.finogeeks.lib.applet.modules.log.IFLog
    public void d(String tag, String content) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        if (content == null || content.length() == 0) {
            return;
        }
        Log.d(tag, content);
    }

    @Override // com.finogeeks.lib.applet.modules.log.IFLog
    public void e(String tag, String content) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        if (content == null || content.length() == 0) {
            return;
        }
        Log.e(tag, content);
    }

    @Override // com.finogeeks.lib.applet.modules.log.IFLog
    public void i(String tag, String content) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        if (content == null || content.length() == 0) {
            return;
        }
        Log.i(tag, content);
    }

    @Override // com.finogeeks.lib.applet.modules.log.IFLog
    public boolean init(Context context, FLogConfig fLogConfig) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(fLogConfig, "fLogConfig");
        return true;
    }

    @Override // com.finogeeks.lib.applet.modules.log.IFLog
    public void updateConfig(Context context, FLogConfig fLogConfig) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(fLogConfig, "fLogConfig");
    }

    @Override // com.finogeeks.lib.applet.modules.log.IFLog
    public void v(String tag, String content) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        if (content == null || content.length() == 0) {
            return;
        }
        Log.v(tag, content);
    }

    @Override // com.finogeeks.lib.applet.modules.log.IFLog
    public void w(String tag, String content) {
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        if (content == null || content.length() == 0) {
            return;
        }
        Log.w(tag, content);
    }
}

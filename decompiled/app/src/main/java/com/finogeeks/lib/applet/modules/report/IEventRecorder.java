package com.finogeeks.lib.applet.modules.report;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.db.entity.ReportEvent;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.e, reason: from Kotlin metadata */
/* JADX INFO: compiled from: IEventRecorder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\bf\u0018\u00002\u00020\u0001:\u0002EFJ\u001f\u0010\u0002\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0004H&¢\u0006\u0002\u0010\u0007J\u001e\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH&J \u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H&Jy\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u0010!J\u0081\u0001\u0010\"\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u0010&J\u0081\u0001\u0010'\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u0010+Jy\u0010,\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u0010.Ji\u0010/\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u00100Ji\u00101\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u00100Ji\u00102\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u00100J\u0089\u0001\u00103\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u00104\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\n2\u0006\u0010*\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u00106Jq\u00107\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u00108Jq\u00109\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u0010;Ji\u0010<\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u00100J\u0081\u0001\u0010=\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u0010@J\u0081\u0001\u0010A\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u0010@Jy\u0010C\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u0010!Jq\u0010D\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00102\b\b\u0002\u0010\u001f\u001a\u00020 H&¢\u0006\u0002\u00108¨\u0006G"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/IEventRecorder;", "", "addCallback", "", "T", "Lcom/finogeeks/lib/applet/modules/report/IEventRecorder$ICallback;", "callback", "(Lcom/finogeeks/lib/applet/modules/report/IEventRecorder$ICallback;)V", "delete", "apiServer", "", com.umeng.analytics.pro.f.ax, "", "Lcom/finogeeks/lib/applet/db/entity/ReportEvent;", "loadStoreEvents", "limit", "", "recordAccessExceptionEvent", "appletId", "appletVersion", "appletSequence", "isGrayVersion", "", "frameworkVersion", "organId", "apiUrl", ImagesContract.URL, "desc", "timestamp", "", TypedValues.TransitionType.S_FROM, "behavior", "Lcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordApmMonitorEvent", "eventType", "eventName", "payload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletCloseEvent", "openTime", "closeTime", "path", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletHideEvent", "duration", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletLaunchEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletShareEvent", "recordAppletShowEvent", "recordAppletStartEvent", "launchDuration", "startType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletStartFailEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordCustomDataEvent", "customData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordElementClickEvent", "recordPageHideEvent", "pageId", "pagePath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordPageLoadEvent", "loadDuration", "recordPageShowEvent", "recordSandboxCrashEvent", "ICallback", "RecordBehavior", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface IEventRecorder {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.e$b */
    /* JADX INFO: compiled from: IEventRecorder.kt */
    public interface b {
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.e$c */
    /* JADX INFO: compiled from: IEventRecorder.kt */
    public enum c {
        DEFAULT,
        DIRECT,
        APPLET_RUNNING_DEFAULT_OR_DIRECT
    }

    List<ReportEvent> a(String str, int i);

    <T extends b> void a(T t);

    void a(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, int i, c cVar);

    void a(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, long j2, long j3, String str6, int i, c cVar);

    void a(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, long j2, String str6, int i, c cVar);

    void a(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, String str6, int i, c cVar);

    void a(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, String str6, long j2, String str7, String str8, int i, c cVar);

    void a(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, long j, int i, c cVar);

    void a(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, String str7, long j, int i, c cVar);

    void a(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, String str7, long j, long j2, int i, c cVar);

    void a(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, String str7, long j, String str8, int i, c cVar);

    void a(String str, List<? extends ReportEvent> list);

    void b(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, int i, c cVar);

    void b(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, long j, int i, c cVar);

    void b(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, String str7, long j, int i, c cVar);

    void b(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, String str7, long j, long j2, int i, c cVar);

    void c(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, int i, c cVar);

    void d(String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, int i, c cVar);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.e$a */
    /* JADX INFO: compiled from: IEventRecorder.kt */
    public static final class a {
        public static /* synthetic */ void a(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, int i, c cVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAppletLaunchEvent");
            }
            iEventRecorder.c(str, str2, num, bool, str3, str4, str5, j, i, (i2 & 512) != 0 ? c.DEFAULT : cVar);
        }

        public static /* synthetic */ void b(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, int i, c cVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAppletShareEvent");
            }
            iEventRecorder.b(str, str2, num, bool, str3, str4, str5, j, i, (i2 & 512) != 0 ? c.DEFAULT : cVar);
        }

        public static /* synthetic */ void c(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, int i, c cVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAppletShowEvent");
            }
            iEventRecorder.a(str, str2, num, bool, str3, str4, str5, j, i, (i2 & 512) != 0 ? c.DEFAULT : cVar);
        }

        public static /* synthetic */ void d(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, int i, c cVar, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordElementClickEvent");
            }
            iEventRecorder.d(str, str2, num, bool, str3, str4, str5, j, i, (i2 & 512) != 0 ? c.DEFAULT : cVar);
        }

        public static /* synthetic */ void a(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, long j2, String str6, int i, c cVar, int i2, Object obj) {
            if (obj == null) {
                iEventRecorder.a(str, str2, num, bool, str3, str4, str5, j, j2, str6, i, (i2 & 2048) != 0 ? c.DEFAULT : cVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAppletHideEvent");
        }

        public static /* synthetic */ void b(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, String str7, long j, long j2, int i, c cVar, int i2, Object obj) {
            if (obj == null) {
                iEventRecorder.a(str, str2, num, bool, str3, str4, str5, str6, str7, j, j2, i, (i2 & 4096) != 0 ? c.DEFAULT : cVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordPageLoadEvent");
        }

        public static /* synthetic */ void a(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, String str6, long j2, String str7, String str8, int i, c cVar, int i2, Object obj) {
            if (obj == null) {
                iEventRecorder.a(str, str2, num, bool, str3, str4, str5, j, str6, j2, str7, str8, i, (i2 & 8192) != 0 ? c.DEFAULT : cVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAppletStartEvent");
        }

        public static /* synthetic */ void a(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, long j, int i, c cVar, int i2, Object obj) {
            if (obj == null) {
                iEventRecorder.a(str, str2, num, bool, str3, str4, str5, str6, j, i, (i2 & 1024) != 0 ? c.DEFAULT : cVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAppletStartFailEvent");
        }

        public static /* synthetic */ void a(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, long j2, long j3, String str6, int i, c cVar, int i2, Object obj) {
            if (obj == null) {
                iEventRecorder.a(str, str2, num, bool, str3, str4, str5, j, j2, j3, str6, i, (i2 & 4096) != 0 ? c.DEFAULT : cVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordAppletCloseEvent");
        }

        public static /* synthetic */ void a(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, String str7, long j, int i, c cVar, int i2, Object obj) {
            if (obj == null) {
                iEventRecorder.a(str, str2, num, bool, str3, str4, str5, str6, str7, j, i, (i2 & 2048) != 0 ? c.DEFAULT : cVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordPageShowEvent");
        }

        public static /* synthetic */ void a(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, String str7, long j, long j2, int i, c cVar, int i2, Object obj) {
            if (obj == null) {
                iEventRecorder.b(str, str2, num, bool, str3, str4, str5, str6, str7, j, j2, i, (i2 & 4096) != 0 ? c.DEFAULT : cVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordPageHideEvent");
        }

        public static /* synthetic */ void a(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, String str6, String str7, long j, String str8, int i, c cVar, int i2, Object obj) {
            if (obj == null) {
                iEventRecorder.a(str, str2, num, bool, str3, str4, str5, str6, str7, j, str8, i, (i2 & 4096) != 0 ? c.DEFAULT : cVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordApmMonitorEvent");
        }

        public static /* synthetic */ void a(IEventRecorder iEventRecorder, String str, String str2, Integer num, Boolean bool, String str3, String str4, String str5, long j, String str6, int i, c cVar, int i2, Object obj) {
            if (obj == null) {
                iEventRecorder.a(str, str2, num, bool, str3, str4, str5, j, str6, i, (i2 & 1024) != 0 ? c.DEFAULT : cVar);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordCustomDataEvent");
        }
    }
}

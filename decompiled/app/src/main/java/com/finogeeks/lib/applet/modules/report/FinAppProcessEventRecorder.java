package com.finogeeks.lib.applet.modules.report;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.db.entity.ReportEvent;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.report.model.AccessExceptionEvent;
import com.finogeeks.lib.applet.modules.report.model.AccessExceptionEventPayload;
import com.finogeeks.lib.applet.modules.report.model.ApmMonitorEvent;
import com.finogeeks.lib.applet.modules.report.model.AppletCloseEvent;
import com.finogeeks.lib.applet.modules.report.model.AppletCloseEventPayload;
import com.finogeeks.lib.applet.modules.report.model.AppletCustomEvent;
import com.finogeeks.lib.applet.modules.report.model.AppletHideEvent;
import com.finogeeks.lib.applet.modules.report.model.AppletHideEventPayload;
import com.finogeeks.lib.applet.modules.report.model.AppletLaunchEvent;
import com.finogeeks.lib.applet.modules.report.model.AppletShareEvent;
import com.finogeeks.lib.applet.modules.report.model.AppletShowEvent;
import com.finogeeks.lib.applet.modules.report.model.AppletStartEvent;
import com.finogeeks.lib.applet.modules.report.model.AppletStartEventPayload;
import com.finogeeks.lib.applet.modules.report.model.AppletStartFailEvent;
import com.finogeeks.lib.applet.modules.report.model.AppletStartFailEventPayload;
import com.finogeeks.lib.applet.modules.report.model.ElementClickEvent;
import com.finogeeks.lib.applet.modules.report.model.Event;
import com.finogeeks.lib.applet.modules.report.model.EventPayload;
import com.finogeeks.lib.applet.modules.report.model.PageHideEvent;
import com.finogeeks.lib.applet.modules.report.model.PageHideEventPayload;
import com.finogeeks.lib.applet.modules.report.model.PageLoadEvent;
import com.finogeeks.lib.applet.modules.report.model.PageLoadEventPayload;
import com.finogeeks.lib.applet.modules.report.model.PageShowEvent;
import com.finogeeks.lib.applet.modules.report.model.PageShowEventPayload;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.JsonObject;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d, reason: from Kotlin metadata */
/* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\u0003\u001a\u00020\u0004\"\b\b\u0000\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u0002H\u0005H\u0016¢\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J1\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0002\b\u0016H\u0002J \u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016Jw\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u0010*J\u007f\u0010+\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u0010/J\u007f\u00100\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020&2\u0006\u00103\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u00104Jw\u00105\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u00106\u001a\u00020&2\u0006\u00103\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u00107Jg\u00108\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u00109Jg\u0010:\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u00109Jg\u0010;\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u00109J\u0087\u0001\u0010<\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020&2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010>\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u0010?Jo\u0010@\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u0010AJo\u0010B\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010C\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u0010DJg\u0010E\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u00109J\u001c\u0010F\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010G\u001a\u0006\u0012\u0002\b\u00030HH\u0002J\u007f\u0010I\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u00106\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u0010LJ\u007f\u0010M\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010N\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u0010LJw\u0010O\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u0010*Jo\u0010P\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0016¢\u0006\u0002\u0010A¨\u0006Q"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/FinAppProcessEventRecorder;", "Lcom/finogeeks/lib/applet/modules/report/AbsEventRecorder;", "()V", "addCallback", "", "T", "Lcom/finogeeks/lib/applet/modules/report/IEventRecorder$ICallback;", "callback", "(Lcom/finogeeks/lib/applet/modules/report/IEventRecorder$ICallback;)V", "delete", "apiServer", "", com.umeng.analytics.pro.f.ax, "", "Lcom/finogeeks/lib/applet/db/entity/ReportEvent;", "invokeAidlServerApi", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", WiseOpenHianalyticsData.UNION_API_NAME, "invoke", "Lkotlin/Function1;", "Lcom/finogeeks/lib/applet/ipc/IFinAppAidlServer;", "Lkotlin/ExtensionFunctionType;", "loadStoreEvents", "limit", "", "recordAccessExceptionEvent", "appletId", "appletVersion", "appletSequence", "isGrayVersion", "", "frameworkVersion", "organId", "apiUrl", ImagesContract.URL, "desc", "timestamp", "", TypedValues.TransitionType.S_FROM, "behavior", "Lcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordApmMonitorEvent", "eventType", "eventName", "payload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletCloseEvent", "openTime", "closeTime", "path", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletHideEvent", "duration", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletLaunchEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletShareEvent", "recordAppletShowEvent", "recordAppletStartEvent", "launchDuration", "startType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletStartFailEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordCustomDataEvent", "customData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordElementClickEvent", "recordEvent", "event", "Lcom/finogeeks/lib/applet/modules/report/model/Event;", "recordPageHideEvent", "pageId", "pagePath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordPageLoadEvent", "loadDuration", "recordPageShowEvent", "recordSandboxCrashEvent", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class FinAppProcessEventRecorder extends AbsEventRecorder {

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$a */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class a extends Lambda implements Function1 {
        final /* synthetic */ Function1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1) {
            super(1);
            this.b = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            try {
                this.b.invoke(receiver);
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$a0 */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class a0 extends Lambda implements Function2<Host, Event<?>, Unit> {
        a0() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$b */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class b extends Lambda implements Function2<Host, Event<?>, Unit> {
        b() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$b0 */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class b0 extends Lambda implements Function2<Host, Event<?>, Unit> {
        b0() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$c */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class c extends Lambda implements Function2<Host, Event<?>, Unit> {
        c() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$c0 */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class c0 extends Lambda implements Function2<Host, Event<?>, Unit> {
        c0() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$d */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class d extends Lambda implements Function2<Host, Event<?>, Unit> {
        d() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$e */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class e extends Lambda implements Function2<Host, Event<?>, Unit> {
        e() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$f */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class f extends Lambda implements Function2<Host, Event<?>, Unit> {
        f() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$g */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class g extends Lambda implements Function2<Host, Event<?>, Unit> {
        g() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$h */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class h extends Lambda implements Function2<Host, Event<?>, Unit> {
        h() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$i */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class i extends Lambda implements Function2<Host, Event<?>, Unit> {
        i() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$j */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class j extends Lambda implements Function2<Host, Event<?>, Unit> {
        j() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$k */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class k extends Lambda implements Function2<Host, Event<?>, Unit> {
        k() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$l */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class l extends Lambda implements Function2<Host, Event<?>, Unit> {
        l() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "host");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            FinAppProcessEventRecorder.this.a(host, someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$m */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class m extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.b(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), ((PageHideEvent) this.b).getPayload().getPage_id(), ((PageHideEvent) this.b).getPayload().getPath(), this.b.getTimestamp(), ((PageHideEvent) this.b).getPayload().getDuration(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$n */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class n extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.a(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), ((PageLoadEvent) this.b).getPayload().getPage_id(), ((PageLoadEvent) this.b).getPayload().getPath(), this.b.getTimestamp(), ((PageLoadEvent) this.b).getPayload().getLoad_time(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$o */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class o extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.a(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), ((AccessExceptionEvent) this.b).getPayload().getUrl(), ((AccessExceptionEvent) this.b).getPayload().getEvent_desc(), this.b.getTimestamp(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$p */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class p extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.a(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), this.b.getEvent_type(), this.b.getEvent_name(), this.b.getTimestamp(), ((ApmMonitorEvent) this.b).getPayload().toString(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$q */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class q extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.a(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), this.b.getTimestamp(), ((AppletCustomEvent) this.b).getCustom_data().toString(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$r */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class r extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.b(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), this.b.getTimestamp(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$s */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class s extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.a(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), this.b.getTimestamp(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$t */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class t extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.a(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), this.b.getTimestamp(), ((AppletHideEvent) this.b).getPayload().getDuration(), ((AppletHideEvent) this.b).getPayload().getPath(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$u */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class u extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.a(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), ((AppletStartEvent) this.b).getPayload().getLoad_time(), ((AppletStartEvent) this.b).getPayload().getEvent_desc(), this.b.getTimestamp(), ((AppletStartEvent) this.b).getPayload().getOpen_type(), ((AppletStartEvent) this.b).getPayload().getPath(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$v */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class v extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.a(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), ((AppletStartFailEvent) this.b).getPayload().getEvent_desc(), this.b.getTimestamp(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$w */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class w extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.a(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), this.b.getTimestamp(), ((AppletCloseEvent) this.b).getPayload().getOpen_time(), ((AppletCloseEvent) this.b).getPayload().getClose_time(), ((AppletCloseEvent) this.b).getPayload().getPath(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$x */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class x extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.d(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), this.b.getTimestamp(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$y */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class y extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.c(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), this.b.getTimestamp(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.d$z */
    /* JADX INFO: compiled from: FinAppProcessEventRecorder.kt */
    static final class z extends Lambda implements Function1<com.finogeeks.lib.applet.ipc.h, Unit> {
        final /* synthetic */ Event b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(Event event) {
            super(1);
            this.b = event;
        }

        public final void a(com.finogeeks.lib.applet.ipc.h receiver) {
            Intrinsics.checkParameterIsNotNull(receiver, "$receiver");
            String applet_id = this.b.getApplet_id();
            String applet_ver = this.b.getApplet_ver();
            Integer applet_sequence = this.b.getApplet_sequence();
            String strValueOf = applet_sequence != null ? String.valueOf(applet_sequence.intValue()) : null;
            Boolean is_gray = this.b.getIs_gray();
            receiver.b(applet_id, applet_ver, strValueOf, is_gray != null ? String.valueOf(is_gray.booleanValue()) : null, this.b.getBasic_pack_version(), this.b.getOrgan_id(), this.b.getApi_url(), ((PageShowEvent) this.b).getPayload().getPage_id(), ((PageShowEvent) this.b).getPayload().getPath(), this.b.getTimestamp(), this.b.getFrom());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.finogeeks.lib.applet.ipc.h hVar) {
            a(hVar);
            return Unit.INSTANCE;
        }
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public List<ReportEvent> a(String apiServer, int i2) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        return null;
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public <T extends IEventRecorder.b> void a(T callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String apiServer, List<? extends ReportEvent> events) {
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(events, "events");
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void b(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j2, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new AppletShareEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new EventPayload(), i2), new g());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void b(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String desc, long j2, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void c(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j2, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new AppletLaunchEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new EventPayload(), i2), new f());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void d(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j2, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new ElementClickEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new EventPayload(), i2), new l());
    }

    private final void a(Host host, String str, Function1<? super com.finogeeks.lib.applet.ipc.h, Unit> function1) {
        host.a(str, new a(function1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Host host, Event<?> event) {
        if (event instanceof AppletLaunchEvent) {
            a(host, "recordAppletLaunchEvent", new r(event));
            return;
        }
        if (event instanceof AppletShowEvent) {
            a(host, "recordAppletShowEvent", new s(event));
            return;
        }
        if (event instanceof AppletHideEvent) {
            a(host, "recordAppletHideEvent", new t(event));
            return;
        }
        if (event instanceof AppletStartEvent) {
            a(host, "recordAppletStartEvent", new u(event));
            return;
        }
        if (event instanceof AppletStartFailEvent) {
            a(host, "recordAppletStartFailEvent", new v(event));
            return;
        }
        if (event instanceof AppletCloseEvent) {
            a(host, "recordAppletCloseEvent", new w(event));
            return;
        }
        if (event instanceof AppletShareEvent) {
            a(host, "recordAppletShareEvent", new x(event));
            return;
        }
        if (event instanceof ElementClickEvent) {
            a(host, "recordElementClickEvent", new y(event));
            return;
        }
        if (event instanceof PageShowEvent) {
            a(host, "recordPageShowEvent", new z(event));
            return;
        }
        if (event instanceof PageHideEvent) {
            a(host, "recordPageHideEvent", new m(event));
            return;
        }
        if (event instanceof PageLoadEvent) {
            a(host, "recordPageLoadEvent", new n(event));
            return;
        }
        if (event instanceof AccessExceptionEvent) {
            a(host, "recordAccessExceptionEvent", new o(event));
        } else if (event instanceof ApmMonitorEvent) {
            a(host, "recordApmMonitorEvent", new p(event));
        } else if (event instanceof AppletCustomEvent) {
            a(host, "recordCustomDataEvent", new q(event));
        }
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void b(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String pageId, String pagePath, long j2, long j3, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(pageId, "pageId");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new PageHideEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new PageHideEventPayload(pageId, j3, pagePath), i2), new a0());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void b(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String url, String desc, long j2, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new AccessExceptionEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new AccessExceptionEventPayload(url, desc), i2), new b());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j2, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new AppletShowEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new EventPayload(), i2), new h());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j2, long j3, String path, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new AppletHideEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new AppletHideEventPayload(path, j3), i2), new e());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j2, String desc, long j3, String startType, String path, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        Intrinsics.checkParameterIsNotNull(startType, "startType");
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new AppletStartEvent(j3, appletId, str, num, bool, str2, str3, apiUrl, new AppletStartEventPayload(desc, j2, startType, path), i2), new i());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String desc, long j2, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new AppletStartFailEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new AppletStartFailEventPayload(desc), i2), new j());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j2, long j3, long j4, String path, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new AppletCloseEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new AppletCloseEventPayload(j4, j3, path), i2), new d());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String pageId, String pagePath, long j2, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(pageId, "pageId");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new PageShowEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new PageShowEventPayload(pageId, pagePath), i2), new c0());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String pageId, String pagePath, long j2, long j3, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(pageId, "pageId");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(a(appletId), new PageLoadEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new PageLoadEventPayload(pageId, j3, pagePath), i2), new b0());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String eventType, String eventName, long j2, String payload, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(eventType, "eventType");
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        Intrinsics.checkParameterIsNotNull(payload, "payload");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        Host hostA = a(appletId);
        Object objFromJson = CommonKt.getGSon().fromJson(payload, (Class<Object>) JsonObject.class);
        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson(payload, JsonObject::class.java)");
        a(hostA, new ApmMonitorEvent(eventType, eventName, j2, appletId, str, num, bool, str2, str3, apiUrl, (JsonObject) objFromJson, i2), new c());
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j2, String customData, int i2, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(customData, "customData");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        Host hostA = a(appletId);
        EventPayload eventPayload = new EventPayload();
        Object objFromJson = CommonKt.getGSon().fromJson(customData, (Class<Object>) JsonObject.class);
        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson(customData, JsonObject::class.java)");
        a(hostA, new AppletCustomEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, eventPayload, i2, (JsonObject) objFromJson), new k());
    }
}

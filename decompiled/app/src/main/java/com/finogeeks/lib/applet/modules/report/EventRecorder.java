package com.finogeeks.lib.applet.modules.report;

import android.app.Application;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.finogeeks.lib.applet.client.FinAppClient;
import com.finogeeks.lib.applet.client.FinAppConfig;
import com.finogeeks.lib.applet.d.filestore.ReportEventStore;
import com.finogeeks.lib.applet.d.filestore.StoreManager;
import com.finogeeks.lib.applet.db.entity.ReportEvent;
import com.finogeeks.lib.applet.main.host.Host;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.log.FLog;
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
import com.finogeeks.lib.applet.modules.report.model.EventKt;
import com.finogeeks.lib.applet.modules.report.model.EventPayload;
import com.finogeeks.lib.applet.modules.report.model.PageHideEvent;
import com.finogeeks.lib.applet.modules.report.model.PageHideEventPayload;
import com.finogeeks.lib.applet.modules.report.model.PageLoadEvent;
import com.finogeeks.lib.applet.modules.report.model.PageLoadEventPayload;
import com.finogeeks.lib.applet.modules.report.model.PageShowEvent;
import com.finogeeks.lib.applet.modules.report.model.PageShowEventPayload;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.c, reason: from Kotlin metadata */
/* JADX INFO: compiled from: EventRecorder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002deB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\u0007\"\u0004\b\u0000\u0010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00072\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b¢\u0006\u0004\b\u0016\u0010\u000eJ'\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJy\u0010*\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0081\u0001\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010.\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b/\u00100J\u0081\u0001\u00104\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u00101\u001a\u00020%2\u0006\u00102\u001a\u00020%2\u0006\u00103\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b4\u00105Jy\u00107\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u00106\u001a\u00020%2\u0006\u00103\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b7\u00108Ji\u00109\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b9\u0010:Ji\u0010;\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b;\u0010:Ji\u0010<\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b<\u0010:J\u0089\u0001\u0010?\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010=\u001a\u00020%2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010>\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b?\u0010@Jq\u0010A\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bA\u0010BJq\u0010D\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010C\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bD\u0010EJi\u0010F\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bF\u0010:J+\u0010H\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u000f2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\bH\u0010IJ\u0081\u0001\u0010L\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u00106\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bL\u0010MJ\u0081\u0001\u0010O\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010N\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bO\u0010MJy\u0010P\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bP\u0010+J\u0017\u0010Q\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0012H\u0002¢\u0006\u0004\bQ\u0010RJq\u0010S\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u000f2\b\u0010!\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\bS\u0010BR!\u0010Z\u001a\b\u0012\u0004\u0012\u00020U0T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001d\u0010_\u001a\u0004\u0018\u00010[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010W\u001a\u0004\b]\u0010^R\u0016\u0010c\u001a\u0004\u0018\u00010`8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b¨\u0006f"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/EventRecorder;", "Lcom/finogeeks/lib/applet/modules/report/AbsEventRecorder;", "<init>", "()V", "Lcom/finogeeks/lib/applet/modules/report/IEventRecorder$ICallback;", "T", "callback", "", "addCallback", "(Lcom/finogeeks/lib/applet/modules/report/IEventRecorder$ICallback;)V", "Payload", "Lcom/finogeeks/lib/applet/modules/report/model/Event;", "event", "addCommonDataToEvent", "(Lcom/finogeeks/lib/applet/modules/report/model/Event;)V", "", "apiServer", "", "Lcom/finogeeks/lib/applet/db/entity/ReportEvent;", com.umeng.analytics.pro.f.ax, "delete", "(Ljava/lang/String;Ljava/util/List;)V", "directRecordEvent", "", "limit", "loadStoreEvents", "(Ljava/lang/String;I)Ljava/util/List;", "appletId", "appletVersion", "appletSequence", "", "isGrayVersion", "frameworkVersion", "organId", "apiUrl", ImagesContract.URL, "desc", "", "timestamp", TypedValues.TransitionType.S_FROM, "Lcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;", "behavior", "recordAccessExceptionEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "eventType", "eventName", "payload", "recordApmMonitorEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "openTime", "closeTime", "path", "recordAppletCloseEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "duration", "recordAppletHideEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletLaunchEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletShareEvent", "recordAppletShowEvent", "launchDuration", "startType", "recordAppletStartEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordAppletStartFailEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "customData", "recordCustomDataEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "recordElementClickEvent", "appId", "recordEventWithBehavior", "(Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/report/model/Event;Lcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "pageId", "pagePath", "recordPageHideEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJILcom/finogeeks/lib/applet/modules/report/IEventRecorder$RecordBehavior;)V", "loadDuration", "recordPageLoadEvent", "recordPageShowEvent", "recordReportEvent", "(Lcom/finogeeks/lib/applet/db/entity/ReportEvent;)V", "recordSandboxCrashEvent", "", "Lcom/finogeeks/lib/applet/modules/report/EventRecorder$Callback;", "callbacks$delegate", "Lkotlin/Lazy;", "getCallbacks", "()Ljava/util/Set;", "callbacks", "Lcom/finogeeks/lib/applet/modules/report/IEventReportHandler;", "handler$delegate", "getHandler", "()Lcom/finogeeks/lib/applet/modules/report/IEventReportHandler;", "handler", "Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "getStoreManager", "()Lcom/finogeeks/lib/applet/db/filestore/StoreManager;", "storeManager", "Callback", "Companion", "finapplet_release"}, k = 1, mv = {1, 4, 0})
public final class EventRecorder extends AbsEventRecorder {
    static final /* synthetic */ KProperty[] e = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(EventRecorder.class), "callbacks", "getCallbacks()Ljava/util/Set;")), Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(EventRecorder.class), "handler", "getHandler()Lcom/finogeeks/lib/applet/modules/report/IEventReportHandler;"))};
    private final Lazy c = LazyKt.lazy(c.b);
    private final Lazy d = LazyKt.lazy(e.b);

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.c$a */
    /* JADX INFO: compiled from: EventRecorder.kt */
    public interface a extends IEventRecorder.b {
        void a(ReportEvent reportEvent);

        void a(ReportEvent reportEvent, Function1<? super Boolean, Unit> function1);

        void b(ReportEvent reportEvent, Function1<? super Boolean, Unit> function1);

        boolean b(ReportEvent reportEvent);
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.c$b */
    /* JADX INFO: compiled from: EventRecorder.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.c$c */
    /* JADX INFO: compiled from: EventRecorder.kt */
    static final class c extends Lambda implements Function0<CopyOnWriteArraySet<a>> {
        public static final c b = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CopyOnWriteArraySet<a> invoke() {
            return new CopyOnWriteArraySet<>();
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.c$d */
    /* JADX INFO: compiled from: EventRecorder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "isValid", "", "invoke"}, k = 3, mv = {1, 1, 16})
    static final class d extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ a c;
        final /* synthetic */ ReportEvent d;

        /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.c$d$a */
        /* JADX INFO: compiled from: EventRecorder.kt */
        static final class a extends Lambda implements Function1<Boolean, Unit> {
            a() {
                super(1);
            }

            public final void a(boolean z) {
                if (z) {
                    return;
                }
                d dVar = d.this;
                EventRecorder.this.a(dVar.d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                a(bool.booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(a aVar, ReportEvent reportEvent) {
            super(1);
            this.c = aVar;
            this.d = reportEvent;
        }

        public final void a(boolean z) {
            if (z) {
                this.c.a(this.d, new a());
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.c$e */
    /* JADX INFO: compiled from: EventRecorder.kt */
    static final class e extends Lambda implements Function0<IEventReportHandler> {
        public static final e b = new e();

        e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final IEventReportHandler invoke() {
            String eventReportHandler;
            try {
                FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
                if (finAppConfig == null || (eventReportHandler = finAppConfig.getEventReportHandler()) == null) {
                    return null;
                }
                Object objNewInstance = Class.forName(eventReportHandler).newInstance();
                if (!(objNewInstance instanceof IEventReportHandler)) {
                    objNewInstance = null;
                }
                return (IEventReportHandler) objNewInstance;
            } catch (Exception e) {
                FLog.e("EventRecorder", "Failed to create event report handler", e);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.c$f */
    /* JADX INFO: compiled from: EventRecorder.kt */
    static final class f extends Lambda implements Function2<Host, Event<?>, Unit> {
        f() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "<anonymous parameter 0>");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            EventRecorder.this.a(someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.finogeeks.lib.applet.modules.report.c$g */
    /* JADX INFO: compiled from: EventRecorder.kt */
    static final class g extends Lambda implements Function2<Host, Event<?>, Unit> {
        g() {
            super(2);
        }

        public final void a(Host host, Event<?> someEvent) {
            Intrinsics.checkParameterIsNotNull(host, "<anonymous parameter 0>");
            Intrinsics.checkParameterIsNotNull(someEvent, "someEvent");
            EventRecorder.this.a(someEvent);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Host host, Event<?> event) {
            a(host, event);
            return Unit.INSTANCE;
        }
    }

    static {
        new b(null);
    }

    private final Set<a> a() {
        Lazy lazy = this.c;
        KProperty kProperty = e[0];
        return (Set) lazy.getValue();
    }

    private final IEventReportHandler b() {
        Lazy lazy = this.d;
        KProperty kProperty = e[1];
        return (IEventReportHandler) lazy.getValue();
    }

    private final StoreManager c() {
        Application application$finapplet_release = FinAppClient.INSTANCE.getApplication$finapplet_release();
        if (application$finapplet_release != null) {
            return StoreManager.a.a(StoreManager.n, application$finapplet_release, false, 2, null);
        }
        FLog.w$default("EventRecorder", "getStoreManager failed, context is null", null, 4, null);
        return null;
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void b(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new AppletShareEvent(j, appletId, str, num, bool, str2, str3, apiUrl, new EventPayload(), i), behavior);
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void b(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String desc, long j, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void d(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new ElementClickEvent(j, appletId, str, num, bool, str2, str3, apiUrl, new EventPayload(), i), behavior);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public <T extends IEventRecorder.b> void a(T callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        if (callback instanceof a) {
            a().add(callback);
        }
    }

    private final void a(String str, Event<?> event, IEventRecorder.c cVar) {
        if (cVar == IEventRecorder.c.DIRECT) {
            a(event);
            return;
        }
        if (cVar == IEventRecorder.c.APPLET_RUNNING_DEFAULT_OR_DIRECT) {
            Host hostA = a(str);
            if (hostA == null) {
                a(event);
                return;
            } else {
                a(hostA, event, new f());
                return;
            }
        }
        if (cVar == IEventRecorder.c.DEFAULT) {
            a(a(str), event, new g());
        }
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void c(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new AppletLaunchEvent(j, appletId, str, num, bool, str2, str3, apiUrl, new EventPayload(), i), behavior);
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new AppletShowEvent(j, appletId, str, num, bool, str2, str3, apiUrl, new EventPayload(), i), behavior);
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void b(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String pageId, String pagePath, long j, long j2, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(pageId, "pageId");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new PageHideEvent(j, appletId, str, num, bool, str2, str3, apiUrl, new PageHideEventPayload(pageId, j2, pagePath), i), behavior);
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j, long j2, String path, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new AppletHideEvent(j, appletId, str, num, bool, str2, str3, apiUrl, new AppletHideEventPayload(path, j2), i), behavior);
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void b(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String url, String desc, long j, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new AccessExceptionEvent(j, appletId, str, num, bool, str2, str3, apiUrl, new AccessExceptionEventPayload(url, desc), i), behavior);
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j, String desc, long j2, String startType, String path, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        Intrinsics.checkParameterIsNotNull(startType, "startType");
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new AppletStartEvent(j2, appletId, str, num, bool, str2, str3, apiUrl, new AppletStartEventPayload(desc, j, startType, path), i), behavior);
    }

    private final <Payload> void b(Event<Payload> event) {
        FinAppConfig finAppConfig = FinAppClient.INSTANCE.getFinAppConfig();
        String lowerCase = null;
        String userId = finAppConfig != null ? finAppConfig.getUserId() : null;
        if (userId != null && userId.length() != 0) {
            event.setUserId(FinAppClient.INSTANCE.getAppletApiManager().generateTokenWithOriginText(userId));
        }
        Payload payload = event.getPayload();
        if (payload instanceof EventPayload) {
            Application application$finapplet_release = FinAppClient.INSTANCE.getApplication$finapplet_release();
            if (application$finapplet_release != null) {
                String strA = com.finogeeks.lib.applet.modules.common.c.a(application$finapplet_release);
                if (strA != null) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
                    if (strA == null) {
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    }
                    lowerCase = strA.toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                }
                if (lowerCase != null) {
                    ((EventPayload) payload).setNet_name$finapplet_release(lowerCase);
                    return;
                }
                return;
            }
            FLog.w$default("EventRecorder", "addCommonDataToEvent, context is null", null, 4, null);
        }
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String desc, long j, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new AppletStartFailEvent(j, appletId, str, num, bool, str2, str3, apiUrl, new AppletStartFailEventPayload(desc), i), behavior);
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j, long j2, long j3, String path, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(path, "path");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new AppletCloseEvent(j, appletId, str, num, bool, str2, str3, apiUrl, new AppletCloseEventPayload(j3, j2, path), i), behavior);
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String pageId, String pagePath, long j, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(pageId, "pageId");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new PageShowEvent(j, appletId, str, num, bool, str2, str3, apiUrl, new PageShowEventPayload(pageId, pagePath), i), behavior);
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String pageId, String pagePath, long j, long j2, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(pageId, "pageId");
        Intrinsics.checkParameterIsNotNull(pagePath, "pagePath");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        a(appletId, new PageLoadEvent(j, appletId, str, num, bool, str2, str3, apiUrl, new PageLoadEventPayload(pageId, j2, pagePath), i), behavior);
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, String eventType, String eventName, long j, String payload, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(eventType, "eventType");
        Intrinsics.checkParameterIsNotNull(eventName, "eventName");
        Intrinsics.checkParameterIsNotNull(payload, "payload");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        Object objFromJson = CommonKt.getGSon().fromJson(payload, (Class<Object>) JsonObject.class);
        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson(payload, JsonObject::class.java)");
        a(appletId, new ApmMonitorEvent(eventType, eventName, j, appletId, str, num, bool, str2, str3, apiUrl, (JsonObject) objFromJson, i), behavior);
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String appletId, String str, Integer num, Boolean bool, String str2, String str3, String apiUrl, long j, String customData, int i, IEventRecorder.c behavior) {
        Intrinsics.checkParameterIsNotNull(appletId, "appletId");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        Intrinsics.checkParameterIsNotNull(customData, "customData");
        Intrinsics.checkParameterIsNotNull(behavior, "behavior");
        EventPayload eventPayload = new EventPayload();
        Object objFromJson = CommonKt.getGSon().fromJson(customData, (Class<Object>) JsonObject.class);
        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gSon.fromJson(customData, JsonObject::class.java)");
        a(appletId, new AppletCustomEvent(j, appletId, str, num, bool, str2, str3, apiUrl, eventPayload, i, (JsonObject) objFromJson), behavior);
    }

    public final void a(Event<?> event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        try {
            b(event);
            Object obj = null;
            FLog.d$default("EventRecorder", "recordEvent " + event, null, 4, null);
            ReportEvent reportEvent = EventKt.toReportEvent(event);
            IEventReportHandler iEventReportHandlerB = b();
            if (iEventReportHandlerB != null) {
                iEventReportHandlerB.onReportEventReceived(reportEvent);
                return;
            }
            if (a().isEmpty()) {
                FLog.d$default("EventRecorder", "recordEvent callbacks is empty", null, 4, null);
                return;
            }
            for (Object obj2 : a()) {
                if (((a) obj2).b(reportEvent)) {
                    obj = obj2;
                    break;
                }
            }
            a aVar = (a) obj;
            if (aVar != null) {
                aVar.b(reportEvent, new d(aVar, reportEvent));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            FLog.w("EventRecorder", "recordEvent error", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ReportEvent reportEvent) {
        FLog.d$default("EventRecorder", "recordReportEvent : " + reportEvent, null, 4, null);
        try {
            StoreManager storeManagerC = c();
            if (storeManagerC != null) {
                String apiUrl = reportEvent.getApiUrl();
                Intrinsics.checkExpressionValueIsNotNull(apiUrl, "event.apiUrl");
                ReportEventStore reportEventStoreB = storeManagerC.b(apiUrl);
                if (reportEventStoreB != null) {
                    reportEventStoreB.a(reportEvent);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            Iterator<T> it = a().iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(reportEvent);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            FLog.w("EventRecorder", "recordReportEvent error", e3);
        }
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public List<ReportEvent> a(String apiServer, int i) {
        ReportEventStore reportEventStoreB;
        List<ReportEvent> listG;
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        try {
            StoreManager storeManagerC = c();
            if (storeManagerC == null || (reportEventStoreB = storeManagerC.b(apiServer)) == null || (listG = reportEventStoreB.g()) == null) {
                return null;
            }
            return CollectionsKt.take(listG, i);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.finogeeks.lib.applet.modules.report.IEventRecorder
    public void a(String apiServer, List<? extends ReportEvent> events) {
        ReportEventStore reportEventStoreB;
        Intrinsics.checkParameterIsNotNull(apiServer, "apiServer");
        Intrinsics.checkParameterIsNotNull(events, "events");
        try {
            StoreManager storeManagerC = c();
            if (storeManagerC == null || (reportEventStoreB = storeManagerC.b(apiServer)) == null) {
                return;
            }
            reportEventStoreB.b((List) events);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}

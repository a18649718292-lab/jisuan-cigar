package com.finogeeks.lib.applet.modules.report.model;

import com.finogeeks.lib.applet.db.entity.ReportEvent;
import com.finogeeks.lib.applet.modules.ext.u;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#*\u00020%\u001a\u0016\u0010&\u001a\u00020%\"\u0004\b\u0000\u0010'*\b\u0012\u0004\u0012\u0002H'0#\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"APPLET_START_TYPE_COLD", "", "APPLET_START_TYPE_HOT", "REPORT_EVENT_NAME_ACCESS_EXCEPTION", "REPORT_EVENT_NAME_APPLET_CLOSE", "REPORT_EVENT_NAME_APPLET_HIDE", "REPORT_EVENT_NAME_APPLET_LAUNCH", "REPORT_EVENT_NAME_APPLET_SHARE", "REPORT_EVENT_NAME_APPLET_SHOW", "REPORT_EVENT_NAME_APPLET_START", "REPORT_EVENT_NAME_APPLET_START_FAIL", "REPORT_EVENT_NAME_CUSTOM_EVENT", "REPORT_EVENT_NAME_ELEMENT_CLICK", "REPORT_EVENT_NAME_PAGE_HIDE", "REPORT_EVENT_NAME_PAGE_LOAD", "REPORT_EVENT_NAME_PAGE_SHOW", "REPORT_EVENT_NAME_SANDBOX_CRASH", "REPORT_EVENT_TYPE_ACCESS_EXCEPTION", "REPORT_EVENT_TYPE_APPLET_CLOSE", "REPORT_EVENT_TYPE_APPLET_HIDE", "REPORT_EVENT_TYPE_APPLET_LAUNCH", "REPORT_EVENT_TYPE_APPLET_SHARE", "REPORT_EVENT_TYPE_APPLET_SHOW", "REPORT_EVENT_TYPE_APPLET_START", "REPORT_EVENT_TYPE_APPLET_START_FAIL", "REPORT_EVENT_TYPE_CUSTOM_EVENT", "REPORT_EVENT_TYPE_ELEMENT_CLICK", "REPORT_EVENT_TYPE_JS_ERROR", "REPORT_EVENT_TYPE_PAGE_HIDE", "REPORT_EVENT_TYPE_PAGE_LOAD", "REPORT_EVENT_TYPE_PAGE_SHOW", "REPORT_EVENT_TYPE_SANDBOX_CRASH", "gson", "Lcom/google/gson/Gson;", "toEvent", "Lcom/finogeeks/lib/applet/modules/report/model/Event;", "", "Lcom/finogeeks/lib/applet/db/entity/ReportEvent;", "toReportEvent", "Payload", "finapplet_release"}, k = 2, mv = {1, 1, 16})
public final class EventKt {
    public static final String APPLET_START_TYPE_COLD = "cold_start";
    public static final String APPLET_START_TYPE_HOT = "hot_start";
    private static final String REPORT_EVENT_NAME_ACCESS_EXCEPTION = "无法访问业务内容";
    private static final String REPORT_EVENT_NAME_APPLET_CLOSE = "小程序关闭";
    private static final String REPORT_EVENT_NAME_APPLET_HIDE = "小程序切入后台";
    private static final String REPORT_EVENT_NAME_APPLET_LAUNCH = "小程序启动调用";
    private static final String REPORT_EVENT_NAME_APPLET_SHARE = "小程序分享";
    private static final String REPORT_EVENT_NAME_APPLET_SHOW = "小程序显示";
    private static final String REPORT_EVENT_NAME_APPLET_START = "小程序启动";
    private static final String REPORT_EVENT_NAME_APPLET_START_FAIL = "启动失败";
    private static final String REPORT_EVENT_NAME_CUSTOM_EVENT = "自定义事件";
    private static final String REPORT_EVENT_NAME_ELEMENT_CLICK = "小程序元素点击";
    private static final String REPORT_EVENT_NAME_PAGE_HIDE = "页面隐藏";
    private static final String REPORT_EVENT_NAME_PAGE_LOAD = "页面加载";
    private static final String REPORT_EVENT_NAME_PAGE_SHOW = "页面显示";
    private static final String REPORT_EVENT_NAME_SANDBOX_CRASH = "安全沙箱崩溃";
    private static final String REPORT_EVENT_TYPE_ACCESS_EXCEPTION = "access_exception";
    public static final String REPORT_EVENT_TYPE_APPLET_CLOSE = "applet_close";
    public static final String REPORT_EVENT_TYPE_APPLET_HIDE = "applet_hide";
    public static final String REPORT_EVENT_TYPE_APPLET_LAUNCH = "applet_launch";
    private static final String REPORT_EVENT_TYPE_APPLET_SHARE = "applet_share";
    public static final String REPORT_EVENT_TYPE_APPLET_SHOW = "applet_show";
    public static final String REPORT_EVENT_TYPE_APPLET_START = "applet_start";
    private static final String REPORT_EVENT_TYPE_APPLET_START_FAIL = "start_fail";
    public static final String REPORT_EVENT_TYPE_CUSTOM_EVENT = "custom_event";
    private static final String REPORT_EVENT_TYPE_ELEMENT_CLICK = "element_click";
    public static final String REPORT_EVENT_TYPE_JS_ERROR = "js_error";
    public static final String REPORT_EVENT_TYPE_PAGE_HIDE = "page_hide";
    public static final String REPORT_EVENT_TYPE_PAGE_LOAD = "page_load";
    public static final String REPORT_EVENT_TYPE_PAGE_SHOW = "page_show";
    private static final String REPORT_EVENT_TYPE_SANDBOX_CRASH = "sandbox_crash";
    private static final Gson gson = new Gson();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:50:0x0184  */
    public static final Event<Object> toEvent(ReportEvent toEvent) {
        Object objFromJson;
        Intrinsics.checkParameterIsNotNull(toEvent, "$this$toEvent");
        String eventType = toEvent.getEventType();
        Intrinsics.checkExpressionValueIsNotNull(eventType, "eventType");
        String eventName = toEvent.getEventName();
        Intrinsics.checkExpressionValueIsNotNull(eventName, "eventName");
        long timestamp = toEvent.getTimestamp();
        String strG = u.g(toEvent.getAppletId());
        String appletVersion = toEvent.getAppletVersion();
        Integer appletSequence = toEvent.getAppletSequence();
        Boolean isGray = toEvent.getIsGray();
        String basicPackVersion = toEvent.getBasicPackVersion();
        String organId = toEvent.getOrganId();
        String apiUrl = toEvent.getApiUrl();
        Intrinsics.checkExpressionValueIsNotNull(apiUrl, "apiUrl");
        String eventType2 = toEvent.getEventType();
        if (eventType2 != null) {
            switch (eventType2) {
                case "start_fail":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) AppletStartFailEventPayload.class);
                    break;
                case "applet_hide":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) AppletHideEventPayload.class);
                    break;
                case "applet_show":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) EventPayload.class);
                    break;
                case "sandbox_crash":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) SandboxCrashEventPayload.class);
                    break;
                case "element_click":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) EventPayload.class);
                    break;
                case "applet_launch":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) EventPayload.class);
                    break;
                case "access_exception":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) AccessExceptionEventPayload.class);
                    break;
                case "applet_close":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) AppletCloseEventPayload.class);
                    break;
                case "applet_share":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) EventPayload.class);
                    break;
                case "applet_start":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) AppletStartEventPayload.class);
                    break;
                case "custom_event":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) EventPayload.class);
                    break;
                case "page_hide":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) PageHideEventPayload.class);
                    break;
                case "page_load":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) PageLoadEventPayload.class);
                    break;
                case "page_show":
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) PageShowEventPayload.class);
                    break;
                default:
                    objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) JsonObject.class);
                    break;
            }
        } else {
            objFromJson = gson.fromJson(toEvent.getPayload(), (Class<Object>) JsonObject.class);
        }
        Event<Object> event = new Event<>(eventType, eventName, timestamp, strG, appletVersion, appletSequence, isGray, basicPackVersion, organId, apiUrl, objFromJson, toEvent.getFrom(), (JsonObject) u.a(toEvent.getCustomData(), JsonObject.class));
        event.setUserId(toEvent.getUserId());
        return event;
    }

    public static final <Payload> ReportEvent toReportEvent(Event<Payload> toReportEvent) {
        String json;
        Intrinsics.checkParameterIsNotNull(toReportEvent, "$this$toReportEvent");
        if (toReportEvent.getPayload() instanceof String) {
            Payload payload = toReportEvent.getPayload();
            if (payload == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
            }
            json = (String) payload;
        } else {
            json = gson.toJson(toReportEvent.getPayload());
            Intrinsics.checkExpressionValueIsNotNull(json, "gson.toJson(this.payload)");
        }
        return new ReportEvent(UUID.randomUUID().toString(), toReportEvent.getEvent_type(), toReportEvent.getEvent_name(), toReportEvent.getTimestamp(), toReportEvent.getApplet_id(), toReportEvent.getApplet_ver(), toReportEvent.getApplet_sequence(), toReportEvent.getIs_gray(), toReportEvent.getBasic_pack_version(), toReportEvent.getOrgan_id(), toReportEvent.getApi_url(), json, toReportEvent.getCustom_data() == null ? null : gson.toJson((JsonElement) toReportEvent.getCustom_data()), toReportEvent.getFrom(), toReportEvent.getUserId());
    }
}

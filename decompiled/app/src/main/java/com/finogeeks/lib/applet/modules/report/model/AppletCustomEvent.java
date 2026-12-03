package com.finogeeks.lib.applet.modules.report.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\t\u0010/\u001a\u00020\u0004HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\u0012HÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u00105\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010%J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00108\u001a\u00020\u0006HÆ\u0003J\t\u00109\u001a\u00020\u0002HÆ\u0003J\u0086\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\t\u0010?\u001a\u00020\tHÖ\u0001J\t\u0010@\u001a\u00020\u0006HÖ\u0001R\u0014\u0010\u000e\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u001e\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u001eR\u0014\u0010\u0011\u001a\u00020\u0012X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010\u0010\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b\n\u0010%\"\u0004\b&\u0010'R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\u001eR\u0014\u0010\u000f\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006A"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/AppletCustomEvent;", "Lcom/finogeeks/lib/applet/modules/report/model/Event;", "Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;", "timestamp", "", "applet_id", "", "applet_ver", "applet_sequence", "", "is_gray", "", "basic_pack_version", "organ_id", "api_url", "payload", TypedValues.TransitionType.S_FROM, "custom_data", "Lcom/google/gson/JsonObject;", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;ILcom/google/gson/JsonObject;)V", "getApi_url", "()Ljava/lang/String;", "getApplet_id", "getApplet_sequence", "()Ljava/lang/Integer;", "setApplet_sequence", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getApplet_ver", "setApplet_ver", "(Ljava/lang/String;)V", "getBasic_pack_version", "setBasic_pack_version", "getCustom_data", "()Lcom/google/gson/JsonObject;", "getFrom", "()I", "()Ljava/lang/Boolean;", "set_gray", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getOrgan_id", "setOrgan_id", "getPayload", "()Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;", "getTimestamp", "()J", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/finogeeks/lib/applet/modules/report/model/EventPayload;ILcom/google/gson/JsonObject;)Lcom/finogeeks/lib/applet/modules/report/model/AppletCustomEvent;", "equals", "other", "", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class AppletCustomEvent extends Event<EventPayload> {
    private final String api_url;
    private final String applet_id;
    private Integer applet_sequence;
    private String applet_ver;
    private String basic_pack_version;
    private final JsonObject custom_data;
    private final int from;
    private Boolean is_gray;
    private String organ_id;
    private final EventPayload payload;
    private final long timestamp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppletCustomEvent(long j, String applet_id, String str, Integer num, Boolean bool, String str2, String str3, String api_url, EventPayload payload, int i, JsonObject custom_data) {
        super(EventKt.REPORT_EVENT_TYPE_CUSTOM_EVENT, "自定义事件", j, applet_id, str, num, bool, str2, str3, api_url, payload, 0, custom_data);
        Intrinsics.checkParameterIsNotNull(applet_id, "applet_id");
        Intrinsics.checkParameterIsNotNull(api_url, "api_url");
        Intrinsics.checkParameterIsNotNull(payload, "payload");
        Intrinsics.checkParameterIsNotNull(custom_data, "custom_data");
        this.timestamp = j;
        this.applet_id = applet_id;
        this.applet_ver = str;
        this.applet_sequence = num;
        this.is_gray = bool;
        this.basic_pack_version = str2;
        this.organ_id = str3;
        this.api_url = api_url;
        this.payload = payload;
        this.from = i;
        this.custom_data = custom_data;
    }

    public final long component1() {
        return getTimestamp();
    }

    public final int component10() {
        return getFrom();
    }

    public final JsonObject component11() {
        return getCustom_data();
    }

    public final String component2() {
        return getApplet_id();
    }

    public final String component3() {
        return getApplet_ver();
    }

    public final Integer component4() {
        return getApplet_sequence();
    }

    public final Boolean component5() {
        return getIs_gray();
    }

    public final String component6() {
        return getBasic_pack_version();
    }

    public final String component7() {
        return getOrgan_id();
    }

    public final String component8() {
        return getApi_url();
    }

    public final EventPayload component9() {
        return getPayload();
    }

    public final AppletCustomEvent copy(long timestamp, String applet_id, String applet_ver, Integer applet_sequence, Boolean is_gray, String basic_pack_version, String organ_id, String api_url, EventPayload payload, int from, JsonObject custom_data) {
        Intrinsics.checkParameterIsNotNull(applet_id, "applet_id");
        Intrinsics.checkParameterIsNotNull(api_url, "api_url");
        Intrinsics.checkParameterIsNotNull(payload, "payload");
        Intrinsics.checkParameterIsNotNull(custom_data, "custom_data");
        return new AppletCustomEvent(timestamp, applet_id, applet_ver, applet_sequence, is_gray, basic_pack_version, organ_id, api_url, payload, from, custom_data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppletCustomEvent)) {
            return false;
        }
        AppletCustomEvent appletCustomEvent = (AppletCustomEvent) other;
        return getTimestamp() == appletCustomEvent.getTimestamp() && Intrinsics.areEqual(getApplet_id(), appletCustomEvent.getApplet_id()) && Intrinsics.areEqual(getApplet_ver(), appletCustomEvent.getApplet_ver()) && Intrinsics.areEqual(getApplet_sequence(), appletCustomEvent.getApplet_sequence()) && Intrinsics.areEqual(getIs_gray(), appletCustomEvent.getIs_gray()) && Intrinsics.areEqual(getBasic_pack_version(), appletCustomEvent.getBasic_pack_version()) && Intrinsics.areEqual(getOrgan_id(), appletCustomEvent.getOrgan_id()) && Intrinsics.areEqual(getApi_url(), appletCustomEvent.getApi_url()) && Intrinsics.areEqual(getPayload(), appletCustomEvent.getPayload()) && getFrom() == appletCustomEvent.getFrom() && Intrinsics.areEqual(getCustom_data(), appletCustomEvent.getCustom_data());
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public String getApi_url() {
        return this.api_url;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public String getApplet_id() {
        return this.applet_id;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public Integer getApplet_sequence() {
        return this.applet_sequence;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public String getApplet_ver() {
        return this.applet_ver;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public String getBasic_pack_version() {
        return this.basic_pack_version;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public JsonObject getCustom_data() {
        return this.custom_data;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public int getFrom() {
        return this.from;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public String getOrgan_id() {
        return this.organ_id;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        long timestamp = getTimestamp();
        int i = ((int) (timestamp ^ (timestamp >>> 32))) * 31;
        String applet_id = getApplet_id();
        int iHashCode = (i + (applet_id != null ? applet_id.hashCode() : 0)) * 31;
        String applet_ver = getApplet_ver();
        int iHashCode2 = (iHashCode + (applet_ver != null ? applet_ver.hashCode() : 0)) * 31;
        Integer applet_sequence = getApplet_sequence();
        int iHashCode3 = (iHashCode2 + (applet_sequence != null ? applet_sequence.hashCode() : 0)) * 31;
        Boolean is_gray = getIs_gray();
        int iHashCode4 = (iHashCode3 + (is_gray != null ? is_gray.hashCode() : 0)) * 31;
        String basic_pack_version = getBasic_pack_version();
        int iHashCode5 = (iHashCode4 + (basic_pack_version != null ? basic_pack_version.hashCode() : 0)) * 31;
        String organ_id = getOrgan_id();
        int iHashCode6 = (iHashCode5 + (organ_id != null ? organ_id.hashCode() : 0)) * 31;
        String api_url = getApi_url();
        int iHashCode7 = (iHashCode6 + (api_url != null ? api_url.hashCode() : 0)) * 31;
        EventPayload payload = getPayload();
        int iHashCode8 = (((iHashCode7 + (payload != null ? payload.hashCode() : 0)) * 31) + getFrom()) * 31;
        JsonObject custom_data = getCustom_data();
        return iHashCode8 + (custom_data != null ? custom_data.hashCode() : 0);
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    /* JADX INFO: renamed from: is_gray, reason: from getter */
    public Boolean getIs_gray() {
        return this.is_gray;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public void setApplet_sequence(Integer num) {
        this.applet_sequence = num;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public void setApplet_ver(String str) {
        this.applet_ver = str;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public void setBasic_pack_version(String str) {
        this.basic_pack_version = str;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public void setOrgan_id(String str) {
        this.organ_id = str;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public void set_gray(Boolean bool) {
        this.is_gray = bool;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public String toString() {
        return "AppletCustomEvent(timestamp=" + getTimestamp() + ", applet_id=" + getApplet_id() + ", applet_ver=" + getApplet_ver() + ", applet_sequence=" + getApplet_sequence() + ", is_gray=" + getIs_gray() + ", basic_pack_version=" + getBasic_pack_version() + ", organ_id=" + getOrgan_id() + ", api_url=" + getApi_url() + ", payload=" + getPayload() + ", from=" + getFrom() + ", custom_data=" + getCustom_data() + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public EventPayload getPayload() {
        return this.payload;
    }
}

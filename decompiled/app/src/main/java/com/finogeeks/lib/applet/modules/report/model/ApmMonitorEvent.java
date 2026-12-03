package com.finogeeks.lib.applet.modules.report.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b1\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u000b¢\u0006\u0002\u0010\u0013J\t\u0010/\u001a\u00020\u0004HÆ\u0003J\t\u00100\u001a\u00020\u0004HÆ\u0003J\t\u00101\u001a\u00020\u0002HÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\u0004HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\t\u00105\u001a\u00020\u0004HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010%J\u000b\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0090\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\r2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0003J\t\u0010@\u001a\u00020\u000bHÖ\u0001J\t\u0010A\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0010\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0014\u0010\u0012\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b\f\u0010%\"\u0004\b&\u0010'R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\u001eR\u0014\u0010\u0011\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.¨\u0006B"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/ApmMonitorEvent;", "Lcom/finogeeks/lib/applet/modules/report/model/Event;", "Lcom/google/gson/JsonObject;", "event_type", "", "event_name", "timestamp", "", "applet_id", "applet_ver", "applet_sequence", "", "is_gray", "", "basic_pack_version", "organ_id", "api_url", "payload", TypedValues.TransitionType.S_FROM, "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;I)V", "getApi_url", "()Ljava/lang/String;", "getApplet_id", "getApplet_sequence", "()Ljava/lang/Integer;", "setApplet_sequence", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getApplet_ver", "setApplet_ver", "(Ljava/lang/String;)V", "getBasic_pack_version", "setBasic_pack_version", "getEvent_name", "getEvent_type", "getFrom", "()I", "()Ljava/lang/Boolean;", "set_gray", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getOrgan_id", "setOrgan_id", "getPayload", "()Lcom/google/gson/JsonObject;", "getTimestamp", "()J", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;I)Lcom/finogeeks/lib/applet/modules/report/model/ApmMonitorEvent;", "equals", "other", "", "hashCode", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class ApmMonitorEvent extends Event<JsonObject> {
    private final String api_url;
    private final String applet_id;
    private Integer applet_sequence;
    private String applet_ver;
    private String basic_pack_version;
    private final String event_name;
    private final String event_type;
    private final int from;
    private Boolean is_gray;
    private String organ_id;
    private final JsonObject payload;
    private final long timestamp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApmMonitorEvent(String event_type, String event_name, long j, String applet_id, String str, Integer num, Boolean bool, String str2, String str3, String api_url, JsonObject payload, int i) {
        super(event_type, event_name, j, applet_id, str, num, bool, str2, str3, api_url, payload, i, null, 4096, null);
        Intrinsics.checkParameterIsNotNull(event_type, "event_type");
        Intrinsics.checkParameterIsNotNull(event_name, "event_name");
        Intrinsics.checkParameterIsNotNull(applet_id, "applet_id");
        Intrinsics.checkParameterIsNotNull(api_url, "api_url");
        Intrinsics.checkParameterIsNotNull(payload, "payload");
        this.event_type = event_type;
        this.event_name = event_name;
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
    }

    public final String component1() {
        return getEvent_type();
    }

    public final String component10() {
        return getApi_url();
    }

    public final JsonObject component11() {
        return getPayload();
    }

    public final int component12() {
        return getFrom();
    }

    public final String component2() {
        return getEvent_name();
    }

    public final long component3() {
        return getTimestamp();
    }

    public final String component4() {
        return getApplet_id();
    }

    public final String component5() {
        return getApplet_ver();
    }

    public final Integer component6() {
        return getApplet_sequence();
    }

    public final Boolean component7() {
        return getIs_gray();
    }

    public final String component8() {
        return getBasic_pack_version();
    }

    public final String component9() {
        return getOrgan_id();
    }

    public final ApmMonitorEvent copy(String event_type, String event_name, long timestamp, String applet_id, String applet_ver, Integer applet_sequence, Boolean is_gray, String basic_pack_version, String organ_id, String api_url, JsonObject payload, int from) {
        Intrinsics.checkParameterIsNotNull(event_type, "event_type");
        Intrinsics.checkParameterIsNotNull(event_name, "event_name");
        Intrinsics.checkParameterIsNotNull(applet_id, "applet_id");
        Intrinsics.checkParameterIsNotNull(api_url, "api_url");
        Intrinsics.checkParameterIsNotNull(payload, "payload");
        return new ApmMonitorEvent(event_type, event_name, timestamp, applet_id, applet_ver, applet_sequence, is_gray, basic_pack_version, organ_id, api_url, payload, from);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApmMonitorEvent)) {
            return false;
        }
        ApmMonitorEvent apmMonitorEvent = (ApmMonitorEvent) other;
        return Intrinsics.areEqual(getEvent_type(), apmMonitorEvent.getEvent_type()) && Intrinsics.areEqual(getEvent_name(), apmMonitorEvent.getEvent_name()) && getTimestamp() == apmMonitorEvent.getTimestamp() && Intrinsics.areEqual(getApplet_id(), apmMonitorEvent.getApplet_id()) && Intrinsics.areEqual(getApplet_ver(), apmMonitorEvent.getApplet_ver()) && Intrinsics.areEqual(getApplet_sequence(), apmMonitorEvent.getApplet_sequence()) && Intrinsics.areEqual(getIs_gray(), apmMonitorEvent.getIs_gray()) && Intrinsics.areEqual(getBasic_pack_version(), apmMonitorEvent.getBasic_pack_version()) && Intrinsics.areEqual(getOrgan_id(), apmMonitorEvent.getOrgan_id()) && Intrinsics.areEqual(getApi_url(), apmMonitorEvent.getApi_url()) && Intrinsics.areEqual(getPayload(), apmMonitorEvent.getPayload()) && getFrom() == apmMonitorEvent.getFrom();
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
    public String getEvent_name() {
        return this.event_name;
    }

    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public String getEvent_type() {
        return this.event_type;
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
        String event_type = getEvent_type();
        int iHashCode = (event_type != null ? event_type.hashCode() : 0) * 31;
        String event_name = getEvent_name();
        int iHashCode2 = (iHashCode + (event_name != null ? event_name.hashCode() : 0)) * 31;
        long timestamp = getTimestamp();
        int i = (iHashCode2 + ((int) (timestamp ^ (timestamp >>> 32)))) * 31;
        String applet_id = getApplet_id();
        int iHashCode3 = (i + (applet_id != null ? applet_id.hashCode() : 0)) * 31;
        String applet_ver = getApplet_ver();
        int iHashCode4 = (iHashCode3 + (applet_ver != null ? applet_ver.hashCode() : 0)) * 31;
        Integer applet_sequence = getApplet_sequence();
        int iHashCode5 = (iHashCode4 + (applet_sequence != null ? applet_sequence.hashCode() : 0)) * 31;
        Boolean is_gray = getIs_gray();
        int iHashCode6 = (iHashCode5 + (is_gray != null ? is_gray.hashCode() : 0)) * 31;
        String basic_pack_version = getBasic_pack_version();
        int iHashCode7 = (iHashCode6 + (basic_pack_version != null ? basic_pack_version.hashCode() : 0)) * 31;
        String organ_id = getOrgan_id();
        int iHashCode8 = (iHashCode7 + (organ_id != null ? organ_id.hashCode() : 0)) * 31;
        String api_url = getApi_url();
        int iHashCode9 = (iHashCode8 + (api_url != null ? api_url.hashCode() : 0)) * 31;
        JsonObject payload = getPayload();
        return ((iHashCode9 + (payload != null ? payload.hashCode() : 0)) * 31) + getFrom();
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
        return "ApmMonitorEvent(event_type=" + getEvent_type() + ", event_name=" + getEvent_name() + ", timestamp=" + getTimestamp() + ", applet_id=" + getApplet_id() + ", applet_ver=" + getApplet_ver() + ", applet_sequence=" + getApplet_sequence() + ", is_gray=" + getIs_gray() + ", basic_pack_version=" + getBasic_pack_version() + ", organ_id=" + getOrgan_id() + ", api_url=" + getApi_url() + ", payload=" + getPayload() + ", from=" + getFrom() + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.finogeeks.lib.applet.modules.report.model.Event
    public JsonObject getPayload() {
        return this.payload;
    }
}

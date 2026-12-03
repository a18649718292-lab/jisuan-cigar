package com.finogeeks.lib.applet.modules.report.model;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b$\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B{\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00028\u0000\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015J\b\u00107\u001a\u00020\u0004H\u0016R\u0014\u0010\u0010\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010 R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010 R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0014\u0010\u0012\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u000e¢\u0006\u0010\n\u0002\u0010,\u001a\u0004\b\f\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0017\"\u0004\b.\u0010 R\u0016\u0010\u0011\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R \u00104\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010 ¨\u00068"}, d2 = {"Lcom/finogeeks/lib/applet/modules/report/model/Event;", "Payload", "", "event_type", "", "event_name", "timestamp", "", "applet_id", "applet_ver", "applet_sequence", "", "is_gray", "", "basic_pack_version", "organ_id", "api_url", "payload", TypedValues.TransitionType.S_FROM, "custom_data", "Lcom/google/gson/JsonObject;", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ILcom/google/gson/JsonObject;)V", "getApi_url", "()Ljava/lang/String;", "getApplet_id", "getApplet_sequence", "()Ljava/lang/Integer;", "setApplet_sequence", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getApplet_ver", "setApplet_ver", "(Ljava/lang/String;)V", "getBasic_pack_version", "setBasic_pack_version", "getCustom_data", "()Lcom/google/gson/JsonObject;", "getEvent_name", "getEvent_type", "getFrom", "()I", "()Ljava/lang/Boolean;", "set_gray", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getOrgan_id", "setOrgan_id", "getPayload", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getTimestamp", "()J", "userId", "getUserId", "setUserId", "toString", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public class Event<Payload> {
    private final transient String api_url;
    private final String applet_id;
    private Integer applet_sequence;
    private String applet_ver;
    private String basic_pack_version;
    private final JsonObject custom_data;
    private final String event_name;
    private final String event_type;
    private final int from;
    private Boolean is_gray;
    private String organ_id;
    private final Payload payload;
    private final long timestamp;

    @SerializedName("user_id")
    private String userId;

    public Event(String event_type, String event_name, long j, String applet_id, String str, Integer num, Boolean bool, String str2, String str3, String api_url, Payload payload, int i, JsonObject jsonObject) {
        Intrinsics.checkParameterIsNotNull(event_type, "event_type");
        Intrinsics.checkParameterIsNotNull(event_name, "event_name");
        Intrinsics.checkParameterIsNotNull(applet_id, "applet_id");
        Intrinsics.checkParameterIsNotNull(api_url, "api_url");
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
        this.custom_data = jsonObject;
    }

    public String getApi_url() {
        return this.api_url;
    }

    public String getApplet_id() {
        return this.applet_id;
    }

    public Integer getApplet_sequence() {
        return this.applet_sequence;
    }

    public String getApplet_ver() {
        return this.applet_ver;
    }

    public String getBasic_pack_version() {
        return this.basic_pack_version;
    }

    public JsonObject getCustom_data() {
        return this.custom_data;
    }

    public String getEvent_name() {
        return this.event_name;
    }

    public String getEvent_type() {
        return this.event_type;
    }

    public int getFrom() {
        return this.from;
    }

    public String getOrgan_id() {
        return this.organ_id;
    }

    public Payload getPayload() {
        return this.payload;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: is_gray, reason: from getter */
    public Boolean getIs_gray() {
        return this.is_gray;
    }

    public void setApplet_sequence(Integer num) {
        this.applet_sequence = num;
    }

    public void setApplet_ver(String str) {
        this.applet_ver = str;
    }

    public void setBasic_pack_version(String str) {
        this.basic_pack_version = str;
    }

    public void setOrgan_id(String str) {
        this.organ_id = str;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public void set_gray(Boolean bool) {
        this.is_gray = bool;
    }

    public String toString() {
        return "Event(event_type='" + getEvent_type() + "', event_name='" + getEvent_name() + "', timestamp=" + getTimestamp() + ", applet_id='" + getApplet_id() + "', applet_ver='" + getApplet_ver() + "', applet_sequence=" + getApplet_sequence() + ", is_gray=" + getIs_gray() + ", basic_pack_version='" + getBasic_pack_version() + "', organ_id='" + getOrgan_id() + "', api_url='" + getApi_url() + "', payload=" + getPayload() + ", custom_data=" + getCustom_data() + ", from='" + getFrom() + "', userId='" + this.userId + "')";
    }

    public /* synthetic */ Event(String str, String str2, long j, String str3, String str4, Integer num, Boolean bool, String str5, String str6, String str7, Object obj, int i, JsonObject jsonObject, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, str3, str4, num, bool, str5, str6, str7, obj, i, (i2 & 4096) != 0 ? null : jsonObject);
    }
}

package com.finogeeks.lib.applet.p012rest.model;

import android.webkit.URLUtil;
import com.finogeeks.lib.applet.d.filestore.b;
import com.finogeeks.lib.applet.db.entity.FinApplet;
import com.finogeeks.lib.applet.modules.common.CommonKt;
import com.finogeeks.lib.applet.modules.ext.s;
import com.finogeeks.lib.applet.modules.ext.u;
import com.finogeeks.lib.applet.modules.store.FinAppletType;
import com.finogeeks.lib.applet.sdk.model.Performance;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FinStoreApp.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bE\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\b\u0080\b\u0018\u0000 p2\u00020\u0001:\u0001pBù\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\"J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00108J\u0010\u0010M\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00108J\u0010\u0010N\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u00108J\u000b\u0010O\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u0011\u0010P\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001bHÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010R\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010?J\u000b\u0010S\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u0010\u0010T\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010?J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010X\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010?J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0007HÆ\u0003J\u0010\u0010[\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010+J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u000eHÆ\u0003J²\u0002\u0010^\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010_J\u0013\u0010`\u001a\u00020\u00152\b\u0010a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010b\u001a\u00020\u0007HÖ\u0001JT\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010\u00032\b\u0010f\u001a\u0004\u0018\u00010g2\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020\u00032\u0006\u0010k\u001a\u00020\u00032\u0014\u0010l\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010m2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010\u0003J\t\u0010o\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0018\u0010!\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0016\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010$R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00109\u001a\u0004\b7\u00108R\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00109\u001a\u0004\b\u0016\u00108R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010$R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010$R\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00109\u001a\u0004\b<\u00108R\u0018\u0010 \u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010$R\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010@\u001a\u0004\b>\u0010?R\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010@\u001a\u0004\bA\u0010?R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010@\u001a\u0004\bB\u0010?R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010$R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010E¨\u0006q"}, d2 = {"Lcom/finogeeks/lib/applet/rest/model/FinStoreApp;", "", "appId", "", "codeId", "name", "sequence", "", "developerId", "developerStatus", "created", "", "createdBy", "customData", "Lcom/finogeeks/lib/applet/rest/model/CustomData;", "version", "coreDescription", "logo", "groupId", "groupName", "inGrayRelease", "", "isTemp", "needCrt", "wechatLoginInfo", "Lcom/finogeeks/lib/applet/rest/model/WechatLoginInfo;", "appTag", "", "privacySettingType", "extInfo", "Lcom/google/gson/JsonElement;", "projectType", "preFetchUrl", "backgroundFetchUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/CustomData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/finogeeks/lib/applet/rest/model/WechatLoginInfo;Ljava/util/List;Ljava/lang/Integer;Lcom/google/gson/JsonElement;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getAppTag", "()Ljava/util/List;", "getBackgroundFetchUrl", "getCodeId", "getCoreDescription", "getCreated", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCreatedBy", "getCustomData", "()Lcom/finogeeks/lib/applet/rest/model/CustomData;", "getDeveloperId", "getDeveloperStatus", "()I", "getExtInfo", "()Lcom/google/gson/JsonElement;", "getGroupId", "getGroupName", "getInGrayRelease", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLogo", "getName", "getNeedCrt", "getPreFetchUrl", "getPrivacySettingType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getProjectType", "getSequence", "getVersion", "getWechatLoginInfo", "()Lcom/finogeeks/lib/applet/rest/model/WechatLoginInfo;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ILjava/lang/Long;Ljava/lang/String;Lcom/finogeeks/lib/applet/rest/model/CustomData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/finogeeks/lib/applet/rest/model/WechatLoginInfo;Ljava/util/List;Ljava/lang/Integer;Lcom/google/gson/JsonElement;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/finogeeks/lib/applet/rest/model/FinStoreApp;", "equals", "other", "hashCode", "toFinApplet", "Lcom/finogeeks/lib/applet/db/entity/FinApplet;", "requestType", Performance.EntryName.FRAMEWORK_INFO, "Lcom/finogeeks/lib/applet/rest/model/FrameworkInfo;", "appletStore", "Lcom/finogeeks/lib/applet/db/filestore/AppletStore;", "appType", "apiUrl", "extraData", "", "hashcode", "toString", "Companion", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final /* data */ class FinStoreApp {
    public static final int STATUS_BLOCK = 2;
    public static final int STATUS_DELAY = 3;
    public static final int STATUS_NORMAL = 1;

    @SerializedName("appId")
    private final String appId;

    @SerializedName("appTag")
    private final List<String> appTag;

    @SerializedName("backgroundFetchUrl")
    private final String backgroundFetchUrl;

    @SerializedName("codeId")
    private final String codeId;

    @SerializedName("coreDescription")
    private final String coreDescription;

    @SerializedName("created")
    private final Long created;

    @SerializedName("createdBy")
    private final String createdBy;

    @SerializedName("customData")
    private final CustomData customData;

    @SerializedName("developerId")
    private final String developerId;

    @SerializedName("developerStatus")
    private final int developerStatus;

    @SerializedName("extInfo")
    private final JsonElement extInfo;

    @SerializedName("groupId")
    private final String groupId;

    @SerializedName("groupName")
    private final String groupName;

    @SerializedName("inGrayRelease")
    private final Boolean inGrayRelease;

    @SerializedName("isTemp")
    private final Boolean isTemp;

    @SerializedName("logo")
    private final String logo;

    @SerializedName("name")
    private final String name;

    @SerializedName("needCrt")
    private final Boolean needCrt;

    @SerializedName("preFetchUrl")
    private final String preFetchUrl;

    @SerializedName("privacySettingType")
    private final Integer privacySettingType;

    @SerializedName("projectType")
    private final Integer projectType;

    @SerializedName("sequence")
    private final Integer sequence;

    @SerializedName("version")
    private final String version;

    @SerializedName("wechatLoginInfo")
    private final WechatLoginInfo wechatLoginInfo;

    public FinStoreApp(String str, String str2, String str3, Integer num, String str4, int i, Long l, String str5, CustomData customData, String str6, String str7, String str8, String str9, String str10, Boolean bool, Boolean bool2, Boolean bool3, WechatLoginInfo wechatLoginInfo, List<String> list, Integer num2, JsonElement jsonElement, Integer num3, String str11, String str12) {
        this.appId = str;
        this.codeId = str2;
        this.name = str3;
        this.sequence = num;
        this.developerId = str4;
        this.developerStatus = i;
        this.created = l;
        this.createdBy = str5;
        this.customData = customData;
        this.version = str6;
        this.coreDescription = str7;
        this.logo = str8;
        this.groupId = str9;
        this.groupName = str10;
        this.inGrayRelease = bool;
        this.isTemp = bool2;
        this.needCrt = bool3;
        this.wechatLoginInfo = wechatLoginInfo;
        this.appTag = list;
        this.privacySettingType = num2;
        this.extInfo = jsonElement;
        this.projectType = num3;
        this.preFetchUrl = str11;
        this.backgroundFetchUrl = str12;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCoreDescription() {
        return this.coreDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getInGrayRelease() {
        return this.inGrayRelease;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getIsTemp() {
        return this.isTemp;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getNeedCrt() {
        return this.needCrt;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final WechatLoginInfo getWechatLoginInfo() {
        return this.wechatLoginInfo;
    }

    public final List<String> component19() {
        return this.appTag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCodeId() {
        return this.codeId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Integer getPrivacySettingType() {
        return this.privacySettingType;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final JsonElement getExtInfo() {
        return this.extInfo;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Integer getProjectType() {
        return this.projectType;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPreFetchUrl() {
        return this.preFetchUrl;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getBackgroundFetchUrl() {
        return this.backgroundFetchUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeveloperId() {
        return this.developerId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDeveloperStatus() {
        return this.developerStatus;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getCreated() {
        return this.created;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCreatedBy() {
        return this.createdBy;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CustomData getCustomData() {
        return this.customData;
    }

    public final FinStoreApp copy(String appId, String codeId, String name, Integer sequence, String developerId, int developerStatus, Long created, String createdBy, CustomData customData, String version, String coreDescription, String logo, String groupId, String groupName, Boolean inGrayRelease, Boolean isTemp, Boolean needCrt, WechatLoginInfo wechatLoginInfo, List<String> appTag, Integer privacySettingType, JsonElement extInfo, Integer projectType, String preFetchUrl, String backgroundFetchUrl) {
        return new FinStoreApp(appId, codeId, name, sequence, developerId, developerStatus, created, createdBy, customData, version, coreDescription, logo, groupId, groupName, inGrayRelease, isTemp, needCrt, wechatLoginInfo, appTag, privacySettingType, extInfo, projectType, preFetchUrl, backgroundFetchUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinStoreApp)) {
            return false;
        }
        FinStoreApp finStoreApp = (FinStoreApp) other;
        return Intrinsics.areEqual(this.appId, finStoreApp.appId) && Intrinsics.areEqual(this.codeId, finStoreApp.codeId) && Intrinsics.areEqual(this.name, finStoreApp.name) && Intrinsics.areEqual(this.sequence, finStoreApp.sequence) && Intrinsics.areEqual(this.developerId, finStoreApp.developerId) && this.developerStatus == finStoreApp.developerStatus && Intrinsics.areEqual(this.created, finStoreApp.created) && Intrinsics.areEqual(this.createdBy, finStoreApp.createdBy) && Intrinsics.areEqual(this.customData, finStoreApp.customData) && Intrinsics.areEqual(this.version, finStoreApp.version) && Intrinsics.areEqual(this.coreDescription, finStoreApp.coreDescription) && Intrinsics.areEqual(this.logo, finStoreApp.logo) && Intrinsics.areEqual(this.groupId, finStoreApp.groupId) && Intrinsics.areEqual(this.groupName, finStoreApp.groupName) && Intrinsics.areEqual(this.inGrayRelease, finStoreApp.inGrayRelease) && Intrinsics.areEqual(this.isTemp, finStoreApp.isTemp) && Intrinsics.areEqual(this.needCrt, finStoreApp.needCrt) && Intrinsics.areEqual(this.wechatLoginInfo, finStoreApp.wechatLoginInfo) && Intrinsics.areEqual(this.appTag, finStoreApp.appTag) && Intrinsics.areEqual(this.privacySettingType, finStoreApp.privacySettingType) && Intrinsics.areEqual(this.extInfo, finStoreApp.extInfo) && Intrinsics.areEqual(this.projectType, finStoreApp.projectType) && Intrinsics.areEqual(this.preFetchUrl, finStoreApp.preFetchUrl) && Intrinsics.areEqual(this.backgroundFetchUrl, finStoreApp.backgroundFetchUrl);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final List<String> getAppTag() {
        return this.appTag;
    }

    public final String getBackgroundFetchUrl() {
        return this.backgroundFetchUrl;
    }

    public final String getCodeId() {
        return this.codeId;
    }

    public final String getCoreDescription() {
        return this.coreDescription;
    }

    public final Long getCreated() {
        return this.created;
    }

    public final String getCreatedBy() {
        return this.createdBy;
    }

    public final CustomData getCustomData() {
        return this.customData;
    }

    public final String getDeveloperId() {
        return this.developerId;
    }

    public final int getDeveloperStatus() {
        return this.developerStatus;
    }

    public final JsonElement getExtInfo() {
        return this.extInfo;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final Boolean getInGrayRelease() {
        return this.inGrayRelease;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getNeedCrt() {
        return this.needCrt;
    }

    public final String getPreFetchUrl() {
        return this.preFetchUrl;
    }

    public final Integer getPrivacySettingType() {
        return this.privacySettingType;
    }

    public final Integer getProjectType() {
        return this.projectType;
    }

    public final Integer getSequence() {
        return this.sequence;
    }

    public final String getVersion() {
        return this.version;
    }

    public final WechatLoginInfo getWechatLoginInfo() {
        return this.wechatLoginInfo;
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.codeId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num = this.sequence;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        String str4 = this.developerId;
        int iHashCode5 = (((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.developerStatus) * 31;
        Long l = this.created;
        int iHashCode6 = (iHashCode5 + (l != null ? l.hashCode() : 0)) * 31;
        String str5 = this.createdBy;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        CustomData customData = this.customData;
        int iHashCode8 = (iHashCode7 + (customData != null ? customData.hashCode() : 0)) * 31;
        String str6 = this.version;
        int iHashCode9 = (iHashCode8 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.coreDescription;
        int iHashCode10 = (iHashCode9 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.logo;
        int iHashCode11 = (iHashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.groupId;
        int iHashCode12 = (iHashCode11 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.groupName;
        int iHashCode13 = (iHashCode12 + (str10 != null ? str10.hashCode() : 0)) * 31;
        Boolean bool = this.inGrayRelease;
        int iHashCode14 = (iHashCode13 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.isTemp;
        int iHashCode15 = (iHashCode14 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        Boolean bool3 = this.needCrt;
        int iHashCode16 = (iHashCode15 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        WechatLoginInfo wechatLoginInfo = this.wechatLoginInfo;
        int iHashCode17 = (iHashCode16 + (wechatLoginInfo != null ? wechatLoginInfo.hashCode() : 0)) * 31;
        List<String> list = this.appTag;
        int iHashCode18 = (iHashCode17 + (list != null ? list.hashCode() : 0)) * 31;
        Integer num2 = this.privacySettingType;
        int iHashCode19 = (iHashCode18 + (num2 != null ? num2.hashCode() : 0)) * 31;
        JsonElement jsonElement = this.extInfo;
        int iHashCode20 = (iHashCode19 + (jsonElement != null ? jsonElement.hashCode() : 0)) * 31;
        Integer num3 = this.projectType;
        int iHashCode21 = (iHashCode20 + (num3 != null ? num3.hashCode() : 0)) * 31;
        String str11 = this.preFetchUrl;
        int iHashCode22 = (iHashCode21 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.backgroundFetchUrl;
        return iHashCode22 + (str12 != null ? str12.hashCode() : 0);
    }

    public final Boolean isTemp() {
        return this.isTemp;
    }

    public final FinApplet toFinApplet(String str, FrameworkInfo frameworkInfo, b appletStore, String appType, String apiUrl, Map<String, ? extends Object> map, String str2) {
        List<Package> packages;
        Intrinsics.checkParameterIsNotNull(appletStore, "appletStore");
        Intrinsics.checkParameterIsNotNull(appType, "appType");
        Intrinsics.checkParameterIsNotNull(apiUrl, "apiUrl");
        String strG = u.g(this.appId);
        CustomData customData = this.customData;
        List<SourceFile> sourceFile = customData != null ? customData.getSourceFile() : null;
        SourceFile sourceFile2 = (sourceFile == null || sourceFile.isEmpty()) ? null : sourceFile.get(0);
        String url = sourceFile2 != null ? sourceFile2.getUrl() : null;
        if (url != null && !StringsKt.isBlank(url) && !URLUtil.isNetworkUrl(url)) {
            url = apiUrl + url;
        }
        String str3 = url;
        String ftpkgUrl = sourceFile2 != null ? sourceFile2.getFtpkgUrl() : null;
        if (ftpkgUrl != null && !StringsKt.isBlank(ftpkgUrl) && !URLUtil.isNetworkUrl(ftpkgUrl)) {
            ftpkgUrl = apiUrl + ftpkgUrl;
        }
        String str4 = ftpkgUrl;
        if (sourceFile2 != null && (packages = sourceFile2.getPackages()) != null) {
            for (Package r8 : packages) {
                String fileUrl = r8 != null ? r8.getFileUrl() : null;
                if (fileUrl != null && !StringsKt.isBlank(fileUrl)) {
                    if (!URLUtil.isNetworkUrl(r8 != null ? r8.getFileUrl() : null) && r8 != null) {
                        r8.setFileUrl(apiUrl + r8.getFileUrl());
                    }
                }
                String ftpkgUrl2 = r8 != null ? r8.getFtpkgUrl() : null;
                if (ftpkgUrl2 != null && !StringsKt.isBlank(ftpkgUrl2)) {
                    if (!URLUtil.isNetworkUrl(r8 != null ? r8.getFtpkgUrl() : null) && r8 != null) {
                        r8.setFtpkgUrl(apiUrl + r8.getFtpkgUrl());
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        FinApplet finAppletA = appletStore.a(strG, appType.length() == 0 ? FinAppletType.RELEASE : FinAppletType.INSTANCE.parse(appType));
        HashMap map2 = new HashMap();
        String json = CommonKt.getGSon().toJson(this);
        Intrinsics.checkExpressionValueIsNotNull(json, "gSon.toJson(this)");
        map2.put(FinApplet.INFO_MAP_KEY_FIN_STORE_APP, json);
        String str5 = this.logo;
        if (!URLUtil.isNetworkUrl(str5)) {
            str5 = apiUrl + str5;
        }
        String str6 = this.codeId;
        String str7 = this.name;
        CustomData customData2 = this.customData;
        String detailDescription = customData2 != null ? customData2.getDetailDescription() : null;
        String str8 = this.coreDescription;
        String str9 = this.developerId;
        int i = this.developerStatus;
        String str10 = this.groupId;
        String str11 = this.groupName;
        String strG2 = u.g(finAppletA != null ? finAppletA.getPath() : null);
        String str12 = this.version;
        CustomData customData3 = this.customData;
        String strG3 = u.g(customData3 != null ? customData3.getVersionDescription() : null);
        int iIntValue = s.a(this.sequence).intValue();
        boolean zAreEqual = Intrinsics.areEqual((Object) this.inGrayRelease, (Object) true);
        String fileMd5 = sourceFile2 != null ? sourceFile2.getFileMd5() : null;
        String version = frameworkInfo != null ? frameworkInfo.getVersion() : null;
        List<Package> packages2 = sourceFile2 != null ? sourceFile2.getPackages() : null;
        long jLongValue = s.a(finAppletA != null ? Long.valueOf(finAppletA.getTimeLastUsed()) : null).longValue();
        int iIntValue2 = s.a(finAppletA != null ? Integer.valueOf(finAppletA.getNumberUsed()) : null).intValue();
        String hashcode = str2 != null ? str2 : finAppletA != null ? finAppletA.getHashcode() : null;
        boolean zAreEqual2 = Intrinsics.areEqual((Object) this.needCrt, (Object) true);
        String str13 = this.createdBy;
        long jLongValue2 = s.a(this.created).longValue();
        WechatLoginInfo wechatLoginInfo = this.wechatLoginInfo;
        List<String> list = this.appTag;
        Integer num = this.privacySettingType;
        int iIntValue3 = num != null ? num.intValue() : 0;
        Integer num2 = this.projectType;
        return new FinApplet(str, strG, str6, str7, appType, str5, detailDescription, str8, str3, str9, i, str10, str11, strG2, str12, strG3, iIntValue, zAreEqual, fileMd5, apiUrl, version, frameworkInfo, packages2, map2, jLongValue, iIntValue2, hashcode, zAreEqual2, str13, jLongValue2, wechatLoginInfo, list, iIntValue3, num2 != null ? num2.intValue() : 0, sourceFile2 != null ? sourceFile2.getPackageConfig() : null, map, str4, sourceFile2 != null ? sourceFile2.getFtpkgSha256() : null, this.preFetchUrl, this.backgroundFetchUrl);
    }

    public String toString() {
        return "FinStoreApp(appId=" + this.appId + ", codeId=" + this.codeId + ", name=" + this.name + ", sequence=" + this.sequence + ", developerId=" + this.developerId + ", developerStatus=" + this.developerStatus + ", created=" + this.created + ", createdBy=" + this.createdBy + ", customData=" + this.customData + ", version=" + this.version + ", coreDescription=" + this.coreDescription + ", logo=" + this.logo + ", groupId=" + this.groupId + ", groupName=" + this.groupName + ", inGrayRelease=" + this.inGrayRelease + ", isTemp=" + this.isTemp + ", needCrt=" + this.needCrt + ", wechatLoginInfo=" + this.wechatLoginInfo + ", appTag=" + this.appTag + ", privacySettingType=" + this.privacySettingType + ", extInfo=" + this.extInfo + ", projectType=" + this.projectType + ", preFetchUrl=" + this.preFetchUrl + ", backgroundFetchUrl=" + this.backgroundFetchUrl + ")";
    }
}

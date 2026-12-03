package com.finogeeks.lib.applet.sdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.umeng.analytics.AnalyticsConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Performance.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b=\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002^_B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B\u0087\u0002\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001dB\u0005¢\u0006\u0002\u0010\u001eJ\t\u0010V\u001a\u00020\u000eHÖ\u0001J\u0006\u0010W\u001a\u00020XJ\u0019\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u000eHÖ\u0001R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b&\u0010 \"\u0004\b'\u0010\"R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b,\u0010 \"\u0004\b-\u0010\"R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b.\u0010 \"\u0004\b/\u0010\"R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R\u001e\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b2\u0010 \"\u0004\b3\u0010\"R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010)\"\u0004\b5\u0010+R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b8\u0010 \"\u0004\b9\u0010\"R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010)\"\u0004\b;\u0010+R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010)\"\u0004\b=\u0010+R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\b>\u0010 \"\u0004\b?\u0010\"R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010)\"\u0004\bF\u0010+R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\bG\u0010A\"\u0004\bH\u0010CR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010)\"\u0004\bJ\u0010+R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010#\u001a\u0004\bK\u0010 \"\u0004\bL\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010)\"\u0004\bN\u0010+R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u0010\n\u0002\u0010S\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010)\"\u0004\bU\u0010+¨\u0006`"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/Performance;", "Landroid/os/Parcelable;", "entryType", "", "name", "(Ljava/lang/String;Ljava/lang/String;)V", "tag", AnalyticsConfig.RTD_START_TIME, "", "duration", "lazyLoadTime", "path", "referrerPath", "pageId", "", "referrerPageId", "navigationStart", "navigationType", "moduleName", "packageName", "packageSize", "initDataSendTime", "initDataRecvTime", "uri", "initiatorType", "transferSize", "", "domainLookupStart", "domainLookupEnd", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;)V", "()V", "getDomainLookupEnd", "()Ljava/lang/Long;", "setDomainLookupEnd", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getDomainLookupStart", "setDomainLookupStart", "getDuration", "setDuration", "getEntryType", "()Ljava/lang/String;", "setEntryType", "(Ljava/lang/String;)V", "getInitDataRecvTime", "setInitDataRecvTime", "getInitDataSendTime", "setInitDataSendTime", "getInitiatorType", "setInitiatorType", "getLazyLoadTime", "setLazyLoadTime", "getModuleName", "setModuleName", "getName", "setName", "getNavigationStart", "setNavigationStart", "getNavigationType", "setNavigationType", "getPackageName", "setPackageName", "getPackageSize", "setPackageSize", "getPageId", "()Ljava/lang/Integer;", "setPageId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPath", "setPath", "getReferrerPageId", "setReferrerPageId", "getReferrerPath", "setReferrerPath", "getStartTime", "setStartTime", "getTag", "setTag", "getTransferSize", "()Ljava/lang/Double;", "setTransferSize", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getUri", "setUri", "describeContents", "isInnerEntry", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "EntryName", "EntryType", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class Performance implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Creator();
    private Long domainLookupEnd;
    private Long domainLookupStart;
    private Long duration;
    private String entryType;
    private Long initDataRecvTime;
    private Long initDataSendTime;
    private String initiatorType;
    private Long lazyLoadTime;
    private String moduleName;
    private String name;
    private Long navigationStart;
    private String navigationType;
    private String packageName;
    private Long packageSize;
    private Integer pageId;
    private String path;
    private Integer referrerPageId;
    private String referrerPath;
    private Long startTime;
    private transient String tag;
    private Double transferSize;
    private String uri;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    public static class Creator implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel in) {
            Intrinsics.checkParameterIsNotNull(in, "in");
            if (in.readInt() != 0) {
                return new Performance();
            }
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new Performance[i];
        }
    }

    /* JADX INFO: compiled from: Performance.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/Performance$EntryName;", "", "()V", "APP_INFO", "", "APP_LAUNCH", "DOWNLOAD_FRAMEWORK", "DOWNLOAD_PACKAGE", "EVALUATE_SCRIPT", "FIRST_CONTENTFUL_PAINT", "FIRST_PAINT", "FIRST_RENDER", "FRAMEWORK_INFO", "LARGEST_CONTENTFUL_PAINT", "PROCESS_LAUNCH", "RESOURCE_TIMING", "ROUTE", "UNZIP_APP", "UNZIP_FRAMEWORK", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class EntryName {
        public static final String APP_INFO = "appInfo";
        public static final String APP_LAUNCH = "appLaunch";
        public static final String DOWNLOAD_FRAMEWORK = "downloadFramework";
        public static final String DOWNLOAD_PACKAGE = "downloadPackage";
        public static final String EVALUATE_SCRIPT = "evaluateScript";
        public static final String FIRST_CONTENTFUL_PAINT = "firstContentfulPaint";
        public static final String FIRST_PAINT = "firstPaint";
        public static final String FIRST_RENDER = "firstRender";
        public static final String FRAMEWORK_INFO = "frameworkInfo";
        public static final EntryName INSTANCE = new EntryName();
        public static final String LARGEST_CONTENTFUL_PAINT = "largestContentfulPaint";
        public static final String PROCESS_LAUNCH = "processLaunch";
        public static final String RESOURCE_TIMING = "resourceTiming";
        public static final String ROUTE = "route";
        public static final String UNZIP_APP = "unzipApp";
        public static final String UNZIP_FRAMEWORK = "unzipFramework";

        private EntryName() {
        }
    }

    /* JADX INFO: compiled from: Performance.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/model/Performance$EntryType;", "", "()V", "INNER", "", "LOAD_PACKAGE", "NAVIGATION", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class EntryType {
        public static final String INNER = "inner";
        public static final EntryType INSTANCE = new EntryType();
        public static final String LOAD_PACKAGE = "loadPackage";
        public static final String NAVIGATION = "navigation";

        private EntryType() {
        }
    }

    public Performance() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final Long getDomainLookupEnd() {
        return this.domainLookupEnd;
    }

    public final Long getDomainLookupStart() {
        return this.domainLookupStart;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final String getEntryType() {
        return this.entryType;
    }

    public final Long getInitDataRecvTime() {
        return this.initDataRecvTime;
    }

    public final Long getInitDataSendTime() {
        return this.initDataSendTime;
    }

    public final String getInitiatorType() {
        return this.initiatorType;
    }

    public final Long getLazyLoadTime() {
        return this.lazyLoadTime;
    }

    public final String getModuleName() {
        return this.moduleName;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getNavigationStart() {
        return this.navigationStart;
    }

    public final String getNavigationType() {
        return this.navigationType;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final Long getPackageSize() {
        return this.packageSize;
    }

    public final Integer getPageId() {
        return this.pageId;
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getReferrerPageId() {
        return this.referrerPageId;
    }

    public final String getReferrerPath() {
        return this.referrerPath;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getTag() {
        return this.tag;
    }

    public final Double getTransferSize() {
        return this.transferSize;
    }

    public final String getUri() {
        return this.uri;
    }

    public final boolean isInnerEntry() {
        if (Intrinsics.areEqual(this.entryType, "inner")) {
            return true;
        }
        return (Intrinsics.areEqual(this.name, EntryName.ROUTE) ^ true) && (Intrinsics.areEqual(this.name, EntryName.APP_LAUNCH) ^ true) && (Intrinsics.areEqual(this.name, EntryName.FIRST_RENDER) ^ true) && (Intrinsics.areEqual(this.name, EntryName.FIRST_PAINT) ^ true) && (Intrinsics.areEqual(this.name, EntryName.FIRST_CONTENTFUL_PAINT) ^ true) && (Intrinsics.areEqual(this.name, EntryName.LARGEST_CONTENTFUL_PAINT) ^ true) && (Intrinsics.areEqual(this.name, EntryName.EVALUATE_SCRIPT) ^ true) && (Intrinsics.areEqual(this.name, EntryName.DOWNLOAD_PACKAGE) ^ true) && (Intrinsics.areEqual(this.name, EntryName.RESOURCE_TIMING) ^ true);
    }

    public final void setDomainLookupEnd(Long l) {
        this.domainLookupEnd = l;
    }

    public final void setDomainLookupStart(Long l) {
        this.domainLookupStart = l;
    }

    public final void setDuration(Long l) {
        this.duration = l;
    }

    public final void setEntryType(String str) {
        this.entryType = str;
    }

    public final void setInitDataRecvTime(Long l) {
        this.initDataRecvTime = l;
    }

    public final void setInitDataSendTime(Long l) {
        this.initDataSendTime = l;
    }

    public final void setInitiatorType(String str) {
        this.initiatorType = str;
    }

    public final void setLazyLoadTime(Long l) {
        this.lazyLoadTime = l;
    }

    public final void setModuleName(String str) {
        this.moduleName = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNavigationStart(Long l) {
        this.navigationStart = l;
    }

    public final void setNavigationType(String str) {
        this.navigationType = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setPackageSize(Long l) {
        this.packageSize = l;
    }

    public final void setPageId(Integer num) {
        this.pageId = num;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setReferrerPageId(Integer num) {
        this.referrerPageId = num;
    }

    public final void setReferrerPath(String str) {
        this.referrerPath = str;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public final void setTransferSize(Double d) {
        this.transferSize = d;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkParameterIsNotNull(parcel, "parcel");
        parcel.writeInt(1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Performance(String entryType, String name) {
        this();
        Intrinsics.checkParameterIsNotNull(entryType, "entryType");
        Intrinsics.checkParameterIsNotNull(name, "name");
        this.entryType = entryType;
        this.name = name;
    }

    public /* synthetic */ Performance(String str, String str2, String str3, Long l, Long l2, Long l3, String str4, String str5, Integer num, Integer num2, Long l4, String str6, String str7, String str8, Long l5, Long l6, Long l7, String str9, String str10, Double d, Long l8, Long l9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : l3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : num, (i & 512) != 0 ? null : num2, (i & 1024) != 0 ? null : l4, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? null : str8, (i & 16384) != 0 ? null : l5, (32768 & i) != 0 ? null : l6, (65536 & i) != 0 ? null : l7, (131072 & i) != 0 ? null : str9, (262144 & i) != 0 ? null : str10, (524288 & i) != 0 ? null : d, (1048576 & i) != 0 ? null : l8, (i & 2097152) != 0 ? null : l9);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Performance(String entryType, String name, String str, Long l, Long l2, Long l3, String str2, String str3, Integer num, Integer num2, Long l4, String str4, String str5, String str6, Long l5, Long l6, Long l7, String str7, String str8, Double d, Long l8, Long l9) {
        this(entryType, name);
        Intrinsics.checkParameterIsNotNull(entryType, "entryType");
        Intrinsics.checkParameterIsNotNull(name, "name");
        this.tag = str;
        this.startTime = l;
        this.duration = l2;
        this.lazyLoadTime = l3;
        this.path = str2;
        this.referrerPath = str3;
        this.pageId = num;
        this.referrerPageId = num2;
        this.navigationStart = l4;
        this.navigationType = str4;
        this.moduleName = str5;
        this.packageName = str6;
        this.packageSize = l5;
        this.initDataSendTime = l6;
        this.initDataRecvTime = l7;
        this.uri = str7;
        this.initiatorType = str8;
        this.transferSize = d;
        this.domainLookupStart = l8;
        this.domainLookupEnd = l9;
    }
}

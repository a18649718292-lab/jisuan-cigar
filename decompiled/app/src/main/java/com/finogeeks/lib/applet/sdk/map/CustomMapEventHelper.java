package com.finogeeks.lib.applet.sdk.map;

import com.finogeeks.lib.applet.main.host.Host;
import com.huawei.hms.mlsdk.common.AgConnectInfo;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CustomMapEventHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ%\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014JE\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0018¢\u0006\u0002\u0010\u0019J%\u0010\u001a\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J.\u0010\u001b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u009b\u0001\u0010\u001d\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010+J&\u0010,\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010-\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010.\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010\u0004R$\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048@@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u00060"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHelper;", "", "()V", "<set-?>", "Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler;", "eventHandler", "getEventHandler$finapplet_release", "()Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler;", "notifyOnAnchorPointTap", "", "host", "Lcom/finogeeks/lib/applet/main/host/Host;", "mapId", "", "longitude", "", "latitude", "notifyOnCalloutTap", "markerId", "", "(Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;Ljava/lang/Long;)V", "notifyOnMarkerClusterClick", "clusterId", "markerIds", "", "(Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;Ljava/lang/Long;DDLjava/util/List;)V", "notifyOnMarkerTap", "notifyOnPOITap", "poiName", "notifyOnRegionChange", "begin", "", "causedBy", "rotate", "", "skew", "scale", "centerLocationLng", "centerLocationLat", "southwestLng", "southwestLat", "northeastLng", "northeastLat", "(Lcom/finogeeks/lib/applet/main/host/Host;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "notifyOnTap", "notifyOnUpdated", "setEventHandler", "handler", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class CustomMapEventHelper {
    public static final CustomMapEventHelper INSTANCE = new CustomMapEventHelper();
    private static CustomMapEventHandler eventHandler;

    private CustomMapEventHelper() {
    }

    public final /* synthetic */ CustomMapEventHandler getEventHandler$finapplet_release() {
        return eventHandler;
    }

    public final void notifyOnAnchorPointTap(Host host, String mapId, double longitude, double latitude) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(mapId, "mapId");
        a.a.a(host, mapId, "anchorpointtap", (16 & 8) != 0 ? null : new JSONObject().put("longitude", longitude).put("latitude", latitude), (16 & 16) != 0 ? null : null);
    }

    public final void notifyOnCalloutTap(Host host, String mapId, Long markerId) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(mapId, "mapId");
        JSONObject jSONObject = new JSONObject();
        Object obj = markerId;
        if (markerId == null) {
            obj = JSONObject.NULL;
        }
        a.a.a(host, mapId, "callouttap", (16 & 8) != 0 ? null : jSONObject.put("markerId", obj), (16 & 16) != 0 ? null : null);
    }

    public final void notifyOnMarkerClusterClick(Host host, String mapId, Long clusterId, double latitude, double longitude, List<Long> markerIds) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(mapId, "mapId");
        Intrinsics.checkParameterIsNotNull(markerIds, "markerIds");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mapId", mapId);
        JSONObject jSONObject2 = new JSONObject();
        if (clusterId != null) {
            jSONObject2.put("clusterId", clusterId.longValue());
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("longitude", longitude);
        jSONObject3.put("latitude", latitude);
        jSONObject2.put("center", jSONObject3);
        jSONObject2.put("markerIds", new JSONArray((Collection) markerIds));
        jSONObject.put("cluster", jSONObject2);
        String string = jSONObject.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "JSONObject().apply {\n   …  })\n        }.toString()");
        a.a.a(host, "mapMarkerClusterClick", string);
    }

    public final void notifyOnMarkerTap(Host host, String mapId, Long markerId) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(mapId, "mapId");
        JSONObject jSONObject = new JSONObject();
        Object obj = markerId;
        if (markerId == null) {
            obj = JSONObject.NULL;
        }
        a.a.a(host, mapId, "markertap", (16 & 8) != 0 ? null : jSONObject.put("markerId", obj), (16 & 16) != 0 ? null : null);
    }

    public final void notifyOnPOITap(Host host, String mapId, String poiName, double longitude, double latitude) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(mapId, "mapId");
        Intrinsics.checkParameterIsNotNull(poiName, "poiName");
        a.a.a(host, mapId, "poitap", (16 & 8) != 0 ? null : new JSONObject().put("name", poiName).put("longitude", longitude).put("latitude", latitude), (16 & 16) != 0 ? null : null);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void notifyOnRegionChange(Host host, String mapId, boolean begin, String causedBy, Float rotate, Float skew, Float scale, Double centerLocationLng, Double centerLocationLat, Double southwestLng, Double southwestLat, Double northeastLng, Double northeastLat) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(mapId, "mapId");
        String str = begin ? "begin" : "end";
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", str);
        if (begin) {
            jSONObject.put("causedBy", causedBy);
        } else {
            jSONObject.put("rotate", rotate);
            jSONObject.put("skew", skew);
            jSONObject.put("scale", scale);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("longitude", centerLocationLng);
            jSONObject2.put("latitude", centerLocationLat);
            jSONObject.put("centerLocation", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("longitude", southwestLng);
            jSONObject4.put("latitude", southwestLat);
            jSONObject3.put("southwest", jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("longitude", northeastLng);
            jSONObject5.put("latitude", northeastLat);
            jSONObject3.put("northeast", jSONObject5);
            jSONObject.put(AgConnectInfo.AgConnectKey.REGION, jSONObject3);
        }
        a.a.a(host, mapId, "regionchange", jSONObject, new JSONObject().put("type", str));
    }

    public final void notifyOnTap(Host host, String mapId, double longitude, double latitude) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(mapId, "mapId");
        a.a.a(host, mapId, "tap", (16 & 8) != 0 ? null : new JSONObject().put("longitude", longitude).put("latitude", latitude), (16 & 16) != 0 ? null : null);
    }

    public final void notifyOnUpdated(Host host, String mapId) throws JSONException {
        Intrinsics.checkParameterIsNotNull(host, "host");
        Intrinsics.checkParameterIsNotNull(mapId, "mapId");
        a.a.a(host, mapId, "updated", (16 & 8) != 0 ? null : null, (16 & 16) != 0 ? null : null);
    }

    public final void setEventHandler(CustomMapEventHandler handler) {
        eventHandler = handler;
    }
}

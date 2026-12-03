package com.finogeeks.lib.applet.sdk.map;

import androidx.fragment.app.Fragment;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CustomMapEventHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0002\f\rJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u000e"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler;", "", "handleInsertMap", "Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler$InsertResult;", "params", "", "handleRemoveMap", "Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler$HandleResult;", "mapIds", "", "handleUpdateMap", "handleUpdateMapMarkers", "HandleResult", "InsertResult", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public interface CustomMapEventHandler {

    /* JADX INFO: compiled from: CustomMapEventHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler$HandleResult;", "", "errMsg", "", "(Ljava/lang/String;)V", "getErrMsg", "()Ljava/lang/String;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static class HandleResult {
        private final String errMsg;

        public HandleResult(String str) {
            this.errMsg = str;
        }

        public String getErrMsg() {
            return this.errMsg;
        }
    }

    /* JADX INFO: compiled from: CustomMapEventHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler$InsertResult;", "Lcom/finogeeks/lib/applet/sdk/map/CustomMapEventHandler$HandleResult;", "errMsg", "", "mapFragment", "Landroidx/fragment/app/Fragment;", "(Ljava/lang/String;Landroidx/fragment/app/Fragment;)V", "getErrMsg", "()Ljava/lang/String;", "getMapFragment", "()Landroidx/fragment/app/Fragment;", "finapplet_release"}, k = 1, mv = {1, 1, 16})
    public static final class InsertResult extends HandleResult {
        private final String errMsg;
        private final Fragment mapFragment;

        public InsertResult(String str, Fragment fragment) {
            super(str);
            this.errMsg = str;
            this.mapFragment = fragment;
        }

        @Override // com.finogeeks.lib.applet.sdk.map.CustomMapEventHandler.HandleResult
        public String getErrMsg() {
            return this.errMsg;
        }

        public final Fragment getMapFragment() {
            return this.mapFragment;
        }
    }

    InsertResult handleInsertMap(String params);

    HandleResult handleRemoveMap(List<String> mapIds);

    HandleResult handleUpdateMap(String params);

    HandleResult handleUpdateMapMarkers(String params);
}

package com.finogeeks.lib.applet.media.p006video.cast;

import com.finogeeks.lib.applet.modules.log.FLog;
import kotlin.Metadata;

/* JADX INFO: compiled from: DLNACastHandlerHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0002J\u0006\u0010\t\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/finogeeks/lib/applet/media/video/cast/DLNACastHandlerHelper;", "", "()V", "TAG", "", "castHandler", "Lcom/finogeeks/lib/applet/media/video/cast/DLNACastHandler;", "clazzPath", "createDLNACastHandler", "getDLNACastHandler", "finapplet_release"}, k = 1, mv = {1, 1, 16})
public final class DLNACastHandlerHelper {
    public static final DLNACastHandlerHelper INSTANCE = new DLNACastHandlerHelper();
    private static final String TAG = "DLNACastHandlerHelper";
    private static DLNACastHandler castHandler = null;
    private static final String clazzPath = "com.finogeeks.mop.cast.apis.FinDLNACastServiceFactory";

    private DLNACastHandlerHelper() {
    }

    private final DLNACastHandler createDLNACastHandler() throws IllegalAccessException, InstantiationException {
        try {
            DLNACastHandler dLNACastHandlerCreateCastService = castHandler;
            if (dLNACastHandlerCreateCastService == null) {
                Object objNewInstance = Class.forName(clazzPath).newInstance();
                if (!(objNewInstance instanceof AbsFinDLNACastHandlerFactory)) {
                    objNewInstance = null;
                }
                AbsFinDLNACastHandlerFactory absFinDLNACastHandlerFactory = (AbsFinDLNACastHandlerFactory) objNewInstance;
                dLNACastHandlerCreateCastService = absFinDLNACastHandlerFactory != null ? absFinDLNACastHandlerFactory.createCastService() : null;
                castHandler = dLNACastHandlerCreateCastService;
            }
            return dLNACastHandlerCreateCastService;
        } catch (ClassNotFoundException unused) {
            FLog.d$default(TAG, "Cast library is not imported or cast library classpath is tampered. The current usage path is ：com.finogeeks.mop.cast.apis.FinDLNACastServiceFactory", null, 4, null);
            return null;
        }
    }

    public final DLNACastHandler getDLNACastHandler() throws IllegalAccessException, InstantiationException {
        DLNACastHandler dLNACastHandlerCreateDLNACastHandler = createDLNACastHandler();
        return dLNACastHandlerCreateDLNACastHandler != null ? dLNACastHandlerCreateDLNACastHandler : new DefaultDLNACastHandler();
    }
}

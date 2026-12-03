package com.dothantech.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.dothantech.common.l;
import com.dothantech.common.w;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class DzWindow {
    public static final w Log = w.a("DzWindow");

    public enum ViewInfoType {
        All,
        Valid,
        Visible
    }

    protected static Object getWindowManager() {
        Class<?> cls;
        Object objInvoke;
        try {
            cls = Class.forName("android.view.WindowManagerGlobal");
            try {
                Log.c("DzWindow.getWindowManager() with android.view.WindowManagerGlobal");
            } catch (ClassNotFoundException unused) {
                Log.c("DzWindow.getWindowManager() without android.view.WindowManagerGlobal");
            }
        } catch (ClassNotFoundException unused2) {
            cls = null;
        }
        if (cls != null) {
            Method methodA = l.a(cls, "getInstance", (Class<?>[]) null);
            if (methodA == null) {
                Log.f("DzWindow.getWindowManager() failed for getInstance failed.");
                return null;
            }
            try {
                objInvoke = methodA.invoke(null, null);
            } catch (IllegalAccessException unused3) {
                Log.f("DzWindow.getWindowManager() failed for getInstance failed for IllegalAccessException.");
                return null;
            } catch (IllegalArgumentException unused4) {
                Log.f("DzWindow.getWindowManager() failed for getInstance failed for IllegalArgumentException.");
                return null;
            } catch (InvocationTargetException unused5) {
                Log.f("DzWindow.getWindowManager() failed for getInstance failed for InvocationTargetException.");
                return null;
            }
        } else {
            try {
                Method methodA2 = l.a(Class.forName("android.view.WindowManagerImpl"), "getDefault", (Class<?>[]) null);
                if (methodA2 == null) {
                    Log.f("DzWindow.getWindowManager() failed for getDefault failed.");
                    return null;
                }
                try {
                    objInvoke = methodA2.invoke(null, null);
                } catch (IllegalAccessException unused6) {
                    Log.f("DzWindow.getWindowManager() failed for getDefault failed for IllegalAccessException.");
                    return null;
                } catch (IllegalArgumentException unused7) {
                    Log.f("DzWindow.getWindowManager() failed for getDefault failed for IllegalArgumentException.");
                    return null;
                } catch (InvocationTargetException unused8) {
                    Log.f("DzWindow.getWindowManager() failed for getDefault failed for InvocationTargetException.");
                    return null;
                }
            } catch (ClassNotFoundException unused9) {
                Log.f("DzWindow.getWindowManager() failed for android.view.WindowManagerImpl class not found.");
                return null;
            }
        }
        if (objInvoke == null) {
            Log.f("DzWindow.getWindowManager() failed for return value is null.");
        }
        return objInvoke;
    }

    public static ArrayList<ViewInfo> getViewInfos() {
        try {
            Object windowManager = getWindowManager();
            if (windowManager == null) {
                return null;
            }
            ArrayList<ViewInfo> arrayList = new ArrayList<>();
            Object objB = l.b(windowManager, "mRoots");
            if (objB != null) {
                if (objB instanceof Iterable) {
                    for (Object obj : (Iterable) objB) {
                        try {
                            arrayList.add(new ViewInfo(obj));
                        } catch (Throwable unused) {
                            Log.c("DzWindow.getViewInfos() new ViewInfo(%s) failed.", obj);
                        }
                    }
                } else {
                    for (Object obj2 : (Object[]) objB) {
                        try {
                            arrayList.add(new ViewInfo(obj2));
                        } catch (Throwable unused2) {
                            Log.c("DzWindow.getViewInfos() new ViewInfo(%s) failed.", obj2);
                        }
                    }
                }
            }
            return arrayList;
        } catch (ClassCastException e) {
            Log.d("DzWindow.getViewInfos() failed for %s", e.toString());
            return null;
        } catch (Throwable th) {
            Log.d("DzWindow.getViewInfos() failed for %s", th.toString());
            return null;
        }
    }

    public static int getViewCount() {
        return getViewCount(ViewInfoType.Visible);
    }

    public static int getViewCount(ViewInfoType viewInfoType) {
        ArrayList<ViewInfo> viewInfos = getViewInfos();
        int i = 0;
        if (viewInfos == null) {
            return 0;
        }
        for (ViewInfo viewInfo : viewInfos) {
            int i2 = AnonymousClass1.$SwitchMap$com$dothantech$view$DzWindow$ViewInfoType[viewInfoType.ordinal()];
            if (i2 == 1) {
                if (viewInfo.mActivity != null) {
                    i++;
                }
            } else if (i2 != 2 || (viewInfo.mActivity != null && viewInfo.mAppVisible)) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: com.dothantech.view.DzWindow$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dothantech$view$DzWindow$ViewInfoType;

        static {
            int[] iArr = new int[ViewInfoType.values().length];
            $SwitchMap$com$dothantech$view$DzWindow$ViewInfoType = iArr;
            try {
                iArr[ViewInfoType.Valid.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dothantech$view$DzWindow$ViewInfoType[ViewInfoType.Visible.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static ArrayList<ViewInfo> getViewInfos(Class<?> cls) {
        ArrayList<ViewInfo> viewInfos;
        if (cls == null || (viewInfos = getViewInfos()) == null) {
            return null;
        }
        ArrayList<ViewInfo> arrayList = new ArrayList<>();
        for (ViewInfo viewInfo : viewInfos) {
            if (viewInfo.mActivity != null && viewInfo.mActivity.getClass() == cls) {
                arrayList.add(viewInfo);
            }
        }
        return arrayList;
    }

    public static ArrayList<ViewInfo> getViewInfos(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.indexOf(46) >= 0) {
            try {
                return getViewInfos(Class.forName(str));
            } catch (ClassNotFoundException e) {
                Log.d("DzWindow.getViewInfos(%s) failed for %s", str, e.toString());
                return null;
            }
        }
        ArrayList<ViewInfo> viewInfos = getViewInfos();
        if (viewInfos == null) {
            return null;
        }
        ArrayList<ViewInfo> arrayList = new ArrayList<>();
        for (ViewInfo viewInfo : viewInfos) {
            if (viewInfo.mActivity != null && viewInfo.mActivity.getClass().getSimpleName() == str) {
                arrayList.add(viewInfo);
            }
        }
        return arrayList;
    }

    public static ArrayList<ViewInfo> getViewInfosByTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            return getViewInfos();
        }
        ArrayList<ViewInfo> viewInfos = getViewInfos();
        if (viewInfos == null) {
            return null;
        }
        ArrayList<ViewInfo> arrayList = new ArrayList<>();
        for (ViewInfo viewInfo : viewInfos) {
            if (viewInfo.mActivity != null && viewInfo.mTitle != null && str.equalsIgnoreCase(viewInfo.mTitle.toString())) {
                arrayList.add(viewInfo);
            }
        }
        return arrayList;
    }

    public static ViewInfo getActiveViewInfo() {
        ArrayList<ViewInfo> viewInfos = getViewInfos();
        ViewInfo viewInfo = null;
        if (viewInfos != null && viewInfos.size() > 0) {
            for (int size = viewInfos.size() - 1; size >= 0; size--) {
                ViewInfo viewInfo2 = viewInfos.get(size);
                if (viewInfo2.mActivity != null) {
                    if (viewInfo2.mAppVisible) {
                        return viewInfo2;
                    }
                    if (viewInfo == null) {
                        viewInfo = viewInfo2;
                    }
                }
            }
        }
        return viewInfo;
    }

    public static Activity getActiveActivity() {
        ViewInfo activeViewInfo = getActiveViewInfo();
        if (activeViewInfo != null) {
            return activeViewInfo.mActivity;
        }
        return null;
    }

    public static ViewInfo getMainViewInfo() {
        ArrayList<ViewInfo> viewInfos = getViewInfos();
        ViewInfo viewInfo = null;
        if (viewInfos != null && viewInfos.size() > 0) {
            for (int i = 0; i < viewInfos.size(); i++) {
                ViewInfo viewInfo2 = viewInfos.get(i);
                if (viewInfo2.mActivity != null) {
                    if (viewInfo2.mAppVisible) {
                        return viewInfo2;
                    }
                    if (viewInfo == null) {
                        viewInfo = viewInfo2;
                    }
                }
            }
        }
        return viewInfo;
    }

    public static Activity getMainActivity() {
        ViewInfo mainViewInfo = getMainViewInfo();
        if (mainViewInfo != null) {
            return mainViewInfo.mActivity;
        }
        return null;
    }

    public static int backToMainActivity() {
        ArrayList<ViewInfo> viewInfos = getViewInfos();
        int i = 0;
        if (viewInfos != null && viewInfos.size() > 0) {
            int i2 = -1;
            for (int i3 = 0; i3 < viewInfos.size(); i3++) {
                ViewInfo viewInfo = viewInfos.get(i3);
                if (viewInfo.mActivity != null) {
                    if (viewInfo.mAppVisible) {
                        i2 = i3;
                        break;
                    }
                    if (i2 < 0) {
                        i2 = i3;
                    }
                }
            }
            if (i2 < 0) {
                return 0;
            }
            for (int size = viewInfos.size() - 1; size > i2; size--) {
                ViewInfo viewInfo2 = viewInfos.get(size);
                if (viewInfo2.mActivity != null) {
                    try {
                        viewInfo2.mActivity.finish();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    i++;
                }
            }
        }
        return i;
    }

    public static Activity getActivity(Class<?> cls) {
        ArrayList<ViewInfo> viewInfos = getViewInfos(cls);
        if (viewInfos == null || viewInfos.size() <= 0) {
            return null;
        }
        return viewInfos.get(viewInfos.size() - 1).mActivity;
    }

    public static Activity getActivity(String str) {
        ArrayList<ViewInfo> viewInfos = getViewInfos(str);
        if (viewInfos == null || viewInfos.size() <= 0) {
            return null;
        }
        return viewInfos.get(viewInfos.size() - 1).mActivity;
    }

    public static Activity getActivityByTitle(String str) {
        ArrayList<ViewInfo> viewInfosByTitle = getViewInfosByTitle(str);
        if (viewInfosByTitle == null || viewInfosByTitle.size() <= 0) {
            return null;
        }
        return viewInfosByTitle.get(viewInfosByTitle.size() - 1).mActivity;
    }

    public static class ViewInfo {
        public final Activity mActivity;
        public final boolean mAppVisible;
        public final Context mContext;
        public final Object mRoot;
        public final CharSequence mTitle;
        public final View mView;

        public ViewInfo(Object obj) {
            this.mRoot = obj;
            this.mAppVisible = l.a(obj, "mAppVisible");
            View view = (View) l.b(obj, "mView");
            this.mView = view;
            View childAt = view instanceof ViewGroup ? ((ViewGroup) view).getChildAt(0) : null;
            Context context = (childAt != null ? childAt : view).getContext();
            this.mContext = context;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            this.mActivity = activity;
            this.mTitle = activity != null ? activity.getTitle() : null;
        }

        public int getTaskId() {
            Activity activity = this.mActivity;
            if (activity == null) {
                return 0;
            }
            return activity.getTaskId();
        }

        public String toString() {
            Context context = this.mContext;
            return String.format("ViewInfo.%s [TaskId=%d, mTitle=%s, mAppVisible=%s]", context == null ? null : context.getClass().getSimpleName(), Integer.valueOf(getTaskId()), this.mTitle, Boolean.valueOf(this.mAppVisible));
        }
    }
}

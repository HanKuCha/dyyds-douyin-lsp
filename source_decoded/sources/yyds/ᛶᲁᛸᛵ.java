package yyds;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.Log;
import android.view.View;
import com.kongzue.dialogx.util.DialogXFloatingWindowActivity;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲁᛸᛵ implements Application.ActivityLifecycleCallbacks {
    public static ᛶᲁᛸᛵ ᛶᛴᛵᲁ;
    public static Application ᲈᛵᲇᛶ;

    public static Application ᛶᛴᛵᲁ() {
        Application application = ᲈᛵᲇᛶ;
        if (application != null) {
            return application;
        }
        try {
            try {
                try {
                    return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
                } catch (Exception unused) {
                    Class<?> cls = Class.forName("android.app.ActivityThread");
                    return (Application) cls.getDeclaredMethod("getApplication", null).invoke(cls.getDeclaredMethod("currentActivityThread", null).invoke(null, null), null);
                }
            } catch (Exception unused2) {
                return null;
            }
        } catch (Exception unused3) {
            return (Application) Class.forName("android.app.AppGlobals").getMethod("getInitialApplication", null).invoke(null, null);
        }
    }

    public static void ᲇᛲᛲᛳ(Context context, ᛴᛶᛲᲀ r1) {
        if (context == null) {
            Application application = ᲈᛵᲇᛶ;
            if (application != null) {
                ᲇᛲᛲᛳ(application, r1);
                return;
            }
            return;
        }
        Application application2 = (Application) context.getApplicationContext();
        if (application2 == null) {
            WeakReference weakReference = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
            Log.e(">>>", "DialogX 未初始化(E1)。\n请检查是否在启动对话框前进行初始化操作，使用以下代码进行初始化：\nDialogX.init(context);\n\n另外建议您前往查看 DialogX 的文档进行使用：https://github.com/kongzue/DialogX");
            return;
        }
        ᲈᛵᲇᛶ = application2;
        ᛶᲁᛸᛵ r2 = ᛶᛴᛵᲁ;
        if (r2 != null) {
            application2.unregisterActivityLifecycleCallbacks(r2);
        }
        ᛶᲁᛸᛵ r3 = new ᛶᲁᛸᛵ();
        ᛶᛴᛵᲁ = r3;
        application2.registerActivityLifecycleCallbacks(r3);
    }

    public static Activity ᲈᛵᲇᛶ() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            if (arrayMap.size() < 1) {
                return null;
            }
            for (Object obj : arrayMap.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("paused");
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField("activity");
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity instanceof DialogXFloatingWindowActivity) {
            return;
        }
        ᛱᛴᲀᲁ.ᲇᲈᛷᲈ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (ᛱᛴᲀᲁ.ᛵᲇᛴᲇ() == activity) {
            WeakReference weakReference = ᛱᛴᲀᲁ.ᲇᲈᛷᲈ;
            if (weakReference != null) {
                weakReference.clear();
            }
            ᛱᛴᲀᲁ.ᲇᲈᛷᲈ = null;
            WeakReference weakReference2 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreDestroyed(Activity activity) {
        ᛱᛴᲀᲁ.ᲇᛵᲀᛷ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreResumed(Activity activity) {
        if (activity.isDestroyed() || activity.isFinishing() || (activity instanceof DialogXFloatingWindowActivity)) {
            return;
        }
        ᛱᛴᲀᲁ.ᲇᲈᛷᲈ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (activity.isDestroyed() || activity.isFinishing() || (activity instanceof DialogXFloatingWindowActivity) || ᛱᛴᲀᲁ.ᛳᲈᲁᛲ == null) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(ᛱᛴᲀᲁ.ᛳᲈᲁᛲ);
        for (int size = copyOnWriteArrayList.size() - 1; size >= 0; size--) {
            ᛱᛴᲀᲁ r1 = (ᛱᛴᲀᲁ) copyOnWriteArrayList.get(size);
            if (r1.ᛵᛷᛶ() == activity && r1.ᛲᛴᲁᛷ && r1.ᛲᛴᲁᛷ() != null) {
                View viewFindViewById = r1.ᛲᛴᲁᛷ().findViewById(1711866044);
                if (viewFindViewById instanceof DialogXBaseRelativeLayout) {
                    DialogXBaseRelativeLayout dialogXBaseRelativeLayout = (DialogXBaseRelativeLayout) viewFindViewById;
                    if (dialogXBaseRelativeLayout.ᲁᲈᲁᛶ) {
                        View viewFindFocus = dialogXBaseRelativeLayout.findFocus();
                        if (viewFindFocus == null || viewFindFocus == dialogXBaseRelativeLayout) {
                            dialogXBaseRelativeLayout.requestFocus();
                            return;
                        } else {
                            viewFindFocus.requestFocus();
                            return;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (ᲈᛵᲇᛶ == null) {
            ᛱᛴᲀᲁ.ᛶᛱᛳᛸ(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}

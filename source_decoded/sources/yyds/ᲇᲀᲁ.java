package yyds;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᲁ implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        ᛲᲁᛵᛶ.ᛸᛲᛵᲁ.add(activity);
        ᛲᲁᛵᛶ r2 = ᛲᲁᛵᛶ.ᛶᛴᛵᲁ;
        ᛲᲁᛵᛶ.ᛶᛴᛵᲁ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ᛲᲁᛵᛶ.ᛸᛲᛵᲁ.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        ᛲᲁᛵᛶ.ᛸᛲᛵᲁ.add(activity);
        Application application = (Application) ᛲᲁᛵᛶ.ᲁᲈᲁᛶ.get();
        if (application != null) {
            ᛲᲁᛵᛶ r4 = ᛲᲁᛵᛶ.ᛶᛴᛵᲁ;
            ᛲᲁᛵᛶ.ᛶᛴᛵᲁ(application);
        }
        ᛲᲁᛵᛶ r2 = ᛲᲁᛵᛶ.ᛶᛴᛵᲁ;
        ᛲᲁᛵᛶ.ᛶᛴᛵᲁ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreResumed(Activity activity) {
        Application application = (Application) ᛲᲁᛵᛶ.ᲁᲈᲁᛶ.get();
        if (application != null) {
            ᛲᲁᛵᛶ r0 = ᛲᲁᛵᛶ.ᛶᛴᛵᲁ;
            ᛲᲁᛵᛶ.ᛶᛴᛵᲁ(application);
        }
        ᛲᲁᛵᛶ r2 = ᛲᲁᛵᛶ.ᛶᛴᛵᲁ;
        ᛲᲁᛵᛶ.ᛶᛴᛵᲁ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ᛲᲁᛵᛶ r2 = ᛲᲁᛵᛶ.ᛶᛴᛵᲁ;
        ᛲᲁᛵᛶ.ᛶᛴᛵᲁ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}

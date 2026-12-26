package yyds;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᲁᲈ implements Application.ActivityLifecycleCallbacks {
    public Activity ᛶᛴᛵᲁ;
    public WeakReference ᲈᛵᲇᛶ;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ᛷᛷᲈᛸ r0;
        if (this.ᛶᛴᛵᲁ == activity) {
            this.ᛶᛴᛵᲁ = null;
            WeakReference weakReference = this.ᲈᛵᲇᛶ;
            if (weakReference == null || (r0 = (ᛷᛷᲈᛸ) weakReference.get()) == null) {
                return;
            }
            r0.ᛸᛲᛵᲁ();
            this.ᲈᛵᲇᛶ = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        WeakReference weakReference;
        ᛷᛷᲈᛸ r1;
        Activity activity2 = this.ᛶᛴᛵᲁ;
        if (activity2 == activity && activity2.isFinishing() && (weakReference = this.ᲈᛵᲇᛶ) != null && (r1 = (ᛷᛷᲈᛸ) weakReference.get()) != null && r1.ᛴᛱᛲᛵ) {
            r1.ᛶᛴᛵᲁ();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}

package yyds;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛲᲀᲈ implements Application.ActivityLifecycleCallbacks {
    public Activity ᛶᛴᛵᲁ;
    public ᲈᲁᲈᲀ ᲇᛲᛲᛳ;
    public Application ᲈᛵᲇᛶ;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.ᛶᛴᛵᲁ != activity) {
            return;
        }
        ᲈᲁᲈᲀ r2 = this.ᲇᛲᛲᛳ;
        if (r2 != null) {
            r2.ᛶᛴᛵᲁ();
        }
        this.ᲇᛲᛲᛳ = null;
        Activity activity2 = this.ᛶᛴᛵᲁ;
        if (activity2 != null) {
            activity2.unregisterActivityLifecycleCallbacks(this);
        }
        this.ᛶᛴᛵᲁ = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ᲈᲁᲈᲀ r1;
        if (this.ᛶᛴᛵᲁ != activity || (r1 = this.ᲇᛲᛲᛳ) == null) {
            return;
        }
        r1.ᛶᛴᛵᲁ();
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

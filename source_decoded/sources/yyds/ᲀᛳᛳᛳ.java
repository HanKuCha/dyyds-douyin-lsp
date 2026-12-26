package yyds;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛳᛳᛳ implements Application.ActivityLifecycleCallbacks {
    public static volatile ᲀᛳᛳᛳ ᛸᛲᛵᲁ;
    public Activity ᛶᛴᛵᲁ;
    public long ᲇᛲᛲᛳ;
    public Activity ᲈᛵᲇᛶ;

    public static ᲀᛳᛳᛳ ᛶᛴᛵᲁ() {
        if (ᛸᛲᛵᲁ == null) {
            synchronized (ᲀᛳᛳᛳ.class) {
                if (ᛸᛲᛵᲁ == null) {
                    ᛸᛲᛵᲁ = new ᲀᛳᛳᛳ();
                }
            }
        }
        return ᛸᛲᛵᲁ;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (this.ᛶᛴᛵᲁ != activity) {
            return;
        }
        this.ᛶᛴᛵᲁ = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.ᲈᛵᲇᛶ = activity;
        this.ᲇᛲᛲᛳ = System.currentTimeMillis();
        if (this.ᛶᛴᛵᲁ != null) {
            return;
        }
        this.ᛶᛴᛵᲁ = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.ᛶᛴᛵᲁ = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (this.ᲈᛵᲇᛶ != activity) {
            return;
        }
        this.ᲈᛵᲇᛶ = null;
        this.ᲇᛲᛲᛳ = 0L;
    }
}

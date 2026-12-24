package yyds;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᲀᲁ implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675332612427776L);
        ᛲᲁᛵᛶ.ᛸᛲᛵᲁ.add(activity);
        ᛲᲁᛵᛶ r2 = ᛲᲁᛵᛶ.ᛶᛴᛵᲁ;
        ᛲᲁᛵᛶ.ᛶᛴᛵᲁ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675448576544768L);
        ᛲᲁᛵᛶ.ᛸᛲᛵᲁ.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675525885956096L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPreCreated(Activity activity, Bundle bundle) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675293957722112L);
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
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675371267133440L);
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
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675409921839104L);
        ᛲᲁᛵᛶ r2 = ᛲᲁᛵᛶ.ᛶᛴᛵᲁ;
        ᛲᲁᛵᛶ.ᛶᛴᛵᲁ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675603195367424L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675641850073088L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675487231250432L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-675564540661760L);
    }
}

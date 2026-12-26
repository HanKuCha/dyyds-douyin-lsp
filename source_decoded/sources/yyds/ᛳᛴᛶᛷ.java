package yyds;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛳᛴᛶᛷ extends Fragment {
    public static final /* synthetic */ int ᛴᛱᛲᛵ = 0;

    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    public static final class ᛶᛴᛵᲁ implements Application.ActivityLifecycleCallbacks {
        public static final ᛷᛷᛱᲈ Companion = new ᛷᛷᛱᲈ();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new ᛶᛴᛵᲁ());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            int i = ᛳᛴᛶᛷ.ᛴᛱᛲᛵ;
            ᛳᛴᛳᛵ.ᛶᛴᛵᲁ(activity, ᛶᛴᛳᛲ.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            int i = ᛳᛴᛶᛷ.ᛴᛱᛲᛵ;
            ᛳᛴᛳᛵ.ᛶᛴᛵᲁ(activity, ᛶᛴᛳᛲ.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            int i = ᛳᛴᛶᛷ.ᛴᛱᛲᛵ;
            ᛳᛴᛳᛵ.ᛶᛴᛵᲁ(activity, ᛶᛴᛳᛲ.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            int i = ᛳᛴᛶᛷ.ᛴᛱᛲᛵ;
            ᛳᛴᛳᛵ.ᛶᛴᛵᲁ(activity, ᛶᛴᛳᛲ.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            int i = ᛳᛴᛶᛷ.ᛴᛱᛲᛵ;
            ᛳᛴᛳᛵ.ᛶᛴᛵᲁ(activity, ᛶᛴᛳᛲ.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            int i = ᛳᛴᛶᛷ.ᛴᛱᛲᛵ;
            ᛳᛴᛳᛵ.ᛶᛴᛵᲁ(activity, ᛶᛴᛳᛲ.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
    }
}

package yyds;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲇᲀᛱ extends ᛳᲈᲈᲀ {
    final /* synthetic */ ᲇᛷᛲᛶ this$0;

    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    public static final class ᛶᛴᛵᲁ extends ᛳᲈᲈᲀ {
        final /* synthetic */ ᲇᛷᛲᛶ this$0;

        public ᛶᛴᛵᲁ(ᲇᛷᛲᛶ r1) {
            this.this$0 = r1;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            ᲇᛷᛲᛶ r1 = this.this$0;
            int i = r1.ᛲᛲᛸᲈ + 1;
            r1.ᛲᛲᛸᲈ = i;
            if (i == 1) {
                if (!r1.ᲁᲈᲁᛶ) {
                    r1.ᲀᛵᛵᲁ.removeCallbacks(r1.ᲁᲈᛳᛸ);
                } else {
                    r1.ᛷᲈᛸᲀ.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_RESUME);
                    r1.ᲁᲈᲁᛶ = false;
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            ᲇᛷᛲᛶ r1 = this.this$0;
            int i = r1.ᛴᛱᛲᛵ + 1;
            r1.ᛴᛱᛲᛵ = i;
            if (i == 1 && r1.ᛸᛳᛱᛷ) {
                r1.ᛷᲈᛸᲀ.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_START);
                r1.ᛸᛳᛱᛷ = false;
            }
        }
    }

    public ᲁᲇᲀᛱ(ᲇᛷᛲᛶ r1) {
        this.this$0 = r1;
    }

    @Override // yyds.ᛳᲈᲈᲀ, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // yyds.ᛳᲈᲈᲀ, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        ᲇᛷᛲᛶ r2 = this.this$0;
        int i = r2.ᛲᛲᛸᲈ - 1;
        r2.ᛲᛲᛸᲈ = i;
        if (i == 0) {
            r2.ᲀᛵᛵᲁ.postDelayed(r2.ᲁᲈᛳᛸ, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.registerActivityLifecycleCallbacks(new ᛶᛴᛵᲁ(this.this$0));
    }

    @Override // yyds.ᛳᲈᲈᲀ, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        ᲇᛷᛲᛶ r1 = this.this$0;
        int i = r1.ᛴᛱᛲᛵ - 1;
        r1.ᛴᛱᛲᛵ = i;
        if (i == 0 && r1.ᲁᲈᲁᛶ) {
            r1.ᛷᲈᛸᲀ.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_STOP);
            r1.ᛸᛳᛱᛷ = true;
        }
    }
}

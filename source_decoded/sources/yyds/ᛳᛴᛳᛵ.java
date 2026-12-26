package yyds;

import android.app.Activity;
import android.app.FragmentManager;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᛴᛳᛵ {
    /* JADX WARN: Multi-variable type inference failed */
    public static void ᛶᛴᛵᲁ(Activity activity, ᛶᛴᛳᛲ r2) {
        ᲀᲇᛷᛶ r1;
        if (!(activity instanceof ᛴᛶᛲᛲ) || (r1 = ((ᛴᛶᛲᛲ) activity).ᲇᛸᛵᛶ()) == null) {
            return;
        }
        r1.ᛸᛲᛵᲁ(r2);
    }

    public static void ᲈᛵᲇᛶ(Activity activity) {
        ᛳᛴᛶᛷ.ᛶᛴᛵᲁ.Companion.getClass();
        activity.registerActivityLifecycleCallbacks(new ᛳᛴᛶᛷ.ᛶᛴᛵᲁ());
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new ᛳᛴᛶᛷ(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}

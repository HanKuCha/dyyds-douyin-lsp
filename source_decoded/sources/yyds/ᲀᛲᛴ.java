package yyds;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛲᛴ {
    public static final Handler ᲇᛲᛲᛳ = new Handler(Looper.getMainLooper());
    public final Application ᛶᛴᛵᲁ;
    public WeakReference ᲈᛵᲇᛶ;

    public ᲀᛲᛴ(Application application) {
        this.ᛶᛴᛵᲁ = application;
    }

    public static Activity ᛶᛴᛵᲁ() {
        Activity activity = ᲀᛳᛳᛳ.ᛶᛴᛵᲁ().ᲈᛵᲇᛶ;
        Activity activity2 = ᲀᛳᛳᛳ.ᛶᛴᛵᲁ().ᛶᛴᛵᲁ;
        if (activity2 == null || activity == null || activity2 != activity || activity.isFinishing() || activity.isDestroyed()) {
            return null;
        }
        long j = ᲀᛳᛳᛳ.ᛶᛴᛵᲁ().ᲇᛲᛲᛳ;
        if (Build.VERSION.SDK_INT < 36 || System.currentTimeMillis() - j >= 200) {
            return activity;
        }
        return null;
    }
}

package yyds;

import android.app.ActivityManager;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᛴᲁ {
    public final Context ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final ᛶᲀᛸᛱ ᲇᛲᛲᛳ;
    public final ActivityManager ᲈᛵᲇᛶ;

    public ᲈᲀᛴᲁ(Context context) {
        this.ᛸᛲᛵᲁ = 1.0f;
        this.ᛶᛴᛵᲁ = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        this.ᲈᛵᲇᛶ = activityManager;
        this.ᲇᛲᛲᛳ = new ᛶᲀᛸᛱ((Object) context.getResources().getDisplayMetrics(), (byte) 24);
        if (activityManager.isLowRamDevice()) {
            this.ᛸᛲᛵᲁ = 0.0f;
        }
    }
}

package yyds;

import android.util.Log;
import android.view.animation.BaseInterpolator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᛸᲇ {
    public int ᛲᛲᛸᲈ;
    public boolean ᛴᛱᛲᛵ;
    public int ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public BaseInterpolator ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ(ᛶᲇᛸᛵ r7) {
        int i = this.ᛸᛲᛵᲁ;
        if (i >= 0) {
            this.ᛸᛲᛵᲁ = -1;
            r7.ᛳᲁᲇ(i);
            this.ᛴᛱᛲᛵ = false;
            return;
        }
        if (!this.ᛴᛱᛲᛵ) {
            this.ᛲᛲᛸᲈ = 0;
            return;
        }
        BaseInterpolator baseInterpolator = this.ᲇᛸᛵᛶ;
        if (baseInterpolator != null && this.ᲇᛲᛲᛳ < 1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("If you provide an interpolator, you must set a positive duration");
            return;
        }
        int i2 = this.ᲇᛲᛲᛳ;
        if (i2 < 1) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Scroll duration must be a positive number");
            return;
        }
        r7.ᛲᛲᛱᲀ.ᲇᛲᛲᛳ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, i2, baseInterpolator);
        int i3 = this.ᛲᛲᛸᲈ + 1;
        this.ᛲᛲᛸᲈ = i3;
        if (i3 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.ᛴᛱᛲᛵ = false;
    }
}

package yyds;

import android.content.res.Configuration;
import android.util.DisplayMetrics;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛵᛲᛴ extends WeakReference {
    public final Configuration ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final ᲁᛳᛳᛴ ᲈᛵᲇᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲀᛵᛲᛴ(DisplayMetrics displayMetrics, Configuration configuration, ᲁᛳᛳᛴ r5) {
        super(displayMetrics);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-665054755688448L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-665089115426816L);
        this.ᛶᛴᛵᲁ = configuration;
        this.ᲈᛵᲇᛶ = r5;
        this.ᲇᛲᛲᛳ = displayMetrics.widthPixels;
        this.ᛸᛲᛵᲁ = displayMetrics.heightPixels;
    }

    public final boolean ᛶᛴᛵᲁ(DisplayMetrics displayMetrics, Configuration configuration) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-665149244968960L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-665183604707328L);
        return this.ᛶᛴᛵᲁ == configuration && this.ᲇᛲᛲᛳ == displayMetrics.widthPixels && this.ᛸᛲᛵᲁ == displayMetrics.heightPixels;
    }
}

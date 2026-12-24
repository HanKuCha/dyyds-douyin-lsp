package yyds;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᛷᛴᲀ {
    public final ᛵᛷᲀᛵ ᛶᛴᛵᲁ;
    public final WeakReference ᲇᛲᛲᛳ;
    public final ᛵᛷᲀᛵ ᲈᛵᲇᛶ;

    public ᲇᛷᛴᲀ(View view, ᛵᛷᲀᛵ r4, ᛵᛷᲀᛵ r5) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-890613553172480L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-890643617943552L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-890682272649216L);
        this.ᛶᛴᛵᲁ = r4;
        this.ᲈᛵᲇᛶ = r5;
        this.ᲇᛲᛲᛳ = new WeakReference(view);
    }

    public final ᛵᛷᲀᛵ ᛶᛴᛵᲁ(ᛵᛷᲀᛵ r7) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-890716632387584L);
        float f = r7.ᛶᛴᛵᲁ;
        ᛵᛷᲀᛵ r2 = this.ᲈᛵᲇᛶ;
        float f2 = r2.ᛶᛴᛵᲁ;
        ᛵᛷᲀᛵ r6 = this.ᛶᛴᛵᲁ;
        if (f == f2) {
            f = r6.ᛶᛴᛵᲁ;
        }
        float f3 = r7.ᲈᛵᲇᛶ;
        if (f3 == r2.ᲈᛵᲇᛶ) {
            f3 = r6.ᲈᛵᲇᛶ;
        }
        float f4 = r7.ᲇᛲᛲᛳ;
        if (f4 == r2.ᲇᛲᛲᛳ) {
            f4 = r6.ᲇᛲᛲᛳ;
        }
        float f5 = r7.ᛸᛲᛵᲁ;
        if (f5 == r2.ᛸᛲᛵᲁ) {
            f5 = r6.ᛸᛲᛵᲁ;
        }
        return new ᛵᛷᲀᛵ(f, f3, f4, f5);
    }
}

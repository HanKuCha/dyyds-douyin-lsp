package yyds;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᲁᲀ {
    public final ᲀᛶᲁᲈ ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public final ᛴᛳᛵᛲ ᲈᛵᲇᛶ;

    public ᛱᲈᲁᲀ(ᲀᛶᲁᲈ r1, ᛴᛳᛵᛲ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final void ᛶᛴᛵᲁ() {
        if (this.ᛸᛲᛵᲁ) {
            return;
        }
        this.ᛸᛲᛵᲁ = true;
        this.ᲇᛲᛲᛳ = 0;
        ᛴᛳᛵᛲ r1 = this.ᲈᛵᲇᛶ;
        View view = r1.ᛶᛴᛵᲁ;
        if (r1.ᛲᛲᛸᲈ && ᛳᲁᛲᲁ.ᛶᛲᲁᲀ(view) == r1.ᲈᛵᲇᛶ) {
            view.setTag(1711867431, null);
        }
        if (r1.ᲁᲈᲁᛶ && ᛳᛴᛱᛸ.ᛸᛳᛱᛷ(view) == r1.ᲇᛲᛲᛳ) {
            view.setTag(1711867435, null);
        }
        if (r1.ᛸᛳᛱᛷ && ᲈᛳᛷᛷ.ᛸᛳᛶᲁ(view) == r1.ᛸᛲᛵᲁ) {
            view.setTag(1711867434, null);
        }
        if (r1.ᲀᛵᛵᲁ && ᛳᛱᛶᛸ.ᲁᛱᲇᛳ(view) == r1.ᲇᛸᛵᛶ) {
            view.setTag(1711867432, null);
        }
        ᛷᲇᛴᛱ r2 = r1.ᛴᛱᛲᛵ;
        if (r2 != null) {
            try {
                r2.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ();
            } catch (Throwable unused) {
            }
        }
        ᲀᛶᲁᲈ r6 = this.ᛶᛴᛵᲁ;
        if (r6 == null || r6.ᲁᲈᲁᛶ) {
            return;
        }
        r6.ᲁᲈᲁᛶ = true;
        try {
            r6.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(ᲀᲈᛳᛸ.ᛴᛱᛲᛵ);
        } catch (Throwable unused2) {
        }
        r6.ᛸᛳᛱᛷ.ᲈᛵᲇᛶ();
    }
}

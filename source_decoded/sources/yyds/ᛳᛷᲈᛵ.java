package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᲈᛵ {
    public static final ᲈᛲᛶᛱ ᲇᛲᛲᛳ = ᛸᛵᛱᛶ.ᲈᛵᲇᛶ(ᛳᛷᲈᛵ.class);
    public final ᛴᲇᛸᲁ ᛶᛴᛵᲁ;
    public final boolean ᲈᛵᲇᛶ;

    public ᛳᛷᲈᛵ(ᛴᲇᛸᲁ r5, boolean z) {
        if ((r5.ᛴᛱᛲᛵ instanceof ᛳᲀᛳᲈ) && (r5.ᛸᛳᛱᛷ() instanceof ᛱᛳᲈᛳ)) {
            ᛷᲈᛱᲇ r1 = r5;
            ᛷᲈᛱᲇ r2 = null;
            while (true) {
                r1 = r1.ᛸᛳᛱᛷ();
                if (r1 == null || (r1 instanceof ᛳᲀᛳᲈ)) {
                    break;
                } else {
                    r2 = r1;
                }
            }
            if (r1 instanceof ᛳᲀᛳᲈ) {
                r2.ᲈᛵᲇᛶ = null;
                r5.ᛴᛱᛲᛵ = r2;
                ᲇᛱᛳᛲ r0 = new ᲇᛱᛳᛲ();
                r0.ᛸᛲᛵᲁ = Boolean.FALSE;
                r0.ᲈᛵᲇᛶ = new ᛳᛷᲈᛵ(r5, true);
                r0.ᛶᛴᛵᲁ = 2;
                ((ᛳᲀᛳᲈ) r1).ᲁᲈᲁᛶ = Arrays.asList(r0);
                r5 = new ᛴᲇᛸᲁ('$');
                r5.ᛴᛱᛲᛵ = r1;
                r5.ᲈᛵᲇᛶ = r1;
            }
        }
        this.ᛶᛴᛵᲁ = r5;
        this.ᲈᛵᲇᛶ = z;
    }

    public final String toString() {
        return this.ᛶᛴᛵᲁ.toString();
    }

    public final ᛱᛵᛵᛵ ᛶᛴᛵᲁ(Object obj, Object obj2, ᛷᛷᛴᲈ r6) {
        ᲈᛲᛶᛱ r0 = ᲇᛲᛲᛳ;
        boolean z = r0.ᛸᛲᛵᲁ();
        ᛴᲇᛸᲁ r2 = this.ᛶᛴᛵᲁ;
        if (z) {
            r0.ᲁᲈᛳᛸ(r2.toString());
        }
        ᛱᛵᛵᛵ r1 = new ᛱᛵᛵᛵ(this, obj2, r6);
        r2.ᛶᛴᛵᲁ("", ᲈᲇᲁᛴ.ᛲᛲᛸᲈ, obj, r1);
        return r1;
    }
}

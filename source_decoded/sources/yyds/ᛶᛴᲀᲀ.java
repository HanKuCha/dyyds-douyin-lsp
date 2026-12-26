package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛴᲀᲀ {
    public static final ᲇᛶᛵᲁ ᛶᛴᛵᲁ = new ᲇᛶᛵᲁ(ᛳᛲᛵᲁ.ᛶᛴᛵᲁ, ᛶᲀᲇᛶ.ᛸᛳᛶᲁ);

    public static final ᲇᛶᛵᲁ ᛶᛴᛵᲁ(ᛳᲁᛶᛴ r5, ᛵᛳᛵ r6, ᛶᲁᲀᲁ r7, int i) {
        if (r5.equals(ᛳᛲᛵᲁ.ᛶᛴᛵᲁ) && r6.equals(ᛶᲀᲇᛶ.ᛸᛳᛶᲁ)) {
            r7.ᛷᲀᛸᛶ(-1073830487);
            r7.ᲇᲈᛱᛵ(false);
            return ᛶᛴᛵᲁ;
        }
        r7.ᛷᲀᛸᛶ(-1073779616);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && r7.ᛴᛱᛲᛵ(r5)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !r7.ᛴᛱᛲᛵ(r6)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object obj = r7.ᛶᛲᲈᲈ();
        if (z3 || obj == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
            obj = new ᲇᛶᛵᲁ(r5, r6);
            r7.ᲇᛴᲈᲈ(obj);
        }
        ᲇᛶᛵᲁ r8 = (ᲇᛶᛵᲁ) obj;
        r7.ᲇᲈᛱᛵ(false);
        return r8;
    }
}

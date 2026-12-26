package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛸᲀᲁᲇ {
    public final ᛵᲈᛴᛳ ᛶᛴᛵᲁ = new ᛵᲈᛴᛳ(new ᛷᛶᲈᲀ[16]);
    public final ᛸᛱᛴᛸ ᲈᛵᲇᛶ = new ᛸᛱᛴᛸ(10);

    public boolean ᛶᛴᛵᲁ(ᛴᛳᛵᛵ r6, ᲇᲁᛴᛷ r7, ᛸᛴᲇ r8, boolean z) {
        ᛵᲈᛴᛳ r5 = this.ᛶᛴᛵᲁ;
        Object[] objArr = r5.ᛴᛱᛲᛵ;
        int i = r5.ᲁᲈᲁᛶ;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z2 = ((ᛷᛶᲈᲀ) objArr[i2]).ᛶᛴᛵᲁ(r6, r7, r8, z) || z2;
        }
        return z2;
    }

    public void ᲈᛵᲇᛶ(ᛸᛴᲇ r2) {
        ᛵᲈᛴᛳ r1 = this.ᛶᛴᛵᲁ;
        int i = r1.ᲁᲈᲁᛶ;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((ᛷᛶᲈᲀ) r1.ᛴᛱᛲᛵ[i]).ᛸᛲᛵᲁ.ᲈᛵᲇᛶ == 0) {
                r1.ᛷᲈᛸᲀ(i);
            }
        }
    }
}

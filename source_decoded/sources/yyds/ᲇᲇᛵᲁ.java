package yyds;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲇᲇᛵᲁ {
    public final ᛴᛵᲈ ᛲᛲᛸᲈ;
    public final ᛴᛵᲈ ᛴᛱᛲᛵ;
    public final ᛷᛷᲇᛵ ᛶᛴᛵᲁ;
    public final int ᛷᲈᛸᲀ;
    public final ᛴᛵᲈ ᛸᛲᛵᲁ;
    public final int ᛸᛳᛱᛷ;
    public final ᛴᛵᲈ ᲀᛵᛵᲁ;
    public final ᛶᲀᲇᛶ ᲁᲈᛳᛸ;
    public final ᛴᛵᲈ ᲁᲈᲁᛶ;
    public final boolean ᲇᛲᛲᛳ;
    public final ᛴᛵᲈ ᲇᛸᛵᛶ;
    public final int ᲈᛵᲇᛶ;

    public ᲇᲇᛵᲁ(ᛷᛷᲇᛵ r1, int i, boolean z, ᛴᛵᲈ r4, ᛴᛵᲈ r5, ᛴᛵᲈ r6, ᛴᛵᲈ r7, ᛴᛵᲈ r8, int i2, int i3, ᛴᛵᲈ r11) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = z;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = r5;
        this.ᛴᛱᛲᛵ = r6;
        this.ᛲᛲᛸᲈ = r7;
        this.ᲁᲈᲁᛶ = r8;
        this.ᛸᛳᛱᛷ = i2;
        this.ᲀᛵᛵᲁ = r11;
        switch (ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(i)) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
            case 5:
            case 6:
            case 7:
            case 8:
                i3 = 1;
                break;
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            default:
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                throw null;
        }
        this.ᛷᲈᛸᲀ = i3;
        this.ᲁᲈᛳᛸ = new ᛶᲀᲇᛶ((byte) 8);
    }

    public final int ᛶᛴᛵᲁ(ᛵᛶᛲᛵ r5) {
        ᛵᲈᲁᛷ r0 = r5.ᲀᛵᛵᲁ;
        HashMap map = r5.ᛷᲈᛸᲀ;
        ᛷᛷᲇᛵ r2 = (ᛷᛷᲇᛵ) map.get(this);
        if (r2 == null) {
            r2 = (this.ᛷᲈᛸᲀ == 2 ? ᲈᛳᛷᛷ.ᲈᛵᲇᛶ : ᲈᛳᛷᛷ.ᛶᛴᛵᲁ).ᲇᛸᛵᛶ(this, r5);
            if (map.size() > 4) {
                map.clear();
            }
            map.put(this, r2);
        }
        int i = r2.ᛶᛴᛵᲁ;
        Double d = r0 != null ? (Double) r0.ᲁᲈᲁᛶ(this) : null;
        return (r0 == null || d == null) ? i : (i & 16777215) | (ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((int) Math.rint(d.doubleValue() * 255.0d), 0, 255) << 24);
    }

    public ᲇᲇᛵᲁ(ᛷᛷᲇᛵ r14, int i, boolean z, int i2, ᛴᛵᲈ r18, ᛴᛵᲈ r19, ᛴᛵᲈ r20, ᛴᛵᲈ r21, ᛴᛵᲈ r22, ᛴᛵᲈ r23) {
        this(r14, i, z, r18, r19, r20, r21, r22, 1, i2, r23 == null ? ᛸᲁᲇᛱ.ᛷᲈᛸᲀ(25.0d, 84.0d) : r23);
    }
}

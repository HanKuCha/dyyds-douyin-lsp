package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲀᛱᛷ extends ᲇᛴᲈᲈ {
    public final int ᛲᛲᛸᲈ;
    public final ᛵᛵᛴ ᛴᛱᛲᛵ;
    public final int ᲁᲈᲁᛶ;

    public ᲁᲀᛱᛷ(ᛵᛵᛴ r1, int i, int i2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = i;
        ᲁᛱᛶᛷ.ᲁᲈᲁᛶ(i, i2, r1.ᛶᛴᛵᲁ());
        this.ᲁᲈᲁᛶ = i2 - i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ᲁᛱᛶᛷ.ᛴᛱᛲᛵ(i, this.ᲁᲈᲁᛶ);
        return this.ᛴᛱᛲᛵ.get(this.ᛲᛲᛸᲈ + i);
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final List subList(int i, int i2) {
        ᲁᛱᛶᛷ.ᲁᲈᲁᛶ(i, i2, this.ᲁᲈᲁᛶ);
        int i3 = this.ᛲᛲᛸᲈ;
        return new ᲁᲀᛱᛷ(this.ᛴᛱᛲᛵ, i + i3, i3 + i2);
    }

    @Override // yyds.ᛶᛷᛷᛶ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ;
    }
}

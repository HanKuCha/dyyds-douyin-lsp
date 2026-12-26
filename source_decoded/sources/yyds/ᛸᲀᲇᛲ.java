package yyds;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲀᲇᛲ extends ᲇᛴᲈᲈ implements RandomAccess {
    public final int ᛲᛲᛸᲈ;
    public final ᲇᛴᲈᲈ ᛴᛱᛲᛵ;
    public final int ᲁᲈᲁᛶ;

    public ᛸᲀᲇᛲ(ᲇᛴᲈᲈ r1, int i, int i2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = i;
        ᛵᛳᲁᲈ.ᛸᛲᛵᲁ(i, i2, r1.ᛶᛴᛵᲁ());
        this.ᲁᲈᲁᛶ = i2 - i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.ᲁᲈᲁᛶ;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i, i2, "index: ", ", size: "));
        }
        return this.ᛴᛱᛲᛵ.get(this.ᛲᛲᛸᲈ + i);
    }

    @Override // yyds.ᲇᛴᲈᲈ, java.util.List
    public final List subList(int i, int i2) {
        ᛵᛳᲁᲈ.ᛸᛲᛵᲁ(i, i2, this.ᲁᲈᲁᛶ);
        int i3 = this.ᛲᛲᛸᲈ;
        return new ᛸᲀᲇᛲ(this.ᛴᛱᛲᛵ, i + i3, i3 + i2);
    }

    @Override // yyds.ᛶᛷᛷᛶ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ;
    }
}

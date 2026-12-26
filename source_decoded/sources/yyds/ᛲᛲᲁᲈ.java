package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛲᲁᲈ implements ᲁᛳᛷᛲ, ᛸᛱᛴᛱ {
    public final ᲁᛳᛷᛲ ᛶᛴᛵᲁ;
    public final int ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛲᛲᲁᲈ(ᲁᛳᛷᛲ r2, int i, int i2) {
        this.ᛶᛴᛵᲁ = r2;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = i2;
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "startIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 < 0) {
            ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i2, "endIndex should be non-negative, but is "));
            throw null;
        }
        if (i2 >= i) {
            return;
        }
        ᛱᛶᲁᛸ.ᛲᛲᛸᲈ(ᲁᛴᛸᛱ.ᛷᲈᛸᲀ(i2, i, "endIndex should be not less than startIndex, but was ", " < "));
        throw null;
    }

    @Override // yyds.ᲁᛳᛷᛲ
    public final Iterator iterator() {
        return new ᛳᛲᛶᛴ(this);
    }

    @Override // yyds.ᛸᛱᛴᛱ
    public final ᲁᛳᛷᛲ ᛶᛴᛵᲁ(int i) {
        int i2 = this.ᲇᛲᛲᛳ;
        int i3 = this.ᲈᛵᲇᛶ;
        return i >= i2 - i3 ? this : new ᛲᛲᲁᲈ(this.ᛶᛴᛵᲁ, i3, i + i3);
    }

    @Override // yyds.ᛸᛱᛴᛱ
    public final ᲁᛳᛷᛲ ᲈᛵᲇᛶ(int i) {
        int i2 = this.ᲇᛲᛲᛳ;
        int i3 = this.ᲈᛵᲇᛶ;
        return i >= i2 - i3 ? ᲁᲀ.ᛶᛴᛵᲁ : new ᛲᛲᲁᲈ(this.ᛶᛴᛵᲁ, i3 + i, i2);
    }
}

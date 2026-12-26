package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᲈᲁ implements ᲁᛳᛷᛲ {
    public final CharSequence ᛶᛴᛵᲁ;
    public final ᛶᲀᲇᲁ ᲇᛲᛲᛳ;
    public final int ᲈᛵᲇᛶ;

    public ᛴᲀᲈᲁ(CharSequence charSequence, int i, ᛶᲀᲇᲁ r3) {
        this.ᛶᛴᛵᲁ = charSequence;
        this.ᲈᛵᲇᛶ = i;
        this.ᲇᛲᛲᛳ = r3;
    }

    @Override // yyds.ᲁᛳᛷᛲ
    public final Iterator iterator() {
        return new ᛴᛴᲁᲁ(this);
    }
}

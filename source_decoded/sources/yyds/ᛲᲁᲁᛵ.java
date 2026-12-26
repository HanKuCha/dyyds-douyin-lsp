package yyds;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᲁᛵ extends ᛸᛶᲁᛲ implements Iterable {
    public ArrayList ᛴᛱᛲᛵ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛲᲁᲁᛵ) {
            return this.ᛴᛱᛲᛵ.equals(((ᛲᲁᲁᛵ) obj).ᛴᛱᛲᛵ);
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.ᛴᛱᛲᛵ.iterator();
    }

    public final String toString() {
        return ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("[", ᛵᛳᲁᲈ.ᲇᲈᛱᛵ(",", "", this.ᛴᛱᛲᛵ), "]");
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final ᛲᲁᲁᛵ ᛸᛳᛱᛷ() {
        return this;
    }

    @Override // yyds.ᛸᛶᲁᛲ
    public final Class ᲀᛵᛵᲁ(ᲈᛱᛶ r1) {
        return List.class;
    }
}

package yyds;

import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲁᲁᛷ extends ᛸᲁᲈᲀ {
    public final ᲀᛸᲁᛱ ᛸᛳᛱᛷ;
    public final HashSet ᲀᛵᛵᲁ = new HashSet();
    public final Iterator ᲁᲈᲁᛶ;

    public ᛷᲁᲁᛷ(Iterator it, ᲀᛸᲁᛱ r2) {
        this.ᲁᲈᲁᛶ = it;
        this.ᛸᛳᛱᛷ = r2;
    }

    @Override // yyds.ᛸᲁᲈᲀ
    public final void ᛶᛴᛵᲁ() {
        Object next;
        do {
            Iterator it = this.ᲁᲈᲁᛶ;
            if (!it.hasNext()) {
                this.ᛴᛱᛲᛵ = (byte) 2;
                return;
            } else {
                next = it.next();
            }
        } while (!this.ᲀᛵᛵᲁ.add(this.ᛸᛳᛱᛷ.ᲁᲈᲁᛶ(next)));
        this.ᛲᛲᛸᲈ = next;
        this.ᛴᛱᛲᛵ = (byte) 1;
    }
}

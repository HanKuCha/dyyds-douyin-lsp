package yyds;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛶᲀ implements ᛴᛸᛲᲇ, Iterable, ᛸᛱᛳᛸ {
    public int ᛲᛲᛸᲈ;
    public HashMap ᛲᛴᲁᛷ;
    public int ᛶᛲᲁᲀ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public boolean ᲁᲈᛳᛸ;
    public ᛱᛲᛱᲀ ᲇᲈᛱᛵ;
    public int[] ᛴᛱᛲᛵ = new int[0];
    public Object[] ᲁᲈᲁᛶ = new Object[0];
    public final Object ᛷᲈᛸᲀ = new Object();
    public ArrayList ᲁᛱᲇᛳ = new ArrayList();

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ᛶᛵᛴᛶ(this, 0, this.ᛲᛲᛸᲈ);
    }

    public final ᛶᛸᲁᲀ ᛴᛱᛲᛵ(int i) {
        int i2;
        ArrayList arrayList;
        int i3;
        HashMap map = this.ᛲᛴᲁᛷ;
        if (map != null) {
            if (this.ᲁᲈᛳᛸ) {
                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("use active SlotWriter to crate an anchor for location instead");
            }
            ᛷᛳᲁᛵ r3 = (i < 0 || i >= (i2 = this.ᛲᛲᛸᲈ) || (i3 = ᛵᲈᛲᲈ.ᲇᛲᛲᛳ((arrayList = this.ᲁᛱᲇᛳ), i, i2)) < 0) ? null : (ᛷᛳᲁᛵ) arrayList.get(i3);
            if (r3 != null) {
                return (ᛶᛸᲁᲀ) map.get(r3);
            }
        }
        return null;
    }

    public final int ᛶᛴᛵᲁ(ᛷᛳᲁᛵ r1) {
        if (this.ᲁᲈᛳᛸ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Use active SlotWriter to determine anchor location instead");
        }
        if (!r1.ᛶᛴᛵᲁ()) {
            ᛲᲇᛵᲇ.ᛶᛴᛵᲁ("Anchor refers to a group that was removed");
        }
        return r1.ᛶᛴᛵᲁ;
    }

    public final ᛱᛵᲇᛱ ᛸᛲᛵᲁ() {
        if (this.ᲁᲈᛳᛸ) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot start a writer when another writer is pending");
        }
        if (this.ᲀᛵᛵᲁ > 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Cannot start a writer when a reader is pending");
        }
        this.ᲁᲈᛳᛸ = true;
        this.ᛶᛲᲁᲀ++;
        return new ᛱᛵᲇᛱ(this);
    }

    public final ᲁᛳᲁᛵ ᲇᛲᛲᛳ() {
        if (this.ᲁᲈᛳᛸ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Cannot read while a writer is pending");
            return null;
        }
        this.ᲀᛵᛵᲁ++;
        return new ᲁᛳᲁᛵ(this);
    }

    public final boolean ᲇᛸᛵᛶ(ᛷᛳᲁᛵ r4) {
        int i;
        return r4.ᛶᛴᛵᲁ() && (i = ᛵᲈᛲᲈ.ᲇᛲᛲᛳ(this.ᲁᛱᲇᛳ, r4.ᛶᛴᛵᲁ, this.ᛲᛲᛸᲈ)) >= 0 && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲁᛱᲇᛳ.get(i), r4);
    }

    public final void ᲈᛵᲇᛶ() {
        this.ᛲᛴᲁᛷ = new HashMap();
    }
}

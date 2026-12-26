package yyds;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᲁᲁ implements Iterator, ᛸᛱᛳᛸ {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ = -1;
    public final /* synthetic */ ᛴᲀᲈᲁ ᛷᲈᛸᲀ;
    public ᲁᛴᛲᲇ ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    public ᛴᛴᲁᲁ(ᛴᲀᲈᲁ r2) {
        this.ᛷᲈᛸᲀ = r2;
        int i = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(0, 0, r2.ᛶᛴᛵᲁ.length());
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.ᛴᛱᛲᛵ == -1) {
            ᛶᛴᛵᲁ();
        }
        return this.ᛴᛱᛲᛵ == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.ᛴᛱᛲᛵ == -1) {
            ᛶᛴᛵᲁ();
        }
        if (this.ᛴᛱᛲᛵ == 0) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        ᲁᛴᛲᲇ r0 = this.ᛸᛳᛱᛷ;
        this.ᛸᛳᛱᛷ = null;
        this.ᛴᛱᛲᛵ = -1;
        return r0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    public final void ᛶᛴᛵᲁ() {
        ᲇᲀᛶᛲ r0;
        ᛴᲀᲈᲁ r1 = this.ᛷᲈᛸᲀ;
        CharSequence charSequence = r1.ᛶᛴᛵᲁ;
        int i = this.ᲁᲈᲁᛶ;
        if (i < 0) {
            this.ᛴᛱᛲᛵ = 0;
            this.ᛸᛳᛱᛷ = null;
            return;
        }
        int i2 = r1.ᲈᛵᲇᛶ;
        if (i2 > 0) {
            int i3 = this.ᲀᛵᛵᲁ + 1;
            this.ᲀᛵᛵᲁ = i3;
            if (i3 >= i2) {
                this.ᛸᛳᛱᛷ = new ᲁᛴᛲᲇ(this.ᛲᛲᛸᲈ, ᛷᛶᲈᛳ.ᛶᛷᛷᛶ(charSequence), 1);
                this.ᲁᲈᲁᛶ = -1;
            } else if (i > charSequence.length() && (r0 = (ᲇᲀᛶᛲ) r1.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ(charSequence, Integer.valueOf(this.ᲁᲈᲁᛶ))) != null) {
                int iIntValue = ((Number) r0.ᛴᛱᛲᛵ).intValue();
                int iIntValue2 = ((Number) r0.ᛲᛲᛸᲈ).intValue();
                this.ᛸᛳᛱᛷ = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(this.ᛲᛲᛸᲈ, iIntValue);
                int i4 = iIntValue + iIntValue2;
                this.ᛲᛲᛸᲈ = i4;
                this.ᲁᲈᲁᛶ = i4 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.ᛸᛳᛱᛷ = new ᲁᛴᛲᲇ(this.ᛲᛲᛸᲈ, ᛷᛶᲈᛳ.ᛶᛷᛷᛶ(charSequence), 1);
                this.ᲁᲈᲁᛶ = -1;
            }
        } else if (i > charSequence.length()) {
            this.ᛸᛳᛱᛷ = new ᲁᛴᛲᲇ(this.ᛲᛲᛸᲈ, ᛷᛶᲈᛳ.ᛶᛷᛷᛶ(charSequence), 1);
            this.ᲁᲈᲁᛶ = -1;
        } else {
            int iIntValue3 = ((Number) r0.ᛴᛱᛲᛵ).intValue();
            int iIntValue4 = ((Number) r0.ᛲᛲᛸᲈ).intValue();
            this.ᛸᛳᛱᛷ = ᛲᛸᛸᛲ.ᛸᛴᲈᛳ(this.ᛲᛲᛸᲈ, iIntValue3);
            int i5 = iIntValue3 + iIntValue4;
            this.ᛲᛲᛸᲈ = i5;
            this.ᲁᲈᲁᛶ = i5 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.ᛴᛱᛲᛵ = 1;
    }
}

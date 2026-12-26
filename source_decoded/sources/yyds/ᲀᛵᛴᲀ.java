package yyds;

import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲀᛵᛴᲀ extends ᛳᛵᛶᲇ {
    public boolean ᛷᲈᛸᲀ;
    public final ᲇᲁᛲᛳ ᛸᛳᛱᛷ;
    public Object ᲀᛵᛵᲁ;
    public int ᲁᲈᛳᛸ;

    public ᲀᛵᛴᲀ(ᲇᲁᛲᛳ r2, ᛲᲈᛵ[] r3) {
        super(r2.ᛲᛲᛸᲈ, r3);
        this.ᛸᛳᛱᛷ = r2;
        this.ᲁᲈᛳᛸ = r2.ᛸᛳᛱᛷ;
    }

    @Override // yyds.ᛳᛵᛶᲇ, java.util.Iterator
    public final Object next() {
        if (this.ᛸᛳᛱᛷ.ᛸᛳᛱᛷ != this.ᲁᲈᛳᛸ) {
            throw new ConcurrentModificationException();
        }
        if (!this.ᲁᲈᲁᛶ) {
            ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
            return null;
        }
        ᛲᲈᛵ r0 = this.ᛴᛱᛲᛵ[this.ᛲᛲᛸᲈ];
        this.ᲀᛵᛵᲁ = r0.ᛴᛱᛲᛵ[r0.ᲁᲈᲁᛶ];
        this.ᛷᲈᛸᲀ = true;
        return super.next();
    }

    @Override // yyds.ᛳᛵᛶᲇ, java.util.Iterator
    public final void remove() {
        if (!this.ᛷᲈᛸᲀ) {
            throw new IllegalStateException();
        }
        boolean z = this.ᲁᲈᲁᛶ;
        ᲇᲁᛲᛳ r2 = this.ᛸᛳᛱᛷ;
        if (!z) {
            ᛶᛸᛵᛶ.ᛸᛲᛵᲁ(r2).remove(this.ᲀᛵᛵᲁ);
        } else {
            if (!z) {
                ᛶᲀᲁᛲ.ᲁᛱᲇᛳ();
                return;
            }
            ᛲᲈᛵ r0 = this.ᛴᛱᛲᛵ[this.ᛲᛲᛸᲈ];
            Object obj = r0.ᛴᛱᛲᛵ[r0.ᲁᲈᲁᛶ];
            ᛶᛸᛵᛶ.ᛸᛲᛵᲁ(r2).remove(this.ᲀᛵᛵᲁ);
            ᲇᛲᛲᛳ(obj != null ? obj.hashCode() : 0, r2.ᛲᛲᛸᲈ, obj, 0);
        }
        this.ᲀᛵᛵᲁ = null;
        this.ᛷᲈᛸᲀ = false;
        this.ᲁᲈᛳᛸ = r2.ᛸᛳᛱᛷ;
    }

    public final void ᲇᛲᛲᛳ(int i, ᛳᲀᛳᲀ r7, Object obj, int i2) {
        int i3 = i2 * 5;
        ᛲᲈᛵ[] r2 = this.ᛴᛱᛲᛵ;
        if (i3 <= 30) {
            int i4 = 1 << ᛳᲁᛲᲁ.ᛵᛷᛶ(i, i3);
            if (r7.ᲁᲈᲁᛶ(i4)) {
                r2[i2].ᛶᛴᛵᲁ(r7.ᛸᛲᛵᲁ, Integer.bitCount(r7.ᛶᛴᛵᲁ) << 1, r7.ᛴᛱᛲᛵ(i4));
                this.ᛲᛲᛸᲈ = i2;
                return;
            } else {
                int i5 = r7.ᲈᛶᛱᛳ(i4);
                ᛳᲀᛳᲀ r3 = r7.ᲁᛵᲀᛵ(i5);
                r2[i2].ᛶᛴᛵᲁ(r7.ᛸᛲᛵᲁ, Integer.bitCount(r7.ᛶᛴᛵᲁ) << 1, i5);
                ᲇᛲᛲᛳ(i, r3, obj, i2 + 1);
                return;
            }
        }
        ᛲᲈᛵ r6 = r2[i2];
        Object[] objArr = r7.ᛸᛲᛵᲁ;
        r6.ᛶᛴᛵᲁ(objArr, objArr.length, 0);
        while (true) {
            ᛲᲈᛵ r8 = r2[i2];
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r8.ᛴᛱᛲᛵ[r8.ᲁᲈᲁᛶ], obj)) {
                this.ᛲᛲᛸᲈ = i2;
                return;
            } else {
                r2[i2].ᲁᲈᲁᛶ += 2;
            }
        }
    }
}

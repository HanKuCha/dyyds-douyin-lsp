package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᲈᲇ {
    public int ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public final ᛶᲁᲀᲁ ᛶᛴᛵᲁ;
    public int ᲁᲈᛳᛸ;
    public boolean ᲇᛲᛲᛳ;
    public ᛵᛳᛱᛴ ᲈᛵᲇᛶ;
    public final ᛸᛶᲇᲁ ᛸᛲᛵᲁ = new ᛸᛶᲇᲁ();
    public boolean ᲇᛸᛵᛶ = true;
    public final ArrayList ᲁᲈᲁᛶ = new ArrayList();
    public int ᛸᛳᛱᛷ = -1;
    public int ᲀᛵᛵᲁ = -1;
    public int ᛷᲈᛸᲀ = -1;

    public ᛷᲇᲈᲇ(ᛶᲁᲀᲁ r1, ᛵᛳᛱᛴ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final void ᛶᛴᛵᲁ() {
        ᲇᛲᛲᛳ();
        ArrayList arrayList = this.ᲁᲈᲁᛶ;
        if (arrayList.isEmpty()) {
            this.ᛲᛲᛸᲈ++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void ᛸᛲᛵᲁ(boolean z) {
        ᲁᛳᲁᛵ r0 = this.ᛶᛴᛵᲁ.ᛶᲈᛸ;
        int i = z ? r0.ᛸᛳᛱᛷ : r0.ᛲᛲᛸᲈ;
        int i2 = i - this.ᛴᛱᛲᛵ;
        if (i2 < 0) {
            ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Tried to seek backward");
        }
        if (i2 > 0) {
            ᛸᛳᛶᛶ r1 = this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
            r1.ᛶᛲᲈᲈ(ᛸᲈᲀ.ᲇᛲᛲᛳ);
            r1.ᛲᛲᛸᲈ[r1.ᲁᲈᲁᛶ - r1.ᲇᛸᛵᛶ[r1.ᛴᛱᛲᛵ - 1].ᛶᛴᛵᲁ] = i2;
            this.ᛴᛱᛲᛵ = i;
        }
    }

    public final void ᲇᛲᛲᛳ() {
        int i = this.ᲁᲈᛳᛸ;
        if (i > 0) {
            int i2 = this.ᛸᛳᛱᛷ;
            if (i2 >= 0) {
                ᲈᛵᲇᛶ();
                ᛸᛳᛶᛶ r3 = this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                r3.ᛶᛲᲈᲈ(ᲇᲈᛱᛷ.ᲇᛲᛲᛳ);
                int i3 = r3.ᲁᲈᲁᛶ - r3.ᲇᛸᛵᛶ[r3.ᛴᛱᛲᛵ - 1].ᛶᛴᛵᲁ;
                int[] iArr = r3.ᛲᛲᛸᲈ;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.ᛸᛳᛱᛷ = -1;
            } else {
                int i4 = this.ᛷᲈᛸᲀ;
                int i5 = this.ᲀᛵᛵᲁ;
                ᲈᛵᲇᛶ();
                ᛸᛳᛶᛶ r4 = this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
                r4.ᛶᛲᲈᲈ(ᛶᲈᛷᛵ.ᲇᛲᛲᛳ);
                int i6 = r4.ᲁᲈᲁᛶ - r4.ᲇᛸᛵᛶ[r4.ᛴᛱᛲᛵ - 1].ᛶᛴᛵᲁ;
                int[] iArr2 = r4.ᛲᛲᛸᲈ;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.ᲀᛵᛵᲁ = -1;
                this.ᛷᲈᛸᲀ = -1;
            }
            this.ᲁᲈᛳᛸ = 0;
        }
    }

    public final void ᲇᛸᛵᛶ(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                ᛱᛶᛲᛵ.ᛶᛴᛵᲁ("Invalid remove index " + i);
            }
            if (this.ᛸᛳᛱᛷ == i) {
                this.ᲁᲈᛳᛸ += i2;
                return;
            }
            ᲇᛲᛲᛳ();
            this.ᛸᛳᛱᛷ = i;
            this.ᲁᲈᛳᛸ = i2;
        }
    }

    public final void ᲈᛵᲇᛶ() {
        int i = this.ᛲᛲᛸᲈ;
        if (i > 0) {
            ᛸᛳᛶᛶ r2 = this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ;
            r2.ᛶᛲᲈᲈ(ᛷᛳᲀᛸ.ᲇᛲᛲᛳ);
            r2.ᛲᛲᛸᲈ[r2.ᲁᲈᲁᛶ - r2.ᲇᛸᛵᛶ[r2.ᛴᛱᛲᛵ - 1].ᛶᛴᛵᲁ] = i;
            this.ᛲᛲᛸᲈ = 0;
        }
        ArrayList arrayList = this.ᲁᲈᲁᛶ;
        if (arrayList.isEmpty()) {
            return;
        }
        ᛵᛳᛱᛴ r6 = this.ᲈᛵᲇᛶ;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = arrayList.get(i2);
        }
        r6.getClass();
        if (size != 0) {
            ᛸᛳᛶᛶ r7 = r6.ᲇᛸᛵᛶ;
            r7.ᛶᛲᲈᲈ(ᲀᛷᲀᲇ.ᲇᛲᛲᛳ);
            ᛸᛴᛷᛷ.ᲇᲈᛷᲈ(r7, 0, objArr);
        }
        arrayList.clear();
    }
}

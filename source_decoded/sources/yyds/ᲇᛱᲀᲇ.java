package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛱᲀᲇ {
    public int ᛶᛴᛵᲁ;
    public int ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public Object ᲈᛵᲇᛶ;

    public final void ᛶᛴᛵᲁ(int i, int i2) {
        if (i < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Layout positions must be non-negative");
            return;
        }
        if (i2 < 0) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("Pixel distance must be non-negative");
            return;
        }
        int i3 = this.ᛸᛲᛵᲁ;
        int i4 = i3 << 1;
        int[] iArr = (int[]) this.ᲈᛵᲇᛶ;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.ᲈᛵᲇᛶ = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i4 >= iArr.length) {
            int[] iArr3 = new int[i3 << 2];
            this.ᲈᛵᲇᛶ = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = (int[]) this.ᲈᛵᲇᛶ;
        iArr4[i4] = i;
        iArr4[i4 + 1] = i2;
        this.ᛸᛲᛵᲁ++;
    }

    public final Object ᛸᛲᛵᲁ(int i) {
        return ((ᛸᛳᛶᛶ) this.ᲈᛵᲇᛶ).ᛸᛳᛱᛷ[this.ᛸᛲᛵᲁ + i];
    }

    public final int ᲇᛲᛲᛳ(int i) {
        return ((ᛸᛳᛶᛶ) this.ᲈᛵᲇᛶ).ᛲᛲᛸᲈ[this.ᲇᛲᛲᛳ + i];
    }

    public final void ᲈᛵᲇᛶ(ᛶᲇᛸᛵ r5, boolean z) {
        this.ᛸᛲᛵᲁ = 0;
        int[] iArr = (int[]) this.ᲈᛵᲇᛶ;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        ᛵᛷᲇᛶ r0 = r5.ᲁᛵᲀᛵ;
        if (r5.ᛸᛳᛶᲁ == null || r0 == null || !r0.ᛸᛳᛱᛷ) {
            return;
        }
        if (z) {
            if (!r5.ᲀᛵᛵᲁ.ᲀᛵᛵᲁ()) {
                r0.ᛸᛳᛱᛷ(r5.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ(), this);
            }
        } else if (!r5.ᛶᛵ()) {
            r0.ᲁᲈᲁᛶ(this.ᛶᛴᛵᲁ, this.ᲇᛲᛲᛳ, r5.ᛱᲀᛲᲀ, this);
        }
        int i = this.ᛸᛲᛵᲁ;
        if (i > r0.ᲀᛵᛵᲁ) {
            r0.ᲀᛵᛵᲁ = i;
            r0.ᛷᲈᛸᲀ = z;
            r5.ᲁᲈᲁᛶ.ᛶᛲᲁᲀ();
        }
    }
}

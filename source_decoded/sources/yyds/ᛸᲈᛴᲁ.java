package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲈᛴᲁ implements Comparable {
    public boolean ᛴᛱᛲᛵ;
    public int ᛵᛷᛶ;
    public float ᲀᛵᛵᲁ;
    public int ᛲᛲᛸᲈ = -1;
    public int ᲁᲈᲁᛶ = -1;
    public int ᛸᛳᛱᛷ = 0;
    public boolean ᛷᲈᛸᲀ = false;
    public final float[] ᲁᲈᛳᛸ = new float[9];
    public final float[] ᛶᛲᲁᲀ = new float[9];
    public ᛷᲇᛷᲇ[] ᲁᛱᲇᛳ = new ᛷᲇᛷᲇ[16];
    public int ᛲᛴᲁᛷ = 0;
    public int ᲇᲈᛱᛵ = 0;

    public ᛸᲈᛴᲁ(int i) {
        this.ᛵᛷᛶ = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.ᛲᛲᛸᲈ - ((ᛸᲈᛴᲁ) obj).ᛲᛲᛸᲈ;
    }

    public final String toString() {
        return String.valueOf(this.ᛲᛲᛸᲈ);
    }

    public final void ᛶᛴᛵᲁ(ᛷᲇᛷᲇ r4) {
        int i = 0;
        while (true) {
            int i2 = this.ᛲᛴᲁᛷ;
            ᛷᲇᛷᲇ[] r2 = this.ᲁᛱᲇᛳ;
            if (i >= i2) {
                if (i2 >= r2.length) {
                    r2 = (ᛷᲇᛷᲇ[]) Arrays.copyOf(r2, r2.length << 1);
                    this.ᲁᛱᲇᛳ = r2;
                }
                int i3 = this.ᛲᛴᲁᛷ;
                r2[i3] = r4;
                this.ᛲᛴᲁᛷ = i3 + 1;
                return;
            }
            if (r2[i] == r4) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void ᛸᛲᛵᲁ(ᛷᛱᛸᲁ r4, float f) {
        this.ᲀᛵᛵᲁ = f;
        this.ᛷᲈᛸᲀ = true;
        int i = this.ᛲᛴᲁᛷ;
        this.ᲁᲈᲁᛶ = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.ᲁᛱᲇᛳ[i2].ᲁᲈᲁᛶ(r4, this, false);
        }
        this.ᛲᛴᲁᛷ = 0;
    }

    public final void ᲇᛲᛲᛳ() {
        this.ᛵᛷᛶ = 5;
        this.ᛸᛳᛱᛷ = 0;
        this.ᛲᛲᛸᲈ = -1;
        this.ᲁᲈᲁᛶ = -1;
        this.ᲀᛵᛵᲁ = 0.0f;
        this.ᛷᲈᛸᲀ = false;
        int i = this.ᛲᛴᲁᛷ;
        for (int i2 = 0; i2 < i; i2++) {
            this.ᲁᛱᲇᛳ[i2] = null;
        }
        this.ᛲᛴᲁᛷ = 0;
        this.ᲇᲈᛱᛵ = 0;
        this.ᛴᛱᛲᛵ = false;
        Arrays.fill(this.ᛶᛲᲁᲀ, 0.0f);
    }

    public final void ᲇᛸᛵᛶ(ᛷᛱᛸᲁ r5, ᛷᲇᛷᲇ r6) {
        int i = this.ᛲᛴᲁᛷ;
        for (int i2 = 0; i2 < i; i2++) {
            this.ᲁᛱᲇᛳ[i2].ᛸᛳᛱᛷ(r5, r6, false);
        }
        this.ᛲᛴᲁᛷ = 0;
    }

    public final void ᲈᛵᲇᛶ(ᛷᲇᛷᲇ r5) {
        int i = this.ᛲᛴᲁᛷ;
        int i2 = 0;
        while (i2 < i) {
            if (this.ᲁᛱᲇᛳ[i2] == r5) {
                while (i2 < i - 1) {
                    ᛷᲇᛷᲇ[] r6 = this.ᲁᛱᲇᛳ;
                    int i3 = i2 + 1;
                    r6[i2] = r6[i3];
                    i2 = i3;
                }
                this.ᛲᛴᲁᛷ--;
                return;
            }
            i2++;
        }
    }
}

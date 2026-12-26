package yyds;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᛶᲀ {
    public ᛵᛴᛸᛴ ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public int ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public int ᲈᛵᲇᛶ;

    public ᛵᲈᛶᲀ() {
        ᲇᛲᛲᛳ();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
        sb.append(this.ᲈᛵᲇᛶ);
        sb.append(", mCoordinate=");
        sb.append(this.ᲇᛲᛲᛳ);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.ᛸᛲᛵᲁ);
        sb.append(", mValid=");
        return ᲁᛸᛵᛴ.ᛷᲈᛸᲀ(sb, this.ᲇᛸᛵᛶ, '}');
    }

    public final void ᛶᛴᛵᲁ() {
        boolean z = this.ᛸᛲᛵᲁ;
        ᛵᛴᛸᛴ r1 = this.ᛶᛴᛵᲁ;
        this.ᲇᛲᛲᛳ = z ? r1.ᛸᛳᛱᛷ() : r1.ᛶᛲᲁᲀ();
    }

    public final void ᲇᛲᛲᛳ() {
        this.ᲈᛵᲇᛶ = -1;
        this.ᲇᛲᛲᛳ = Integer.MIN_VALUE;
        this.ᛸᛲᛵᲁ = false;
        this.ᲇᛸᛵᛶ = false;
    }

    public final void ᲈᛵᲇᛶ(View view, int i) {
        ᛵᛴᛸᛴ r0 = this.ᛶᛴᛵᲁ;
        int i2 = Integer.MIN_VALUE == r0.ᛶᛴᛵᲁ ? 0 : r0.ᲁᛱᲇᛳ() - r0.ᛶᛴᛵᲁ;
        if (i2 >= 0) {
            boolean z = this.ᛸᛲᛵᲁ;
            ᛵᛴᛸᛴ r1 = this.ᛶᛴᛵᲁ;
            if (z) {
                int i3 = r1.ᛸᛲᛵᲁ(view);
                ᛵᛴᛸᛴ r2 = this.ᛶᛴᛵᲁ;
                this.ᲇᛲᛲᛳ = (Integer.MIN_VALUE != r2.ᛶᛴᛵᲁ ? r2.ᲁᛱᲇᛳ() - r2.ᛶᛴᛵᲁ : 0) + i3;
            } else {
                this.ᲇᛲᛲᛳ = r1.ᛲᛲᛸᲈ(view);
            }
            this.ᲈᛵᲇᛶ = i;
            return;
        }
        this.ᲈᛵᲇᛶ = i;
        boolean z2 = this.ᛸᛲᛵᲁ;
        ᛵᛴᛸᛴ r3 = this.ᛶᛴᛵᲁ;
        if (!z2) {
            int i4 = r3.ᛲᛲᛸᲈ(view);
            int i5 = i4 - this.ᛶᛴᛵᲁ.ᛶᛲᲁᲀ();
            this.ᲇᛲᛲᛳ = i4;
            if (i5 > 0) {
                int i6 = (this.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() - Math.min(0, (this.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() - i2) - this.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(view))) - (this.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(view) + i4);
                if (i6 < 0) {
                    this.ᲇᛲᛲᛳ -= Math.min(i5, -i6);
                    return;
                }
                return;
            }
            return;
        }
        int i7 = (r3.ᛸᛳᛱᛷ() - i2) - this.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(view);
        this.ᲇᛲᛲᛳ = this.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ() - i7;
        if (i7 > 0) {
            int i8 = this.ᲇᛲᛲᛳ - this.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(view);
            int i9 = this.ᛶᛴᛵᲁ.ᛶᛲᲁᲀ();
            int iMin = i8 - (Math.min(this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ(view) - i9, 0) + i9);
            if (iMin < 0) {
                this.ᲇᛲᛲᛳ = Math.min(i7, -iMin) + this.ᲇᛲᛲᛳ;
            }
        }
    }
}

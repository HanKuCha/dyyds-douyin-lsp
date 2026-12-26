package yyds;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛷᲇᛷᲇ {
    public final ᲀᛴᛴᛲ ᛸᛲᛵᲁ;
    public ᛸᲈᛴᲁ ᛶᛴᛵᲁ = null;
    public float ᲈᛵᲇᛶ = 0.0f;
    public final ArrayList ᲇᛲᛲᛳ = new ArrayList();
    public boolean ᲇᛸᛵᛶ = false;

    public ᛷᲇᛷᲇ(ᛸᲀᲈᛷ r2) {
        this.ᛸᛲᛵᲁ = new ᲀᛴᛴᛲ(this, r2);
    }

    public String toString() {
        boolean z;
        ᛸᲈᛴᲁ r0 = this.ᛶᛴᛵᲁ;
        String strConcat = (r0 == null ? "0" : String.valueOf(r0)).concat(" = ");
        if (this.ᲈᛵᲇᛶ != 0.0f) {
            strConcat = strConcat + this.ᲈᛵᲇᛶ;
            z = true;
        } else {
            z = false;
        }
        ᲀᛴᛴᛲ r10 = this.ᛸᛲᛵᲁ;
        int i = r10.ᛸᛲᛵᲁ();
        for (int i2 = 0; i2 < i; i2++) {
            ᛸᲈᛴᲁ r6 = r10.ᲇᛸᛵᛶ(i2);
            if (r6 != null) {
                float f = r10.ᛴᛱᛲᛵ(i2);
                if (f != 0.0f) {
                    String strValueOf = String.valueOf(r6.ᛲᛲᛸᲈ);
                    if (z) {
                        if (f > 0.0f) {
                            strConcat = strConcat.concat(" + ");
                        } else {
                            strConcat = strConcat.concat(" - ");
                            f *= -1.0f;
                        }
                    } else if (f < 0.0f) {
                        strConcat = strConcat.concat("- ");
                        f *= -1.0f;
                    }
                    strConcat = f == 1.0f ? strConcat.concat(strValueOf) : strConcat + f + " " + strValueOf;
                    z = true;
                }
            }
        }
        return !z ? strConcat.concat("0.0") : strConcat;
    }

    public final void ᛲᛲᛸᲈ(ᛸᲈᛴᲁ r6) {
        ᛸᲈᛴᲁ r0 = this.ᛶᛴᛵᲁ;
        ᲀᛴᛴᛲ r2 = this.ᛸᛲᛵᲁ;
        if (r0 != null) {
            r2.ᛲᛲᛸᲈ(r0, -1.0f);
            this.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ = -1;
            this.ᛶᛴᛵᲁ = null;
        }
        float f = r2.ᲁᲈᲁᛶ(r6, true) * (-1.0f);
        this.ᛶᛴᛵᲁ = r6;
        if (f == 1.0f) {
            return;
        }
        this.ᲈᛵᲇᛶ /= f;
        int i = r2.ᲁᲈᲁᛶ;
        for (int i2 = 0; i != -1 && i2 < r2.ᛶᛴᛵᲁ; i2++) {
            float[] fArr = r2.ᛲᛲᛸᲈ;
            fArr[i] = fArr[i] / f;
            i = r2.ᛴᛱᛲᛵ[i];
        }
    }

    public final ᛸᲈᛴᲁ ᛴᛱᛲᛵ(boolean[] zArr, ᛸᲈᛴᲁ r11) {
        int i;
        ᲀᛴᛴᛲ r9 = this.ᛸᛲᛵᲁ;
        int i2 = r9.ᛸᛲᛵᲁ();
        ᛸᲈᛴᲁ r2 = null;
        float f = 0.0f;
        for (int i3 = 0; i3 < i2; i3++) {
            float f2 = r9.ᛴᛱᛲᛵ(i3);
            if (f2 < 0.0f) {
                ᛸᲈᛴᲁ r6 = r9.ᲇᛸᛵᛶ(i3);
                if ((zArr == null || !zArr[r6.ᛲᛲᛸᲈ]) && r6 != r11 && (((i = r6.ᛵᛷᛶ) == 3 || i == 4) && f2 < f)) {
                    f = f2;
                    r2 = r6;
                }
            }
        }
        return r2;
    }

    public final void ᛶᛴᛵᲁ(ᛷᛱᛸᲁ r3, int i) {
        ᛸᲈᛴᲁ r0 = r3.ᲀᛵᛵᲁ(i);
        ᲀᛴᛴᛲ r2 = this.ᛸᛲᛵᲁ;
        r2.ᛲᛲᛸᲈ(r0, 1.0f);
        r2.ᛲᛲᛸᲈ(r3.ᲀᛵᛵᲁ(i), -1.0f);
    }

    public ᛸᲈᛴᲁ ᛸᛲᛵᲁ(boolean[] zArr) {
        return ᛴᛱᛲᛵ(zArr, null);
    }

    public void ᛸᛳᛱᛷ(ᛷᛱᛸᲁ r8, ᛷᲇᛷᲇ r9, boolean z) {
        ᲀᛴᛴᛲ r0 = this.ᛸᛲᛵᲁ;
        r0.getClass();
        float f = r0.ᲇᛲᛲᛳ(r9.ᛶᛴᛵᲁ);
        r0.ᲁᲈᲁᛶ(r9.ᛶᛴᛵᲁ, z);
        ᲀᛴᛴᛲ r2 = r9.ᛸᛲᛵᲁ;
        int i = r2.ᛸᛲᛵᲁ();
        for (int i2 = 0; i2 < i; i2++) {
            ᛸᲈᛴᲁ r5 = r2.ᲇᛸᛵᛶ(i2);
            r0.ᛶᛴᛵᲁ(r5, r2.ᲇᛲᛲᛳ(r5) * f, z);
        }
        this.ᲈᛵᲇᛶ = (r9.ᲈᛵᲇᛶ * f) + this.ᲈᛵᲇᛶ;
        if (z) {
            r9.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(this);
        }
        if (this.ᛶᛴᛵᲁ == null || r0.ᛸᛲᛵᲁ() != 0) {
            return;
        }
        this.ᲇᛸᛵᛶ = true;
        r8.ᲈᛵᲇᛶ = true;
    }

    public final void ᲁᲈᲁᛶ(ᛷᛱᛸᲁ r5, ᛸᲈᛴᲁ r6, boolean z) {
        if (r6.ᛷᲈᛸᲀ) {
            ᲀᛴᛴᛲ r0 = this.ᛸᛲᛵᲁ;
            float f = r0.ᲇᛲᛲᛳ(r6);
            this.ᲈᛵᲇᛶ = (r6.ᲀᛵᛵᲁ * f) + this.ᲈᛵᲇᛶ;
            r0.ᲁᲈᲁᛶ(r6, z);
            if (z) {
                r6.ᲈᛵᲇᛶ(this);
            }
            if (r0.ᛸᛲᛵᲁ() == 0) {
                this.ᲇᛸᛵᛶ = true;
                r5.ᲈᛵᲇᛶ = true;
            }
        }
    }

    public final void ᲇᛲᛲᛳ(ᛸᲈᛴᲁ r3, ᛸᲈᛴᲁ r4, ᛸᲈᛴᲁ r5, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.ᲈᛵᲇᛶ = i;
        }
        ᲀᛴᛴᛲ r2 = this.ᛸᛲᛵᲁ;
        if (z) {
            r2.ᛲᛲᛸᲈ(r3, 1.0f);
            r2.ᛲᛲᛸᲈ(r4, -1.0f);
            r2.ᛲᛲᛸᲈ(r5, 1.0f);
        } else {
            r2.ᛲᛲᛸᲈ(r3, -1.0f);
            r2.ᛲᛲᛸᲈ(r4, 1.0f);
            r2.ᛲᛲᛸᲈ(r5, -1.0f);
        }
    }

    public boolean ᲇᛸᛵᛶ() {
        return this.ᛶᛴᛵᲁ == null && this.ᲈᛵᲇᛶ == 0.0f && this.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ() == 0;
    }

    public final void ᲈᛵᲇᛶ(ᛸᲈᛴᲁ r3, ᛸᲈᛴᲁ r4, ᛸᲈᛴᲁ r5, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.ᲈᛵᲇᛶ = i;
        }
        ᲀᛴᛴᛲ r2 = this.ᛸᛲᛵᲁ;
        if (z) {
            r2.ᛲᛲᛸᲈ(r3, 1.0f);
            r2.ᛲᛲᛸᲈ(r4, -1.0f);
            r2.ᛲᛲᛸᲈ(r5, -1.0f);
        } else {
            r2.ᛲᛲᛸᲈ(r3, -1.0f);
            r2.ᛲᛲᛸᲈ(r4, 1.0f);
            r2.ᛲᛲᛸᲈ(r5, 1.0f);
        }
    }
}

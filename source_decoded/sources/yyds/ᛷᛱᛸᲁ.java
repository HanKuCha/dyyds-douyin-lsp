package yyds;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛱᛸᲁ {
    public static boolean ᛵᛷᛶ;
    public final ᛸᲀᲈᛷ ᛶᛲᲁᲀ;
    public final ᛴᛳᛶᛲ ᛸᛲᛵᲁ;
    public ᛷᲇᛷᲇ ᲇᲈᛱᛵ;
    public int ᛶᛴᛵᲁ = 1000;
    public boolean ᲈᛵᲇᛶ = false;
    public int ᲇᛲᛲᛳ = 0;
    public int ᲇᛸᛵᛶ = 32;
    public int ᛴᛱᛲᛵ = 32;
    public boolean ᲁᲈᲁᛶ = false;
    public boolean[] ᛸᛳᛱᛷ = new boolean[32];
    public int ᲀᛵᛵᲁ = 1;
    public int ᛷᲈᛸᲀ = 0;
    public int ᲁᲈᛳᛸ = 32;
    public ᛸᲈᛴᲁ[] ᲁᛱᲇᛳ = new ᛸᲈᛴᲁ[1000];
    public int ᛲᛴᲁᛷ = 0;
    public ᛷᲇᛷᲇ[] ᛲᛲᛸᲈ = new ᛷᲇᛷᲇ[32];

    public ᛷᛱᛸᲁ() {
        ᲁᛵᲀᛵ();
        ᛸᲀᲈᛷ r0 = new ᛸᲀᲈᛷ((byte) 8, false);
        r0.ᲁᲈᲁᛶ = new ᛴᛸᛴᛸ();
        r0.ᛲᛲᛸᲈ = new ᛴᛸᛴᛸ();
        r0.ᛸᛳᛱᛷ = new ᛸᲈᛴᲁ[32];
        this.ᛶᛲᲁᲀ = r0;
        ᛴᛳᛶᛲ r2 = new ᛴᛳᛶᛲ(r0);
        r2.ᛴᛱᛲᛵ = new ᛸᲈᛴᲁ[128];
        r2.ᛲᛲᛸᲈ = new ᛸᲈᛴᲁ[128];
        r2.ᲁᲈᲁᛶ = 0;
        r2.ᛸᛳᛱᛷ = new ᲇᛱᛳᛶ(r2);
        this.ᛸᛲᛵᲁ = r2;
        this.ᲇᲈᛱᛵ = new ᛷᲇᛷᲇ(r0);
    }

    public static int ᲁᛱᲇᛳ(Object obj) {
        ᛸᲈᛴᲁ r1 = ((ᲀᲁᛷᲁ) obj).ᛸᛳᛱᛷ;
        if (r1 != null) {
            return (int) (r1.ᲀᛵᛵᲁ + 0.5f);
        }
        return 0;
    }

    public final void ᛲᛲᛸᲈ(ᛸᲈᛴᲁ r4, ᛸᲈᛴᲁ r5, int i, int i2) {
        ᛷᲇᛷᲇ r0 = ᲁᲈᛳᛸ();
        ᛸᲈᛴᲁ r1 = ᛶᛲᲁᲀ();
        r1.ᛸᛳᛱᛷ = 0;
        r0.ᲇᛲᛲᛳ(r4, r5, r1, i);
        if (i2 != 8) {
            r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(ᲀᛵᛵᲁ(i2), (int) (r0.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(r1) * (-1.0f)));
        }
        ᲇᛲᛲᛳ(r0);
    }

    public final void ᛲᛴᲁᛷ() {
        int i = this.ᲇᛸᛵᛶ << 1;
        this.ᲇᛸᛵᛶ = i;
        this.ᛲᛲᛸᲈ = (ᛷᲇᛷᲇ[]) Arrays.copyOf(this.ᛲᛲᛸᲈ, i);
        ᛸᲀᲈᛷ r0 = this.ᛶᛲᲁᲀ;
        r0.ᛸᛳᛱᛷ = (ᛸᲈᛴᲁ[]) Arrays.copyOf((ᛸᲈᛴᲁ[]) r0.ᛸᛳᛱᛷ, this.ᲇᛸᛵᛶ);
        int i2 = this.ᲇᛸᛵᛶ;
        this.ᛸᛳᛱᛷ = new boolean[i2];
        this.ᛴᛱᛲᛵ = i2;
        this.ᲁᲈᛳᛸ = i2;
    }

    public final void ᛴᛱᛲᛵ(ᛸᲈᛴᲁ r4, ᛸᲈᛴᲁ r5, int i, int i2) {
        ᛷᲇᛷᲇ r0 = ᲁᲈᛳᛸ();
        ᛸᲈᛴᲁ r1 = ᛶᛲᲁᲀ();
        r1.ᛸᛳᛱᛷ = 0;
        r0.ᲈᛵᲇᛶ(r4, r5, r1, i);
        if (i2 != 8) {
            r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(ᲀᛵᛵᲁ(i2), (int) (r0.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(r1) * (-1.0f)));
        }
        ᲇᛲᛲᛳ(r0);
    }

    public final void ᛵᛷᛶ(ᛴᛳᛶᛲ r19) {
        for (int i = 0; i < this.ᛷᲈᛸᲀ; i++) {
            ᛷᲇᛷᲇ r3 = this.ᛲᛲᛸᲈ[i];
            int i2 = 1;
            if (r3.ᛶᛴᛵᲁ.ᛵᛷᛶ != 1) {
                float f = 0.0f;
                if (r3.ᲈᛵᲇᛶ < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f2 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.ᛷᲈᛸᲀ) {
                            ᛷᲇᛷᲇ r12 = this.ᛲᛲᛸᲈ[i6];
                            if (r12.ᛶᛴᛵᲁ.ᛵᛷᛶ != i2 && !r12.ᲇᛸᛵᛶ && r12.ᲈᛵᲇᛶ < f) {
                                int i8 = r12.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ();
                                int i9 = 0;
                                while (i9 < i8) {
                                    ᛸᲈᛴᲁ r15 = r12.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(i9);
                                    float f3 = r12.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(r15);
                                    if (f3 > f) {
                                        for (int i10 = 0; i10 < 9; i10++) {
                                            float f4 = r15.ᲁᲈᛳᛸ[i10] / f3;
                                            if ((f4 < f2 && i10 == i7) || i10 > i7) {
                                                i7 = i10;
                                                i5 = r15.ᛲᛲᛸᲈ;
                                                i4 = i6;
                                                f2 = f4;
                                            }
                                        }
                                    }
                                    i9++;
                                    f = 0.0f;
                                }
                            }
                            i6++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            ᛷᲇᛷᲇ r1 = this.ᛲᛲᛸᲈ[i4];
                            r1.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ = -1;
                            r1.ᛲᛲᛸᲈ(((ᛸᲈᛴᲁ[]) this.ᛶᛲᲁᲀ.ᛸᛳᛱᛷ)[i5]);
                            ᛸᲈᛴᲁ r4 = r1.ᛶᛴᛵᲁ;
                            r4.ᲁᲈᲁᛶ = i4;
                            r4.ᲇᛸᛵᛶ(this, r1);
                        } else {
                            z = true;
                        }
                        if (i3 > this.ᲀᛵᛵᲁ / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i2 = 1;
                    }
                    break;
                }
            }
        }
        ᛸᛳᛶᲁ(r19);
        ᛸᛳᛱᛷ();
    }

    public final ᛸᲈᛴᲁ ᛶᛲᲁᲀ() {
        if (this.ᲀᛵᛵᲁ + 1 >= this.ᛴᛱᛲᛵ) {
            ᛲᛴᲁᛷ();
        }
        ᛸᲈᛴᲁ r0 = ᛶᛴᛵᲁ(3);
        int i = this.ᲇᛲᛲᛳ + 1;
        this.ᲇᛲᛲᛳ = i;
        this.ᲀᛵᛵᲁ++;
        r0.ᛲᛲᛸᲈ = i;
        ((ᛸᲈᛴᲁ[]) this.ᛶᛲᲁᲀ.ᛸᛳᛱᛷ)[i] = r0;
        return r0;
    }

    public final ᛸᲈᛴᲁ ᛶᛴᛵᲁ(int i) {
        ᛴᛸᛴᛸ r0 = (ᛴᛸᛴᛸ) this.ᛶᛲᲁᲀ.ᛲᛲᛸᲈ;
        int i2 = r0.ᲈᛵᲇᛶ;
        Object obj = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = r0.ᛶᛴᛵᲁ;
            Object obj2 = objArr[i3];
            objArr[i3] = null;
            r0.ᲈᛵᲇᛶ = i3;
            obj = obj2;
        }
        ᛸᲈᛴᲁ r2 = (ᛸᲈᛴᲁ) obj;
        if (r2 == null) {
            r2 = new ᛸᲈᛴᲁ(i);
            r2.ᛵᛷᛶ = i;
        } else {
            r2.ᲇᛲᛲᛳ();
            r2.ᛵᛷᛶ = i;
        }
        int i4 = this.ᛲᛴᲁᛷ;
        int i5 = this.ᛶᛴᛵᲁ;
        if (i4 >= i5) {
            int i6 = i5 << 1;
            this.ᛶᛴᛵᲁ = i6;
            this.ᲁᛱᲇᛳ = (ᛸᲈᛴᲁ[]) Arrays.copyOf(this.ᲁᛱᲇᛳ, i6);
        }
        ᛸᲈᛴᲁ[] r6 = this.ᲁᛱᲇᛳ;
        int i7 = this.ᛲᛴᲁᛷ;
        this.ᛲᛴᲁᛷ = i7 + 1;
        r6[i7] = r2;
        return r2;
    }

    public final ᛸᲈᛴᲁ ᛷᲈᛸᲀ(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.ᲀᛵᛵᲁ + 1 >= this.ᛴᛱᛲᛵ) {
            ᛲᛴᲁᛷ();
        }
        if (!(obj instanceof ᲀᲁᛷᲁ)) {
            return null;
        }
        ᲀᲁᛷᲁ r6 = (ᲀᲁᛷᲁ) obj;
        ᛸᲈᛴᲁ r0 = r6.ᛸᛳᛱᛷ;
        if (r0 == null) {
            r6.ᲁᲈᲁᛶ();
            r0 = r6.ᛸᛳᛱᛷ;
        }
        int i = r0.ᛲᛲᛸᲈ;
        ᛸᲀᲈᛷ r3 = this.ᛶᛲᲁᲀ;
        if (i != -1 && i <= this.ᲇᛲᛲᛳ && ((ᛸᲈᛴᲁ[]) r3.ᛸᛳᛱᛷ)[i] != null) {
            return r0;
        }
        if (i != -1) {
            r0.ᲇᛲᛲᛳ();
        }
        int i2 = this.ᲇᛲᛲᛳ + 1;
        this.ᲇᛲᛲᛳ = i2;
        this.ᲀᛵᛵᲁ++;
        r0.ᛲᛲᛸᲈ = i2;
        r0.ᛵᛷᛶ = 1;
        ((ᛸᲈᛴᲁ[]) r3.ᛸᛳᛱᛷ)[i2] = r0;
        return r0;
    }

    public final void ᛸᛲᛵᲁ(ᛸᲈᛴᲁ r5, int i) {
        int i2 = r5.ᲁᲈᲁᛶ;
        if (i2 == -1) {
            r5.ᛸᛲᛵᲁ(this, i);
            for (int i3 = 0; i3 < this.ᲇᛲᛲᛳ + 1; i3++) {
                ᛸᲈᛴᲁ r6 = ((ᛸᲈᛴᲁ[]) this.ᛶᛲᲁᲀ.ᛸᛳᛱᛷ)[i3];
            }
            return;
        }
        if (i2 == -1) {
            ᛷᲇᛷᲇ r0 = ᲁᲈᛳᛸ();
            r0.ᛶᛴᛵᲁ = r5;
            float f = i;
            r5.ᲀᛵᛵᲁ = f;
            r0.ᲈᛵᲇᛶ = f;
            r0.ᲇᛸᛵᛶ = true;
            ᲇᛲᛲᛳ(r0);
            return;
        }
        ᛷᲇᛷᲇ r1 = this.ᛲᛲᛸᲈ[i2];
        if (r1.ᲇᛸᛵᛶ) {
            r1.ᲈᛵᲇᛶ = i;
            return;
        }
        if (r1.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ() == 0) {
            r1.ᲇᛸᛵᛶ = true;
            r1.ᲈᛵᲇᛶ = i;
            return;
        }
        ᛷᲇᛷᲇ r2 = ᲁᲈᛳᛸ();
        if (i < 0) {
            r2.ᲈᛵᲇᛶ = i * (-1);
            r2.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r5, 1.0f);
        } else {
            r2.ᲈᛵᲇᛶ = i;
            r2.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r5, -1.0f);
        }
        ᲇᛲᛲᛳ(r2);
    }

    public final void ᛸᛳᛱᛷ() {
        for (int i = 0; i < this.ᛷᲈᛸᲀ; i++) {
            ᛷᲇᛷᲇ r1 = this.ᛲᛲᛸᲈ[i];
            r1.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ = r1.ᲈᛵᲇᛶ;
        }
    }

    public final void ᛸᛳᛶᲁ(ᛷᲇᛷᲇ r17) {
        boolean z;
        int i = 0;
        for (int i2 = 0; i2 < this.ᲀᛵᛵᲁ; i2++) {
            this.ᛸᛳᛱᛷ[i2] = false;
        }
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            i3++;
            if (i3 >= (this.ᲀᛵᛵᲁ << 1)) {
                return;
            }
            ᛸᲈᛴᲁ r6 = r17.ᛶᛴᛵᲁ;
            if (r6 != null) {
                this.ᛸᛳᛱᛷ[r6.ᛲᛲᛸᲈ] = true;
            }
            ᛸᲈᛴᲁ r7 = r17.ᛸᛲᛵᲁ(this.ᛸᛳᛱᛷ);
            if (r7 != null) {
                boolean[] zArr = this.ᛸᛳᛱᛷ;
                int i4 = r7.ᛲᛲᛸᲈ;
                if (zArr[i4]) {
                    return;
                }
                zArr[i4] = true;
                float f = Float.MAX_VALUE;
                int i5 = i;
                int i6 = -1;
                while (i5 < this.ᛷᲈᛸᲀ) {
                    ᛷᲇᛷᲇ r11 = this.ᛲᛲᛸᲈ[i5];
                    if (r11.ᛶᛴᛵᲁ.ᛵᛷᛶ != 1 && !r11.ᲇᛸᛵᛶ) {
                        ᲀᛴᛴᛲ r12 = r11.ᛸᛲᛵᲁ;
                        int i7 = r12.ᲁᲈᲁᛶ;
                        if (i7 == -1) {
                            z = false;
                            break;
                        }
                        int i8 = i;
                        while (true) {
                            if (i7 == -1 || i8 >= r12.ᛶᛴᛵᲁ) {
                                z = false;
                                break;
                            } else if (r12.ᲇᛸᛵᛶ[i7] == r7.ᛲᛲᛸᲈ) {
                                z = true;
                                break;
                            } else {
                                i7 = r12.ᛴᛱᛲᛵ[i7];
                                i8++;
                            }
                        }
                        if (z) {
                            float f2 = r11.ᛸᛲᛵᲁ.ᲇᛲᛲᛳ(r7);
                            if (f2 < 0.0f) {
                                float f3 = (-r11.ᲈᛵᲇᛶ) / f2;
                                if (f3 < f) {
                                    i6 = i5;
                                    f = f3;
                                }
                            }
                        }
                    }
                    i5++;
                    i = 0;
                }
                if (i6 > -1) {
                    ᛷᲇᛷᲇ r2 = this.ᛲᛲᛸᲈ[i6];
                    r2.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ = -1;
                    r2.ᛲᛲᛸᲈ(r7);
                    ᛸᲈᛴᲁ r5 = r2.ᛶᛴᛵᲁ;
                    r5.ᲁᲈᲁᛶ = i6;
                    r5.ᲇᛸᛵᛶ(this, r2);
                }
            } else {
                z2 = true;
            }
            i = 0;
        }
    }

    public final ᛸᲈᛴᲁ ᲀᛵᛵᲁ(int i) {
        if (this.ᲀᛵᛵᲁ + 1 >= this.ᛴᛱᛲᛵ) {
            ᛲᛴᲁᛷ();
        }
        ᛸᲈᛴᲁ r0 = ᛶᛴᛵᲁ(4);
        float[] fArr = r0.ᛶᛲᲁᲀ;
        int i2 = this.ᲇᛲᛲᛳ + 1;
        this.ᲇᛲᛲᛳ = i2;
        this.ᲀᛵᛵᲁ++;
        r0.ᛲᛲᛸᲈ = i2;
        r0.ᛸᛳᛱᛷ = i;
        ((ᛸᲈᛴᲁ[]) this.ᛶᛲᲁᲀ.ᛸᛳᛱᛷ)[i2] = r0;
        ᛴᛳᛶᛲ r4 = this.ᛸᛲᛵᲁ;
        r4.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ = r0;
        Arrays.fill(fArr, 0.0f);
        fArr[r0.ᛸᛳᛱᛷ] = 1.0f;
        r4.ᲀᛵᛵᲁ(r0);
        return r0;
    }

    public final void ᲁᛵᲀᛵ() {
        for (int i = 0; i < this.ᛷᲈᛸᲀ; i++) {
            ᛷᲇᛷᲇ r1 = this.ᛲᛲᛸᲈ[i];
            if (r1 != null) {
                ((ᛴᛸᛴᛸ) this.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ).ᲈᛵᲇᛶ(r1);
            }
            this.ᛲᛲᛸᲈ[i] = null;
        }
    }

    public final ᛷᲇᛷᲇ ᲁᲈᛳᛸ() {
        Object obj;
        ᛸᲀᲈᛷ r5 = this.ᛶᛲᲁᲀ;
        ᛴᛸᛴᛸ r0 = (ᛴᛸᛴᛸ) r5.ᲁᲈᲁᛶ;
        int i = r0.ᲈᛵᲇᛶ;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = r0.ᛶᛴᛵᲁ;
            obj = objArr[i2];
            objArr[i2] = null;
            r0.ᲈᛵᲇᛶ = i2;
        } else {
            obj = null;
        }
        ᛷᲇᛷᲇ r4 = (ᛷᲇᛷᲇ) obj;
        if (r4 == null) {
            return new ᛷᲇᛷᲇ(r5);
        }
        r4.ᛶᛴᛵᲁ = null;
        r4.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ();
        r4.ᲈᛵᲇᛶ = 0.0f;
        r4.ᲇᛸᛵᛶ = false;
        return r4;
    }

    public final void ᲁᲈᲁᛶ(ᛷᲇᛷᲇ r8) {
        int i;
        if (r8.ᲇᛸᛵᛶ) {
            r8.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(this, r8.ᲈᛵᲇᛶ);
        } else {
            ᛷᲇᛷᲇ[] r0 = this.ᛲᛲᛸᲈ;
            int i2 = this.ᛷᲈᛸᲀ;
            r0[i2] = r8;
            ᛸᲈᛴᲁ r1 = r8.ᛶᛴᛵᲁ;
            r1.ᲁᲈᲁᛶ = i2;
            this.ᛷᲈᛸᲀ = i2 + 1;
            r1.ᲇᛸᛵᛶ(this, r8);
        }
        if (this.ᲈᛵᲇᛶ) {
            int i3 = 0;
            while (i3 < this.ᛷᲈᛸᲀ) {
                if (this.ᛲᛲᛸᲈ[i3] == null) {
                    System.out.println("WTF");
                }
                ᛷᲇᛷᲇ r2 = this.ᛲᛲᛸᲈ[i3];
                if (r2 != null && r2.ᲇᛸᛵᛶ) {
                    r2.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(this, r2.ᲈᛵᲇᛶ);
                    ((ᛴᛸᛴᛸ) this.ᛶᛲᲁᲀ.ᲁᲈᲁᛶ).ᲈᛵᲇᛶ(r2);
                    this.ᛲᛲᛸᲈ[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.ᛷᲈᛸᲀ;
                        if (i4 >= i) {
                            break;
                        }
                        ᛷᲇᛷᲇ[] r3 = this.ᛲᛲᛸᲈ;
                        int i6 = i4 - 1;
                        ᛷᲇᛷᲇ r5 = r3[i4];
                        r3[i6] = r5;
                        ᛸᲈᛴᲁ r4 = r5.ᛶᛴᛵᲁ;
                        if (r4.ᲁᲈᲁᛶ == i4) {
                            r4.ᲁᲈᲁᛶ = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.ᛲᛲᛸᲈ[i5] = null;
                    }
                    this.ᛷᲈᛸᲀ = i - 1;
                    i3--;
                }
                i3++;
            }
            this.ᲈᛵᲇᛶ = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fa  */
    public final void ᲇᛲᛲᛳ(ᛷᲇᛷᲇ r18) {
        boolean z;
        boolean z2;
        ᛸᲈᛴᲁ r2;
        if (this.ᛷᲈᛸᲀ + 1 >= this.ᲁᲈᛳᛸ || this.ᲀᛵᛵᲁ + 1 >= this.ᛴᛱᛲᛵ) {
            ᛲᛴᲁᛷ();
        }
        if (r18.ᲇᛸᛵᛶ) {
            z = false;
        } else {
            ArrayList arrayList = r18.ᲇᛲᛲᛳ;
            if (this.ᛲᛲᛸᲈ.length != 0) {
                boolean z3 = false;
                while (!z3) {
                    int i = r18.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ();
                    for (int i2 = 0; i2 < i; i2++) {
                        ᛸᲈᛴᲁ r9 = r18.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(i2);
                        if (r9.ᲁᲈᲁᛶ != -1 || r9.ᛷᲈᛸᲀ) {
                            arrayList.add(r9);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i3 = 0; i3 < size; i3++) {
                            ᛸᲈᛴᲁ r10 = (ᛸᲈᛴᲁ) arrayList.get(i3);
                            if (r10.ᛷᲈᛸᲀ) {
                                r18.ᲁᲈᲁᛶ(this, r10, true);
                            } else {
                                r18.ᛸᛳᛱᛷ(this, this.ᛲᛲᛸᲈ[r10.ᲁᲈᲁᛶ], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z3 = true;
                    }
                }
                if (r18.ᛶᛴᛵᲁ != null && r18.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ() == 0) {
                    r18.ᲇᛸᛵᛶ = true;
                    this.ᲈᛵᲇᛶ = true;
                }
            }
            if (r18.ᲇᛸᛵᛶ()) {
                return;
            }
            float f = r18.ᲈᛵᲇᛶ;
            float f2 = 0.0f;
            if (f < 0.0f) {
                r18.ᲈᛵᲇᛶ = f * (-1.0f);
                ᲀᛴᛴᛲ r3 = r18.ᛸᛲᛵᲁ;
                int i4 = r3.ᲁᲈᲁᛶ;
                for (int i5 = 0; i4 != -1 && i5 < r3.ᛶᛴᛵᲁ; i5++) {
                    float[] fArr = r3.ᛲᛲᛸᲈ;
                    fArr[i4] = fArr[i4] * (-1.0f);
                    i4 = r3.ᛴᛱᛲᛵ[i4];
                }
            }
            int i6 = r18.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ();
            float f3 = 0.0f;
            float f4 = 0.0f;
            ᛸᲈᛴᲁ r11 = null;
            ᛸᲈᛴᲁ r12 = null;
            int i7 = 0;
            boolean z4 = false;
            boolean z5 = false;
            while (i7 < i6) {
                float f5 = r18.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ(i7);
                ᛸᲈᛴᲁ r4 = r18.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(i7);
                float f6 = f2;
                if (r4.ᛵᛷᛶ == 1) {
                    if (r11 == null) {
                        if (r4.ᲇᲈᛱᛵ <= 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        r11 = r4;
                        f3 = f5;
                    } else {
                        if (f3 > f5) {
                            if (r4.ᲇᲈᛱᛵ > 1) {
                                z4 = false;
                            }
                            r11 = r4;
                            f3 = f5;
                        } else if (z4 || r4.ᲇᲈᛱᛵ > 1) {
                        }
                        z4 = true;
                        r11 = r4;
                        f3 = f5;
                    }
                } else if (r11 == null && f5 < f6) {
                    if (r12 == null) {
                        if (r4.ᲇᲈᛱᛵ <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        r12 = r4;
                        f4 = f5;
                    } else {
                        if (f4 > f5) {
                            if (r4.ᲇᲈᛱᛵ > 1) {
                                z5 = false;
                            }
                            r12 = r4;
                            f4 = f5;
                        } else if (z5 || r4.ᲇᲈᛱᛵ > 1) {
                        }
                        z5 = true;
                        r12 = r4;
                        f4 = f5;
                    }
                }
                i7++;
                f2 = f6;
            }
            float f7 = f2;
            if (r11 == null) {
                r11 = r12;
            }
            if (r11 == null) {
                z2 = true;
            } else {
                r18.ᛲᛲᛸᲈ(r11);
                z2 = false;
            }
            if (r18.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ() == 0) {
                r18.ᲇᛸᛵᛶ = true;
            }
            if (z2) {
                if (this.ᲀᛵᛵᲁ + 1 >= this.ᛴᛱᛲᛵ) {
                    ᛲᛴᲁᛷ();
                }
                ᛸᲈᛴᲁ r5 = ᛶᛴᛵᲁ(3);
                int i8 = this.ᲇᛲᛲᛳ + 1;
                this.ᲇᛲᛲᛳ = i8;
                this.ᲀᛵᛵᲁ++;
                r5.ᛲᛲᛸᲈ = i8;
                ᛸᲀᲈᛷ r6 = this.ᛶᛲᲁᲀ;
                ((ᛸᲈᛴᲁ[]) r6.ᛸᛳᛱᛷ)[i8] = r5;
                r18.ᛶᛴᛵᲁ = r5;
                int i9 = this.ᛷᲈᛸᲀ;
                ᲁᲈᲁᛶ(r18);
                if (this.ᛷᲈᛸᲀ == i9 + 1) {
                    ᛷᲇᛷᲇ r7 = this.ᲇᲈᛱᛵ;
                    r7.ᛶᛴᛵᲁ = null;
                    r7.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ();
                    for (int i10 = 0; i10 < r18.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ(); i10++) {
                        r7.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(r18.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ(i10), r18.ᛸᛲᛵᲁ.ᛴᛱᛲᛵ(i10), true);
                    }
                    ᛸᛳᛶᲁ(this.ᲇᲈᛱᛵ);
                    if (r5.ᲁᲈᲁᛶ == -1) {
                        if (r18.ᛶᛴᛵᲁ == r5 && (r2 = r18.ᛴᛱᛲᛵ(null, r5)) != null) {
                            r18.ᛲᛲᛸᲈ(r2);
                        }
                        if (!r18.ᲇᛸᛵᛶ) {
                            r18.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(this, r18);
                        }
                        ((ᛴᛸᛴᛸ) r6.ᲁᲈᲁᛶ).ᲈᛵᲇᛶ(r18);
                        this.ᛷᲈᛸᲀ--;
                    }
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            ᛸᲈᛴᲁ r8 = r18.ᛶᛴᛵᲁ;
            if (r8 == null) {
                return;
            }
            if (r8.ᛵᛷᛶ != 1 && r18.ᲈᛵᲇᛶ < f7) {
                return;
            }
        }
        if (z) {
            return;
        }
        ᲁᲈᲁᛶ(r18);
    }

    public final void ᲇᛸᛵᛶ(ᛸᲈᛴᲁ r6, ᛸᲈᛴᲁ r7, int i, int i2) {
        if (i2 == 8 && r7.ᛷᲈᛸᲀ && r6.ᲁᲈᲁᛶ == -1) {
            r6.ᛸᛲᛵᲁ(this, r7.ᲀᛵᛵᲁ + i);
            return;
        }
        ᛷᲇᛷᲇ r1 = ᲁᲈᛳᛸ();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            r1.ᲈᛵᲇᛶ = i;
        }
        ᲀᛴᛴᛲ r8 = r1.ᛸᛲᛵᲁ;
        if (z) {
            r8.ᛲᛲᛸᲈ(r6, 1.0f);
            r1.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r7, -1.0f);
        } else {
            r8.ᛲᛲᛸᲈ(r6, -1.0f);
            r1.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r7, 1.0f);
        }
        if (i2 != 8) {
            r1.ᛶᛴᛵᲁ(this, i2);
        }
        ᲇᛲᛲᛳ(r1);
    }

    public final void ᲇᲈᛱᛵ() {
        ᛴᛳᛶᛲ r0 = this.ᛸᛲᛵᲁ;
        if (r0.ᲇᛸᛵᛶ()) {
            ᛸᛳᛱᛷ();
            return;
        }
        if (!this.ᲁᲈᲁᛶ) {
            ᛵᛷᛶ(r0);
            return;
        }
        for (int i = 0; i < this.ᛷᲈᛸᲀ; i++) {
            if (!this.ᛲᛲᛸᲈ[i].ᲇᛸᛵᛶ) {
                ᛵᛷᛶ(r0);
                return;
            }
        }
        ᛸᛳᛱᛷ();
    }

    public final void ᲈᛵᲇᛶ(ᛸᲈᛴᲁ r7, ᛸᲈᛴᲁ r8, int i, float f, ᛸᲈᛴᲁ r11, ᛸᲈᛴᲁ r12, int i2, int i3) {
        ᛷᲇᛷᲇ r0 = ᲁᲈᛳᛸ();
        if (r8 == r11) {
            r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r7, 1.0f);
            r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r12, 1.0f);
            r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r8, -2.0f);
        } else {
            ᲀᛴᛴᛲ r3 = r0.ᛸᛲᛵᲁ;
            if (f == 0.5f) {
                r3.ᛲᛲᛸᲈ(r7, 1.0f);
                r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r8, -1.0f);
                r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r11, -1.0f);
                r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r12, 1.0f);
                if (i > 0 || i2 > 0) {
                    r0.ᲈᛵᲇᛶ = (-i) + i2;
                }
            } else if (f <= 0.0f) {
                r3.ᛲᛲᛸᲈ(r7, -1.0f);
                r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r8, 1.0f);
                r0.ᲈᛵᲇᛶ = i;
            } else if (f >= 1.0f) {
                r3.ᛲᛲᛸᲈ(r12, -1.0f);
                r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r11, 1.0f);
                r0.ᲈᛵᲇᛶ = -i2;
            } else {
                float f2 = 1.0f - f;
                r3.ᛲᛲᛸᲈ(r7, f2 * 1.0f);
                r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r8, f2 * (-1.0f));
                r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r11, (-1.0f) * f);
                r0.ᛸᛲᛵᲁ.ᛲᛲᛸᲈ(r12, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    r0.ᲈᛵᲇᛶ = (i2 * f) + ((-i) * f2);
                }
            }
        }
        if (i3 != 8) {
            r0.ᛶᛴᛵᲁ(this, i3);
        }
        ᲇᛲᛲᛳ(r0);
    }

    public final void ᲈᛶᛱᛳ() {
        ᛸᲀᲈᛷ r2;
        int i = 0;
        while (true) {
            r2 = this.ᛶᛲᲁᲀ;
            ᛸᲈᛴᲁ[] r3 = (ᛸᲈᛴᲁ[]) r2.ᛸᛳᛱᛷ;
            if (i >= r3.length) {
                break;
            }
            ᛸᲈᛴᲁ r4 = r3[i];
            if (r4 != null) {
                r4.ᲇᛲᛲᛳ();
            }
            i++;
        }
        ᛴᛸᛴᛸ r1 = (ᛴᛸᛴᛸ) r2.ᛲᛲᛸᲈ;
        ᛸᲈᛴᲁ[] r5 = this.ᲁᛱᲇᛳ;
        int length = this.ᛲᛴᲁᛷ;
        r1.getClass();
        if (length > r5.length) {
            length = r5.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            ᛸᲈᛴᲁ r6 = r5[i2];
            int i3 = r1.ᲈᛵᲇᛶ;
            Object[] objArr = r1.ᛶᛴᛵᲁ;
            if (i3 < objArr.length) {
                objArr[i3] = r6;
                r1.ᲈᛵᲇᛶ = i3 + 1;
            }
        }
        this.ᛲᛴᲁᛷ = 0;
        Arrays.fill((ᛸᲈᛴᲁ[]) r2.ᛸᛳᛱᛷ, (Object) null);
        this.ᲇᛲᛲᛳ = 0;
        ᛴᛳᛶᛲ r7 = this.ᛸᛲᛵᲁ;
        r7.ᲁᲈᲁᛶ = 0;
        r7.ᲈᛵᲇᛶ = 0.0f;
        this.ᲀᛵᛵᲁ = 1;
        for (int i4 = 0; i4 < this.ᛷᲈᛸᲀ; i4++) {
            ᛷᲇᛷᲇ r8 = this.ᛲᛲᛸᲈ[i4];
        }
        ᲁᛵᲀᛵ();
        this.ᛷᲈᛸᲀ = 0;
        this.ᲇᲈᛱᛵ = new ᛷᲇᛷᲇ(r2);
    }
}

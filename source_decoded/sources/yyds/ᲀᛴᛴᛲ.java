package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛴᛴᛲ {
    public final ᛸᲀᲈᛷ ᲇᛲᛲᛳ;
    public final ᛷᲇᛷᲇ ᲈᛵᲇᛶ;
    public int ᛶᛴᛵᲁ = 0;
    public int ᛸᛲᛵᲁ = 8;
    public int[] ᲇᛸᛵᛶ = new int[8];
    public int[] ᛴᛱᛲᛵ = new int[8];
    public float[] ᛲᛲᛸᲈ = new float[8];
    public int ᲁᲈᲁᛶ = -1;
    public int ᛸᛳᛱᛷ = -1;
    public boolean ᲀᛵᛵᲁ = false;

    public ᲀᛴᛴᛲ(ᛷᲇᛷᲇ r4, ᛸᲀᲈᛷ r5) {
        this.ᲈᛵᲇᛶ = r4;
        this.ᲇᛲᛲᛳ = r5;
    }

    public final String toString() {
        int i = this.ᲁᲈᲁᛶ;
        String string = "";
        for (int i2 = 0; i != -1 && i2 < this.ᛶᛴᛵᲁ; i2++) {
            StringBuilder sb = new StringBuilder(string.concat(" -> ") + this.ᛲᛲᛸᲈ[i] + " : ");
            sb.append(((ᛸᲈᛴᲁ[]) this.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ)[this.ᲇᛸᛵᛶ[i]]);
            string = sb.toString();
            i = this.ᛴᛱᛲᛵ[i];
        }
        return string;
    }

    public final void ᛲᛲᛸᲈ(ᛸᲈᛴᲁ r10, float f) {
        int[] iArr;
        if (f == 0.0f) {
            ᲁᲈᲁᛶ(r10, true);
            return;
        }
        int i = this.ᲁᲈᲁᛶ;
        ᛷᲇᛷᲇ r2 = this.ᲈᛵᲇᛶ;
        if (i == -1) {
            this.ᲁᲈᲁᛶ = 0;
            this.ᛲᛲᛸᲈ[0] = f;
            this.ᲇᛸᛵᛶ[0] = r10.ᛲᛲᛸᲈ;
            this.ᛴᛱᛲᛵ[0] = -1;
            r10.ᲇᲈᛱᛵ++;
            r10.ᛶᛴᛵᲁ(r2);
            this.ᛶᛴᛵᲁ++;
            if (this.ᲀᛵᛵᲁ) {
                return;
            }
            int i2 = this.ᛸᛳᛱᛷ + 1;
            this.ᛸᛳᛱᛷ = i2;
            int[] iArr2 = this.ᲇᛸᛵᛶ;
            if (i2 >= iArr2.length) {
                this.ᲀᛵᛵᲁ = true;
                this.ᛸᛳᛱᛷ = iArr2.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.ᛶᛴᛵᲁ; i4++) {
            int i5 = this.ᲇᛸᛵᛶ[i];
            int i6 = r10.ᛲᛲᛸᲈ;
            if (i5 == i6) {
                this.ᛲᛲᛸᲈ[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.ᛴᛱᛲᛵ[i];
        }
        int length = this.ᛸᛳᛱᛷ;
        int i7 = length + 1;
        if (this.ᲀᛵᛵᲁ) {
            int[] iArr3 = this.ᲇᛸᛵᛶ;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i7;
        }
        int[] iArr4 = this.ᲇᛸᛵᛶ;
        if (length < iArr4.length || this.ᛶᛴᛵᲁ >= iArr4.length) {
            iArr = iArr4;
            break;
        }
        int i8 = 0;
        while (true) {
            iArr = this.ᲇᛸᛵᛶ;
            if (i8 >= iArr.length) {
                iArr4 = iArr;
                iArr = iArr4;
                break;
            } else {
                if (iArr[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        if (length >= iArr.length) {
            length = iArr.length;
            int i9 = this.ᛸᛲᛵᲁ << 1;
            this.ᛸᛲᛵᲁ = i9;
            this.ᲀᛵᛵᲁ = false;
            this.ᛸᛳᛱᛷ = length - 1;
            this.ᛲᛲᛸᲈ = Arrays.copyOf(this.ᛲᛲᛸᲈ, i9);
            this.ᲇᛸᛵᛶ = Arrays.copyOf(this.ᲇᛸᛵᛶ, this.ᛸᛲᛵᲁ);
            this.ᛴᛱᛲᛵ = Arrays.copyOf(this.ᛴᛱᛲᛵ, this.ᛸᛲᛵᲁ);
        }
        this.ᲇᛸᛵᛶ[length] = r10.ᛲᛲᛸᲈ;
        this.ᛲᛲᛸᲈ[length] = f;
        int[] iArr5 = this.ᛴᛱᛲᛵ;
        if (i3 != -1) {
            iArr5[length] = iArr5[i3];
            iArr5[i3] = length;
        } else {
            iArr5[length] = this.ᲁᲈᲁᛶ;
            this.ᲁᲈᲁᛶ = length;
        }
        r10.ᲇᲈᛱᛵ++;
        r10.ᛶᛴᛵᲁ(r2);
        int i10 = this.ᛶᛴᛵᲁ + 1;
        this.ᛶᛴᛵᲁ = i10;
        if (!this.ᲀᛵᛵᲁ) {
            this.ᛸᛳᛱᛷ++;
        }
        int[] iArr6 = this.ᲇᛸᛵᛶ;
        if (i10 >= iArr6.length) {
            this.ᲀᛵᛵᲁ = true;
        }
        if (this.ᛸᛳᛱᛷ >= iArr6.length) {
            this.ᲀᛵᛵᲁ = true;
            this.ᛸᛳᛱᛷ = iArr6.length - 1;
        }
    }

    public final float ᛴᛱᛲᛵ(int i) {
        int i2 = this.ᲁᲈᲁᛶ;
        for (int i3 = 0; i2 != -1 && i3 < this.ᛶᛴᛵᲁ; i3++) {
            if (i3 == i) {
                return this.ᛲᛲᛸᲈ[i2];
            }
            i2 = this.ᛴᛱᛲᛵ[i2];
        }
        return 0.0f;
    }

    public final void ᛶᛴᛵᲁ(ᛸᲈᛴᲁ r12, float f, boolean z) {
        int[] iArr;
        if (f <= -0.001f || f >= 0.001f) {
            int i = this.ᲁᲈᲁᛶ;
            ᛷᲇᛷᲇ r3 = this.ᲈᛵᲇᛶ;
            if (i == -1) {
                this.ᲁᲈᲁᛶ = 0;
                this.ᛲᛲᛸᲈ[0] = f;
                this.ᲇᛸᛵᛶ[0] = r12.ᛲᛲᛸᲈ;
                this.ᛴᛱᛲᛵ[0] = -1;
                r12.ᲇᲈᛱᛵ++;
                r12.ᛶᛴᛵᲁ(r3);
                this.ᛶᛴᛵᲁ++;
                if (this.ᲀᛵᛵᲁ) {
                    return;
                }
                int i2 = this.ᛸᛳᛱᛷ + 1;
                this.ᛸᛳᛱᛷ = i2;
                int[] iArr2 = this.ᲇᛸᛵᛶ;
                if (i2 >= iArr2.length) {
                    this.ᲀᛵᛵᲁ = true;
                    this.ᛸᛳᛱᛷ = iArr2.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.ᛶᛴᛵᲁ; i4++) {
                int i5 = this.ᲇᛸᛵᛶ[i];
                int i6 = r12.ᛲᛲᛸᲈ;
                if (i5 == i6) {
                    float[] fArr = this.ᛲᛲᛸᲈ;
                    float f2 = fArr[i] + f;
                    if (f2 > -0.001f && f2 < 0.001f) {
                        f2 = 0.0f;
                    }
                    fArr[i] = f2;
                    if (f2 == 0.0f) {
                        int i7 = this.ᲁᲈᲁᛶ;
                        int[] iArr3 = this.ᛴᛱᛲᛵ;
                        if (i == i7) {
                            this.ᲁᲈᲁᛶ = iArr3[i];
                        } else {
                            iArr3[i3] = iArr3[i];
                        }
                        if (z) {
                            r12.ᲈᛵᲇᛶ(r3);
                        }
                        if (this.ᲀᛵᛵᲁ) {
                            this.ᛸᛳᛱᛷ = i;
                        }
                        r12.ᲇᲈᛱᛵ--;
                        this.ᛶᛴᛵᲁ--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = this.ᛴᛱᛲᛵ[i];
            }
            int length = this.ᛸᛳᛱᛷ;
            int i8 = length + 1;
            if (this.ᲀᛵᛵᲁ) {
                int[] iArr4 = this.ᲇᛸᛵᛶ;
                if (iArr4[length] != -1) {
                    length = iArr4.length;
                }
            } else {
                length = i8;
            }
            int[] iArr5 = this.ᲇᛸᛵᛶ;
            if (length < iArr5.length || this.ᛶᛴᛵᲁ >= iArr5.length) {
                iArr = iArr5;
                break;
            }
            int i9 = 0;
            while (true) {
                iArr = this.ᲇᛸᛵᛶ;
                if (i9 >= iArr.length) {
                    iArr5 = iArr;
                    iArr = iArr5;
                    break;
                } else {
                    if (iArr[i9] == -1) {
                        length = i9;
                        break;
                    }
                    i9++;
                }
            }
            if (length >= iArr.length) {
                length = iArr.length;
                int i10 = this.ᛸᛲᛵᲁ << 1;
                this.ᛸᛲᛵᲁ = i10;
                this.ᲀᛵᛵᲁ = false;
                this.ᛸᛳᛱᛷ = length - 1;
                this.ᛲᛲᛸᲈ = Arrays.copyOf(this.ᛲᛲᛸᲈ, i10);
                this.ᲇᛸᛵᛶ = Arrays.copyOf(this.ᲇᛸᛵᛶ, this.ᛸᛲᛵᲁ);
                this.ᛴᛱᛲᛵ = Arrays.copyOf(this.ᛴᛱᛲᛵ, this.ᛸᛲᛵᲁ);
            }
            this.ᲇᛸᛵᛶ[length] = r12.ᛲᛲᛸᲈ;
            this.ᛲᛲᛸᲈ[length] = f;
            int[] iArr6 = this.ᛴᛱᛲᛵ;
            if (i3 != -1) {
                iArr6[length] = iArr6[i3];
                iArr6[i3] = length;
            } else {
                iArr6[length] = this.ᲁᲈᲁᛶ;
                this.ᲁᲈᲁᛶ = length;
            }
            r12.ᲇᲈᛱᛵ++;
            r12.ᛶᛴᛵᲁ(r3);
            this.ᛶᛴᛵᲁ++;
            if (!this.ᲀᛵᛵᲁ) {
                this.ᛸᛳᛱᛷ++;
            }
            int i11 = this.ᛸᛳᛱᛷ;
            int[] iArr7 = this.ᲇᛸᛵᛶ;
            if (i11 >= iArr7.length) {
                this.ᲀᛵᛵᲁ = true;
                this.ᛸᛳᛱᛷ = iArr7.length - 1;
            }
        }
    }

    public final int ᛸᛲᛵᲁ() {
        return this.ᛶᛴᛵᲁ;
    }

    public final float ᲁᲈᲁᛶ(ᛸᲈᛴᲁ r8, boolean z) {
        int i = this.ᲁᲈᲁᛶ;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.ᛶᛴᛵᲁ) {
            if (this.ᲇᛸᛵᛶ[i] == r8.ᛲᛲᛸᲈ) {
                int i4 = this.ᲁᲈᲁᛶ;
                int[] iArr = this.ᛴᛱᛲᛵ;
                if (i == i4) {
                    this.ᲁᲈᲁᛶ = iArr[i];
                } else {
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    r8.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ);
                }
                r8.ᲇᲈᛱᛵ--;
                this.ᛶᛴᛵᲁ--;
                this.ᲇᛸᛵᛶ[i] = -1;
                if (this.ᲀᛵᛵᲁ) {
                    this.ᛸᛳᛱᛷ = i;
                }
                return this.ᛲᛲᛸᲈ[i];
            }
            i2++;
            i3 = i;
            i = this.ᛴᛱᛲᛵ[i];
        }
        return 0.0f;
    }

    public final float ᲇᛲᛲᛳ(ᛸᲈᛴᲁ r5) {
        int i = this.ᲁᲈᲁᛶ;
        for (int i2 = 0; i != -1 && i2 < this.ᛶᛴᛵᲁ; i2++) {
            if (this.ᲇᛸᛵᛶ[i] == r5.ᛲᛲᛸᲈ) {
                return this.ᛲᛲᛸᲈ[i];
            }
            i = this.ᛴᛱᛲᛵ[i];
        }
        return 0.0f;
    }

    public final ᛸᲈᛴᲁ ᲇᛸᛵᛶ(int i) {
        int i2 = this.ᲁᲈᲁᛶ;
        for (int i3 = 0; i2 != -1 && i3 < this.ᛶᛴᛵᲁ; i3++) {
            if (i3 == i) {
                return ((ᛸᲈᛴᲁ[]) this.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ)[this.ᲇᛸᛵᛶ[i2]];
            }
            i2 = this.ᛴᛱᛲᛵ[i2];
        }
        return null;
    }

    public final void ᲈᛵᲇᛶ() {
        int i = this.ᲁᲈᲁᛶ;
        for (int i2 = 0; i != -1 && i2 < this.ᛶᛴᛵᲁ; i2++) {
            ᛸᲈᛴᲁ r3 = ((ᛸᲈᛴᲁ[]) this.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ)[this.ᲇᛸᛵᛶ[i]];
            if (r3 != null) {
                r3.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ);
            }
            i = this.ᛴᛱᛲᛵ[i];
        }
        this.ᲁᲈᲁᛶ = -1;
        this.ᛸᛳᛱᛷ = -1;
        this.ᲀᛵᛵᲁ = false;
        this.ᛶᛴᛵᲁ = 0;
    }
}

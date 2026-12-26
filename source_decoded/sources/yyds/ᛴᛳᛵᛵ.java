package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛳᛵᛵ implements Cloneable {
    public /* synthetic */ long[] ᛲᛲᛸᲈ;
    public /* synthetic */ boolean ᛴᛱᛲᛵ;
    public /* synthetic */ int ᛸᛳᛱᛷ;
    public /* synthetic */ Object[] ᲁᲈᲁᛶ;

    public ᛴᛳᛵᛵ(int i) {
        if (i == 0) {
            this.ᛲᛲᛸᲈ = ᛵᛳᲁᲈ.ᛸᛲᛵᲁ;
            this.ᲁᲈᲁᛶ = ᛵᛳᲁᲈ.ᲇᛸᛵᛶ;
            return;
        }
        int i2 = i << 3;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 8;
        this.ᛲᛲᛸᲈ = new long[i5];
        this.ᲁᲈᲁᛶ = new Object[i5];
    }

    public final Object clone() {
        ᛴᛳᛵᛵ r0 = (ᛴᛳᛵᛵ) super.clone();
        r0.ᛲᛲᛸᲈ = (long[]) this.ᛲᛲᛸᲈ.clone();
        r0.ᲁᲈᲁᛶ = (Object[]) this.ᲁᲈᲁᛶ.clone();
        return r0;
    }

    public final String toString() {
        if (ᛴᛱᛲᛵ() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.ᛸᛳᛱᛷ * 28);
        sb.append('{');
        int i = this.ᛸᛳᛱᛷ;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(ᲇᛲᛲᛳ(i2));
            sb.append('=');
            Object obj = ᛲᛲᛸᲈ(i2);
            if (obj != sb) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final Object ᛲᛲᛸᲈ(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.ᛸᛳᛱᛷ)) {
            ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.ᛴᛱᛲᛵ) {
            long[] jArr = this.ᛲᛲᛸᲈ;
            Object[] objArr = this.ᲁᲈᲁᛶ;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != ᛸᲁᛴᛵ.ᲀᛵᛵᲁ) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.ᛴᛱᛲᛵ = false;
            this.ᛸᛳᛱᛷ = i3;
        }
        return this.ᲁᲈᲁᛶ[i];
    }

    public final int ᛴᛱᛲᛵ() {
        if (this.ᛴᛱᛲᛵ) {
            int i = this.ᛸᛳᛱᛷ;
            long[] jArr = this.ᛲᛲᛸᲈ;
            Object[] objArr = this.ᲁᲈᲁᛶ;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != ᛸᲁᛴᛵ.ᲀᛵᛵᲁ) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.ᛴᛱᛲᛵ = false;
            this.ᛸᛳᛱᛷ = i2;
        }
        return this.ᛸᛳᛱᛷ;
    }

    public final void ᛶᛴᛵᲁ() {
        int i = this.ᛸᛳᛱᛷ;
        Object[] objArr = this.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.ᛸᛳᛱᛷ = 0;
        this.ᛴᛱᛲᛵ = false;
    }

    public final void ᛸᛲᛵᲁ(long j, Object obj) {
        Object obj2 = ᛸᲁᛴᛵ.ᲀᛵᛵᲁ;
        int i = ᛵᛳᲁᲈ.ᲈᛵᲇᛶ(this.ᛲᛲᛸᲈ, this.ᛸᛳᛱᛷ, j);
        if (i >= 0) {
            this.ᲁᲈᲁᛶ[i] = obj;
            return;
        }
        int i2 = ~i;
        int i3 = this.ᛸᛳᛱᛷ;
        if (i2 < i3) {
            Object[] objArr = this.ᲁᲈᲁᛶ;
            if (objArr[i2] == obj2) {
                this.ᛲᛲᛸᲈ[i2] = j;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.ᛴᛱᛲᛵ) {
            long[] jArr = this.ᛲᛲᛸᲈ;
            if (i3 >= jArr.length) {
                Object[] objArr2 = this.ᲁᲈᲁᛶ;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    Object obj3 = objArr2[i5];
                    if (obj3 != obj2) {
                        if (i5 != i4) {
                            jArr[i4] = jArr[i5];
                            objArr2[i4] = obj3;
                            objArr2[i5] = null;
                        }
                        i4++;
                    }
                }
                this.ᛴᛱᛲᛵ = false;
                this.ᛸᛳᛱᛷ = i4;
                i2 = ~ᛵᛳᲁᲈ.ᲈᛵᲇᛶ(this.ᛲᛲᛸᲈ, i4, j);
            }
        }
        int i6 = this.ᛸᛳᛱᛷ;
        if (i6 >= this.ᛲᛲᛸᲈ.length) {
            int i7 = (i6 + 1) << 3;
            for (int i8 = 4; i8 < 32; i8++) {
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = i7 / 8;
            this.ᛲᛲᛸᲈ = Arrays.copyOf(this.ᛲᛲᛸᲈ, i10);
            this.ᲁᲈᲁᛶ = Arrays.copyOf(this.ᲁᲈᲁᛶ, i10);
        }
        int i11 = this.ᛸᛳᛱᛷ;
        if (i11 - i2 != 0) {
            long[] jArr2 = this.ᛲᛲᛸᲈ;
            int i12 = i2 + 1;
            ᲁᲇᲁᲈ.ᲁᛳᛵᲀ(jArr2, jArr2, i12, i2, i11);
            Object[] objArr3 = this.ᲁᲈᲁᛶ;
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i12, i2, this.ᛸᛳᛱᛷ, objArr3, objArr3);
        }
        this.ᛲᛲᛸᲈ[i2] = j;
        this.ᲁᲈᲁᛶ[i2] = obj;
        this.ᛸᛳᛱᛷ++;
    }

    public final long ᲇᛲᛲᛳ(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.ᛸᛳᛱᛷ)) {
            ᲀᛵᛴᛶ.ᲀᲈᛳᲁ("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        if (this.ᛴᛱᛲᛵ) {
            long[] jArr = this.ᛲᛲᛸᲈ;
            Object[] objArr = this.ᲁᲈᲁᛶ;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != ᛸᲁᛴᛵ.ᲀᛵᛵᲁ) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.ᛴᛱᛲᛵ = false;
            this.ᛸᛳᛱᛷ = i3;
        }
        return this.ᛲᛲᛸᲈ[i];
    }

    public final void ᲇᛸᛵᛶ(long j) {
        int i = ᛵᛳᲁᲈ.ᲈᛵᲇᛶ(this.ᛲᛲᛸᲈ, this.ᛸᛳᛱᛷ, j);
        if (i >= 0) {
            Object[] objArr = this.ᲁᲈᲁᛶ;
            Object obj = objArr[i];
            Object obj2 = ᛸᲁᛴᛵ.ᲀᛵᛵᲁ;
            if (obj != obj2) {
                objArr[i] = obj2;
                this.ᛴᛱᛲᛵ = true;
            }
        }
    }

    public final Object ᲈᛵᲇᛶ(long j) {
        Object obj;
        int i = ᛵᛳᲁᲈ.ᲈᛵᲇᛶ(this.ᛲᛲᛸᲈ, this.ᛸᛳᛱᛷ, j);
        if (i < 0 || (obj = this.ᲁᲈᲁᛶ[i]) == ᛸᲁᛴᛵ.ᲀᛵᛵᲁ) {
            return null;
        }
        return obj;
    }

    public /* synthetic */ ᛴᛳᛵᛵ(Object obj) {
        this(10);
    }
}

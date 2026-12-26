package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛸᛷᲈ implements Cloneable {
    public /* synthetic */ Object[] ᛲᛲᛸᲈ;
    public /* synthetic */ int[] ᛴᛱᛲᛵ;
    public /* synthetic */ int ᲁᲈᲁᛶ;

    public ᛶᛸᛷᲈ(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.ᛴᛱᛲᛵ = new int[i5];
        this.ᛲᛲᛸᲈ = new Object[i5];
    }

    public final String toString() {
        int i = this.ᲁᲈᲁᛶ;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.ᲁᲈᲁᛶ;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.ᛴᛱᛲᛵ[i3]);
            sb.append('=');
            Object obj = ᲇᛲᛲᛳ(i3);
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ᛶᛴᛵᲁ, reason: merged with bridge method [inline-methods] */
    public final ᛶᛸᛷᲈ clone() {
        ᛶᛸᛷᲈ r0 = (ᛶᛸᛷᲈ) super.clone();
        r0.ᛴᛱᛲᛵ = (int[]) this.ᛴᛱᛲᛵ.clone();
        r0.ᛲᛲᛸᲈ = (Object[]) this.ᛲᛲᛸᲈ.clone();
        return r0;
    }

    public final Object ᲇᛲᛲᛳ(int i) {
        Object[] objArr = this.ᛲᛲᛸᲈ;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final void ᲈᛵᲇᛶ(int i, Object obj) {
        int i2 = ᛵᛳᲁᲈ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ, i, this.ᛴᛱᛲᛵ);
        if (i2 >= 0) {
            this.ᛲᛲᛸᲈ[i2] = obj;
            return;
        }
        int i3 = ~i2;
        int i4 = this.ᲁᲈᲁᛶ;
        if (i3 < i4) {
            Object[] objArr = this.ᛲᛲᛸᲈ;
            if (objArr[i3] == ᛲᲈᛴᛵ.ᛸᛲᛵᲁ) {
                this.ᛴᛱᛲᛵ[i3] = i;
                objArr[i3] = obj;
                return;
            }
        }
        if (i4 >= this.ᛴᛱᛲᛵ.length) {
            int i5 = (i4 + 1) << 2;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            this.ᛴᛱᛲᛵ = Arrays.copyOf(this.ᛴᛱᛲᛵ, i8);
            this.ᛲᛲᛸᲈ = Arrays.copyOf(this.ᛲᛲᛸᲈ, i8);
        }
        int i9 = this.ᲁᲈᲁᛶ;
        if (i9 - i3 != 0) {
            int[] iArr = this.ᛴᛱᛲᛵ;
            int i10 = i3 + 1;
            ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(i10, i3, i9, iArr, iArr);
            Object[] objArr2 = this.ᛲᛲᛸᲈ;
            ᲁᲇᲁᲈ.ᛶᛲᲈᲈ(i10, i3, this.ᲁᲈᲁᛶ, objArr2, objArr2);
        }
        this.ᛴᛱᛲᛵ[i3] = i;
        this.ᛲᛲᛸᲈ[i3] = obj;
        this.ᲁᲈᲁᛶ++;
    }
}

package yyds;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛳᛶᛶ extends ᛱᛵᲀᛸ {
    public int ᛴᛱᛲᛵ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;
    public ᲈᲈᛵᛴ[] ᲇᛸᛵᛶ = new ᲈᲈᛵᛴ[16];
    public int[] ᛲᛲᛸᲈ = new int[16];
    public Object[] ᛸᛳᛱᛷ = new Object[16];

    public final boolean ᛵᛱᛲᛴ() {
        return this.ᛴᛱᛲᛵ == 0;
    }

    public final void ᛶᛲᲈᲈ(ᲈᲈᛵᛴ r8) {
        int i = this.ᛴᛱᛲᛵ;
        ᲈᲈᛵᛴ[] r1 = this.ᲇᛸᛵᛶ;
        if (i == r1.length) {
            ᲈᲈᛵᛴ[] r2 = new ᲈᲈᛵᛴ[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(r1, 0, r2, 0, i);
            this.ᲇᛸᛵᛶ = r2;
        }
        int i2 = this.ᲁᲈᲁᛶ;
        int i3 = r8.ᛶᛴᛵᲁ;
        int i4 = r8.ᲈᛵᲇᛶ;
        int i5 = i2 + i3;
        int[] iArr = this.ᛲᛲᛸᲈ;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = (length > 1024 ? 1024 : length) + length;
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArr2 = new int[i5];
            ᲁᲇᲁᲈ.ᛵᛱᛲᛴ(0, 0, length, iArr, iArr2);
            this.ᛲᛲᛸᲈ = iArr2;
        }
        int i7 = this.ᲀᛵᛵᲁ + i4;
        Object[] objArr = this.ᛸᛳᛱᛷ;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArr2 = new Object[i7];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.ᛸᛳᛱᛷ = objArr2;
        }
        ᲈᲈᛵᛴ[] r0 = this.ᲇᛸᛵᛶ;
        int i9 = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i9 + 1;
        r0[i9] = r8;
        this.ᲁᲈᲁᛶ += r8.ᛶᛴᛵᲁ;
        this.ᲀᛵᛵᲁ += i4;
    }

    public final void ᛷᲀᛴᛱ(ᛸᛴᛶᲀ r9, ᛱᛵᲇᛱ r10, ᲈᲁᛴᛳ r11, ᛱᛷᛵᛱ r12) {
        if (this.ᛴᛱᛲᛵ != 0) {
            ᲇᛱᲀᲇ r2 = new ᲇᛱᲀᲇ();
            r2.ᲈᛵᲇᛶ = this;
            ᛸᛳᛶᛶ r0 = (ᛸᛳᛶᛶ) r2.ᲈᛵᲇᛶ;
            while (true) {
                ᲈᲈᛵᛴ r1 = r0.ᲇᛸᛵᛶ[r2.ᛶᛴᛵᲁ];
                ᛷᛳᲁᛵ r7 = r1.ᲈᛵᲇᛶ(r2);
                ᛸᛴᛶᲀ r3 = r9;
                ᛱᛵᲇᛱ r4 = r10;
                ᲈᲁᛴᛳ r5 = r11;
                ᛱᛷᛵᛱ r6 = r12;
                try {
                    r1.ᛶᛴᛵᲁ(r2, r3, r4, r5, r6);
                    int i = r2.ᛶᛴᛵᲁ;
                    int i2 = r0.ᛴᛱᛲᛵ;
                    if (i >= i2) {
                        break;
                    }
                    ᲈᲈᛵᛴ r13 = r0.ᲇᛸᛵᛶ[i];
                    r2.ᲇᛲᛲᛳ += r13.ᛶᛴᛵᲁ;
                    r2.ᛸᛲᛵᲁ += r13.ᲈᛵᲇᛶ;
                    int i3 = i + 1;
                    r2.ᛶᛴᛵᲁ = i3;
                    if (i3 >= i2) {
                        break;
                    }
                    r9 = r3;
                    r10 = r4;
                    r11 = r5;
                    r12 = r6;
                } catch (Throwable th) {
                    if (r6 == null) {
                        throw th;
                    }
                    ᛳᛱᛶᛸ.ᛸᛴᲈᛳ(th, new ᛱᛴᛴᛵ(r7, r4, r6, (byte) 9));
                    throw th;
                }
            }
        }
        ᲁᛱᲀᲈ();
    }

    public final void ᲁᛱᲀᲈ() {
        this.ᛴᛱᛲᛵ = 0;
        this.ᲁᲈᲁᛶ = 0;
        Arrays.fill(this.ᛸᛳᛱᛷ, 0, this.ᲀᛵᛵᲁ, (Object) null);
        this.ᲀᛵᛵᲁ = 0;
    }
}

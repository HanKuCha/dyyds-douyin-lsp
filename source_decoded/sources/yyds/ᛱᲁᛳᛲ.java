package yyds;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛳᛲ {
    public int ᛲᛲᛸᲈ;
    public final ᲀᛷᛴᛴ ᛶᛴᛵᲁ;
    public int ᲁᲈᲁᛶ;
    public boolean ᲇᛲᛲᛳ;
    public int ᲈᛵᲇᛶ = Integer.MAX_VALUE;
    public int ᛸᛲᛵᲁ = 4096;
    public ᲇᛷᲇᛸ[] ᲇᛸᛵᛶ = new ᲇᛷᲇᛸ[8];
    public int ᛴᛱᛲᛵ = 7;

    public ᛱᲁᛳᛲ(ᲀᛷᛴᛴ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final void ᛶᛴᛵᲁ(int i) {
        int i2;
        if (i > 0) {
            int length = this.ᲇᛸᛵᛶ.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.ᛴᛱᛲᛵ;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = this.ᲇᛸᛵᛶ[length].ᲇᛲᛲᛳ;
                i -= i4;
                this.ᲁᲈᲁᛶ -= i4;
                this.ᛲᛲᛸᲈ--;
                i3++;
                length--;
            }
            ᲇᛷᲇᛸ[] r5 = this.ᲇᛸᛵᛶ;
            int i5 = i2 + 1;
            System.arraycopy(r5, i5, r5, i5 + i3, this.ᛲᛲᛸᲈ);
            ᲇᛷᲇᛸ[] r6 = this.ᲇᛸᛵᛶ;
            int i6 = this.ᛴᛱᛲᛵ + 1;
            Arrays.fill(r6, i6, i6 + i3, (Object) null);
            this.ᛴᛱᛲᛵ += i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void ᛸᛲᛵᲁ(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.ᲇᛲᛲᛳ) {
            int i = this.ᲈᛵᲇᛶ;
            if (i < this.ᛸᛲᛵᲁ) {
                ᲇᛸᛵᛶ(i, 31, 32);
            }
            this.ᲇᛲᛲᛳ = false;
            this.ᲈᛵᲇᛶ = Integer.MAX_VALUE;
            ᲇᛸᛵᛶ(this.ᛸᛲᛵᲁ, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ᲇᛷᲇᛸ r3 = (ᲇᛷᲇᛸ) arrayList.get(i2);
            ᲈᲇᛱᲈ r4 = r3.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ();
            ᲈᲇᛱᲈ r5 = r3.ᲈᛵᲇᛶ;
            Integer num = (Integer) ᛲᛵᲁᲇ.ᲈᛵᲇᛶ.get(r4);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    ᲇᛷᲇᛸ[] r9 = ᛲᛵᲁᲇ.ᛶᛴᛵᲁ;
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9[iIntValue].ᲈᛵᲇᛶ, r5)) {
                        length = length2;
                    } else if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9[length2].ᲈᛵᲇᛶ, r5)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.ᲇᛸᛵᛶ.length;
                for (int i3 = this.ᛴᛱᛲᛵ + 1; i3 < length3; i3++) {
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ[i3].ᛶᛴᛵᲁ, r4)) {
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ[i3].ᲈᛵᲇᛶ, r5)) {
                            length2 = ᛲᛵᲁᲇ.ᛶᛴᛵᲁ.length + (i3 - this.ᛴᛱᛲᛵ);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.ᛴᛱᛲᛵ) + ᛲᛵᲁᲇ.ᛶᛴᛵᲁ.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                ᲇᛸᛵᛶ(length2, 127, 128);
            } else if (length == -1) {
                this.ᛶᛴᛵᲁ.ᲀᲈᛳᲁ(64);
                ᲇᛲᛲᛳ(r4);
                ᲇᛲᛲᛳ(r5);
                ᲈᛵᲇᛶ(r3);
            } else {
                ᲈᲇᛱᲈ r7 = ᲇᛷᲇᛸ.ᛸᛲᛵᲁ;
                r4.getClass();
                if (!r4.ᛲᛲᛸᲈ(r7, r7.ᲈᛵᲇᛶ()) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(ᲇᛷᲇᛸ.ᛸᛳᛱᛷ, r4)) {
                    ᲇᛸᛵᛶ(length, 63, 64);
                    ᲇᛲᛲᛳ(r5);
                    ᲈᛵᲇᛶ(r3);
                } else {
                    ᲇᛸᛵᛶ(length, 15, 0);
                    ᲇᛲᛲᛳ(r5);
                }
            }
        }
    }

    public final void ᲇᛲᛲᛳ(ᲈᲇᛱᲈ r12) throws EOFException {
        int[] iArr = ᛶᛳᛷᛱ.ᛶᛴᛵᲁ;
        int i = r12.ᲈᛵᲇᛶ();
        long j = 0;
        long j2 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            byte b = r12.ᲇᛸᛵᛶ(i2);
            byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
            j2 += (long) ᛶᛳᛷᛱ.ᲈᛵᲇᛶ[b & 255];
        }
        int i3 = (int) ((j2 + 7) >> 3);
        int i4 = r12.ᲈᛵᲇᛶ();
        ᲀᛷᛴᛴ r5 = this.ᛶᛴᛵᲁ;
        if (i3 >= i4) {
            ᲇᛸᛵᛶ(r12.ᲈᛵᲇᛶ(), 127, 0);
            r5.ᛱᛸᛷᛸ(r12);
            return;
        }
        ᲀᛷᛴᛴ r0 = new ᲀᛷᛴᛴ();
        int[] iArr2 = ᛶᛳᛷᛱ.ᛶᛴᛵᲁ;
        int i5 = r12.ᲈᛵᲇᛶ();
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            byte b2 = r12.ᲇᛸᛵᛶ(i7);
            byte[] bArr2 = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
            int i8 = b2 & 255;
            int i9 = ᛶᛳᛷᛱ.ᛶᛴᛵᲁ[i8];
            byte b3 = ᛶᛳᛷᛱ.ᲈᛵᲇᛶ[i8];
            j = (j << b3) | ((long) i9);
            i6 += b3;
            while (i6 >= 8) {
                i6 -= 8;
                r0.ᲀᲈᛳᲁ((int) (j >> i6));
            }
        }
        if (i6 > 0) {
            r0.ᲀᲈᛳᲁ((int) ((j << (8 - i6)) | (255 >>> i6)));
        }
        ᲈᲇᛱᲈ r13 = r0.ᲀᛵᛵᲁ(r0.ᛲᛲᛸᲈ);
        ᲇᛸᛵᛶ(r13.ᲈᛵᲇᛶ(), 127, 128);
        r5.ᛱᛸᛷᛸ(r13);
    }

    public final void ᲇᛸᛵᛶ(int i, int i2, int i3) {
        ᲀᛷᛴᛴ r0 = this.ᛶᛴᛵᲁ;
        if (i < i2) {
            r0.ᲀᲈᛳᲁ(i3 | i);
            return;
        }
        r0.ᲀᲈᛳᲁ(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            r0.ᲀᲈᛳᲁ((i4 & 127) | 128);
            i4 >>>= 7;
        }
        r0.ᲀᲈᛳᲁ(i4);
    }

    public final void ᲈᛵᲇᛶ(ᲇᛷᲇᛸ r7) {
        int i = r7.ᲇᛲᛲᛳ;
        int i2 = this.ᛸᛲᛵᲁ;
        if (i > i2) {
            ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(this.ᲇᛸᛵᛶ);
            this.ᛴᛱᛲᛵ = this.ᲇᛸᛵᛶ.length - 1;
            this.ᛲᛲᛸᲈ = 0;
            this.ᲁᲈᲁᛶ = 0;
            return;
        }
        ᛶᛴᛵᲁ((this.ᲁᲈᲁᛶ + i) - i2);
        int i3 = this.ᛲᛲᛸᲈ + 1;
        ᲇᛷᲇᛸ[] r3 = this.ᲇᛸᛵᛶ;
        if (i3 > r3.length) {
            ᲇᛷᲇᛸ[] r1 = new ᲇᛷᲇᛸ[r3.length << 1];
            System.arraycopy(r3, 0, r1, r3.length, r3.length);
            this.ᛴᛱᛲᛵ = this.ᲇᛸᛵᛶ.length - 1;
            this.ᲇᛸᛵᛶ = r1;
            r3 = r1;
        }
        int i4 = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i4 - 1;
        r3[i4] = r7;
        this.ᛲᛲᛸᲈ++;
        this.ᲁᲈᲁᛶ += i;
    }
}

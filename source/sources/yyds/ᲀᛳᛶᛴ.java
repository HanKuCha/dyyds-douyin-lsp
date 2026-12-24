package yyds;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛳᛶᛴ {
    public int ᛲᛲᛸᲈ;
    public final ᲁᛴᛸᛳ ᛸᛲᛵᲁ;
    public int ᲁᲈᲁᛶ;
    public long ᲇᛲᛲᛳ;
    public int ᛶᛴᛵᲁ = 4096;
    public final ArrayList ᲈᛵᲇᛶ = new ArrayList();
    public ᲇᛷᲇᛸ[] ᲇᛸᛵᛶ = new ᲇᛷᲇᛸ[8];
    public int ᛴᛱᛲᛵ = 7;

    public ᲀᛳᛶᛴ(ᛵᲈᲇᛸ r2) {
        this.ᛸᛲᛵᲁ = new ᲁᛴᛸᛳ(r2);
    }

    public final int ᛴᛱᛲᛵ(int i, int i2) throws IOException {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        long j = i2;
        int i4 = 0;
        int i5 = 0;
        while (i4 != 5) {
            byte b = this.ᛸᛲᛵᲁ.ᛸᛲᛵᲁ();
            byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
            i4++;
            long j2 = ((long) (b & 127)) << i5;
            if (j2 > 2147483647L - j) {
                ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("HPACK integer overflow");
                return 0;
            }
            j += j2;
            if ((b & 128) == 0) {
                return (int) j;
            }
            i5 += 7;
        }
        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("HPACK integer overflow");
        return 0;
    }

    public final void ᛶᛴᛵᲁ(ᲇᛷᲇᛸ r5) throws IOException {
        this.ᲈᛵᲇᛶ.add(r5);
        long j = this.ᲇᛲᛲᛳ + ((long) (r5.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ() + r5.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ()));
        this.ᲇᛲᛲᛳ = j;
        if (j <= 262144) {
            return;
        }
        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("header byte count limit of 262144 exceeded");
    }

    public final void ᛸᛲᛵᲁ(ᲇᛷᲇᛸ r7) throws IOException {
        ᛶᛴᛵᲁ(r7);
        int i = r7.ᲇᛲᛲᛳ;
        int i2 = this.ᛶᛴᛵᲁ;
        if (i > i2) {
            ᲁᲇᲁᲈ.ᛳᛱᲈᛳ(this.ᲇᛸᛵᛶ);
            this.ᛴᛱᛲᛵ = this.ᲇᛸᛵᛶ.length - 1;
            this.ᛲᛲᛸᲈ = 0;
            this.ᲁᲈᲁᛶ = 0;
            return;
        }
        ᲈᛵᲇᛶ((this.ᲁᲈᲁᛶ + i) - i2);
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

    public final ᲈᲇᛱᲈ ᲇᛲᛲᛳ(int i) throws IOException {
        if (i >= 0) {
            ᲇᛷᲇᛸ[] r0 = ᛲᛵᲁᲇ.ᛶᛴᛵᲁ;
            if (i <= r0.length - 1) {
                return r0[i].ᛶᛴᛵᲁ;
            }
        }
        int length = this.ᛴᛱᛲᛵ + 1 + (i - ᛲᛵᲁᲇ.ᛶᛴᛵᲁ.length);
        if (length >= 0) {
            ᲇᛷᲇᛸ[] r2 = this.ᲇᛸᛵᛶ;
            if (length < r2.length) {
                return r2[length].ᛶᛴᛵᲁ;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final ᲈᲇᛱᲈ ᲇᛸᛵᛶ() throws IOException {
        ᲁᛴᛸᛳ r0 = this.ᛸᛲᛵᲁ;
        byte b = r0.ᛸᛲᛵᲁ();
        byte[] bArr = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
        int i = b & 255;
        int i2 = 0;
        boolean z = (b & 128) == 128;
        long j = ᛴᛱᛲᛵ(i, 127);
        if (this.ᲇᛲᛲᛳ + j > 262144) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("header byte count limit of 262144 exceeded");
            return null;
        }
        if (!z) {
            return r0.ᲇᛸᛵᛶ(j);
        }
        ᲀᛷᛴᛴ r11 = new ᲀᛷᛴᛴ();
        ᲁᛷᛸᛸ r1 = ᛶᛳᛷᛱ.ᲇᛲᛲᛳ;
        ᲁᛷᛸᛸ r8 = r1;
        int i3 = 0;
        for (long j2 = 0; j2 < j; j2++) {
            byte b2 = r0.ᛸᛲᛵᲁ();
            byte[] bArr2 = ᛷᲇᛱᛳ.ᛶᛴᛵᲁ;
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                r8 = ((ᲁᛷᛸᛸ[]) r8.ᛸᛳᛱᛷ)[(i2 >>> (i3 - 8)) & 255];
                if (((ᲁᛷᛸᛸ[]) r8.ᛸᛳᛱᛷ) == null) {
                    r11.ᲀᲈᛳᲁ(r8.ᛲᛲᛸᲈ);
                    i3 -= r8.ᲁᲈᲁᛶ;
                    r8 = r1;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            ᲁᛷᛸᛸ r2 = ((ᲁᛷᛸᛸ[]) r8.ᛸᛳᛱᛷ)[(i2 << (8 - i3)) & 255];
            ᲁᛷᛸᛸ[] r3 = (ᲁᛷᛸᛸ[]) r2.ᛸᛳᛱᛷ;
            int i4 = r2.ᲁᲈᲁᛶ;
            if (r3 != null || i4 > i3) {
                break;
            }
            r11.ᲀᲈᛳᲁ(r2.ᛲᛲᛸᲈ);
            i3 -= i4;
            r8 = r1;
        }
        return r11.ᲀᛵᛵᲁ(r11.ᛲᛲᛸᲈ);
    }

    public final int ᲈᛵᲇᛶ(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.ᲇᛸᛵᛶ.length;
            while (true) {
                length--;
                i2 = this.ᛴᛱᛲᛵ;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = this.ᲇᛸᛵᛶ[length].ᲇᛲᛲᛳ;
                i -= i4;
                this.ᲁᲈᲁᛶ -= i4;
                this.ᛲᛲᛸᲈ--;
                i3++;
            }
            ᲇᛷᲇᛸ[] r5 = this.ᲇᛸᛵᛶ;
            int i5 = i2 + 1;
            System.arraycopy(r5, i5, r5, i5 + i3, this.ᛲᛲᛸᲈ);
            this.ᛴᛱᛲᛵ += i3;
        }
        return i3;
    }
}

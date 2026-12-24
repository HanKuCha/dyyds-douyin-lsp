package yyds;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛴᛳᛴ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public Object ᲇᛲᛲᛳ;
    public long ᲈᛵᲇᛶ;

    public ᛱᛴᛳᛴ(long j, List list) {
        this.ᛶᛴᛵᲁ = (byte) 3;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-426108545142784L);
        this.ᲈᛵᲇᛶ = j;
        this.ᲇᛲᛲᛳ = list;
    }

    public final String toString() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (((ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ) == null) {
                    return Long.toBinaryString(this.ᲈᛵᲇᛶ);
                }
                return ((ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ).toString() + "xx" + Long.toBinaryString(this.ᲈᛵᲇᛶ);
            default:
                return super.toString();
        }
    }

    public final boolean ᛲᛲᛸᲈ(int i) {
        if (i >= 64) {
            ᲇᛲᛲᛳ();
            return ((ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ).ᛲᛲᛸᲈ(i - 64);
        }
        long j = 1 << i;
        long j2 = this.ᲈᛵᲇᛶ;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.ᲈᛵᲇᛶ = j3;
        long j4 = j - 1;
        this.ᲈᛵᲇᛶ = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        ᛱᛴᛳᛴ r0 = (ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ;
        if (r0 != null) {
            if (r0.ᛸᛲᛵᲁ(0)) {
                ᛸᛳᛱᛷ(63);
            }
            ((ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ).ᛲᛲᛸᲈ(0);
        }
        return z;
    }

    public final ᛱᛳᛸᲈ ᛴᛱᛲᛵ() {
        ArrayList arrayList = new ArrayList(20);
        while (true) {
            String str = ((ᲁᛴᛸᛳ) this.ᲇᛲᛲᛳ).ᛲᛴᲁᛷ(this.ᲈᛵᲇᛶ);
            this.ᲈᛵᲇᛶ -= (long) str.length();
            if (str.length() == 0) {
                return new ᛱᛳᛸᲈ((String[]) arrayList.toArray(new String[0]));
            }
            int i = ᛷᛶᲈᛳ.ᛷᲀᛸᛶ(str, ':', 1, 4);
            if (i != -1) {
                String strSubstring = str.substring(0, i);
                String strSubstring2 = str.substring(i + 1);
                arrayList.add(strSubstring);
                arrayList.add(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(strSubstring2).toString());
            } else if (str.charAt(0) == ':') {
                String strSubstring3 = str.substring(1);
                arrayList.add("");
                arrayList.add(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(strSubstring3).toString());
            } else {
                arrayList.add("");
                arrayList.add(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString());
            }
        }
    }

    public final void ᛶᛴᛵᲁ(int i) {
        if (i < 64) {
            this.ᲈᛵᲇᛶ &= ~(1 << i);
            return;
        }
        ᛱᛴᛳᛴ r4 = (ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ;
        if (r4 != null) {
            r4.ᛶᛴᛵᲁ(i - 64);
        }
    }

    public final boolean ᛸᛲᛵᲁ(int i) {
        if (i < 64) {
            return (this.ᲈᛵᲇᛶ & (1 << i)) != 0;
        }
        ᲇᛲᛲᛳ();
        return ((ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ).ᛸᛲᛵᲁ(i - 64);
    }

    public final void ᛸᛳᛱᛷ(int i) {
        if (i < 64) {
            this.ᲈᛵᲇᛶ |= 1 << i;
        } else {
            ᲇᛲᛲᛳ();
            ((ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ).ᛸᛳᛱᛷ(i - 64);
        }
    }

    public final void ᲁᲈᲁᛶ() {
        this.ᲈᛵᲇᛶ = 0L;
        ᛱᛴᛳᛴ r2 = (ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ;
        if (r2 != null) {
            r2.ᲁᲈᲁᛶ();
        }
    }

    public final void ᲇᛲᛲᛳ() {
        if (((ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ) == null) {
            this.ᲇᛲᛲᛳ = new ᛱᛴᛳᛴ();
        }
    }

    public final void ᲇᛸᛵᛶ(int i, boolean z) {
        if (i >= 64) {
            ᲇᛲᛲᛳ();
            ((ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ).ᲇᛸᛵᛶ(i - 64, z);
            return;
        }
        long j = this.ᲈᛵᲇᛶ;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.ᲈᛵᲇᛶ = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            ᛸᛳᛱᛷ(i);
        } else {
            ᛶᛴᛵᲁ(i);
        }
        if (z2 || ((ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ) != null) {
            ᲇᛲᛲᛳ();
            ((ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ).ᲇᛸᛵᛶ(0, z2);
        }
    }

    public final int ᲈᛵᲇᛶ(int i) {
        ᛱᛴᛳᛴ r0 = (ᛱᛴᛳᛴ) this.ᲇᛲᛲᛳ;
        if (r0 == null) {
            long j = this.ᲈᛵᲇᛶ;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.ᲈᛵᲇᛶ & ((1 << i) - 1));
        }
        return Long.bitCount(this.ᲈᛵᲇᛶ) + r0.ᲈᛵᲇᛶ(i - 64);
    }

    public ᛱᛴᛳᛴ(ᲁᛴᛸᛳ r3) {
        this.ᛶᛴᛵᲁ = (byte) 2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᲈᛵᲇᛶ = 262144L;
    }

    public ᛱᛴᛳᛴ(long j, String str) {
        this.ᛶᛴᛵᲁ = (byte) 1;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-654347402219520L);
        this.ᲈᛵᲇᛶ = j;
        this.ᲇᛲᛲᛳ = str;
    }

    public ᛱᛴᛳᛴ() {
        this.ᛶᛴᛵᲁ = (byte) 0;
        this.ᲈᛵᲇᛶ = 0L;
    }
}

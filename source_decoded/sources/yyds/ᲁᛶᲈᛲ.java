package yyds;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛶᲈᛲ extends ᛸᲈᛸᲀ {
    public final /* synthetic */ ᛶᲁᲀᲁ ᛲᛲᛸᲈ;
    public final ᛳᛷᲀᛴ ᛴᛱᛲᛵ;
    public final long ᛶᛴᛵᲁ;
    public HashSet ᛸᛲᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final ᛷᛲᛱᲇ ᲇᛸᛵᛶ;
    public final boolean ᲈᛵᲇᛶ;

    public ᲁᛶᲈᛲ(ᛶᲁᲀᲁ r1, long j, boolean z, boolean z2, ᛷᛲᛴᛵ r6) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = z;
        this.ᲇᛲᛲᛳ = z2;
        int i = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
        this.ᲇᛸᛵᛶ = new ᛷᛲᛱᲇ();
        this.ᛴᛱᛲᛵ = new ᛳᛷᲀᛴ(ᲁᲁᛶ.ᛸᛳᛱᛷ, ᛴᛶᛲᲀ.ᛵᛷᛶ);
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final ᲇᛷᛲᛴ ᛲᛲᛸᲈ() {
        return this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᛲᛴᲁᛷ(ᲇᛸᲇᛶ r1) {
        this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ.ᛲᛴᲁᛷ(r1);
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final long ᛴᛱᛲᛵ() {
        return this.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᛵᛷᛶ() {
        this.ᛲᛲᛸᲈ.ᛲᲀᛳᛶ++;
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᛶᛲᲁᲀ(Set set) {
        HashSet hashSet = this.ᛸᛲᛵᲁ;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.ᛸᛲᛵᲁ = hashSet;
        }
        hashSet.add(set);
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᛶᛴᛵᲁ(ᲇᛸᲇᛶ r1, ᛶᲀᲇᲁ r2) {
        this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(r1, r2);
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᛷᲈᛸᲀ(ᲇᛸᲇᛶ r2) {
        ᛶᲁᲀᲁ r1 = this.ᛲᛲᛸᲈ;
        ᛸᲈᛸᲀ r0 = r1.ᲈᛵᲇᛶ;
        r0.ᛷᲈᛸᲀ(r1.ᲁᲈᲁᛶ);
        r0.ᛷᲈᛸᲀ(r2);
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final boolean ᛸᛲᛵᲁ() {
        return this.ᲈᛵᲇᛶ;
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final ᲁᲇᛷᛱ ᛸᛳᛱᛷ() {
        return this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ.ᛸᛳᛱᛷ();
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᛸᛳᛶᲁ(ᛶᲁᲀᲁ r4) {
        HashSet hashSet = this.ᛸᛲᛵᲁ;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((Set) it.next()).remove(r4.ᲈᛴᛱᲇ());
            }
        }
        if (r4 != null) {
            this.ᲇᛸᛵᛶ.ᛷᲈᛸᲀ(r4);
        }
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final boolean ᲀᛵᛵᲁ() {
        return this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ.ᲀᛵᛵᲁ();
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᲁᛱᲇᛳ(ᛶᲁᲀᲁ r1) {
        this.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ(r1);
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᲁᛵᲀᛵ(ᲇᛸᲇᛶ r1) {
        this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ.ᲁᛵᲀᛵ(r1);
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final ᛴᛸᲀᛳ ᲁᲈᛳᛸ(ᲀᛳᲇᲁ r1) {
        return this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ.ᲁᲈᛳᛸ(r1);
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final ᲁᲁᛶ ᲁᲈᲁᛶ() {
        return (ᲁᲁᛶ) this.ᛴᛱᛲᛵ.getValue();
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final boolean ᲇᛲᛲᛳ() {
        return this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ();
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final boolean ᲇᛸᛵᛶ() {
        return this.ᲇᛲᛲᛳ;
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final ᛴᛴᲀᛳ ᲇᲈᛱᛵ(ᛸᲇᛷᛶ r1) {
        return this.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ.ᲇᲈᛱᛵ(r1);
    }

    @Override // yyds.ᛸᲈᛸᲀ
    public final void ᲈᛵᲇᛶ() {
        this.ᛲᛲᛸᲈ.ᛲᲀᛳᛶ--;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0063 A[LOOP:0: B:9:0x0017->B:22:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[EDGE_INSN: B:26:0x0066->B:23:0x0066 BREAK  A[LOOP:0: B:9:0x0017->B:22:0x0063], SYNTHETIC] */
    public final void ᲈᛶᛱᛳ() {
        ᛷᛲᛱᲇ r0 = this.ᲇᛸᛵᛶ;
        if (r0.ᲁᲈᲁᛶ()) {
            HashSet hashSet = this.ᛸᛲᛵᲁ;
            if (hashSet != null) {
                Object[] objArr = r0.ᲈᛵᲇᛶ;
                long[] jArr = r0.ᛶᛴᛵᲁ;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i != length) {
                                break;
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    ᛶᲁᲀᲁ r11 = (ᛶᲁᲀᲁ) objArr[(i << 3) + i3];
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        ((Set) it.next()).remove(r11.ᲈᛴᛱᲇ());
                                    }
                                }
                                j >>= 8;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i != length) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
            r0.ᲈᛵᲇᛶ();
        }
    }
}

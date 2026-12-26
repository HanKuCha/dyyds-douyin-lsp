package yyds;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛳᲁᲇ extends ᛷᛶᲈᛲ {
    public ᲁᛵᛲᛵ[] ᛱᛸᛷᲁ;
    public final ᛵᲇᛵᛷ ᛲᛱᛴᛸ;
    public int ᛲᛵᛱᛲ;
    public final ᛴᛴᛴᛸ ᛲᛶᲀᲀ;
    public int ᛲᲈᛳᲀ;
    public int ᛳᛷᲀᛵ;
    public WeakReference ᛴᛴᛷᛸ;
    public boolean ᛴᲀᛵᲈ;
    public boolean ᛵᛳᛲᛴ;
    public WeakReference ᛵᛸᲈᲀ;
    public int ᛵᲈᛲᛴ;
    public final HashSet ᛶᛴᛵᛷ;
    public ᛳᛶᛳᛶ ᛷᛵᲈᛱ;
    public WeakReference ᲇᛸᛶᲈ;
    public int ᲇᲀᛵᛴ;
    public int ᲈᛲᛵᛶ;
    public WeakReference ᲈᛳᲇᛸ;
    public ᲁᛵᛲᛵ[] ᲈᛷᛵᛱ;
    public final ᛷᛱᛸᲁ ᲈᛸᲇᛴ;
    public boolean ᲈᲇᛱᲀ;
    public ArrayList ᛸᛸᛶᲈ = new ArrayList();
    public final ᛸᲀᲈᛷ ᛲᛸᛱᛷ = new ᛸᲀᲈᛷ(this);

    public ᛱᛳᲁᲇ() {
        ᛴᛴᛴᛸ r0 = new ᛴᛴᛴᛸ();
        r0.ᛶᛴᛵᲁ = true;
        r0.ᲈᛵᲇᛶ = true;
        r0.ᲇᛸᛵᛶ = new ArrayList();
        r0.ᛲᛲᛸᲈ = null;
        r0.ᲁᲈᲁᛶ = new ᛵᲇᛵᛷ();
        r0.ᛴᛱᛲᛵ = new ArrayList();
        r0.ᲇᛲᛲᛳ = this;
        r0.ᛸᛲᛵᲁ = this;
        this.ᛲᛶᲀᲀ = r0;
        this.ᛷᛵᲈᛱ = null;
        this.ᲈᲇᛱᲀ = false;
        this.ᲈᛸᲇᛴ = new ᛷᛱᛸᲁ();
        this.ᛲᛵᛱᛲ = 0;
        this.ᛳᛷᲀᛵ = 0;
        this.ᲈᛷᛵᛱ = new ᲁᛵᛲᛵ[4];
        this.ᛱᛸᛷᲁ = new ᲁᛵᛲᛵ[4];
        this.ᛲᲈᛳᲀ = 257;
        this.ᛵᛳᛲᛴ = false;
        this.ᛴᲀᛵᲈ = false;
        this.ᲈᛳᲇᛸ = null;
        this.ᲇᛸᛶᲈ = null;
        this.ᛴᛴᛷᛸ = null;
        this.ᛵᛸᲈᲀ = null;
        this.ᛶᛴᛵᛷ = new HashSet();
        this.ᛲᛱᛴᛸ = new ᛵᲇᛵᛷ();
    }

    public static void ᛶᛱᛸᛲ(ᛷᛶᲈᛲ r9, ᛳᛶᛳᛶ r10, ᛵᲇᛵᛷ r11) {
        int i;
        int i2;
        if (r10 == null) {
            return;
        }
        int i3 = r9.ᲇᛴᲈᲈ;
        int[] iArr = r9.ᲈᛶᛱᛳ;
        if (i3 == 8 || (r9 instanceof ᛷᛲᛷᛸ) || (r9 instanceof ᲈᛴᛷᛵ)) {
            r11.ᲇᛸᛵᛶ = 0;
            r11.ᛴᛱᛲᛵ = 0;
            return;
        }
        int[] iArr2 = r9.ᛳᛶᲇᛵ;
        r11.ᛶᛴᛵᲁ = iArr2[0];
        r11.ᲈᛵᲇᛶ = iArr2[1];
        r11.ᲇᛲᛲᛳ = r9.ᛲᛴᲁᛷ();
        r11.ᛸᛲᛵᲁ = r9.ᛸᛳᛱᛷ();
        r11.ᛸᛳᛱᛷ = false;
        r11.ᲀᛵᛵᲁ = (byte) 0;
        boolean z = r11.ᛶᛴᛵᲁ == 3;
        boolean z2 = r11.ᲈᛵᲇᛶ == 3;
        boolean z3 = z && r9.ᛳᛱᲈᛳ > 0.0f;
        boolean z4 = z2 && r9.ᛳᛱᲈᛳ > 0.0f;
        if (z && r9.ᛸᛳᛶᲁ(0) && r9.ᛸᛳᛶᲁ == 0 && !z3) {
            r11.ᛶᛴᛵᲁ = 2;
            if (z2 && r9.ᲁᛵᲀᛵ == 0) {
                r11.ᛶᛴᛵᲁ = 1;
            }
            z = false;
        }
        if (z2 && r9.ᛸᛳᛶᲁ(1) && r9.ᲁᛵᲀᛵ == 0 && !z4) {
            r11.ᲈᛵᲇᛶ = 2;
            if (z && r9.ᛸᛳᛶᲁ == 0) {
                r11.ᲈᛵᲇᛶ = 1;
            }
            z2 = false;
        }
        if (r9.ᲇᲈᛷᲈ()) {
            r11.ᛶᛴᛵᲁ = 1;
            z = false;
        }
        if (r9.ᛳᲈᲁᛲ()) {
            r11.ᲈᛵᲇᛶ = 1;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                r11.ᛶᛴᛵᲁ = 1;
            } else if (!z2) {
                if (r11.ᲈᛵᲇᛶ == 1) {
                    i2 = r11.ᛸᛲᛵᲁ;
                } else {
                    r11.ᛶᛴᛵᲁ = 2;
                    r10.ᲈᛵᲇᛶ(r9, r11);
                    i2 = r11.ᛴᛱᛲᛵ;
                }
                r11.ᛶᛴᛵᲁ = 1;
                r11.ᲇᛲᛲᛳ = (int) (r9.ᛳᛱᲈᛳ * i2);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                r11.ᲈᛵᲇᛶ = 1;
            } else if (!z) {
                if (r11.ᛶᛴᛵᲁ == 1) {
                    i = r11.ᲇᛲᛲᛳ;
                } else {
                    r11.ᲈᛵᲇᛶ = 2;
                    r10.ᲈᛵᲇᛶ(r9, r11);
                    i = r11.ᲇᛸᛵᛶ;
                }
                r11.ᲈᛵᲇᛶ = 1;
                int i4 = r9.ᛷᲀᛸᛶ;
                float f = r9.ᛳᛱᲈᛳ;
                float f2 = i;
                if (i4 == -1) {
                    r11.ᛸᛲᛵᲁ = (int) (f2 / f);
                } else {
                    r11.ᛸᛲᛵᲁ = (int) (f * f2);
                }
            }
        }
        r10.ᲈᛵᲇᛶ(r9, r11);
        r9.ᛵᛱᛲᛴ(r11.ᲇᛸᛵᛶ);
        r9.ᛵᛸᛵᛴ(r11.ᛴᛱᛲᛵ);
        r9.ᲇᛵᲀᛷ = r11.ᲁᲈᲁᛶ;
        int i5 = r11.ᛲᛲᛸᲈ;
        r9.ᛲᲁᛷᛶ = i5;
        r9.ᲇᛵᲀᛷ = i5 > 0;
        r11.ᲀᛵᛵᲁ = (byte) 0;
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final void ᛲᲀᛳᛶ() {
        this.ᲈᛸᲇᛴ.ᲈᛶᛱᛳ();
        this.ᛵᲈᛲᛴ = 0;
        this.ᲈᛲᛵᛶ = 0;
        this.ᛸᛸᛶᲈ.clear();
        super.ᛲᲀᛳᛶ();
    }

    /* JADX WARN: Code duplicated, block: B:342:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:355:0x0627  */
    /* JADX WARN: Code duplicated, block: B:374:0x065d A[PHI: r31
  0x065d: PHI (r31v1 yyds.ᲀᲁᛷᲁ) = (r31v0 yyds.ᲀᲁᛷᲁ), (r31v10 yyds.ᲀᲁᛷᲁ), (r31v10 yyds.ᲀᲁᛷᲁ) binds: [B:373:0x065b, B:328:0x05c8, B:357:0x062a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:445:0x079d  */
    /* JADX WARN: Code duplicated, block: B:447:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:451:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:453:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:455:0x07dc A[LOOP:34: B:454:0x07da->B:455:0x07dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:464:0x07fc A[LOOP:33: B:463:0x07fa->B:464:0x07fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:467:0x082f  */
    /* JADX WARN: Code duplicated, block: B:469:0x0835  */
    /* JADX WARN: Code duplicated, block: B:476:0x085f  */
    /* JADX WARN: Code duplicated, block: B:477:0x086b  */
    /* JADX WARN: Code duplicated, block: B:480:0x087e  */
    /* JADX WARN: Code duplicated, block: B:481:0x0886  */
    /* JADX WARN: Code duplicated, block: B:483:0x088a  */
    /* JADX WARN: Code duplicated, block: B:488:0x0899  */
    /* JADX WARN: Code duplicated, block: B:495:0x08bb A[PHI: r0 r14
  0x08bb: PHI (r0v19 ??) = (r0v18 ??), (r0v23 ??), (r0v23 ??), (r0v23 ??) binds: [B:482:0x0888, B:490:0x08a5, B:491:0x08a7, B:493:0x08ad] A[DONT_GENERATE, DONT_INLINE]
  0x08bb: PHI (r14v8 boolean) = (r14v7 boolean), (r14v12 boolean), (r14v12 boolean), (r14v12 boolean) binds: [B:482:0x0888, B:490:0x08a5, B:491:0x08a7, B:493:0x08ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:497:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:600:0x08c1 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r33v0, types: [yyds.ᛱᛳᲁᲇ, yyds.ᛷᛶᲈᛲ] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v119, types: [int] */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v87, types: [int] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v66, types: [int] */
    /* JADX WARN: Type inference failed for: r6v79, types: [int] */
    public final void ᛳᲁᲇ() {
        ?? r21;
        ᲀᲁᛷᲁ r31;
        int i;
        boolean z;
        char c;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        int iMax;
        ?? r10;
        ?? r17;
        boolean z5;
        int iMax2;
        ?? r0;
        boolean z6;
        ?? r13;
        int i3;
        boolean z7;
        int i4;
        int iMax3;
        int iMax4;
        int iMax5;
        int iMax6;
        boolean z8;
        int size;
        int i5;
        ᛷᛶᲈᛲ r3;
        boolean z9;
        ᛶᛵᛵᛱ r11;
        ᛶᛵᛵᛱ r6;
        int i6;
        int i7;
        ArrayList arrayList;
        ᛶᛵᛵᛱ r4;
        ᛶᛵᛵᛱ r14;
        boolean z10;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i8;
        boolean z11;
        boolean[] zArr = ᛸᛴᛷᛷ.ᛴᛱᛲᛵ;
        this.ᲇᛳᛸᛱ = 0;
        this.ᛷᲇᛲᛷ = 0;
        this.ᛵᛳᛲᛴ = false;
        this.ᛴᲀᛵᲈ = false;
        int size2 = this.ᛸᛸᛶᲈ.size();
        int iMax7 = Math.max(0, ᛲᛴᲁᛷ());
        int iMax8 = Math.max(0, ᛸᛳᛱᛷ());
        int[] iArr = this.ᛳᛶᲇᛵ;
        int i9 = iArr[1];
        int i10 = iArr[0];
        int i11 = this.ᲇᲀᛵᛴ;
        ᲀᲁᛷᲁ r12 = this.ᲁᛱᲀᲈ;
        ᲀᲁᛷᲁ r15 = this.ᛵᛸᛵᛴ;
        if (i11 == 0 && ᛸᛴᛷᛷ.ᲀᛵᛵᲁ(this.ᛲᲈᛳᲀ, 1)) {
            ᛳᛶᛳᛶ r16 = this.ᛷᛵᲈᛱ;
            int i12 = iArr[0];
            int i13 = iArr[1];
            ᲁᛵᛵᛶ();
            ArrayList arrayList4 = this.ᛸᛸᛶᲈ;
            int size3 = arrayList4.size();
            for (int i14 = 0; i14 < size3; i14++) {
                ((ᛷᛶᲈᛲ) arrayList4.get(i14)).ᲁᛵᛵᛶ();
            }
            boolean z12 = this.ᲈᲇᛱᲀ;
            if (i12 == 1) {
                ᲀᲈᛳᲁ(0, ᛲᛴᲁᛷ());
            } else {
                r15.ᛸᛳᛱᛷ(0);
                this.ᲇᛳᛸᛱ = 0;
            }
            int i15 = 0;
            boolean z13 = false;
            boolean z14 = false;
            while (i15 < size3) {
                int i16 = i15;
                ᛷᛶᲈᛲ r2 = (ᛷᛶᲈᛲ) arrayList4.get(i15);
                int[] iArr2 = iArr;
                if (r2 instanceof ᛷᛲᛷᛸ) {
                    ᛷᛲᛷᛸ r5 = (ᛷᛲᛷᛸ) r2;
                    z11 = z13;
                    if (r5.ᛷᛵᲈᛱ == 1) {
                        int i17 = r5.ᛲᛸᛱᛷ;
                        if (i17 != -1) {
                            r5.ᲁᛳᛵᲀ(i17);
                        } else if (r5.ᛲᛶᲀᲀ != -1 && ᲇᲈᛷᲈ()) {
                            r5.ᲁᛳᛵᲀ(ᛲᛴᲁᛷ() - r5.ᛲᛶᲀᲀ);
                        } else if (ᲇᲈᛷᲈ()) {
                            r5.ᲁᛳᛵᲀ((int) ((r5.ᛸᛸᛶᲈ * ᛲᛴᲁᛷ()) + 0.5f));
                        }
                        z11 = true;
                    }
                } else {
                    z11 = z13;
                    if ((r2 instanceof ᲈᛴᛷᛵ) && ((ᲈᛴᛷᛵ) r2).ᛴᛸᲁᛷ() == 0) {
                        z13 = z11;
                        z14 = true;
                    }
                    i15 = i16 + 1;
                    iArr = iArr2;
                }
                z13 = z11;
                i15 = i16 + 1;
                iArr = iArr2;
            }
            r21 = iArr;
            if (z13) {
                int i18 = 0;
                while (i18 < size3) {
                    ᛷᛶᲈᛲ r7 = (ᛷᛶᲈᛲ) arrayList4.get(i18);
                    if (r7 instanceof ᛷᛲᛷᛸ) {
                        ᛷᛲᛷᛸ r8 = (ᛷᛲᛷᛸ) r7;
                        i8 = i18;
                        if (r8.ᛷᛵᲈᛱ == 1) {
                            ᛷᛴᛱᲀ.ᲈᛶᛱᛳ(0, r16, r8, z12);
                        }
                    } else {
                        i8 = i18;
                    }
                    i18 = i8 + 1;
                }
            }
            ᛷᛴᛱᲀ.ᲈᛶᛱᛳ(0, r16, this, z12);
            if (z14) {
                for (int i19 = 0; i19 < size3; i19++) {
                    ᛷᛶᲈᛲ r9 = (ᛷᛶᲈᛲ) arrayList4.get(i19);
                    if (r9 instanceof ᲈᛴᛷᛵ) {
                        ᲈᛴᛷᛵ r18 = (ᲈᛴᛷᛵ) r9;
                        if (r18.ᛴᛸᲁᛷ() == 0 && r18.ᛶᛵ()) {
                            ᛷᛴᛱᲀ.ᲈᛶᛱᛳ(1, r16, r18, z12);
                        }
                    }
                }
            }
            if (i13 == 1) {
                ᛶᲈᛸ(0, ᛸᛳᛱᛷ());
            } else {
                r12.ᛸᛳᛱᛷ(0);
                this.ᛷᲇᛲᛷ = 0;
            }
            int i20 = 0;
            boolean z15 = false;
            boolean z16 = false;
            while (i20 < size3) {
                ᛷᛶᲈᛲ r19 = (ᛷᛶᲈᛲ) arrayList4.get(i20);
                int i21 = i20;
                if (r19 instanceof ᛷᛲᛷᛸ) {
                    ᛷᛲᛷᛸ r110 = (ᛷᛲᛷᛸ) r19;
                    if (r110.ᛷᛵᲈᛱ == 0) {
                        int i22 = r110.ᛲᛸᛱᛷ;
                        if (i22 != -1) {
                            r110.ᲁᛳᛵᲀ(i22);
                        } else if (r110.ᛲᛶᲀᲀ != -1 && ᛳᲈᲁᛲ()) {
                            r110.ᲁᛳᛵᲀ(ᛸᛳᛱᛷ() - r110.ᛲᛶᲀᲀ);
                        } else if (ᛳᲈᲁᛲ()) {
                            r110.ᲁᛳᛵᲀ((int) ((r110.ᛸᛸᛶᲈ * ᛸᛳᛱᛷ()) + 0.5f));
                        }
                        z15 = true;
                    }
                } else if ((r19 instanceof ᲈᛴᛷᛵ) && ((ᲈᛴᛷᛵ) r19).ᛴᛸᲁᛷ() == 1) {
                    z16 = true;
                }
                i20 = i21 + 1;
            }
            if (z15) {
                for (int i23 = 0; i23 < size3; i23++) {
                    ᛷᛶᲈᛲ r20 = (ᛷᛶᲈᛲ) arrayList4.get(i23);
                    if (r20 instanceof ᛷᛲᛷᛸ) {
                        ᛷᛲᛷᛸ r22 = (ᛷᛲᛷᛸ) r20;
                        if (r22.ᛷᛵᲈᛱ == 0) {
                            ᛷᛴᛱᲀ.ᲁᛱᲀᲈ(1, r16, r22);
                        }
                    }
                }
            }
            ᛷᛴᛱᲀ.ᲁᛱᲀᲈ(0, r16, this);
            if (z16) {
                for (int i24 = 0; i24 < size3; i24++) {
                    ᛷᛶᲈᛲ r23 = (ᛷᛶᲈᛲ) arrayList4.get(i24);
                    if (r23 instanceof ᲈᛴᛷᛵ) {
                        ᲈᛴᛷᛵ r24 = (ᲈᛴᛷᛵ) r23;
                        if (r24.ᛴᛸᲁᛷ() == 1 && r24.ᛶᛵ()) {
                            ᛷᛴᛱᲀ.ᲁᛱᲀᲈ(1, r16, r24);
                        }
                    }
                }
            }
            for (int i25 = 0; i25 < size3; i25++) {
                ᛷᛶᲈᛲ r25 = (ᛷᛶᲈᛲ) arrayList4.get(i25);
                if (r25.ᛶᛱᛳᛸ() && ᛷᛴᛱᲀ.ᲁᲈᲁᛶ(r25)) {
                    ᛶᛱᛸᛲ(r25, r16, ᛷᛴᛱᲀ.ᛶᛴᛵᲁ);
                    if (!(r25 instanceof ᛷᛲᛷᛸ)) {
                        ᛷᛴᛱᲀ.ᲈᛶᛱᛳ(0, r16, r25, z12);
                        ᛷᛴᛱᲀ.ᲁᛱᲀᲈ(0, r16, r25);
                    } else if (((ᛷᛲᛷᛸ) r25).ᛷᛵᲈᛱ == 0) {
                        ᛷᛴᛱᲀ.ᲁᛱᲀᲈ(0, r16, r25);
                    } else {
                        ᛷᛴᛱᲀ.ᲈᛶᛱᛳ(0, r16, r25, z12);
                    }
                }
            }
            for (int i26 = 0; i26 < size2; i26++) {
                ᛷᛶᲈᛲ r26 = (ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i26);
                if (r26.ᛶᛱᛳᛸ() && !(r26 instanceof ᛷᛲᛷᛸ) && !(r26 instanceof ᲈᛴᛷᛵ)) {
                    int i27 = r26.ᲁᲈᲁᛶ(0);
                    int i28 = r26.ᲁᲈᲁᛶ(1);
                    if (i27 != 3 || r26.ᛸᛳᛶᲁ == 1 || i28 != 3 || r26.ᲁᛵᲀᛵ == 1) {
                        ᛶᛱᛸᛲ(r26, this.ᛷᛵᲈᛱ, new ᛵᲇᛵᛷ());
                    }
                }
            }
        } else {
            r21 = iArr;
        }
        ᛷᛱᛸᲁ r27 = this.ᲈᛸᲇᛴ;
        if (size2 <= 2 || !((i10 == 2 || i9 == 2) && ᛸᛴᛷᛷ.ᲀᛵᛵᲁ(this.ᛲᲈᛳᲀ, 1024))) {
            r31 = r15;
            i = iMax7;
            z = false;
        } else {
            ᛳᛶᛳᛶ r111 = this.ᛷᛵᲈᛱ;
            ArrayList arrayList5 = this.ᛸᛸᛶᲈ;
            int size4 = arrayList5.size();
            int i29 = 0;
            while (true) {
                if (i29 < size4) {
                    ᛷᛶᲈᛲ r28 = (ᛷᛶᲈᛲ) arrayList5.get(i29);
                    ?? r29 = r21[0];
                    ?? r30 = r21[1];
                    int[] iArr3 = r28.ᛳᛶᲇᛵ;
                    int i30 = i29;
                    if (ᛱᲈᛳᛲ.ᛶᛱᛳᛸ(r29, r30, iArr3[0], iArr3[1])) {
                        i29 = i30 + 1;
                    } else {
                        r31 = r15;
                        i = iMax7;
                        z = false;
                    }
                } else {
                    int i31 = 0;
                    ArrayList arrayList6 = null;
                    ArrayList arrayList7 = null;
                    ArrayList arrayList8 = null;
                    ArrayList<ᲈᛴᛷᛵ> arrayList9 = null;
                    ArrayList arrayList10 = null;
                    ArrayList arrayList11 = null;
                    while (i31 < size4) {
                        int i32 = i31;
                        ᛷᛶᲈᛲ r32 = (ᛷᛶᲈᛲ) arrayList5.get(i31);
                        ArrayList arrayList12 = arrayList6;
                        ?? r33 = r21[0];
                        ArrayList arrayList13 = arrayList7;
                        ?? r34 = r21[1];
                        ArrayList arrayList14 = arrayList8;
                        int[] iArr4 = r32.ᛳᛶᲇᛵ;
                        ᲀᲁᛷᲁ r35 = r15;
                        if (!ᛱᲈᛳᛲ.ᛶᛱᛳᛸ(r33, r34, iArr4[0], iArr4[1])) {
                            ᛶᛱᛸᛲ(r32, r111, this.ᛲᛱᛴᛸ);
                        }
                        boolean z17 = r32 instanceof ᛷᛲᛷᛸ;
                        if (z17) {
                            ᛷᛲᛷᛸ r36 = (ᛷᛲᛷᛸ) r32;
                            if (r36.ᛷᛵᲈᛱ == 0) {
                                arrayList8 = arrayList14 == null ? new ArrayList() : arrayList14;
                                arrayList8.add(r36);
                            } else {
                                arrayList8 = arrayList14;
                            }
                            z10 = z17;
                            if (r36.ᛷᛵᲈᛱ == 1) {
                                arrayList2 = arrayList12 == null ? new ArrayList() : arrayList12;
                                arrayList2.add(r36);
                            } else {
                                arrayList2 = arrayList12;
                            }
                        } else {
                            z10 = z17;
                            arrayList2 = arrayList12;
                            arrayList8 = arrayList14;
                        }
                        if (!(r32 instanceof ᲈᛴᛷᛵ)) {
                            arrayList7 = arrayList13;
                        } else if (r32 instanceof ᲈᛴᛷᛵ) {
                            ᲈᛴᛷᛵ r37 = (ᲈᛴᛷᛵ) r32;
                            if (r37.ᛴᛸᲁᛷ() == 0) {
                                arrayList3 = arrayList13 == null ? new ArrayList() : arrayList13;
                                arrayList3.add(r37);
                            } else {
                                arrayList3 = arrayList13;
                            }
                            if (r37.ᛴᛸᲁᛷ() == 1) {
                                ArrayList arrayList15 = arrayList9 == null ? new ArrayList() : arrayList9;
                                arrayList15.add(r37);
                                arrayList9 = arrayList15;
                            }
                            arrayList7 = arrayList3;
                        } else {
                            ᲈᛴᛷᛵ r38 = (ᲈᛴᛷᛵ) r32;
                            arrayList7 = arrayList13 == null ? new ArrayList() : arrayList13;
                            arrayList7.add(r38);
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                            }
                            ArrayList arrayList16 = arrayList9;
                            arrayList16.add(r38);
                            arrayList9 = arrayList16;
                        }
                        if (r32.ᛵᛸᛵᛴ.ᛴᛱᛲᛵ == null && r32.ᛷᲀᛴᛱ.ᛴᛱᛲᛵ == null && !z10 && !(r32 instanceof ᲈᛴᛷᛵ)) {
                            if (arrayList10 == null) {
                                arrayList10 = new ArrayList();
                            }
                            ArrayList arrayList17 = arrayList10;
                            arrayList17.add(r32);
                            arrayList10 = arrayList17;
                        }
                        if (r32.ᲁᛱᲀᲈ.ᛴᛱᛲᛵ == null && r32.ᛵᛱᛲᛴ.ᛴᛱᛲᛵ == null && r32.ᛶᛲᲈᲈ.ᛴᛱᛲᛵ == null && !z10 && !(r32 instanceof ᲈᛴᛷᛵ)) {
                            if (arrayList11 == null) {
                                arrayList11 = new ArrayList();
                            }
                            ArrayList arrayList18 = arrayList11;
                            arrayList18.add(r32);
                            arrayList11 = arrayList18;
                        }
                        i31 = i32 + 1;
                        arrayList6 = arrayList2;
                        r15 = r35;
                        r111 = r111;
                    }
                    ArrayList arrayList19 = arrayList6;
                    ArrayList<ᲈᛴᛷᛵ> arrayList20 = arrayList7;
                    r31 = r15;
                    ArrayList arrayList21 = arrayList8;
                    ArrayList<ᛶᛵᛵᛱ> arrayList22 = new ArrayList();
                    if (arrayList19 != null) {
                        Iterator it = arrayList19.iterator();
                        while (it.hasNext()) {
                            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ((ᛷᛲᛷᛸ) it.next(), 0, arrayList22, null);
                        }
                    }
                    ᛶᛵᛵᛱ r112 = null;
                    int i33 = 0;
                    if (arrayList20 != null) {
                        for (ᲈᛴᛷᛵ r39 : arrayList20) {
                            ᛶᛵᛵᛱ r113 = ᛱᲈᛳᛲ.ᲁᲈᛳᛸ(r39, i33, arrayList22, r112);
                            r39.ᲁᛳᛵᲀ(i33, arrayList22, r113);
                            r113.ᛶᛴᛵᲁ(arrayList22);
                            r112 = null;
                            i33 = 0;
                        }
                    }
                    HashSet hashSet = ᛲᛲᛸᲈ(2).ᛶᛴᛵᲁ;
                    if (hashSet != null) {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ(((ᲀᲁᛷᲁ) it2.next()).ᛸᛲᛵᲁ, 0, arrayList22, null);
                        }
                    }
                    HashSet hashSet2 = ᛲᛲᛸᲈ(4).ᛶᛴᛵᲁ;
                    if (hashSet2 != null) {
                        Iterator it3 = hashSet2.iterator();
                        while (it3.hasNext()) {
                            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ(((ᲀᲁᛷᲁ) it3.next()).ᛸᛲᛵᲁ, 0, arrayList22, null);
                        }
                    }
                    HashSet hashSet3 = ᛲᛲᛸᲈ(7).ᛶᛴᛵᲁ;
                    if (hashSet3 != null) {
                        Iterator it4 = hashSet3.iterator();
                        while (it4.hasNext()) {
                            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ(((ᲀᲁᛷᲁ) it4.next()).ᛸᛲᛵᲁ, 0, arrayList22, null);
                        }
                    }
                    ᛶᛵᛵᛱ r114 = null;
                    if (arrayList10 != null) {
                        Iterator it5 = arrayList10.iterator();
                        while (it5.hasNext()) {
                            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ((ᛷᛶᲈᛲ) it5.next(), 0, arrayList22, null);
                        }
                    }
                    if (arrayList21 != null) {
                        Iterator it6 = arrayList21.iterator();
                        while (it6.hasNext()) {
                            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ((ᛷᛲᛷᛸ) it6.next(), 1, arrayList22, null);
                        }
                    }
                    int i34 = 1;
                    if (arrayList9 != null) {
                        for (ᲈᛴᛷᛵ r115 : arrayList9) {
                            ᛶᛵᛵᛱ r40 = ᛱᲈᛳᛲ.ᲁᲈᛳᛸ(r115, i34, arrayList22, r114);
                            r115.ᲁᛳᛵᲀ(i34, arrayList22, r40);
                            r40.ᛶᛴᛵᲁ(arrayList22);
                            r114 = null;
                            i34 = 1;
                        }
                    }
                    HashSet hashSet4 = ᛲᛲᛸᲈ(3).ᛶᛴᛵᲁ;
                    if (hashSet4 != null) {
                        Iterator it7 = hashSet4.iterator();
                        while (it7.hasNext()) {
                            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ(((ᲀᲁᛷᲁ) it7.next()).ᛸᛲᛵᲁ, 1, arrayList22, null);
                        }
                    }
                    HashSet hashSet5 = ᛲᛲᛸᲈ(6).ᛶᛴᛵᲁ;
                    if (hashSet5 != null) {
                        Iterator it8 = hashSet5.iterator();
                        while (it8.hasNext()) {
                            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ(((ᲀᲁᛷᲁ) it8.next()).ᛸᛲᛵᲁ, 1, arrayList22, null);
                        }
                    }
                    HashSet hashSet6 = ᛲᛲᛸᲈ(5).ᛶᛴᛵᲁ;
                    if (hashSet6 != null) {
                        Iterator it9 = hashSet6.iterator();
                        while (it9.hasNext()) {
                            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ(((ᲀᲁᛷᲁ) it9.next()).ᛸᛲᛵᲁ, 1, arrayList22, null);
                        }
                    }
                    HashSet hashSet7 = ᛲᛲᛸᲈ(7).ᛶᛴᛵᲁ;
                    if (hashSet7 != null) {
                        Iterator it10 = hashSet7.iterator();
                        while (it10.hasNext()) {
                            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ(((ᲀᲁᛷᲁ) it10.next()).ᛸᛲᛵᲁ, 1, arrayList22, null);
                        }
                    }
                    boolean z18 = true;
                    if (arrayList11 != null) {
                        Iterator it11 = arrayList11.iterator();
                        while (it11.hasNext()) {
                            ᛱᲈᛳᛲ.ᲁᲈᛳᛸ((ᛷᛶᲈᛲ) it11.next(), 1, arrayList22, null);
                        }
                    }
                    int i35 = 0;
                    while (i35 < size4) {
                        ᛷᛶᲈᛲ r41 = (ᛷᛶᲈᛲ) arrayList5.get(i35);
                        int[] iArr5 = r41.ᛳᛶᲇᛵ;
                        boolean z19 = z18;
                        if (iArr5[0] == 3 && iArr5[z19 ? 1 : 0] == 3) {
                            int i36 = r41.ᛶᛱᲇᛶ;
                            int size5 = arrayList22.size();
                            int i37 = 0;
                            while (true) {
                                if (i37 >= size5) {
                                    i7 = i35;
                                    arrayList = arrayList5;
                                    r4 = null;
                                    break;
                                }
                                i7 = i35;
                                r4 = (ᛶᛵᛵᛱ) arrayList22.get(i37);
                                arrayList = arrayList5;
                                if (i36 == r4.ᲈᛵᲇᛶ) {
                                    break;
                                }
                                i37++;
                                arrayList5 = arrayList;
                                i35 = i7;
                            }
                            int i38 = r41.ᛸᛷᛶᛳ;
                            int size6 = arrayList22.size();
                            int i39 = 0;
                            while (true) {
                                if (i39 >= size6) {
                                    r14 = null;
                                    break;
                                }
                                r14 = (ᛶᛵᛵᛱ) arrayList22.get(i39);
                                if (i38 == r14.ᲈᛵᲇᛶ) {
                                    break;
                                } else {
                                    i39++;
                                }
                            }
                            if (r4 != null && r14 != null) {
                                r4.ᲇᛲᛲᛳ(0, r14);
                                r14.ᲇᛲᛲᛳ = (byte) 2;
                                arrayList22.remove(r4);
                            }
                        } else {
                            i7 = i35;
                            arrayList = arrayList5;
                        }
                        i35 = i7 + 1;
                        arrayList5 = arrayList;
                        z18 = true;
                    }
                    if (arrayList22.size() > 1) {
                        int i40 = 0;
                        if (r21[0] == 2) {
                            int i41 = 0;
                            r11 = null;
                            for (ᛶᛵᛵᛱ r116 : arrayList22) {
                                if (r116.ᲇᛲᛲᛳ != 1) {
                                    int i42 = r116.ᲈᛵᲇᛶ(r27, i40);
                                    if (i42 > i41) {
                                        r11 = r116;
                                        i41 = i42;
                                    }
                                    i40 = 0;
                                }
                            }
                            if (r11 != null) {
                                ᲁᛱᲀᲈ(1);
                                ᛵᛱᛲᛴ(i41);
                            } else {
                                r11 = null;
                            }
                        } else {
                            r11 = null;
                        }
                        if (r21[1] == 2) {
                            int i43 = 0;
                            r6 = null;
                            for (ᛶᛵᛵᛱ r117 : arrayList22) {
                                if (r117.ᲇᛲᛲᛳ != 0 && (i6 = r117.ᲈᛵᲇᛶ(r27, 1)) > i43) {
                                    r6 = r117;
                                    i43 = i6;
                                }
                            }
                            if (r6 != null) {
                                ᛷᲀᛴᛱ(1);
                                ᛵᛸᛵᛴ(i43);
                            } else {
                                r6 = null;
                            }
                        } else {
                            r6 = null;
                        }
                        if (r11 == null && r6 == null) {
                            i = iMax7;
                            z = false;
                        } else {
                            if (i10 == 2) {
                                if (iMax7 >= ᛲᛴᲁᛷ() || iMax7 <= 0) {
                                    iMax7 = ᛲᛴᲁᛷ();
                                } else {
                                    ᛵᛱᛲᛴ(iMax7);
                                    this.ᛵᛳᛲᛴ = true;
                                }
                            }
                            if (i9 == 2) {
                                if (iMax8 >= ᛸᛳᛱᛷ() || iMax8 <= 0) {
                                    iMax8 = ᛸᛳᛱᛷ();
                                } else {
                                    ᛵᛸᛵᛴ(iMax8);
                                    this.ᛴᲀᛵᲈ = true;
                                }
                            }
                            i = iMax7;
                            z = true;
                        }
                    } else {
                        i = iMax7;
                        z = false;
                    }
                }
            }
        }
        boolean z20 = ᛸᛲᲁᲀ(64) || ᛸᛲᲁᲀ(128);
        r27.getClass();
        r27.ᲁᲈᲁᛶ = false;
        if (this.ᛲᲈᛳᲀ == 0 || !z20) {
            c = 1;
        } else {
            c = 1;
            r27.ᲁᲈᲁᛶ = true;
        }
        ArrayList arrayList23 = this.ᛸᛸᛶᲈ;
        boolean z21 = r21[0] == 2 || r21[c] == 2;
        this.ᛲᛵᛱᛲ = 0;
        this.ᛳᛷᲀᛵ = 0;
        for (int i44 = 0; i44 < size2; i44++) {
            ᛷᛶᲈᛲ r118 = (ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i44);
            if (r118 instanceof ᛱᛳᲁᲇ) {
                ((ᛱᛳᲁᲇ) r118).ᛳᲁᲇ();
            }
        }
        boolean z22 = ᛸᛲᲁᲀ(64);
        ?? r119 = z;
        int i45 = 0;
        boolean z23 = true;
        while (z23) {
            int i46 = i45 + 1;
            try {
                r27.ᲈᛶᛱᛳ();
                this.ᛲᛵᛱᛲ = 0;
                this.ᛳᛷᲀᛵ = 0;
                ᲇᛸᛵᛶ(r27);
                for (int i47 = 0; i47 < size2; i47++) {
                    ((ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i47)).ᲇᛸᛵᛶ(r27);
                }
                ᛶᛵ(r27);
                try {
                    WeakReference weakReference = this.ᲈᛳᲇᛸ;
                    if (weakReference == null || weakReference.get() == null) {
                        z2 = z21;
                    } else {
                        z2 = z21;
                        try {
                            r27.ᛴᛱᛲᛵ(r27.ᛷᲈᛸᲀ((ᲀᲁᛷᲁ) this.ᲈᛳᲇᛸ.get()), r27.ᛷᲈᛸᲀ(r12), 0, 5);
                            this.ᲈᛳᲇᛸ = null;
                        } catch (Exception e) {
                            e = e;
                            z9 = true;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            z3 = z9;
                            if (z3) {
                                zArr[2] = false;
                                z8 = ᛸᛲᲁᲀ(64);
                                ᲇᛱᲈᛵ(r27, z8);
                                size = this.ᛸᛸᛶᲈ.size();
                                i5 = 0;
                                z4 = false;
                                while (i5 < size) {
                                    r3 = (ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i5);
                                    r3.ᲇᛱᲈᛵ(r27, z8);
                                    boolean z24 = z8;
                                    int i48 = size;
                                    if (r3.ᲁᲈᲁᛶ == -1) {
                                        z4 = true;
                                    } else {
                                        z4 = true;
                                    }
                                    i5++;
                                    z8 = z24;
                                    size = i48;
                                    z4 = z4;
                                }
                            } else {
                                ᲇᛱᲈᛵ(r27, z22);
                                for (i2 = 0; i2 < size2; i2++) {
                                    ((ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i2)).ᲇᛱᲈᛵ(r27, z22);
                                }
                                z4 = false;
                            }
                            if (z2) {
                                iMax3 = 0;
                                iMax4 = 0;
                                for (i4 = 0; i4 < size2; i4++) {
                                    ᛷᛶᲈᛲ r1 = (ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i4);
                                    iMax4 = Math.max(iMax4, r1.ᛲᛴᲁᛷ() + r1.ᲇᛳᛸᛱ);
                                    iMax3 = Math.max(iMax3, r1.ᛸᛳᛱᛷ() + r1.ᛷᲇᛲᛷ);
                                }
                                iMax5 = Math.max(this.ᲀᛷᛲᲈ, iMax4);
                                iMax6 = Math.max(this.ᛸᲁᲈᲀ, iMax3);
                                r119 = r119;
                                z4 = z4;
                                if (i10 == 2) {
                                    r119 = r119;
                                    z4 = z4;
                                    if (ᛲᛴᲁᛷ() < iMax5) {
                                        ᛵᛱᛲᛴ(iMax5);
                                        r21[0] = 2;
                                        r119 = 1;
                                        z4 = true;
                                    }
                                }
                                if (i9 == 2) {
                                    ᛵᛸᛵᛴ(iMax6);
                                    r21[1] = 2;
                                    r119 = 1;
                                    z4 = true;
                                }
                            }
                            iMax = Math.max(this.ᲀᛷᛲᲈ, ᛲᛴᲁᛷ());
                            if (iMax > ᛲᛴᲁᛷ()) {
                                ᛵᛱᛲᛴ(iMax);
                                r10 = 1;
                                r21[0] = 1;
                                z5 = true;
                                r17 = 1;
                            } else {
                                r10 = 1;
                                r17 = r119;
                                z5 = z4;
                            }
                            iMax2 = Math.max(this.ᛸᲁᲈᲀ, ᛸᛳᛱᛷ());
                            if (iMax2 > ᛸᛳᛱᛷ()) {
                                ᛵᛸᛵᛴ(iMax2);
                                r21[r10] = r10;
                                ?? r42 = r10;
                                z6 = r42 == true ? 1 : 0;
                                r0 = r42;
                            } else {
                                r0 = r17;
                                z6 = z5;
                            }
                            if (r0 == 0) {
                                r0 = r0;
                                r0 = r0;
                                z6 = z6;
                                z6 = z6;
                                if (r21[0] == 2) {
                                    r0 = r0;
                                    z6 = z6;
                                    if (ᛲᛴᲁᛷ() > i) {
                                        this.ᛵᛳᛲᛴ = r10;
                                        r21[0] = r10;
                                        ᛵᛱᛲᛴ(i);
                                        ?? r43 = r10;
                                        z6 = r43 == true ? 1 : 0;
                                        r0 = r43;
                                    }
                                }
                                if (r21[r10] == 2) {
                                    r13 = r0;
                                    i3 = 8;
                                    z7 = z6;
                                } else {
                                    r13 = r0;
                                    i3 = 8;
                                    z7 = z6;
                                }
                            } else {
                                r13 = r0;
                                i3 = 8;
                                z7 = z6;
                            }
                            if (i46 > i3) {
                                z7 = false;
                            }
                            i45 = i46;
                            z21 = z2;
                            r12 = r12;
                            r119 = r13;
                            z23 = z7;
                        }
                    }
                    WeakReference weakReference2 = this.ᛴᛴᛷᛸ;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        r27.ᛴᛱᛲᛵ(r27.ᛷᲈᛸᲀ(this.ᛵᛱᛲᛴ), r27.ᛷᲈᛸᲀ((ᲀᲁᛷᲁ) this.ᛴᛴᛷᛸ.get()), 0, 5);
                        this.ᛴᛴᛷᛸ = null;
                    }
                    WeakReference weakReference3 = this.ᲇᛸᛶᲈ;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        ᲀᲁᛷᲁ r44 = r31;
                        try {
                            r31 = r44;
                            r27.ᛴᛱᛲᛵ(r27.ᛷᲈᛸᲀ((ᲀᲁᛷᲁ) this.ᲇᛸᛶᲈ.get()), r27.ᛷᲈᛸᲀ(r44), 0, 5);
                            this.ᲇᛸᛶᲈ = null;
                        } catch (Exception e2) {
                            e = e2;
                            r31 = r44;
                            z9 = true;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            z3 = z9;
                        }
                    }
                    WeakReference weakReference4 = this.ᛵᛸᲈᲀ;
                    if (weakReference4 != null && weakReference4.get() != null) {
                        r27.ᛴᛱᛲᛵ(r27.ᛷᲈᛸᲀ(this.ᛷᲀᛴᛱ), r27.ᛷᲈᛸᲀ((ᲀᲁᛷᲁ) this.ᛵᛸᲈᲀ.get()), 0, 5);
                        this.ᛵᛸᲈᲀ = null;
                    }
                    r27.ᲇᲈᛱᛵ();
                    z3 = true;
                } catch (Exception e3) {
                    e = e3;
                    z2 = z21;
                }
            } catch (Exception e4) {
                e = e4;
                z2 = z21;
                z9 = z23;
            }
            if (z3) {
                zArr[2] = false;
                z8 = ᛸᛲᲁᲀ(64);
                ᲇᛱᲈᛵ(r27, z8);
                size = this.ᛸᛸᛶᲈ.size();
                i5 = 0;
                z4 = false;
                while (i5 < size) {
                    r3 = (ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i5);
                    r3.ᲇᛱᲈᛵ(r27, z8);
                    boolean z25 = z8;
                    int i49 = size;
                    if (r3.ᲁᲈᲁᛶ == -1 || r3.ᛸᛳᛱᛷ != -1) {
                        z4 = true;
                    }
                    i5++;
                    z8 = z25;
                    size = i49;
                    z4 = z4;
                }
            } else {
                ᲇᛱᲈᛵ(r27, z22);
                while (i2 < size2) {
                    ((ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i2)).ᲇᛱᲈᛵ(r27, z22);
                }
                z4 = false;
            }
            if (z2 && i46 < 8 && zArr[2]) {
                iMax3 = 0;
                iMax4 = 0;
                while (i4 < size2) {
                    ᛷᛶᲈᛲ r45 = (ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i4);
                    iMax4 = Math.max(iMax4, r45.ᛲᛴᲁᛷ() + r45.ᲇᛳᛸᛱ);
                    iMax3 = Math.max(iMax3, r45.ᛸᛳᛱᛷ() + r45.ᛷᲇᛲᛷ);
                }
                iMax5 = Math.max(this.ᲀᛷᛲᲈ, iMax4);
                iMax6 = Math.max(this.ᛸᲁᲈᲀ, iMax3);
                r119 = r119;
                z4 = z4;
                if (i10 == 2) {
                    r119 = r119;
                    z4 = z4;
                    if (ᛲᛴᲁᛷ() < iMax5) {
                        ᛵᛱᛲᛴ(iMax5);
                        r21[0] = 2;
                        r119 = 1;
                        z4 = true;
                    }
                }
                if (i9 == 2 && ᛸᛳᛱᛷ() < iMax6) {
                    ᛵᛸᛵᛴ(iMax6);
                    r21[1] = 2;
                    r119 = 1;
                    z4 = true;
                }
            }
            iMax = Math.max(this.ᲀᛷᛲᲈ, ᛲᛴᲁᛷ());
            if (iMax > ᛲᛴᲁᛷ()) {
                ᛵᛱᛲᛴ(iMax);
                r10 = 1;
                r21[0] = 1;
                z5 = true;
                r17 = 1;
            } else {
                r10 = 1;
                r17 = r119;
                z5 = z4;
            }
            iMax2 = Math.max(this.ᛸᲁᲈᲀ, ᛸᛳᛱᛷ());
            if (iMax2 > ᛸᛳᛱᛷ()) {
                ᛵᛸᛵᛴ(iMax2);
                r21[r10] = r10;
                ?? r46 = r10;
                z6 = r46 == true ? 1 : 0;
                r0 = r46;
            } else {
                r0 = r17;
                z6 = z5;
            }
            if (r0 == 0) {
                r0 = r0;
                r0 = r0;
                z6 = z6;
                z6 = z6;
                if (r21[0] == 2 && i > 0) {
                    r0 = r0;
                    z6 = z6;
                    if (ᛲᛴᲁᛷ() > i) {
                        this.ᛵᛳᛲᛴ = r10;
                        r21[0] = r10;
                        ᛵᛱᛲᛴ(i);
                        ?? r47 = r10;
                        z6 = r47 == true ? 1 : 0;
                        r0 = r47;
                    }
                }
                if (r21[r10] == 2 || iMax8 <= 0 || ᛸᛳᛱᛷ() <= iMax8) {
                    r13 = r0;
                    i3 = 8;
                    z7 = z6;
                } else {
                    this.ᛴᲀᛵᲈ = r10;
                    r21[r10] = r10;
                    ᛵᛸᛵᛴ(iMax8);
                    i3 = 8;
                    r13 = 1;
                    z7 = true;
                }
            } else {
                r13 = r0;
                i3 = 8;
                z7 = z6;
            }
            if (i46 > i3) {
                z7 = false;
            }
            i45 = i46;
            z21 = z2;
            r12 = r12;
            r119 = r13;
            z23 = z7;
        }
        this.ᛸᛸᛶᲈ = arrayList23;
        if (r119 != 0) {
            r21[0] = i10;
            r21[1] = i9;
        }
        ᲇᲀᛴᛸ(r27.ᛶᛲᲁᲀ);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009a  */
    public final boolean ᛴᛸᲁᛷ(int i, boolean z) {
        boolean z2;
        ᛴᛴᛴᛸ r12 = this.ᛲᛶᲀᲀ;
        ArrayList<ᛵᲇᛷᲀ> arrayList = (ArrayList) r12.ᲇᛸᛵᛶ;
        ᛱᛳᲁᲇ r1 = (ᛱᛳᲁᲇ) r12.ᲇᛲᛲᛳ;
        boolean z3 = false;
        int i2 = r1.ᲁᲈᲁᛶ(0);
        int i3 = r1.ᲁᲈᲁᛶ(1);
        int i4 = r1.ᲇᲈᛱᛵ();
        int i5 = r1.ᛵᛷᛶ();
        if (z && (i2 == 2 || i3 == 2)) {
            for (ᛵᲇᛷᲀ r10 : arrayList) {
                if (r10.ᛴᛱᛲᛵ == i && !r10.ᛷᲈᛸᲀ()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && i2 == 2) {
                    r1.ᲁᛱᲀᲈ(1);
                    r1.ᛵᛱᛲᛴ(r12.ᛸᛲᛵᲁ(r1, 0));
                    r1.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r1.ᛲᛴᲁᛷ());
                }
            } else if (z && i3 == 2) {
                r1.ᛷᲀᛴᛱ(1);
                r1.ᛵᛸᛵᛴ(r12.ᛸᛲᛵᲁ(r1, 1));
                r1.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(r1.ᛸᛳᛱᛷ());
            }
        }
        int[] iArr = r1.ᛳᛶᲇᛵ;
        if (i == 0) {
            int i6 = iArr[0];
            if (i6 == 1 || i6 == 4) {
                int i7 = r1.ᛲᛴᲁᛷ() + i4;
                r1.ᛸᛲᛵᲁ.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ(i7);
                r1.ᛸᛲᛵᲁ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i7 - i4);
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            int i8 = iArr[1];
            if (i8 == 1 || i8 == 4) {
                int i9 = r1.ᛸᛳᛱᛷ() + i5;
                r1.ᲇᛸᛵᛶ.ᛸᛳᛱᛷ.ᛸᛲᛵᲁ(i9);
                r1.ᲇᛸᛵᛶ.ᲇᛸᛵᛶ.ᛸᛲᛵᲁ(i9 - i5);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        r12.ᛸᛳᛶᲁ();
        for (ᛵᲇᛷᲀ r6 : arrayList) {
            if (r6.ᛴᛱᛲᛵ == i && (r6.ᲈᛵᲇᛶ != r1 || r6.ᛲᛲᛸᲈ)) {
                r6.ᲇᛸᛵᛶ();
            }
        }
        for (ᛵᲇᛷᲀ r0 : arrayList) {
            if (r0.ᛴᛱᛲᛵ == i && (z2 || r0.ᲈᛵᲇᛶ != r1)) {
                if (!r0.ᲁᲈᲁᛶ.ᲀᛵᛵᲁ || !r0.ᛸᛳᛱᛷ.ᲀᛵᛵᲁ || (!(r0 instanceof ᲇᛷᛵᛳ) && !r0.ᲇᛸᛵᛶ.ᲀᛵᛵᲁ)) {
                    r1.ᲁᛱᲀᲈ(i2);
                    r1.ᛷᲀᛴᛱ(i3);
                    return z3;
                }
            }
        }
        z3 = true;
        r1.ᲁᛱᲀᲈ(i2);
        r1.ᛷᲀᛴᛱ(i3);
        return z3;
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final void ᛶᛲᲈᲈ(boolean z, boolean z2) {
        super.ᛶᛲᲈᲈ(z, z2);
        int size = this.ᛸᛸᛶᲈ.size();
        for (int i = 0; i < size; i++) {
            ((ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i)).ᛶᛲᲈᲈ(z, z2);
        }
    }

    public final void ᛶᛵ(ᛷᛱᛸᲁ r13) {
        ᛱᛳᲁᲇ r6;
        ᛷᛱᛸᲁ r8;
        boolean z = ᛸᛲᲁᲀ(64);
        ᲈᛵᲇᛶ(r13, z);
        int size = this.ᛸᛸᛶᲈ.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ᛷᛶᲈᛲ r7 = (ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i);
            boolean[] zArr = r7.ᛶᛱᛸᛲ;
            zArr[0] = false;
            zArr[1] = false;
            if (r7 instanceof ᲈᛴᛷᛵ) {
                z2 = true;
            }
        }
        if (z2) {
            for (int i2 = 0; i2 < size; i2++) {
                ᛷᛶᲈᛲ r9 = (ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i2);
                if (r9 instanceof ᲈᛴᛷᛵ) {
                    ᲈᛴᛷᛵ r10 = (ᲈᛴᛷᛵ) r9;
                    for (int i3 = 0; i3 < r10.ᛲᛸᛱᛷ; i3++) {
                        ᛷᛶᲈᛲ r11 = r10.ᛸᛸᛶᲈ[i3];
                        if (r10.ᲇᲀᛵᛴ || r11.ᲇᛲᛲᛳ()) {
                            int i4 = r10.ᛲᛶᲀᲀ;
                            if (i4 == 0 || i4 == 1) {
                                r11.ᛶᛱᛸᛲ[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                r11.ᛶᛱᛸᛲ[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.ᛶᛴᛵᛷ;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            ᛷᛶᲈᛲ r12 = (ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i5);
            r12.getClass();
            if (r12 instanceof ᛷᛲᛷᛸ) {
                r12.ᲈᛵᲇᛶ(r13, z);
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            if (it.hasNext()) {
                ((ᛷᛶᲈᛲ) it.next()).getClass();
                ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                return;
            } else if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((ᛷᛶᲈᛲ) it2.next()).ᲈᛵᲇᛶ(r13, z);
                }
                hashSet.clear();
            }
        }
        if (ᛷᛱᛸᲁ.ᛵᛷᛶ) {
            HashSet<ᛷᛶᲈᛲ> hashSet2 = new HashSet();
            for (int i6 = 0; i6 < size; i6++) {
                ᛷᛶᲈᛲ r14 = (ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i6);
                r14.getClass();
                if (!(r14 instanceof ᛷᛲᛷᛸ)) {
                    hashSet2.add(r14);
                }
            }
            r6 = this;
            r8 = r13;
            r6.ᛶᛴᛵᲁ(this, r8, hashSet2, this.ᛳᛶᲇᛵ[0] == 2 ? 0 : 1, false);
            for (ᛷᛶᲈᛲ r15 : hashSet2) {
                ᛸᛴᛷᛷ.ᲁᲈᲁᛶ(r6, r8, r15);
                r15.ᲈᛵᲇᛶ(r8, z);
            }
        } else {
            r6 = this;
            r8 = r13;
            for (int i7 = 0; i7 < size; i7++) {
                ᛷᛶᲈᛲ r16 = (ᛷᛶᲈᛲ) r6.ᛸᛸᛶᲈ.get(i7);
                if (r16 instanceof ᛱᛳᲁᲇ) {
                    int[] iArr = r16.ᛳᛶᲇᛵ;
                    int i8 = iArr[0];
                    int i9 = iArr[1];
                    if (i8 == 2) {
                        r16.ᲁᛱᲀᲈ(1);
                    }
                    if (i9 == 2) {
                        r16.ᛷᲀᛴᛱ(1);
                    }
                    r16.ᲈᛵᲇᛶ(r8, z);
                    if (i8 == 2) {
                        r16.ᲁᛱᲀᲈ(i8);
                    }
                    if (i9 == 2) {
                        r16.ᛷᲀᛴᛱ(i9);
                    }
                } else {
                    ᛸᛴᛷᛷ.ᲁᲈᲁᛶ(r6, r8, r16);
                    if (!(r16 instanceof ᛷᛲᛷᛸ)) {
                        r16.ᲈᛵᲇᛶ(r8, z);
                    }
                }
            }
        }
        if (r6.ᛲᛵᛱᛲ > 0) {
            ᲁᛲᲇᛳ.ᛶᛴᛵᲁ(r6, r8, null, 0);
        }
        if (r6.ᛳᛷᲀᛵ > 0) {
            ᲁᛲᲇᛳ.ᛶᛴᛵᲁ(r6, r8, null, 1);
        }
    }

    public final boolean ᛸᛲᲁᲀ(int i) {
        return (this.ᛲᲈᛳᲀ & i) == i;
    }

    public final void ᲁᛳᛵᲀ(ᛷᛶᲈᛲ r6, int i) {
        if (i == 0) {
            int i2 = this.ᛲᛵᛱᛲ + 1;
            ᲁᛵᛲᛵ[] r1 = this.ᛱᛸᛷᲁ;
            if (i2 >= r1.length) {
                r1 = (ᲁᛵᛲᛵ[]) Arrays.copyOf(r1, r1.length << 1);
                this.ᛱᛸᛷᲁ = r1;
            }
            int i3 = this.ᛲᛵᛱᛲ;
            r1[i3] = new ᲁᛵᛲᛵ(r6, 0, this.ᲈᲇᛱᲀ);
            this.ᛲᛵᛱᛲ = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.ᛳᛷᲀᛵ + 1;
            ᲁᛵᛲᛵ[] r2 = this.ᲈᛷᛵᛱ;
            if (i4 >= r2.length) {
                r2 = (ᲁᛵᛲᛵ[]) Arrays.copyOf(r2, r2.length << 1);
                this.ᲈᛷᛵᛱ = r2;
            }
            int i5 = this.ᛳᛷᲀᛵ;
            r2[i5] = new ᲁᛵᛲᛵ(r6, 1, this.ᲈᲇᛱᲀ);
            this.ᛳᛷᲀᛵ = i5 + 1;
        }
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final void ᲁᲈᛳᛸ(StringBuilder sb) {
        sb.append(this.ᲀᛵᛵᲁ + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.ᛶᛷᛷᛶ);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.ᲀᛱᛶ);
        sb.append("\n");
        Iterator it = this.ᛸᛸᛶᲈ.iterator();
        while (it.hasNext()) {
            ((ᛷᛶᲈᛲ) it.next()).ᲁᲈᛳᛸ(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    @Override // yyds.ᛷᛶᲈᛲ
    public final void ᲇᲀᛴᛸ(ᛸᲀᲈᛷ r4) {
        super.ᲇᲀᛴᛸ(r4);
        int size = this.ᛸᛸᛶᲈ.size();
        for (int i = 0; i < size; i++) {
            ((ᛷᛶᲈᛲ) this.ᛸᛸᛶᲈ.get(i)).ᲇᲀᛴᛸ(r4);
        }
    }
}

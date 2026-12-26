package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛸᲈᲇ extends ᲁᛱᛷᛸ {
    public final /* synthetic */ Object ᛴᛱᛲᛵ;
    public final /* synthetic */ byte ᲇᛸᛵᛶ = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛸᲈᲇ(ᲈᛵᛱᲁ r2, String str) {
        super(str, true);
        this.ᛴᛱᛲᛵ = r2;
    }

    @Override // yyds.ᲁᛱᛷᛸ
    public final long ᛶᛴᛵᲁ() {
        switch (this.ᲇᛸᛵᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᛵᛱᲁ r0 = (ᲈᛵᛱᲁ) this.ᛴᛱᛲᛵ;
                long jNanoTime = System.nanoTime();
                long j = (jNanoTime - r0.ᛶᛴᛵᲁ) + 1;
                ᛴᲈᲀᛳ r8 = null;
                long j2 = Long.MAX_VALUE;
                int i = 0;
                ᛴᲈᲀᛳ r13 = null;
                ᛴᲈᲀᛳ r14 = null;
                int i2 = 0;
                for (ᛴᲈᲀᛳ r15 : r0.ᛸᛲᛵᲁ) {
                    synchronized (r15) {
                        if (r0.ᛶᛴᛵᲁ(r15, jNanoTime) > 0) {
                            i2++;
                        } else {
                            long j3 = r15.ᛵᛷᛶ;
                            if (j3 < j) {
                                j = j3;
                                r13 = r15;
                            }
                            i++;
                            if (j3 < j2) {
                                j2 = j3;
                                r14 = r15;
                            }
                        }
                    }
                }
                if (r13 != null) {
                    r8 = r13;
                } else if (i > 5) {
                    j = j2;
                    r8 = r14;
                } else {
                    j = -1;
                }
                if (r8 == null) {
                    if (r14 != null) {
                        return (j2 + r0.ᛶᛴᛵᲁ) - jNanoTime;
                    }
                    if (i2 > 0) {
                        return r0.ᛶᛴᛵᲁ;
                    }
                    return -1L;
                }
                synchronized (r8) {
                    if (!r8.ᲇᲈᛱᛵ.isEmpty() || r8.ᛵᛷᛶ != j) {
                        return 0L;
                    }
                    r8.ᲀᛵᛵᲁ = true;
                    r0.ᛸᛲᛵᲁ.remove(r8);
                    ᲀᛶᛱᛵ.ᲇᛲᛲᛳ(r8.ᲇᛸᛵᛶ);
                    if (!r0.ᛸᛲᛵᲁ.isEmpty()) {
                        return 0L;
                    }
                    ᛵᛲᛳᛵ r1 = r0.ᲈᛵᲇᛶ;
                    synchronized (r1.ᛶᛴᛵᲁ) {
                        if (r1.ᛶᛴᛵᲁ()) {
                            r1.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(r1);
                        }
                        break;
                    }
                    return 0L;
                }
            default:
                ((ᛷᛲᲁᛶ) this.ᛴᛱᛲᛵ).ᲈᛵᲇᛶ();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛲᛸᲈᲇ(String str, ᛷᛲᲁᛶ r3) {
        super(str, true);
        this.ᛴᛱᛲᛵ = r3;
    }
}

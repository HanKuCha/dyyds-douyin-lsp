package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲀᲇᲀᛸ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᲈᲀᲇᛳ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛲᲁᛶᛱ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲀᲇᲀᛸ(ᲈᲀᲇᛳ r1, ᛲᲁᛶᛱ r2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = r2;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        long j;
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᲁᛶᛱ r2 = this.ᲁᲈᲁᛶ;
        ᲈᲀᲇᛳ r5 = this.ᛲᛲᛸᲈ;
        ᛶᲇᛳᲈ r6 = (ᛶᲇᛳᲈ) obj;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1375764468994048L);
                ᲀᛷᲇᛵ r7 = r5.ᲈᛵᲇᛶ;
                ᛷᛱᲁᛵ r8 = r6.ᲈᛵᲇᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-12984230875136L));
                try {
                    ᲀᛷᲇᛵ.ᲁᛵᲀᛵ(r8, r2);
                    r8.ᛴᛱᛲᛵ();
                    ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r8, null);
                    if (ᛸᲁᛴᛵ.ᛸᛳᛶᲁ(r6) == 0) {
                        j = -1;
                    } else {
                        ᛷᛱᲁᛵ r9 = r6.ᲈᛵᲇᛶ("SELECT last_insert_rowid()");
                        try {
                            r9.ᛴᛱᛲᛵ();
                            long j2 = r9.getLong(0);
                            ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r9, null);
                            j = j2;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r9, th);
                                throw th2;
                            }
                        }
                    }
                    return Long.valueOf(j);
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r8, th3);
                        throw th4;
                    }
                }
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1375919087816704L);
                ᛲᛸᛲᲈ r10 = r5.ᲇᛲᛲᛳ;
                ᛷᛱᲁᛵ r0 = r6.ᲈᛵᲇᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-420138540601344L));
                try {
                    r10.ᛸᛳᛱᛷ(r0, r2);
                    r0.ᛴᛱᛲᛵ();
                    ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r0, null);
                    return Integer.valueOf(ᛸᲁᛴᛵ.ᛸᛳᛶᲁ(r6));
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        ᛵᛳᲁᲈ.ᛴᛱᛲᛵ(r0, th5);
                        throw th6;
                    }
                }
        }
    }
}

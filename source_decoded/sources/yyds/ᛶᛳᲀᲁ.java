package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛳᲀᲁ extends ᲁᛱᛵᲁ implements ᛵᛵᛵ {
    public ᛸᛵᲈᲇ ᛵᲇᛴᲇ;
    public ᛸᛵᲈᲇ ᲈᛶᛱᛳ;

    public ᛶᛳᲀᲁ() {
        ᲇᛳᲈᲀ r0 = ᛳᲁᛲᲁ.ᲇᛲᛲᛳ;
        this.ᲈᛶᛱᛳ = r0;
        this.ᛵᲇᛴᲇ = r0;
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛱᲀᛲᲀ() {
        this.ᲈᛶᛱᛳ = ᛳᲁᛲᲁ.ᲇᛲᛲᛳ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public final void ᛲᛶᲀᲀ() {
        ᛲᛸᛲᛶ r6;
        if (!this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitSubtreeIf called on an unattached node");
        }
        ᛵᲈᛴᛳ r0 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
        ᲁᛱᛵᲁ r2 = this.ᛴᛱᛲᛵ;
        ᲁᛱᛵᲁ r3 = r2.ᛷᲈᛸᲀ;
        if (r3 == null) {
            ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r0, r2);
        } else {
            r0.ᲈᛵᲇᛶ(r3);
        }
        while (true) {
            int i = r0.ᲁᲈᲁᛶ;
            if (i == 0) {
                return;
            }
            ᲁᛱᛵᲁ r4 = (ᲁᛱᛵᲁ) r0.ᛷᲈᛸᲀ(i - 1);
            if ((r4.ᛸᛳᛱᛷ & 262144) != 0) {
                ᲁᛱᛵᲁ r5 = r4;
                while (true) {
                    if (r5 != null && r5.ᲁᛵᲀᛵ) {
                        if ((r5.ᲁᲈᲁᛶ & 262144) != 0) {
                            ?? r7 = r5;
                            ?? r8 = 0;
                            while (r7 != 0) {
                                if (r7 instanceof ᛵᛵᛵ) {
                                    ᛵᛵᛵ r9 = (ᛵᛵᛵ) r7;
                                    boolean zEquals = "androidx.compose.foundation.layout.ConsumedInsetsProvider".equals(r9.ᛶᛲᲁᲀ());
                                    ᛲᛸᛲᛶ r10 = ᛲᛸᛲᛶ.ᛲᛲᛸᲈ;
                                    if (zEquals) {
                                        ᛶᛳᲀᲁ r11 = (ᛶᛳᲀᲁ) r9;
                                        ᛸᛵᲈᲇ r12 = this.ᛵᲇᛴᲇ;
                                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r11.ᲈᛶᛱᛳ, r12)) {
                                            r11.ᲈᛶᛱᛳ = r12;
                                            r11.ᛲᛸᛱᛷ();
                                        }
                                        r6 = r10;
                                    } else {
                                        r6 = ᛲᛸᛲᛶ.ᛴᛱᛲᛵ;
                                    }
                                    if (r6 == ᛲᛸᛲᛶ.ᲁᲈᲁᛶ) {
                                        return;
                                    }
                                    if (r6 == r10) {
                                        break;
                                    }
                                } else if ((r7.ᲁᲈᲁᛶ & 262144) != 0 && (r7 instanceof ᛵᛶᛴ)) {
                                    ᲁᛱᛵᲁ r13 = ((ᛵᛶᛴ) r7).ᛵᲇᛴᲇ;
                                    int i2 = 0;
                                    r7 = r7;
                                    r8 = r8;
                                    while (r13 != null) {
                                        if ((r13.ᲁᲈᲁᛶ & 262144) != 0) {
                                            i2++;
                                            r8 = r8;
                                            if (i2 == 1) {
                                                r7 = r13;
                                            } else {
                                                if (r8 == 0) {
                                                    r8 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                }
                                                if (r7 != 0) {
                                                    r8.ᲈᛵᲇᛶ(r7);
                                                    r7 = 0;
                                                }
                                                r8.ᲈᛵᲇᛶ(r13);
                                            }
                                        }
                                        r13 = r13.ᛷᲈᛸᲀ;
                                        r7 = r7;
                                        r8 = r8;
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                r7 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r8);
                            }
                        }
                        r5 = r5.ᛷᲈᛸᲀ;
                    }
                }
            }
            ᛴᛵᲈᛷ.ᲈᛵᲇᛶ(r0, r4);
        }
    }

    public void ᛲᛸᛱᛷ() {
        this.ᛵᲇᛴᲇ = ᛸᛸᛶᲈ(this.ᲈᛶᛱᛳ);
        ᛲᛶᲀᲀ();
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public void ᛳᛵᲀᛶ() {
        this.ᛵᲇᛴᲇ = this.ᲈᛶᛱᛳ;
        ᛲᛶᲀᲀ();
    }

    @Override // yyds.ᛵᛵᛵ
    public final Object ᛶᛲᲁᲀ() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public void ᛶᛵᛵᛷ() {
        ᛴᛵᲈᛷ.ᛶᛱᛳᛸ(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new ᛸᛲᲁᲀ((Object) this, (byte) 15));
        ᛲᛸᛱᛷ();
    }

    public abstract ᛸᛵᲈᲇ ᛸᛸᛶᲈ(ᛸᛵᲈᲇ r1);
}

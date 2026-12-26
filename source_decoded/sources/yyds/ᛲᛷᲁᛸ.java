package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛷᲁᛸ implements ᲁᛲᛱᛱ {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r7v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // yyds.ᲁᛲᛱᛱ
    public final boolean ᛲᛲᛸᲈ(ᲁᛱᛵᲁ r7) {
        ?? r0 = 0;
        while (true) {
            int i = 0;
            if (r7 == 0) {
                return false;
            }
            if (r7 instanceof ᲈᲇᛷᛳ) {
                if (((ᲈᲇᛷᛳ) r7).ᛳᛱᲈᛳ()) {
                    return true;
                }
            } else if ((r7.ᲁᲈᲁᛶ & 16) != 0 && (r7 instanceof ᛵᛶᛴ)) {
                ᲁᛱᛵᲁ r2 = ((ᛵᛶᛴ) r7).ᛵᲇᛴᲇ;
                r0 = r0;
                r7 = r7;
                while (r2 != null) {
                    if ((r2.ᲁᲈᲁᛶ & 16) != 0) {
                        i++;
                        r0 = r0;
                        if (i == 1) {
                            r7 = r2;
                        } else {
                            if (r0 == 0) {
                                r0 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                            }
                            if (r7 != 0) {
                                r0.ᲈᛵᲇᛶ(r7);
                                r7 = 0;
                            }
                            r0.ᲈᛵᲇᛶ(r2);
                        }
                    }
                    r2 = r2.ᛷᲈᛸᲀ;
                    r0 = r0;
                    r7 = r7;
                }
                if (i != 1) {
                }
            }
            r7 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r0);
        }
    }

    @Override // yyds.ᲁᛲᛱᛱ
    public final boolean ᛷᲈᛸᲀ(ᲀᛷᲈᲁ r1) {
        return true;
    }

    @Override // yyds.ᲁᛲᛱᛱ
    public final void ᲁᲈᲁᛶ(ᲀᛷᲈᲁ r1, long j, ᛷᛶᛱᲁ r4, int i, boolean z) {
        r1.ᛶᛱᛳᛸ(j, r4, i, z);
    }

    @Override // yyds.ᲁᛲᛱᛱ
    public final int ᲇᛸᛵᛶ() {
        return 16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [yyds.ᲁᛱᛵᲁ] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [yyds.ᛵᲈᛴᛳ] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // yyds.ᲁᛲᛱᛱ
    public final boolean ᲈᛵᲇᛶ(ᛷᛶᛱᲁ r9, ᲀᛷᲈᲁ r10) {
        ᛴᛶᛴᲀ r8 = (ᛴᛶᛴᲀ) r10.ᛶᲈᛸ.ᛸᛳᛱᛷ;
        r8.getClass();
        ᲁᛱᛵᲁ r11 = r8.ᛴᲀᛵᲈ(ᛵᛵᲁᲇ.ᛴᛱᛲᛵ(16));
        if (r11 != null && r11.ᲁᛵᲀᛵ) {
            if (!r11.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitLocalDescendants called on an unattached node");
            }
            ᲁᛱᛵᲁ r12 = r11.ᛴᛱᛲᛵ;
            if ((r12.ᛸᛳᛱᛷ & 16) != 0) {
                while (r12 != null) {
                    if ((r12.ᲁᲈᲁᛶ & 16) != 0) {
                        ?? r2 = r12;
                        ?? r3 = 0;
                        while (r2 != 0) {
                            if (r2 instanceof ᲈᲇᛷᛳ) {
                                if (((ᲈᲇᛷᛳ) r2).ᲀᲈᛳᲁ()) {
                                    r9.ᲁᲈᲁᛶ = r9.ᛴᛱᛲᛵ.ᲈᛵᲇᛶ - 1;
                                    return true;
                                }
                            } else if ((r2.ᲁᲈᲁᛶ & 16) != 0 && (r2 instanceof ᛵᛶᛴ)) {
                                ᲁᛱᛵᲁ r4 = ((ᛵᛶᛴ) r2).ᛵᲇᛴᲇ;
                                int i = 0;
                                r2 = r2;
                                r3 = r3;
                                while (r4 != null) {
                                    if ((r4.ᲁᲈᲁᛶ & 16) != 0) {
                                        i++;
                                        r3 = r3;
                                        if (i == 1) {
                                            r2 = r4;
                                        } else {
                                            if (r3 == 0) {
                                                r3 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                            }
                                            if (r2 != 0) {
                                                r3.ᲈᛵᲇᛶ(r2);
                                                r2 = 0;
                                            }
                                            r3.ᲈᛵᲇᛶ(r4);
                                        }
                                    }
                                    r4 = r4.ᛷᲈᛸᲀ;
                                    r2 = r2;
                                    r3 = r3;
                                }
                                if (i != 1) {
                                }
                            }
                            r2 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r3);
                        }
                    }
                    r12 = r12.ᛷᲈᛸᲀ;
                }
            }
        }
        return false;
    }
}

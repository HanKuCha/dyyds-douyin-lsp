package yyds;

import android.os.Trace;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᛳᛷ extends ᲁᛱᛵᲁ implements ᲇᛲᛴᲈ, ᛶᛴᛷᛳ, ᲇᛳᛵᛲ, ᲇᛱᛶ, ᛳᲈᲀᛳ {
    public boolean ᛵᲇᛴᲇ;
    public boolean ᛸᛴᲈᛳ;
    public final byte ᲈᛴᛱᲇ;
    public final ᛶᲀᲇᲁ ᲈᛶᛱᛳ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛴᛵᛳᛷ(int i, int i2, ᲀᛷᛳᛲ r3) {
        this.ᲈᛶᛱᛳ = (i2 & 4) != 0 ? null : r3;
        this.ᲈᛴᛱᲇ = i;
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛱᲀᛲᲀ() {
        if (ᛷᛵᲈᛱ().ᛶᛴᛵᲁ()) {
            ((ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getFocusOwner()).ᲈᛵᲇᛶ(8, true, true);
        }
    }

    public final ᲁᛵᛲᲀ ᛲᛶᲀᲀ() {
        boolean z;
        ᛶᛸᲁᛳ r5;
        ᲁᛵᛲᲀ r0 = new ᲁᛵᛲᲀ();
        r0.ᛶᛴᛵᲁ = true;
        ᛳᛳᲁᛵ r2 = ᛳᛳᲁᛵ.ᲈᛵᲇᛶ;
        r0.ᲈᛵᲇᛶ = r2;
        r0.ᲇᛲᛲᛳ = r2;
        r0.ᛸᛲᛵᲁ = r2;
        r0.ᲇᛸᛵᛶ = r2;
        r0.ᛴᛱᛲᛵ = r2;
        r0.ᛲᛲᛸᲈ = r2;
        r0.ᲁᲈᲁᛶ = r2;
        r0.ᛸᛳᛱᛷ = r2;
        r0.ᲀᛵᛵᲁ = ᲀᛷᛱᲁ.ᛶᛱᛳᛸ;
        r0.ᛷᲈᛸᲀ = ᲀᛷᛱᲁ.ᲇᲈᛷᲈ;
        r0.ᲁᲈᛳᛸ = ᛴᛶᛲᲀ.ᲁᛱᲇᛳ;
        byte b = this.ᲈᛴᛱᲇ;
        if (b == 1) {
            z = true;
        } else if (b == 0) {
            z = !(((ᛶᛶᛵᛷ) ((ᲈᛵᛱ) ((ᛱᛱᛶᲁ) ᛶᛵᲈ.ᛲᛲᛸᲈ(this, ᛶᛲᲈᲇ.ᛶᛲᲁᲀ))).ᛶᛴᛵᲁ.getValue()).ᛶᛴᛵᲁ == 1);
        } else {
            if (b != 2) {
                ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("Unknown Focusability");
                return null;
            }
            z = false;
        }
        r0.ᛶᛴᛵᲁ = z;
        ᲁᛱᛵᲁ r3 = this.ᛴᛱᛲᛵ;
        if (!r3.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
        }
        ᲁᛱᛵᲁ r6 = this.ᛴᛱᛲᛵ;
        ᲀᛷᲈᲁ r11 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this);
        loop0: while (r11 != null) {
            if ((((ᲁᛱᛵᲁ) r11.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 3072) != 0) {
                while (r6 != null) {
                    int i = r6.ᲁᲈᲁᛶ;
                    if ((i & 3072) != 0) {
                        if (r6 != r3 && (i & 1024) != 0) {
                            break loop0;
                        }
                        if ((i & 2048) != 0) {
                            ᛵᲈᛴᛳ r7 = null;
                            ᲁᛱᛵᲁ r8 = r6;
                            while (r8 != null) {
                                if (r8 instanceof ᲀᛶᛸᛶ) {
                                    ᛸᲇᛲᛴ r12 = ((ᲀᛶᛸᛶ) r8).ᲈᛶᛱᛳ;
                                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("applyFocusProperties called on wrong node");
                                    r12.getClass();
                                    ᛱᛶᲁᛸ.ᛸᛲᛵᲁ();
                                    return null;
                                }
                                if ((r8.ᲁᲈᲁᛶ & 2048) != 0 && (r8 instanceof ᛵᛶᛴ)) {
                                    int i2 = 0;
                                    for (ᲁᛱᛵᲁ r9 = ((ᛵᛶᛴ) r8).ᛵᲇᛴᲇ; r9 != null; r9 = r9.ᛷᲈᛸᲀ) {
                                        if ((r9.ᲁᲈᲁᛶ & 2048) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                r8 = r9;
                                            } else {
                                                if (r7 == null) {
                                                    r7 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                }
                                                if (r8 != null) {
                                                    r7.ᲈᛵᲇᛶ(r8);
                                                    r8 = null;
                                                }
                                                r7.ᲈᛵᲇᛶ(r9);
                                            }
                                        }
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                r8 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r7);
                            }
                        } else {
                            continue;
                        }
                    }
                    r6 = r6.ᲀᛵᛵᲁ;
                }
            }
            r11 = r11.ᛸᛳᛶᲁ();
            r6 = (r11 == null || (r5 = r11.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r5.ᲀᛵᛵᲁ;
        }
        return r0;
    }

    public final void ᛲᛸᛱᛷ(ᲇᛸᲇᲁ r10, ᲇᛸᲇᲁ r11) {
        ᛶᛸᲁᛳ r12;
        ᛶᲀᲇᲁ r2;
        ᲇᛴᲀᲈ r0 = (ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getFocusOwner();
        ᛴᛵᛳᛷ r1 = r0.ᛴᛱᛲᛵ();
        if (!r10.equals(r11) && (r2 = this.ᲈᛶᛱᛳ) != null) {
            r2.ᛴᛱᛲᛵ(r10, r11);
        }
        ᲁᛱᛵᲁ r13 = this.ᛴᛱᛲᛵ;
        if (!r13.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
        }
        ᲁᛱᛵᲁ r14 = this.ᛴᛱᛲᛵ;
        ᲀᛷᲈᲁ r9 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this);
        while (r9 != null) {
            if ((((ᲁᛱᛵᲁ) r9.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 5120) != 0) {
                while (r14 != null) {
                    int i = r14.ᲁᲈᲁᛶ;
                    if ((i & 5120) != 0) {
                        if (r14 != r13 && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            ᲁᛱᛵᲁ r3 = r14;
                            ᛵᲈᛴᛳ r4 = null;
                            while (r3 != null) {
                                if (r3 instanceof ᲀᛶᛸᛶ) {
                                    ᲀᛶᛸᛶ r5 = (ᲀᛶᛸᛶ) r3;
                                    if (r1 == r0.ᛴᛱᛲᛵ()) {
                                        r5.ᛲᛸᛱᛷ();
                                        throw null;
                                    }
                                } else if ((r3.ᲁᲈᲁᛶ & 4096) != 0 && (r3 instanceof ᛵᛶᛴ)) {
                                    int i2 = 0;
                                    for (ᲁᛱᛵᲁ r6 = ((ᛵᛶᛴ) r3).ᛵᲇᛴᲇ; r6 != null; r6 = r6.ᛷᲈᛸᲀ) {
                                        if ((r6.ᲁᲈᲁᛶ & 4096) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                r3 = r6;
                                            } else {
                                                if (r4 == null) {
                                                    r4 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                }
                                                if (r3 != null) {
                                                    r4.ᲈᛵᲇᛶ(r3);
                                                    r3 = null;
                                                }
                                                r4.ᲈᛵᲇᛶ(r6);
                                            }
                                        }
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                r3 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r4);
                            }
                        } else {
                            continue;
                        }
                    }
                    r14 = r14.ᲀᛵᛵᲁ;
                }
            }
            r9 = r9.ᛸᛳᛶᲁ();
            r14 = (r9 == null || (r12 = r9.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r12.ᲀᛵᛵᲁ;
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛳᛵᲀᛶ() {
        int iOrdinal = ᛷᛵᲈᛱ().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getFocusOwner();
                ᛷᛴᛱᲀ.ᲁᲈᛳᛸ(this);
                return;
            } else if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return;
                }
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return;
            }
        }
        ᲇᛴᲀᲈ r3 = (ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getFocusOwner();
        r3.ᲈᛵᲇᛶ(8, true, false);
        ((ᲁᛶᲇᛴ) r3.ᲀᛵᛵᲁ).ᛶᛴᛵᲁ();
    }

    public final ᲇᛸᲇᲁ ᛷᛵᲈᛱ() {
        ᛴᛵᛳᛷ r0;
        ᛶᛸᲁᛳ r1;
        if (this.ᲁᛵᲀᛵ && (r0 = ((ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getFocusOwner()).ᛴᛱᛲᛵ()) != null) {
            if (this == r0) {
                return ᲇᛸᲇᲁ.ᛴᛱᛲᛵ;
            }
            if (r0.ᲁᛵᲀᛵ) {
                if (!r0.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                }
                ᲁᛱᛵᲁ r2 = r0.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
                ᲀᛷᲈᲁ r3 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r0);
                while (r3 != null) {
                    if ((((ᲁᛱᛵᲁ) r3.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 1024) != 0) {
                        while (r2 != null) {
                            if ((r2.ᲁᲈᲁᛶ & 1024) != 0) {
                                ᲁᛱᛵᲁ r4 = r2;
                                ᛵᲈᛴᛳ r5 = null;
                                while (r4 != null) {
                                    if (r4 instanceof ᛴᛵᛳᛷ) {
                                        if (this == ((ᛴᛵᛳᛷ) r4)) {
                                            return ᲇᛸᲇᲁ.ᛲᛲᛸᲈ;
                                        }
                                    } else if ((r4.ᲁᲈᲁᛶ & 1024) != 0 && (r4 instanceof ᛵᛶᛴ)) {
                                        int i = 0;
                                        for (ᲁᛱᛵᲁ r6 = ((ᛵᛶᛴ) r4).ᛵᲇᛴᲇ; r6 != null; r6 = r6.ᛷᲈᛸᲀ) {
                                            if ((r6.ᲁᲈᲁᛶ & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    r4 = r6;
                                                } else {
                                                    if (r5 == null) {
                                                        r5 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                    }
                                                    if (r4 != null) {
                                                        r5.ᲈᛵᲇᛶ(r4);
                                                        r4 = null;
                                                    }
                                                    r5.ᲈᛵᲇᛶ(r6);
                                                }
                                            }
                                        }
                                        if (i != 1) {
                                        }
                                    }
                                    r4 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r5);
                                }
                            }
                            r2 = r2.ᲀᛵᛵᲁ;
                        }
                    }
                    r3 = r3.ᛸᛳᛶᲁ();
                    r2 = (r3 == null || (r1 = r3.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r1.ᲀᛵᛵᲁ;
                }
            }
        }
        return ᲇᛸᲇᲁ.ᲁᲈᲁᛶ;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01c4 A[PHI: r16
  0x01c4: PHI (r16v2 yyds.ᛵᲈᛴᛳ) = (r16v1 yyds.ᛵᲈᛴᛳ), (r16v1 yyds.ᛵᲈᛴᛳ), (r16v1 yyds.ᛵᲈᛴᛳ), (r16v4 yyds.ᛵᲈᛴᛳ) binds: [B:95:0x0178, B:97:0x017e, B:99:0x0182, B:116:0x01be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x0250  */
    /* JADX WARN: Code duplicated, block: B:157:0x0257 A[ADDED_TO_REGION, LOOP:9: B:157:0x0257->B:163:0x0268, LOOP_START, PHI: r14
  0x0257: PHI (r14v3 int) = (r14v2 int), (r14v4 int) binds: [B:156:0x0255, B:163:0x0268] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:158:0x0259  */
    /* JADX WARN: Code duplicated, block: B:160:0x0263 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x0265  */
    /* JADX WARN: Code duplicated, block: B:162:0x0267  */
    /* JADX WARN: Code duplicated, block: B:164:0x026e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0274  */
    /* JADX WARN: Code duplicated, block: B:170:0x0280 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:207:0x027d A[SYNTHETIC] */
    public final boolean ᛸᛸᛶᲈ() {
        ᛵᲈᛴᛳ r11;
        int i;
        ᛴᛵᛳᛷ r5;
        ᲇᛸᲇᲁ r8;
        ᛶᛸᲁᛳ r1;
        boolean z;
        ᛶᛸᲁᛳ r3;
        int i2 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(ᛸᲁᛴᛵ.ᛱᛸᛷᛸ(this));
        if (i2 == 0) {
            ᲇᛴᲀᲈ r2 = (ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getFocusOwner();
            ᛴᛵᛳᛷ r6 = r2.ᛴᛱᛲᛵ();
            ᲇᛸᲇᲁ r7 = ᛷᛵᲈᛱ();
            if (r6 == this) {
                ᛲᛸᛱᛷ(r7, r7);
                return true;
            }
            if (r6 != null) {
                r11 = new ᛵᲈᛴᛳ(new ᛴᛵᛳᛷ[16]);
                if (!r6.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                    ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
                }
                ᲁᛱᛵᲁ r12 = r6.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
                ᲀᛷᲈᲁ r13 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(r6);
                while (r13 != null) {
                    if ((((ᲁᛱᛵᲁ) r13.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 1024) != 0) {
                        while (r12 != null) {
                            if ((r12.ᲁᲈᲁᛶ & 1024) != 0) {
                                ᲁᛱᛵᲁ r14 = r12;
                                ᛵᲈᛴᛳ r15 = null;
                                while (r14 != null) {
                                    if (r14 instanceof ᛴᛵᛳᛷ) {
                                        r11.ᲈᛵᲇᛶ((ᛴᛵᛳᛷ) r14);
                                    } else if ((r14.ᲁᲈᲁᛶ & 1024) != 0 && (r14 instanceof ᛵᛶᛴ)) {
                                        int i3 = 0;
                                        for (ᲁᛱᛵᲁ r10 = ((ᛵᛶᛴ) r14).ᛵᲇᛴᲇ; r10 != null; r10 = r10.ᛷᲈᛸᲀ) {
                                            if ((r10.ᲁᲈᲁᛶ & 1024) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    r14 = r10;
                                                } else {
                                                    if (r15 == null) {
                                                        r15 = new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]);
                                                    }
                                                    if (r14 != null) {
                                                        r15.ᲈᛵᲇᛶ(r14);
                                                        r14 = null;
                                                    }
                                                    r15.ᲈᛵᲇᛶ(r10);
                                                }
                                            }
                                        }
                                        if (i3 != 1) {
                                        }
                                    }
                                    r14 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r15);
                                }
                            }
                            r12 = r12.ᲀᛵᛵᲁ;
                        }
                    }
                    r13 = r13.ᛸᛳᛶᲁ();
                    r12 = (r13 == null || (r3 = r13.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r3.ᲀᛵᛵᲁ;
                }
            } else if (((ᲈᛲᛵᛷ) ((ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getFocusOwner()).ᛲᛲᛸᲈ).ᛲᲀᛳᛶ()) {
                r11 = null;
            }
            Object[] objArr = new ᛴᛵᛳᛷ[16];
            Object[] objArr2 = new ᛴᛵᛳᛷ[16];
            if (!this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
                ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
            }
            ᲁᛱᛵᲁ r9 = this.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
            ᲀᛷᲈᲁ r16 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this);
            int i4 = 0;
            int i5 = 0;
            boolean z2 = true;
            while (r16 != null) {
                if ((((ᲁᛱᛵᲁ) r16.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 1024) != 0) {
                    while (r9 != null) {
                        if ((r9.ᲁᲈᲁᛶ & 1024) != 0) {
                            ᲁᛱᛵᲁ r17 = r9;
                            ᛵᲈᛴᛳ r18 = null;
                            while (r17 != null) {
                                if (r17 instanceof ᛴᛵᛳᛷ) {
                                    ᛴᛵᛳᛷ r19 = (ᛴᛵᛳᛷ) r17;
                                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r11 != null ? Boolean.valueOf(r11.ᲀᛵᛵᲁ(r19)) : null, Boolean.TRUE)) {
                                        int i6 = i4 + 1;
                                        if (objArr.length < i6) {
                                            int length = objArr.length;
                                            Object[] objArr3 = new Object[Math.max(i6, length << 1)];
                                            System.arraycopy(objArr, 0, objArr3, 0, length);
                                            objArr = objArr3;
                                        }
                                        objArr[i4] = r19;
                                        i4 = i6;
                                    } else {
                                        r2 = r2;
                                        int i7 = i5 + 1;
                                        if (objArr2.length < i7) {
                                            int length2 = objArr2.length;
                                            Object[] objArr4 = new Object[Math.max(i7, length2 << 1)];
                                            System.arraycopy(objArr2, 0, objArr4, 0, length2);
                                            objArr2 = objArr4;
                                        }
                                        objArr2[i5] = r19;
                                        i5 = i7;
                                    }
                                    if (r19 == r6) {
                                        z2 = false;
                                    }
                                    z = false;
                                } else {
                                    r2 = r2;
                                    z = true;
                                }
                                if (z && (r17.ᲁᲈᲁᛶ & 1024) != 0 && (r17 instanceof ᛵᛶᛴ)) {
                                    int i8 = 0;
                                    for (ᲁᛱᛵᲁ r4 = ((ᛵᛶᛴ) r17).ᛵᲇᛴᲇ; r4 != null; r4 = r4.ᛷᲈᛸᲀ) {
                                        if ((r4.ᲁᲈᲁᛶ & 1024) != 0) {
                                            int i9 = i8 + 1;
                                            if (i9 == 1) {
                                                r17 = r4;
                                                i9 = i9;
                                            } else {
                                                ᛵᲈᛴᛳ r20 = r18 == null ? new ᛵᲈᛴᛳ(new ᲁᛱᛵᲁ[16]) : r18;
                                                if (r17 != null) {
                                                    r20.ᲈᛵᲇᛶ(r17);
                                                    r17 = null;
                                                }
                                                r20.ᲈᛵᲇᛶ(r4);
                                                r18 = r20;
                                            }
                                            i8 = i9;
                                        }
                                    }
                                    if (i8 != 1) {
                                        r17 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r18);
                                    }
                                } else {
                                    r17 = ᛴᛵᲈᛷ.ᛷᲈᛸᲀ(r18);
                                }
                                r2 = r2;
                            }
                        }
                        r9 = r9.ᲀᛵᛵᲁ;
                        r2 = r2;
                    }
                }
                ᲇᛴᲀᲈ r21 = r2;
                r16 = r16.ᛸᛳᛶᲁ();
                r9 = (r16 == null || (r1 = r16.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r1.ᲀᛵᛵᲁ;
                r2 = r21;
            }
            ᲇᛴᲀᲈ r22 = r2;
            if (!z2 || r6 == null || ᛸᲁᛴᛵ.ᲇᛸᛵᛶ(r6, false)) {
                ᛲᲈᛴᛵ.ᛶᛲᲁᲀ(this, new ᛸᲇᛷᛶ((Object) this, (byte) 5));
                int iOrdinal = ᛷᛵᲈᛱ().ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        ((ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getFocusOwner()).ᲁᲈᲁᛶ(this);
                    } else if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                            return false;
                        }
                        ((ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getFocusOwner()).ᲁᲈᲁᛶ(this);
                    }
                }
                ᲇᛸᲇᲁ r23 = ᲇᛸᲇᲁ.ᲁᲈᲁᛶ;
                ᲇᛸᲇᲁ r24 = ᲇᛸᲇᲁ.ᛴᛱᛲᛵ;
                if (z2 && r6 != null) {
                    r6.ᛲᛸᛱᛷ(r24, r23);
                }
                ᲇᛸᲇᲁ r25 = ᲇᛸᲇᲁ.ᛲᛲᛸᲈ;
                if (r11 != null) {
                    int i10 = r11.ᲁᲈᲁᛶ - 1;
                    Object[] objArr5 = r11.ᛴᛱᛲᛵ;
                    if (i10 < objArr5.length) {
                        while (i10 >= 0) {
                            ᛴᛵᛳᛷ r26 = (ᛴᛵᛳᛷ) objArr5[i10];
                            if (r22.ᛴᛱᛲᛵ() == this) {
                                r26.ᛲᛸᛱᛷ(r25, r23);
                                i10--;
                            }
                        }
                        i = i5 - 1;
                        if (i < objArr2.length) {
                            while (i >= 0) {
                                r5 = (ᛴᛵᛳᛷ) objArr2[i];
                                if (r22.ᛴᛱᛲᛵ() == this) {
                                    if (r5 == r6) {
                                        r8 = r24;
                                    } else {
                                        r8 = r23;
                                    }
                                    r5.ᛲᛸᛱᛷ(r8, r25);
                                    i--;
                                }
                            }
                            if (r22.ᛴᛱᛲᛵ() == this) {
                                ᛲᛸᛱᛷ(r7, r24);
                                if (r22.ᛴᛱᛲᛵ() != this) {
                                    return true;
                                }
                            }
                        } else if (r22.ᛴᛱᛲᛵ() == this) {
                            ᛲᛸᛱᛷ(r7, r24);
                            if (r22.ᛴᛱᛲᛵ() != this) {
                                return true;
                            }
                        }
                    } else {
                        i = i5 - 1;
                        if (i < objArr2.length) {
                            while (i >= 0) {
                                r5 = (ᛴᛵᛳᛷ) objArr2[i];
                                if (r22.ᛴᛱᛲᛵ() == this) {
                                    if (r5 == r6) {
                                        r8 = r24;
                                    } else {
                                        r8 = r23;
                                    }
                                    r5.ᛲᛸᛱᛷ(r8, r25);
                                    i--;
                                }
                            }
                            if (r22.ᛴᛱᛲᛵ() == this) {
                                ᛲᛸᛱᛷ(r7, r24);
                                if (r22.ᛴᛱᛲᛵ() != this) {
                                    return true;
                                }
                            }
                        } else if (r22.ᛴᛱᛲᛵ() == this) {
                            ᛲᛸᛱᛷ(r7, r24);
                            if (r22.ᛴᛱᛲᛵ() != this) {
                                return true;
                            }
                        }
                    }
                } else {
                    i = i5 - 1;
                    if (i < objArr2.length) {
                        while (i >= 0) {
                            r5 = (ᛴᛵᛳᛷ) objArr2[i];
                            if (r22.ᛴᛱᛲᛵ() == this) {
                                if (r5 == r6) {
                                    r8 = r24;
                                } else {
                                    r8 = r23;
                                }
                                r5.ᛲᛸᛱᛷ(r8, r25);
                                i--;
                            }
                        }
                        if (r22.ᛴᛱᛲᛵ() == this) {
                            ᛲᛸᛱᛷ(r7, r24);
                            if (r22.ᛴᛱᛲᛵ() != this) {
                                return true;
                            }
                        }
                    } else if (r22.ᛴᛱᛲᛵ() == this) {
                        ᛲᛸᛱᛷ(r7, r24);
                        if (r22.ᛴᛱᛲᛵ() != this) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                return true;
            }
            if (i2 != 3) {
                ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                return false;
            }
        }
        return false;
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final boolean ᛸᲀᲇᛲ() {
        return false;
    }

    public final void ᲇᲀᛵᛴ() {
        ᛶᛸᲁᛳ r0;
        Object obj;
        if (!this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ) {
            ᛶᛵᲈᛵ.ᲈᛵᲇᛶ("visitAncestors called on an unattached node");
        }
        ᲁᛱᛵᲁ r1 = this.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ;
        ᲀᛷᲈᲁ r6 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this);
        while (r6 != null) {
            if ((((ᲁᛱᛵᲁ) r6.ᛶᲈᛸ.ᛷᲈᛸᲀ).ᛸᛳᛱᛷ & 8388640) != 0) {
                while (r1 != null) {
                    int i = r1.ᲁᲈᲁᛶ;
                    if ((i & 8388640) != 0) {
                        if ((8388608 & i) != 0) {
                            if (r1 instanceof ᛵᛶᛴ) {
                                for (ᲁᛱᛵᲁ r7 = ((ᛵᛶᛴ) r1).ᛵᲇᛴᲇ; r7 != null; r7 = r7.ᛷᲈᛸᲀ) {
                                }
                                return;
                            }
                            return;
                        }
                        if ((i & 32) != 0) {
                            if (r1 instanceof ᲇᛱᛶ) {
                                obj = r1;
                            } else if (r1 instanceof ᛵᛶᛴ) {
                                obj = null;
                                for (ᲁᛱᛵᲁ r2 = ((ᛵᛶᛴ) r1).ᛵᲇᛴᲇ; r2 != null; r2 = r2.ᛷᲈᛸᲀ) {
                                    if (r2 instanceof ᲇᛱᛶ) {
                                        obj = r2;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            ᲇᛱᛶ r4 = (ᲇᛱᛶ) obj;
                            if (r4 != null) {
                                r4.ᛲᛲᛸᲈ();
                            }
                        }
                    }
                    r1 = r1.ᲀᛵᛵᲁ;
                }
            }
            r6 = r6.ᛸᛳᛶᲁ();
            r1 = (r6 == null || (r0 = r6.ᛶᲈᛸ) == null) ? null : (ᛸᲈᛸᛶ) r0.ᲀᛵᛵᲁ;
        }
    }

    @Override // yyds.ᲇᛳᛵᛲ
    public final void ᲇᲈᛷᲈ() {
        ᲈᲇᛱᲀ();
    }

    @Override // yyds.ᛶᛴᛷᛳ
    public final void ᲈᛴᛱᲇ(ᲇᲁᛴᛷ r1) {
    }

    public final boolean ᲈᛸᲇᛴ(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return ᛲᛶᲀᲀ().ᛶᛴᛵᲁ ? ᛸᛸᛶᲈ() : ᲈᛳᛷᛷ.ᛷᲈᛸᲀ(this, i, new ᛵᛵᲁᲁ(i));
        } finally {
            Trace.endSection();
        }
    }

    public final void ᲈᲇᛱᲀ() {
        int iOrdinal = ᛷᛵᲈᛱ().ordinal();
        byte b = 2;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    ᛶᲀᲁᛲ.ᲈᛵᲇᛶ();
                    return;
                }
                return;
            }
        }
        ᛶᲀᛳᛲ r0 = new ᛶᲀᛳᛲ();
        ᛲᲈᛴᛵ.ᛶᛲᲁᲀ(this, new ᲁᲁᛷᛶ(r0, this, b));
        Object obj = r0.ᛴᛱᛲᛵ;
        if ((obj == null ? null : (ᲁᛵᛲᲀ) obj).ᛶᛴᛵᲁ) {
            return;
        }
        ((ᲇᛴᲀᲈ) ᛴᛵᲈᛷ.ᲇᲈᛱᛵ(this).getFocusOwner()).ᲈᛵᲇᛶ(8, true, true);
    }
}

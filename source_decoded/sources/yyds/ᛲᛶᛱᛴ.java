package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛶᛱᛴ extends ᛳᛳᲀᛵ {
    public final boolean ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public final String ᛶᛴᛵᲁ;
    public final boolean ᛸᛲᛵᲁ;
    public final ᲈᲁᛶ ᲇᛲᛲᛳ;
    public final boolean ᲇᛸᛵᛶ;
    public final ᛵᛶᲀᛶ ᲈᛵᲇᛶ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛲᛶᛱᛴ(String str, ᛵᛶᲀᛶ r2, ᲈᲁᛶ r3, int i, boolean z, int i2, int i3) {
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = i;
        this.ᲇᛸᛵᛶ = z;
        this.ᛴᛱᛲᛵ = i2;
        this.ᛲᛲᛸᲈ = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᛶᛱᛴ)) {
            return false;
        }
        ᛲᛶᛱᛴ r3 = (ᛲᛶᛱᛴ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ && this.ᲇᛸᛵᛶ == r3.ᲇᛸᛵᛶ && this.ᛴᛱᛲᛵ == r3.ᛴᛱᛲᛵ && this.ᛲᛲᛸᲈ == r3.ᛲᛲᛸᲈ;
    }

    public final int hashCode() {
        return (((ᲁᛲᲀᛸ.ᲇᛲᛲᛳ(ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛸᛲᛵᲁ ? 1 : 0, (this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31, 31), 31, this.ᲇᛸᛵᛶ) + this.ᛴᛱᛲᛵ) * 31) + (this.ᛲᛲᛸᲈ ? 1 : 0)) * 31;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛵᛳᲁᛱ r0 = new ᛵᛳᲁᛱ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r0.ᛵᲇᛴᲇ = this.ᲈᛵᲇᛶ;
        r0.ᛸᛴᲈᛳ = this.ᲇᛲᛲᛳ;
        r0.ᲈᛴᛱᲇ = this.ᛸᛲᛵᲁ;
        r0.ᛶᛱᛳᛸ = this.ᲇᛸᛵᛶ;
        r0.ᲇᲈᛷᲈ = this.ᛴᛱᛲᛵ;
        r0.ᛳᲈᲁᛲ = this.ᛲᛲᛸᲈ;
        return r0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:36:0x0081  */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0087 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:43:0x008f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r18) {
        Object[] objArr;
        String str;
        String str2;
        Object[] objArr2;
        ᛵᛶᲀᛶ r7;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        int i2;
        boolean z4;
        boolean z5;
        ᲈᲁᛶ r5;
        ᲈᲁᛶ r8;
        boolean z6;
        boolean z7;
        ᛵᛳᲁᛱ r1 = (ᛵᛳᲁᛱ) r18;
        r1.getClass();
        ᛵᛶᲀᛶ r2 = r1.ᛵᲇᛴᲇ;
        boolean z8 = false;
        boolean z9 = true;
        ᛵᛶᲀᛶ r6 = this.ᲈᛵᲇᛶ;
        if (r6 != r2) {
            if (!r6.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r2.ᛶᛴᛵᲁ)) {
                objArr = true;
            }
            str = r1.ᲈᛶᛱᛳ;
            str2 = this.ᛶᛴᛵᲁ;
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, str2)) {
                objArr2 = false;
            } else {
                r1.ᲈᛶᛱᛳ = str2;
                r1.ᲇᛵᲀᛷ = null;
                objArr2 = true;
            }
            r7 = r1.ᛵᲇᛴᲇ;
            if (r7 != r6) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7.ᲈᛵᲇᛶ, r6.ᲈᛵᲇᛶ) && r7.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(r6.ᛶᛴᛵᲁ)) {
                }
                z = !z8;
                r1.ᛵᲇᛴᲇ = r6;
                z2 = r1.ᛳᲈᲁᛲ;
                z3 = this.ᛲᛲᛸᲈ;
                if (z2 != z3) {
                    r1.ᛳᲈᲁᛲ = z3;
                    z = true;
                }
                i = r1.ᲇᲈᛷᲈ;
                i2 = this.ᛴᛱᛲᛵ;
                if (i != i2) {
                    r1.ᲇᲈᛷᲈ = i2;
                    z = true;
                }
                z4 = r1.ᛶᛱᛳᛸ;
                z5 = this.ᲇᛸᛵᛶ;
                if (z4 != z5) {
                    r1.ᛶᛱᛳᛸ = z5;
                    z = true;
                }
                r5 = r1.ᛸᛴᲈᛳ;
                r8 = this.ᲇᛲᛲᛳ;
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5, r8)) {
                    r1.ᛸᛴᲈᛳ = r8;
                    z = true;
                }
                z6 = r1.ᲈᛴᛱᲇ;
                z7 = this.ᛸᛲᛵᲁ;
                if (z6 == z7) {
                    z9 = z;
                } else {
                    r1.ᲈᛴᛱᲇ = z7;
                }
                if (objArr == true || objArr2 != false || z9) {
                    r1.ᲇᲀᛴᛸ = null;
                }
                if (objArr2 == true || z9) {
                    r1.ᛸᛸᛶᲈ().ᲇᛲᛲᛳ(r1.ᲈᛶᛱᛳ, r1.ᛵᲇᛴᲇ, r1.ᛸᛴᲈᛳ, r1.ᲈᛴᛱᲇ ? 1 : 0, r1.ᛶᛱᛳᛸ, r1.ᲇᲈᛷᲈ, r1.ᛳᲈᲁᛲ ? 1 : 0);
                }
                if (r1.ᲁᛵᲀᛵ) {
                    if (objArr2 == true || (objArr != false && r1.ᛱᛸᛷᛸ != null)) {
                        ᛳᛱᛶᛸ.ᛵᛷᛶ(r1);
                    }
                    if (objArr2 == true || z9) {
                        ᛶᛵᲈ.ᛸᛳᛶᲁ(r1);
                        ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r1);
                    }
                    if (objArr == true) {
                        ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r1);
                    }
                }
            }
            r7.getClass();
            z8 = true;
            z = !z8;
            r1.ᛵᲇᛴᲇ = r6;
            z2 = r1.ᛳᲈᲁᛲ;
            z3 = this.ᛲᛲᛸᲈ;
            if (z2 != z3) {
                r1.ᛳᲈᲁᛲ = z3;
                z = true;
            }
            i = r1.ᲇᲈᛷᲈ;
            i2 = this.ᛴᛱᛲᛵ;
            if (i != i2) {
                r1.ᲇᲈᛷᲈ = i2;
                z = true;
            }
            z4 = r1.ᛶᛱᛳᛸ;
            z5 = this.ᲇᛸᛵᛶ;
            if (z4 != z5) {
                r1.ᛶᛱᛳᛸ = z5;
                z = true;
            }
            r5 = r1.ᛸᛴᲈᛳ;
            r8 = this.ᲇᛲᛲᛳ;
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5, r8)) {
                r1.ᛸᛴᲈᛳ = r8;
                z = true;
            }
            z6 = r1.ᲈᛴᛱᲇ;
            z7 = this.ᛸᛲᛵᲁ;
            if (z6 == z7) {
                z9 = z;
            } else {
                r1.ᲈᛴᛱᲇ = z7;
            }
            if (objArr == true) {
                r1.ᲇᲀᛴᛸ = null;
            } else {
                r1.ᲇᲀᛴᛸ = null;
            }
            if (objArr2 == true) {
                r1.ᛸᛸᛶᲈ().ᲇᛲᛲᛳ(r1.ᲈᛶᛱᛳ, r1.ᛵᲇᛴᲇ, r1.ᛸᛴᲈᛳ, r1.ᲈᛴᛱᲇ ? 1 : 0, r1.ᛶᛱᛳᛸ, r1.ᲇᲈᛷᲈ, r1.ᛳᲈᲁᛲ ? 1 : 0);
            } else {
                r1.ᛸᛸᛶᲈ().ᲇᛲᛲᛳ(r1.ᲈᛶᛱᛳ, r1.ᛵᲇᛴᲇ, r1.ᛸᛴᲈᛳ, r1.ᲈᛴᛱᲇ ? 1 : 0, r1.ᛶᛱᛳᛸ, r1.ᲇᲈᛷᲈ, r1.ᛳᲈᲁᛲ ? 1 : 0);
            }
            if (r1.ᲁᛵᲀᛵ) {
                if (objArr2 == true) {
                    ᛳᛱᛶᛸ.ᛵᛷᛶ(r1);
                } else {
                    ᛳᛱᛶᛸ.ᛵᛷᛶ(r1);
                }
                if (objArr2 == true) {
                    ᛶᛵᲈ.ᛸᛳᛶᲁ(r1);
                    ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r1);
                } else {
                    ᛶᛵᲈ.ᛸᛳᛶᲁ(r1);
                    ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r1);
                }
                if (objArr == true) {
                    ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r1);
                }
            }
        }
        r6.getClass();
        objArr = false;
        str = r1.ᲈᛶᛱᛳ;
        str2 = this.ᛶᛴᛵᲁ;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, str2)) {
            objArr2 = false;
        } else {
            r1.ᲈᛶᛱᛳ = str2;
            r1.ᲇᛵᲀᛷ = null;
            objArr2 = true;
        }
        r7 = r1.ᛵᲇᛴᲇ;
        if (r7 != r6) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7.ᲈᛵᲇᛶ, r6.ᲈᛵᲇᛶ)) {
            }
            z = !z8;
            r1.ᛵᲇᛴᲇ = r6;
            z2 = r1.ᛳᲈᲁᛲ;
            z3 = this.ᛲᛲᛸᲈ;
            if (z2 != z3) {
                r1.ᛳᲈᲁᛲ = z3;
                z = true;
            }
            i = r1.ᲇᲈᛷᲈ;
            i2 = this.ᛴᛱᛲᛵ;
            if (i != i2) {
                r1.ᲇᲈᛷᲈ = i2;
                z = true;
            }
            z4 = r1.ᛶᛱᛳᛸ;
            z5 = this.ᲇᛸᛵᛶ;
            if (z4 != z5) {
                r1.ᛶᛱᛳᛸ = z5;
                z = true;
            }
            r5 = r1.ᛸᛴᲈᛳ;
            r8 = this.ᲇᛲᛲᛳ;
            if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5, r8)) {
                r1.ᛸᛴᲈᛳ = r8;
                z = true;
            }
            z6 = r1.ᲈᛴᛱᲇ;
            z7 = this.ᛸᛲᛵᲁ;
            if (z6 == z7) {
                z9 = z;
            } else {
                r1.ᲈᛴᛱᲇ = z7;
            }
            if (objArr == true) {
                r1.ᲇᲀᛴᛸ = null;
            } else {
                r1.ᲇᲀᛴᛸ = null;
            }
            if (objArr2 == true) {
                r1.ᛸᛸᛶᲈ().ᲇᛲᛲᛳ(r1.ᲈᛶᛱᛳ, r1.ᛵᲇᛴᲇ, r1.ᛸᛴᲈᛳ, r1.ᲈᛴᛱᲇ ? 1 : 0, r1.ᛶᛱᛳᛸ, r1.ᲇᲈᛷᲈ, r1.ᛳᲈᲁᛲ ? 1 : 0);
            } else {
                r1.ᛸᛸᛶᲈ().ᲇᛲᛲᛳ(r1.ᲈᛶᛱᛳ, r1.ᛵᲇᛴᲇ, r1.ᛸᛴᲈᛳ, r1.ᲈᛴᛱᲇ ? 1 : 0, r1.ᛶᛱᛳᛸ, r1.ᲇᲈᛷᲈ, r1.ᛳᲈᲁᛲ ? 1 : 0);
            }
            if (r1.ᲁᛵᲀᛵ) {
                if (objArr2 == true) {
                    ᛳᛱᛶᛸ.ᛵᛷᛶ(r1);
                } else {
                    ᛳᛱᛶᛸ.ᛵᛷᛶ(r1);
                }
                if (objArr2 == true) {
                    ᛶᛵᲈ.ᛸᛳᛶᲁ(r1);
                    ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r1);
                } else {
                    ᛶᛵᲈ.ᛸᛳᛶᲁ(r1);
                    ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r1);
                }
                if (objArr == true) {
                    ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r1);
                }
            }
        }
        r7.getClass();
        z8 = true;
        z = !z8;
        r1.ᛵᲇᛴᲇ = r6;
        z2 = r1.ᛳᲈᲁᛲ;
        z3 = this.ᛲᛲᛸᲈ;
        if (z2 != z3) {
            r1.ᛳᲈᲁᛲ = z3;
            z = true;
        }
        i = r1.ᲇᲈᛷᲈ;
        i2 = this.ᛴᛱᛲᛵ;
        if (i != i2) {
            r1.ᲇᲈᛷᲈ = i2;
            z = true;
        }
        z4 = r1.ᛶᛱᛳᛸ;
        z5 = this.ᲇᛸᛵᛶ;
        if (z4 != z5) {
            r1.ᛶᛱᛳᛸ = z5;
            z = true;
        }
        r5 = r1.ᛸᛴᲈᛳ;
        r8 = this.ᲇᛲᛲᛳ;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5, r8)) {
            r1.ᛸᛴᲈᛳ = r8;
            z = true;
        }
        z6 = r1.ᲈᛴᛱᲇ;
        z7 = this.ᛸᛲᛵᲁ;
        if (z6 == z7) {
            z9 = z;
        } else {
            r1.ᲈᛴᛱᲇ = z7;
        }
        if (objArr == true) {
            r1.ᲇᲀᛴᛸ = null;
        } else {
            r1.ᲇᲀᛴᛸ = null;
        }
        if (objArr2 == true) {
            r1.ᛸᛸᛶᲈ().ᲇᛲᛲᛳ(r1.ᲈᛶᛱᛳ, r1.ᛵᲇᛴᲇ, r1.ᛸᛴᲈᛳ, r1.ᲈᛴᛱᲇ ? 1 : 0, r1.ᛶᛱᛳᛸ, r1.ᲇᲈᛷᲈ, r1.ᛳᲈᲁᛲ ? 1 : 0);
        } else {
            r1.ᛸᛸᛶᲈ().ᲇᛲᛲᛳ(r1.ᲈᛶᛱᛳ, r1.ᛵᲇᛴᲇ, r1.ᛸᛴᲈᛳ, r1.ᲈᛴᛱᲇ ? 1 : 0, r1.ᛶᛱᛳᛸ, r1.ᲇᲈᛷᲈ, r1.ᛳᲈᲁᛲ ? 1 : 0);
        }
        if (r1.ᲁᛵᲀᛵ) {
            if (objArr2 == true) {
                ᛳᛱᛶᛸ.ᛵᛷᛶ(r1);
            } else {
                ᛳᛱᛶᛸ.ᛵᛷᛶ(r1);
            }
            if (objArr2 == true) {
                ᛶᛵᲈ.ᛸᛳᛶᲁ(r1);
                ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r1);
            } else {
                ᛶᛵᲈ.ᛸᛳᛶᲁ(r1);
                ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r1);
            }
            if (objArr == true) {
                ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r1);
            }
        }
    }
}

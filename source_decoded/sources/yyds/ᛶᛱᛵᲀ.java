package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᛵᲀ {
    public final ᲇᲁᛴᛷ ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public boolean ᲇᛲᛲᛳ;
    public boolean ᲇᛸᛵᛶ;
    public boolean ᲈᛵᲇᛶ;
    public final ᛸᛱᛴᛸ ᛴᛱᛲᛵ = new ᛸᛱᛴᛸ();
    public final ᛸᲀᲁᲇ ᛲᛲᛸᲈ = new ᛸᲀᲁᲇ();
    public final ᛸᲀᛶᛷ ᲁᲈᲁᛶ = new ᛸᲀᛶᛷ(10);

    public ᛶᛱᛵᲀ(ᲇᲁᛴᛷ r2) {
        this.ᛶᛴᛵᲁ = r2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    public final void ᛶᛴᛵᲁ(long j, List list, boolean z) {
        ᛸᲀᛶᛷ r10;
        long[] jArr;
        ᛷᛶᲈᲀ r6;
        Object obj;
        Object obj2;
        int size = list.size();
        ᛸᲀᲁᲇ r4 = this.ᛲᛲᛸᲈ;
        ᛸᲀᲁᲇ r9 = r4;
        boolean z2 = true;
        int i = 0;
        while (true) {
            r10 = this.ᲁᲈᲁᛶ;
            if (i >= size) {
                break;
            }
            ᲁᛱᛵᲁ r12 = (ᲁᛱᛵᲁ) list.get(i);
            if (r12.ᲁᛵᲀᛵ) {
                r12.ᛸᛳᛶᲁ = new ᲁᲁᛷᛶ(this, r12, (byte) 3);
                if (z2) {
                    ᛵᲈᛴᛳ r13 = r9.ᛶᛴᛵᲁ;
                    Object[] objArr = r13.ᛴᛱᛲᛵ;
                    int i2 = r13.ᲁᲈᲁᛶ;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= i2) {
                            obj2 = null;
                            break;
                        }
                        obj2 = objArr[i3];
                        if (((ᛷᛶᲈᲀ) obj2).ᲇᛲᛲᛳ.equals(r12)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    r6 = (ᛷᛶᲈᲀ) obj2;
                    if (r6 != null) {
                        r6.ᛸᛳᛱᛷ = true;
                        r6.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(j);
                        if (z) {
                            Object obj3 = r10.ᛸᛲᛵᲁ(j);
                            if (obj3 == null) {
                                obj3 = new ᛸᛱᛴᛸ();
                                r10.ᛴᛱᛲᛵ(j, obj3);
                            }
                            ((ᛸᛱᛴᛸ) obj3).ᛶᛴᛵᲁ(r6);
                        }
                    } else {
                        z2 = false;
                        r6 = new ᛷᛶᲈᲀ(r12);
                        r6.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(j);
                        if (z) {
                            obj = r10.ᛸᛲᛵᲁ(j);
                            if (obj == null) {
                                obj = new ᛸᛱᛴᛸ();
                                r10.ᛴᛱᛲᛵ(j, obj);
                            }
                            ((ᛸᛱᛴᛸ) obj).ᛶᛴᛵᲁ(r6);
                        }
                        r9.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r6);
                    }
                } else {
                    r6 = new ᛷᛶᲈᲀ(r12);
                    r6.ᛸᛲᛵᲁ.ᛶᛴᛵᲁ(j);
                    if (z) {
                        obj = r10.ᛸᛲᛵᲁ(j);
                        if (obj == null) {
                            obj = new ᛸᛱᛴᛸ();
                            r10.ᛴᛱᛲᛵ(j, obj);
                        }
                        ((ᛸᛱᛴᛸ) obj).ᛶᛴᛵᲁ(r6);
                    }
                    r9.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r6);
                }
                r9 = r6;
            }
            i++;
        }
        if (z) {
            long[] jArr2 = r10.ᲈᛵᲇᛶ;
            Object[] objArr2 = r10.ᲇᛲᛲᛳ;
            long[] jArr3 = r10.ᛶᛴᛵᲁ;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr3[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((255 & j2) < 128) {
                                int i8 = (i4 << 3) + i7;
                                long j3 = jArr2[i8];
                                ᛸᛱᛴᛸ r14 = (ᛸᛱᛴᛸ) objArr2[i8];
                                ᛵᲈᛴᛳ r15 = r4.ᛶᛴᛵᲁ;
                                Object[] objArr3 = r15.ᛴᛱᛲᛵ;
                                int i9 = r15.ᲁᲈᲁᛶ;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ((ᛷᛶᲈᲀ) objArr3[i10]).ᛴᛱᛲᛵ(j3, r14);
                                }
                            }
                            j2 >>= i5;
                            i7++;
                            i5 = i5;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i6 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr2 = jArr;
                }
            }
        }
        r10.ᛶᛴᛵᲁ();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void ᛸᛲᛵᲁ(ᲁᛱᛵᲁ r6) {
        if (this.ᲈᛵᲇᛶ) {
            this.ᲇᛸᛵᛶ = true;
            this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(r6);
            return;
        }
        ᛸᲀᲁᲇ r5 = this.ᛲᛲᛸᲈ;
        ᛸᛱᛴᛸ r0 = r5.ᲈᛵᲇᛶ;
        r0.ᛸᛲᛵᲁ();
        r0.ᛶᛴᛵᲁ(r5);
        while (r0.ᛸᛳᛱᛷ()) {
            ᛸᲀᲁᲇ r7 = (ᛸᲀᲁᲇ) r0.ᛷᲈᛸᲀ(r0.ᲈᛵᲇᛶ - 1);
            int i = 0;
            while (true) {
                ᛵᲈᛴᛳ r3 = r7.ᛶᛴᛵᲁ;
                if (i < r3.ᲁᲈᲁᛶ) {
                    ᛷᛶᲈᲀ r4 = (ᛷᛶᲈᲀ) r3.ᛴᛱᛲᛵ[i];
                    if (r4.ᲇᛲᛲᛳ.equals(r6)) {
                        r7.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ(r4);
                        r4.ᲇᛲᛲᛳ();
                    } else {
                        r0.ᛶᛴᛵᲁ(r4);
                        i++;
                    }
                }
            }
        }
    }

    public final void ᲇᛲᛲᛳ() {
        if (this.ᲈᛵᲇᛶ) {
            this.ᲇᛲᛲᛳ = true;
            return;
        }
        ᛸᲀᲁᲇ r0 = this.ᛲᛲᛸᲈ;
        ᛵᲈᛴᛳ r2 = r0.ᛶᛴᛵᲁ;
        Object[] objArr = r2.ᛴᛱᛲᛵ;
        int i = r2.ᲁᲈᲁᛶ;
        for (int i2 = 0; i2 < i; i2++) {
            ((ᛷᛶᲈᲀ) objArr[i2]).ᲇᛲᛲᛳ();
        }
        if (this.ᛸᛲᛵᲁ) {
            this.ᛸᛲᛵᲁ = true;
        } else {
            r0.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ();
        }
    }

    public final boolean ᲈᛵᲇᛶ(ᛸᛴᲇ r10, boolean z) {
        ᛸᲀᲁᲇ r0 = this.ᛲᛲᛸᲈ;
        ᛵᲈᛴᛳ r1 = r0.ᛶᛴᛵᲁ;
        if (!r0.ᛶᛴᛵᲁ((ᛴᛳᛵᛵ) r10.ᛲᛲᛸᲈ, this.ᛶᛴᛵᲁ, r10, z)) {
            return false;
        }
        boolean z2 = true;
        this.ᲈᛵᲇᛶ = true;
        Object[] objArr = r1.ᛴᛱᛲᛵ;
        int i = r1.ᲁᲈᲁᛶ;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((ᛷᛶᲈᲀ) objArr[i2]).ᲇᛸᛵᛶ(r10, z) || z3;
        }
        Object[] objArr2 = r1.ᛴᛱᛲᛵ;
        int i3 = r1.ᲁᲈᲁᛶ;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((ᛷᛶᲈᲀ) objArr2[i4]).ᛸᛲᛵᲁ(r10) || z4;
        }
        r0.ᲈᛵᲇᛶ(r10);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.ᲈᛵᲇᛶ = false;
        if (this.ᲇᛸᛵᛶ) {
            this.ᲇᛸᛵᛶ = false;
            ᛸᛱᛴᛸ r11 = this.ᛴᛱᛲᛵ;
            int i5 = r11.ᲈᛵᲇᛶ;
            for (int i6 = 0; i6 < i5; i6++) {
                ᛸᛲᛵᲁ((ᲁᛱᛵᲁ) r11.ᛴᛱᛲᛵ(i6));
            }
            r11.ᛸᛲᛵᲁ();
        }
        if (this.ᲇᛲᛲᛳ) {
            this.ᲇᛲᛲᛳ = false;
            ᲇᛲᛲᛳ();
        }
        if (this.ᛸᛲᛵᲁ) {
            this.ᛸᛲᛵᲁ = false;
            r0.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ();
        }
        return z2;
    }
}

package yyds;

import android.os.Handler;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲈᲁᛱ implements ᛸᛱᛲᲁ {
    public ᛸᲈᛸᲀ ᛲᛲᛸᲈ;
    public final ᛲᲇᲀ ᛲᛴᲁᛷ;
    public final ᲀᛷᲈᲁ ᛴᛱᛲᛵ;
    public final ᛵᲈᛴᛳ ᛵᛷᛶ;
    public final ᛵᛸᛸᛴ ᛶᛲᲁᲀ;
    public final ᛴᲀᛶᛷ ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public int ᛸᛳᛶᲁ;
    public final ᛴᲀᛶᛷ ᲀᛵᛵᲁ;
    public final ᛴᲀᛶᛷ ᲁᛱᲇᛳ;
    public int ᲁᛵᲀᛵ;
    public final ᛶᛸᲁᛶ ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;
    public final ᛴᲀᛶᛷ ᲇᲈᛱᛵ;

    public ᛷᲈᲁᛱ(ᲀᛷᲈᲁ r2) {
        this.ᛴᛱᛲᛵ = r2;
        long[] jArr = ᛵᲀᛳᛵ.ᛶᛴᛵᲁ;
        this.ᲀᛵᛵᲁ = new ᛴᲀᛶᛷ();
        this.ᛷᲈᛸᲀ = new ᛴᲀᛶᛷ();
        this.ᲁᲈᛳᛸ = new ᛶᛸᲁᛶ(this);
        this.ᛶᛲᲁᲀ = new ᛵᛸᛸᛴ(this);
        this.ᲁᛱᲇᛳ = new ᛴᲀᛶᛷ();
        this.ᛲᛴᲁᛷ = new ᛲᲇᲀ();
        this.ᲇᲈᛱᛵ = new ᛴᲀᛶᛷ();
        this.ᛵᛷᛶ = new ᛵᲈᛴᛳ(new Object[16]);
    }

    public final void ᛲᛲᛸᲈ(int i, int i2) {
        ᲀᛷᲈᲁ r1 = this.ᛴᛱᛲᛵ;
        r1.ᛵᲇᛴᲇ = true;
        r1.ᛵᛸᛵᛴ(i, i2, 1);
        r1.ᛵᲇᛴᲇ = false;
    }

    public final void ᛴᛱᛲᛵ(boolean z) {
        this.ᲁᛵᲀᛵ = 0;
        this.ᲁᛱᲇᛳ.ᛶᛴᛵᲁ();
        List list = this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ();
        int i = ((ᛳᛶᛸᲀ) list).ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
        if (this.ᛸᛳᛶᲁ != i) {
            this.ᛸᛳᛶᲁ = i;
            ᛷᛳᲇᛲ r3 = ᛸᲁᛴᛵ.ᲁᛱᲇᛳ();
            ᲀᛸᲁᛱ r4 = r3 != null ? r3.ᲇᛸᛵᛶ() : null;
            ᛷᛳᲇᛲ r5 = ᛸᲁᛴᛵ.ᛶᛱᛳᛸ(r3);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    ᲀᛷᲈᲁ r6 = (ᲀᛷᲈᲁ) ((ᛳᛶᛸᲀ) list).get(i2);
                    ᲇᛲᛷᲀ r7 = (ᲇᛲᛷᲀ) this.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(r6);
                    if (r7 != null && ((Boolean) r7.ᛴᛱᛲᛵ.getValue()).booleanValue()) {
                        ᲈᛷᲀᛳ r8 = r6.ᛵᛸᛵᛴ;
                        r8.ᲇᲈᛱᛵ.ᛶᛵ = 3;
                        ᲀᛴᲈᛴ r9 = r8.ᛵᛷᛶ;
                        if (r9 != null) {
                            r9.ᛲᛴᲁᛷ = 3;
                        }
                        ᲁᲈᲁᛶ(r7, z);
                        r7.ᛶᛴᛵᲁ = ᛸᲁᲇᛱ.ᲇᛲᛲᛳ;
                    }
                } catch (Throwable th) {
                    ᛸᲁᛴᛵ.ᛶᲈᛸ(r3, r5, r4);
                    throw th;
                }
            }
            ᛸᲁᛴᛵ.ᛶᲈᛸ(r3, r5, r4);
            this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ();
        }
        ᲇᛸᛵᛶ();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f A[LOOP:0: B:5:0x0014->B:17:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[EDGE_INSN: B:21:0x0052->B:18:0x0052 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004f], SYNTHETIC] */
    @Override // yyds.ᛸᛱᛲᲁ
    public final void ᛶᛴᛵᲁ() {
        ᲇᛸᲇᛶ r13;
        ᲀᛷᲈᲁ r2 = this.ᛴᛱᛲᛵ;
        r2.ᛵᲇᛴᲇ = true;
        ᛴᲀᛶᛷ r1 = this.ᲀᛵᛵᲁ;
        Object[] objArr = r1.ᲇᛲᛲᛳ;
        long[] jArr = r1.ᛶᛴᛵᲁ;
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
                        if ((255 & j) < 128 && (r13 = ((ᲇᛲᛷᲀ) objArr[(i << 3) + i3]).ᲇᛲᛲᛳ) != null) {
                            r13.ᲁᲈᛳᛸ();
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
        r2.ᲇᛱᲈᛵ();
        r2.ᛵᲇᛴᲇ = false;
        r1.ᛶᛴᛵᲁ();
        this.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ();
        this.ᲁᛵᲀᛵ = 0;
        this.ᛸᛳᛶᲁ = 0;
        this.ᲁᛱᲇᛳ.ᛶᛴᛵᲁ();
        ᲇᛸᛵᛶ();
    }

    public final void ᛸᛲᛵᲁ(int i) {
        boolean z;
        boolean z2 = false;
        this.ᛸᛳᛶᲁ = 0;
        List list = this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ();
        ᛳᛶᛸᲀ r2 = (ᛳᛶᛸᲀ) list;
        int i2 = (r2.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ - this.ᲁᛵᲀᛵ) - 1;
        if (i <= i2) {
            this.ᛲᛴᲁᛷ.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    ((ᲁᲁᛷᛱ) this.ᛲᛴᲁᛷ.ᛲᛲᛸᲈ).ᛶᛴᛵᲁ(((ᲇᛲᛷᲀ) this.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ((ᲀᛷᲈᲁ) r2.get(i3))).ᛶᛴᛵᲁ);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.ᛲᛴᲁᛷ.clear();
            ᛷᛳᲇᛲ r3 = ᛸᲁᛴᛵ.ᲁᛱᲇᛳ();
            ᲀᛸᲁᛱ r5 = r3 != null ? r3.ᲇᛸᛵᛶ() : null;
            ᛷᛳᲇᛲ r6 = ᛸᲁᛴᛵ.ᛶᛱᛳᛸ(r3);
            z = false;
            while (i2 >= i) {
                try {
                    ᲀᛷᲈᲁ r8 = (ᲀᛷᲈᲁ) ((ᛳᛶᛸᲀ) list).get(i2);
                    ᲇᛲᛷᲀ r9 = (ᲇᛲᛷᲀ) this.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ(r8);
                    Object obj = r9.ᛶᛴᛵᲁ;
                    if (((ᲁᲁᛷᛱ) this.ᛲᛴᲁᛷ.ᛲᛲᛸᲈ).ᲇᛲᛲᛳ(obj)) {
                        this.ᛸᛳᛶᲁ++;
                        if (((Boolean) r9.ᛴᛱᛲᛵ.getValue()).booleanValue()) {
                            ᲈᛷᲀᛳ r10 = r8.ᛵᛸᛵᛴ;
                            r10.ᲇᲈᛱᛵ.ᛶᛵ = 3;
                            ᲀᛴᲈᛴ r11 = r10.ᛵᛷᛶ;
                            if (r11 != null) {
                                r11.ᛲᛴᲁᛷ = 3;
                            }
                            ᲁᲈᲁᛶ(r9, false);
                            if (r9.ᛲᛲᛸᲈ) {
                                z = true;
                            }
                        }
                    } else {
                        ᲀᛷᲈᲁ r12 = this.ᛴᛱᛲᛵ;
                        r12.ᛵᲇᛴᲇ = true;
                        this.ᲀᛵᛵᲁ.ᲀᛵᛵᲁ(r8);
                        ᲇᛸᲇᛶ r13 = r9.ᲇᛲᛲᛳ;
                        if (r13 != null) {
                            r13.ᲁᲈᛳᛸ();
                        }
                        this.ᛴᛱᛲᛵ.ᲁᛳᛵᲀ(i2, 1);
                        r12.ᛵᲇᛴᲇ = false;
                    }
                    this.ᛷᲈᛸᲀ.ᲀᛵᛵᲁ(obj);
                    i2--;
                } catch (Throwable th) {
                    ᛸᲁᛴᛵ.ᛶᲈᛸ(r3, r6, r5);
                    throw th;
                }
            }
            ᛸᲁᛴᛵ.ᛶᲈᛸ(r3, r6, r5);
        } else {
            z = false;
        }
        if (z) {
            synchronized (ᛲᲁᲈᲇ.ᲇᛲᛲᛳ) {
                ᛷᛲᛱᲇ r1 = ᛲᲁᲈᲇ.ᲀᛵᛵᲁ.ᲁᲈᲁᛶ;
                if (r1 != null && r1.ᲁᲈᲁᛶ()) {
                    z2 = true;
                }
            }
            if (z2) {
                ᛲᲁᲈᲇ.ᲇᛲᛲᛳ();
            }
        }
        ᲇᛸᛵᛶ();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0071 A[Catch: all -> 0x00d2, TryCatch #0 {all -> 0x00d2, blocks: (B:32:0x005b, B:35:0x0067, B:41:0x007e, B:43:0x008e, B:45:0x00a1, B:47:0x00a5, B:49:0x00bd, B:48:0x00ba, B:44:0x0091, B:40:0x0071, B:52:0x00c7, B:53:0x00d1), top: B:57:0x005b }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void ᛸᛳᛱᛷ(ᲀᛷᲈᲁ r10, Object obj, ᛶᲀᲇᲁ r12) {
        boolean z;
        ᛴᲀᛶᛷ r0 = this.ᲀᛵᛵᲁ;
        Object obj2 = r0.ᛲᛲᛸᲈ(r10);
        Object obj3 = obj2;
        if (obj2 == null) {
            ᲁᛷᛷᛴ r3 = ᲈᲀᛱᛴ.ᛶᛴᛵᲁ;
            ᲇᛲᛷᲀ r1 = new ᲇᛲᛷᲀ();
            r1.ᛶᛴᛵᲁ = obj;
            r1.ᲈᛵᲇᛶ = r3;
            r1.ᲇᛲᛲᛳ = null;
            r1.ᛴᛱᛲᛵ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.TRUE);
            r0.ᲁᲈᛳᛸ(r10, r1);
            obj3 = r1;
        }
        ᲇᛲᛷᲀ r2 = (ᲇᛲᛷᲀ) obj3;
        boolean z2 = r2.ᲈᛵᲇᛶ != r12;
        ᲇᛸᲇᛶ r4 = r2.ᲇᛲᛲᛳ;
        if (r4 != null) {
            synchronized (r4.ᛸᛳᛱᛷ) {
                z = r4.ᲁᛵᲀᛵ.ᲇᛸᛵᛶ > 0;
            }
        } else {
            z = true;
        }
        if (z2 || z || r2.ᛸᛲᛵᲁ) {
            r2.ᲈᛵᲇᛶ = r12;
            ᛷᛳᲇᛲ r11 = ᛸᲁᛴᛵ.ᲁᛱᲇᛳ();
            ᲀᛸᲁᛱ r5 = r11 != null ? r11.ᲇᛸᛵᛶ() : null;
            ᛷᛳᲇᛲ r13 = ᛸᲁᛴᛵ.ᛶᛱᛳᛸ(r11);
            try {
                ᲀᛷᲈᲁ r6 = this.ᛴᛱᛲᛵ;
                r6.ᛵᲇᛴᲇ = true;
                ᲇᛸᲇᛶ r7 = r2.ᲇᛲᛲᛳ;
                ᛸᲈᛸᲀ r8 = this.ᛲᛲᛸᲈ;
                if (r8 == null) {
                    ᛶᛵᲈᛵ.ᲇᛲᛲᛳ("parent composition reference not set");
                    throw new ᲀᛸᛳᲀ();
                }
                if (r7 == null) {
                    ViewGroup.LayoutParams layoutParams = ᲁᲇᲁᛶ.ᛶᛴᛵᲁ;
                    r7 = new ᲇᛸᲇᛶ(r8, new ᲁᛴᛱᛵ(r10));
                } else {
                    if (r7.ᛳᲈᲁᛲ == 3) {
                        ViewGroup.LayoutParams layoutParams2 = ᲁᲇᲁᛶ.ᛶᛴᛵᲁ;
                        r7 = new ᲇᛸᲇᛶ(r8, new ᲁᛴᛱᛵ(r10));
                    }
                }
                r2.ᲇᛲᛲᛳ = r7;
                ᛶᲀᲇᲁ r14 = r2.ᲈᛵᲇᛶ;
                if (ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(this.ᛴᛱᛲᛵ).getOutOfFrameExecutor() != null) {
                    r2.ᛲᛲᛸᲈ = false;
                } else {
                    r2.ᛲᛲᛸᲈ = true;
                    r14 = new ᲁᛷᛷᛴ(1524156494, true, new ᛶᛳᛸᛱ((Object) r2, (Object) r14, (byte) 2));
                }
                if (r2.ᲇᛸᛵᛶ) {
                    r7.ᛸᛳᛱᛷ();
                    r7.ᲇᲈᛱᛵ();
                    ᛶᲁᲀᲁ r9 = r7.ᲇᲈᛷᲈ;
                    r9.ᛳᲈᲁᛲ = 0;
                    r9.ᲇᲈᛷᲈ = true;
                    r7.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ(r7, r14);
                    r9.ᲁᛵᲀᛵ();
                } else {
                    r7.ᛳᲈᲁᛲ(r14);
                }
                r2.ᲇᛸᛵᛶ = false;
                r6.ᛵᲇᛴᲇ = false;
                ᛸᲁᛴᛵ.ᛶᲈᛸ(r11, r13, r5);
                r2.ᛸᛲᛵᲁ = false;
            } catch (Throwable th) {
                ᛸᲁᛴᛵ.ᛶᲈᛸ(r11, r13, r5);
                throw th;
            }
        }
    }

    public final ᲀᛷᲈᲁ ᲀᛵᛵᲁ(Object obj) {
        ᛴᲀᛶᛷ r5;
        int i;
        if (this.ᛸᛳᛶᲁ == 0) {
            return null;
        }
        ᛳᛶᛸᲀ r0 = (ᛳᛶᛸᲀ) this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ();
        int i2 = r0.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ - this.ᲁᛵᲀᛵ;
        int i3 = i2 - this.ᛸᛳᛶᲁ;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            r5 = this.ᲀᛵᛵᲁ;
            if (i5 < i3) {
                i = -1;
                break;
            }
            if (((ᲇᛲᛷᲀ) r5.ᛲᛲᛸᲈ((ᲀᛷᲈᲁ) r0.get(i5))).ᛶᛴᛵᲁ.equals(obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (true) {
                if (i4 < i3) {
                    i5 = i4;
                    break;
                }
                ᲇᛲᛷᲀ r4 = (ᲇᛲᛷᲀ) r5.ᛲᛲᛸᲈ((ᲀᛷᲈᲁ) r0.get(i4));
                if (r4.ᛶᛴᛵᲁ == ᛸᲁᲇᛱ.ᲇᛲᛲᛳ) {
                    r4.ᛶᛴᛵᲁ = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            ᛲᛲᛸᲈ(i5, i3);
        }
        this.ᛸᛳᛶᲁ--;
        ᲀᛷᲈᲁ r10 = (ᲀᛷᲈᲁ) r0.get(i3);
        ᲇᛲᛷᲀ r11 = (ᲇᛲᛷᲀ) r5.ᛲᛲᛸᲈ(r10);
        r11.ᛴᛱᛲᛵ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.TRUE);
        r11.ᲇᛸᛵᛶ = true;
        r11.ᛸᛲᛵᲁ = true;
        return r10;
    }

    public final void ᲁᲈᲁᛶ(ᲇᛲᛷᲀ r3, boolean z) {
        ᲇᛸᲇᛶ r2;
        if (z || !r3.ᛲᛲᛸᲈ) {
            r3.ᛴᛱᛲᛵ = ᛳᛲᛵᲁ.ᲈᛶᛱᛳ(Boolean.FALSE);
        } else {
            r3.ᛴᛱᛲᛵ.setValue(Boolean.FALSE);
        }
        if (z) {
            ᲇᛸᲇᛶ r4 = r3.ᲇᛲᛲᛳ;
            if (r4 != null) {
                r4.ᛷᲈᛸᲀ();
                return;
            }
            return;
        }
        ᛸᛲᲁᛵ outOfFrameExecutor = ᛶᛱᛱᛸ.ᛸᛳᛶᲁ(this.ᛴᛱᛲᛵ).getOutOfFrameExecutor();
        if (outOfFrameExecutor == null) {
            if (r3.ᛲᛲᛸᲈ || (r2 = r3.ᲇᛲᛲᛳ) == null) {
                return;
            }
            r2.ᛷᲈᛸᲀ();
            return;
        }
        ᛸᲇᛷᛶ r5 = new ᛸᲇᛷᛶ(r3, (byte) 8);
        ᲈᛲᛵᛷ r6 = (ᲈᛲᛵᛷ) outOfFrameExecutor;
        ᛴᛳᛸᛶ r7 = r6.ᲁᛱᲇᛳ;
        boolean zIsEmpty = r7.isEmpty();
        r7.addLast(r5);
        if (zIsEmpty) {
            Handler handler = r6.getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(r6.ᛲᛴᲁᛷ);
            } else {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    public final void ᲇᛲᛲᛳ(ᲇᛲᛷᲀ r1) {
        r1.getClass();
    }

    public final void ᲇᛸᛵᛶ() {
        int i = ((ᛳᛶᛸᲀ) this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ()).ᛴᛱᛲᛵ.ᲁᲈᲁᛶ;
        ᛴᲀᛶᛷ r1 = this.ᲀᛵᛵᲁ;
        if (r1.ᲇᛸᛵᛶ != i) {
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("Inconsistency between the count of nodes tracked by the state (" + r1.ᲇᛸᛵᛶ + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i - this.ᛸᛳᛶᲁ) - this.ᲁᛵᲀᛵ < 0) {
            StringBuilder sb = ᲁᛴᛸᛱ.ᛵᛷᛶ("Incorrect state. Total children ", i, ". Reusable children ");
            sb.append(this.ᛸᛳᛶᲁ);
            sb.append(". Precomposed children ");
            sb.append(this.ᲁᛵᲀᛵ);
            ᛶᛵᲈᛵ.ᛶᛴᛵᲁ(sb.toString());
        }
        ᛴᲀᛶᛷ r0 = this.ᲁᛱᲇᛳ;
        if (r0.ᲇᛸᛵᛶ == this.ᲁᛵᲀᛵ) {
            return;
        }
        ᛶᛵᲈᛵ.ᛶᛴᛵᲁ("Incorrect state. Precomposed children " + this.ᲁᛵᲀᛵ + ". Map size " + r0.ᲇᛸᛵᛶ);
    }

    @Override // yyds.ᛸᛱᛲᲁ
    public final void ᲈᛵᲇᛶ() {
        ᛴᛱᛲᛵ(true);
    }
}

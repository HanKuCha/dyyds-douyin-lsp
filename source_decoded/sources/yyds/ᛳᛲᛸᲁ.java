package yyds;

import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛲᛸᲁ extends ᛵᛶᛴ implements ᲈᲇᛷᛳ, ᲁᲈᛷᛴ, ᲇᛲᛳᛷ, ᛵᛵᛵ, ᲇᛲᛴᲈ, ᲇᛳᛵᛲ, ᛲᛴᛶᲈ, ᛵᛶᛸᛶ {
    public static final ᛶᲀᲇᛶ ᲇᛱᲈᛵ = new ᛶᲀᲇᛶ((byte) 15);
    public ᛵᛷᲇᲁ ᛱᛸᛷᛸ;
    public ᲁᛸᲀᛷ ᛲᲀᛳᛶ;
    public final ᛱᛵᲈᛸ ᛳᲈᲁᛲ;
    public ᲈᛱᛴᲀ ᛵᛱᛲᛴ;
    public boolean ᛵᛸᛵᛴ;
    public boolean ᛶᛱᛳᛸ;
    public ᛳᛷᲈᛴ ᛶᛲᲈᲈ;
    public ᛶᛵᲁᛵ ᛶᲈᛸ;
    public final ᛶᲀᲇᛶ ᛷᲀᛴᛱ;
    public ᛶᛵᲁᛵ ᛸᛴᲈᛳ;
    public ᛸᛳᛶᛱ ᲀᲈᛳᲁ;
    public ᛲᛶᛵᛴ ᲁᛱᲀᲈ;
    public ᛳᲈᲀᛳ ᲁᛵᛵᛶ;
    public final ᛸᲀᛶᛷ ᲇᛵᲀᛷ;
    public ᛸᛳᛶᛱ ᲇᲀᛴᛸ;
    public ᛷᛲᲁᛶ ᲇᲈᛷᲈ;
    public ᲁᛸᲁᛸ ᲈᛴᛱᲇ;

    public ᛳᛲᛸᲁ(ᛶᛵᲁᛵ r9, ᲁᛸᲁᛸ r10, boolean z, ᛷᛲᲁᛶ r12) {
        this.ᛸᛴᲈᛳ = r9;
        this.ᲈᛴᛱᲇ = r10;
        this.ᛶᛱᛳᛸ = z;
        this.ᲇᲈᛷᲈ = r12;
        this.ᛳᲈᲁᛲ = new ᛱᛵᲈᛸ(r9, new ᛶᛲᲈᲈ(1, this, ᛳᛲᛸᲁ.class, "onFocusChange", "onFocusChange(Z)V", 0, (byte) 0));
        int i = ᛴᛷᛲᛱ.ᛶᛴᛵᲁ;
        this.ᲇᛵᲀᛷ = new ᛸᲀᛶᛷ(6);
        ᛶᛵᲁᛵ r8 = this.ᛸᛴᲈᛳ;
        this.ᛶᲈᛸ = r8;
        this.ᛵᛸᛵᛴ = r8 == null;
        this.ᛷᲀᛴᛱ = ᲇᛱᲈᛵ;
    }

    @Override // yyds.ᲈᲇᛷᛳ
    public final void ᛱᛸᛷᛸ(ᛵᛷᲁᛴ r11, ᛴᛳᲁᛸ r12, long j) {
        ᛶᛵᲁᛵ r3;
        ᲈᛸᲇᛴ();
        boolean z = this.ᛶᛱᛳᛸ;
        ᛴᛳᲁᛸ r1 = ᛴᛳᲁᛸ.ᛲᛲᛸᲈ;
        ᛲᛲᛷ r6 = null;
        byte b = 1;
        byte b2 = 0;
        if (z) {
            if (this.ᛲᲀᛳᛶ == null) {
                ᲁᛸᲀᛷ r0 = new ᲁᛸᲀᛷ(this);
                ᛸᛸᛶᲈ(r0);
                this.ᛲᲀᛳᛶ = r0;
            }
            if (r12 == r1) {
                byte b3 = r11.ᛸᛲᛵᲁ;
                if (b3 == 4) {
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛶᛱᛸᛲ(this, r6, b2));
                } else if (b3 == 5) {
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛶᛱᛸᛲ(this, r6, b));
                }
            }
        }
        if (r12 != r1) {
            if (r12 != ᛴᛳᲁᛸ.ᲁᲈᲁᛶ || this.ᛵᛱᛲᛴ == null) {
                return;
            }
            List list = r11.ᛶᛴᛵᲁ;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ᲈᛱᛴᲀ r13 = (ᲈᛱᛴᲀ) list.get(i);
                if (r13.ᲈᛵᲇᛶ() && r13 != this.ᛵᛱᛲᛴ) {
                    ᲇᲀᛵᛴ(false);
                    return;
                }
            }
            return;
        }
        if (this.ᛵᛱᛲᛴ == null) {
            if (ᛴᛵᛶᲁ.ᲇᛸᛵᛶ(r11, true)) {
                ᲈᛱᛴᲀ r14 = (ᲈᛱᛴᲀ) r11.ᛶᛴᛵᲁ.get(0);
                r14.ᛶᛴᛵᲁ();
                this.ᛵᛱᛲᛴ = r14;
                if (!this.ᛶᛱᛳᛸ || (r3 = this.ᛸᛴᲈᛳ) == null) {
                    return;
                }
                ᛸᛳᛶᛱ r4 = new ᛸᛳᛶᛱ();
                ᲇᲇᛱᛱ r15 = new ᲇᲇᛱᛱ();
                ᛴᛵᲈᛷ.ᛶᛱᛳᛸ(this, ᲁᛸᲀᛷ.ᛵᲇᛴᲇ, new ᲇᲁᲁᲀ(new ᲁᛱᲀᲈ(r14, r15, (byte) 2), (byte) 3));
                if (!r15.ᛴᛱᛲᛵ) {
                    int i2 = ᛵᛴᛵ.ᲈᛵᲇᛶ;
                    ViewParent parent = ᛳᲁᛲᲁ.ᲇᲈᛷᲈ(this).getParent();
                    while (parent != null && (parent instanceof ViewGroup)) {
                        ViewGroup viewGroup = (ViewGroup) parent;
                        if (!viewGroup.shouldDelayChildPressedState()) {
                            parent = viewGroup.getParent();
                        }
                    }
                    this.ᲇᲀᛴᛸ = r4;
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛶᛵ(r3, r4, null, (byte) 2));
                    return;
                }
                this.ᲁᛱᲀᲈ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛴᛸᲁᛷ(r3, r4, this, null, (byte) 1));
                return;
            }
            return;
        }
        List list2 = r11.ᛶᛴᛵᲁ;
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (!ᛱᛶᲀᲁ.ᛲᛲᛸᲈ((ᲈᛱᛴᲀ) list2.get(i3))) {
                long j2 = ᛴᛵᲈᛷ.ᛲᛴᲁᛷ(this).ᲁᛵᛵᛶ.ᛵᛸᛵᛴ(((ᛴᲇᛶᛷ) ᛶᛵᲈ.ᛲᛲᛸᲈ(this, ᛶᛲᲈᲇ.ᲈᛶᛱᛳ)).ᲇᛸᛵᛶ());
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L);
                int size3 = list2.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    ᲈᛱᛴᲀ r2 = (ᲈᛱᛴᲀ) list2.get(i4);
                    if (r2.ᲈᛵᲇᛶ() || ᛱᛶᲀᲁ.ᛵᲇᛴᲇ(r2, j, jFloatToRawIntBits)) {
                        ᲇᲀᛵᛴ(false);
                        return;
                    }
                }
                return;
            }
        }
        ((ᲈᛱᛴᲀ) list2.get(0)).ᛶᛴᛵᲁ();
        if (this.ᛶᛱᛳᛸ) {
            ᲈᲇᛱᲀ(this.ᛵᛱᛲᛴ.ᲇᛲᛲᛳ, false);
            this.ᲇᲈᛷᲈ.ᲈᛵᲇᛶ();
        }
        this.ᛵᛱᛲᛴ = null;
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛳᛵᲀᛶ() {
        ᛷᛵᲈᛱ();
        if (this.ᛶᲈᛸ == null) {
            this.ᛸᛴᲈᛳ = null;
        }
        ᛳᲈᲀᛳ r0 = this.ᲁᛵᛵᛶ;
        if (r0 != null) {
            ᛲᛸᛱᛷ(r0);
        }
        this.ᲁᛵᛵᛶ = null;
        ᲁᛸᲀᛷ r1 = this.ᛲᲀᛳᛶ;
        if (r1 != null) {
            ᛲᛸᛱᛷ(r1);
        }
        this.ᛲᲀᛳᛶ = null;
    }

    @Override // yyds.ᲈᲇᛷᛳ
    public final void ᛵᛱᛲᛴ() {
        ᛶᛵᲁᛵ r0 = this.ᛸᛴᲈᛳ;
        if (r0 != null && this.ᛱᛸᛷᛸ != null) {
            r0.ᲈᛵᲇᛶ(new ᛸᛴᲀᛵ());
        }
        this.ᛱᛸᛷᛸ = null;
        ᲇᲀᛵᛴ(false);
    }

    @Override // yyds.ᛲᛴᛶᲈ
    public final void ᛵᲇᛴᲇ() {
        ᲇᲀᛵᛴ(true);
    }

    @Override // yyds.ᛵᛵᛵ
    public final Object ᛶᛲᲁᲀ() {
        return this.ᛷᲀᛴᛱ;
    }

    @Override // yyds.ᲇᛲᛳᛷ
    public final boolean ᛶᛵ() {
        return true;
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final void ᛶᛵᛵᛷ() {
        if (!this.ᛵᛸᛵᛴ) {
            ᲈᛸᲇᛴ();
        }
        if (this.ᛶᛱᛳᛸ) {
            ᛸᛸᛶᲈ(this.ᛳᲈᲁᛲ);
        }
    }

    @Override // yyds.ᲇᛲᛳᛷ
    public final void ᛶᲈᛸ(ᛳᛷᛴᛱ r5) {
        ᛷᲀᛴᛱ r0 = new ᛷᲀᛴᛱ(this, (byte) 0);
        ᛳᛲᲇᲇ[] r1 = ᛸᛷᲀᲈ.ᛶᛴᛵᲁ;
        r5.ᛶᛴᛵᲁ(ᲈᛸᲇᲈ.ᲈᛵᲇᛶ, new ᛵᲈᛲᛴ(null, r0));
        if (this.ᛶᛱᛳᛸ) {
            this.ᛳᲈᲁᛲ.ᛶᲈᛸ(r5);
        } else {
            r5.ᛶᛴᛵᲁ(ᛲᛵᲁᛷ.ᲀᛵᛵᲁ, ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[LOOP:0: B:16:0x0037->B:26:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[EDGE_INSN: B:30:0x0076->B:27:0x0076 BREAK  A[LOOP:0: B:16:0x0037->B:26:0x0073], SYNTHETIC] */
    public final void ᛷᛵᲈᛱ() {
        ᛶᛵᲁᛵ r1 = this.ᛸᛴᲈᛳ;
        ᛸᲀᛶᛷ r2 = this.ᲇᛵᲀᛷ;
        if (r1 != null) {
            if (this.ᲇᲀᛴᛸ != null) {
                r1.ᲈᛵᲇᛶ(new ᲇᛳᛷᛸ());
            }
            if (this.ᲀᲈᛳᲁ != null) {
                r1.ᲈᛵᲇᛶ(new ᲇᛳᛷᛸ());
            }
            if (this.ᛱᛸᛷᛸ != null) {
                r1.ᲈᛵᲇᛶ(new ᛸᛴᲀᛵ());
            }
            Object[] objArr = r2.ᲇᛲᛲᛳ;
            long[] jArr = r2.ᛶᛴᛵᲁ;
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
                                r1.ᲈᛵᲇᛶ(new ᲇᛳᛷᛸ());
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
        this.ᲇᲀᛴᛸ = null;
        this.ᲀᲈᛳᲁ = null;
        this.ᛱᛸᛷᛸ = null;
        r2.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛲᛴᛶᲈ
    public final void ᛸᛳᛱᛷ(ᛲᛸᛱᲇ r10, ᛴᛳᲁᛸ r11) {
        ᛶᛵᲁᛵ r4;
        ArrayList arrayList = (ArrayList) r10.ᲇᛲᛲᛳ;
        ᲈᛸᲇᛴ();
        if (this.ᛶᛱᛳᛸ && this.ᛲᲀᛳᛶ == null) {
            ᲁᛸᲀᛷ r0 = new ᲁᛸᲀᛷ(this);
            ᛸᛸᛶᲈ(r0);
            this.ᛲᲀᛳᛶ = r0;
        }
        if (r11 != ᛴᛳᲁᛸ.ᛲᛲᛸᲈ) {
            if (r11 != ᛴᛳᲁᛸ.ᲁᲈᲁᛶ || this.ᛶᛲᲈᲈ == null) {
                return;
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ᛳᛷᲈᛴ r12 = (ᛳᛷᲈᛴ) arrayList.get(i);
                if (r12.ᛸᛳᛱᛷ && r12 != this.ᛶᛲᲈᲈ) {
                    ᲇᲀᛵᛴ(true);
                    return;
                }
            }
            return;
        }
        if (this.ᛶᛲᲈᲈ != null) {
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ᛳᛷᲈᛴ r1 = (ᛳᛷᲈᛴ) arrayList.get(i2);
                if (r1.ᛸᛳᛱᛷ || !r1.ᲁᲈᲁᛶ || r1.ᛸᛲᛵᲁ) {
                    float f = ((ᛴᲇᛶᛷ) ᛶᛵᲈ.ᛲᛲᛸᲈ(this, ᛶᛲᲈᲇ.ᲈᛶᛱᛳ)).ᛸᛲᛵᲁ();
                    int size3 = arrayList.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        ᛳᛷᲈᛴ r3 = (ᛳᛷᲈᛴ) arrayList.get(i3);
                        boolean z = Math.abs(ᛳᛵᛸᛲ.ᲈᛵᲇᛶ(ᛳᛵᛸᛲ.ᲇᛲᛲᛳ(r3.ᲇᛲᛲᛳ, this.ᛶᛲᲈᲈ.ᲇᛲᛲᛳ))) > f;
                        if (r3.ᛸᛳᛱᛷ || z) {
                            ᲇᲀᛵᛴ(true);
                            return;
                        }
                    }
                    return;
                }
            }
            ((ᛳᛷᲈᛴ) arrayList.get(0)).ᛸᛳᛱᛷ = true;
            if (this.ᛶᛱᛳᛸ) {
                ᲈᲇᛱᲀ(this.ᛶᛲᲈᲈ.ᲇᛲᛲᛳ, true);
                this.ᲇᲈᛷᲈ.ᲈᛵᲇᛶ();
            }
            this.ᛶᛲᲈᲈ = null;
            return;
        }
        int size4 = arrayList.size();
        for (int i4 = 0; i4 < size4; i4++) {
            if (ᛶᛸᛵᛶ.ᛲᛲᛸᲈ((ᛳᛷᲈᛴ) arrayList.get(i4))) {
                ᛳᛷᲈᛴ r13 = (ᛳᛷᲈᛴ) arrayList.get(0);
                r13.ᛸᛳᛱᛷ = true;
                this.ᛶᛲᲈᲈ = r13;
                if (!this.ᛶᛱᛳᛸ || (r4 = this.ᛸᛴᲈᛳ) == null) {
                    return;
                }
                ᛸᛳᛶᛱ r5 = new ᛸᛳᛶᛱ();
                ᲇᲇᛱᛱ r14 = new ᲇᲇᛱᛱ();
                ᛴᛵᲈᛷ.ᛶᛱᛳᛸ(this, ᲁᛸᲀᛷ.ᛵᲇᛴᲇ, new ᲇᲁᲁᲀ(new ᲁᛱᲀᲈ(r13, r14, (byte) 1), (byte) 3));
                if (!r14.ᛴᛱᛲᛵ) {
                    int i5 = ᛵᛴᛵ.ᲈᛵᲇᛶ;
                    ViewParent parent = ᛳᲁᛲᲁ.ᲇᲈᛷᲈ(this).getParent();
                    while (parent != null && (parent instanceof ViewGroup)) {
                        ViewGroup viewGroup = (ViewGroup) parent;
                        if (!viewGroup.shouldDelayChildPressedState()) {
                            parent = viewGroup.getParent();
                        }
                    }
                    this.ᲀᲈᛳᲁ = r5;
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛶᛵ(r4, r5, null, (byte) 1));
                    return;
                }
                this.ᲁᛱᲀᲈ = ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛴᛸᲁᛷ(r4, r5, this, null, (byte) 0));
                return;
            }
        }
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final boolean ᛸᲀᲇᛲ() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // yyds.ᲁᲈᛷᛴ
    public final boolean ᲁᛵᛵᛶ(KeyEvent keyEvent) {
        boolean z;
        int iNumberOfTrailingZeros;
        Object obj;
        ᲈᛸᲇᛴ();
        long j = ᛴᛵᲈᛷ.ᛶᛴᛵᲁ(keyEvent.getKeyCode());
        boolean z2 = this.ᛶᛱᛳᛸ;
        ᛸᲀᛶᛷ r6 = this.ᲇᛵᲀᛷ;
        int i = 1;
        if (z2 && ᛱᲈᛳᛲ.ᛵᛷᛶ(keyEvent) == 2 && ᛱᲈᛳᛲ.ᲁᛵᲀᛵ(keyEvent)) {
            if (!r6.ᲈᛵᲇᛶ(j)) {
                ᛸᛳᛶᛱ r3 = new ᛸᛳᛶᛱ();
                r6.ᛴᛱᛲᛵ(j, r3);
                if (this.ᛸᛴᲈᛳ == null) {
                    return true;
                }
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛳᲁᲇ(this, r3, null, (byte) 2));
                return true;
            }
        } else if (this.ᛶᛱᛳᛸ && ᛱᲈᛳᛲ.ᛵᛷᛶ(keyEvent) == 1 && ᛱᲈᛳᛲ.ᲁᛵᲀᛵ(keyEvent)) {
            int iHashCode = Long.hashCode(j) * (-862048943);
            int i2 = iHashCode ^ (iHashCode << 16);
            int i3 = i2 & 127;
            int i4 = r6.ᛸᛲᛵᲁ;
            int i5 = (i2 >>> 7) & i4;
            int i6 = 0;
            loop0: while (true) {
                long[] jArr = r6.ᛶᛴᛵᲁ;
                int i7 = i5 >> 3;
                int i8 = (i5 & 7) << 3;
                z = i;
                long j2 = (jArr[i7] >>> i8) | ((jArr[i7 + i] << (64 - i8)) & ((-i8) >> 63));
                long j3 = (((long) i3) * 72340172838076673L) ^ j2;
                long j4 = (j3 - 72340172838076673L) & (~j3);
                long j5 = -9187201950435737472L;
                long j6 = j4 & (-9187201950435737472L);
                while (j6 != 0) {
                    iNumberOfTrailingZeros = (i5 + (Long.numberOfTrailingZeros(j6) >> 3)) & i4;
                    long j7 = j5;
                    if (r6.ᲈᛵᲇᛶ[iNumberOfTrailingZeros] == j) {
                        break loop0;
                    }
                    j6 &= j6 - 1;
                    j5 = j7;
                }
                if ((j2 & ((~j2) << 6) & j5) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i6 += 8;
                i5 = (i5 + i6) & i4;
                i = z ? 1 : 0;
            }
            if (iNumberOfTrailingZeros >= 0) {
                r6.ᲇᛸᛵᛶ--;
                long[] jArr2 = r6.ᛶᛴᛵᲁ;
                int i9 = r6.ᛸᛲᛵᲁ;
                int i10 = iNumberOfTrailingZeros >> 3;
                int i11 = (iNumberOfTrailingZeros & 7) << 3;
                long j8 = (jArr2[i10] & (~(255 << i11))) | (254 << i11);
                jArr2[i10] = j8;
                jArr2[(((iNumberOfTrailingZeros - 7) & i9) + (i9 & 7)) >> 3] = j8;
                Object[] objArr = r6.ᲇᛲᛲᛳ;
                obj = objArr[iNumberOfTrailingZeros];
                objArr[iNumberOfTrailingZeros] = null;
            } else {
                obj = null;
            }
            ᛸᛳᛶᛱ r2 = (ᛸᛳᛶᛱ) obj;
            if (r2 != null) {
                if (this.ᛸᛴᲈᛳ != null) {
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛳᲁᲇ(this, r2, null, (byte) 3));
                }
                this.ᲇᲈᛷᲈ.ᲈᛵᲇᛶ();
            }
            if (r2 != null) {
                return z;
            }
            return false;
        }
        return false;
    }

    public final void ᲇᲀᛵᛴ(boolean z) {
        ᛲᛲᛷ r4 = null;
        if (z) {
            this.ᛶᛲᲈᲈ = null;
        } else {
            this.ᛵᛱᛲᛴ = null;
        }
        ᛶᛵᲁᛵ r1 = this.ᛸᛴᲈᛳ;
        if (r1 != null) {
            ᛲᛶᛵᛴ r0 = this.ᲁᛱᲀᲈ;
            if (r0 == null || !r0.ᲈᛵᲇᛶ()) {
                if ((z ? this.ᲀᲈᛳᲁ : this.ᲇᲀᛴᛸ) != null) {
                    ᲇᛳᛷᛸ r2 = new ᲇᛳᛷᛸ();
                    ᛵᛳᛵᛶ r3 = (ᛵᛳᛵᛶ) ((ᛲᲁᲇᛱ) ᛸᛲᛱᲀ()).ᛴᛱᛲᛵ.ᛳᲈᲁᛲ(ᛴᛶᛲᲀ.ᛲᛴᲁᛷ);
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᲇᛱᲈᛵ((Object) r1, (Object) r2, (Object) (r3 != null ? r3.ᲇᲈᛱᛵ(new ᲁᛱᲀᲈ(r1, r2, (byte) 0)) : null), r4, (byte) 0));
                }
            } else {
                ᛲᛶᛵᛴ r5 = this.ᲁᛱᲀᲈ;
                if (r5 != null) {
                    r5.ᲇᛲᛲᛳ(null);
                }
            }
            if (z) {
                this.ᲀᲈᛳᲁ = null;
            } else {
                this.ᲇᲀᛴᛸ = null;
            }
        }
    }

    @Override // yyds.ᲇᛳᛵᛲ
    public final void ᲇᲈᛷᲈ() {
    }

    public final void ᲈᛸᲇᛴ() {
        ᲁᛸᲁᛸ r0;
        if (this.ᲁᛵᛵᛶ != null || (r0 = this.ᲈᛴᛱᲇ) == null) {
            return;
        }
        ᛶᛵᲁᛵ r1 = this.ᛸᛴᲈᛳ;
        if (r1 == null) {
            r1 = new ᛶᛵᲁᛵ();
            this.ᛸᛴᲈᛳ = r1;
        }
        this.ᛳᲈᲁᛲ.ᛷᛵᲈᛱ(r1);
        ᛳᲈᲀᛳ r2 = r0.ᛶᛴᛵᲁ(this.ᛸᛴᲈᛳ);
        ᛸᛸᛶᲈ(r2);
        this.ᲁᛵᛵᛶ = r2;
    }

    public final void ᲈᲇᛱᲀ(long j, boolean z) {
        ᛶᛵᲁᛵ r4 = this.ᛸᛴᲈᛳ;
        if (r4 != null) {
            ᛲᛶᛵᛴ r1 = this.ᲁᛱᲀᲈ;
            if (r1 == null || !r1.ᲈᛵᲇᛶ()) {
                ᛸᛳᛶᛱ r10 = z ? this.ᲀᲈᛳᲁ : this.ᲇᲀᛴᛸ;
                if (r10 != null) {
                    ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᛶᛵ(r10, r4, null));
                }
            } else {
                r1.ᲇᛲᛲᛳ(null);
                ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᛸᛲᛱᲀ(), new ᲁᛳᛵᲀ(r1, j, r4, null));
            }
            if (z) {
                this.ᲀᲈᛳᲁ = null;
            } else {
                this.ᲇᲀᛴᛸ = null;
            }
        }
    }
}

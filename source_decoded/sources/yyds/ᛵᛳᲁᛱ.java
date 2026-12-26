package yyds;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᲁᛱ extends ᲁᛱᛵᲁ implements ᛶᲀᛲᛶ, ᛷᛵᲇᲈ, ᲇᛲᛳᛷ {
    public ᛱᛲᛴᲈ ᛱᛸᛷᛸ;
    public HashMap ᛲᲀᛳᛶ;
    public boolean ᛳᲈᲁᛲ;
    public ᛵᛶᲀᛶ ᛵᲇᛴᲇ;
    public boolean ᛶᛱᛳᛸ;
    public ᲈᲁᛶ ᛸᛴᲈᛳ;
    public ᲈᲇᛱᛶ ᲁᛵᛵᛶ;
    public ᛸᛱᲁᛶ ᲇᛵᲀᛷ;
    public ᛵᛶᲀᛶ ᲇᲀᛴᛸ;
    public int ᲇᲈᛷᲈ;
    public boolean ᲈᛴᛱᲇ;
    public String ᲈᛶᛱᛳ;

    public final boolean ᛲᛸᛱᛷ(int i) {
        ᛵᛶᲀᛶ r0 = this.ᲇᲀᛴᛸ;
        ᛵᛶᲀᛶ r1 = this.ᛵᲇᛴᲇ;
        ᛶᲀᛳᛲ r2 = new ᛶᲀᛳᛲ();
        r2.ᛴᛱᛲᛵ = r1;
        ᛴᛵᲈᛷ.ᛶᛱᛳᛸ(this, "StyleOuterNode", new ᛳᛵᲀᛸ(r2, i, r1));
        ᛵᛶᲀᛶ r5 = (ᛵᛶᲀᛶ) r2.ᛴᛱᛲᛵ;
        this.ᲇᲀᛴᛸ = r5;
        if (r0 == null) {
            return false;
        }
        return !r0.equals(r5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [yyds.ᛵᛲᛱᛴ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [yyds.ᛱᛲᛴᲈ] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // yyds.ᲇᛲᛳᛷ
    public final void ᛶᲈᛸ(ᛳᛷᛴᛱ r7) {
        ᛱᛲᛴᲈ r0 = this.ᛱᛸᛷᛸ;
        ?? r1 = r0;
        if (r0 == null) {
            final byte b = 0;
            ?? r2 = new ᲀᛸᲁᛱ(this) { // from class: yyds.ᛱᛲᛴᲈ
                public final /* synthetic */ ᛵᛳᲁᛱ ᛲᛲᛸᲈ;

                {
                    this.ᛲᛲᛸᲈ = this;
                }

                /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
                /* JADX WARN: Code duplicated, block: B:72:0x0253  */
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
                @Override // yyds.ᲀᛸᲁᛱ
                public final Object ᲁᲈᲁᛶ(Object obj) {
                    ᲇᲁᛴᲇ r8;
                    ᲇᲁᛴᲇ r9;
                    ᲇᲁᛴᲇ r5;
                    ᛶᛷᛶᲁ r6;
                    ᲈᲇᛱᛶ r30;
                    int i;
                    int i2;
                    boolean z;
                    byte b2 = b;
                    ᛵᛳᲁᛱ r3 = this.ᛲᛲᛸᲈ;
                    switch (b2) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            List list = (List) obj;
                            ᲈᲇᛱᛶ r4 = r3.ᛸᛸᛶᲈ();
                            ᛵᛶᲀᛶ r19 = ᛵᛶᲀᛶ.ᲈᛵᲇᛶ(r3.ᛵᲇᛴᲇ, ᲀᛷᛳᲇ.ᲁᲈᲁᛶ, 0L, null, 0L, 0, 0L, 16777214);
                            ᲀᲈᲈᲁ r10 = r4.ᛲᛴᲁᛷ;
                            if (r10 == null || (r6 = r4.ᛸᛳᛱᛷ) == null) {
                                r8 = null;
                                r9 = null;
                            } else {
                                ᲇᛶᛷᛵ r11 = new ᲇᛶᛷᛵ(r4.ᛶᛴᛵᲁ);
                                if (r4.ᲀᛵᛵᲁ == null || r4.ᲁᛱᲇᛳ == null) {
                                    r8 = null;
                                    r9 = null;
                                } else {
                                    long j = r4.ᲇᲈᛱᛵ & (-8589934589L);
                                    int i3 = r4.ᛴᛱᛲᛵ;
                                    boolean z2 = r4.ᲇᛸᛵᛶ;
                                    boolean z3 = r4.ᛸᛲᛵᲁ;
                                    ᲈᲁᛶ r12 = r4.ᲇᛲᛲᛳ;
                                    ᛶᛳᛲᲇ r20 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                                    ᛲᛵᲀᛲ r17 = new ᛲᛵᲀᛲ(r11, r19, r20, i3, z2, z3 ? 1 : 0, r6, r10, r12, j);
                                    ᲁᛴᛱᛵ r18 = new ᲁᛴᛱᛵ(r11, r19, r20, r6, r12);
                                    int i4 = r4.ᛴᛱᛲᛵ;
                                    boolean z4 = r4.ᛸᛲᛵᲁ;
                                    ᛱᛴᛴᛸ r13 = new ᛱᛴᛴᛸ();
                                    r13.ᲇᛲᛲᛳ = r18;
                                    r13.ᛶᛴᛵᲁ = i4;
                                    if (ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j) != 0 || ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j) != 0) {
                                        ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
                                    }
                                    ArrayList arrayList = new ArrayList();
                                    ArrayList arrayList2 = (ArrayList) r18.ᲁᲈᲁᛶ;
                                    int size = arrayList2.size();
                                    float f = 0.0f;
                                    int i5 = 0;
                                    int i6 = 0;
                                    while (true) {
                                        if (i5 < size) {
                                            ᛶᛷᲁᛳ r14 = (ᛶᛷᲁᛳ) arrayList2.get(i5);
                                            ᛴᛶᛳᲈ r15 = r14.ᛶᛴᛵᲁ;
                                            int i7 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
                                            if (ᛴᲁᛸᛵ.ᲈᛵᲇᛶ(j)) {
                                                r30 = r4;
                                                i2 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j) - ((int) Math.ceil(f));
                                                if (i2 < 0) {
                                                    i2 = 0;
                                                }
                                            } else {
                                                r30 = r4;
                                                i2 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
                                            }
                                            long j2 = ᛴᛸᛶᛶ.ᲈᛵᲇᛶ(i7, i2, 5);
                                            int i8 = size;
                                            float f2 = f;
                                            int i9 = i5;
                                            ᛱᲁᛲᛱ r16 = new ᛱᲁᛲᛱ(r15, r13.ᛶᛴᛵᲁ - i6, z4 ? 1 : 0, j2);
                                            float f3 = r16.ᲈᛵᲇᛶ() + f2;
                                            ᛶᛶᲈᛷ r110 = r16.ᛸᛲᛵᲁ;
                                            int i10 = i6 + r110.ᛴᛱᛲᛵ;
                                            i = i10;
                                            arrayList.add(new ᛱᛵᲈᲀ(r16, r14.ᲈᛵᲇᛶ, r14.ᲇᛲᛲᛳ, i6, i10, f2, f3));
                                            if (!r110.ᛸᛲᛵᲁ && (i != r13.ᛶᛴᛵᲁ || i9 == ᛸᲁᛴᛵ.ᛵᛷᛶ((ArrayList) ((ᲁᛴᛱᛵ) r13.ᲇᛲᛲᛳ).ᲁᲈᲁᛶ))) {
                                                i5 = i9 + 1;
                                                size = i8;
                                                i6 = i;
                                                f = f3;
                                                r4 = r30;
                                            }
                                        } else {
                                            r30 = r4;
                                            i = i6;
                                        }
                                    }
                                    r13.ᲈᛵᲇᛶ = i;
                                    r13.ᲇᛸᛵᛶ = arrayList;
                                    ArrayList arrayList3 = new ArrayList(arrayList.size());
                                    int size2 = arrayList.size();
                                    for (int i11 = 0; i11 < size2; i11++) {
                                        ᛱᛵᲈᲀ r21 = (ᛱᛵᲈᲀ) arrayList.get(i11);
                                        List list2 = r21.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
                                        ArrayList arrayList4 = new ArrayList(list2.size());
                                        int size3 = list2.size();
                                        int i12 = 0;
                                        while (i12 < size3) {
                                            ᲀᛸᛱᲇ r111 = (ᲀᛸᛱᲇ) list2.get(i12);
                                            arrayList4.add(r111 != null ? r111.ᛸᛲᛵᲁ(((long) Float.floatToRawIntBits(r21.ᛴᛱᛲᛵ)) & 4294967295L) : null);
                                            i12++;
                                            r13 = r13;
                                        }
                                        ᲁᛱᛶᛶ.ᛳᲁᲇ(arrayList4, arrayList3);
                                    }
                                    ᛱᛴᛴᛸ r112 = r13;
                                    if (arrayList3.size() < ((List) ((ᲁᛴᛱᛵ) r112.ᲇᛲᛲᛳ).ᛲᛲᛸᲈ).size()) {
                                        int size4 = ((List) ((ᲁᛴᛱᛵ) r112.ᲇᛲᛲᛳ).ᛲᛲᛸᲈ).size() - arrayList3.size();
                                        ArrayList arrayList5 = new ArrayList(size4);
                                        int i13 = 0;
                                        while (true) {
                                            r8 = null;
                                            if (i13 < size4) {
                                                arrayList5.add(null);
                                                i13++;
                                            } else {
                                                arrayList3 = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(arrayList3, arrayList5);
                                            }
                                        }
                                    } else {
                                        r8 = null;
                                    }
                                    r112.ᛸᛲᛵᲁ = arrayList3;
                                    r9 = new ᲇᲁᛴᲇ(r17, r112, r30.ᲁᲈᛳᛸ);
                                }
                            }
                            if (r9 != null) {
                                list.add(r9);
                                r5 = r9;
                            } else {
                                r5 = r8;
                            }
                            if (r5 != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        case 1:
                            String str = ((ᲇᛶᛷᛵ) obj).ᛲᛲᛸᲈ;
                            ᛸᛱᲁᛶ r22 = r3.ᲇᛵᲀᛷ;
                            if (r22 == null) {
                                ᛸᛱᲁᛶ r23 = new ᛸᛱᲁᛶ(r3.ᲈᛶᛱᛳ, str);
                                ᲈᲇᛱᛶ r24 = new ᲈᲇᛱᛶ(str, r3.ᛵᲇᛴᲇ, r3.ᛸᛴᲈᛳ, r3.ᲈᛴᛱᲇ ? 1 : 0, r3.ᛶᛱᛳᛸ, r3.ᲇᲈᛷᲈ, r3.ᛳᲈᲁᛲ ? 1 : 0);
                                r24.ᲈᛵᲇᛶ(r3.ᛸᛸᛶᲈ().ᛸᛳᛱᛷ);
                                r23.ᛸᛲᛵᲁ = r24;
                                r3.ᲇᛵᲀᛷ = r23;
                            } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, r22.ᲈᛵᲇᛶ)) {
                                r22.ᲈᛵᲇᛶ = str;
                                ᲈᲇᛱᛶ r25 = r22.ᛸᛲᛵᲁ;
                                if (r25 != null) {
                                    r25.ᲇᛲᛲᛳ(str, r3.ᛵᲇᛴᲇ, r3.ᛸᛴᲈᛳ, r3.ᲈᛴᛱᲇ ? 1 : 0, r3.ᛶᛱᛳᛸ, r3.ᲇᲈᛷᲈ, r3.ᛳᲈᲁᛲ ? 1 : 0);
                                }
                            }
                            ᛳᛱᛶᛸ.ᛵᛷᛶ(r3);
                            ᛶᛵᲈ.ᛸᛳᛶᲁ(r3);
                            ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r3);
                            return Boolean.TRUE;
                        default:
                            boolean zBooleanValue = ((Boolean) obj).booleanValue();
                            ᛸᛱᲁᛶ r26 = r3.ᲇᛵᲀᛷ;
                            if (r26 != null) {
                                r26.ᲇᛲᛲᛳ = zBooleanValue;
                                ᛳᛱᛶᛸ.ᛵᛷᛶ(r3);
                                ᛶᛵᲈ.ᛸᛳᛶᲁ(r3);
                                ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r3);
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                    }
                }
            };
            this.ᛱᛸᛷᛸ = r2;
            r1 = r2;
        }
        ᲇᛶᛷᛵ r3 = new ᲇᛶᛷᛵ(this.ᲈᛶᛱᛳ);
        ᛳᛲᲇᲇ[] r4 = ᛸᛷᲀᲈ.ᛶᛴᛵᲁ;
        r7.ᛶᛴᛵᲁ(ᛲᛵᲁᛷ.ᛲᲀᛳᛶ, Collections.singletonList(r3));
        ᛸᛱᲁᛶ r5 = this.ᲇᛵᲀᛷ;
        if (r5 != null) {
            boolean z = r5.ᲇᛲᛲᛳ;
            ᲀᛳᛱᲇ r6 = ᛲᛵᲁᛷ.ᲇᲀᛴᛸ;
            ᛳᛲᲇᲇ[] r8 = ᛸᛷᲀᲈ.ᛶᛴᛵᲁ;
            ᛳᛲᲇᲇ r9 = r8[17];
            r7.ᛶᛴᛵᲁ(r6, Boolean.valueOf(z));
            ᲇᛶᛷᛵ r10 = new ᲇᛶᛷᛵ(r5.ᲈᛵᲇᛶ);
            ᲀᛳᛱᲇ r11 = ᛲᛵᲁᛷ.ᲁᛵᛵᛶ;
            ᛳᛲᲇᲇ r12 = r8[16];
            r7.ᛶᛴᛵᲁ(r11, r10);
        }
        final byte b2 = 1;
        r7.ᛶᛴᛵᲁ(ᲈᛸᲇᲈ.ᛷᲈᛸᲀ, new ᛵᲈᛲᛴ(null, new ᲀᛸᲁᛱ(this) { // from class: yyds.ᛱᛲᛴᲈ
            public final /* synthetic */ ᛵᛳᲁᛱ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
            /* JADX WARN: Code duplicated, block: B:72:0x0253  */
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
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj) {
                ᲇᲁᛴᲇ r13;
                ᲇᲁᛴᲇ r14;
                ᲇᲁᛴᲇ r15;
                ᛶᛷᛶᲁ r16;
                ᲈᲇᛱᛶ r30;
                int i;
                int i2;
                boolean z2;
                byte b3 = b2;
                ᛵᛳᲁᛱ r17 = this.ᛲᛲᛸᲈ;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        List list = (List) obj;
                        ᲈᲇᛱᛶ r18 = r17.ᛸᛸᛶᲈ();
                        ᛵᛶᲀᛶ r19 = ᛵᛶᲀᛶ.ᲈᛵᲇᛶ(r17.ᛵᲇᛴᲇ, ᲀᛷᛳᲇ.ᲁᲈᲁᛶ, 0L, null, 0L, 0, 0L, 16777214);
                        ᲀᲈᲈᲁ r110 = r18.ᛲᛴᲁᛷ;
                        if (r110 == null || (r16 = r18.ᛸᛳᛱᛷ) == null) {
                            r13 = null;
                            r14 = null;
                        } else {
                            ᲇᛶᛷᛵ r111 = new ᲇᛶᛷᛵ(r18.ᛶᛴᛵᲁ);
                            if (r18.ᲀᛵᛵᲁ == null || r18.ᲁᛱᲇᛳ == null) {
                                r13 = null;
                                r14 = null;
                            } else {
                                long j = r18.ᲇᲈᛱᛵ & (-8589934589L);
                                int i3 = r18.ᛴᛱᛲᛵ;
                                boolean z3 = r18.ᲇᛸᛵᛶ;
                                boolean z4 = r18.ᛸᛲᛵᲁ;
                                ᲈᲁᛶ r112 = r18.ᲇᛲᛲᛳ;
                                ᛶᛳᛲᲇ r20 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                                ᛲᛵᲀᛲ r113 = new ᛲᛵᲀᛲ(r111, r19, r20, i3, z3, z4 ? 1 : 0, r16, r110, r112, j);
                                ᲁᛴᛱᛵ r114 = new ᲁᛴᛱᛵ(r111, r19, r20, r16, r112);
                                int i4 = r18.ᛴᛱᛲᛵ;
                                boolean z5 = r18.ᛸᛲᛵᲁ;
                                ᛱᛴᛴᛸ r115 = new ᛱᛴᛴᛸ();
                                r115.ᲇᛲᛲᛳ = r114;
                                r115.ᛶᛴᛵᲁ = i4;
                                if (ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j) != 0 || ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j) != 0) {
                                    ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
                                }
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = (ArrayList) r114.ᲁᲈᲁᛶ;
                                int size = arrayList2.size();
                                float f = 0.0f;
                                int i5 = 0;
                                int i6 = 0;
                                while (true) {
                                    if (i5 < size) {
                                        ᛶᛷᲁᛳ r116 = (ᛶᛷᲁᛳ) arrayList2.get(i5);
                                        ᛴᛶᛳᲈ r117 = r116.ᛶᛴᛵᲁ;
                                        int i7 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
                                        if (ᛴᲁᛸᛵ.ᲈᛵᲇᛶ(j)) {
                                            r30 = r18;
                                            i2 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j) - ((int) Math.ceil(f));
                                            if (i2 < 0) {
                                                i2 = 0;
                                            }
                                        } else {
                                            r30 = r18;
                                            i2 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
                                        }
                                        long j2 = ᛴᛸᛶᛶ.ᲈᛵᲇᛶ(i7, i2, 5);
                                        int i8 = size;
                                        float f2 = f;
                                        int i9 = i5;
                                        ᛱᲁᛲᛱ r118 = new ᛱᲁᛲᛱ(r117, r115.ᛶᛴᛵᲁ - i6, z5 ? 1 : 0, j2);
                                        float f3 = r118.ᲈᛵᲇᛶ() + f2;
                                        ᛶᛶᲈᛷ r119 = r118.ᛸᛲᛵᲁ;
                                        int i10 = i6 + r119.ᛴᛱᛲᛵ;
                                        i = i10;
                                        arrayList.add(new ᛱᛵᲈᲀ(r118, r116.ᲈᛵᲇᛶ, r116.ᲇᛲᛲᛳ, i6, i10, f2, f3));
                                        if (!r119.ᛸᛲᛵᲁ && (i != r115.ᛶᛴᛵᲁ || i9 == ᛸᲁᛴᛵ.ᛵᛷᛶ((ArrayList) ((ᲁᛴᛱᛵ) r115.ᲇᛲᛲᛳ).ᲁᲈᲁᛶ))) {
                                            i5 = i9 + 1;
                                            size = i8;
                                            i6 = i;
                                            f = f3;
                                            r18 = r30;
                                        }
                                    } else {
                                        r30 = r18;
                                        i = i6;
                                    }
                                }
                                r115.ᲈᛵᲇᛶ = i;
                                r115.ᲇᛸᛵᛶ = arrayList;
                                ArrayList arrayList3 = new ArrayList(arrayList.size());
                                int size2 = arrayList.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    ᛱᛵᲈᲀ r21 = (ᛱᛵᲈᲀ) arrayList.get(i11);
                                    List list2 = r21.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
                                    ArrayList arrayList4 = new ArrayList(list2.size());
                                    int size3 = list2.size();
                                    int i12 = 0;
                                    while (i12 < size3) {
                                        ᲀᛸᛱᲇ r1110 = (ᲀᛸᛱᲇ) list2.get(i12);
                                        arrayList4.add(r1110 != null ? r1110.ᛸᛲᛵᲁ(((long) Float.floatToRawIntBits(r21.ᛴᛱᛲᛵ)) & 4294967295L) : null);
                                        i12++;
                                        r115 = r115;
                                    }
                                    ᲁᛱᛶᛶ.ᛳᲁᲇ(arrayList4, arrayList3);
                                }
                                ᛱᛴᛴᛸ r1111 = r115;
                                if (arrayList3.size() < ((List) ((ᲁᛴᛱᛵ) r1111.ᲇᛲᛲᛳ).ᛲᛲᛸᲈ).size()) {
                                    int size4 = ((List) ((ᲁᛴᛱᛵ) r1111.ᲇᛲᛲᛳ).ᛲᛲᛸᲈ).size() - arrayList3.size();
                                    ArrayList arrayList5 = new ArrayList(size4);
                                    int i13 = 0;
                                    while (true) {
                                        r13 = null;
                                        if (i13 < size4) {
                                            arrayList5.add(null);
                                            i13++;
                                        } else {
                                            arrayList3 = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(arrayList3, arrayList5);
                                        }
                                    }
                                } else {
                                    r13 = null;
                                }
                                r1111.ᛸᛲᛵᲁ = arrayList3;
                                r14 = new ᲇᲁᛴᲇ(r113, r1111, r30.ᲁᲈᛳᛸ);
                            }
                        }
                        if (r14 != null) {
                            list.add(r14);
                            r15 = r14;
                        } else {
                            r15 = r13;
                        }
                        if (r15 != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 1:
                        String str = ((ᲇᛶᛷᛵ) obj).ᛲᛲᛸᲈ;
                        ᛸᛱᲁᛶ r22 = r17.ᲇᛵᲀᛷ;
                        if (r22 == null) {
                            ᛸᛱᲁᛶ r23 = new ᛸᛱᲁᛶ(r17.ᲈᛶᛱᛳ, str);
                            ᲈᲇᛱᛶ r24 = new ᲈᲇᛱᛶ(str, r17.ᛵᲇᛴᲇ, r17.ᛸᛴᲈᛳ, r17.ᲈᛴᛱᲇ ? 1 : 0, r17.ᛶᛱᛳᛸ, r17.ᲇᲈᛷᲈ, r17.ᛳᲈᲁᛲ ? 1 : 0);
                            r24.ᲈᛵᲇᛶ(r17.ᛸᛸᛶᲈ().ᛸᛳᛱᛷ);
                            r23.ᛸᛲᛵᲁ = r24;
                            r17.ᲇᛵᲀᛷ = r23;
                        } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, r22.ᲈᛵᲇᛶ)) {
                            r22.ᲈᛵᲇᛶ = str;
                            ᲈᲇᛱᛶ r25 = r22.ᛸᛲᛵᲁ;
                            if (r25 != null) {
                                r25.ᲇᛲᛲᛳ(str, r17.ᛵᲇᛴᲇ, r17.ᛸᛴᲈᛳ, r17.ᲈᛴᛱᲇ ? 1 : 0, r17.ᛶᛱᛳᛸ, r17.ᲇᲈᛷᲈ, r17.ᛳᲈᲁᛲ ? 1 : 0);
                            }
                        }
                        ᛳᛱᛶᛸ.ᛵᛷᛶ(r17);
                        ᛶᛵᲈ.ᛸᛳᛶᲁ(r17);
                        ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r17);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ᛸᛱᲁᛶ r26 = r17.ᲇᛵᲀᛷ;
                        if (r26 != null) {
                            r26.ᲇᛲᛲᛳ = zBooleanValue;
                            ᛳᛱᛶᛸ.ᛵᛷᛶ(r17);
                            ᛶᛵᲈ.ᛸᛳᛶᲁ(r17);
                            ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r17);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        final byte b3 = 2;
        r7.ᛶᛴᛵᲁ(ᲈᛸᲇᲈ.ᲁᲈᛳᛸ, new ᛵᲈᛲᛴ(null, new ᲀᛸᲁᛱ(this) { // from class: yyds.ᛱᛲᛴᲈ
            public final /* synthetic */ ᛵᛳᲁᛱ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = this;
            }

            /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
            /* JADX WARN: Code duplicated, block: B:72:0x0253  */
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
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj) {
                ᲇᲁᛴᲇ r13;
                ᲇᲁᛴᲇ r14;
                ᲇᲁᛴᲇ r15;
                ᛶᛷᛶᲁ r16;
                ᲈᲇᛱᛶ r30;
                int i;
                int i2;
                boolean z2;
                byte b4 = b3;
                ᛵᛳᲁᛱ r17 = this.ᛲᛲᛸᲈ;
                switch (b4) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        List list = (List) obj;
                        ᲈᲇᛱᛶ r18 = r17.ᛸᛸᛶᲈ();
                        ᛵᛶᲀᛶ r19 = ᛵᛶᲀᛶ.ᲈᛵᲇᛶ(r17.ᛵᲇᛴᲇ, ᲀᛷᛳᲇ.ᲁᲈᲁᛶ, 0L, null, 0L, 0, 0L, 16777214);
                        ᲀᲈᲈᲁ r110 = r18.ᛲᛴᲁᛷ;
                        if (r110 == null || (r16 = r18.ᛸᛳᛱᛷ) == null) {
                            r13 = null;
                            r14 = null;
                        } else {
                            ᲇᛶᛷᛵ r111 = new ᲇᛶᛷᛵ(r18.ᛶᛴᛵᲁ);
                            if (r18.ᲀᛵᛵᲁ == null || r18.ᲁᛱᲇᛳ == null) {
                                r13 = null;
                                r14 = null;
                            } else {
                                long j = r18.ᲇᲈᛱᛵ & (-8589934589L);
                                int i3 = r18.ᛴᛱᛲᛵ;
                                boolean z3 = r18.ᲇᛸᛵᛶ;
                                boolean z4 = r18.ᛸᛲᛵᲁ;
                                ᲈᲁᛶ r112 = r18.ᲇᛲᛲᛳ;
                                ᛶᛳᛲᲇ r20 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                                ᛲᛵᲀᛲ r113 = new ᛲᛵᲀᛲ(r111, r19, r20, i3, z3, z4 ? 1 : 0, r16, r110, r112, j);
                                ᲁᛴᛱᛵ r114 = new ᲁᛴᛱᛵ(r111, r19, r20, r16, r112);
                                int i4 = r18.ᛴᛱᛲᛵ;
                                boolean z5 = r18.ᛸᛲᛵᲁ;
                                ᛱᛴᛴᛸ r115 = new ᛱᛴᛴᛸ();
                                r115.ᲇᛲᛲᛳ = r114;
                                r115.ᛶᛴᛵᲁ = i4;
                                if (ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j) != 0 || ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j) != 0) {
                                    ᛲᛶᲈᛳ.ᛶᛴᛵᲁ("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
                                }
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = (ArrayList) r114.ᲁᲈᲁᛶ;
                                int size = arrayList2.size();
                                float f = 0.0f;
                                int i5 = 0;
                                int i6 = 0;
                                while (true) {
                                    if (i5 < size) {
                                        ᛶᛷᲁᛳ r116 = (ᛶᛷᲁᛳ) arrayList2.get(i5);
                                        ᛴᛶᛳᲈ r117 = r116.ᛶᛴᛵᲁ;
                                        int i7 = ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j);
                                        if (ᛴᲁᛸᛵ.ᲈᛵᲇᛶ(j)) {
                                            r30 = r18;
                                            i2 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j) - ((int) Math.ceil(f));
                                            if (i2 < 0) {
                                                i2 = 0;
                                            }
                                        } else {
                                            r30 = r18;
                                            i2 = ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j);
                                        }
                                        long j2 = ᛴᛸᛶᛶ.ᲈᛵᲇᛶ(i7, i2, 5);
                                        int i8 = size;
                                        float f2 = f;
                                        int i9 = i5;
                                        ᛱᲁᛲᛱ r118 = new ᛱᲁᛲᛱ(r117, r115.ᛶᛴᛵᲁ - i6, z5 ? 1 : 0, j2);
                                        float f3 = r118.ᲈᛵᲇᛶ() + f2;
                                        ᛶᛶᲈᛷ r119 = r118.ᛸᛲᛵᲁ;
                                        int i10 = i6 + r119.ᛴᛱᛲᛵ;
                                        i = i10;
                                        arrayList.add(new ᛱᛵᲈᲀ(r118, r116.ᲈᛵᲇᛶ, r116.ᲇᛲᛲᛳ, i6, i10, f2, f3));
                                        if (!r119.ᛸᛲᛵᲁ && (i != r115.ᛶᛴᛵᲁ || i9 == ᛸᲁᛴᛵ.ᛵᛷᛶ((ArrayList) ((ᲁᛴᛱᛵ) r115.ᲇᛲᛲᛳ).ᲁᲈᲁᛶ))) {
                                            i5 = i9 + 1;
                                            size = i8;
                                            i6 = i;
                                            f = f3;
                                            r18 = r30;
                                        }
                                    } else {
                                        r30 = r18;
                                        i = i6;
                                    }
                                }
                                r115.ᲈᛵᲇᛶ = i;
                                r115.ᲇᛸᛵᛶ = arrayList;
                                ArrayList arrayList3 = new ArrayList(arrayList.size());
                                int size2 = arrayList.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    ᛱᛵᲈᲀ r21 = (ᛱᛵᲈᲀ) arrayList.get(i11);
                                    List list2 = r21.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ;
                                    ArrayList arrayList4 = new ArrayList(list2.size());
                                    int size3 = list2.size();
                                    int i12 = 0;
                                    while (i12 < size3) {
                                        ᲀᛸᛱᲇ r1110 = (ᲀᛸᛱᲇ) list2.get(i12);
                                        arrayList4.add(r1110 != null ? r1110.ᛸᛲᛵᲁ(((long) Float.floatToRawIntBits(r21.ᛴᛱᛲᛵ)) & 4294967295L) : null);
                                        i12++;
                                        r115 = r115;
                                    }
                                    ᲁᛱᛶᛶ.ᛳᲁᲇ(arrayList4, arrayList3);
                                }
                                ᛱᛴᛴᛸ r1111 = r115;
                                if (arrayList3.size() < ((List) ((ᲁᛴᛱᛵ) r1111.ᲇᛲᛲᛳ).ᛲᛲᛸᲈ).size()) {
                                    int size4 = ((List) ((ᲁᛴᛱᛵ) r1111.ᲇᛲᛲᛳ).ᛲᛲᛸᲈ).size() - arrayList3.size();
                                    ArrayList arrayList5 = new ArrayList(size4);
                                    int i13 = 0;
                                    while (true) {
                                        r13 = null;
                                        if (i13 < size4) {
                                            arrayList5.add(null);
                                            i13++;
                                        } else {
                                            arrayList3 = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(arrayList3, arrayList5);
                                        }
                                    }
                                } else {
                                    r13 = null;
                                }
                                r1111.ᛸᛲᛵᲁ = arrayList3;
                                r14 = new ᲇᲁᛴᲇ(r113, r1111, r30.ᲁᲈᛳᛸ);
                            }
                        }
                        if (r14 != null) {
                            list.add(r14);
                            r15 = r14;
                        } else {
                            r15 = r13;
                        }
                        if (r15 != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    case 1:
                        String str = ((ᲇᛶᛷᛵ) obj).ᛲᛲᛸᲈ;
                        ᛸᛱᲁᛶ r22 = r17.ᲇᛵᲀᛷ;
                        if (r22 == null) {
                            ᛸᛱᲁᛶ r23 = new ᛸᛱᲁᛶ(r17.ᲈᛶᛱᛳ, str);
                            ᲈᲇᛱᛶ r24 = new ᲈᲇᛱᛶ(str, r17.ᛵᲇᛴᲇ, r17.ᛸᛴᲈᛳ, r17.ᲈᛴᛱᲇ ? 1 : 0, r17.ᛶᛱᛳᛸ, r17.ᲇᲈᛷᲈ, r17.ᛳᲈᲁᛲ ? 1 : 0);
                            r24.ᲈᛵᲇᛶ(r17.ᛸᛸᛶᲈ().ᛸᛳᛱᛷ);
                            r23.ᛸᛲᛵᲁ = r24;
                            r17.ᲇᛵᲀᛷ = r23;
                        } else if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, r22.ᲈᛵᲇᛶ)) {
                            r22.ᲈᛵᲇᛶ = str;
                            ᲈᲇᛱᛶ r25 = r22.ᛸᛲᛵᲁ;
                            if (r25 != null) {
                                r25.ᲇᛲᛲᛳ(str, r17.ᛵᲇᛴᲇ, r17.ᛸᛴᲈᛳ, r17.ᲈᛴᛱᲇ ? 1 : 0, r17.ᛶᛱᛳᛸ, r17.ᲇᲈᛷᲈ, r17.ᛳᲈᲁᛲ ? 1 : 0);
                            }
                        }
                        ᛳᛱᛶᛸ.ᛵᛷᛶ(r17);
                        ᛶᛵᲈ.ᛸᛳᛶᲁ(r17);
                        ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r17);
                        return Boolean.TRUE;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        ᛸᛱᲁᛶ r26 = r17.ᲇᛵᲀᛷ;
                        if (r26 != null) {
                            r26.ᲇᛲᛲᛳ = zBooleanValue;
                            ᛳᛱᛶᛸ.ᛵᛷᛶ(r17);
                            ᛶᛵᲈ.ᛸᛳᛶᲁ(r17);
                            ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r17);
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                }
            }
        }));
        r7.ᛶᛴᛵᲁ(ᲈᛸᲇᲈ.ᛶᛲᲁᲀ, new ᛵᲈᛲᛴ(null, new ᛷᲀᛴᛱ(this, (byte) 27)));
        r7.ᛶᛴᛵᲁ(ᲈᛸᲇᲈ.ᛶᛴᛵᲁ, new ᛵᲈᛲᛴ(null, r1));
    }

    public final ᲈᲇᛱᛶ ᛸᛸᛶᲈ() {
        ᛵᛶᲀᛶ r0 = this.ᲇᲀᛴᛸ;
        if (r0 == null) {
            r0 = this.ᛵᲇᛴᲇ;
        }
        ᛵᛶᲀᛶ r3 = r0;
        ᲈᲇᛱᛶ r1 = this.ᲁᛵᛵᛶ;
        if (r1 != null) {
            return r1;
        }
        String str = this.ᲈᛶᛱᛳ;
        ᲈᲁᛶ r4 = this.ᛸᛴᲈᛳ;
        boolean z = this.ᲈᛴᛱᲇ;
        ᲈᲇᛱᛶ r2 = new ᲈᲇᛱᛶ(str, r3, r4, z ? 1 : 0, this.ᛶᛱᛳᛸ, this.ᲇᲈᛷᲈ, this.ᛳᲈᲁᛲ ? 1 : 0);
        this.ᲁᛵᛵᛶ = r2;
        return r2;
    }

    @Override // yyds.ᲁᛱᛵᲁ
    public final boolean ᛸᲀᲇᛲ() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0013  */
    @Override // yyds.ᛷᛵᲇᲈ
    public final void ᲇᛳᛸᛱ(ᛸᛸᛲᛳ r11) {
        ᲈᲇᛱᛶ r0;
        if (this.ᲁᛵᲀᛵ) {
            ᛸᛱᲁᛶ r1 = this.ᲇᛵᲀᛷ;
            if (r1 == null) {
                r0 = ᛸᛸᛶᲈ();
            } else {
                if (!r1.ᲇᛲᛲᛳ) {
                    r1 = null;
                }
                if (r1 == null || (r0 = r1.ᛸᛲᛵᲁ) == null) {
                    r0 = ᛸᛸᛶᲈ();
                }
            }
            ᛱᲁᛲᛱ r2 = r0.ᲀᛵᛵᲁ;
            if (r2 == null) {
                ᲁᲀᲀᲈ.ᲈᛵᲇᛶ("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.ᲁᛵᛵᛶ + ", textSubstitution=" + this.ᲇᛵᲀᛷ + ')');
                throw new ᲀᛸᛳᲀ();
            }
            ᛱᲀᛱᲈ r3 = r11.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ.ᛵᛷᛶ();
            boolean z = r0.ᛷᲈᛸᲀ;
            if (z) {
                long j = r0.ᲁᲈᛳᛸ;
                r3.ᛸᛳᛱᛷ();
                r3.ᲇᛸᛵᛶ(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
            }
            try {
                ᛲᛸᛱᛷ(2);
                ᛵᛶᲀᛶ r4 = this.ᲇᲀᛴᛸ;
                if (r4 == null) {
                    r4 = this.ᛵᲇᛴᲇ;
                }
                ᛳᛸᛶᛶ r10 = r4.ᛶᛴᛵᲁ;
                ᛳᛲᛶᲈ r5 = r10.ᛶᛲᲁᲀ;
                if (r5 == null) {
                    r5 = ᛳᛲᛶᲈ.ᲈᛵᲇᛶ;
                }
                ᛳᛲᛶᲈ r6 = r5;
                ᲈᲁᛴᛱ r7 = r10.ᲁᛱᲇᛳ;
                if (r7 == null) {
                    r7 = ᲈᲁᛴᛱ.ᛸᛲᛵᲁ;
                }
                ᲈᲁᛴᛱ r8 = r7;
                ᛸᲁᛴᛵ r9 = r10.ᛲᛴᲁᛷ;
                if (r9 == null) {
                    r9 = ᛷᲈᛵᛶ.ᲁᲈᛳᛸ;
                }
                ᛸᲁᛴᛵ r12 = r9;
                ᛵᛶᲈᛱ r13 = r10.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ();
                if (r13 != null) {
                    r2.ᲇᛸᛵᛶ(r3, r13, r4.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.ᲀᛵᛵᲁ(), r8, r6, r12);
                } else {
                    long j2 = ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
                    if (j2 == 16) {
                        j2 = r4.ᛶᛴᛵᲁ() != 16 ? r4.ᛶᛴᛵᲁ() : ᲀᛷᛳᲇ.ᲈᛵᲇᛶ;
                    }
                    ᛴᛶᛳᲈ r14 = r2.ᛶᛴᛵᲁ;
                    ᲈᛸᲀᛲ r15 = r14.ᛲᛲᛸᲈ;
                    byte b = r15.ᲇᛲᛲᛳ;
                    r15.ᛸᛲᛵᲁ(j2);
                    r15.ᛴᛱᛲᛵ(r8);
                    r15.ᛲᛲᛸᲈ(r6);
                    r15.ᲇᛸᛵᛶ(r12);
                    r15.ᲈᛵᲇᛶ(3);
                    r2.ᛸᛲᛵᲁ(r3);
                    r14.ᛲᛲᛸᲈ.ᲈᛵᲇᛶ(b);
                }
            } finally {
                if (z) {
                    r3.ᛲᛲᛸᲈ();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:3:0x0006, B:5:0x000c, B:7:0x0010, B:8:0x0012, B:9:0x0026, B:11:0x002a, B:15:0x0031, B:18:0x0039, B:20:0x0048, B:21:0x004b, B:23:0x0052, B:25:0x005d, B:26:0x0064, B:27:0x008e, B:17:0x0035), top: B:33:0x0006 }] */
    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r11, ᛲᲈᲀᲇ r12, long j) {
        ᲈᲇᛱᛶ r1;
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            if (ᛲᛸᛱᛷ(1)) {
                ᛵᛶᲀᛶ r2 = this.ᲇᲀᛴᛸ;
                if (r2 == null) {
                    r2 = this.ᛵᲇᛴᲇ;
                }
                ᛵᛶᲀᛶ r3 = r2;
                ᛸᛸᛶᲈ().ᲇᛲᛲᛳ(this.ᲈᛶᛱᛳ, r3, this.ᛸᛴᲈᛳ, this.ᲈᛴᛱᲇ ? 1 : 0, this.ᛶᛱᛳᛸ, this.ᲇᲈᛷᲈ, this.ᛳᲈᲁᛲ ? 1 : 0);
            }
            ᛸᛱᲁᛶ r4 = this.ᲇᛵᲀᛷ;
            if (r4 == null) {
                r1 = ᛸᛸᛶᲈ();
            } else {
                if (!r4.ᲇᛲᛲᛳ) {
                    r4 = null;
                }
                if (r4 == null || (r1 = r4.ᛸᛲᛵᲁ) == null) {
                    r1 = ᛸᛸᛶᲈ();
                }
            }
            r1.ᲈᛵᲇᛶ(r11);
            boolean z = r1.ᛶᛴᛵᲁ(j, r11.getLayoutDirection());
            ᛴᛶᛳᲈ r14 = r1.ᲁᛱᲇᛳ;
            if (r14 != null) {
                r14.ᛶᛴᛵᲁ();
            }
            ᛱᲁᛲᛱ r15 = r1.ᲀᛵᛵᲁ;
            long j2 = r1.ᲁᲈᛳᛸ;
            if (z) {
                ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(this, 2).ᛶᛴᛵᛷ();
                HashMap map = this.ᛲᲀᛳᛶ;
                if (map == null) {
                    map = new HashMap(2);
                    this.ᛲᲀᛳᛶ = map;
                }
                map.put(ᛳᛴᛷᛲ.ᛶᛴᛵᲁ, Integer.valueOf(Math.round(r15.ᛸᛲᛵᲁ.ᲈᛵᲇᛶ(0))));
                ᛳᛵᛳᛷ r5 = ᛳᛴᛷᛲ.ᲈᛵᲇᛶ;
                ᛶᛶᲈᛷ r16 = r15.ᛸᛲᛵᲁ;
                map.put(r5, Integer.valueOf(Math.round(r16.ᲈᛵᲇᛶ(r16.ᛴᛱᛲᛵ - 1))));
            }
            int i = (int) (j2 >> 32);
            int i2 = (int) (j2 & 4294967295L);
            return r11.ᲀᛷᛲᲈ(i, i2, this.ᛲᲀᛳᛶ, null, new ᛳᛱᛱᛷ(r12.ᲇᛸᛵᛶ(ᛱᛶᲀᲁ.ᛲᛴᲁᛷ(i, i, i2, i2)), (byte) 2));
        } finally {
            Trace.endSection();
        }
    }
}

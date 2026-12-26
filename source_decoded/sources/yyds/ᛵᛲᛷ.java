package yyds;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛲᛷ implements ᲁᛱᲈᛷ, ᲇᲁᛶᛱ {
    public final ᛸᲇᛲᲀ ᛶᛴᛵᲁ;

    public ᛵᛲᛷ(ᛸᲇᛲᲀ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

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
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛲᛷ) || !this.ᛶᛴᛵᲁ.equals(((ᛵᛲᛷ) obj).ᛶᛴᛵᲁ)) {
            return false;
        }
        ᲈᛳᛷᛴ r1 = ᛶᲀᲇᛶ.ᲈᛶᛱᛳ;
        return r1.equals(r1);
    }

    public final int hashCode() {
        return (this.ᛶᛴᛵᲁ.hashCode() * 31) - 1082130432;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.ᛶᛴᛵᲁ + ", horizontalAlignment=" + ᛶᲀᲇᛶ.ᲈᛶᛱᛳ + ')';
    }

    @Override // yyds.ᲁᛱᲈᛷ
    public final ᛸᛳᛸᛷ ᛴᛱᛲᛵ(ᛱ r11, List list, long j) {
        return ᛵᛳᲁᲈ.ᲁᛵᲀᛵ(this, ᛴᲁᛸᛵ.ᲁᲈᲁᛶ(j), ᛴᲁᛸᛵ.ᛸᛳᛱᛷ(j), ᛴᲁᛸᛵ.ᛴᛱᛲᛵ(j), ᛴᲁᛸᛵ.ᛲᛲᛸᲈ(j), r11.ᛲᲀᛳᛶ(this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ()), r11, list, new ᛳᛱ[list.size()], list.size());
    }

    @Override // yyds.ᲇᲁᛶᛱ
    public final int ᛶᛴᛵᲁ(ᛳᛱ r1) {
        return r1.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᲇᲁᛶᛱ
    public final void ᛸᛲᛵᲁ(int i, ᛱ r2, int[] iArr, int[] iArr2) {
        this.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(i, r2, iArr, iArr2);
    }

    @Override // yyds.ᲇᲁᛶᛱ
    public final long ᲇᛲᛲᛳ(int i, int i2, int i3, boolean z) {
        return !z ? ᛴᛸᛶᛶ.ᛶᛴᛵᲁ(0, i3, i, i2) : ᛱᛶᲀᲁ.ᲁᛱᲇᛳ(0, i3, i, i2);
    }

    @Override // yyds.ᲇᲁᛶᛱ
    public final int ᲇᛸᛵᛶ(ᛳᛱ r1) {
        return r1.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᲇᲁᛶᛱ
    public final ᛸᛳᛸᛷ ᲈᛵᲇᛶ(ᛳᛱ[] r7, ᛱ r8, int[] iArr, int i, int i2) {
        return r8.ᲀᛱᛶ(i2, i, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, new ᲇᛱᛷᲈ(r7, this, i2, r8, iArr));
    }
}

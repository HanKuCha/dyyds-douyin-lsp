package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛲᛱᛷ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;
    public final ᛷᲁᲇᛷ ᲈᛵᲇᛶ;

    public ᛱᛲᛱᛷ(ᲀᛸᲁᛱ r1, ᛷᲁᲇᛷ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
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
        if (!(obj instanceof ᛱᛲᛱᛷ)) {
            return false;
        }
        ᛱᛲᛱᛷ r4 = (ᛱᛲᛱᛷ) obj;
        ᛳᛸᛷᛴ r1 = ᛶᲀᲇᛶ.ᛵᛷᛶ;
        return r1.equals(r1) && this.ᛶᛴᛵᲁ.equals(r4.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r4.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = this.ᛶᛴᛵᲁ.hashCode();
        return ((this.ᲈᛵᲇᛶ.hashCode() + ((iHashCode + (((1065353216 * 31) + 1065353216) * 31)) * 31)) * 31) + 1231;
    }

    public final String toString() {
        return "ChangeSize(alignment=" + ᛶᲀᲇᛶ.ᛵᛷᛶ + ", size=" + this.ᛶᛴᛵᲁ + ", animationSpec=" + this.ᲈᛵᲇᛶ + ", clip=true)";
    }
}

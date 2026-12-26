package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᲁᛵᛷ {
    public static final ᛵᛲᛷ ᛶᛴᛵᲁ = new ᛵᛲᛷ(ᛳᛲᛵᲁ.ᲈᛵᲇᛶ);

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
    public static final ᛵᛲᛷ ᛶᛴᛵᲁ(ᛸᲇᛲᲀ r4, ᛶᲁᲀᲁ r5, int i) {
        ᲈᛳᛷᛴ r0 = ᛶᲀᲇᛶ.ᲈᛶᛱᛳ;
        if (r4.equals(ᛳᛲᛵᲁ.ᲈᛵᲇᛶ) && r0.equals(r0)) {
            r5.ᛷᲀᛸᛶ(-1446604504);
            r5.ᲇᲈᛱᛵ(false);
            return ᛶᛴᛵᲁ;
        }
        r5.ᛷᲀᛸᛶ(-1446550657);
        boolean z = ((((i & 14) ^ 6) > 4 && r5.ᛴᛱᛲᛵ(r4)) || (i & 6) == 4) | r5.ᛴᛱᛲᛵ(r0);
        Object obj = r5.ᛶᛲᲈᲈ();
        if (z || obj == ᛷᲈᲀᛵ.ᛶᛴᛵᲁ) {
            obj = new ᛵᛲᛷ(r4);
            r5.ᲇᛴᲈᲈ(obj);
        }
        ᛵᛲᛷ r1 = (ᛵᛲᛷ) obj;
        r5.ᲇᲈᛱᛵ(false);
        return r1;
    }
}

package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛶᛳᲇ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public /* synthetic */ Object ᛲᛴᲁᛷ;
    public final /* synthetic */ ᲇᛱᲈᛵ ᛵᛷᛶ;
    public ᛲᛶᛵᛸ ᛶᛲᲁᲀ;
    public Object ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛶᲁ;
    public ᲈᛶᛶᛳ ᲀᛵᛵᲁ;
    public byte ᲁᛱᲇᛳ;
    public Object ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛲᛶᛵᛸ ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛷᛶᛳᲇ(ᛲᛶᛵᛸ r1, ᲇᛱᲈᛵ r2, Object obj, ᛲᛲᛷ r4) {
        super(2, r4);
        this.ᲇᲈᛱᛵ = r1;
        this.ᛵᛷᛶ = r2;
        this.ᛸᛳᛶᲁ = obj;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛷᛶᛳᲇ.ᛲᛴᲁᛷ(java.lang.Object):java.lang.Object");
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛷᛶᛳᲇ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r5) {
        ᛷᛶᛳᲇ r0 = new ᛷᛶᛳᲇ(this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, r5);
        r0.ᛲᛴᲁᛷ = obj;
        return r0;
    }
}

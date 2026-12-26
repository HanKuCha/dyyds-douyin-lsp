package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᛳᲈ extends ᲇᲇᛴ implements ᛶᲀᲇᲁ {
    public long ᛲᛲᛸᲈ;
    public /* synthetic */ ᛲᛲᛷ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᲈᛱᛴᲀ ᲀᛵᛵᲁ;
    public boolean ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛵᛳᲈ(ᲈᛱᛴᲀ r1, ᛲᛲᛷ r2) {
        super(r2);
        this.ᲀᛵᛵᲁ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0046 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003b -> B:12:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r6.ᲁᲈᲁᛶ
            r1 = 1
            if (r0 == 0) goto L18
            if (r0 != r1) goto L11
            long r2 = r6.ᛲᛲᛸᲈ
            yyds.ᛲᛲᛷ r0 = r6.ᛸᛳᛱᛷ
            yyds.ᛴᛶᛵᲁ r0 = (yyds.ᛴᛶᛵᲁ) r0
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r7)
            goto L3e
        L11:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            yyds.ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(r6)
            r6 = 0
            return r6
        L18:
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r7)
            yyds.ᛲᛲᛷ r7 = r6.ᛸᛳᛱᛷ
            yyds.ᛴᛶᛵᲁ r7 = (yyds.ᛴᛶᛵᲁ) r7
            yyds.ᲈᛱᛴᲀ r0 = r6.ᲀᛵᛵᲁ
            long r2 = r0.ᲈᛵᲇᛶ
            yyds.ᛴᲇᛶᛷ r0 = r7.ᛴᛱᛲᛵ()
            r0.getClass()
            r4 = 40
            long r4 = r4 + r2
            r0 = r7
            r2 = r4
        L2f:
            r6.ᛸᛳᛱᛷ = r0
            r6.ᛲᛲᛸᲈ = r2
            r6.ᲁᲈᲁᛶ = r1
            java.lang.Object r7 = yyds.ᛴᛵᛶᲁ.ᲈᛵᲇᛶ(r0, r6)
            yyds.ᛱᲇᛶ r4 = yyds.ᛱᲇᛶ.ᛴᛱᛲᛵ
            if (r7 != r4) goto L3e
            return r4
        L3e:
            yyds.ᲈᛱᛴᲀ r7 = (yyds.ᲈᛱᛴᲀ) r7
            long r4 = r7.ᲈᛵᲇᛶ
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 < 0) goto L2f
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛱᛵᛳᲈ.ᛲᛴᲁᛷ(java.lang.Object):java.lang.Object");
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛱᛵᛳᲈ) ᲁᲈᛳᛸ((ᛴᛶᛵᲁ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        ᛱᛵᛳᲈ r0 = new ᛱᛵᛳᲈ(this.ᲀᛵᛵᲁ, r3);
        r0.ᛸᛳᛱᛷ = (ᛲᛲᛷ) obj;
        return r0;
    }
}

package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᲀᲈ extends ᲇᲇᛴ implements ᛶᲀᲇᲁ {
    public long[] ᛲᛲᛸᲈ;
    public /* synthetic */ ᛲᛲᛷ ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public byte ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛶᛳᛶᛳ ᲁᲈᛳᛸ;
    public int ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛷᲀᲀᲈ(ᛶᛳᛶᛳ r1, ᛲᛲᛷ r2) {
        super(r2);
        this.ᲁᲈᛳᛸ = r1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0077  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007d -> B:26:0x0092). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00bb -> B:37:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x0094
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r23) {
        /*
            r22 = this;
            r0 = r22
            yyds.ᛶᛳᛶᛳ r1 = r0.ᲁᲈᛳᛸ
            long r2 = r1.ᛴᛱᛲᛵ
            long r4 = r1.ᲁᲈᲁᛶ
            long r6 = r1.ᛲᛲᛸᲈ
            byte r8 = r0.ᲀᛵᛵᲁ
            r9 = 0
            r12 = 64
            r13 = 3
            r14 = 2
            r16 = 0
            r18 = 1
            r10 = 1
            yyds.ᛱᲇᛶ r11 = yyds.ᛱᲇᛶ.ᛴᛱᛲᛵ
            if (r8 == 0) goto L4a
            if (r8 == r10) goto L3b
            if (r8 == r14) goto L31
            if (r8 != r13) goto L2b
            int r1 = r0.ᲁᲈᲁᛶ
            yyds.ᛲᛲᛷ r6 = r0.ᛷᲈᛸᲀ
            yyds.ᲈᛴᛳᛲ r6 = (yyds.ᲈᛴᛳᛲ) r6
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r23)
            goto Lbc
        L2b:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            yyds.ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(r0)
            return r9
        L31:
            int r1 = r0.ᲁᲈᲁᛶ
            yyds.ᛲᛲᛷ r8 = r0.ᛷᲈᛸᲀ
            yyds.ᲈᛴᛳᛲ r8 = (yyds.ᲈᛴᛳᛲ) r8
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r23)
            goto L92
        L3b:
            int r1 = r0.ᛸᛳᛱᛷ
            int r8 = r0.ᲁᲈᲁᛶ
            long[] r15 = r0.ᛲᛲᛸᲈ
            yyds.ᛲᛲᛷ r13 = r0.ᛷᲈᛸᲀ
            yyds.ᲈᛴᛳᛲ r13 = (yyds.ᲈᛴᛳᛲ) r13
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r23)
            int r8 = r8 + r10
            goto L58
        L4a:
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r23)
            yyds.ᛲᛲᛷ r8 = r0.ᛷᲈᛸᲀ
            r13 = r8
            yyds.ᲈᛴᛳᛲ r13 = (yyds.ᲈᛴᛳᛲ) r13
            long[] r15 = r1.ᛸᛳᛱᛷ
            if (r15 == 0) goto L6f
            int r1 = r15.length
            r8 = 0
        L58:
            if (r8 >= r1) goto L6f
            r2 = r15[r8]
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r2)
            r0.ᛷᲈᛸᲀ = r13
            r0.ᛲᛲᛸᲈ = r15
            r0.ᲁᲈᲁᛶ = r8
            r0.ᛸᛳᛱᛷ = r1
            r0.ᲀᛵᛵᲁ = r10
            r13.ᲇᛲᛲᛳ(r4, r0)
            return r11
        L6f:
            int r1 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r1 == 0) goto L95
            r8 = r13
            r1 = 0
        L75:
            if (r1 >= r12) goto L94
            long r20 = r18 << r1
            long r20 = r6 & r20
            int r13 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r13 == 0) goto L92
            long r2 = (long) r1
            long r4 = r4 + r2
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r4)
            r0.ᛷᲈᛸᲀ = r8
            r0.ᛲᛲᛸᲈ = r9
            r0.ᲁᲈᲁᛶ = r1
            r0.ᲀᛵᛵᲁ = r14
            r8.ᲇᛲᛲᛳ(r2, r0)
            return r11
        L92:
            int r1 = r1 + r10
            goto L75
        L94:
            r13 = r8
        L95:
            int r1 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r1 == 0) goto Lbf
            r6 = r13
            r15 = 0
        L9b:
            if (r15 >= r12) goto Lbf
            long r7 = r18 << r15
            long r7 = r7 & r2
            int r1 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r1 == 0) goto Lbb
            long r1 = (long) r15
            long r4 = r4 + r1
            r1 = 64
            long r4 = r4 + r1
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r4)
            r0.ᛷᲈᛸᲀ = r6
            r0.ᛲᛲᛸᲈ = r9
            r0.ᲁᲈᲁᛶ = r15
            r7 = 3
            r0.ᲀᛵᛵᲁ = r7
            r6.ᲇᛲᛲᛳ(r1, r0)
            return r11
        Lbb:
            r1 = r15
        Lbc:
            int r15 = r1 + 1
            goto L9b
        Lbf:
            yyds.ᛲᛱᛴᲀ r0 = yyds.ᛲᛱᛴᲀ.ᛶᛴᛵᲁ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛷᲀᲀᲈ.ᛲᛴᲁᛷ(java.lang.Object):java.lang.Object");
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛷᲀᲀᲈ) ᲁᲈᛳᛸ((ᲈᛴᛳᛲ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        ᛷᲀᲀᲈ r0 = new ᛷᲀᲀᲈ(this.ᲁᲈᛳᛸ, r3);
        r0.ᛷᲈᛸᲀ = (ᛲᛲᛷ) obj;
        return r0;
    }
}

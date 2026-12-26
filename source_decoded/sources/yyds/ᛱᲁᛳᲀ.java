package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛳᲀ extends ᲇᲇᛴ implements ᛶᲀᲇᲁ {
    public ᛳᛲᛶᛴ ᛲᛲᛸᲈ;
    public boolean ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛵᛱᛸᛳ ᛵᛷᛶ;
    public int ᛶᛲᲁᲀ;
    public int ᛷᲈᛸᲀ;
    public long[] ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛳᛲᛶᛴ ᛸᛳᛶᲁ;
    public int ᲀᛵᛵᲁ;
    public long ᲁᛱᲇᛳ;
    public int ᲁᲈᛳᛸ;
    public ᛵᛱᛸᛳ ᲁᲈᲁᛶ;
    public /* synthetic */ ᛲᛲᛷ ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᲁᛳᲀ(ᛵᛱᛸᛳ r1, ᛳᛲᛶᛴ r2, ᛲᛲᛷ r3) {
        super(r3);
        this.ᛵᛷᛶ = r1;
        this.ᛸᛳᛶᲁ = r2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0099  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006d -> B:19:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            boolean r1 = r0.ᛲᛴᲁᛷ
            r2 = 0
            r3 = 8
            r4 = 1
            if (r1 == 0) goto L2c
            if (r1 != r4) goto L25
            int r1 = r0.ᛶᛲᲁᲀ
            int r5 = r0.ᲁᲈᛳᛸ
            long r6 = r0.ᲁᛱᲇᛳ
            int r8 = r0.ᛷᲈᛸᲀ
            int r9 = r0.ᲀᛵᛵᲁ
            long[] r10 = r0.ᛸᛳᛱᛷ
            yyds.ᛵᛱᛸᛳ r11 = r0.ᲁᲈᲁᛶ
            yyds.ᛳᛲᛶᛴ r12 = r0.ᛲᛲᛸᲈ
            yyds.ᛲᛲᛷ r13 = r0.ᲇᲈᛱᛵ
            yyds.ᲈᛴᛳᛲ r13 = (yyds.ᲈᛴᛳᛲ) r13
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r21)
            goto L94
        L25:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            yyds.ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(r0)
            r0 = 0
            return r0
        L2c:
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r21)
            yyds.ᛲᛲᛷ r1 = r0.ᲇᲈᛱᛵ
            yyds.ᲈᛴᛳᛲ r1 = (yyds.ᲈᛴᛳᛲ) r1
            yyds.ᛵᛱᛸᛳ r5 = r0.ᛵᛷᛶ
            yyds.ᛷᛲᛱᲇ r6 = r5.ᛲᛲᛸᲈ
            long[] r6 = r6.ᛶᛴᛵᲁ
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto La4
            yyds.ᛳᛲᛶᛴ r8 = r0.ᛸᛳᛶᲁ
            r9 = r2
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L9f
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r1
            r1 = r2
            r18 = r10
            r11 = r5
            r10 = r6
            r5 = r12
            r12 = r8
            r8 = r9
            r9 = r7
            r6 = r18
        L64:
            if (r1 >= r5) goto L97
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r6
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L94
            int r2 = r8 << 3
            int r2 = r2 + r1
            r12.ᛲᛲᛸᲈ = r2
            yyds.ᛷᛲᛱᲇ r3 = r11.ᛲᛲᛸᲈ
            java.lang.Object[] r3 = r3.ᲈᛵᲇᛶ
            r2 = r3[r2]
            r0.ᲇᲈᛱᛵ = r13
            r0.ᛲᛲᛸᲈ = r12
            r0.ᲁᲈᲁᛶ = r11
            r0.ᛸᛳᛱᛷ = r10
            r0.ᲀᛵᛵᲁ = r9
            r0.ᛷᲈᛸᲀ = r8
            r0.ᲁᛱᲇᛳ = r6
            r0.ᲁᲈᛳᛸ = r5
            r0.ᛶᛲᲁᲀ = r1
            r0.ᛲᛴᲁᛷ = r4
            r13.ᲇᛲᛲᛳ(r2, r0)
            yyds.ᛱᲇᛶ r0 = yyds.ᛱᲇᛶ.ᛴᛱᛲᛵ
            return r0
        L94:
            long r6 = r6 >> r3
            int r1 = r1 + r4
            goto L64
        L97:
            if (r5 != r3) goto La4
            r7 = r9
            r6 = r10
            r5 = r11
            r1 = r13
            r9 = r8
            r8 = r12
        L9f:
            if (r9 == r7) goto La4
            int r9 = r9 + 1
            goto L41
        La4:
            yyds.ᛲᛱᛴᲀ r0 = yyds.ᛲᛱᛴᲀ.ᛶᛴᛵᲁ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛱᲁᛳᲀ.ᛲᛴᲁᛷ(java.lang.Object):java.lang.Object");
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛱᲁᛳᲀ) ᲁᲈᛳᛸ((ᲈᛴᛳᛲ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        ᛱᲁᛳᲀ r0 = new ᛱᲁᛳᲀ(this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, r4);
        r0.ᲇᲈᛱᛵ = (ᛲᛲᛷ) obj;
        return r0;
    }
}

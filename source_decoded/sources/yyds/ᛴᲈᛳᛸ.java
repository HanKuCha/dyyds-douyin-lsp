package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲈᛳᛸ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public int ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛳᲀᛴᛷ[] ᛵᛷᛶ;
    public int ᛶᛲᲁᲀ;
    public ᛸᲀᲁᛳ ᛷᲈᛸᲀ;
    public final /* synthetic */ ᛸᲀᲁᛳ ᛸᛳᛶᲁ;
    public ᛳᲀᛴᛷ[] ᲀᛵᛵᲁ;
    public int ᲁᛱᲇᛳ;
    public final /* synthetic */ ᛶᛲᲈᲁ ᲁᛵᲀᛵ;
    public ᛶᛲᲈᲁ ᲁᲈᛳᛸ;
    public byte ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛴᲈᛳᛸ(ᛳᲀᛴᛷ[] r1, ᛸᲀᲁᛳ r2, ᛶᛲᲈᲁ r3, ᛲᛲᛷ r4) {
        super(2, r4);
        this.ᛵᛷᛶ = r1;
        this.ᛸᛳᛶᲁ = r2;
        this.ᲁᛵᲀᛵ = r3;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:15:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:27:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.ᲇᲈᛱᛵ
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L21
            if (r0 == r3) goto L11
            if (r0 == r2) goto L11
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            yyds.ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(r11)
            return r1
        L11:
            int r0 = r11.ᛲᛴᲁᛷ
            int r4 = r11.ᲁᛱᲇᛳ
            int r5 = r11.ᛶᛲᲁᲀ
            yyds.ᛶᛲᲈᲁ r6 = r11.ᲁᲈᛳᛸ
            yyds.ᛸᲀᲁᛳ r7 = r11.ᛷᲈᛸᲀ
            yyds.ᛳᲀᛴᛷ[] r8 = r11.ᲀᛵᛵᲁ
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r12)
            goto L70
        L21:
            yyds.ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(r12)
            yyds.ᛳᲀᛴᛷ[] r12 = r11.ᛵᛷᛶ
            int r0 = r12.length
            r4 = 0
            yyds.ᛸᲀᲁᛳ r5 = r11.ᛸᛳᛶᲁ
            yyds.ᛶᛲᲈᲁ r6 = r11.ᲁᛵᲀᛵ
            r8 = r12
            r12 = r4
            r7 = r5
        L2f:
            if (r4 >= r0) goto L75
            r5 = r8[r4]
            int r9 = r12 + 1
            int r5 = r5.ordinal()
            if (r5 == 0) goto L72
            yyds.ᛱᲇᛶ r10 = yyds.ᛱᲇᛶ.ᛴᛱᛲᛵ
            if (r5 == r3) goto L5a
            if (r5 != r2) goto L56
            r11.ᲀᛵᛵᲁ = r8
            r11.ᛷᲈᛸᲀ = r7
            r11.ᲁᲈᛳᛸ = r6
            r11.ᛶᛲᲁᲀ = r9
            r11.ᲁᛱᲇᛳ = r4
            r11.ᛲᛴᲁᛷ = r0
            r11.ᲇᲈᛱᛵ = r2
            java.lang.Object r12 = r7.ᛲᛲᛸᲈ(r6, r12, r11)
            if (r12 != r10) goto L6f
            goto L6e
        L56:
            yyds.ᛶᲀᲁᛲ.ᲈᛵᲇᛶ()
            return r1
        L5a:
            r11.ᲀᛵᛵᲁ = r8
            r11.ᛷᲈᛸᲀ = r7
            r11.ᲁᲈᛳᛸ = r6
            r11.ᛶᛲᲁᲀ = r9
            r11.ᲁᛱᲇᛳ = r4
            r11.ᛲᛴᲁᛷ = r0
            r11.ᲇᲈᛱᛵ = r3
            java.lang.Object r12 = r7.ᛴᛱᛲᛵ(r6, r12, r11)
            if (r12 != r10) goto L6f
        L6e:
            return r10
        L6f:
            r5 = r9
        L70:
            r12 = r5
            goto L73
        L72:
            r12 = r9
        L73:
            int r4 = r4 + r3
            goto L2f
        L75:
            yyds.ᛲᛱᛴᲀ r11 = yyds.ᛲᛱᛴᲀ.ᛶᛴᛵᲁ
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛴᲈᛳᛸ.ᛲᛴᲁᛷ(java.lang.Object):java.lang.Object");
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛴᲈᛳᛸ) ᲁᲈᛳᛸ((ᲈᛳᛱᛱ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        return new ᛴᲈᛳᛸ(this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, r4);
    }
}

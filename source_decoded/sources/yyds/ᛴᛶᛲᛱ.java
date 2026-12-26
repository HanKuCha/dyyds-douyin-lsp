package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛶᛲᛱ extends ᲇᲇᛴ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public /* synthetic */ ᛲᛲᛷ ᛸᛳᛱᛷ;
    public boolean ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛴᛶᛲᛱ(ᛲᛲᛷ r1, byte b) {
        super(r1);
        this.ᛲᛲᛸᲈ = b;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e8 A[LOOP:3: B:54:0x00e6->B:55:0x00e8, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002b -> B:14:0x002f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0065 -> B:27:0x0069). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x009f -> B:40:0x00a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00d9 -> B:53:0x00dd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:43:0x00bc
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // yyds.ᛲᛲᛷᛲ
    public final java.lang.Object ᛲᛴᲁᛷ(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yyds.ᛴᛶᛲᛱ.ᛲᛴᲁᛷ(java.lang.Object):java.lang.Object");
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛱᲇᛶ r1 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r2 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛴᛶᛵᲁ r4 = (ᛴᛶᛵᲁ) obj;
        ᛲᛲᛷ r5 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛴᛶᛲᛱ) ᲁᲈᛳᛸ(r4, r5)).ᛲᛴᲁᛷ(r2);
                break;
            case 1:
                ((ᛴᛶᛲᛱ) ᲁᲈᛳᛸ(r4, r5)).ᛲᛴᲁᛷ(r2);
                break;
            case 2:
                ((ᛴᛶᛲᛱ) ᲁᲈᛳᛸ(r4, r5)).ᛲᛴᲁᛷ(r2);
                break;
            default:
                ((ᛴᛶᛲᛱ) ᲁᲈᛳᛸ(r4, r5)).ᛲᛴᲁᛷ(r2);
                break;
        }
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r3) {
        switch (this.ᛲᛲᛸᲈ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᛶᛲᛱ r1 = new ᛴᛶᛲᛱ(r3, (byte) 0);
                r1.ᛸᛳᛱᛷ = (ᛲᛲᛷ) obj;
                return r1;
            case 1:
                ᛴᛶᛲᛱ r2 = new ᛴᛶᛲᛱ(r3, (byte) 1);
                r2.ᛸᛳᛱᛷ = (ᛲᛲᛷ) obj;
                return r2;
            case 2:
                ᛴᛶᛲᛱ r4 = new ᛴᛶᛲᛱ(r3, (byte) 2);
                r4.ᛸᛳᛱᛷ = (ᛲᛲᛷ) obj;
                return r4;
            default:
                ᛴᛶᛲᛱ r5 = new ᛴᛶᛲᛱ(r3, (byte) 3);
                r5.ᛸᛳᛱᛷ = (ᛲᛲᛷ) obj;
                return r5;
        }
    }
}

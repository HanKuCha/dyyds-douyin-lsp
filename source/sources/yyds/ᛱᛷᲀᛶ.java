package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛷᲀᛶ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛱᛷᲀᛶ(Object obj, ᛲᛲᛷ r2, byte b) {
        super(2, r2);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = obj;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r3 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                Object obj2 = this.ᛷᲈᛸᲀ;
                if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-81115297091584L));
                }
                Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th != null && !(th instanceof ᲁᛲᲁᛸ)) {
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-81158246764544L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th);
                    String message = th.getMessage();
                    if (message == null) {
                        message = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-81205491404800L);
                    }
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(message);
                }
                return r3;
            case 1:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return Boolean.valueOf(((ᛵᛱᲀᛱ) this.ᛷᲈᛸᲀ) == ᛵᛱᲀᛱ.ᛴᛱᛲᛵ);
            case 2:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                return Boolean.valueOf(((ᛲᛸᛷ) this.ᛷᲈᛸᲀ) != ᛲᛸᛷ.ᛴᛱᛲᛵ);
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                Object obj3 = this.ᛷᲈᛸᲀ;
                if (!(obj3 instanceof ᛴᲇᛴᛶ)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-103775544545280L));
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj3);
                if (th2 != null && !(th2 instanceof ᛶᛴᲁᛷ)) {
                    String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-103822789185536L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940924800077824L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940959159816192L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str2, th2);
                    String message2 = th2.getMessage();
                    if (message2 == null) {
                        message2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-103870033825792L);
                    }
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(message2);
                }
                return r3;
        }
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᛱᛷᲀᛶ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
                return r1;
            case 1:
                return ((ᛱᛷᲀᛶ) ᲁᲈᛳᛸ((ᛵᛱᲀᛱ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            case 2:
                return ((ᛱᛷᲀᛶ) ᲁᲈᛳᛸ((ᛲᛸᛷ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
            default:
                ((ᛱᛷᲀᛶ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(r1);
                return r1;
        }
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r4) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛱᛷᲀᛶ(this.ᛷᲈᛸᲀ, r4, (byte) 0);
            case 1:
                ᛱᛷᲀᛶ r2 = new ᛱᛷᲀᛶ(2, r4, (byte) 1);
                r2.ᛷᲈᛸᲀ = obj;
                return r2;
            case 2:
                ᛱᛷᲀᛶ r3 = new ᛱᛷᲀᛶ(2, r4, (byte) 2);
                r3.ᛷᲈᛸᲀ = obj;
                return r3;
            default:
                return new ᛱᛷᲀᛶ(this.ᛷᲈᛸᲀ, r4, (byte) 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛱᛷᲀᛶ(int i, ᛲᛲᛷ r2, byte b) {
        super(i, r2);
        this.ᲀᛵᛵᲁ = b;
    }
}

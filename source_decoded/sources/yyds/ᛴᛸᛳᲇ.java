package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛸᛳᲇ extends ᲈᲈᛵᛴ {
    public static final ᛴᛸᛳᲇ ᛲᛲᛸᲈ;
    public static final ᛴᛸᛳᲇ ᛴᛱᛲᛵ;
    public static final ᛴᛸᛳᲇ ᛸᛲᛵᲁ;
    public static final ᛴᛸᛳᲇ ᲇᛸᛵᛶ;
    public final /* synthetic */ byte ᲇᛲᛲᛳ;

    static {
        int i = 1;
        ᛸᛲᛵᲁ = new ᛴᛸᛳᲇ(i, 2, (byte) 0);
        int i2 = 1;
        ᲇᛸᛵᛶ = new ᛴᛸᛳᲇ(i2, i2, (byte) 1);
        ᛴᛱᛲᛵ = new ᛴᛸᛳᲇ(i, 2, (byte) 2);
        int i3 = 1;
        ᛲᛲᛸᲈ = new ᛴᛸᛳᲇ(i3, i3, (byte) 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛴᛸᛳᲇ(int i, int i2, byte b) {
        super(i, i2);
        this.ᲇᛲᛲᛳ = b;
    }

    @Override // yyds.ᲈᲈᛵᛴ
    public final void ᛶᛴᛵᲁ(ᲇᛱᲀᲇ r2, ᛸᛴᛶᲀ r3, ᛱᛵᲇᛱ r4, ᲈᲁᛴᛳ r5, ᛱᛷᛵᛱ r6) {
        switch (this.ᲇᛲᛲᛳ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Object obj = ((ᛷᛲᲁᛶ) r2.ᛸᛲᛵᲁ(0)).ᲈᛵᲇᛶ();
                ᛷᛳᲁᛵ r7 = (ᛷᛳᲁᛵ) r2.ᛸᛲᛵᲁ(1);
                int i = r2.ᲇᛲᛲᛳ(0);
                r7.getClass();
                r4.ᛶᛷᛷᛶ(r4.ᲇᛲᛲᛳ(r7), obj);
                r3.ᛴᛱᛲᛵ(i, obj);
                r3.ᲈᛵᲇᛶ(obj);
                break;
            case 1:
                ᛷᛳᲁᛵ r1 = (ᛷᛳᲁᛵ) r2.ᛸᛲᛵᲁ(0);
                int i2 = r2.ᲇᛲᛲᛳ(0);
                r3.ᛶᛲᲁᲀ();
                r1.getClass();
                r3.ᛶᛴᛵᲁ(i2, r4.ᲇᲀᛴᛸ(r4.ᲇᛲᛲᛳ(r1)));
                break;
            case 2:
                Object obj2 = r2.ᛸᛲᛵᲁ(0);
                ᛷᛳᲁᛵ r8 = (ᛷᛳᲁᛵ) r2.ᛸᛲᛵᲁ(1);
                int i3 = r2.ᲇᛲᛲᛳ(0);
                if (obj2 instanceof ᛷᲇᛸᛲ) {
                    ᛷᲇᛸᛲ r9 = (ᛷᲇᛸᛲ) obj2;
                    ((ᛵᲈᛴᛳ) r5.ᲀᛵᛵᲁ).ᲈᛵᲇᛶ(r9);
                    ((ᛷᛲᛱᲇ) r5.ᛸᛳᛱᛷ).ᛶᛴᛵᲁ(r9);
                }
                Object obj3 = r4.ᛷᲀᛴᛱ(r4.ᲇᛲᛲᛳ(r8), i3, obj2);
                if (obj3 instanceof ᛷᲇᛸᛲ) {
                    r5.ᛸᛲᛵᲁ((ᛷᲇᛸᛲ) obj3);
                } else if (obj3 instanceof ᛸᛳᲇᲇ) {
                    ((ᛸᛳᲇᲇ) obj3).ᲇᛲᛲᛳ();
                }
                break;
            default:
                Object obj4 = r2.ᛸᛲᛵᲁ(0);
                int i4 = r2.ᲇᛲᛲᛳ(0);
                if (obj4 instanceof ᛷᲇᛸᛲ) {
                    ᛷᲇᛸᛲ r10 = (ᛷᲇᛸᛲ) obj4;
                    ((ᛵᲈᛴᛳ) r5.ᲀᛵᛵᲁ).ᲈᛵᲇᛶ(r10);
                    ((ᛷᛲᛱᲇ) r5.ᛸᛳᛱᛷ).ᛶᛴᛵᲁ(r10);
                }
                Object obj5 = r4.ᛷᲀᛴᛱ(r4.ᲈᛶᛱᛳ, i4, obj4);
                if (obj5 instanceof ᛷᲇᛸᛲ) {
                    r5.ᛸᛲᛵᲁ((ᛷᲇᛸᛲ) obj5);
                } else if (obj5 instanceof ᛸᛳᲇᲇ) {
                    ((ᛸᛳᲇᲇ) obj5).ᲇᛲᛲᛳ();
                }
                break;
        }
    }

    @Override // yyds.ᲈᲈᛵᛴ
    public final ᛷᛳᲁᛵ ᲈᛵᲇᛶ(ᲇᛱᲀᲇ r2) {
        switch (this.ᲇᛲᛲᛳ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return (ᛷᛳᲁᛵ) r2.ᛸᛲᛵᲁ(1);
            case 1:
                return (ᛷᛳᲁᛵ) r2.ᛸᛲᛵᲁ(0);
            default:
                return super.ᲈᛵᲇᛶ(r2);
        }
    }
}

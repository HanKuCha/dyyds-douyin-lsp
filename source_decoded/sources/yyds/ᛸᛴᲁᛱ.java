package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᲁᛱ extends ᛵᲁᛴᛳ implements ᛷᛲᲁᛶ {
    public static final ᛸᛴᲁᛱ ᛶᛲᲁᲀ;
    public static final ᛸᛴᲁᛱ ᛷᲈᛸᲀ;
    public static final ᛸᛴᲁᛱ ᛸᛳᛱᛷ;
    public static final ᛸᛴᲁᛱ ᲀᛵᛵᲁ;
    public static final ᛸᛴᲁᛱ ᲁᲈᛳᛸ;
    public static final ᛸᛴᲁᛱ ᲁᲈᲁᛶ;
    public final /* synthetic */ byte ᛲᛲᛸᲈ;

    static {
        int i = 0;
        ᲁᲈᲁᛶ = new ᛸᛴᲁᛱ(i, (byte) 0);
        ᛸᛳᛱᛷ = new ᛸᛴᲁᛱ(i, (byte) 1);
        ᲀᛵᛵᲁ = new ᛸᛴᲁᛱ(i, (byte) 2);
        ᛷᲈᛸᲀ = new ᛸᛴᲁᛱ(i, (byte) 3);
        ᲁᲈᛳᛸ = new ᛸᛴᲁᛱ(i, (byte) 4);
        ᛶᛲᲁᲀ = new ᛸᛴᲁᛱ(i, (byte) 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛸᛴᲁᛱ(int i, byte b) {
        super(i);
        this.ᛲᛲᛸᲈ = b;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        switch (this.ᛲᛲᛸᲈ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalViewConfiguration");
                throw null;
            case 1:
                ᛶᛲᲈᲇ.ᲈᛵᲇᛶ("LocalWindowInfo");
                throw null;
            case 2:
                return Boolean.TRUE;
            case 3:
                return Boolean.FALSE;
            case 4:
                return new ᲀᛷᲈᲁ(3);
            default:
                return null;
        }
    }
}

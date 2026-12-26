package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᛵᛱ implements ᛲᛲᛷ {
    public static final ᲇᲀᛵᛱ ᛲᛲᛸᲈ = new ᲇᲀᛵᛱ(0);
    public static final ᲇᲀᛵᛱ ᲁᲈᲁᛶ = new ᲇᲀᛵᛱ(1);
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲇᲀᛵᛱ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    private final void ᲈᛵᲇᛶ(Object obj) {
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    @Override // yyds.ᛲᛲᛷ
    public final ᲁᲇᛷᛱ ᛶᛴᛵᲁ() {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return ᛲᛲᲈᛶ.ᛴᛱᛲᛵ;
        }
    }

    @Override // yyds.ᛲᛲᛷ
    public final void ᛷᲈᛸᲀ(Object obj) {
        switch (this.ᛴᛱᛲᛵ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }
}

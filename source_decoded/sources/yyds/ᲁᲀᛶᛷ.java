package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲀᛶᛷ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ᲁᲀᛶᛷ(ᛶᲀᛳᛲ r1, int i) {
        super(1);
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = i;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        Boolean boolValueOf = Boolean.valueOf(((ᛴᛵᛳᛷ) obj).ᲈᛸᲇᛴ(this.ᲁᲈᲁᛶ));
        this.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ = boolValueOf;
        return boolValueOf;
    }
}

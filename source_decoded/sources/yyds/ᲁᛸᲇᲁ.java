package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public interface ᲁᛸᲇᲁ extends ᛸᲈᛳᛴ {
    @Override // yyds.ᛸᲈᛳᛴ
    default ᲁᲈᛱ ᛶᛴᛵᲁ(ᲀᛶᛵᲈ r1) {
        return new ᛶᛴᛲᲀ(this);
    }

    long ᛸᛲᛵᲁ(float f, float f2, float f3);

    float ᲇᛲᛲᛳ(long j, float f, float f2, float f3);

    default float ᲇᛸᛵᛶ(float f, float f2, float f3) {
        return ᲇᛲᛲᛳ(ᛸᛲᛵᲁ(f, f2, f3), f, f2, f3);
    }

    float ᲈᛵᲇᛶ(long j, float f, float f2, float f3);
}

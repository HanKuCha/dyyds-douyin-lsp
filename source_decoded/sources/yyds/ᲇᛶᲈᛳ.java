package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᲈᛳ extends ᛲᲁᛵᲈ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final boolean ᲈᛵᲇᛶ;

    public /* synthetic */ ᲇᛶᲈᛳ(byte b, boolean z) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = z;
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final void ᲇᛲᛲᛳ(ᛴᛴᛶᛲ r4, Object obj) throws IOException {
        byte b = this.ᛶᛴᛵᲁ;
        boolean z = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Number number = (Number) obj;
                if (number == null) {
                    r4.ᲇᲈᛱᛵ();
                    return;
                }
                double dDoubleValue = number.doubleValue();
                if (z) {
                    ᲀᛷ.ᛶᛴᛵᲁ(dDoubleValue);
                }
                r4.ᲇᛵᲀᛷ();
                if (r4.ᛶᛲᲁᲀ == 1 || !(Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
                    r4.ᲈᛵᲇᛶ();
                    r4.ᛴᛱᛲᛵ.append((CharSequence) Double.toString(dDoubleValue));
                    return;
                } else {
                    throw new IllegalArgumentException("Numeric values must be finite, but was " + dDoubleValue);
                }
            default:
                Number numberValueOf = (Number) obj;
                if (numberValueOf == null) {
                    r4.ᲇᲈᛱᛵ();
                    return;
                }
                float fFloatValue = numberValueOf.floatValue();
                if (z) {
                    ᲀᛷ.ᛶᛴᛵᲁ(fFloatValue);
                }
                if (!(numberValueOf instanceof Float)) {
                    numberValueOf = Float.valueOf(fFloatValue);
                }
                r4.ᛳᲈᲁᛲ(numberValueOf);
                return;
        }
    }

    @Override // yyds.ᛲᲁᛵᲈ
    public final Object ᲈᛵᲇᛶ(ᛳᛷᛳᛱ r3) throws IOException {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (r3.ᛷᲀᛴᛱ() != 9) {
                    return Double.valueOf(r3.ᛶᛱᛳᛸ());
                }
                r3.ᲀᲈᛳᲁ();
                return null;
            default:
                if (r3.ᛷᲀᛴᛱ() != 9) {
                    return Float.valueOf((float) r3.ᛶᛱᛳᛸ());
                }
                r3.ᲀᲈᛳᲁ();
                return null;
        }
    }
}

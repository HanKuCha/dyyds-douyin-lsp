package yyds;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛶᛶᲁ {
    public final double ᛶᛴᛵᲁ;
    public final HashMap ᲇᛲᛲᛳ = new HashMap();
    public final double ᲈᛵᲇᛶ;

    public ᲀᛶᛶᲁ(double d, double d2) {
        this.ᛶᛴᛵᲁ = d;
        this.ᲈᛵᲇᛶ = d2;
    }

    public final double ᛶᛴᛵᲁ(int i) {
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.ᲇᛲᛲᛳ;
        Object objValueOf = map.get(numValueOf);
        if (objValueOf == null) {
            objValueOf = Double.valueOf(ᛳᲁᛲᲁ.ᲁᲈᛳᛸ(this.ᛶᛴᛵᲁ, 200.0d, i).ᲇᛲᛲᛳ);
            map.put(numValueOf, objValueOf);
        }
        return ((Number) objValueOf).doubleValue();
    }
}

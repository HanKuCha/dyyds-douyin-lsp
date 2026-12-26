package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲁᛶ extends ᲇᲀᲀᲇ implements ᛵᲈᛱᛲ {
    public static final ᲁᲁᛶ ᛸᛳᛱᛷ = new ᲁᲁᛶ(ᛳᲀᛳᲀ.ᲇᛸᛵᛶ, 0);

    @Override // yyds.ᲇᲀᲀᲇ, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof ᛵᛵᛶᲀ) {
            return super.containsKey((ᛵᛵᛶᲀ) obj);
        }
        return false;
    }

    @Override // yyds.ᲇᲀᲀᲇ, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof ᲁᛳᲇᛶ) {
            return super.containsValue((ᲁᛳᲇᛶ) obj);
        }
        return false;
    }

    @Override // yyds.ᲇᲀᲀᲇ, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof ᛵᛵᛶᲀ) {
            return (ᲁᛳᲇᛶ) super.get((ᛵᛵᛶᲀ) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof ᛵᛵᛶᲀ) ? obj2 : (ᲁᛳᲇᛶ) super.getOrDefault((ᛵᛵᛶᲀ) obj, (ᲁᛳᲇᛶ) obj2);
    }

    public final ᲁᲁᛶ ᲈᛵᲇᛶ(ᛵᛵᛶᲀ r4, ᲁᛳᲇᛶ r5) {
        ᛷᛲᲈᛲ r6 = this.ᛴᛱᛲᛵ.ᛵᲇᛴᲇ(r4.hashCode(), 0, r4, r5);
        return r6 == null ? this : new ᲁᲁᛶ((ᛳᲀᛳᲀ) r6.ᲈᛵᲇᛶ, this.ᛲᛲᛸᲈ + (r6.ᛶᛴᛵᲁ ? 1 : 0));
    }
}

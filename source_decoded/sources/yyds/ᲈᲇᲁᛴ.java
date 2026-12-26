package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᲈᲇᲁᛴ implements Comparable {
    public static final ᲇᛴᛷ ᛲᛲᛸᲈ = new ᲇᛴᛷ(null);
    public final Object ᛴᛱᛲᛵ;

    public ᲈᲇᲁᛴ(Object obj) {
        this.ᛴᛱᛲᛵ = obj;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: ᛶᛴᛵᲁ, reason: merged with bridge method [inline-methods] */
    public int compareTo(ᲈᲇᲁᛴ r1) {
        return ᲈᛵᲇᛶ().toString().compareTo(r1.ᲈᛵᲇᛶ().toString()) * (-1);
    }

    public Object ᲈᛵᲇᛶ() {
        return null;
    }
}

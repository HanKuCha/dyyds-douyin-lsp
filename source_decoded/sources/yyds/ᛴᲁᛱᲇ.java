package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛴᲁᛱᲇ extends ᛳᲁᛲᲁ {
    public Object ᛸᛲᛵᲁ;

    public ᛴᲁᛱᲇ ᲀᲈᛳᲁ(Object obj) {
        ᲇᛵᲀᛷ(obj);
        return this;
    }

    public final void ᲇᛵᲀᛷ(Object obj) {
        if (this.ᛸᛲᛵᲁ == null) {
            this.ᛸᛲᛵᲁ = obj;
            return;
        }
        throw new IllegalStateException(("Instance already set for this resolver \"" + getClass() + "\" of \"" + ᲇᲈᛱᛵ() + "(" + this.ᛸᛲᛵᲁ + ")\". To prevent problems, the instance object can only be set once in a resolver, otherwise use copy() to reuse the resolver.").toString());
    }
}

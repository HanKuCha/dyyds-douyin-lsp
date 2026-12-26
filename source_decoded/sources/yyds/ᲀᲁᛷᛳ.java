package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲁᛷᛳ implements ᲀᛴᛲᛴ {
    public String ᛲᛲᛸᲈ;
    public ᛵᛶᛳᛷ ᛴᛱᛲᛵ;
    public final ᛷᲀᛴᛱ ᛷᲈᛸᲀ = new ᛷᲀᛴᛱ(this, 21);
    public Object[] ᛸᛳᛱᛷ;
    public ᲁᛴᛱᛵ ᲀᛵᛵᲁ;
    public Object ᲁᲈᲁᛶ;

    public ᲀᲁᛷᛳ(ᛵᛶᛳᛷ r1, String str, Object obj, Object[] objArr) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = str;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = objArr;
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᛲᛲᛸᲈ() {
        ᲁᛴᛱᛵ r0 = this.ᲀᛵᛵᲁ;
        if (r0 != null) {
            r0.ᲇᲈᛷᲈ();
        }
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᛶᛴᛵᲁ() throws Throwable {
        ᲈᛵᲇᛶ();
    }

    @Override // yyds.ᲀᛴᛲᛴ
    public final void ᲁᲈᲁᛶ() {
        ᲁᛴᛱᛵ r0 = this.ᲀᛵᛵᲁ;
        if (r0 != null) {
            r0.ᲇᲈᛷᲈ();
        }
    }

    public final void ᲈᛵᲇᛶ() throws Throwable {
        String str;
        ᛵᛶᛳᛷ r0 = this.ᛴᛱᛲᛵ;
        if (this.ᲀᛵᛵᲁ != null) {
            ᛶᲀᲁᛲ.ᛸᛴᲈᛳ(this.ᲀᛵᛵᲁ, "entry(", ") is not null");
            return;
        }
        if (r0 != null) {
            ᛷᲀᛴᛱ r1 = this.ᛷᲈᛸᲀ;
            Object obj = r1.ᲈᛵᲇᛶ();
            if (obj == null || r0.ᲈᛵᲇᛶ(obj)) {
                this.ᲀᛵᛵᲁ = r0.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ, r1);
                return;
            }
            if (obj instanceof ᲇᛵᛷᛷ) {
                ᲇᛵᛷᛷ r2 = (ᲇᛵᛷᛷ) obj;
                if (r2.ᛸᛲᛵᲁ() == ᛴᛶᛲᲀ.ᲇᲈᛱᛵ || r2.ᛸᛲᛵᲁ() == ᛴᛶᛲᲀ.ᛸᛳᛶᲁ || r2.ᛸᛲᛵᲁ() == ᛴᛶᛲᲀ.ᛵᛷᛶ) {
                    str = "MutableState containing " + r2.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    str = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                str = ᲁᛲᲇᛳ.ᲁᲈᲁᛶ(obj);
            }
            throw new IllegalArgumentException(str);
        }
    }
}

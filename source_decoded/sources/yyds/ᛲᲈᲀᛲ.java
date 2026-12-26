package yyds;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛲᲈᲀᛲ extends ᛸᲇᲈᛵ {
    public final WindowInsets.Builder ᲇᛲᛲᛳ;

    public ᛲᲈᲀᛲ(ᲀᲇᲈᲇ r2) {
        super(r2);
        WindowInsets windowInsets = r2.ᲈᛵᲇᛶ();
        this.ᲇᛲᛲᛳ = windowInsets != null ? new WindowInsets.Builder(windowInsets) : new WindowInsets.Builder();
    }

    public void ᛸᛲᛵᲁ(ᛱᛵᲁᲇ r1) {
        this.ᲇᛲᛲᛳ.setSystemWindowInsets(r1.ᲇᛲᛲᛳ());
    }

    @Override // yyds.ᛸᲇᲈᛵ
    public ᲀᲇᲈᲇ ᲈᛵᲇᛶ() {
        ᛶᛴᛵᲁ();
        ᲀᲇᲈᲇ r0 = ᲀᲇᲈᲇ.ᲇᛲᛲᛳ(null, this.ᲇᛲᛲᛳ.build());
        ᛱᛲᛱᛴ r2 = r0.ᛶᛴᛵᲁ;
        r2.ᲁᛵᲀᛵ(null);
        r2.ᛸᛳᛶᲁ(null);
        r2.ᛸᛴᲈᛳ(this.ᛶᛴᛵᲁ);
        r2.ᲈᛴᛱᲇ(this.ᲈᛵᲇᛶ);
        return r0;
    }

    public ᛲᲈᲀᛲ() {
        this.ᲇᛲᛲᛳ = new WindowInsets.Builder();
    }
}

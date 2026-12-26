package yyds;

import android.content.res.Resources;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲇᛴᛵ implements ᛴᛴᲁᛲ {
    public final Resources ᛲᛲᛸᲈ;
    public final Resources.Theme ᛴᛱᛲᛵ;
    public final int ᛸᛳᛱᛷ;
    public Object ᲀᛵᛵᲁ;
    public final ᛴᛵᛴᛲ ᲁᲈᲁᛶ;

    public ᛷᲇᛴᛵ(Resources.Theme theme, Resources resources, ᛴᛵᛴᛲ r3, int i) {
        this.ᛴᛱᛲᛵ = theme;
        this.ᛲᛲᛸᲈ = resources;
        this.ᲁᲈᲁᛶ = r3;
        this.ᛸᛳᛱᛷ = i;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void cancel() {
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final Class ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᛸᛲᛵᲁ(ᲁᛱᲀᛳ r4, ᲁᛴᲁᛱ r5) {
        try {
            Object obj = this.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ(this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᛸᛳᛱᛷ);
            this.ᲀᛵᛵᲁ = obj;
            r5.ᛴᛱᛲᛵ(obj);
        } catch (Resources.NotFoundException e) {
            r5.ᲇᛲᛲᛳ(e);
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final int ᲇᛸᛵᛶ() {
        return 1;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᲈᛵᲇᛶ() {
        Object obj = this.ᲀᛵᛵᲁ;
        if (obj != null) {
            try {
                this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ(obj);
            } catch (IOException unused) {
            }
        }
    }
}

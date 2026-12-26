package yyds;

import android.content.Context;
import android.content.ContextWrapper;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᲀᲈ extends ContextWrapper {
    public static final ᛸᛷᛸᲈ ᛷᲈᛸᲀ = new ᛸᛷᛸᲈ();
    public final ᛱᛸᲈ ᛲᛲᛸᲈ;
    public final ᛷᛲᛴᛲ ᛴᛱᛲᛵ;
    public final ᛶᛸᲀᲀ ᛶᛴᛵᲁ;
    public final ᛲᛸᛲᲈ ᛸᛲᛵᲁ;
    public final byte ᛸᛳᛱᛷ;
    public ᲁᛸᲁᛳ ᲀᛵᛵᲁ;
    public final ᛷᛲᛴᛵ ᲁᲈᲁᛶ;
    public final ᲁᛳᲀᛸ ᲇᛲᛲᛳ;
    public final List ᲇᛸᛵᛶ;
    public final ᛳᲈᲁᛴ ᲈᛵᲇᛶ;

    public ᛱᲁᲀᲈ(Context context, ᛶᛸᲀᲀ r2, ᛶᛲᛲᛶ r3, ᲁᛳᲀᛸ r4, ᛲᛸᛲᲈ r5, ᛷᛲᛴᛲ r6, List list, ᛱᛸᲈ r8, ᛷᛲᛴᛵ r9) {
        super(context.getApplicationContext());
        this.ᛶᛴᛵᲁ = r2;
        this.ᲇᛲᛲᛳ = r4;
        this.ᛸᛲᛵᲁ = r5;
        this.ᲇᛸᛵᛶ = list;
        this.ᛴᛱᛲᛵ = r6;
        this.ᛲᛲᛸᲈ = r8;
        this.ᲁᲈᲁᛶ = r9;
        this.ᛸᛳᛱᛷ = (byte) 4;
        this.ᲈᛵᲇᛶ = new ᛳᲈᲁᛴ(r3);
    }

    public final ᛶᛵᛳᛶ ᛶᛴᛵᲁ() {
        return (ᛶᛵᛳᛶ) this.ᲈᛵᲇᛶ.get();
    }
}

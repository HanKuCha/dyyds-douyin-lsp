package yyds;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲁᛲᛸ implements ᛶᲁᲀ, ᛱᲇᛷᛷ {
    public final Resources ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛶᲁᛲᛸ(Resources resources, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = resources;
    }

    @Override // yyds.ᛶᲁᲀ
    public final ᛳᛶᛴᲁ ᲀᛵᛵᲁ(ᛳᛶᛴᲁ r1, ᛲᛷᛴᛶ r2) {
        if (r1 == null) {
            return null;
        }
        return new ᛷᛸᲇᲇ(this.ᛲᛲᛸᲈ, r1);
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r4) {
        byte b = this.ᛴᛱᛲᛵ;
        Resources resources = this.ᛲᛲᛸᲈ;
        switch (b) {
            case 1:
                return new ᲇᛲᛲᛷ(resources, r4.ᛲᛲᛸᲈ(Uri.class, AssetFileDescriptor.class));
            default:
                return new ᲇᛲᛲᛷ(resources, ᛱᛶᛷᛷ.ᲈᛵᲇᛶ);
        }
    }
}

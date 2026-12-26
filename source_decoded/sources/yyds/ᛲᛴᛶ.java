package yyds;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᛶ implements ᛱᲇᛷᛷ, ᛴᛵᛴᛲ {
    public final Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛲᛴᛶ(Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
    }

    @Override // yyds.ᛴᛵᛴᛲ
    public final Class ᛶᛴᛵᲁ() {
        return Drawable.class;
    }

    @Override // yyds.ᛴᛵᛴᛲ
    public final Object ᛸᛲᛵᲁ(Resources.Theme theme, Resources resources, int i) {
        Context context = this.ᛲᛲᛸᲈ;
        return ᛷᛴᛱᲀ.ᛵᛷᛶ(context, context, i, theme);
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r4) {
        byte b = this.ᛴᛱᛲᛵ;
        Context context = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲇᛲᛲᛷ(context, this);
            case 1:
                return new ᛱᛸᲁᛸ(context, (byte) 0);
            case 2:
                return new ᛱᛸᲁᛸ(context, (byte) 2);
            default:
                return new ᲇᛲᛲᛷ(context, r4.ᛲᛲᛸᲈ(Integer.class, AssetFileDescriptor.class));
        }
    }

    @Override // yyds.ᛴᛵᛴᛲ
    public final void ᲇᛲᛲᛳ(Object obj) {
    }
}

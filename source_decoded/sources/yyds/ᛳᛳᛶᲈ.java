package yyds;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᛶᲈ extends ᛷᲈᛱᛶ {
    public final long ᛷᲈᛸᲀ;
    public final Handler ᛸᛳᛱᛷ;
    public final int ᲀᛵᛵᲁ;
    public Bitmap ᲁᲈᛳᛸ;

    public ᛳᛳᛶᲈ(Handler handler, int i, long j) {
        this.ᛸᛳᛱᛷ = handler;
        this.ᲀᛵᛵᲁ = i;
        this.ᛷᲈᛸᲀ = j;
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᲁᛵᲀᛵ(Drawable drawable) {
        this.ᲁᲈᛳᛸ = null;
    }

    @Override // yyds.ᛶᲈᲁᛱ
    public final void ᲈᛵᲇᛶ(Object obj) {
        this.ᲁᲈᛳᛸ = (Bitmap) obj;
        Handler handler = this.ᛸᛳᛱᛷ;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.ᛷᲈᛸᲀ);
    }
}

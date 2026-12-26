package yyds;

import android.os.Handler;
import android.os.Looper;
import android.view.animation.BaseInterpolator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᛳᲈ {
    public float ᛲᛲᛸᲈ;
    public BaseInterpolator ᛴᛱᛲᛵ;
    public Handler ᛶᛴᛵᲁ;
    public int ᛷᲈᛸᲀ;
    public boolean ᛸᛲᛵᲁ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public float ᲁᲈᲁᛶ;
    public long ᲇᛲᛲᛳ;
    public ᛵᲈᛵ ᲇᛸᛵᛶ;
    public short ᲈᛵᲇᛶ;

    public static ᛲᲈᛳᲈ ᛶᛴᛵᲁ(float f, float f2) {
        ᛲᲈᛳᲈ r0 = new ᛲᲈᛳᲈ();
        r0.ᛶᛴᛵᲁ = new Handler(Looper.getMainLooper());
        r0.ᛸᛲᛵᲁ = false;
        r0.ᛸᛳᛱᛷ = 0;
        r0.ᲀᛵᛵᲁ = 0;
        r0.ᛷᲈᛸᲀ = 16;
        r0.ᛲᛲᛸᲈ = f;
        r0.ᲁᲈᲁᛶ = f2;
        return r0;
    }

    public final void ᲈᛵᲇᛶ() {
        if (this.ᛸᛲᛵᲁ) {
            return;
        }
        this.ᛸᛲᛵᲁ = true;
        this.ᲇᛲᛲᛳ = System.currentTimeMillis();
        new Thread(new ᛵᲁᲈᲁ(this, (byte) 6)).start();
    }
}

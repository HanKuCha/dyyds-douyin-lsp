package yyds;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲀᲇᲀ {
    public final /* synthetic */ int ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛴᛴᛵᛳ ᛸᛲᛵᲁ;
    public final /* synthetic */ WeakReference ᲇᛲᛲᛳ;
    public final /* synthetic */ int ᲈᛵᲇᛶ;

    public ᲈᲀᲇᲀ(ᛴᛴᛵᛳ r1, int i, int i2, WeakReference weakReference) {
        this.ᛸᛲᛵᲁ = r1;
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = weakReference;
    }

    public final void ᛶᛴᛵᲁ(int i) {
        new Handler(Looper.getMainLooper()).post(new ᲁᲁᛸᛳ(this, i, (byte) 7));
    }

    public final void ᲈᛵᲇᛶ(Typeface typeface) {
        int i = this.ᛶᛴᛵᲁ;
        if (i != -1) {
            typeface = ᛷᛵᲈᛲ.ᛶᛴᛵᲁ(typeface, i, (this.ᲈᛵᲇᛶ & 2) != 0);
        }
        ᛴᛴᛵᛳ r0 = this.ᛸᛲᛵᲁ;
        if (r0.ᛶᛲᲁᲀ) {
            r0.ᲁᲈᛳᛸ = typeface;
            TextView textView = (TextView) this.ᲇᛲᛲᛳ.get();
            if (textView != null) {
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = r0.ᲀᛵᛵᲁ;
                if (zIsAttachedToWindow) {
                    textView.post(new ᛳᛸᲀᛷ(textView, typeface, i2));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }
}

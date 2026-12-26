package yyds;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛸᲀᛷ implements Runnable {
    public final /* synthetic */ Typeface ᛲᛲᛸᲈ;
    public final /* synthetic */ TextView ᛴᛱᛲᛵ;
    public final /* synthetic */ int ᲁᲈᲁᛶ;

    public ᛳᛸᲀᛷ(TextView textView, Typeface typeface, int i) {
        this.ᛴᛱᛲᛵ = textView;
        this.ᛲᛲᛸᲈ = typeface;
        this.ᲁᲈᲁᛶ = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.ᛴᛱᛲᛵ.setTypeface(this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ);
    }
}

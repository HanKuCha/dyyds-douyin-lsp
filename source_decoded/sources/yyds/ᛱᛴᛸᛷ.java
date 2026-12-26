package yyds;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛴᛸᛷ implements View.OnClickListener {
    public final /* synthetic */ ᛸᲁᲀᛲ ᛲᛲᛸᲈ;
    public final ᲀᲇᛲᛱ ᛴᛱᛲᛵ;

    public ᛱᛴᛸᛷ(ᛸᲁᲀᛲ r4) {
        this.ᛲᛲᛸᲈ = r4;
        Context context = r4.ᛶᛴᛵᲁ.getContext();
        CharSequence charSequence = r4.ᲁᲈᲁᛶ;
        ᲀᲇᛲᛱ r0 = new ᲀᲇᛲᛱ();
        r0.ᲀᛵᛵᲁ = 4096;
        r0.ᲁᲈᛳᛸ = 4096;
        r0.ᛵᛷᛶ = null;
        r0.ᛸᛳᛶᲁ = null;
        r0.ᲁᛵᲀᛵ = false;
        r0.ᲈᛶᛱᛳ = false;
        r0.ᛵᲇᛴᲇ = 16;
        r0.ᲁᛱᲇᛳ = context;
        r0.ᛴᛱᛲᛵ = charSequence;
        this.ᛴᛱᛲᛵ = r0;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ᛸᲁᲀᛲ r2 = this.ᛲᛲᛸᲈ;
        Window.Callback callback = r2.ᛷᲈᛸᲀ;
        if (callback == null || !r2.ᲁᲈᛳᛸ) {
            return;
        }
        callback.onMenuItemSelected(0, this.ᛴᛱᛲᛵ);
    }
}

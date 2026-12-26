package yyds;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛲᛵᛶ extends ClickableSpan {
    public final ᛴᛲᲈᲇ ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;
    public final int ᲁᲈᲁᛶ;

    public ᲈᛲᛵᛶ(int i, ᛴᛲᲈᲇ r2, int i2) {
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.ᛴᛱᛲᛵ);
        this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ.performAction(this.ᲁᲈᲁᛶ, bundle);
    }
}

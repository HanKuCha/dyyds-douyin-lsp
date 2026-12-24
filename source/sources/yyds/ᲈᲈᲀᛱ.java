package yyds;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᲈᲀᛱ extends ViewOutlineProvider {
    public final /* synthetic */ float ᛶᛴᛵᲁ;

    public ᲈᲈᲀᛱ(float f) {
        this.ᛶᛴᛵᲁ = f;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301880911073280L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-301902385909760L);
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), 20.0f * this.ᛶᛴᛵᲁ);
    }
}

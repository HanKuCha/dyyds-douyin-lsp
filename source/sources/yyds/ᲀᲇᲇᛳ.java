package yyds;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᲇᲇᛳ extends ViewOutlineProvider {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                outline.setRect(0, 0, view.getWidth(), view.getHeight());
                outline.setAlpha(0.0f);
                return;
            case 1:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401920819826688L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1401942294663168L);
                outline.setRect(0, 0, 0, 0);
                return;
            default:
                if (view != null) {
                    throw new ClassCastException();
                }
                view.getClass();
                throw new ClassCastException();
        }
    }
}

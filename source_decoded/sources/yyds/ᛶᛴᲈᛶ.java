package yyds;

import android.view.ActionProvider;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛴᲈᛶ implements ActionProvider.VisibilityListener {
    public final ActionProvider ᛶᛴᛵᲁ;
    public ᛶᲀᛸᛱ ᲈᛵᲇᛶ;

    public ᛶᛴᲈᛶ(ᲀᛷᛱᛳ r1, ActionProvider actionProvider) {
        this.ᛶᛴᛵᲁ = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        ᛶᲀᛸᛱ r0 = this.ᲈᛵᲇᛶ;
        if (r0 != null) {
            ᛳᛱᛶᲈ r1 = ((ᛷᛲᛱ) r0.ᛲᛲᛸᲈ).ᲁᛵᲀᛵ;
            r1.ᛶᛲᲁᲀ = true;
            r1.ᲇᲈᛱᛵ(true);
        }
    }
}

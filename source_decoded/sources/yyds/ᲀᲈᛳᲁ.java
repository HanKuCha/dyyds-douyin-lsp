package yyds;

import androidx.appcompat.widget.ActionBarContextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᲈᛳᲁ implements ᛴᛸᛵᛶ {
    public boolean ᛶᛴᛵᲁ = false;
    public final /* synthetic */ ActionBarContextView ᲇᛲᛲᛳ;
    public byte ᲈᛵᲇᛶ;

    public ᲀᲈᛳᲁ(ActionBarContextView actionBarContextView) {
        this.ᲇᛲᛲᛳ = actionBarContextView;
    }

    @Override // yyds.ᛴᛸᛵᛶ
    public final void ᛶᛴᛵᲁ() {
        if (this.ᛶᛴᛵᲁ) {
            return;
        }
        ActionBarContextView actionBarContextView = this.ᲇᛲᛲᛳ;
        actionBarContextView.ᛷᲈᛸᲀ = null;
        super/*android.view.View*/.setVisibility(this.ᲈᛵᲇᛶ);
    }

    @Override // yyds.ᛴᛸᛵᛶ
    public final void ᲇᛲᛲᛳ() {
        super/*android.view.View*/.setVisibility(0);
        this.ᛶᛴᛵᲁ = false;
    }

    @Override // yyds.ᛴᛸᛵᛶ
    public final void ᲈᛵᲇᛶ() {
        this.ᛶᛴᛵᲁ = true;
    }
}

package yyds;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᲈᛸᛴ extends FrameLayout implements ᛱᛷᛳᛶ {
    public final CollapsibleActionView ᛴᛱᛲᛵ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᲁᲈᛸᛴ(View view) {
        super(view.getContext());
        this.ᛴᛱᛲᛵ = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // yyds.ᛱᛷᛳᛶ
    public final void onActionViewCollapsed() {
        this.ᛴᛱᛲᛵ.onActionViewCollapsed();
    }

    @Override // yyds.ᛱᛷᛳᛶ
    public final void onActionViewExpanded() {
        this.ᛴᛱᛲᛵ.onActionViewExpanded();
    }
}

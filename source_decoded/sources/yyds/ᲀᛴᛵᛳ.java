package yyds;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛴᛵᛳ extends ᛳᛷᲀᛵ {
    public final ᛶᲇᛸᛵ ᛸᛳᛱᛷ;
    public final ᛲᛵᛵᲇ ᲀᛵᛵᲁ;

    public ᲀᛴᛵᛳ(ᛶᲇᛸᛵ r1) {
        this.ᛸᛳᛱᛷ = r1;
        ᛲᛵᛵᲇ r2 = this.ᲀᛵᛵᲁ;
        if (r2 != null) {
            this.ᲀᛵᛵᲁ = r2;
        } else {
            this.ᲀᛵᛵᲁ = new ᛲᛵᛵᲇ(this);
        }
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final boolean ᛲᛲᛸᲈ(View view, int i, Bundle bundle) {
        if (super.ᛲᛲᛸᲈ(view, i, bundle)) {
            return true;
        }
        ᛶᲇᛸᛵ r0 = this.ᛸᛳᛱᛷ;
        if (r0.ᛶᛵ() || r0.getLayoutManager() == null) {
            return false;
        }
        return r0.getLayoutManager().ᛱᲀᛲᲀ(i, bundle);
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final void ᛸᛲᛵᲁ(View view, ᛴᛲᲈᲇ r4) {
        this.ᛴᛱᛲᛵ.onInitializeAccessibilityNodeInfo(view, r4.ᛶᛴᛵᲁ);
        ᛶᲇᛸᛵ r2 = this.ᛸᛳᛱᛷ;
        if (r2.ᛶᛵ() || r2.getLayoutManager() == null) {
            return;
        }
        ᛵᛷᲇᛶ layoutManager = r2.getLayoutManager();
        ᛶᲇᛸᛵ r3 = layoutManager.ᲈᛵᲇᛶ;
        layoutManager.ᛷᲀᛸᛶ(r3.ᲁᲈᲁᛶ, r3.ᛱᲀᛲᲀ, r4);
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final void ᲇᛲᛲᛳ(View view, AccessibilityEvent accessibilityEvent) {
        super.ᲇᛲᛲᛳ(view, accessibilityEvent);
        if (!(view instanceof ᛶᲇᛸᛵ) || this.ᛸᛳᛱᛷ.ᛶᛵ()) {
            return;
        }
        ᛶᲇᛸᛵ r2 = (ᛶᲇᛸᛵ) view;
        if (r2.getLayoutManager() != null) {
            r2.getLayoutManager().ᛳᛱᲈᛳ(accessibilityEvent);
        }
    }
}

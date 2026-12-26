package yyds;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛵᛵᲇ extends ᛳᛷᲀᛵ {
    public final ᲀᛴᛵᛳ ᛸᛳᛱᛷ;
    public final WeakHashMap ᲀᛵᛵᲁ = new WeakHashMap();

    public ᛲᛵᛵᲇ(ᲀᛴᛵᛳ r2) {
        this.ᛸᛳᛱᛷ = r2;
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final boolean ᛲᛲᛸᲈ(View view, int i, Bundle bundle) {
        ᲀᛴᛵᛳ r0 = this.ᛸᛳᛱᛷ;
        ᛶᲇᛸᛵ r1 = r0.ᛸᛳᛱᛷ;
        ᛶᲇᛸᛵ r2 = r0.ᛸᛳᛱᛷ;
        if (r1.ᛶᛵ() || r2.getLayoutManager() == null) {
            return super.ᛲᛲᛸᲈ(view, i, bundle);
        }
        ᛳᛷᲀᛵ r3 = (ᛳᛷᲀᛵ) this.ᲀᛵᛵᲁ.get(view);
        if (r3 != null) {
            if (r3.ᛲᛲᛸᲈ(view, i, bundle)) {
                return true;
            }
        } else if (super.ᛲᛲᛸᲈ(view, i, bundle)) {
            return true;
        }
        ᛴᲁᛲᛱ r4 = r2.getLayoutManager().ᲈᛵᲇᛶ.ᲁᲈᲁᛶ;
        return false;
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final boolean ᛴᛱᛲᛵ(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        ᛳᛷᲀᛵ r0 = (ᛳᛷᲀᛵ) this.ᲀᛵᛵᲁ.get(viewGroup);
        return r0 != null ? r0.ᛴᛱᛲᛵ(viewGroup, view, accessibilityEvent) : this.ᛴᛱᛲᛵ.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final boolean ᛶᛴᛵᲁ(View view, AccessibilityEvent accessibilityEvent) {
        ᛳᛷᲀᛵ r0 = (ᛳᛷᲀᛵ) this.ᲀᛵᛵᲁ.get(view);
        return r0 != null ? r0.ᛶᛴᛵᲁ(view, accessibilityEvent) : this.ᛴᛱᛲᛵ.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final void ᛸᛲᛵᲁ(View view, ᛴᛲᲈᲇ r6) {
        AccessibilityNodeInfo accessibilityNodeInfo = r6.ᛶᛴᛵᲁ;
        ᲀᛴᛵᛳ r1 = this.ᛸᛳᛱᛷ;
        ᛶᲇᛸᛵ r2 = r1.ᛸᛳᛱᛷ;
        ᛶᲇᛸᛵ r3 = r1.ᛸᛳᛱᛷ;
        boolean z = r2.ᛶᛵ();
        View.AccessibilityDelegate accessibilityDelegate = this.ᛴᛱᛲᛵ;
        if (z || r3.getLayoutManager() == null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            return;
        }
        r3.getLayoutManager().ᲇᛳᛸᛱ(view, r6);
        ᛳᛷᲀᛵ r4 = (ᛳᛷᲀᛵ) this.ᲀᛵᛵᲁ.get(view);
        if (r4 != null) {
            r4.ᛸᛲᛵᲁ(view, r6);
        } else {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final void ᛸᛳᛱᛷ(View view, AccessibilityEvent accessibilityEvent) {
        ᛳᛷᲀᛵ r0 = (ᛳᛷᲀᛵ) this.ᲀᛵᛵᲁ.get(view);
        if (r0 != null) {
            r0.ᛸᛳᛱᛷ(view, accessibilityEvent);
        } else {
            super.ᛸᛳᛱᛷ(view, accessibilityEvent);
        }
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final void ᲁᲈᲁᛶ(View view, int i) {
        ᛳᛷᲀᛵ r0 = (ᛳᛷᲀᛵ) this.ᲀᛵᛵᲁ.get(view);
        if (r0 != null) {
            r0.ᲁᲈᲁᛶ(view, i);
        } else {
            super.ᲁᲈᲁᛶ(view, i);
        }
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final void ᲇᛲᛲᛳ(View view, AccessibilityEvent accessibilityEvent) {
        ᛳᛷᲀᛵ r0 = (ᛳᛷᲀᛵ) this.ᲀᛵᛵᲁ.get(view);
        if (r0 != null) {
            r0.ᲇᛲᛲᛳ(view, accessibilityEvent);
        } else {
            super.ᲇᛲᛲᛳ(view, accessibilityEvent);
        }
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final void ᲇᛸᛵᛶ(View view, AccessibilityEvent accessibilityEvent) {
        ᛳᛷᲀᛵ r0 = (ᛳᛷᲀᛵ) this.ᲀᛵᛵᲁ.get(view);
        if (r0 != null) {
            r0.ᲇᛸᛵᛶ(view, accessibilityEvent);
        } else {
            super.ᲇᛸᛵᛶ(view, accessibilityEvent);
        }
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final ᛷᛲᛴᛵ ᲈᛵᲇᛶ(View view) {
        ᛳᛷᲀᛵ r0 = (ᛳᛷᲀᛵ) this.ᲀᛵᛵᲁ.get(view);
        return r0 != null ? r0.ᲈᛵᲇᛶ(view) : super.ᲈᛵᲇᛶ(view);
    }
}

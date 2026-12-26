package yyds;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛵᛱᛲ extends View.AccessibilityDelegate {
    public final ᛳᛷᲀᛵ ᛶᛴᛵᲁ;

    public ᛲᛵᛱᛲ(ᛳᛷᲀᛵ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        ᛷᛲᛴᛵ r0 = this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(view);
        if (r0 != null) {
            return (AccessibilityNodeProvider) r0.ᛲᛲᛸᲈ;
        }
        return null;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.ᛶᛴᛵᲁ.ᲇᛲᛲᛳ(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        ᛴᛲᲈᲇ r0 = new ᛴᛲᲈᲇ(accessibilityNodeInfo);
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        accessibilityNodeInfo.setScreenReaderFocusable(ᲇᛲᛶᲇ.ᲇᛲᛲᛳ(view));
        accessibilityNodeInfo.setHeading(ᲇᛲᛶᲇ.ᲈᛵᲇᛶ(view));
        accessibilityNodeInfo.setPaneTitle(ᲇᛲᛶᲇ.ᛶᛴᛵᲁ(view));
        accessibilityNodeInfo.setStateDescription(ᲀᲀᛲᛳ.ᲈᛵᲇᛶ(view));
        this.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(view, r0);
        accessibilityNodeInfo.getText();
        List list = (List) view.getTag(1711867079);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        for (int i = 0; i < list.size(); i++) {
            r0.ᲈᛵᲇᛶ((ᛵᛸᲈᲀ) list.get(i));
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.ᛶᛴᛵᲁ.ᲇᛸᛵᛶ(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(viewGroup, view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        return this.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ(view, i, bundle);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEvent(View view, int i) {
        this.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(view, i);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.ᛶᛴᛵᲁ.ᛸᛳᛱᛷ(view, accessibilityEvent);
    }
}

package yyds;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᲈᲇ extends ᛳᛷᲀᛵ {
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    @Override // yyds.ᛳᛷᲀᛵ
    public final boolean ᛲᛲᛸᲈ(View view, int i, Bundle bundle) {
        int iMin;
        if (super.ᛲᛲᛸᲈ(view, i, bundle)) {
            return true;
        }
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        if (nestedScrollView.isEnabled()) {
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i == 4096) {
                iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                if (iMin != nestedScrollView.getScrollY()) {
                    nestedScrollView.ᛵᲇᛴᲇ(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                    return true;
                }
            } else if (i == 8192 || i == 16908344) {
                int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                if (iMax != nestedScrollView.getScrollY()) {
                    nestedScrollView.ᛵᲇᛴᲇ(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), true);
                    return true;
                }
            } else if (i == 16908346) {
                iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                if (iMin != nestedScrollView.getScrollY()) {
                    nestedScrollView.ᛵᲇᛴᲇ(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final void ᛸᛲᛵᲁ(View view, ᛴᛲᲈᲇ r4) {
        int scrollRange;
        AccessibilityNodeInfo accessibilityNodeInfo = r4.ᛶᛴᛵᲁ;
        this.ᛴᛱᛲᛵ.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        r4.ᛲᛲᛸᲈ("android.widget.ScrollView");
        if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
            return;
        }
        accessibilityNodeInfo.setScrollable(true);
        if (nestedScrollView.getScrollY() > 0) {
            r4.ᲈᛵᲇᛶ(ᛵᛸᲈᲀ.ᛴᛱᛲᛵ);
            r4.ᲈᛵᲇᛶ(ᛵᛸᲈᲀ.ᲁᲈᲁᛶ);
        }
        if (nestedScrollView.getScrollY() < scrollRange) {
            r4.ᲈᛵᲇᛶ(ᛵᛸᲈᲀ.ᲇᛸᛵᛶ);
            r4.ᲈᛵᲇᛶ(ᛵᛸᲈᲀ.ᛸᛳᛱᛷ);
        }
    }

    @Override // yyds.ᛳᛷᲀᛵ
    public final void ᲇᛲᛲᛳ(View view, AccessibilityEvent accessibilityEvent) {
        super.ᲇᛲᛲᛳ(view, accessibilityEvent);
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        accessibilityEvent.setClassName(ScrollView.class.getName());
        accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
        accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
        accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
        accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
        accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
    }
}

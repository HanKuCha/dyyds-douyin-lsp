package yyds;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᛳᛷᲀᛵ {
    public static final View.AccessibilityDelegate ᲁᲈᲁᛶ = new View.AccessibilityDelegate();
    public final ᛲᛵᛱᛲ ᛲᛲᛸᲈ;
    public final View.AccessibilityDelegate ᛴᛱᛲᛵ;

    public ᛳᛷᲀᛵ(View.AccessibilityDelegate accessibilityDelegate) {
        this.ᛴᛱᛲᛵ = accessibilityDelegate;
        this.ᛲᛲᛸᲈ = new ᛲᛵᛱᛲ(this);
    }

    public boolean ᛲᛲᛸᲈ(View view, int i, Bundle bundle) {
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(1711867079);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        for (int i2 = 0; i2 < list.size() && ((AccessibilityNodeInfo.AccessibilityAction) ((ᛵᛸᲈᲀ) list.get(i2)).ᛶᛴᛵᲁ).getId() != i; i2++) {
        }
        boolean zPerformAccessibilityAction = this.ᛴᛱᛲᛵ.performAccessibilityAction(view, i, bundle);
        if (zPerformAccessibilityAction || i != 1711865894 || bundle == null) {
            return zPerformAccessibilityAction;
        }
        int i3 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(1711867080);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i3)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            for (int i4 = 0; clickableSpanArr != null && i4 < clickableSpanArr.length; i4++) {
                if (clickableSpan.equals(clickableSpanArr[i4])) {
                    clickableSpan.onClick(view);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean ᛴᛱᛲᛵ(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.ᛴᛱᛲᛵ.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean ᛶᛴᛵᲁ(View view, AccessibilityEvent accessibilityEvent) {
        return this.ᛴᛱᛲᛵ.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public void ᛸᛲᛵᲁ(View view, ᛴᛲᲈᲇ r2) {
        this.ᛴᛱᛲᛵ.onInitializeAccessibilityNodeInfo(view, r2.ᛶᛴᛵᲁ);
    }

    public void ᛸᛳᛱᛷ(View view, AccessibilityEvent accessibilityEvent) {
        this.ᛴᛱᛲᛵ.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public void ᲁᲈᲁᛶ(View view, int i) {
        this.ᛴᛱᛲᛵ.sendAccessibilityEvent(view, i);
    }

    public void ᲇᛲᛲᛳ(View view, AccessibilityEvent accessibilityEvent) {
        this.ᛴᛱᛲᛵ.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void ᲇᛸᛵᛶ(View view, AccessibilityEvent accessibilityEvent) {
        this.ᛴᛱᛲᛵ.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public ᛷᛲᛴᛵ ᲈᛵᲇᛶ(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.ᛴᛱᛲᛵ.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new ᛷᛲᛴᛵ((Object) accessibilityNodeProvider, (byte) 1);
        }
        return null;
    }

    public ᛳᛷᲀᛵ() {
        this(ᲁᲈᲁᛶ);
    }
}

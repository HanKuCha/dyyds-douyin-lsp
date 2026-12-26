package yyds;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛴᛸ extends AccessibilityNodeProvider {
    public final ᛷᛲᛴᛵ ᛶᛴᛵᲁ;

    public ᛱᛴᛸ(ᛷᛲᛴᛵ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        this.ᛶᛴᛵᲁ.ᛲᛴᲁᛷ(i, new ᛴᛲᲈᲇ(accessibilityNodeInfo), str, bundle);
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        ᛴᛲᲈᲇ r0 = this.ᛶᛴᛵᲁ.ᲁᛵᲀᛵ(i);
        if (r0 == null) {
            return null;
        }
        return r0.ᛶᛴᛵᲁ;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i) {
        this.ᛶᛴᛵᲁ.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i) {
        ᛴᛲᲈᲇ r0 = this.ᛶᛴᛵᲁ.ᛸᛴᲈᛳ(i);
        if (r0 == null) {
            return null;
        }
        return r0.ᛶᛴᛵᲁ;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i, int i2, Bundle bundle) {
        return this.ᛶᛴᛵᲁ.ᲁᛵᛵᛶ(i, i2, bundle);
    }
}

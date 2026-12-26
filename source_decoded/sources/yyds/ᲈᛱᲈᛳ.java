package yyds;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛱᲈᛳ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛵᲇᛷᲁ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲈᛱᲈᛳ(ᛵᲇᛷᲁ r1, byte b) {
        super(1);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛵᲇᛷᲁ r3 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                View view = r3.ᛸᛳᛱᛷ;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                ᛱᛸᲈᲁ r4 = (ᛱᛸᲈᲁ) obj;
                if (r4.ᛲᛲᛸᲈ.contains(r4)) {
                    ᛱᲀᛶᲈ snapshotObserver = r3.ᛸᛳᛱᛷ.getSnapshotObserver();
                    snapshotObserver.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r4, r3.ᛶᛵ, new ᛸᲇᛷᛶ(r4, r3));
                }
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }
}

package yyds;

import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲇᛶᛶ extends ᲁᛱᛵᲁ implements ᲇᛲᛳᛷ, ᲁᲈᛷᛴ, ᛶᲀᛲᛶ, ᛵᛵᛵ {
    public final /* synthetic */ ᲈᛲᛵᛷ ᛵᲇᛴᲇ;
    public final ᲁᛷᛸᲇ ᲈᛶᛱᛳ = new ᲁᛷᛸᲇ(this, 2);

    public ᛱᲇᛶᛶ(ᲈᛲᛵᛷ r2) {
        this.ᛵᲇᛴᲇ = r2;
    }

    @Override // yyds.ᛵᛵᛵ
    public final Object ᛶᛲᲁᲀ() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // yyds.ᲇᛲᛳᛷ
    public final void ᛶᲈᛸ(ᛳᛷᛴᛱ r1) {
    }

    @Override // yyds.ᲁᲈᛷᛴ
    public final boolean ᲁᛵᛵᛶ(KeyEvent keyEvent) {
        ᛸᛱᛲᲀ r0;
        int[] iArr = ᛳᛵᛸᛷ.ᛶᛴᛵᲁ;
        long j = ᛴᛵᲈᛷ.ᛶᛴᛵᲁ(keyEvent.getKeyCode());
        Integer num = null;
        byte b = 1;
        if (ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᲈᛵᲇᛶ)) {
            r0 = new ᛸᛱᛲᲀ(2);
        } else if (ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᲇᛲᛲᛳ)) {
            r0 = new ᛸᛱᛲᲀ(1);
        } else if (ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᛸᛳᛱᛷ)) {
            r0 = new ᛸᛱᛲᲀ(keyEvent.isShiftPressed() ? 2 : 1);
        } else if (ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᛲᛲᛸᲈ)) {
            r0 = new ᛸᛱᛲᲀ(4);
        } else if (ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᛴᛱᛲᛵ)) {
            r0 = new ᛸᛱᛲᲀ(3);
        } else if (ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᛸᛲᛵᲁ) || ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᛶᛲᲁᲀ)) {
            r0 = new ᛸᛱᛲᲀ(5);
        } else if (ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᲇᛸᛵᛶ) || ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᲁᛱᲇᛳ)) {
            r0 = new ᛸᛱᛲᲀ(6);
        } else if (ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᲁᲈᲁᛶ) || ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᛷᲈᛸᲀ) || ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᛲᛴᲁᛷ)) {
            r0 = new ᛸᛱᛲᲀ(7);
        } else {
            r0 = (ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᛶᛴᛵᲁ) || ᛷᲀᛴᛴ.ᛶᛴᛵᲁ(j, ᛷᲀᛴᛴ.ᲁᲈᛳᛸ)) ? new ᛸᛱᛲᲀ(8) : null;
        }
        if (r0 != null) {
            byte b2 = r0.ᛶᛴᛵᲁ;
            if (ᛱᲈᛳᛲ.ᛵᛷᛶ(keyEvent) == 2) {
                ᲈᛲᛵᛷ r12 = this.ᛵᲇᛴᲇ;
                ((ᲇᛴᲀᲈ) r12.getFocusOwner()).getClass();
                Boolean bool = ((ᲇᛴᲀᲈ) r12.getFocusOwner()).ᲇᛸᛵᛶ(b2, r12.getEmbeddedViewFocusRect(), new ᲁᛷᛸᲇ(r0, b));
                if (bool != null ? bool.booleanValue() : true) {
                    return true;
                }
                if (b2 == 1 || b2 == 2) {
                    if (b2 == 5) {
                        num = 33;
                    } else if (b2 == 6) {
                        num = 130;
                    } else if (b2 == 3) {
                        num = 17;
                    } else if (b2 == 4) {
                        num = 66;
                    } else if (b2 == 1) {
                        num = 2;
                    } else if (b2 == 2) {
                        num = 1;
                    }
                    View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) r12.getRootView(), r12.getView(), num != null ? num.intValue() : 2);
                    if (viewFindNextFocus == null || viewFindNextFocus.equals(r12)) {
                        return ((ᲇᛴᲀᲈ) r12.getFocusOwner()).ᛲᛲᛸᲈ(b2);
                    }
                }
            }
        }
        return false;
    }

    @Override // yyds.ᛶᲀᛲᛶ
    public final ᛸᛳᛸᛷ ᲇᛸᛵᛶ(ᛶᛷᛶᲁ r7, ᛲᲈᲀᲇ r8, long j) {
        ᛳᛱ r9 = r8.ᲇᛸᛵᛶ(j);
        return r7.ᲀᛷᛲᲈ(r9.ᛴᛱᛲᛵ, r9.ᛲᛲᛸᲈ, ᛶᲇᛵᲈ.ᛴᛱᛲᛵ, this.ᲈᛶᛱᛳ, new ᛷᛲᲁᛳ(r9, (byte) 0));
    }
}

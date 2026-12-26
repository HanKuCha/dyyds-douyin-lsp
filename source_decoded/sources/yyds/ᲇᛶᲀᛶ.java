package yyds;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛶᲀᛶ extends ᛳᲁᲈᛶ {
    public final /* synthetic */ byte ᛲᛴᲁᛷ = 0;
    public final /* synthetic */ View ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᛶᲀᛶ(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.ᲇᲈᛱᛵ = actionMenuItemView;
    }

    @Override // yyds.ᛳᲁᲈᛶ
    public final boolean ᛸᛲᛵᲁ() {
        switch (this.ᛲᛴᲁᛷ) {
            case 1:
                ᛱᛳᲀᛳ r1 = ((ᲀᛴᛱᲀ) this.ᲇᲈᛱᛵ).ᛸᛳᛱᛷ;
                if (r1.ᛳᲈᲁᛲ != null) {
                    return false;
                }
                r1.ᛴᛱᛲᛵ();
                return true;
            default:
                return super.ᛸᛲᛵᲁ();
        }
    }

    @Override // yyds.ᛳᲁᲈᛶ
    public final boolean ᲇᛲᛲᛳ() {
        ᛱᲇᲈ r3;
        byte b = this.ᛲᛴᲁᛷ;
        View view = this.ᲇᲈᛱᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                ᛳᲀᛵᛷ r0 = actionMenuItemView.ᛲᛴᲁᛷ;
                return r0 != null && r0.ᛶᛴᛵᲁ(actionMenuItemView.ᲁᲈᛳᛸ) && (r3 = ᲈᛵᲇᛶ()) != null && r3.ᛶᛴᛵᲁ();
            default:
                ((ᲀᛴᛱᲀ) view).ᛸᛳᛱᛷ.ᲁᲈᛳᛸ();
                return true;
        }
    }

    @Override // yyds.ᛳᲁᲈᛶ
    public final ᛱᲇᲈ ᲈᛵᲇᛶ() {
        ᛱᛳᛷᛶ r2;
        byte b = this.ᛲᛴᲁᛷ;
        View view = this.ᲇᲈᛱᛵ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛸᛳᛶ r3 = ((ActionMenuItemView) view).ᛵᛷᛶ;
                if (r3 == null || (r2 = ((ᲀᛴᛴᲀ) r3).ᛶᛴᛵᲁ.ᲇᲈᛷᲈ) == null) {
                    return null;
                }
                return r2.ᛶᛴᛵᲁ();
            default:
                ᛱᛳᛷᛶ r4 = ((ᲀᛴᛱᲀ) view).ᛸᛳᛱᛷ.ᛶᛱᛳᛸ;
                if (r4 != null) {
                    return r4.ᛶᛴᛵᲁ();
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᛶᲀᛶ(ᲀᛴᛱᲀ r2, ᲀᛴᛱᲀ r3) {
        super(r3);
        this.ᲇᲈᛱᛵ = r2;
    }
}

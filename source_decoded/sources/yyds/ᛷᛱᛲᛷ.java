package yyds;

import android.view.ViewConfiguration;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛱᛲᛷ implements ᛴᲇᛶᛷ {
    public final ViewConfiguration ᛶᛴᛵᲁ;

    public ᛷᛱᛲᛷ(ViewConfiguration viewConfiguration) {
        this.ᛶᛴᛵᲁ = viewConfiguration;
    }

    @Override // yyds.ᛴᲇᛶᛷ
    public final float ᛶᛴᛵᲁ() {
        return this.ᛶᛴᛵᲁ.getScaledMaximumFlingVelocity();
    }

    @Override // yyds.ᛴᲇᛶᛷ
    public final float ᛸᛲᛵᲁ() {
        return this.ᛶᛴᛵᲁ.getScaledTouchSlop();
    }

    @Override // yyds.ᛴᲇᛶᛷ
    public final long ᲇᛲᛲᛳ() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // yyds.ᛴᲇᛶᛷ
    public final long ᲈᛵᲇᛶ() {
        return ViewConfiguration.getDoubleTapTimeout();
    }
}

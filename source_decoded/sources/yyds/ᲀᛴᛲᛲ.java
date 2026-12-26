package yyds;

import android.os.Build;
import android.view.View;
import android.view.WindowInsetsAnimation;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛴᛲᛲ extends ᲇᲀᛱᲁ implements Runnable, ᛵᛴᛴᛷ, View.OnAttachStateChangeListener {
    public boolean ᛷᲈᛸᲀ;
    public final ᛷᛷᛴᛵ ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public ᲀᲇᲈᲇ ᲁᲈᛳᛸ;

    public ᲀᛴᛲᛲ(ᛷᛷᛴᛵ r2) {
        super(!r2.ᲁᛵᲀᛵ ? 1 : 0);
        this.ᛸᛳᛱᛷ = r2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.ᲀᛵᛵᲁ) {
            this.ᲀᛵᛵᲁ = false;
            this.ᛷᲈᛸᲀ = false;
            ᲀᲇᲈᲇ r0 = this.ᲁᲈᛳᛸ;
            if (r0 != null) {
                ᛷᛷᛴᛵ r1 = this.ᛸᛳᛱᛷ;
                r1.ᛸᛳᛶᲁ.ᛴᛱᛲᛵ(ᛵᛳᲁᲈ.ᲁᛵᛵᛶ(r0.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ(8)));
                ᛷᛷᛴᛵ.ᲈᛵᲇᛶ(r1, r0);
                this.ᲁᲈᛳᛸ = null;
            }
        }
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final void ᛲᛲᛸᲈ(ᛵᛵᛳᲁ r6) {
        this.ᲀᛵᛵᲁ = false;
        this.ᛷᲈᛸᲀ = false;
        ᲀᲇᲈᲇ r0 = this.ᲁᲈᛳᛸ;
        if (((WindowInsetsAnimation) r6.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ).getDurationMillis() > 0 && r0 != null) {
            ᛱᛲᛱᛴ r7 = r0.ᛶᛴᛵᲁ;
            ᛷᛷᛴᛵ r1 = this.ᛸᛳᛱᛷ;
            r1.ᛸᛳᛶᲁ.ᛴᛱᛲᛵ(ᛵᛳᲁᲈ.ᲁᛵᛵᛶ(r7.ᲁᲈᲁᛶ(8)));
            r1.ᛵᛷᛶ.ᛴᛱᛲᛵ(ᛵᛳᲁᲈ.ᲁᛵᛵᛶ(r7.ᲁᲈᲁᛶ(8)));
            ᛷᛷᛴᛵ.ᲈᛵᲇᛶ(r1, r0);
        }
        this.ᲁᲈᛳᛸ = null;
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final void ᛸᛳᛱᛷ() {
        this.ᲀᛵᛵᲁ = true;
        this.ᛷᲈᛸᲀ = true;
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final ᲀᲇᲈᲇ ᲀᛵᛵᲁ(ᲀᲇᲈᲇ r1, List list) {
        ᛷᛷᛴᛵ r0 = this.ᛸᛳᛱᛷ;
        ᛷᛷᛴᛵ.ᲈᛵᲇᛶ(r0, r1);
        return r0.ᲁᛵᲀᛵ ? ᲀᲇᲈᲇ.ᲈᛵᲇᛶ : r1;
    }

    @Override // yyds.ᲇᲀᛱᲁ
    public final ᲁᛱᛸᛱ ᲁᲈᛳᛸ(ᛵᛵᛳᲁ r1, ᲁᛱᛸᛱ r2) {
        this.ᲀᛵᛵᲁ = false;
        return r2;
    }

    @Override // yyds.ᛵᛴᛴᛷ
    public final ᲀᲇᲈᲇ ᲇᛲᛲᛳ(View view, ᲀᲇᲈᲇ r7) {
        this.ᲁᲈᛳᛸ = r7;
        ᛷᛷᛴᛵ r0 = this.ᛸᛳᛱᛷ;
        ᲁᲈᛶᛴ r1 = r0.ᛵᛷᛶ;
        ᛱᛲᛱᛴ r2 = r7.ᛶᛴᛵᲁ;
        r1.ᛴᛱᛲᛵ(ᛵᛳᲁᲈ.ᲁᛵᛵᛶ(r2.ᲁᲈᲁᛶ(8)));
        if (this.ᲀᛵᛵᲁ) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.ᛷᲈᛸᲀ) {
            r0.ᛸᛳᛶᲁ.ᛴᛱᛲᛵ(ᛵᛳᲁᲈ.ᲁᛵᛵᛶ(r2.ᲁᲈᲁᛶ(8)));
            ᛷᛷᛴᛵ.ᲈᛵᲇᛶ(r0, r7);
        }
        return r0.ᲁᛵᲀᛵ ? ᲀᲇᲈᲇ.ᲈᛵᲇᛶ : r7;
    }
}

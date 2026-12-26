package yyds;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛱᲁᛱ extends ᲇᛲᛳᲀ implements ᲇᛷᛱᛸ {
    public WeakReference ᛷᲈᛸᲀ;
    public final ᛳᛱᛶᲈ ᛸᛳᛱᛷ;
    public ᛸᛴᲇ ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲇᲀᛱᲇ ᲁᲈᛳᛸ;
    public final Context ᲁᲈᲁᛶ;

    public ᛱᛱᲁᛱ(ᲇᲀᛱᲇ r1, Context context, ᛸᛴᲇ r3) {
        this.ᲁᲈᛳᛸ = r1;
        this.ᲁᲈᲁᛶ = context;
        this.ᲀᛵᛵᲁ = r3;
        ᛳᛱᛶᲈ r2 = new ᛳᛱᛶᲈ(context);
        r2.ᛵᛷᛶ = true;
        this.ᛸᛳᛱᛷ = r2;
        r2.ᲀᛵᛵᲁ = this;
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final CharSequence ᛲᛲᛸᲈ() {
        return this.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ.getSubtitle();
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᛲᛴᲁᛷ(CharSequence charSequence) {
        this.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ.setTitle(charSequence);
    }

    @Override // yyds.ᲇᛷᛱᛸ
    public final boolean ᛴᛱᛲᛵ(ᛳᛱᛶᲈ r1, MenuItem menuItem) {
        ᛸᛴᲇ r2 = this.ᲀᛵᛵᲁ;
        if (r2 != null) {
            return ((ᛶᛴᛲᲀ) r2.ᛲᛲᛸᲈ).ᛵᛷᛶ(this, menuItem);
        }
        return false;
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᛶᛲᲁᲀ(CharSequence charSequence) {
        this.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ.setSubtitle(charSequence);
    }

    @Override // yyds.ᲇᛷᛱᛸ
    public final void ᛶᛴᛵᲁ(ᛳᛱᛶᲈ r1) {
        if (this.ᲀᛵᛵᲁ != null) {
            ᛸᛳᛱᛷ();
            ᛱᛳᲀᛳ r0 = this.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ;
            if (r0 != null) {
                r0.ᲁᲈᛳᛸ();
            }
        }
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᛷᲈᛸᲀ(View view) {
        this.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ.setCustomView(view);
        this.ᛷᲈᛸᲀ = new WeakReference(view);
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final ᛳᛱᛶᲈ ᛸᛲᛵᲁ() {
        return this.ᛸᛳᛱᛷ;
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᛸᛳᛱᛷ() {
        if (this.ᲁᲈᛳᛸ.ᛸᛳᛱᛷ != this) {
            return;
        }
        ᛳᛱᛶᲈ r0 = this.ᛸᛳᛱᛷ;
        r0.ᲈᛴᛱᲇ();
        try {
            this.ᲀᛵᛵᲁ.ᛶᲈᛸ(this, r0);
        } finally {
            r0.ᛸᛴᲈᛳ();
        }
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final boolean ᲀᛵᛵᲁ() {
        return this.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ.ᛶᛱᛳᛸ;
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᲁᛱᲇᛳ(int i) {
        ᛲᛴᲁᛷ(this.ᲁᲈᛳᛸ.ᛶᛴᛵᲁ.getResources().getString(i));
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᲁᲈᛳᛸ(int i) {
        ᛶᛲᲁᲀ(this.ᲁᲈᛳᛸ.ᛶᛴᛵᲁ.getResources().getString(i));
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final CharSequence ᲁᲈᲁᛶ() {
        return this.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ.getTitle();
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final View ᲇᛲᛲᛳ() {
        WeakReference weakReference = this.ᛷᲈᛸᲀ;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final MenuInflater ᲇᛸᛵᛶ() {
        return new ᛸᲈᲁᛸ(this.ᲁᲈᲁᛶ);
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᲇᲈᛱᛵ(boolean z) {
        this.ᛲᛲᛸᲈ = z;
        this.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ.setTitleOptional(z);
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᲈᛵᲇᛶ() {
        ᲇᲀᛱᲇ r0 = this.ᲁᲈᛳᛸ;
        if (r0.ᛸᛳᛱᛷ != this) {
            return;
        }
        if (r0.ᲇᲈᛱᛵ) {
            r0.ᲀᛵᛵᲁ = this;
            r0.ᛷᲈᛸᲀ = this.ᲀᛵᛵᲁ;
        } else {
            this.ᲀᛵᛵᲁ.ᲀᲈᛳᲁ(this);
        }
        this.ᲀᛵᛵᲁ = null;
        r0.ᛶᛴᛵᲁ(false);
        ActionBarContextView actionBarContextView = r0.ᛴᛱᛲᛵ;
        if (actionBarContextView.ᲇᲈᛱᛵ == null) {
            actionBarContextView.ᲇᛸᛵᛶ();
        }
        r0.ᲇᛲᛲᛳ.setHideOnContentScrollEnabled(r0.ᛵᲇᛴᲇ);
        r0.ᛸᛳᛱᛷ = null;
    }
}

package yyds;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛵᛱ extends ᲇᛲᛳᲀ implements ᲇᛷᛱᛸ {
    public ᛳᛱᛶᲈ ᛶᛲᲁᲀ;
    public WeakReference ᛷᲈᛸᲀ;
    public ActionBarContextView ᛸᛳᛱᛷ;
    public ᛸᛴᲇ ᲀᛵᛵᲁ;
    public boolean ᲁᲈᛳᛸ;
    public Context ᲁᲈᲁᛶ;

    @Override // yyds.ᲇᛲᛳᲀ
    public final CharSequence ᛲᛲᛸᲈ() {
        return this.ᛸᛳᛱᛷ.getSubtitle();
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᛲᛴᲁᛷ(CharSequence charSequence) {
        this.ᛸᛳᛱᛷ.setTitle(charSequence);
    }

    @Override // yyds.ᲇᛷᛱᛸ
    public final boolean ᛴᛱᛲᛵ(ᛳᛱᛶᲈ r1, MenuItem menuItem) {
        return ((ᛶᛴᛲᲀ) this.ᲀᛵᛵᲁ.ᛲᛲᛸᲈ).ᛵᛷᛶ(this, menuItem);
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᛶᛲᲁᲀ(CharSequence charSequence) {
        this.ᛸᛳᛱᛷ.setSubtitle(charSequence);
    }

    @Override // yyds.ᲇᛷᛱᛸ
    public final void ᛶᛴᛵᲁ(ᛳᛱᛶᲈ r1) {
        ᛸᛳᛱᛷ();
        ᛱᛳᲀᛳ r0 = this.ᛸᛳᛱᛷ.ᛸᛳᛱᛷ;
        if (r0 != null) {
            r0.ᲁᲈᛳᛸ();
        }
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᛷᲈᛸᲀ(View view) {
        this.ᛸᛳᛱᛷ.setCustomView(view);
        this.ᛷᲈᛸᲀ = view != null ? new WeakReference(view) : null;
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final ᛳᛱᛶᲈ ᛸᛲᛵᲁ() {
        return this.ᛶᛲᲁᲀ;
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᛸᛳᛱᛷ() {
        this.ᲀᛵᛵᲁ.ᛶᲈᛸ(this, this.ᛶᛲᲁᲀ);
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final boolean ᲀᛵᛵᲁ() {
        return this.ᛸᛳᛱᛷ.ᛶᛱᛳᛸ;
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᲁᛱᲇᛳ(int i) {
        ᛲᛴᲁᛷ(this.ᲁᲈᲁᛶ.getString(i));
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᲁᲈᛳᛸ(int i) {
        ᛶᛲᲁᲀ(this.ᲁᲈᲁᛶ.getString(i));
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final CharSequence ᲁᲈᲁᛶ() {
        return this.ᛸᛳᛱᛷ.getTitle();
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
        return new ᛸᲈᲁᛸ(this.ᛸᛳᛱᛷ.getContext());
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᲇᲈᛱᛵ(boolean z) {
        this.ᛲᛲᛸᲈ = z;
        this.ᛸᛳᛱᛷ.setTitleOptional(z);
    }

    @Override // yyds.ᲇᛲᛳᲀ
    public final void ᲈᛵᲇᛶ() {
        if (this.ᲁᲈᛳᛸ) {
            return;
        }
        this.ᲁᲈᛳᛸ = true;
        this.ᲀᛵᛵᲁ.ᲀᲈᛳᲁ(this);
    }
}

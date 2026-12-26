package yyds;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲁᲇᛴ extends ActionMode {
    public final Context ᛶᛴᛵᲁ;
    public final ᲇᛲᛳᲀ ᲈᛵᲇᛶ;

    public ᛷᲁᲇᛴ(Context context, ᲇᛲᛳᲀ r2) {
        this.ᛶᛴᛵᲁ = context;
        this.ᲈᛵᲇᛶ = r2;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new ᛷᲁᛶ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ.ᛸᛲᛵᲁ());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.ᲈᛵᲇᛶ.ᲇᛸᛵᛶ();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.ᲈᛵᲇᛶ.ᲁᲈᲁᛶ();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.ᲈᛵᲇᛶ.ᛲᛲᛸᲈ;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.ᲈᛵᲇᛶ.ᛸᛳᛱᛷ();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.ᲈᛵᲇᛶ.ᲀᛵᛵᲁ();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.ᲈᛵᲇᛶ.ᛷᲈᛸᲀ(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.ᲈᛵᲇᛶ.ᛶᛲᲁᲀ(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.ᲈᛵᲇᛶ.ᛲᛴᲁᛷ(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z) {
        this.ᲈᛵᲇᛶ.ᲇᲈᛱᛵ(z);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i) {
        this.ᲈᛵᲇᛶ.ᲁᲈᛳᛸ(i);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i) {
        this.ᲈᛵᲇᛶ.ᲁᛱᲇᛳ(i);
    }
}

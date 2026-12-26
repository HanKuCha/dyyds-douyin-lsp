package yyds;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᛴᛶ implements ᲈᛳᛲᛲ, DialogInterface.OnClickListener {
    public ᛶᛲᲁᛲ ᛲᛲᛸᲈ;
    public ᛶᲇᛳᲀ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛱᛵᲈᛵ ᛸᛳᛱᛷ;
    public CharSequence ᲁᲈᲁᛶ;

    public ᛳᛳᛴᛶ(ᛱᛵᲈᛵ r1) {
        this.ᛸᛳᛱᛷ = r1;
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final void dismiss() {
        ᛶᲇᛳᲀ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            r0.dismiss();
            this.ᛴᛱᛲᛵ = null;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        ᛱᛵᲈᛵ r4 = this.ᛸᛳᛱᛷ;
        r4.setSelection(i);
        if (r4.getOnItemClickListener() != null) {
            r4.performItemClick(null, i, this.ᛲᛲᛸᲈ.getItemId(i));
        }
        dismiss();
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final void ᛲᛲᛸᲈ(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final void ᛶᛲᲁᲀ(ListAdapter listAdapter) {
        this.ᛲᛲᛸᲈ = (ᛶᛲᲁᛲ) listAdapter;
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final boolean ᛶᛴᛵᲁ() {
        ᛶᲇᛳᲀ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return r0.isShowing();
        }
        return false;
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final int ᛷᲈᛸᲀ() {
        return 0;
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final void ᛸᛲᛵᲁ(CharSequence charSequence) {
        this.ᲁᲈᲁᛶ = charSequence;
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final void ᛸᛳᛱᛷ(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final void ᲀᛵᛵᲁ(int i, int i2) {
        if (this.ᛲᛲᛸᲈ == null) {
            return;
        }
        ᛱᛵᲈᛵ r1 = this.ᛸᛳᛱᛷ;
        ᛳᲇᲈᛲ r0 = new ᛳᲇᲈᛲ(r1.getPopupContext());
        ᲀᛴᛶᛶ r2 = (ᲀᛴᛶᛶ) r0.ᲇᛲᛲᛳ;
        CharSequence charSequence = this.ᲁᲈᲁᛶ;
        if (charSequence != null) {
            r2.ᛸᛲᛵᲁ = charSequence;
        }
        ᛶᛲᲁᛲ r3 = this.ᛲᛲᛸᲈ;
        int selectedItemPosition = r1.getSelectedItemPosition();
        r2.ᛲᛲᛸᲈ = r3;
        r2.ᲁᲈᲁᛶ = this;
        r2.ᲀᛵᛵᲁ = selectedItemPosition;
        r2.ᛸᛳᛱᛷ = true;
        ᛶᲇᛳᲀ r4 = r0.ᲇᛸᛵᛶ();
        this.ᛴᛱᛲᛵ = r4;
        AlertController$RecycleListView alertController$RecycleListView = r4.ᛷᲈᛸᲀ.ᲇᛸᛵᛶ;
        ᛷᛳᛵᛳ.ᛸᛲᛵᲁ(alertController$RecycleListView, i);
        ᛷᛳᛵᛳ.ᲇᛲᛲᛳ(alertController$RecycleListView, i2);
        this.ᛴᛱᛲᛵ.show();
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final CharSequence ᲁᲈᛳᛸ() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final void ᲁᲈᲁᛶ(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final Drawable ᲇᛲᛲᛳ() {
        return null;
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final void ᲇᛸᛵᛶ(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // yyds.ᲈᛳᛲᛲ
    public final int ᲈᛵᲇᛶ() {
        return 0;
    }
}

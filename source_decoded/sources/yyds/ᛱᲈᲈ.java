package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ListAdapter;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲈᲈ extends ᛳᲇᲇᛶ {
    public int[] ᛱᲀᛲᲀ;
    public String ᛲᛲᛱᲀ;
    public ArrayList ᛲᲁᛷᛶ;
    public long ᛳᛵᲀᛶ;
    public CharSequence[] ᛵᛵᛴ;
    public float ᛶᛵᛵᛷ;
    public ᛱᲈᲈ ᛷᲀᛸᛶ;
    public int ᛷᲇᛲᛷ;
    public ᛷᲁᛳᛳ ᛸᛲᛱᲀ;
    public List ᛸᲀᲇᛲ;
    public ᲀᛸᲀᲇ ᛸᲁᲈᲀ;
    public HashMap ᲀᛷᛲᲈ;
    public boolean ᲇᛳᛸᛱ;
    public String ᲇᛴᲈᲈ;
    public EditText ᲈᛴᛸᲀ;
    public int ᲈᛵᛷᛶ;

    public static ᛱᲈᲈ ᛷᲀᛸᛶ(Context context) {
        ᛱᲈᲈ r0 = new ᛱᲈᲈ();
        r0.ᛷᲀᛸᛶ = r0;
        r0.ᲇᛳᛸᛱ = true;
        r0.ᛷᲇᛲᛷ = -1;
        r0.ᲈᛵᛷᛶ = 1;
        r0.ᲀᛷᛲᲈ = new HashMap();
        r0.ᲇᛴᲈᲈ = "Search";
        r0.ᛲᛲᛱᲀ = "";
        r0.ᛳᛵᲀᛶ = 0L;
        r0.ᛶᛲᲁᲀ = context;
        return r0;
    }

    @Override // yyds.ᛱᛴᲀᲁ
    public final void ᛱᛸᛷᛸ() {
        ViewGroup viewGroup;
        ᲀᛸᲀᲇ r3;
        ViewGroup viewGroup2;
        ᲇᲇᛶᲀ r0 = this.dialogImpl;
        if (r0 == null || (viewGroup = r0.ᛴᛱᛲᛵ) == null) {
            return;
        }
        viewGroup.setVisibility(0);
        this.ᲇᲈᛱᛵ.getClass();
        if (!this.ᲇᛳᛸᛱ) {
            this.dialogImpl.bkg.getClass();
        }
        int i = ᛲᲀᛳᛶ() ? 1711800721 : 1711800722;
        ᛲᲀᛳᛶ();
        Context context = this.ᛶᛲᲁᲀ;
        if (context == null) {
            context = ᛵᛷᛶ();
        }
        Context context2 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ();
        if (context2 != null) {
            context = context2;
        }
        if (ᛲᲀᛳᛶ()) {
            r3 = new ᲀᛸᲀᲇ(context);
            this.ᛸᲁᲈᲀ = r3;
        } else {
            r3 = new ᲀᛸᲀᲇ(context, 0);
            this.ᛸᲁᲈᲀ = r3;
        }
        r3.setOverScrollMode(2);
        this.ᛸᲁᲈᲀ.setDivider(ᲁᛵᲀᛵ().getDrawable(i));
        this.ᛸᲁᲈᲀ.setDividerHeight(1);
        ᲀᛸᲀᲇ r1 = this.ᛸᲁᲈᲀ;
        r1.ᛴᛱᛲᛵ = new ᲇᛸᲇᲇ(this, (byte) 1);
        r1.setOnItemClickListener(new ᛶᛱᲁ(this, (byte) 1));
        ᲇᲇᛶᲀ r2 = this.dialogImpl;
        if (r2 != null && (viewGroup2 = r2.ᛴᛱᛲᛵ) != null && this.ᛸᲁᲈᲀ != null) {
            viewGroup2.removeAllViews();
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            if (this.ᲈᛴᛸᲀ != null) {
                ᲇᛳᛸᛱ();
            }
            this.ᛸᲁᲈᲀ.setVisibility(0);
            this.ᲈᛴᛸᲀ = null;
            this.dialogImpl.ᛴᛱᛲᛵ.addView(this.ᛸᲁᲈᲀ, layoutParams);
        }
        ᛶᛱᛸᛲ();
    }

    @Override // yyds.ᛳᲇᲇᛶ, yyds.ᛱᛴᲀᲁ
    public final String ᛲᛲᛸᲈ() {
        return ᛱᲈᲈ.class.getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    public final void ᛲᲁᛷᛶ() {
        Drawable drawableMutate;
        EditText editText = this.ᲈᛴᛸᲀ;
        if (editText == null) {
            return;
        }
        Drawable drawableMutate2 = ᛶᛵᲈ.ᲁᛱᲇᛳ(editText.getContext(), 1711800632);
        if (drawableMutate2 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            drawableMutate2.setTintList(ColorStateList.valueOf(ᲁᛵᲀᛵ().getColor(ᛲᲀᛳᛶ() ? 1711669296 : 1711669552)));
            drawableMutate2.setBounds(0, 0, ᲁᲈᲁᛶ(18.0f), ᲁᲈᲁᛶ(18.0f));
        }
        if (TextUtils.isEmpty(this.ᲈᛴᛸᲀ.getText())) {
            drawableMutate = null;
        } else {
            drawableMutate = ᛶᛵᲈ.ᲁᛱᲇᛳ(this.ᲈᛴᛸᲀ.getContext(), 1711800631);
            if (drawableMutate != null) {
                drawableMutate = drawableMutate.mutate();
                drawableMutate.setTintList(ColorStateList.valueOf(ᲁᛵᲀᛵ().getColor(ᛲᲀᛳᛶ() ? 1711669296 : 1711669552)));
                drawableMutate.setBounds(0, 0, ᲁᲈᲁᛶ(18.0f), ᲁᲈᲁᛶ(18.0f));
            }
        }
        this.ᲈᛴᛸᲀ.setCompoundDrawables(drawableMutate2, null, drawableMutate, null);
    }

    @Override // yyds.ᛳᲇᲇᛶ
    public final boolean ᛳᲁᲇ() {
        EditText editText = this.ᲈᛴᛸᲀ;
        if (editText == null || !editText.hasFocus()) {
            return false;
        }
        ᲇᛳᛸᛱ();
        return true;
    }

    @Override // yyds.ᛳᲇᲇᛶ
    public final boolean ᛴᛸᲁᛷ() {
        int i = this.ᛳᛱᲈᛳ;
        if (i != 0) {
            return i == 1;
        }
        return this.ᲁᛱᲇᛳ;
    }

    @Override // yyds.ᛳᲇᲇᛶ
    public final void ᛶᛱᛸᛲ() {
        if (this.dialogImpl == null) {
            return;
        }
        if (this.ᛸᲁᲈᲀ != null) {
            ᛷᲁᛳᛳ r0 = this.ᛸᛲᛱᲀ;
            if (r0 == null) {
                ᛱᲈᲈ r2 = this.ᛷᲀᛸᛶ;
                Context context = this.ᛶᛲᲁᲀ;
                if (context == null) {
                    context = ᛵᛷᛶ();
                }
                Context context2 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ();
                if (context2 != null) {
                    context = context2;
                }
                List arrayList = this.ᛸᲀᲇᛲ;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                ᛷᲁᛳᛳ r1 = new ᛷᲁᛳᛳ((byte) 1);
                r1.ᛲᛲᛸᲈ = arrayList;
                Context context3 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ();
                if (context3 != null) {
                    context = context3;
                }
                r1.ᲁᲈᲁᛶ = context;
                r1.ᲀᛵᛵᲁ = r2;
                this.ᛸᛲᛱᲀ = r1;
            } else {
                List arrayList2 = this.ᛸᲀᲇᛲ;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                r0.ᛲᛲᛸᲈ = arrayList2;
            }
            ListAdapter adapter = this.ᛸᲁᲈᲀ.getAdapter();
            ᲀᛸᲀᲇ r3 = this.ᛸᲁᲈᲀ;
            if (adapter == null) {
                r3.setAdapter((ListAdapter) this.ᛸᛲᛱᲀ);
            } else {
                ListAdapter adapter2 = r3.getAdapter();
                ᛷᲁᛳᛳ r4 = this.ᛸᛲᛱᲀ;
                if (adapter2 != r4) {
                    this.ᛸᲁᲈᲀ.setAdapter((ListAdapter) r4);
                } else {
                    r4.notifyDataSetChanged();
                }
            }
        }
        EditText editText = this.ᲈᛴᛸᲀ;
        if (editText != null) {
            editText.setHint(this.ᲇᛴᲈᲈ);
            this.ᲈᛴᛸᲀ.setBackgroundResource(ᛲᲀᛳᛶ() ? 1711800719 : 1711800720);
            EditText editText2 = this.ᲈᛴᛸᲀ;
            Resources resources = ᲁᛵᲀᛵ();
            ᛲᲀᛳᛶ();
            this.ᲇᲈᛱᛵ.getClass();
            ᛲᲀᛳᛶ();
            editText2.setTextColor(resources.getColor(ᛲᲀᛳᛶ() ? 1711669303 : 1711669559));
            this.ᲈᛴᛸᲀ.setHintTextColor(ᲁᛵᲀᛵ().getColor(ᛲᲀᛳᛶ() ? 1711669296 : 1711669552));
            ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(this.ᲈᛴᛸᲀ, null);
            this.ᲈᛴᛸᲀ.setSingleLine(true);
            this.ᲈᛴᛸᲀ.setMaxLines(1);
            ᛲᲁᛷᛶ();
            Editable text = this.ᲈᛴᛸᲀ.getText();
            String str = this.ᛲᛲᛱᲀ;
            String string = str == null ? "" : str.toString();
            if (!TextUtils.equals(text, string)) {
                this.ᲈᛴᛸᲀ.setText(string);
                EditText editText3 = this.ᲈᛴᛸᲀ;
                editText3.setSelection(editText3.getText().length());
                ᛲᲁᛷᛶ();
            }
        }
        super.ᛶᛱᛸᛲ();
    }

    @Override // yyds.ᛳᲇᲇᛶ
    public final ᲇᲇᛶᲀ ᛶᛵ() {
        return this.dialogImpl;
    }

    public final void ᛷᲇᛲᛷ() {
        if (this.dialogImpl == null) {
            return;
        }
        ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᛵᲁᲈᲁ(this, (byte) 14));
    }

    @Override // yyds.ᛳᲇᲇᛶ
    public final ᛳᲇᲇᛶ ᛸᛲᲁᲀ(CharSequence charSequence, ᲀᲀᛳᛴ r2) {
        throw null;
    }

    public final void ᲇᛳᛸᛱ() {
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout;
        EditText editText = this.ᲈᛴᛸᲀ;
        if (editText != null) {
            ᲈᛴᛱᲇ(editText, false);
            this.ᲈᛴᛸᲀ.clearFocus();
            ᲇᲇᛶᲀ r2 = this.dialogImpl;
            if (r2 == null || (dialogXBaseRelativeLayout = r2.ᲈᛵᲇᛶ) == null) {
                return;
            }
            dialogXBaseRelativeLayout.requestFocus();
        }
    }
}

package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲈᲁᛷ extends ᛱᛷᲇᛸ {
    public ArrayList ᛱᲀᛲᲀ;
    public TextView ᛲᛲᛱᲀ;
    public long ᛲᛶᲀᲀ;
    public float ᛲᛸᛱᛷ;
    public ArrayList ᛲᲁᛷᛶ;
    public List ᛳᛵᲀᛶ;
    public String ᛳᛶᲇᛵ;
    public ArrayList ᛵᛵᛴ;
    public String ᛶᛱᲇᛶ;
    public ᛷᲁᛳᛳ ᛶᛵᛵᛷ;
    public CharSequence[] ᛷᛵᲈᛱ;
    public int ᛷᲇᛲᛷ;
    public LinearLayout ᛸᛲᛱᲀ;
    public String ᛸᛷᛶᛳ;
    public boolean ᛸᛸᛶᲈ;
    public LinearLayout ᛸᲀᲇᛲ;
    public ᛶᛱᛷᛲ ᛸᲁᲈᲀ;
    public HashMap ᲀᛷᛲᲈ;
    public ᛴᲈᲁᛷ ᲇᛳᛸᛱ;
    public EditText ᲇᛴᲈᲈ;
    public int[] ᲇᲀᛵᛴ;
    public ᲀᛸᲀᲇ ᲈᛴᛸᲀ;
    public boolean ᲈᛵᛷᛶ;
    public int ᲈᲇᛱᲀ;

    public static ᛴᲈᲁᛷ ᛲᲁᛷᛶ() {
        ᛴᲈᲁᛷ r0 = new ᛴᲈᲁᛷ();
        r0.ᲇᛳᛸᛱ = r0;
        r0.ᛷᲇᛲᛷ = -1;
        r0.ᲈᲇᛱᲀ = 1;
        r0.ᲀᛷᛲᲈ = new HashMap();
        r0.ᲈᛵᛷᛶ = false;
        r0.ᛶᛱᲇᛶ = "Search";
        r0.ᛸᛷᛶᛳ = "无匹配结果";
        r0.ᛳᛶᲇᛵ = "";
        r0.ᛲᛶᲀᲀ = 0L;
        return r0;
    }

    public static ᛴᲈᲁᛷ ᲀᛷᛲᲈ(Context context) {
        ᛴᲈᲁᛷ r0 = new ᛴᲈᲁᛷ();
        r0.ᲇᛳᛸᛱ = r0;
        r0.ᛷᲇᛲᛷ = -1;
        r0.ᲈᲇᛱᲀ = 1;
        r0.ᲀᛷᛲᲈ = new HashMap();
        r0.ᲈᛵᛷᛶ = false;
        r0.ᛶᛱᲇᛶ = "Search";
        r0.ᛸᛷᛶᛳ = "无匹配结果";
        r0.ᛳᛶᲇᛵ = "";
        r0.ᛲᛶᲀᲀ = 0L;
        r0.ᛶᛲᲁᲀ = context;
        return r0;
    }

    @Override // yyds.ᛱᛴᲀᲁ
    public final void ᛱᛸᛷᛸ() {
        ViewGroup viewGroup;
        ᲀᛸᲀᲇ r3;
        ᛳᛳᛸᛳ r0 = this.dialogImpl;
        if (r0 == null || (viewGroup = r0.ᛸᛳᛱᛷ) == null) {
            return;
        }
        byte b = 0;
        viewGroup.setVisibility(0);
        if (!super.ᛳᲁᲇ()) {
            this.dialogImpl.bkg.getClass();
        }
        this.ᲇᲈᛱᛵ.getClass();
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
            this.ᲈᛴᛸᲀ = r3;
        } else {
            r3 = new ᲀᛸᲀᲇ(context, 0);
            this.ᲈᛴᛸᲀ = r3;
        }
        r3.setTag("ScrollController");
        this.ᲈᛴᛸᲀ.setOverScrollMode(2);
        this.ᲈᛴᛸᲀ.setDivider(ᲁᛵᲀᛵ().getDrawable(i));
        this.ᲈᛴᛸᲀ.setDividerHeight(1);
        ᛳᛳᛸᛳ r1 = this.dialogImpl;
        ᲀᛸᲀᲇ r2 = this.ᲈᛴᛸᲀ;
        r1.ᛴᛱᛲᛵ = r2;
        r2.ᛴᛱᛲᛵ = new ᲇᛸᲇᲇ(this, (byte) 0);
        r2.setOnItemClickListener(new ᛶᛱᲁ(this, b));
        ᛷᲇᛲᛷ();
        ᛶᛷᛷᛶ();
    }

    public final void ᛱᲀᛲᲀ(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        this.ᛳᛵᲀᛶ = arrayList;
        arrayList.addAll(Arrays.asList(strArr));
        this.ᛶᛵᛵᛷ = null;
        ᛸᲀᲇᛲ();
    }

    public final void ᛲᛲᛱᲀ() {
        if (this.ᛲᛲᛱᲀ == null || this.ᲈᛴᛸᲀ == null) {
            return;
        }
        boolean z = this.ᲈᛵᛷᛶ && !TextUtils.isEmpty(this.ᛳᛶᲇᛵ) && ᲈᛴᛸᲀ().isEmpty();
        this.ᛲᛲᛱᲀ.setText(this.ᛸᛷᛶᛳ);
        this.ᛲᛲᛱᲀ.setTextColor(ᲁᛵᲀᛵ().getColor(ᛸᛲᛱᲀ()));
        ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(this.ᛲᛲᛱᲀ, null);
        this.ᛲᛲᛱᲀ.setVisibility(z ? 0 : 8);
        this.ᲈᛴᛸᲀ.setVisibility(z ? 8 : 0);
    }

    @Override // yyds.ᛱᛴᲀᲁ
    public final String ᛲᛲᛸᲈ() {
        return ᛴᲈᲁᛷ.class.getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    public final void ᛲᛸᛱᛷ() {
        this.ᲈᲇᛱᲀ = 2;
        this.ᛷᲇᛲᛷ = -1;
        this.ᛲᲁᛷᛶ = null;
        this.ᛶᛵᛵᛷ = null;
        ᛸᲀᲇᛲ();
    }

    @Override // yyds.ᛱᛷᲇᛸ
    public final void ᛳᛱᲈᛳ(String str, ᲀᲀᛳᛴ r2) {
        this.ᛶᲈᛸ = str;
        this.ᛵᛱᛲᛴ = r2;
        ᛸᲀᲇᛲ();
    }

    public final void ᛳᛵᲀᛶ(List list) {
        this.ᛳᛵᲀᛶ = list;
        this.ᛶᛵᛵᛷ = null;
        ᛸᲀᲇᛲ();
    }

    public final void ᛳᛶᲇᛵ(int i) {
        this.ᲈᲇᛱᲀ = 2;
        this.ᛷᲇᛲᛷ = i;
        this.ᛲᲁᛷᛶ = null;
        this.ᛶᛵᛵᛷ = null;
        ᛸᲀᲇᛲ();
    }

    @Override // yyds.ᛱᛷᲇᛸ
    public final ᛳᛳᛸᛳ ᛴᛸᲁᛷ() {
        return this.dialogImpl;
    }

    public final void ᛵᛵᛴ() {
        this.ᲈᲇᛱᲀ = 3;
        this.ᛷᲇᛲᛷ = -1;
        this.ᛲᲁᛷᛶ = new ArrayList();
        this.ᛶᛵᛵᛷ = null;
        ᛸᲀᲇᛲ();
    }

    @Override // yyds.ᛱᛷᲇᛸ
    public final boolean ᛶᛱᛸᛲ() {
        int i = this.ᛳᛱᲈᛳ;
        if (i != 0) {
            return i == 1;
        }
        return this.ᲁᛱᲇᛳ;
    }

    public final void ᛶᛱᲇᛶ(String str) {
        this.ᛵᛸᛵᛴ = str;
        ᛸᲀᲇᛲ();
    }

    public final void ᛶᛵᛵᛷ() {
        Drawable drawableMutate;
        EditText editText = this.ᲇᛴᲈᲈ;
        if (editText == null) {
            return;
        }
        Drawable drawableMutate2 = ᛶᛵᲈ.ᲁᛱᲇᛳ(editText.getContext(), 1711800632);
        if (drawableMutate2 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            drawableMutate2.setTintList(ColorStateList.valueOf(ᲁᛵᲀᛵ().getColor(ᛸᛲᛱᲀ())));
            drawableMutate2.setBounds(0, 0, ᲁᲈᲁᛶ(18.0f), ᲁᲈᲁᛶ(18.0f));
        }
        if (TextUtils.isEmpty(this.ᲇᛴᲈᲈ.getText())) {
            drawableMutate = null;
        } else {
            drawableMutate = ᛶᛵᲈ.ᲁᛱᲇᛳ(this.ᲇᛴᲈᲈ.getContext(), 1711800631);
            if (drawableMutate != null) {
                drawableMutate = drawableMutate.mutate();
                drawableMutate.setTintList(ColorStateList.valueOf(ᲁᛵᲀᛵ().getColor(ᛸᛲᛱᲀ())));
                drawableMutate.setBounds(0, 0, ᲁᲈᲁᛶ(18.0f), ᲁᲈᲁᛶ(18.0f));
            }
        }
        this.ᲇᛴᲈᲈ.setCompoundDrawables(drawableMutate2, null, drawableMutate, null);
    }

    @Override // yyds.ᛱᛷᲇᛸ
    public final void ᛶᛷᛷᛶ() {
        ᛴᲈᲁᛷ r0 = this.ᲇᛳᛸᛱ;
        if (this.dialogImpl == null) {
            return;
        }
        ᲇᛴᲈᲈ();
        if (this.ᲈᛴᛸᲀ != null) {
            boolean z = this.ᲈᛵᛷᛶ;
            LinearLayout linearLayout = this.ᛸᲀᲇᛲ;
            if (z) {
                if (linearLayout == null) {
                    ᛷᲇᛲᛷ();
                }
            } else if (linearLayout != null) {
                ᛷᲇᛲᛷ();
            }
            ᛷᲁᛳᛳ r1 = this.ᛶᛵᛵᛷ;
            if (r1 == null) {
                Context context = r0.ᛶᛲᲁᲀ;
                if (context == null) {
                    context = ᛵᛷᛶ();
                }
                List list = ᲈᛴᛸᲀ();
                ᛷᲁᛳᛳ r3 = new ᛷᲁᛳᛳ((byte) 0);
                r3.ᛲᛲᛸᲈ = list;
                Context context2 = ᛱᲇᲇᲈ.ᛶᛴᛵᲁ();
                if (context2 != null) {
                    context = context2;
                }
                r3.ᲁᲈᲁᛶ = context;
                r3.ᲀᛵᛵᲁ = r0;
                this.ᛶᛵᛵᛷ = r3;
            } else {
                r1.ᛲᛲᛸᲈ = ᲈᛴᛸᲀ();
            }
            ListAdapter adapter = this.ᲈᛴᛸᲀ.getAdapter();
            ᲀᛸᲀᲇ r2 = this.ᲈᛴᛸᲀ;
            if (adapter == null) {
                r2.setAdapter((ListAdapter) this.ᛶᛵᛵᛷ);
            } else {
                ListAdapter adapter2 = r2.getAdapter();
                ᛷᲁᛳᛳ r4 = this.ᛶᛵᛵᛷ;
                if (adapter2 != r4) {
                    this.ᲈᛴᛸᲀ.setAdapter((ListAdapter) r4);
                } else {
                    r4.notifyDataSetChanged();
                }
            }
        }
        EditText editText = this.ᲇᛴᲈᲈ;
        if (editText != null) {
            editText.setHint(this.ᛶᛱᲇᛶ);
            this.ᲇᛴᲈᲈ.setBackgroundResource(ᛲᲀᛳᛶ() ? 1711800719 : 1711800720);
            EditText editText2 = this.ᲇᛴᲈᲈ;
            Resources resources = ᲁᛵᲀᛵ();
            ᛲᲀᛳᛶ();
            this.ᲇᲈᛱᛵ.getClass();
            ᛲᲀᛳᛶ();
            editText2.setTextColor(resources.getColor(ᛲᲀᛳᛶ() ? 1711669303 : 1711669559));
            this.ᲇᛴᲈᲈ.setHintTextColor(ᲁᛵᲀᛵ().getColor(ᛸᛲᛱᲀ()));
            ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(this.ᲇᛴᲈᲈ, null);
            this.ᲇᛴᲈᲈ.setSingleLine(true);
            this.ᲇᛴᲈᲈ.setMaxLines(1);
            ᛶᛵᛵᛷ();
            ᛲᛲᛱᲀ();
            Editable text = this.ᲇᛴᲈᲈ.getText();
            String str = this.ᛳᛶᲇᛵ;
            String string = str == null ? "" : str.toString();
            if (!TextUtils.equals(text, string)) {
                this.ᛸᛸᛶᲈ = true;
                this.ᲇᛴᲈᲈ.setText(string);
                EditText editText3 = this.ᲇᛴᲈᲈ;
                editText3.setSelection(editText3.getText().length());
                this.ᛸᛸᛶᲈ = false;
                ᛶᛵᛵᛷ();
                ᛲᛲᛱᲀ();
            }
        }
        super.ᛶᛷᛷᛶ();
    }

    public final void ᛷᲇᛲᛷ() {
        ViewGroup viewGroup;
        ᛳᛳᛸᛳ r0 = this.dialogImpl;
        if (r0 == null || (viewGroup = r0.ᛸᛳᛱᛷ) == null || this.ᲈᛴᛸᲀ == null) {
            return;
        }
        viewGroup.removeAllViews();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        if (!this.ᲈᛵᛷᛶ) {
            if (this.ᲇᛴᲈᲈ != null) {
                ᛸᲁᲈᲀ();
            }
            this.ᲈᛴᛸᲀ.setVisibility(0);
            this.ᛸᛲᛱᲀ = null;
            this.ᛸᲀᲇᛲ = null;
            this.ᲇᛴᲈᲈ = null;
            this.ᛲᛲᛱᲀ = null;
            this.dialogImpl.ᛸᛳᛱᛷ.addView(this.ᲈᛴᛸᲀ, layoutParams);
            return;
        }
        Context context = this.ᲇᛳᛸᛱ.ᛶᛲᲁᲀ;
        if (context == null) {
            context = ᛵᛷᛶ();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.ᛸᛲᛱᲀ = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(ᲁᲈᲁᛶ(20.0f), ᲁᲈᲁᛶ(8.0f), ᲁᲈᲁᛶ(20.0f), ᲁᲈᲁᛶ(8.0f));
        linearLayout2.setFocusable(true);
        linearLayout2.setFocusableInTouchMode(true);
        EditText editText = new EditText(context);
        this.ᲇᛴᲈᲈ = editText;
        editText.setSingleLine(true);
        this.ᲇᛴᲈᲈ.setMaxLines(1);
        this.ᲇᛴᲈᲈ.setInputType(1);
        this.ᲇᛴᲈᲈ.setImeOptions(3);
        this.ᲇᛴᲈᲈ.setGravity(8388627);
        this.ᲇᛴᲈᲈ.setTextSize(16.0f);
        this.ᲇᛴᲈᲈ.setIncludeFontPadding(false);
        this.ᲇᛴᲈᲈ.setPadding(ᲁᲈᲁᛶ(12.0f), 0, ᲁᲈᲁᛶ(12.0f), 0);
        this.ᲇᛴᲈᲈ.setCompoundDrawablePadding(ᲁᲈᲁᛶ(8.0f));
        this.ᲇᛴᲈᲈ.setBackgroundResource(ᛲᲀᛳᛶ() ? 1711800719 : 1711800720);
        EditText editText2 = this.ᲇᛴᲈᲈ;
        Resources resources = ᲁᛵᲀᛵ();
        ᛲᲀᛳᛶ();
        this.ᲇᲈᛱᛵ.getClass();
        ᛲᲀᛳᛶ();
        editText2.setTextColor(resources.getColor(ᛲᲀᛳᛶ() ? 1711669303 : 1711669559));
        this.ᲇᛴᲈᲈ.setHintTextColor(ᲁᛵᲀᛵ().getColor(ᛸᛲᛱᲀ()));
        this.ᲇᛴᲈᲈ.setHint(this.ᛶᛱᲇᛶ);
        ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(this.ᲇᛴᲈᲈ, null);
        this.ᲇᛴᲈᲈ.setSingleLine(true);
        this.ᲇᛴᲈᲈ.setMaxLines(1);
        ᛶᛵᛵᛷ();
        this.ᲇᛴᲈᲈ.setOnEditorActionListener(new ᛱᛵᛴᛴ(this, (byte) 0));
        this.ᲇᛴᲈᲈ.setOnTouchListener(new ᛱᲈᛱᲁ(this, (byte) 0));
        if (!TextUtils.isEmpty(this.ᛳᛶᲇᛵ)) {
            this.ᲇᛴᲈᲈ.setText(this.ᛳᛶᲇᛵ);
            EditText editText3 = this.ᲇᛴᲈᲈ;
            editText3.setSelection(editText3.getText().length());
        }
        this.ᲇᛴᲈᲈ.addTextChangedListener(new ᲇᛷᛷᲈ(this, (byte) 0));
        linearLayout2.addView(this.ᲇᛴᲈᲈ, new LinearLayout.LayoutParams(-1, ᲁᲈᲁᛶ(42.0f)));
        linearLayout2.clearFocus();
        this.ᲇᛴᲈᲈ.clearFocus();
        this.ᛸᲀᲇᛲ = linearLayout2;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setMinHeight(ᲁᲈᲁᛶ(55.0f));
        textView.setPadding(ᲁᲈᲁᛶ(20.0f), ᲁᲈᲁᛶ(12.0f), ᲁᲈᲁᛶ(20.0f), ᲁᲈᲁᛶ(12.0f));
        textView.setTextSize(15.0f);
        textView.setTextColor(ᲁᛵᲀᛵ().getColor(ᛸᛲᛱᲀ()));
        textView.setText(this.ᛸᛷᛶᛳ);
        ᛱᛴᲀᲁ.ᲇᛱᲈᛵ(textView, null);
        textView.setVisibility(8);
        this.ᛲᛲᛱᲀ = textView;
        this.ᛸᛲᛱᲀ.addView(this.ᛸᲀᲇᛲ, new LinearLayout.LayoutParams(-1, -2));
        this.ᛸᛲᛱᲀ.addView(this.ᲈᛴᛸᲀ, new LinearLayout.LayoutParams(-1, -2));
        this.ᛸᛲᛱᲀ.addView(this.ᛲᛲᛱᲀ, new LinearLayout.LayoutParams(-1, -2));
        this.dialogImpl.ᛸᛳᛱᛷ.addView(this.ᛸᛲᛱᲀ, layoutParams);
    }

    public final int ᛸᛲᛱᲀ() {
        return ᛲᲀᛳᛶ() ? 1711669296 : 1711669552;
    }

    @Override // yyds.ᛱᛷᲇᛸ
    public final boolean ᛸᛲᲁᲀ() {
        EditText editText = this.ᲇᛴᲈᲈ;
        if (editText == null || !editText.hasFocus()) {
            return false;
        }
        ᛸᲁᲈᲀ();
        return true;
    }

    public final void ᛸᛷᛶᛳ(String str, ᛵᛷᛳᲁ r2) {
        this.ᛵᛸᛵᛴ = str;
        this.ᛶᛲᲈᲈ = r2;
        ᛸᲀᲇᛲ();
    }

    public final void ᛸᛸᛶᲈ(int[] iArr) {
        this.ᲈᲇᛱᲀ = 3;
        this.ᛷᲇᛲᛷ = -1;
        this.ᛲᲁᛷᛶ = new ArrayList();
        for (int i : iArr) {
            this.ᛲᲁᛷᛶ.add(Integer.valueOf(i));
        }
        this.ᛶᛵᛵᛷ = null;
        ᛸᲀᲇᛲ();
    }

    public final void ᛸᲀᲇᛲ() {
        if (this.dialogImpl == null) {
            return;
        }
        ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᛵᲁᲈᲁ(this, (byte) 4));
    }

    public final void ᛸᲁᲈᲀ() {
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout;
        EditText editText = this.ᲇᛴᲈᲈ;
        if (editText != null) {
            ᲈᛴᛱᲇ(editText, false);
            this.ᲇᛴᲈᲈ.clearFocus();
            ᛳᛳᛸᛳ r2 = this.dialogImpl;
            if (r2 == null || (dialogXBaseRelativeLayout = r2.ᲈᛵᲇᛶ) == null) {
                return;
            }
            dialogXBaseRelativeLayout.requestFocus();
        }
    }

    @Override // yyds.ᛱᛷᲇᛸ
    public final ᛱᛷᲇᛸ ᲀᛱᛶ(CharSequence charSequence) {
        throw null;
    }

    public final void ᲇᛴᲈᲈ() {
        this.ᛱᲀᛲᲀ = null;
        this.ᛵᛵᛴ = null;
        if (!this.ᲈᛵᛷᛶ || this.ᛳᛵᲀᛶ == null || TextUtils.isEmpty(this.ᛳᛶᲇᛵ)) {
            return;
        }
        String lowerCase = this.ᛳᛶᲇᛵ.toString().toLowerCase(Locale.getDefault());
        this.ᛱᲀᛲᲀ = new ArrayList();
        this.ᛵᛵᛴ = new ArrayList();
        for (int i = 0; i < this.ᛳᛵᲀᛶ.size(); i++) {
            CharSequence charSequence = (CharSequence) this.ᛳᛵᲀᛶ.get(i);
            if (charSequence == null ? false : charSequence.toString().toLowerCase(Locale.getDefault()).contains(lowerCase)) {
                this.ᛱᲀᛲᲀ.add(charSequence);
                this.ᛵᛵᛴ.add(Integer.valueOf(i));
            }
        }
    }

    public final List ᲈᛴᛸᲀ() {
        if (!this.ᲈᛵᛷᛶ || TextUtils.isEmpty(this.ᛳᛶᲇᛵ)) {
            List list = this.ᛳᛵᲀᛶ;
            return list == null ? new ArrayList() : list;
        }
        if (this.ᛱᲀᛲᲀ == null) {
            ᲇᛴᲈᲈ();
        }
        ArrayList arrayList = this.ᛱᲀᛲᲀ;
        return arrayList == null ? new ArrayList() : arrayList;
    }

    public final void ᲈᛵᛷᛶ(String str, ᛵᛷᛳᲁ r2) {
        this.ᛶᲈᛸ = str;
        this.ᛵᛱᛲᛴ = r2;
        ᛸᲀᲇᛲ();
    }
}

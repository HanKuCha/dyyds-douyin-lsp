package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import java.util.WeakHashMap;
import yyds.ᛳᛱᛶᲈ;
import yyds.ᛵᛸᛸᛵ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᛷᛲᛱ;
import yyds.ᲁᛴᛱᛵ;
import yyds.ᲇᲁᲀᛱ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ListMenuItemView extends LinearLayout implements ᲇᲁᲀᛱ, AbsListView.SelectionBoundsAdjuster {
    public ImageView ᛲᛲᛸᲈ;
    public final Drawable ᛲᛴᲁᛷ;
    public ᛷᛲᛱ ᛴᛱᛲᛵ;
    public final Context ᛵᛷᛶ;
    public LayoutInflater ᛵᲇᛴᲇ;
    public ImageView ᛶᛲᲁᲀ;
    public TextView ᛷᲈᛸᲀ;
    public TextView ᛸᛳᛱᛷ;
    public boolean ᛸᛳᛶᲁ;
    public boolean ᛸᛴᲈᛳ;
    public CheckBox ᲀᛵᛵᲁ;
    public LinearLayout ᲁᛱᲇᛳ;
    public final Drawable ᲁᛵᲀᛵ;
    public ImageView ᲁᲈᛳᛸ;
    public RadioButton ᲁᲈᲁᛶ;
    public final int ᲇᲈᛱᛵ;
    public final boolean ᲈᛶᛱᛳ;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ᲁᛴᛱᛵ r6 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(getContext(), attributeSet, ᛵᛸᛸᛵ.ᛸᛳᛶᲁ, 1711538668);
        this.ᛲᛴᲁᛷ = r6.ᛵᛷᛶ(5);
        TypedArray typedArray = (TypedArray) r6.ᛲᛲᛸᲈ;
        this.ᲇᲈᛱᛵ = typedArray.getResourceId(1, -1);
        this.ᛸᛳᛶᲁ = typedArray.getBoolean(7, false);
        this.ᛵᛷᛶ = context;
        this.ᲁᛵᲀᛵ = r6.ᛵᛷᛶ(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, 1711538444, 0);
        this.ᲈᛶᛱᛳ = typedArrayObtainStyledAttributes.hasValue(0);
        r6.ᲈᛴᛱᲇ();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        LayoutInflater layoutInflater = this.ᛵᲇᛴᲇ;
        if (layoutInflater != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.ᛵᲇᛴᲇ = layoutInflaterFrom;
        return layoutInflaterFrom;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.ᲁᲈᛳᛸ;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.ᛶᛲᲁᲀ;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.ᛶᛲᲁᲀ.getLayoutParams();
        rect.top = this.ᛶᛲᲁᲀ.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // yyds.ᲇᲁᲀᛱ
    public ᛷᛲᛱ getItemData() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        setBackground(this.ᛲᛴᲁᛷ);
        TextView textView = (TextView) findViewById(1711867124);
        this.ᛸᛳᛱᛷ = textView;
        int i = this.ᲇᲈᛱᛵ;
        if (i != -1) {
            textView.setTextAppearance(this.ᛵᛷᛶ, i);
        }
        this.ᛷᲈᛸᲀ = (TextView) findViewById(1711866978);
        ImageView imageView = (ImageView) findViewById(1711867049);
        this.ᲁᲈᛳᛸ = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.ᲁᛵᲀᛵ);
        }
        this.ᛶᛲᲁᲀ = (ImageView) findViewById(1711866459);
        this.ᲁᛱᲇᛳ = (LinearLayout) findViewById(1711866251);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.ᛲᛲᛸᲈ != null && this.ᛸᛳᛶᲁ) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.ᛲᛲᛸᲈ.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        CompoundButton compoundButton3;
        if (!z && this.ᲁᲈᲁᛶ == null && this.ᲀᛵᛵᲁ == null) {
            return;
        }
        if ((this.ᛴᛱᛲᛵ.ᲇᲀᛴᛸ & 4) != 0) {
            if (this.ᲁᲈᲁᛶ == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(1712062481, (ViewGroup) this, false);
                this.ᲁᲈᲁᛶ = radioButton;
                LinearLayout linearLayout = this.ᲁᛱᲇᛳ;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.ᲁᲈᲁᛶ;
            compoundButton2 = this.ᲀᛵᛵᲁ;
            compoundButton3 = compoundButton2;
        } else {
            if (this.ᲀᛵᛵᲁ == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(1712062478, (ViewGroup) this, false);
                this.ᲀᛵᛵᲁ = checkBox;
                LinearLayout linearLayout2 = this.ᲁᛱᲇᛳ;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.ᲀᛵᛵᲁ;
            compoundButton2 = this.ᲁᲈᲁᛶ;
            compoundButton3 = compoundButton;
        }
        if (!z) {
            if (compoundButton3 != null) {
                compoundButton3.setVisibility(8);
            }
            RadioButton radioButton2 = this.ᲁᲈᲁᛶ;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
                return;
            }
            return;
        }
        compoundButton.setChecked(this.ᛴᛱᛲᛵ.isChecked());
        if (compoundButton.getVisibility() != 0) {
            compoundButton.setVisibility(0);
        }
        if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
            return;
        }
        compoundButton2.setVisibility(8);
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.ᛴᛱᛲᛵ.ᲇᲀᛴᛸ & 4) != 0) {
            if (this.ᲁᲈᲁᛶ == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(1712062481, (ViewGroup) this, false);
                this.ᲁᲈᲁᛶ = radioButton;
                LinearLayout linearLayout = this.ᲁᛱᲇᛳ;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.ᲁᲈᲁᛶ;
        } else {
            if (this.ᲀᛵᛵᲁ == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(1712062478, (ViewGroup) this, false);
                this.ᲀᛵᛵᲁ = checkBox;
                LinearLayout linearLayout2 = this.ᲁᛱᲇᛳ;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.ᲀᛵᛵᲁ;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.ᛸᛴᲈᛳ = z;
        this.ᛸᛳᛶᲁ = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.ᛶᛲᲁᲀ;
        if (imageView != null) {
            imageView.setVisibility((this.ᲈᛶᛱᛳ || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        ᛳᛱᛶᲈ r0 = this.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ;
        boolean z = this.ᛸᛴᲈᛳ;
        if (z || this.ᛸᛳᛶᲁ) {
            ImageView imageView = this.ᛲᛲᛸᲈ;
            if (imageView == null && drawable == null && !this.ᛸᛳᛶᲁ) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(1712062479, (ViewGroup) this, false);
                this.ᛲᛲᛸᲈ = imageView2;
                LinearLayout linearLayout = this.ᲁᛱᲇᛳ;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.ᛸᛳᛶᲁ) {
                this.ᛲᛲᛸᲈ.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.ᛲᛲᛸᲈ;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.ᛲᛲᛸᲈ.getVisibility() != 0) {
                this.ᛲᛲᛸᲈ.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.ᛸᛳᛱᛷ;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.ᛸᛳᛱᛷ.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.ᛸᛳᛱᛷ.getVisibility() != 0) {
                this.ᛸᛳᛱᛷ.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    @Override // yyds.ᲇᲁᲀᛱ
    public final void ᛶᛴᛵᲁ(ᛷᛲᛱ r11) {
        boolean z;
        int i;
        String string;
        this.ᛴᛱᛲᛵ = r11;
        boolean zIsVisible = r11.isVisible();
        ᛳᛱᛶᲈ r1 = r11.ᲁᛵᲀᛵ;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(r11.ᲀᛵᛵᲁ);
        setCheckable(r11.isCheckable());
        if (r1.ᛲᛴᲁᛷ()) {
            if ((r1.ᲁᛱᲇᛳ() ? r11.ᛲᛴᲁᛷ : r11.ᛶᛲᲁᲀ) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        r1.ᲁᛱᲇᛳ();
        if (z) {
            ᛷᛲᛱ r0 = this.ᛴᛱᛲᛵ;
            ᛳᛱᛶᲈ r2 = r0.ᲁᛵᲀᛵ;
            if (r2.ᛲᛴᲁᛷ()) {
                i = (r2.ᲁᛱᲇᛳ() ? r0.ᛲᛴᲁᛷ : r0.ᛶᛲᲁᲀ) == 0 ? 8 : 0;
            }
        }
        if (i == 0) {
            TextView textView = this.ᛷᲈᛸᲀ;
            ᛷᛲᛱ r3 = this.ᛴᛱᛲᛵ;
            ᛳᛱᛶᲈ r5 = r3.ᲁᛵᲀᛵ;
            Context context = r5.ᛴᛱᛲᛵ;
            char c = r5.ᲁᛱᲇᛳ() ? r3.ᛲᛴᲁᛷ : r3.ᛶᛲᲁᲀ;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(1712193553));
                }
                int i2 = r5.ᲁᛱᲇᛳ() ? r3.ᲇᲈᛱᛵ : r3.ᲁᛱᲇᛳ;
                ᛷᛲᛱ.ᲇᛲᛲᛳ(i2, 65536, resources.getString(1712193549), sb);
                ᛷᛲᛱ.ᲇᛲᛲᛳ(i2, 4096, resources.getString(1712193545), sb);
                ᛷᛲᛱ.ᲇᛲᛲᛳ(i2, 2, resources.getString(1712193544), sb);
                ᛷᛲᛱ.ᲇᛲᛲᛳ(i2, 1, resources.getString(1712193550), sb);
                ᛷᛲᛱ.ᲇᛲᛲᛳ(i2, 4, resources.getString(1712193552), sb);
                ᛷᛲᛱ.ᲇᛲᛲᛳ(i2, 8, resources.getString(1712193548), sb);
                if (c == '\b') {
                    sb.append(resources.getString(1712193546));
                } else if (c == '\n') {
                    sb.append(resources.getString(1712193547));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(1712193551));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.ᛷᲈᛸᲀ.getVisibility() != i) {
            this.ᛷᲈᛸᲀ.setVisibility(i);
        }
        setIcon(r11.getIcon());
        setEnabled(r11.isEnabled());
        setSubMenuArrowVisible(r11.hasSubMenu());
        setContentDescription(r11.ᛸᛴᲈᛳ);
    }
}

package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import yyds.ᛳᛱᛶᲈ;
import yyds.ᛳᲀᛵᛷ;
import yyds.ᛴᛷᛲᛲ;
import yyds.ᛵᛸᛸᛵ;
import yyds.ᛷᛲᛱ;
import yyds.ᛸᛳᛶ;
import yyds.ᲇᛶᲀᛶ;
import yyds.ᲇᲁᲀᛱ;
import yyds.ᲇᲇᛴᛲ;
import yyds.ᲈᲀᛸᛲ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ActionMenuItemView extends ᛴᛷᛲᛲ implements ᲇᲁᲀᛱ, View.OnClickListener, ᲈᲀᛸᛲ {
    public ᛳᲀᛵᛷ ᛲᛴᲁᛷ;
    public ᛸᛳᛶ ᛵᛷᛶ;
    public int ᛵᲇᛴᲇ;
    public CharSequence ᛶᛲᲁᲀ;
    public boolean ᛸᛳᛶᲁ;
    public final int ᛸᛴᲈᛳ;
    public Drawable ᲁᛱᲇᛳ;
    public boolean ᲁᛵᲀᛵ;
    public ᛷᛲᛱ ᲁᲈᛳᛸ;
    public ᲇᛶᲀᛶ ᲇᲈᛱᛵ;
    public final int ᲈᛶᛱᛳ;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.ᛸᛳᛶᲁ = ᛸᛲᛵᲁ();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᲇᛲᛲᛳ, 0, 0);
        this.ᲈᛶᛱᛳ = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.ᛸᛴᲈᛳ = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.ᛵᲇᛴᲇ = -1;
        setSaveEnabled(false);
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // yyds.ᲇᲁᲀᛱ
    public ᛷᛲᛱ getItemData() {
        return this.ᲁᲈᛳᛸ;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ᛳᲀᛵᛷ r1 = this.ᛲᛴᲁᛷ;
        if (r1 != null) {
            r1.ᛶᛴᛵᲁ(this.ᲁᲈᛳᛸ);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.ᛸᛳᛶᲁ = ᛸᛲᛵᲁ();
        ᲇᛸᛵᛶ();
    }

    @Override // yyds.ᛴᛷᛲᛲ, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.ᛵᲇᛴᲇ) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.ᲈᛶᛱᛳ;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.ᲁᛱᲇᛳ == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.ᲁᛱᲇᛳ.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ᲇᛶᲀᛶ r0;
        if (this.ᲁᲈᛳᛸ.hasSubMenu() && (r0 = this.ᲇᲈᛱᛵ) != null && r0.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.ᲁᛵᲀᛵ != z) {
            this.ᲁᛵᲀᛵ = z;
            ᛷᛲᛱ r1 = this.ᲁᲈᛳᛸ;
            if (r1 != null) {
                ᛳᛱᛶᲈ r2 = r1.ᲁᛵᲀᛵ;
                r2.ᲇᲈᛱᛵ = true;
                r2.ᲇᲈᛱᛵ(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.ᲁᛱᲇᛳ = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.ᛸᛴᲈᛳ;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        ᲇᛸᛵᛶ();
    }

    public void setItemInvoker(ᛳᲀᛵᛷ r1) {
        this.ᛲᛴᲁᛷ = r1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.ᛵᲇᛴᲇ = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(ᛸᛳᛶ r1) {
        this.ᛵᛷᛶ = r1;
    }

    public void setTitle(CharSequence charSequence) {
        this.ᛶᛲᲁᲀ = charSequence;
        ᲇᛸᛵᛶ();
    }

    @Override // yyds.ᲇᲁᲀᛱ
    public final void ᛶᛴᛵᲁ(ᛷᛲᛱ r2) {
        this.ᲁᲈᛳᛸ = r2;
        setIcon(r2.getIcon());
        setTitle(r2.getTitleCondensed());
        setId(r2.ᛴᛱᛲᛵ);
        setVisibility(r2.isVisible() ? 0 : 8);
        setEnabled(r2.isEnabled());
        if (r2.hasSubMenu() && this.ᲇᲈᛱᛵ == null) {
            this.ᲇᲈᛱᛵ = new ᲇᛶᲀᛶ(this);
        }
    }

    public final boolean ᛸᛲᛵᲁ() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    @Override // yyds.ᲈᲀᛸᛲ
    public final boolean ᲇᛲᛲᛳ() {
        return !TextUtils.isEmpty(getText()) && this.ᲁᲈᛳᛸ.getIcon() == null;
    }

    public final void ᲇᛸᛵᛶ() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.ᛶᛲᲁᲀ);
        if (this.ᲁᛱᲇᛳ != null && ((this.ᲁᲈᛳᛸ.ᛱᛸᛷᛸ & 4) != 4 || (!this.ᛸᛳᛶᲁ && !this.ᲁᛵᲀᛵ))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.ᛶᛲᲁᲀ : null);
        CharSequence charSequence = this.ᲁᲈᛳᛸ.ᛸᛴᲈᛳ;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.ᲁᲈᛳᛸ.ᲀᛵᛵᲁ);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.ᲁᲈᛳᛸ.ᲈᛴᛱᲇ;
        if (TextUtils.isEmpty(charSequence2)) {
            ᲇᲇᛴᛲ.ᛶᛴᛵᲁ(this, z3 ? null : this.ᲁᲈᛳᛸ.ᲀᛵᛵᲁ);
        } else {
            ᲇᲇᛴᛲ.ᛶᛴᛵᲁ(this, charSequence2);
        }
    }

    @Override // yyds.ᲈᲀᛸᛲ
    public final boolean ᲈᛵᲇᛶ() {
        return !TextUtils.isEmpty(getText());
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import yyds.ᛱᛲᲈᛴ;
import yyds.ᛱᛳᲀᛳ;
import yyds.ᛱᛴᛸᛷ;
import yyds.ᛱᛶᛳᛸ;
import yyds.ᛲᛲᛷᛸ;
import yyds.ᛲᛴᛷᛷ;
import yyds.ᛲᲀᛸᲇ;
import yyds.ᛳᛱᛶᲈ;
import yyds.ᛴᛵᲇᛶ;
import yyds.ᛴᛷᛲᛲ;
import yyds.ᛵᛸᛸᛵ;
import yyds.ᛵᲁᲈᲁ;
import yyds.ᛶᛵᲈ;
import yyds.ᛶᛶᛷᲀ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᛷᛲᛱ;
import yyds.ᛷᛲᛴᛵ;
import yyds.ᛷᛴᲀᲈ;
import yyds.ᛷᛷᲁ;
import yyds.ᛷᲁᲇᛵ;
import yyds.ᛷᲇᛲ;
import yyds.ᛸᛴᛱᛷ;
import yyds.ᛸᛴᲀᲈ;
import yyds.ᛸᲁᲀᛲ;
import yyds.ᛸᲈᲁᛸ;
import yyds.ᲀᛱᛷᛵ;
import yyds.ᲁᛴᛱᛵ;
import yyds.ᲁᲀᛵᲀ;
import yyds.ᲇᲀᛷᛳ;
import yyds.ᲇᲇᛴᛲ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class Toolbar extends ViewGroup {
    public CharSequence ᛱᛸᛷᛸ;
    public ᛴᛷᛲᛲ ᛲᛲᛸᲈ;
    public Context ᛲᛴᲁᛷ;
    public int ᛲᲀᛳᛶ;
    public final ᛵᲁᲈᲁ ᛳᛱᲈᛳ;
    public ᛲᛲᛷᛸ ᛳᲁᲇ;
    public int ᛳᲈᲁᛲ;
    public ActionMenuView ᛴᛱᛲᛵ;
    public ᛱᛳᲀᛳ ᛴᛸᲁᛷ;
    public final int[] ᛵᛱᛲᛴ;
    public int ᛵᛷᛶ;
    public boolean ᛵᛸᛵᛴ;
    public int ᛵᲇᛴᲇ;
    public int ᛶᛱᛳᛸ;
    public boolean ᛶᛱᛸᛲ;
    public ᲀᛱᛷᛵ ᛶᛲᲁᲀ;
    public final ᛷᛲᛴᛵ ᛶᛲᲈᲈ;
    public ᛸᲁᲀᛲ ᛶᛵ;
    public OnBackInvokedDispatcher ᛶᛷᛷᛶ;
    public boolean ᛶᲈᛸ;
    public final ArrayList ᛷᲀᛴᛱ;
    public final Drawable ᛷᲈᛸᲀ;
    public OnBackInvokedCallback ᛸᛲᲁᲀ;
    public ᲀᛱᛷᛵ ᛸᛳᛱᛷ;
    public int ᛸᛳᛶᲁ;
    public int ᛸᛴᲈᛳ;
    public boolean ᲀᛱᛶ;
    public ᛲᲀᛸᲇ ᲀᛵᛵᲁ;
    public ColorStateList ᲀᲈᛳᲁ;
    public final ArrayList ᲁᛱᲀᲈ;
    public View ᲁᛱᲇᛳ;
    public final ᲁᲀᛵᲀ ᲁᛳᛵᲀ;
    public final int ᲁᛵᛵᛶ;
    public final int ᲁᛵᲀᛵ;
    public final CharSequence ᲁᲈᛳᛸ;
    public ᛴᛷᛲᛲ ᲁᲈᲁᛶ;
    public ArrayList ᲇᛱᲈᛵ;
    public ColorStateList ᲇᛵᲀᛷ;
    public CharSequence ᲇᲀᛴᛸ;
    public int ᲇᲈᛱᛵ;
    public ᛲᛴᛷᛷ ᲇᲈᛷᲈ;
    public int ᲈᛴᛱᲇ;
    public final int ᲈᛶᛱᛳ;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 1711538967);
        this.ᲁᛵᛵᛶ = 8388627;
        this.ᲁᛱᲀᲈ = new ArrayList();
        this.ᛷᲀᛴᛱ = new ArrayList();
        this.ᛵᛱᛲᛴ = new int[2];
        this.ᛶᛲᲈᲈ = new ᛷᛲᛴᛵ(new ᛸᛴᛱᛷ(this, (byte) 1));
        this.ᲇᛱᲈᛵ = new ArrayList();
        this.ᲁᛳᛵᲀ = new ᲁᲀᛵᲀ(this, false);
        this.ᛳᛱᲈᛳ = new ᛵᲁᲈᲁ(this, (byte) 19);
        Context context2 = getContext();
        int[] iArr = ᛵᛸᛸᛵ.ᛶᛱᛳᛸ;
        ᲁᛴᛱᛵ r11 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(context2, attributeSet, iArr, 1711538967);
        TypedArray typedArray = (TypedArray) r11.ᛲᛲᛸᲈ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛷᛷᲁ.ᲈᛵᲇᛶ(this, context, iArr, attributeSet, typedArray, 1711538967, 0);
        TypedArray typedArray2 = (TypedArray) r11.ᛲᛲᛸᲈ;
        this.ᛵᛷᛶ = typedArray2.getResourceId(28, 0);
        this.ᛸᛳᛶᲁ = typedArray2.getResourceId(19, 0);
        this.ᲁᛵᛵᛶ = typedArray2.getInteger(0, 8388627);
        this.ᲁᛵᲀᛵ = typedArray2.getInteger(2, 48);
        int dimensionPixelOffset = typedArray2.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray2.hasValue(27) ? typedArray2.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.ᛶᛱᛳᛸ = dimensionPixelOffset;
        this.ᲈᛴᛱᲇ = dimensionPixelOffset;
        this.ᛸᛴᲈᛳ = dimensionPixelOffset;
        this.ᛵᲇᛴᲇ = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray2.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.ᛵᲇᛴᲇ = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray2.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.ᛸᛴᲈᛳ = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray2.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.ᲈᛴᛱᲇ = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray2.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.ᛶᛱᛳᛸ = dimensionPixelOffset5;
        }
        this.ᲈᛶᛱᛳ = typedArray2.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray2.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray2.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray2.getDimensionPixelSize(8, 0);
        ᛸᛲᛵᲁ();
        ᛲᛴᛷᛷ r4 = this.ᲇᲈᛷᲈ;
        r4.ᲁᲈᲁᛶ = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            r4.ᲇᛸᛵᛶ = dimensionPixelSize;
            r4.ᛶᛴᛵᲁ = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            r4.ᛴᛱᛲᛵ = dimensionPixelSize2;
            r4.ᲈᛵᲇᛶ = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            r4.ᛶᛴᛵᲁ(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.ᛳᲈᲁᛲ = typedArray2.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.ᛲᲀᛳᛶ = typedArray2.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.ᛷᲈᛸᲀ = r11.ᛵᛷᛶ(4);
        this.ᲁᲈᛳᛸ = typedArray2.getText(3);
        CharSequence text = typedArray2.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray2.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.ᛲᛴᲁᛷ = getContext();
        setPopupTheme(typedArray2.getResourceId(17, 0));
        Drawable drawable = r11.ᛵᛷᛶ(16);
        if (drawable != null) {
            setNavigationIcon(drawable);
        }
        CharSequence text3 = typedArray2.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawable2 = r11.ᛵᛷᛶ(11);
        if (drawable2 != null) {
            setLogo(drawable2);
        }
        CharSequence text4 = typedArray2.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray2.hasValue(29)) {
            setTitleTextColor(r11.ᲇᲈᛱᛵ(29));
        }
        if (typedArray2.hasValue(20)) {
            setSubtitleTextColor(r11.ᲇᲈᛱᛵ(20));
        }
        if (typedArray2.hasValue(14)) {
            getMenuInflater().inflate(typedArray2.getResourceId(14, 0), getMenu());
        }
        r11.ᲈᛴᛱᲇ();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new ᛸᲈᲁᛸ(getContext());
    }

    public static int ᛷᲈᛸᲀ(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static ᛱᛲᲈᛴ ᛸᛳᛱᛷ(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof ᛱᛲᲈᛴ;
        if (z) {
            ᛱᛲᲈᛴ r2 = (ᛱᛲᲈᛴ) layoutParams;
            ᛱᛲᲈᛴ r0 = new ᛱᛲᲈᛴ(r2);
            r0.ᲈᛵᲇᛶ = (byte) 0;
            r0.ᲈᛵᲇᛶ = r2.ᲈᛵᲇᛶ;
            return r0;
        }
        if (z) {
            ᛱᛲᲈᛴ r1 = new ᛱᛲᲈᛴ((ᛱᛲᲈᛴ) layoutParams);
            r1.ᲈᛵᲇᛶ = (byte) 0;
            return r1;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ᛱᛲᲈᛴ r3 = new ᛱᛲᲈᛴ(layoutParams);
            r3.ᲈᛵᲇᛶ = (byte) 0;
            return r3;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        ᛱᛲᲈᛴ r4 = new ᛱᛲᲈᛴ(marginLayoutParams);
        r4.ᲈᛵᲇᛶ = (byte) 0;
        ((ViewGroup.MarginLayoutParams) r4).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) r4).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) r4).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) r4).bottomMargin = marginLayoutParams.bottomMargin;
        return r4;
    }

    public static int ᲁᲈᛳᛸ(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public static ᛱᛲᲈᛴ ᲁᲈᲁᛶ() {
        ᛱᛲᲈᛴ r0 = new ᛱᛲᲈᛴ(-2, -2);
        r0.ᲈᛵᲇᛶ = (byte) 0;
        r0.ᛶᛴᛵᲁ = 8388627;
        return r0;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof ᛱᛲᲈᛴ);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return ᲁᲈᲁᛶ();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ᛱᛲᲈᛴ r0 = new ᛱᛲᲈᛴ(context, attributeSet);
        r0.ᛶᛴᛵᲁ = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ᛵᛸᛸᛵ.ᲈᛵᲇᛶ);
        r0.ᛶᛴᛵᲁ = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        r0.ᲈᛵᲇᛶ = (byte) 0;
        return r0;
    }

    public CharSequence getCollapseContentDescription() {
        ᲀᛱᛷᛵ r0 = this.ᛶᛲᲁᲀ;
        if (r0 != null) {
            return r0.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ᲀᛱᛷᛵ r0 = this.ᛶᛲᲁᲀ;
        if (r0 != null) {
            return r0.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        ᛲᛴᛷᛷ r1 = this.ᲇᲈᛷᲈ;
        if (r1 != null) {
            return r1.ᛲᛲᛸᲈ ? r1.ᛶᛴᛵᲁ : r1.ᲈᛵᲇᛶ;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.ᛲᲀᛳᛶ;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        ᛲᛴᛷᛷ r0 = this.ᲇᲈᛷᲈ;
        if (r0 != null) {
            return r0.ᛶᛴᛵᲁ;
        }
        return 0;
    }

    public int getContentInsetRight() {
        ᛲᛴᛷᛷ r0 = this.ᲇᲈᛷᲈ;
        if (r0 != null) {
            return r0.ᲈᛵᲇᛶ;
        }
        return 0;
    }

    public int getContentInsetStart() {
        ᛲᛴᛷᛷ r1 = this.ᲇᲈᛷᲈ;
        if (r1 != null) {
            return r1.ᛲᛲᛸᲈ ? r1.ᲈᛵᲇᛶ : r1.ᛶᛴᛵᲁ;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.ᛳᲈᲁᛲ;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        ᛳᛱᛶᲈ r0;
        ActionMenuView actionMenuView = this.ᛴᛱᛲᛵ;
        return (actionMenuView == null || (r0 = actionMenuView.ᛵᲇᛴᲇ) == null || !r0.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.ᛲᲀᛳᛶ, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.ᛳᲈᲁᛲ, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ᛲᲀᛸᲇ r0 = this.ᲀᛵᛵᲁ;
        if (r0 != null) {
            return r0.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ᛲᲀᛸᲇ r0 = this.ᲀᛵᛵᲁ;
        if (r0 != null) {
            return r0.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        ᲇᛸᛵᛶ();
        return this.ᛴᛱᛲᛵ.getMenu();
    }

    public View getNavButtonView() {
        return this.ᛸᛳᛱᛷ;
    }

    public CharSequence getNavigationContentDescription() {
        ᲀᛱᛷᛵ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            return r0.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ᲀᛱᛷᛵ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            return r0.getDrawable();
        }
        return null;
    }

    public ᛱᛳᲀᛳ getOuterActionMenuPresenter() {
        return this.ᛴᛸᲁᛷ;
    }

    public Drawable getOverflowIcon() {
        ᲇᛸᛵᛶ();
        return this.ᛴᛱᛲᛵ.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.ᛲᛴᲁᛷ;
    }

    public int getPopupTheme() {
        return this.ᲇᲈᛱᛵ;
    }

    public CharSequence getSubtitle() {
        return this.ᛱᛸᛷᛸ;
    }

    public final TextView getSubtitleTextView() {
        return this.ᲁᲈᲁᛶ;
    }

    public CharSequence getTitle() {
        return this.ᲇᲀᛴᛸ;
    }

    public int getTitleMarginBottom() {
        return this.ᛶᛱᛳᛸ;
    }

    public int getTitleMarginEnd() {
        return this.ᛸᛴᲈᛳ;
    }

    public int getTitleMarginStart() {
        return this.ᛵᲇᛴᲇ;
    }

    public int getTitleMarginTop() {
        return this.ᲈᛴᛱᲇ;
    }

    public final TextView getTitleTextView() {
        return this.ᛲᛲᛸᲈ;
    }

    public ᛴᛵᲇᛶ getWrapper() {
        Drawable drawable;
        ᛸᲁᲀᛲ r0 = this.ᛶᛵ;
        if (r0 == null) {
            r0 = new ᛸᲁᲀᛲ();
            r0.ᲁᛱᲇᛳ = 0;
            r0.ᛶᛴᛵᲁ = this;
            r0.ᲁᲈᲁᛶ = getTitle();
            r0.ᛸᛳᛱᛷ = getSubtitle();
            r0.ᛲᛲᛸᲈ = r0.ᲁᲈᲁᛶ != null;
            r0.ᛴᛱᛲᛵ = getNavigationIcon();
            ᲁᛴᛱᛵ r2 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(getContext(), null, ᛵᛸᛸᛵ.ᛶᛴᛵᲁ, 1711538183);
            TypedArray typedArray = (TypedArray) r2.ᛲᛲᛸᲈ;
            r0.ᛲᛴᲁᛷ = r2.ᛵᛷᛶ(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                r0.ᛲᛲᛸᲈ = true;
                r0.ᲁᲈᲁᛶ = text;
                if ((r0.ᲈᛵᲇᛶ & 8) != 0) {
                    setTitle(text);
                    if (r0.ᛲᛲᛸᲈ) {
                        ᛶᛷᛶᛵ.ᲇᛸᛵᛶ(getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                r0.ᛸᛳᛱᛷ = text2;
                if ((r0.ᲈᛵᲇᛶ & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawable2 = r2.ᛵᛷᛶ(20);
            if (drawable2 != null) {
                r0.ᲇᛸᛵᛶ = drawable2;
                r0.ᲇᛲᛲᛳ();
            }
            Drawable drawable3 = r2.ᛵᛷᛶ(17);
            if (drawable3 != null) {
                r0.ᛸᛲᛵᲁ = drawable3;
                r0.ᲇᛲᛲᛳ();
            }
            if (r0.ᛴᛱᛲᛵ == null && (drawable = r0.ᛲᛴᲁᛷ) != null) {
                r0.ᛴᛱᛲᛵ = drawable;
                if ((r0.ᲈᛵᲇᛶ & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            r0.ᛶᛴᛵᲁ(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = r0.ᲇᛲᛲᛳ;
                if (view != null && (r0.ᲈᛵᲇᛶ & 16) != 0) {
                    removeView(view);
                }
                r0.ᲇᛲᛲᛳ = viewInflate;
                if (viewInflate != null && (r0.ᲈᛵᲇᛶ & 16) != 0) {
                    addView(viewInflate);
                }
                r0.ᛶᛴᛵᲁ(r0.ᲈᛵᲇᛶ | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                ᛸᛲᛵᲁ();
                this.ᲇᲈᛷᲈ.ᛶᛴᛵᲁ(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.ᛵᛷᛶ = resourceId2;
                ᛴᛷᛲᛲ r7 = this.ᛲᛲᛸᲈ;
                if (r7 != null) {
                    r7.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.ᛸᛳᛶᲁ = resourceId3;
                ᛴᛷᛲᛲ r8 = this.ᲁᲈᲁᛶ;
                if (r8 != null) {
                    r8.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            r2.ᲈᛴᛱᲇ();
            if (1712193537 != r0.ᲁᛱᲇᛳ) {
                r0.ᲁᛱᲇᛳ = 1712193537;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i = r0.ᲁᛱᲇᛳ;
                    r0.ᲀᛵᛵᲁ = i != 0 ? getContext().getString(i) : null;
                    r0.ᲈᛵᲇᛶ();
                }
            }
            r0.ᲀᛵᛵᲁ = getNavigationContentDescription();
            setNavigationOnClickListener(new ᛱᛴᛸᛷ(r0));
            this.ᛶᛵ = r0;
        }
        return r0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ᲈᛶᛱᛳ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.ᛳᛱᲈᛳ);
        ᲈᛶᛱᛳ();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.ᛵᛸᛵᛴ = false;
        }
        if (!this.ᛵᛸᛵᛴ) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.ᛵᛸᛵᛴ = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.ᛵᛸᛵᛴ = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0249  */
    /* JADX WARN: Code duplicated, block: B:101:0x026b  */
    /* JADX WARN: Code duplicated, block: B:103:0x026e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0280 A[LOOP:0: B:105:0x027e->B:106:0x0280, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0298 A[LOOP:1: B:108:0x0296->B:109:0x0298, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02b8 A[LOOP:2: B:111:0x02b6->B:112:0x02b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x02fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:117:0x0303  */
    /* JADX WARN: Code duplicated, block: B:120:0x030a A[LOOP:3: B:119:0x0308->B:120:0x030a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:49:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:51:0x011b  */
    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0122  */
    /* JADX WARN: Code duplicated, block: B:66:0x0155  */
    /* JADX WARN: Code duplicated, block: B:68:0x0159  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0178  */
    /* JADX WARN: Code duplicated, block: B:75:0x0184  */
    /* JADX WARN: Code duplicated, block: B:76:0x018e  */
    /* JADX WARN: Code duplicated, block: B:78:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x019d  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01da  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0201  */
    /* JADX WARN: Code duplicated, block: B:91:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x020b  */
    /* JADX WARN: Code duplicated, block: B:94:0x020f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0223  */
    /* JADX WARN: Code duplicated, block: B:98:0x0246  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int iMax;
        int iMin;
        boolean z2;
        boolean z3;
        int measuredHeight;
        ᛴᛷᛲᛲ r2;
        ArrayList arrayList;
        int size;
        int i7;
        int i8;
        int size2;
        int i9;
        int i10;
        int size3;
        int i11;
        int i12;
        int measuredWidth;
        int i13;
        int i14;
        int i15;
        int size4;
        ᛴᛷᛲᛲ r15;
        ᛱᛲᲈᛴ r3;
        ᛱᛲᲈᛴ r16;
        int i16;
        boolean z4;
        int i17;
        int i18;
        int paddingTop;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int iMax2;
        int i25;
        int i26;
        int i27;
        int i28;
        ᛲᲀᛸᲇ r13;
        View view;
        ActionMenuView actionMenuView;
        ᲀᛱᛷᛵ r17;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        boolean z5 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i29 = width - paddingRight;
        int[] iArr = this.ᛵᛱᛲᛴ;
        iArr[1] = 0;
        iArr[0] = 0;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (ᲁᛵᲀᛵ(this.ᛸᛳᛱᛷ)) {
            ᲀᛱᛷᛵ r14 = this.ᛸᛳᛱᛷ;
            if (z5) {
                i6 = ᲇᲈᛱᛵ(r14, i29, iMin2, iArr);
                i5 = paddingLeft;
            } else {
                i5 = ᛲᛴᲁᛷ(r14, paddingLeft, iMin2, iArr);
            }
            if (ᲁᛵᲀᛵ(this.ᛶᛲᲁᲀ)) {
                r17 = this.ᛶᛲᲁᲀ;
                if (z5) {
                    i6 = ᲇᲈᛱᛵ(r17, i6, iMin2, iArr);
                } else {
                    i5 = ᛲᛴᲁᛷ(r17, i5, iMin2, iArr);
                }
            }
            if (ᲁᛵᲀᛵ(this.ᛴᛱᛲᛵ)) {
                actionMenuView = this.ᛴᛱᛲᛵ;
                if (z5) {
                    i5 = ᛲᛴᲁᛷ(actionMenuView, i5, iMin2, iArr);
                } else {
                    i6 = ᲇᲈᛱᛵ(actionMenuView, i6, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - i5);
            iArr[1] = Math.max(0, currentContentInsetRight - (i29 - i6));
            iMax = Math.max(i5, currentContentInsetLeft);
            iMin = Math.min(i6, i29 - currentContentInsetRight);
            if (ᲁᛵᲀᛵ(this.ᲁᛱᲇᛳ)) {
                view = this.ᲁᛱᲇᛳ;
                if (z5) {
                    iMin = ᲇᲈᛱᛵ(view, iMin, iMin2, iArr);
                } else {
                    iMax = ᛲᛴᲁᛷ(view, iMax, iMin2, iArr);
                }
            }
            if (ᲁᛵᲀᛵ(this.ᲀᛵᛵᲁ)) {
                r13 = this.ᲀᛵᛵᲁ;
                if (z5) {
                    iMin = ᲇᲈᛱᛵ(r13, iMin, iMin2, iArr);
                } else {
                    iMax = ᛲᛴᲁᛷ(r13, iMax, iMin2, iArr);
                }
            }
            z2 = ᲁᛵᲀᛵ(this.ᛲᛲᛸᲈ);
            z3 = ᲁᛵᲀᛵ(this.ᲁᲈᲁᛶ);
            if (z2) {
                ᛱᛲᲈᛴ r18 = (ᛱᛲᲈᛴ) this.ᛲᛲᛸᲈ.getLayoutParams();
                measuredHeight = this.ᛲᛲᛸᲈ.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r18).topMargin + ((ViewGroup.MarginLayoutParams) r18).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (z3) {
                ᛱᛲᲈᛴ r4 = (ᛱᛲᲈᛴ) this.ᲁᲈᲁᛶ.getLayoutParams();
                measuredHeight = this.ᲁᲈᲁᛶ.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r4).topMargin + ((ViewGroup.MarginLayoutParams) r4).bottomMargin + measuredHeight;
            }
            if (!z2) {
                if (z3) {
                    r2 = this.ᲁᲈᲁᛶ;
                }
                arrayList = this.ᲁᛱᲀᲈ;
                ᛶᛴᛵᲁ(3, arrayList);
                size = arrayList.size();
                i7 = iMax;
                for (i8 = 0; i8 < size; i8++) {
                    i7 = ᛲᛴᲁᛷ((View) arrayList.get(i8), i7, iMin2, iArr);
                }
                ᛶᛴᛵᲁ(5, arrayList);
                size2 = arrayList.size();
                for (i9 = 0; i9 < size2; i9++) {
                    iMin = ᲇᲈᛱᛵ((View) arrayList.get(i9), iMin, iMin2, iArr);
                }
                ᛶᛴᛵᲁ(1, arrayList);
                int i30 = iArr[0];
                i10 = iArr[1];
                size3 = arrayList.size();
                i11 = i30;
                i12 = 0;
                measuredWidth = 0;
                while (i12 < size3) {
                    View view2 = (View) arrayList.get(i12);
                    ᛱᛲᲈᛴ r19 = (ᛱᛲᲈᛴ) view2.getLayoutParams();
                    int i31 = i10;
                    int i32 = ((ViewGroup.MarginLayoutParams) r19).leftMargin - i11;
                    int i33 = ((ViewGroup.MarginLayoutParams) r19).rightMargin - i31;
                    int iMax3 = Math.max(0, i32);
                    int iMax4 = Math.max(0, i33);
                    int iMax5 = Math.max(0, -i32);
                    int iMax6 = Math.max(0, -i33);
                    measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                    i12++;
                    i11 = iMax5;
                    i10 = iMax6;
                }
                i14 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
                i15 = measuredWidth + i14;
                if (i14 >= i7) {
                    if (i15 > iMin) {
                        i7 = i14 - (i15 - iMin);
                    } else {
                        i7 = i14;
                    }
                }
                size4 = arrayList.size();
                for (i13 = 0; i13 < size4; i13++) {
                    i7 = ᛲᛴᲁᛷ((View) arrayList.get(i13), i7, iMin2, iArr);
                }
                arrayList.clear();
            }
            r2 = this.ᛲᛲᛸᲈ;
            if (z3) {
                r15 = this.ᲁᲈᲁᛶ;
            } else {
                r15 = this.ᛲᛲᛸᲈ;
            }
            r3 = (ᛱᛲᲈᛴ) r2.getLayoutParams();
            r16 = (ᛱᛲᲈᛴ) r15.getLayoutParams();
            i16 = measuredHeight;
            z4 = (!z2 && this.ᛲᛲᛸᲈ.getMeasuredWidth() > 0) || (z3 && this.ᲁᲈᲁᛶ.getMeasuredWidth() > 0);
            i17 = this.ᲁᛵᛵᛶ & 112;
            i18 = iMax;
            if (i17 != 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) r3).topMargin + this.ᲈᛴᛱᲇ;
            } else if (i17 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i16) / 2;
                i25 = ((ViewGroup.MarginLayoutParams) r3).topMargin + this.ᲈᛴᛱᲇ;
                if (iMax2 < i25) {
                    iMax2 = i25;
                } else {
                    i26 = (((height - paddingBottom) - i16) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) r3).bottomMargin;
                    i28 = this.ᛶᛱᛳᛸ;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) r16).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) r16).bottomMargin) - this.ᛶᛱᛳᛸ) - i16;
            }
            if (z5) {
                if (z4) {
                    i22 = this.ᛵᲇᛴᲇ;
                } else {
                    i22 = 0;
                }
                int i34 = i22 - iArr[1];
                iMin -= Math.max(0, i34);
                iArr[1] = Math.max(0, -i34);
                if (z2) {
                    ᛱᛲᲈᛴ r1 = (ᛱᛲᲈᛴ) this.ᛲᛲᛸᲈ.getLayoutParams();
                    int measuredWidth2 = iMin - this.ᛲᛲᛸᲈ.getMeasuredWidth();
                    int measuredHeight2 = this.ᛲᛲᛸᲈ.getMeasuredHeight() + paddingTop;
                    this.ᛲᛲᛸᲈ.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                    i23 = measuredWidth2 - this.ᛸᛴᲈᛳ;
                    paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) r1).bottomMargin;
                } else {
                    i23 = iMin;
                }
                if (z3) {
                    int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((ᛱᛲᲈᛴ) this.ᲁᲈᲁᛶ.getLayoutParams())).topMargin;
                    this.ᲁᲈᲁᛶ.layout(iMin - this.ᲁᲈᲁᛶ.getMeasuredWidth(), i35, iMin, this.ᲁᲈᲁᛶ.getMeasuredHeight() + i35);
                    i24 = iMin - this.ᛸᛴᲈᛳ;
                } else {
                    i24 = iMin;
                }
                if (z4) {
                    iMin = Math.min(i23, i24);
                }
                iMax = i18;
            } else {
                if (z4) {
                    i19 = this.ᛵᲇᛴᲇ;
                } else {
                    i19 = 0;
                }
                int i36 = i19 - iArr[0];
                iMax = Math.max(0, i36) + i18;
                iArr[0] = Math.max(0, -i36);
                if (z2) {
                    ᛱᛲᲈᛴ r5 = (ᛱᛲᲈᛴ) this.ᛲᛲᛸᲈ.getLayoutParams();
                    int measuredWidth3 = this.ᛲᛲᛸᲈ.getMeasuredWidth() + iMax;
                    int measuredHeight3 = this.ᛲᛲᛸᲈ.getMeasuredHeight() + paddingTop;
                    this.ᛲᛲᛸᲈ.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                    i20 = measuredWidth3 + this.ᛸᛴᲈᛳ;
                    paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) r5).bottomMargin;
                } else {
                    i20 = iMax;
                }
                if (z3) {
                    int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((ᛱᛲᲈᛴ) this.ᲁᲈᲁᛶ.getLayoutParams())).topMargin;
                    int measuredWidth4 = this.ᲁᲈᲁᛶ.getMeasuredWidth() + iMax;
                    this.ᲁᲈᲁᛶ.layout(iMax, i37, measuredWidth4, this.ᲁᲈᲁᛶ.getMeasuredHeight() + i37);
                    i21 = measuredWidth4 + this.ᛸᛴᲈᛳ;
                } else {
                    i21 = iMax;
                }
                if (z4) {
                    iMax = Math.max(i20, i21);
                }
            }
            arrayList = this.ᲁᛱᲀᲈ;
            ᛶᛴᛵᲁ(3, arrayList);
            size = arrayList.size();
            i7 = iMax;
            while (i8 < size) {
                i7 = ᛲᛴᲁᛷ((View) arrayList.get(i8), i7, iMin2, iArr);
            }
            ᛶᛴᛵᲁ(5, arrayList);
            size2 = arrayList.size();
            while (i9 < size2) {
                iMin = ᲇᲈᛱᛵ((View) arrayList.get(i9), iMin, iMin2, iArr);
            }
            ᛶᛴᛵᲁ(1, arrayList);
            int i38 = iArr[0];
            i10 = iArr[1];
            size3 = arrayList.size();
            i11 = i38;
            i12 = 0;
            measuredWidth = 0;
            while (i12 < size3) {
                View view3 = (View) arrayList.get(i12);
                ᛱᛲᲈᛴ r110 = (ᛱᛲᲈᛴ) view3.getLayoutParams();
                int i39 = i10;
                int i310 = ((ViewGroup.MarginLayoutParams) r110).leftMargin - i11;
                int i311 = ((ViewGroup.MarginLayoutParams) r110).rightMargin - i39;
                int iMax7 = Math.max(0, i310);
                int iMax8 = Math.max(0, i311);
                int iMax9 = Math.max(0, -i310);
                int iMax10 = Math.max(0, -i311);
                measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
                i12++;
                i11 = iMax9;
                i10 = iMax10;
            }
            i14 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i15 = measuredWidth + i14;
            if (i14 >= i7) {
                if (i15 > iMin) {
                    i7 = i14 - (i15 - iMin);
                } else {
                    i7 = i14;
                }
            }
            size4 = arrayList.size();
            while (i13 < size4) {
                i7 = ᛲᛴᲁᛷ((View) arrayList.get(i13), i7, iMin2, iArr);
            }
            arrayList.clear();
        }
        i5 = paddingLeft;
        i6 = i29;
        if (ᲁᛵᲀᛵ(this.ᛶᛲᲁᲀ)) {
            r17 = this.ᛶᛲᲁᲀ;
            if (z5) {
                i6 = ᲇᲈᛱᛵ(r17, i6, iMin2, iArr);
            } else {
                i5 = ᛲᛴᲁᛷ(r17, i5, iMin2, iArr);
            }
        }
        if (ᲁᛵᲀᛵ(this.ᛴᛱᛲᛵ)) {
            actionMenuView = this.ᛴᛱᛲᛵ;
            if (z5) {
                i5 = ᛲᛴᲁᛷ(actionMenuView, i5, iMin2, iArr);
            } else {
                i6 = ᲇᲈᛱᛵ(actionMenuView, i6, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i5);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i29 - i6));
        iMax = Math.max(i5, currentContentInsetLeft2);
        iMin = Math.min(i6, i29 - currentContentInsetRight2);
        if (ᲁᛵᲀᛵ(this.ᲁᛱᲇᛳ)) {
            view = this.ᲁᛱᲇᛳ;
            if (z5) {
                iMin = ᲇᲈᛱᛵ(view, iMin, iMin2, iArr);
            } else {
                iMax = ᛲᛴᲁᛷ(view, iMax, iMin2, iArr);
            }
        }
        if (ᲁᛵᲀᛵ(this.ᲀᛵᛵᲁ)) {
            r13 = this.ᲀᛵᛵᲁ;
            if (z5) {
                iMin = ᲇᲈᛱᛵ(r13, iMin, iMin2, iArr);
            } else {
                iMax = ᛲᛴᲁᛷ(r13, iMax, iMin2, iArr);
            }
        }
        z2 = ᲁᛵᲀᛵ(this.ᛲᛲᛸᲈ);
        z3 = ᲁᛵᲀᛵ(this.ᲁᲈᲁᛶ);
        if (z2) {
            ᛱᛲᲈᛴ r111 = (ᛱᛲᲈᛴ) this.ᛲᛲᛸᲈ.getLayoutParams();
            measuredHeight = this.ᛲᛲᛸᲈ.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r111).topMargin + ((ViewGroup.MarginLayoutParams) r111).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (z3) {
            ᛱᛲᲈᛴ r6 = (ᛱᛲᲈᛴ) this.ᲁᲈᲁᛶ.getLayoutParams();
            measuredHeight = this.ᲁᲈᲁᛶ.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) r6).topMargin + ((ViewGroup.MarginLayoutParams) r6).bottomMargin + measuredHeight;
        }
        if (!z2) {
            if (z3) {
                r2 = this.ᲁᲈᲁᛶ;
            }
            arrayList = this.ᲁᛱᲀᲈ;
            ᛶᛴᛵᲁ(3, arrayList);
            size = arrayList.size();
            i7 = iMax;
            while (i8 < size) {
                i7 = ᛲᛴᲁᛷ((View) arrayList.get(i8), i7, iMin2, iArr);
            }
            ᛶᛴᛵᲁ(5, arrayList);
            size2 = arrayList.size();
            while (i9 < size2) {
                iMin = ᲇᲈᛱᛵ((View) arrayList.get(i9), iMin, iMin2, iArr);
            }
            ᛶᛴᛵᲁ(1, arrayList);
            int i312 = iArr[0];
            i10 = iArr[1];
            size3 = arrayList.size();
            i11 = i312;
            i12 = 0;
            measuredWidth = 0;
            while (i12 < size3) {
                View view4 = (View) arrayList.get(i12);
                ᛱᛲᲈᛴ r112 = (ᛱᛲᲈᛴ) view4.getLayoutParams();
                int i313 = i10;
                int i314 = ((ViewGroup.MarginLayoutParams) r112).leftMargin - i11;
                int i315 = ((ViewGroup.MarginLayoutParams) r112).rightMargin - i313;
                int iMax11 = Math.max(0, i314);
                int iMax12 = Math.max(0, i315);
                int iMax13 = Math.max(0, -i314);
                int iMax14 = Math.max(0, -i315);
                measuredWidth += view4.getMeasuredWidth() + iMax11 + iMax12;
                i12++;
                i11 = iMax13;
                i10 = iMax14;
            }
            i14 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i15 = measuredWidth + i14;
            if (i14 >= i7) {
                if (i15 > iMin) {
                    i7 = i14 - (i15 - iMin);
                } else {
                    i7 = i14;
                }
            }
            size4 = arrayList.size();
            while (i13 < size4) {
                i7 = ᛲᛴᲁᛷ((View) arrayList.get(i13), i7, iMin2, iArr);
            }
            arrayList.clear();
        }
        r2 = this.ᛲᛲᛸᲈ;
        if (z3) {
            r15 = this.ᲁᲈᲁᛶ;
        } else {
            r15 = this.ᛲᛲᛸᲈ;
        }
        r3 = (ᛱᛲᲈᛴ) r2.getLayoutParams();
        r16 = (ᛱᛲᲈᛴ) r15.getLayoutParams();
        i16 = measuredHeight;
        if (z2) {
        }
        i17 = this.ᲁᛵᛵᛶ & 112;
        i18 = iMax;
        if (i17 != 48) {
            paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) r3).topMargin + this.ᲈᛴᛱᲇ;
        } else if (i17 != 80) {
            iMax2 = (((height - paddingTop2) - paddingBottom) - i16) / 2;
            i25 = ((ViewGroup.MarginLayoutParams) r3).topMargin + this.ᲈᛴᛱᲇ;
            if (iMax2 < i25) {
                iMax2 = i25;
            } else {
                i26 = (((height - paddingBottom) - i16) - iMax2) - paddingTop2;
                i27 = ((ViewGroup.MarginLayoutParams) r3).bottomMargin;
                i28 = this.ᛶᛱᛳᛸ;
                if (i26 < i27 + i28) {
                    iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) r16).bottomMargin + i28) - i26));
                }
            }
            paddingTop = paddingTop2 + iMax2;
        } else {
            paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) r16).bottomMargin) - this.ᛶᛱᛳᛸ) - i16;
        }
        if (z5) {
            if (z4) {
                i22 = this.ᛵᲇᛴᲇ;
            } else {
                i22 = 0;
            }
            int i316 = i22 - iArr[1];
            iMin -= Math.max(0, i316);
            iArr[1] = Math.max(0, -i316);
            if (z2) {
                ᛱᛲᲈᛴ r7 = (ᛱᛲᲈᛴ) this.ᛲᛲᛸᲈ.getLayoutParams();
                int measuredWidth5 = iMin - this.ᛲᛲᛸᲈ.getMeasuredWidth();
                int measuredHeight4 = this.ᛲᛲᛸᲈ.getMeasuredHeight() + paddingTop;
                this.ᛲᛲᛸᲈ.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                i23 = measuredWidth5 - this.ᛸᛴᲈᛳ;
                paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) r7).bottomMargin;
            } else {
                i23 = iMin;
            }
            if (z3) {
                int i317 = paddingTop + ((ViewGroup.MarginLayoutParams) ((ᛱᛲᲈᛴ) this.ᲁᲈᲁᛶ.getLayoutParams())).topMargin;
                this.ᲁᲈᲁᛶ.layout(iMin - this.ᲁᲈᲁᛶ.getMeasuredWidth(), i317, iMin, this.ᲁᲈᲁᛶ.getMeasuredHeight() + i317);
                i24 = iMin - this.ᛸᛴᲈᛳ;
            } else {
                i24 = iMin;
            }
            if (z4) {
                iMin = Math.min(i23, i24);
            }
            iMax = i18;
        } else {
            if (z4) {
                i19 = this.ᛵᲇᛴᲇ;
            } else {
                i19 = 0;
            }
            int i318 = i19 - iArr[0];
            iMax = Math.max(0, i318) + i18;
            iArr[0] = Math.max(0, -i318);
            if (z2) {
                ᛱᛲᲈᛴ r8 = (ᛱᛲᲈᛴ) this.ᛲᛲᛸᲈ.getLayoutParams();
                int measuredWidth6 = this.ᛲᛲᛸᲈ.getMeasuredWidth() + iMax;
                int measuredHeight5 = this.ᛲᛲᛸᲈ.getMeasuredHeight() + paddingTop;
                this.ᛲᛲᛸᲈ.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                i20 = measuredWidth6 + this.ᛸᛴᲈᛳ;
                paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) r8).bottomMargin;
            } else {
                i20 = iMax;
            }
            if (z3) {
                int i319 = paddingTop + ((ViewGroup.MarginLayoutParams) ((ᛱᛲᲈᛴ) this.ᲁᲈᲁᛶ.getLayoutParams())).topMargin;
                int measuredWidth7 = this.ᲁᲈᲁᛶ.getMeasuredWidth() + iMax;
                this.ᲁᲈᲁᛶ.layout(iMax, i319, measuredWidth7, this.ᲁᲈᲁᛶ.getMeasuredHeight() + i319);
                i21 = measuredWidth7 + this.ᛸᛴᲈᛳ;
            } else {
                i21 = iMax;
            }
            if (z4) {
                iMax = Math.max(i20, i21);
            }
        }
        arrayList = this.ᲁᛱᲀᲈ;
        ᛶᛴᛵᲁ(3, arrayList);
        size = arrayList.size();
        i7 = iMax;
        while (i8 < size) {
            i7 = ᛲᛴᲁᛷ((View) arrayList.get(i8), i7, iMin2, iArr);
        }
        ᛶᛴᛵᲁ(5, arrayList);
        size2 = arrayList.size();
        while (i9 < size2) {
            iMin = ᲇᲈᛱᛵ((View) arrayList.get(i9), iMin, iMin2, iArr);
        }
        ᛶᛴᛵᲁ(1, arrayList);
        int i3110 = iArr[0];
        i10 = iArr[1];
        size3 = arrayList.size();
        i11 = i3110;
        i12 = 0;
        measuredWidth = 0;
        while (i12 < size3) {
            View view5 = (View) arrayList.get(i12);
            ᛱᛲᲈᛴ r113 = (ᛱᛲᲈᛴ) view5.getLayoutParams();
            int i3111 = i10;
            int i3112 = ((ViewGroup.MarginLayoutParams) r113).leftMargin - i11;
            int i3113 = ((ViewGroup.MarginLayoutParams) r113).rightMargin - i3111;
            int iMax15 = Math.max(0, i3112);
            int iMax16 = Math.max(0, i3113);
            int iMax17 = Math.max(0, -i3112);
            int iMax18 = Math.max(0, -i3113);
            measuredWidth += view5.getMeasuredWidth() + iMax15 + iMax16;
            i12++;
            i11 = iMax17;
            i10 = iMax18;
        }
        i14 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i15 = measuredWidth + i14;
        if (i14 >= i7) {
            if (i15 > iMin) {
                i7 = i14 - (i15 - iMin);
            } else {
                i7 = i14;
            }
        }
        size4 = arrayList.size();
        while (i13 < size4) {
            i7 = ᛲᛴᲁᛷ((View) arrayList.get(i13), i7, iMin2, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int iMax;
        int iCombineMeasuredStates;
        int i4;
        int i5;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z = ᲇᲀᛷᛳ.ᛶᛴᛵᲁ(this);
        int i6 = !z ? 1 : 0;
        int i7 = 0;
        if (ᲁᛵᲀᛵ(this.ᛸᛳᛱᛷ)) {
            ᛸᛳᛶᲁ(this.ᛸᛳᛱᛷ, i, 0, i2, this.ᲈᛶᛱᛳ);
            i3 = ᛷᲈᛸᲀ(this.ᛸᛳᛱᛷ) + this.ᛸᛳᛱᛷ.getMeasuredWidth();
            iMax = Math.max(0, ᲁᲈᛳᛸ(this.ᛸᛳᛱᛷ) + this.ᛸᛳᛱᛷ.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.ᛸᛳᛱᛷ.getMeasuredState());
        } else {
            i3 = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (ᲁᛵᲀᛵ(this.ᛶᛲᲁᲀ)) {
            ᛸᛳᛶᲁ(this.ᛶᛲᲁᲀ, i, 0, i2, this.ᲈᛶᛱᛳ);
            i3 = ᛷᲈᛸᲀ(this.ᛶᛲᲁᲀ) + this.ᛶᛲᲁᲀ.getMeasuredWidth();
            iMax = Math.max(iMax, ᲁᲈᛳᛸ(this.ᛶᛲᲁᲀ) + this.ᛶᛲᲁᲀ.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.ᛶᛲᲁᲀ.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, i3);
        int iMax4 = Math.max(0, currentContentInsetStart - i3);
        int[] iArr = this.ᛵᛱᛲᛴ;
        iArr[z ? 1 : 0] = iMax4;
        if (ᲁᛵᲀᛵ(this.ᛴᛱᛲᛵ)) {
            ᛸᛳᛶᲁ(this.ᛴᛱᛲᛵ, i, iMax3, i2, this.ᲈᛶᛱᛳ);
            i4 = ᛷᲈᛸᲀ(this.ᛴᛱᛲᛵ) + this.ᛴᛱᛲᛵ.getMeasuredWidth();
            iMax = Math.max(iMax, ᲁᲈᛳᛸ(this.ᛴᛱᛲᛵ) + this.ᛴᛱᛲᛵ.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.ᛴᛱᛲᛵ.getMeasuredState());
        } else {
            i4 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, i4);
        iArr[i6] = Math.max(0, currentContentInsetEnd - i4);
        if (ᲁᛵᲀᛵ(this.ᲁᛱᲇᛳ)) {
            iMax5 += ᛵᛷᛶ(this.ᲁᛱᲇᛳ, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, ᲁᲈᛳᛸ(this.ᲁᛱᲇᛳ) + this.ᲁᛱᲇᛳ.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.ᲁᛱᲇᛳ.getMeasuredState());
        }
        if (ᲁᛵᲀᛵ(this.ᲀᛵᛵᲁ)) {
            iMax5 += ᛵᛷᛶ(this.ᲀᛵᛵᲁ, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, ᲁᲈᛳᛸ(this.ᲀᛵᛵᲁ) + this.ᲀᛵᛵᲁ.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.ᲀᛵᛵᲁ.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (((ᛱᛲᲈᛴ) childAt.getLayoutParams()).ᲈᛵᲇᛶ == 0 && ᲁᛵᲀᛵ(childAt)) {
                iMax5 += ᛵᛷᛶ(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, ᲁᲈᛳᛸ(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i9 = iMax5;
        int i10 = this.ᲈᛴᛱᲇ + this.ᛶᛱᛳᛸ;
        int i11 = this.ᛵᲇᛴᲇ + this.ᛸᛴᲈᛳ;
        if (ᲁᛵᲀᛵ(this.ᛲᛲᛸᲈ)) {
            ᛵᛷᛶ(this.ᛲᛲᛸᲈ, i, i9 + i11, i2, i10, iArr);
            int i12 = ᛷᲈᛸᲀ(this.ᛲᛲᛸᲈ) + this.ᛲᛲᛸᲈ.getMeasuredWidth();
            i5 = ᲁᲈᛳᛸ(this.ᛲᛲᛸᲈ) + this.ᛲᛲᛸᲈ.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.ᛲᛲᛸᲈ.getMeasuredState());
            iMax2 = i12;
        } else {
            i5 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (ᲁᛵᲀᛵ(this.ᲁᲈᲁᛶ)) {
            iMax2 = Math.max(iMax2, ᛵᛷᛶ(this.ᲁᲈᲁᛶ, i, i9 + i11, i2, i10 + i5, iArr));
            i5 += ᲁᲈᛳᛸ(this.ᲁᲈᲁᛶ) + this.ᲁᲈᲁᛶ.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.ᲁᲈᲁᛶ.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, i5);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i9 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.ᛶᛱᛸᛲ) {
            i7 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i13 = 0; i13 < childCount2; i13++) {
            View childAt2 = getChildAt(i13);
            if (ᲁᛵᲀᛵ(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i7 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i7);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof ᛱᛶᛳᛸ)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ᛱᛶᛳᛸ r4 = (ᛱᛶᛳᛸ) parcelable;
        super.onRestoreInstanceState(r4.ᛴᛱᛲᛵ);
        ActionMenuView actionMenuView = this.ᛴᛱᛲᛵ;
        ᛳᛱᛶᲈ r0 = actionMenuView != null ? actionMenuView.ᛵᲇᛴᲇ : null;
        int i = r4.ᲁᲈᲁᛶ;
        if (i != 0 && this.ᛳᲁᲇ != null && r0 != null && (menuItemFindItem = r0.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (r4.ᛸᛳᛱᛷ) {
            ᛵᲁᲈᲁ r5 = this.ᛳᛱᲈᛳ;
            removeCallbacks(r5);
            post(r5);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        ᛸᛲᛵᲁ();
        ᛲᛴᛷᛷ r1 = this.ᲇᲈᛷᲈ;
        boolean z = i == 1;
        if (z == r1.ᛲᛲᛸᲈ) {
            return;
        }
        r1.ᛲᛲᛸᲈ = z;
        if (!r1.ᲁᲈᲁᛶ) {
            r1.ᛶᛴᛵᲁ = r1.ᲇᛸᛵᛶ;
            r1.ᲈᛵᲇᛶ = r1.ᛴᛱᛲᛵ;
            return;
        }
        if (z) {
            int i2 = r1.ᛸᛲᛵᲁ;
            if (i2 == Integer.MIN_VALUE) {
                i2 = r1.ᲇᛸᛵᛶ;
            }
            r1.ᛶᛴᛵᲁ = i2;
            int i3 = r1.ᲇᛲᛲᛳ;
            if (i3 == Integer.MIN_VALUE) {
                i3 = r1.ᛴᛱᛲᛵ;
            }
            r1.ᲈᛵᲇᛶ = i3;
            return;
        }
        int i4 = r1.ᲇᛲᛲᛳ;
        if (i4 == Integer.MIN_VALUE) {
            i4 = r1.ᲇᛸᛵᛶ;
        }
        r1.ᛶᛴᛵᲁ = i4;
        int i5 = r1.ᛸᛲᛵᲁ;
        if (i5 == Integer.MIN_VALUE) {
            i5 = r1.ᛴᛱᛲᛵ;
        }
        r1.ᲈᛵᲇᛶ = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ᛱᛳᲀᛳ r2;
        ᛷᛲᛱ r1;
        ᛱᛶᛳᛸ r0 = new ᛱᛶᛳᛸ(super.onSaveInstanceState());
        ᛲᛲᛷᛸ r3 = this.ᛳᲁᲇ;
        if (r3 != null && (r1 = r3.ᛲᛲᛸᲈ) != null) {
            r0.ᲁᲈᲁᛶ = r1.ᛴᛱᛲᛵ;
        }
        ActionMenuView actionMenuView = this.ᛴᛱᛲᛵ;
        r0.ᛸᛳᛱᛷ = (actionMenuView == null || (r2 = actionMenuView.ᲇᲈᛷᲈ) == null || !r2.ᛷᲈᛸᲀ()) ? false : true;
        return r0;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.ᛶᲈᛸ = false;
        }
        if (!this.ᛶᲈᛸ) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.ᛶᲈᛸ = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.ᛶᲈᛸ = false;
        return true;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.ᲀᛱᛶ != z) {
            this.ᲀᛱᛶ = z;
            ᲈᛶᛱᛳ();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ᲇᛲᛲᛳ();
        }
        ᲀᛱᛷᛵ r1 = this.ᛶᛲᲁᲀ;
        if (r1 != null) {
            r1.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            ᲇᛲᛲᛳ();
            this.ᛶᛲᲁᲀ.setImageDrawable(drawable);
        } else {
            ᲀᛱᛷᛵ r1 = this.ᛶᛲᲁᲀ;
            if (r1 != null) {
                r1.setImageDrawable(this.ᛷᲈᛸᲀ);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.ᛶᛱᛸᛲ = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.ᛲᲀᛳᛶ) {
            this.ᛲᲀᛳᛶ = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.ᛳᲈᲁᛲ) {
            this.ᛳᲈᲁᛲ = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        ᛲᲀᛸᲇ r0 = this.ᲀᛵᛵᲁ;
        if (drawable != null) {
            if (r0 == null) {
                r0 = new ᛲᲀᛸᲇ(getContext(), null, 0);
                this.ᲀᛵᛵᲁ = r0;
            }
            if (!ᲁᛱᲇᛳ(r0)) {
                ᲈᛵᲇᛶ(this.ᲀᛵᛵᲁ, true);
            }
        } else if (r0 != null && ᲁᛱᲇᛳ(r0)) {
            removeView(this.ᲀᛵᛵᲁ);
            this.ᛷᲀᛴᛱ.remove(this.ᲀᛵᛵᲁ);
        }
        ᛲᲀᛸᲇ r4 = this.ᲀᛵᛵᲁ;
        if (r4 != null) {
            r4.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.ᲀᛵᛵᲁ == null) {
            this.ᲀᛵᛵᲁ = new ᛲᲀᛸᲇ(getContext(), null, 0);
        }
        ᛲᲀᛸᲇ r4 = this.ᲀᛵᛵᲁ;
        if (r4 != null) {
            r4.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ᛲᛲᛸᲈ();
        }
        ᲀᛱᛷᛵ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            r0.setContentDescription(charSequence);
            ᲇᲇᛴᛲ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            ᛲᛲᛸᲈ();
            if (!ᲁᛱᲇᛳ(this.ᛸᛳᛱᛷ)) {
                ᲈᛵᲇᛶ(this.ᛸᛳᛱᛷ, true);
            }
        } else {
            ᲀᛱᛷᛵ r0 = this.ᛸᛳᛱᛷ;
            if (r0 != null && ᲁᛱᲇᛳ(r0)) {
                removeView(this.ᛸᛳᛱᛷ);
                this.ᛷᲀᛴᛱ.remove(this.ᛸᛳᛱᛷ);
            }
        }
        ᲀᛱᛷᛵ r2 = this.ᛸᛳᛱᛷ;
        if (r2 != null) {
            r2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        ᛲᛲᛸᲈ();
        this.ᛸᛳᛱᛷ.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(ᛷᲇᛲ r1) {
    }

    public void setOverflowIcon(Drawable drawable) {
        ᲇᛸᛵᛶ();
        this.ᛴᛱᛲᛵ.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.ᲇᲈᛱᛵ != i) {
            this.ᲇᲈᛱᛵ = i;
            if (i == 0) {
                this.ᛲᛴᲁᛷ = getContext();
            } else {
                this.ᛲᛴᲁᛷ = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        ᛴᛷᛲᛲ r1 = this.ᲁᲈᲁᛶ;
        if (!zIsEmpty) {
            if (r1 == null) {
                Context context = getContext();
                ᛴᛷᛲᛲ r2 = new ᛴᛷᛲᛲ(context, null);
                this.ᲁᲈᲁᛶ = r2;
                r2.setSingleLine();
                this.ᲁᲈᲁᛶ.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.ᛸᛳᛶᲁ;
                if (i != 0) {
                    this.ᲁᲈᲁᛶ.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.ᲀᲈᛳᲁ;
                if (colorStateList != null) {
                    this.ᲁᲈᲁᛶ.setTextColor(colorStateList);
                }
            }
            if (!ᲁᛱᲇᛳ(this.ᲁᲈᲁᛶ)) {
                ᲈᛵᲇᛶ(this.ᲁᲈᲁᛶ, true);
            }
        } else if (r1 != null && ᲁᛱᲇᛳ(r1)) {
            removeView(this.ᲁᲈᲁᛶ);
            this.ᛷᲀᛴᛱ.remove(this.ᲁᲈᲁᛶ);
        }
        ᛴᛷᛲᛲ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            r0.setText(charSequence);
        }
        this.ᛱᛸᛷᛸ = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.ᲀᲈᛳᲁ = colorStateList;
        ᛴᛷᛲᛲ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            r0.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        ᛴᛷᛲᛲ r1 = this.ᛲᛲᛸᲈ;
        if (!zIsEmpty) {
            if (r1 == null) {
                Context context = getContext();
                ᛴᛷᛲᛲ r2 = new ᛴᛷᛲᛲ(context, null);
                this.ᛲᛲᛸᲈ = r2;
                r2.setSingleLine();
                this.ᛲᛲᛸᲈ.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.ᛵᛷᛶ;
                if (i != 0) {
                    this.ᛲᛲᛸᲈ.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.ᲇᛵᲀᛷ;
                if (colorStateList != null) {
                    this.ᛲᛲᛸᲈ.setTextColor(colorStateList);
                }
            }
            if (!ᲁᛱᲇᛳ(this.ᛲᛲᛸᲈ)) {
                ᲈᛵᲇᛶ(this.ᛲᛲᛸᲈ, true);
            }
        } else if (r1 != null && ᲁᛱᲇᛳ(r1)) {
            removeView(this.ᛲᛲᛸᲈ);
            this.ᛷᲀᛴᛱ.remove(this.ᛲᛲᛸᲈ);
        }
        ᛴᛷᛲᛲ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.setText(charSequence);
        }
        this.ᲇᲀᛴᛸ = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.ᛶᛱᛳᛸ = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.ᛸᛴᲈᛳ = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.ᛵᲇᛴᲇ = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.ᲈᛴᛱᲇ = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.ᲇᛵᲀᛷ = colorStateList;
        ᛴᛷᛲᛲ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            r0.setTextColor(colorStateList);
        }
    }

    public final void ᛲᛲᛸᲈ() {
        if (this.ᛸᛳᛱᛷ == null) {
            this.ᛸᛳᛱᛷ = new ᲀᛱᛷᛵ(getContext(), null, 1711538966);
            ᛱᛲᲈᛴ r0 = ᲁᲈᲁᛶ();
            r0.ᛶᛴᛵᲁ = (this.ᲁᛵᲀᛵ & 112) | 8388611;
            this.ᛸᛳᛱᛷ.setLayoutParams(r0);
        }
    }

    public final int ᛲᛴᲁᛷ(View view, int i, int i2, int[] iArr) {
        ᛱᛲᲈᛴ r0 = (ᛱᛲᲈᛴ) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) r0).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int i4 = ᲀᛵᛵᲁ(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, i4, iMax + measuredWidth, view.getMeasuredHeight() + i4);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) r0).rightMargin + iMax;
    }

    public final void ᛴᛱᛲᛵ() {
        if (this.ᛴᛱᛲᛵ == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.ᛴᛱᛲᛵ = actionMenuView;
            actionMenuView.setPopupTheme(this.ᲇᲈᛱᛵ);
            this.ᛴᛱᛲᛵ.setOnMenuItemClickListener(this.ᲁᛳᛵᲀ);
            ActionMenuView actionMenuView2 = this.ᛴᛱᛲᛵ;
            ᛸᛴᲀᲈ r1 = new ᛸᛴᲀᲈ((Object) this, (byte) 13);
            actionMenuView2.getClass();
            actionMenuView2.ᛳᲈᲁᛲ = r1;
            ᛱᛲᲈᛴ r0 = ᲁᲈᲁᛶ();
            r0.ᛶᛴᛵᲁ = (this.ᲁᛵᲀᛵ & 112) | 8388613;
            this.ᛴᛱᛲᛵ.setLayoutParams(r0);
            ᲈᛵᲇᛶ(this.ᛴᛱᛲᛵ, false);
        }
    }

    public final int ᛵᛷᛶ(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void ᛶᛲᲁᲀ() {
        Iterator it = this.ᲇᛱᲈᛵ.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.ᛶᛲᲈᲈ.ᛲᛲᛸᲈ).iterator();
        if (it2.hasNext()) {
            ((ᛷᲁᲇᛵ) it2.next()).getClass();
            throw null;
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.ᲇᛱᲈᛵ = currentMenuItems2;
    }

    public final void ᛶᛴᛵᲁ(int i, ArrayList arrayList) {
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                ᛱᛲᲈᛴ r6 = (ᛱᛲᲈᛴ) childAt.getLayoutParams();
                if (r6.ᲈᛵᲇᛶ == 0 && ᲁᛵᲀᛵ(childAt)) {
                    int i3 = r6.ᛶᛴᛵᲁ;
                    WeakHashMap weakHashMap2 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            ᛱᛲᲈᛴ r1 = (ᛱᛲᲈᛴ) childAt2.getLayoutParams();
            if (r1.ᲈᛵᲇᛶ == 0 && ᲁᛵᲀᛵ(childAt2)) {
                int i5 = r1.ᛶᛴᛵᲁ;
                WeakHashMap weakHashMap3 = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void ᛸᛲᛵᲁ() {
        if (this.ᲇᲈᛷᲈ == null) {
            ᛲᛴᛷᛷ r0 = new ᛲᛴᛷᛷ();
            r0.ᛶᛴᛵᲁ = 0;
            r0.ᲈᛵᲇᛶ = 0;
            r0.ᲇᛲᛲᛳ = Integer.MIN_VALUE;
            r0.ᛸᛲᛵᲁ = Integer.MIN_VALUE;
            r0.ᲇᛸᛵᛶ = 0;
            r0.ᛴᛱᛲᛵ = 0;
            r0.ᛲᛲᛸᲈ = false;
            r0.ᲁᲈᲁᛶ = false;
            this.ᲇᲈᛷᲈ = r0;
        }
    }

    public final void ᛸᛳᛶᲁ(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final int ᲀᛵᛵᲁ(View view, int i) {
        ᛱᛲᲈᛴ r0 = (ᛱᛲᲈᛴ) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = r0.ᛶᛴᛵᲁ & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.ᲁᛵᛵᛶ & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) r0).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) r0).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) r0).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final boolean ᲁᛱᲇᛳ(View view) {
        return view.getParent() == this || this.ᛷᲀᛴᛱ.contains(view);
    }

    public final boolean ᲁᛵᲀᛵ(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final void ᲇᛲᛲᛳ() {
        if (this.ᛶᛲᲁᲀ == null) {
            ᲀᛱᛷᛵ r0 = new ᲀᛱᛷᛵ(getContext(), null, 1711538966);
            this.ᛶᛲᲁᲀ = r0;
            r0.setImageDrawable(this.ᛷᲈᛸᲀ);
            this.ᛶᛲᲁᲀ.setContentDescription(this.ᲁᲈᛳᛸ);
            ᛱᛲᲈᛴ r1 = ᲁᲈᲁᛶ();
            r1.ᛶᛴᛵᲁ = (this.ᲁᛵᲀᛵ & 112) | 8388611;
            r1.ᲈᛵᲇᛶ = (byte) 2;
            this.ᛶᛲᲁᲀ.setLayoutParams(r1);
            this.ᛶᛲᲁᲀ.setOnClickListener(new ᛷᛴᲀᲈ(this, (byte) 2));
        }
    }

    public final void ᲇᛸᛵᛶ() {
        ᛴᛱᛲᛵ();
        ActionMenuView actionMenuView = this.ᛴᛱᛲᛵ;
        if (actionMenuView.ᛵᲇᛴᲇ == null) {
            ᛳᛱᛶᲈ r0 = (ᛳᛱᛶᲈ) actionMenuView.getMenu();
            if (this.ᛳᲁᲇ == null) {
                this.ᛳᲁᲇ = new ᛲᛲᛷᛸ(this);
            }
            this.ᛴᛱᛲᛵ.setExpandedActionViewsExclusive(true);
            r0.ᲈᛵᲇᛶ(this.ᛳᲁᲇ, this.ᛲᛴᲁᛷ);
            ᲈᛶᛱᛳ();
        }
    }

    public final int ᲇᲈᛱᛵ(View view, int i, int i2, int[] iArr) {
        ᛱᛲᲈᛴ r0 = (ᛱᛲᲈᛴ) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) r0).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int i4 = ᲀᛵᛵᲁ(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, i4, iMax, view.getMeasuredHeight() + i4);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) r0).leftMargin);
    }

    public final void ᲈᛵᲇᛶ(View view, boolean z) {
        ᛱᛲᲈᛴ r0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            r0 = ᲁᲈᲁᛶ();
        } else {
            r0 = !checkLayoutParams(layoutParams) ? ᛸᛳᛱᛷ(layoutParams) : (ᛱᛲᲈᛴ) layoutParams;
        }
        r0.ᲈᛵᲇᛶ = (byte) 1;
        if (!z || this.ᲁᛱᲇᛳ == null) {
            addView(view, r0);
        } else {
            view.setLayoutParams(r0);
            this.ᛷᲀᛴᛱ.add(view);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    public final void ᲈᛶᛱᛳ() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = ᛶᛶᛷᲀ.ᛶᛴᛵᲁ(this);
            ᛲᛲᛷᛸ r1 = this.ᛳᲁᲇ;
            byte b = 0;
            if (r1 == null || r1.ᛲᛲᛸᲈ == null || onBackInvokedDispatcher == null) {
                z = false;
            } else {
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                if (isAttachedToWindow() && this.ᲀᛱᛶ) {
                    z = true;
                } else {
                    z = false;
                }
            }
            OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.ᛶᛷᛷᛶ;
            if (!z) {
                if (onBackInvokedDispatcher2 != null) {
                    ᛶᛶᛷᲀ.ᛸᛲᛵᲁ(onBackInvokedDispatcher2, this.ᛸᛲᲁᲀ);
                    this.ᛶᛷᛷᛶ = null;
                    return;
                }
                return;
            }
            if (onBackInvokedDispatcher2 == null) {
                OnBackInvokedCallback onBackInvokedCallback = this.ᛸᛲᲁᲀ;
                if (onBackInvokedCallback == null) {
                    onBackInvokedCallback = ᛶᛶᛷᲀ.ᲈᛵᲇᛶ(new ᛸᛴᛱᛷ(this, b));
                    this.ᛸᛲᲁᲀ = onBackInvokedCallback;
                }
                ᛶᛶᛷᲀ.ᲇᛲᛲᛳ(onBackInvokedDispatcher, onBackInvokedCallback);
                this.ᛶᛷᛷᛶ = onBackInvokedDispatcher;
            }
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return ᛸᛳᛱᛷ(layoutParams);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(ᛶᛵᲈ.ᲁᛱᲇᛳ(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context) {
        this(context, null);
    }
}

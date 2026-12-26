package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import java.util.WeakHashMap;
import yyds.ᛱᛵᛴᛴ;
import yyds.ᛱᛶᛲᲇ;
import yyds.ᛱᛷᛳᛶ;
import yyds.ᛱᛸᛷᛳ;
import yyds.ᛴᛳᲀ;
import yyds.ᛴᛳᲀᛵ;
import yyds.ᛵᛴᛲᛶ;
import yyds.ᛵᛸᛸᛵ;
import yyds.ᛵᲀᲁᛶ;
import yyds.ᛶᛱᲁ;
import yyds.ᛶᛷᛶᛵ;
import yyds.ᛶᲁᛵᛳ;
import yyds.ᛷᛷᲁ;
import yyds.ᛷᛸᛸᛸ;
import yyds.ᲀᛵᲇᛵ;
import yyds.ᲀᛸᛳ;
import yyds.ᲁᛴᛱᛵ;
import yyds.ᲁᛴᲈᛸ;
import yyds.ᲇᛷᛷᲈ;
import yyds.ᲇᲀᛷᛸ;
import yyds.ᲇᲇᛴᛲ;
import yyds.ᲈᲁᲁᛵ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class SearchView extends ᛷᛸᛸᛸ implements ᛱᛷᛳᛶ {
    public static final /* synthetic */ int ᛳᛵᲀᛶ = 0;
    public ᲀᛵᲇᛵ ᛱᛸᛷᛸ;
    public final ᛴᛳᲀ ᛲᛲᛱᲀ;
    public final ImageView ᛲᲀᛳᛶ;
    public boolean ᛲᲁᛷᛶ;
    public CharSequence ᛳᛱᲈᛳ;
    public View.OnClickListener ᛳᲁᲇ;
    public final ImageView ᛳᲈᲁᛲ;
    public View.OnFocusChangeListener ᛴᛸᲁᛷ;
    public final int ᛵᛱᛲᛴ;
    public final int[] ᛵᛸᛵᛴ;
    public final SearchAutoComplete ᛵᲇᛴᲇ;
    public final View ᛶᛱᛳᛸ;
    public boolean ᛶᛱᛸᛲ;
    public final int ᛶᛲᲈᲈ;
    public final CharSequence ᛶᛵ;
    public final WeakHashMap ᛶᛵᛵᛷ;
    public ᲇᲀᛷᛸ ᛶᛷᛷᛶ;
    public final int[] ᛶᲈᛸ;
    public final Drawable ᛷᲀᛴᛱ;
    public boolean ᛷᲀᛸᛶ;
    public int ᛷᲇᛲᛷ;
    public SearchableInfo ᛸᛲᛱᲀ;
    public boolean ᛸᛲᲁᲀ;
    public final View ᛸᛴᲈᛳ;
    public Bundle ᛸᲀᲇᛲ;
    public boolean ᛸᲁᲈᲀ;
    public boolean ᲀᛱᛶ;
    public CharSequence ᲀᛷᛲᲈ;
    public final Rect ᲀᲈᛳᲁ;
    public final ImageView ᲁᛱᲀᲈ;
    public final Intent ᲁᛳᛵᲀ;
    public final ImageView ᲁᛵᛵᛶ;
    public final Intent ᲇᛱᲈᛵ;
    public boolean ᲇᛳᛸᛱ;
    public final ᛴᛳᲀ ᲇᛴᲈᲈ;
    public final Rect ᲇᛵᲀᛷ;
    public final View ᲇᲀᛴᛸ;
    public final ImageView ᲇᲈᛷᲈ;
    public final View ᲈᛴᛱᲇ;
    public int ᲈᛴᛸᲀ;

    public SearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ᲇᛵᲀᛷ = new Rect();
        this.ᲀᲈᛳᲁ = new Rect();
        this.ᛶᲈᛸ = new int[2];
        this.ᛵᛸᛵᛴ = new int[2];
        this.ᲇᛴᲈᲈ = new ᛴᛳᲀ(this, (byte) 0);
        byte b = 1;
        this.ᛲᛲᛱᲀ = new ᛴᛳᲀ(this, b);
        this.ᛶᛵᛵᛷ = new WeakHashMap();
        ᛶᛴᛵᲁ r10 = new ᛶᛴᛵᲁ(this);
        ᲈᛵᲇᛶ r11 = new ᲈᛵᲇᛶ(this);
        ᛱᛵᛴᛴ r12 = new ᛱᛵᛴᛴ(this, (byte) 1);
        ᛶᛱᲁ r13 = new ᛶᛱᲁ(this, (byte) 3);
        ᛱᛶᛲᲇ r15 = new ᛱᛶᛲᲇ(this, (byte) 1);
        ᲇᛷᛷᲈ r2 = new ᲇᛷᛷᲈ(this, b);
        int[] iArr = ᛵᛸᛸᛵ.ᛵᲇᛴᲇ;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        ᲁᛴᛱᛵ r3 = new ᲁᛴᛱᛵ(context, typedArrayObtainStyledAttributes);
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛷᛷᲁ.ᲈᛵᲇᛶ(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        LayoutInflater.from(context).inflate(typedArrayObtainStyledAttributes.getResourceId(9, 1712062489), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(1711866927);
        this.ᛵᲇᛴᲇ = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.ᛸᛴᲈᛳ = findViewById(1711866920);
        View viewFindViewById = findViewById(1711866926);
        this.ᲈᛴᛱᲇ = viewFindViewById;
        View viewFindViewById2 = findViewById(1711867050);
        this.ᛶᛱᛳᛸ = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(1711866918);
        this.ᲇᲈᛷᲈ = imageView;
        ImageView imageView2 = (ImageView) findViewById(1711866924);
        this.ᛳᲈᲁᛲ = imageView2;
        ImageView imageView3 = (ImageView) findViewById(1711866919);
        this.ᛲᲀᛳᛶ = imageView3;
        ImageView imageView4 = (ImageView) findViewById(1711866928);
        this.ᲁᛵᛵᛶ = imageView4;
        ImageView imageView5 = (ImageView) findViewById(1711866925);
        this.ᲁᛱᲀᲈ = imageView5;
        viewFindViewById.setBackground(r3.ᛵᛷᛶ(10));
        viewFindViewById2.setBackground(r3.ᛵᛷᛶ(14));
        imageView.setImageDrawable(r3.ᛵᛷᛶ(13));
        imageView2.setImageDrawable(r3.ᛵᛷᛶ(7));
        imageView3.setImageDrawable(r3.ᛵᛷᛶ(4));
        imageView4.setImageDrawable(r3.ᛵᛷᛶ(16));
        imageView5.setImageDrawable(r3.ᛵᛷᛶ(13));
        this.ᛷᲀᛴᛱ = r3.ᛵᛷᛶ(12);
        ᲇᲇᛴᛲ.ᛶᛴᛵᲁ(imageView, getResources().getString(1712193557));
        this.ᛵᛱᛲᛴ = typedArrayObtainStyledAttributes.getResourceId(15, 1712062488);
        this.ᛶᛲᲈᲈ = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        imageView.setOnClickListener(r10);
        imageView3.setOnClickListener(r10);
        imageView2.setOnClickListener(r10);
        imageView4.setOnClickListener(r10);
        searchAutoComplete.setOnClickListener(r10);
        searchAutoComplete.addTextChangedListener(r2);
        searchAutoComplete.setOnEditorActionListener(r12);
        searchAutoComplete.setOnItemClickListener(r13);
        searchAutoComplete.setOnItemSelectedListener(r15);
        searchAutoComplete.setOnKeyListener(r11);
        searchAutoComplete.setOnFocusChangeListener(new ᛵᲀᲁᛶ(this));
        setIconifiedByDefault(typedArrayObtainStyledAttributes.getBoolean(8, true));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.ᛶᛵ = typedArrayObtainStyledAttributes.getText(6);
        this.ᛳᛱᲈᛳ = typedArrayObtainStyledAttributes.getText(11);
        int i2 = typedArrayObtainStyledAttributes.getInt(3, -1);
        if (i2 != -1) {
            setImeOptions(i2);
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(2, -1);
        if (i3 != -1) {
            setInputType(i3);
        }
        setFocusable(typedArrayObtainStyledAttributes.getBoolean(0, true));
        r3.ᲈᛴᛱᲇ();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.ᲇᛱᲈᛵ = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.ᲁᛳᛵᲀ = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.ᲇᲀᛴᛸ = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new ᲀᛸᛳ(this, (byte) 1));
        }
        ᛵᲇᛴᲇ(this.ᛶᛱᛸᛲ);
        ᛸᛳᛶᲁ();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(1711734838);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(1711734839);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.ᛵᲇᛴᲇ;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.ᲇᛳᛸᛱ = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.ᛵᲇᛴᲇ;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.ᲇᛳᛸᛱ = false;
    }

    public int getImeOptions() {
        return this.ᛵᲇᛴᲇ.getImeOptions();
    }

    public int getInputType() {
        return this.ᛵᲇᛴᲇ.getInputType();
    }

    public int getMaxWidth() {
        return this.ᛷᲇᛲᛷ;
    }

    public CharSequence getQuery() {
        return this.ᛵᲇᛴᲇ.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.ᛳᛱᲈᛳ;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.ᛸᛲᛱᲀ;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.ᛶᛵ : getContext().getText(this.ᛸᛲᛱᲀ.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.ᛶᛲᲈᲈ;
    }

    public int getSuggestionRowLayout() {
        return this.ᛵᛱᛲᛴ;
    }

    public ᲇᲀᛷᛸ getSuggestionsAdapter() {
        return this.ᛶᛷᛷᛶ;
    }

    @Override // yyds.ᛱᛷᛳᛶ
    public final void onActionViewCollapsed() {
        SearchAutoComplete searchAutoComplete = this.ᛵᲇᛴᲇ;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.ᲀᛷᛲᲈ = "";
        clearFocus();
        ᛵᲇᛴᲇ(true);
        searchAutoComplete.setImeOptions(this.ᲈᛴᛸᲀ);
        this.ᛸᲁᲈᲀ = false;
    }

    @Override // yyds.ᛱᛷᛳᛶ
    public final void onActionViewExpanded() {
        if (this.ᛸᲁᲈᲀ) {
            return;
        }
        this.ᛸᲁᲈᲀ = true;
        SearchAutoComplete searchAutoComplete = this.ᛵᲇᛴᲇ;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.ᲈᛴᛸᲀ = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.ᲇᛴᲈᲈ);
        post(this.ᛲᛲᛱᲀ);
        super.onDetachedFromWindow();
    }

    @Override // yyds.ᛷᛸᛸᛸ, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            SearchAutoComplete searchAutoComplete = this.ᛵᲇᛴᲇ;
            int[] iArr = this.ᛶᲈᛸ;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.ᛵᛸᛵᛴ;
            getLocationInWindow(iArr2);
            int i5 = iArr[1] - iArr2[1];
            int i6 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i6;
            int height = searchAutoComplete.getHeight() + i5;
            Rect rect = this.ᲇᛵᲀᛷ;
            rect.set(i6, i5, width, height);
            int i7 = rect.left;
            int i8 = rect.right;
            int i9 = i4 - i2;
            Rect rect2 = this.ᲀᲈᛳᲁ;
            rect2.set(i7, 0, i8, i9);
            ᲀᛵᲇᛵ r6 = this.ᛱᛸᛷᛸ;
            if (r6 == null) {
                ᲀᛵᲇᛵ r7 = new ᲀᛵᲇᛵ(rect2, rect, searchAutoComplete);
                this.ᛱᛸᛷᛸ = r7;
                setTouchDelegate(r7);
            } else {
                r6.ᲈᛵᲇᛶ.set(rect2);
                Rect rect3 = r6.ᛸᛲᛵᲁ;
                rect3.set(rect2);
                int i10 = -r6.ᲇᛸᛵᛶ;
                rect3.inset(i10, i10);
                r6.ᲇᛲᛲᛳ.set(rect);
            }
        }
    }

    @Override // yyds.ᛷᛸᛸᛸ, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.ᛸᛲᲁᲀ) {
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            int i4 = this.ᛷᲇᛲᛷ;
            size = i4 > 0 ? Math.min(i4, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.ᛷᲇᛲᛷ;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i3 = this.ᛷᲇᛲᛷ) > 0) {
            size = Math.min(i3, size);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ᲈᲁᲁᛵ)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ᲈᲁᲁᛵ r2 = (ᲈᲁᲁᛵ) parcelable;
        super.onRestoreInstanceState(r2.ᛴᛱᛲᛵ);
        ᛵᲇᛴᲇ(r2.ᲁᲈᲁᛶ);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ᲈᲁᲁᛵ r1 = new ᲈᲁᲁᛵ(super.onSaveInstanceState());
        r1.ᲁᲈᲁᛶ = this.ᛸᛲᲁᲀ;
        return r1;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        post(this.ᲇᛴᲈᲈ);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        if (this.ᲇᛳᛸᛱ || !isFocusable()) {
            return false;
        }
        if (this.ᛸᛲᲁᲀ) {
            return super.requestFocus(i, rect);
        }
        boolean zRequestFocus = this.ᛵᲇᛴᲇ.requestFocus(i, rect);
        if (zRequestFocus) {
            ᛵᲇᛴᲇ(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.ᛸᲀᲇᛲ = bundle;
    }

    public void setIconified(boolean z) {
        if (z) {
            ᛷᲈᛸᲀ();
            return;
        }
        ᛵᲇᛴᲇ(false);
        SearchAutoComplete searchAutoComplete = this.ᛵᲇᛴᲇ;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.ᛳᲁᲇ;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z) {
        if (this.ᛶᛱᛸᛲ == z) {
            return;
        }
        this.ᛶᛱᛸᛲ = z;
        ᛵᲇᛴᲇ(z);
        ᛸᛳᛶᲁ();
    }

    public void setImeOptions(int i) {
        this.ᛵᲇᛴᲇ.setImeOptions(i);
    }

    public void setInputType(int i) {
        this.ᛵᲇᛴᲇ.setInputType(i);
    }

    public void setMaxWidth(int i) {
        this.ᛷᲇᛲᛷ = i;
        requestLayout();
    }

    public void setOnCloseListener(ᛱᛸᛷᛳ r1) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.ᛴᛸᲁᛷ = onFocusChangeListener;
    }

    public void setOnQueryTextListener(ᲁᛴᲈᛸ r1) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.ᛳᲁᲇ = onClickListener;
    }

    public void setOnSuggestionListener(ᛴᛳᲀᛵ r1) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.ᛳᛱᲈᛳ = charSequence;
        ᛸᛳᛶᲁ();
    }

    public void setQueryRefinementEnabled(boolean z) {
        this.ᛷᲀᛸᛶ = z;
        ᲇᲀᛷᛸ r1 = this.ᛶᛷᛷᛶ;
        if (r1 instanceof ᛵᛴᛲᛶ) {
            ((ᛵᛴᛲᛶ) r1).ᛵᲇᛴᲇ = z ? (byte) 2 : (byte) 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0097  */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        boolean z;
        this.ᛸᛲᛱᲀ = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.ᛵᲇᛴᲇ;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.ᛸᛲᛱᲀ.getImeOptions());
            int inputType = this.ᛸᛲᛱᲀ.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.ᛸᛲᛱᲀ.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            ᲇᲀᛷᛸ r7 = this.ᛶᛷᛷᛶ;
            if (r7 != null) {
                r7.ᲈᛵᲇᛶ(null);
            }
            if (this.ᛸᛲᛱᲀ.getSuggestAuthority() != null) {
                ᛵᛴᛲᛶ r8 = new ᛵᛴᛲᛶ(getContext(), this, this.ᛸᛲᛱᲀ, this.ᛶᛵᛵᛷ);
                this.ᛶᛷᛷᛶ = r8;
                searchAutoComplete.setAdapter(r8);
                ((ᛵᛴᛲᛶ) this.ᛶᛷᛷᛶ).ᛵᲇᛴᲇ = this.ᛷᲀᛸᛶ ? (byte) 2 : (byte) 1;
            }
            ᛸᛳᛶᲁ();
        }
        SearchableInfo searchableInfo2 = this.ᛸᛲᛱᲀ;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.ᛸᛲᛱᲀ.getVoiceSearchLaunchWebSearch()) {
                intent = this.ᲇᛱᲈᛵ;
            } else if (this.ᛸᛲᛱᲀ.getVoiceSearchLaunchRecognizer()) {
                intent = this.ᲁᛳᛵᲀ;
            }
            z = (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
        }
        this.ᛲᲁᛷᛶ = z;
        if (z) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        ᛵᲇᛴᲇ(this.ᛸᛲᲁᲀ);
    }

    public void setSubmitButtonEnabled(boolean z) {
        this.ᲀᛱᛶ = z;
        ᛵᲇᛴᲇ(this.ᛸᛲᲁᲀ);
    }

    public void setSuggestionsAdapter(ᲇᲀᛷᛸ r1) {
        this.ᛶᛷᛷᛶ = r1;
        this.ᛵᲇᛴᲇ.setAdapter(r1);
    }

    public final void ᛲᛴᲁᛷ() {
        SearchAutoComplete searchAutoComplete = this.ᛵᲇᛴᲇ;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.ᛸᛲᛱᲀ != null) {
            getContext().startActivity(ᛸᛳᛱᛷ("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void ᛵᛷᛶ() {
        int[] iArr = this.ᛵᲇᛴᲇ.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.ᲈᛴᛱᲇ.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.ᛶᛱᛳᛸ.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void ᛵᲇᛴᲇ(boolean z) {
        this.ᛸᛲᲁᲀ = z;
        int i = 8;
        int i2 = z ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.ᛵᲇᛴᲇ.getText());
        this.ᲇᲈᛷᲈ.setVisibility(i2);
        ᲈᛶᛱᛳ(!zIsEmpty);
        this.ᛸᛴᲈᛳ.setVisibility(z ? 8 : 0);
        ImageView imageView = this.ᲁᛱᲀᲈ;
        imageView.setVisibility((imageView.getDrawable() == null || this.ᛶᛱᛸᛲ) ? 8 : 0);
        ᲇᲈᛱᛵ();
        if (this.ᛲᲁᛷᛶ && !this.ᛸᛲᲁᲀ && zIsEmpty) {
            this.ᛳᲈᲁᛲ.setVisibility(8);
            i = 0;
        }
        this.ᲁᛵᛵᛶ.setVisibility(i);
        ᲁᛵᲀᛵ();
    }

    public final void ᛶᛲᲁᲀ(int i) {
        Editable text = this.ᛵᲇᛴᲇ.getText();
        Cursor cursor = this.ᛶᛷᛷᛶ.ᲁᲈᲁᛶ;
        if (cursor != null) {
            if (!cursor.moveToPosition(i)) {
                setQuery(text);
                return;
            }
            String str = this.ᛶᛷᛷᛶ.ᲇᛲᛲᛳ(cursor);
            if (str != null) {
                setQuery(str);
            } else {
                setQuery(text);
            }
        }
    }

    public final void ᛷᲈᛸᲀ() {
        SearchAutoComplete searchAutoComplete = this.ᛵᲇᛴᲇ;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.ᛶᛱᛸᛲ) {
            clearFocus();
            ᛵᲇᛴᲇ(true);
        }
    }

    public final Intent ᛸᛳᛱᛷ(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.ᲀᛷᛲᲈ);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.ᛸᲀᲇᛲ;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.ᛸᛲᛱᲀ.getSearchActivity());
        return intent;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void ᛸᛳᛶᲁ() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z = this.ᛶᛱᛸᛲ;
        SearchAutoComplete searchAutoComplete = this.ᛵᲇᛴᲇ;
        CharSequence charSequence2 = charSequence;
        if (z) {
            Drawable drawable = this.ᛷᲀᛴᛱ;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    public final Intent ᲀᛵᛵᲁ(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.ᛸᲀᲇᛲ;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void ᲁᛱᲇᛳ(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void ᲁᛵᲀᛵ() {
        this.ᛶᛱᛳᛸ.setVisibility(((this.ᲀᛱᛶ || this.ᛲᲁᛷᛶ) && !this.ᛸᛲᲁᲀ && (this.ᛳᲈᲁᛲ.getVisibility() == 0 || this.ᲁᛵᛵᛶ.getVisibility() == 0)) ? 0 : 8);
    }

    public final void ᲁᲈᛳᛸ(int i) {
        int position;
        String str;
        Cursor cursor = this.ᛶᛷᛷᛶ.ᲁᲈᲁᛶ;
        if (cursor != null && cursor.moveToPosition(i)) {
            Intent intent = null;
            try {
                int i2 = ᛵᛴᛲᛶ.ᲇᲀᛴᛸ;
                String suggestIntentAction = ᛵᛴᛲᛶ.ᛲᛲᛸᲈ(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (suggestIntentAction == null) {
                    suggestIntentAction = this.ᛸᛲᛱᲀ.getSuggestIntentAction();
                }
                if (suggestIntentAction == null) {
                    suggestIntentAction = "android.intent.action.SEARCH";
                }
                String suggestIntentData = ᛵᛴᛲᛶ.ᛲᛲᛸᲈ(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (suggestIntentData == null) {
                    suggestIntentData = this.ᛸᛲᛱᲀ.getSuggestIntentData();
                }
                if (suggestIntentData != null && (str = ᛵᛴᛲᛶ.ᛲᛲᛸᲈ(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    suggestIntentData = suggestIntentData + "/" + Uri.encode(str);
                }
                intent = ᛸᛳᛱᛷ(suggestIntentAction, suggestIntentData == null ? null : Uri.parse(suggestIntentData), ᛵᛴᛲᛶ.ᛲᛲᛸᲈ(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), ᛵᛴᛲᛶ.ᛲᛲᛸᲈ(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e);
            }
            if (intent != null) {
                try {
                    getContext().startActivity(intent);
                } catch (RuntimeException e2) {
                    Log.e("SearchView", "Failed launch activity: " + intent, e2);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.ᛵᲇᛴᲇ;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void ᲇᲈᛱᛵ() {
        boolean zIsEmpty = TextUtils.isEmpty(this.ᛵᲇᛴᲇ.getText());
        int i = (!zIsEmpty || (this.ᛶᛱᛸᛲ && !this.ᛸᲁᲈᲀ)) ? 0 : 8;
        ImageView imageView = this.ᛲᲀᛳᛶ;
        imageView.setVisibility(i);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void ᲈᛶᛱᛳ(boolean z) {
        boolean z2 = this.ᲀᛱᛶ;
        this.ᛳᲈᲁᛲ.setVisibility((!z2 || !(z2 || this.ᛲᲁᛷᛶ) || this.ᛸᛲᲁᲀ || !hasFocus() || (!z && this.ᛲᲁᛷᛶ)) ? 8 : 0);
    }

    /* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
    public static class SearchAutoComplete extends ᛶᲁᛵᛳ {
        public final ᛸᛲᛵᲁ ᛶᛲᲁᲀ;
        public SearchView ᛷᲈᛸᲀ;
        public int ᲀᛵᛵᲁ;
        public boolean ᲁᲈᛳᛸ;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.ᛶᛲᲁᲀ = new ᛸᛲᛵᲁ(this);
            this.ᲀᛵᛵᲁ = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            if (i >= 960 && i2 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i < 600) {
                return (i < 640 || i2 < 480) ? 160 : 192;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.ᲀᛵᛵᲁ <= 0 || super.enoughToFilter();
        }

        @Override // yyds.ᛶᲁᛵᛳ, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.ᲁᲈᛳᛸ) {
                ᛸᛲᛵᲁ r0 = this.ᛶᛲᲁᲀ;
                removeCallbacks(r0);
                post(r0);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z, int i, Rect rect) {
            super.onFocusChanged(z, i, rect);
            SearchView searchView = this.ᛷᲈᛸᲀ;
            searchView.ᛵᲇᛴᲇ(searchView.ᛸᛲᲁᲀ);
            searchView.post(searchView.ᲇᛴᲈᲈ);
            SearchAutoComplete searchAutoComplete = searchView.ᛵᲇᛴᲇ;
            if (searchAutoComplete.hasFocus()) {
                ᲇᛲᛲᛳ.ᛶᛴᛵᲁ(searchAutoComplete);
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
            if (i == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.ᛷᲈᛸᲀ.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z) {
            super.onWindowFocusChanged(z);
            if (z && this.ᛷᲈᛸᲀ.hasFocus() && getVisibility() == 0) {
                this.ᲁᲈᛳᛸ = true;
                Context context = getContext();
                int i = SearchView.ᛳᛵᲀᛶ;
                if (context.getResources().getConfiguration().orientation == 2) {
                    ᲇᛲᛲᛳ.ᲈᛵᲇᛶ(this, 1);
                    if (enoughToFilter()) {
                        showDropDown();
                    }
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            ᛸᛲᛵᲁ r1 = this.ᛶᛲᲁᲀ;
            if (!z) {
                this.ᲁᲈᛳᛸ = false;
                removeCallbacks(r1);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.ᲁᲈᛳᛸ = true;
                    return;
                }
                this.ᲁᲈᛳᛸ = false;
                removeCallbacks(r1);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.ᛷᲈᛸᲀ = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i) {
            super.setThreshold(i);
            this.ᲀᛵᛵᲁ = i;
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 1711538806);
    }

    public SearchView(Context context) {
        this(context, null);
    }
}

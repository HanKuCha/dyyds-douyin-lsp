package yyds;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲇᛳᲀ extends ᛷᛶᛲᛴ implements DialogInterface, ᲇᲀᛷᛴ {
    public final ᛱᛳᲀᲀ ᛷᲈᛸᲀ;
    public ᲇᛷᲀᛳ ᛸᛳᛱᛷ;
    public final ᛴᛸᲀᲇ ᲀᛵᛵᲁ;

    public ᛶᲇᛳᲀ(ContextThemeWrapper contextThemeWrapper, int i) {
        int i2;
        int i3 = ᲁᲈᲁᛶ(contextThemeWrapper, i);
        if (i3 == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(1711538419, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i3;
        }
        super(contextThemeWrapper, i2);
        this.ᲀᛵᛵᲁ = new ᛴᛸᲀᲇ(this);
        ᛸᲈᛷ r2 = ᛴᛱᛲᛵ();
        if (i3 == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(1711538419, typedValue2, true);
            i3 = typedValue2.resourceId;
        }
        ((ᲇᛷᲀᛳ) r2).ᛷᲇᛲᛷ = i3;
        r2.ᲇᛲᛲᛳ();
        this.ᛷᲈᛸᲀ = new ᛱᛳᲀᲀ(getContext(), this, getWindow());
    }

    public static int ᲁᲈᲁᛶ(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(1711538219, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // yyds.ᛷᛶᛲᛴ, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ᲇᛷᲀᛳ r2 = (ᲇᛷᲀᛳ) ᛴᛱᛲᛵ();
        r2.ᛸᛳᛶᲁ();
        ((ViewGroup) r2.ᲀᲈᛳᲁ.findViewById(R.id.content)).addView(view, layoutParams);
        r2.ᛸᛳᛶᲁ.ᛶᛴᛵᲁ(r2.ᛵᛷᛶ.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        ᲇᛷᲀᛳ r3 = (ᲇᛷᲀᛳ) ᛴᛱᛲᛵ();
        if (r3.ᛲᛴᲁᛷ instanceof Activity) {
            synchronized (ᛸᲈᛷ.ᛶᛲᲁᲀ) {
                ᛸᲈᛷ.ᛸᛲᛵᲁ(r3);
            }
        }
        if (r3.ᛸᛲᛱᲀ) {
            r3.ᛵᛷᛶ.getDecorView().removeCallbacks(r3.ᲇᛴᲈᲈ);
        }
        r3.ᛳᛱᲈᛳ = true;
        if (r3.ᲇᛳᛸᛱ != -100) {
            Object obj = r3.ᛲᛴᲁᛷ;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                ᲇᛷᲀᛳ.ᛶᛱᲇᛶ.put(r3.ᛲᛴᲁᛷ.getClass().getName(), Integer.valueOf(r3.ᲇᛳᛸᛱ));
            } else {
                ᲇᛷᲀᛳ.ᛶᛱᲇᛶ.remove(r3.ᛲᛴᲁᛷ.getClass().getName());
            }
        } else {
            ᲇᛷᲀᛳ.ᛶᛱᲇᛶ.remove(r3.ᛲᛴᲁᛷ.getClass().getName());
        }
        ᛸᛴᛶᛱ r0 = r3.ᛸᲁᲈᲀ;
        if (r0 != null) {
            r0.ᲇᛲᛲᛳ();
        }
        ᛸᛴᛶᛱ r4 = r3.ᲈᛴᛸᲀ;
        if (r4 != null) {
            r4.ᲇᛲᛲᛳ();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        ᛴᛸᲀᲇ r1 = this.ᲀᛵᛵᲁ;
        if (r1 == null) {
            return false;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        ᲇᛷᲀᛳ r0 = (ᲇᛷᲀᛳ) ᛴᛱᛲᛵ();
        r0.ᛸᛳᛶᲁ();
        return r0.ᛵᛷᛶ.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        ᲇᛷᲀᛳ r1 = (ᲇᛷᲀᛳ) ᛴᛱᛲᛵ();
        if (r1.ᲁᛵᲀᛵ != null) {
            r1.ᛸᛴᲈᛳ();
            r1.ᲁᛵᲀᛵ.getClass();
            r1.ᲈᛴᛱᲇ(0);
        }
    }

    @Override // yyds.ᛷᛶᛲᛴ, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        ListAdapter listAdapter;
        View viewFindViewById;
        ᛲᛲᛸᲈ(bundle);
        ᛱᛳᲀᲀ r13 = this.ᛷᲈᛸᲀ;
        r13.ᲈᛵᲇᛶ.setContentView(r13.ᛵᛷᛶ);
        Context context = r13.ᛶᛴᛵᲁ;
        Window window = r13.ᲇᛲᛲᛳ;
        View viewFindViewById2 = window.findViewById(1711866771);
        View viewFindViewById3 = viewFindViewById2.findViewById(1711867130);
        View viewFindViewById4 = viewFindViewById2.findViewById(1711866252);
        View viewFindViewById5 = viewFindViewById2.findViewById(1711866162);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(1711866274);
        window.setFlags(131072, 131072);
        viewGroup.setVisibility(8);
        View viewFindViewById6 = viewGroup.findViewById(1711867130);
        View viewFindViewById7 = viewGroup.findViewById(1711866252);
        View viewFindViewById8 = viewGroup.findViewById(1711866162);
        ViewGroup viewGroup2 = ᛱᛳᲀᲀ.ᛶᛴᛵᲁ(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroup3 = ᛱᛳᲀᲀ.ᛶᛴᛵᲁ(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroup4 = ᛱᛳᲀᲀ.ᛶᛴᛵᲁ(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(1711866908);
        r13.ᛸᛳᛱᛷ = nestedScrollView;
        nestedScrollView.setFocusable(false);
        r13.ᛸᛳᛱᛷ.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroup3.findViewById(R.id.message);
        r13.ᛶᛲᲁᲀ = textView;
        if (textView != null) {
            textView.setVisibility(8);
            r13.ᛸᛳᛱᛷ.removeView(r13.ᛶᛲᲁᲀ);
            if (r13.ᲇᛸᛵᛶ != null) {
                ViewGroup viewGroup5 = (ViewGroup) r13.ᛸᛳᛱᛷ.getParent();
                int iIndexOfChild = viewGroup5.indexOfChild(r13.ᛸᛳᛱᛷ);
                viewGroup5.removeViewAt(iIndexOfChild);
                viewGroup5.addView(r13.ᲇᛸᛵᛶ, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroup3.setVisibility(8);
            }
        }
        Button button = (Button) viewGroup4.findViewById(R.id.button1);
        r13.ᛴᛱᛲᛵ = button;
        ᛷᛴᲀᲈ r9 = r13.ᲈᛴᛱᲇ;
        button.setOnClickListener(r9);
        r13.ᛴᛱᛲᛵ.setVisibility(8);
        Button button2 = (Button) viewGroup4.findViewById(R.id.button2);
        r13.ᛲᛲᛸᲈ = button2;
        button2.setOnClickListener(r9);
        r13.ᛲᛲᛸᲈ.setVisibility(8);
        Button button3 = (Button) viewGroup4.findViewById(R.id.button3);
        r13.ᲁᲈᲁᛶ = button3;
        button3.setOnClickListener(r9);
        r13.ᲁᲈᲁᛶ.setVisibility(8);
        context.getTheme().resolveAttribute(1711538217, new TypedValue(), true);
        viewGroup4.setVisibility(8);
        if (r13.ᲁᛱᲇᛳ != null) {
            viewGroup2.addView(r13.ᲁᛱᲇᛳ, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(1711867127).setVisibility(8);
        } else {
            r13.ᛷᲈᛸᲀ = (ImageView) window.findViewById(R.id.icon);
            if (TextUtils.isEmpty(r13.ᛸᛲᛵᲁ) || !r13.ᛵᲇᛴᲇ) {
                window.findViewById(1711867127).setVisibility(8);
                r13.ᛷᲈᛸᲀ.setVisibility(8);
                viewGroup2.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(1711865952);
                r13.ᲁᲈᛳᛸ = textView2;
                textView2.setText(r13.ᛸᛲᛵᲁ);
                Drawable drawable = r13.ᲀᛵᛵᲁ;
                if (drawable != null) {
                    r13.ᛷᲈᛸᲀ.setImageDrawable(drawable);
                } else {
                    r13.ᲁᲈᛳᛸ.setPadding(r13.ᛷᲈᛸᲀ.getPaddingLeft(), r13.ᛷᲈᛸᲀ.getPaddingTop(), r13.ᛷᲈᛸᲀ.getPaddingRight(), r13.ᛷᲈᛸᲀ.getPaddingBottom());
                    r13.ᛷᲈᛸᲀ.setVisibility(8);
                }
            }
        }
        boolean z = viewGroup.getVisibility() != 8;
        int i = (viewGroup2 == null || viewGroup2.getVisibility() == 8) ? 0 : 1;
        boolean z2 = viewGroup4.getVisibility() != 8;
        if (!z2 && (viewFindViewById = viewGroup3.findViewById(1711867101)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i != 0) {
            NestedScrollView nestedScrollView2 = r13.ᛸᛳᛱᛷ;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = r13.ᲇᛸᛵᛶ != null ? viewGroup2.findViewById(1711867125) : null;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroup3.findViewById(1711867102);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = r13.ᲇᛸᛵᛶ;
        if (alertController$RecycleListView != null && (!z2 || i == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.ᛴᛱᛲᛵ, alertController$RecycleListView.getPaddingRight(), z2 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.ᛲᛲᛸᲈ);
        }
        if (!z) {
            View view = r13.ᲇᛸᛵᛶ;
            if (view == null) {
                view = r13.ᛸᛳᛱᛷ;
            }
            if (view != null) {
                int i2 = z2 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(1711866907);
                View viewFindViewById12 = window.findViewById(1711866906);
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                view.setScrollIndicators(i | i2, 3);
                if (viewFindViewById11 != null) {
                    viewGroup3.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroup3.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = r13.ᲇᛸᛵᛶ;
        if (alertController$RecycleListView2 == null || (listAdapter = r13.ᛲᛴᲁᛷ) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i3 = r13.ᲇᲈᛱᛵ;
        if (i3 > -1) {
            alertController$RecycleListView2.setItemChecked(i3, true);
            alertController$RecycleListView2.setSelection(i3);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.ᛷᲈᛸᲀ.ᛸᛳᛱᛷ;
        if (nestedScrollView == null || !nestedScrollView.ᛸᛳᛱᛷ(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.ᛷᲈᛸᲀ.ᛸᛳᛱᛷ;
        if (nestedScrollView == null || !nestedScrollView.ᛸᛳᛱᛷ(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // yyds.ᛷᛶᛲᛴ, android.app.Dialog
    public final void onStop() {
        super.onStop();
        ᲇᛷᲀᛳ r1 = (ᲇᛷᲀᛳ) ᛴᛱᛲᛵ();
        r1.ᛸᛴᲈᛳ();
        ᲇᲀᛱᲇ r2 = r1.ᲁᛵᲀᛵ;
        if (r2 != null) {
            r2.ᲈᛶᛱᛳ = false;
            ᛴᲀᛱᛵ r3 = r2.ᲁᛵᲀᛵ;
            if (r3 != null) {
                r3.ᛶᛴᛵᲁ();
            }
        }
    }

    @Override // yyds.ᛷᛶᛲᛴ, android.app.Dialog
    public final void setContentView(int i) {
        ᛴᛱᛲᛵ().ᛲᛲᛸᲈ(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        ᛴᛱᛲᛵ().ᲀᛵᛵᲁ(getContext().getString(i));
    }

    public final void ᛲᛲᛸᲈ(Bundle bundle) {
        ᲇᛷᲀᛳ r0 = (ᲇᛷᲀᛳ) ᛴᛱᛲᛵ();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(r0.ᲇᲈᛱᛵ);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(r0);
        } else if (!(layoutInflaterFrom.getFactory2() instanceof ᲇᛷᲀᛳ)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        ᛴᛱᛲᛵ().ᲇᛲᛲᛳ();
    }

    public final ᛸᲈᛷ ᛴᛱᛲᛵ() {
        ᲇᛷᲀᛳ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            return r0;
        }
        ᛴᛸᛲᛶ r1 = ᛸᲈᛷ.ᛴᛱᛲᛵ;
        ᲇᛷᲀᛳ r2 = new ᲇᛷᲀᛳ(getContext(), getWindow(), this, this);
        this.ᛸᛳᛱᛷ = r2;
        return r2;
    }

    public final void ᛸᛳᛱᛷ(CharSequence charSequence) {
        super.setTitle(charSequence);
        ᛴᛱᛲᛵ().ᲀᛵᛵᲁ(charSequence);
    }

    @Override // yyds.ᛷᛶᛲᛴ, android.app.Dialog
    public final void setContentView(View view) {
        ᛴᛱᛲᛵ().ᲁᲈᲁᛶ(view);
    }

    @Override // yyds.ᛷᛶᛲᛴ, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ᛴᛱᛲᛵ().ᛸᛳᛱᛷ(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        ᛸᛳᛱᛷ(charSequence);
        ᛱᛳᲀᲀ r0 = this.ᛷᲈᛸᲀ;
        r0.ᛸᛲᛵᲁ = charSequence;
        TextView textView = r0.ᲁᲈᛳᛸ;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}

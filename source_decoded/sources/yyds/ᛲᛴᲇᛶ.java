package yyds;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᲇᛶ extends ᛷᛷᲈᲈ implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public ᛸᛵᲀᛱ ᛱᛸᛷᛸ;
    public final Context ᛲᛲᛸᲈ;
    public boolean ᛲᲀᛳᛶ;
    public int ᛵᲇᛴᲇ;
    public int ᛶᛱᛳᛸ;
    public final Handler ᛷᲈᛸᲀ;
    public final int ᛸᛳᛱᛷ;
    public boolean ᛸᛴᲈᛳ;
    public final boolean ᲀᛵᛵᲁ;
    public ᲇᛸᲁᛷ ᲁᛵᛵᛶ;
    public View ᲁᛵᲀᛵ;
    public final int ᲁᲈᲁᛶ;
    public boolean ᲇᛵᲀᛷ;
    public ViewTreeObserver ᲇᲀᛴᛸ;
    public int ᲇᲈᛷᲈ;
    public boolean ᲈᛴᛱᲇ;
    public View ᲈᛶᛱᛳ;
    public final ArrayList ᲁᲈᛳᛸ = new ArrayList();
    public final ArrayList ᛶᛲᲁᲀ = new ArrayList();
    public final ᛱᲈᛶ ᲁᛱᲇᛳ = new ᛱᲈᛶ(this, 2);
    public final ᛴᛸᛳᛸ ᛲᛴᲁᛷ = new ᛴᛸᛳᛸ(this, 1);
    public final ᛶᲀᛸᛱ ᲇᲈᛱᛵ = new ᛶᲀᛸᛱ((Object) this, (byte) 10);
    public int ᛵᛷᛶ = 0;
    public int ᛸᛳᛶᲁ = 0;
    public boolean ᛳᲈᲁᛲ = false;

    public ᛲᛴᲇᛶ(Context context, View view, int i, boolean z) {
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᛵᲀᛵ = view;
        this.ᛸᛳᛱᛷ = i;
        this.ᲀᛵᛵᲁ = z;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        this.ᛵᲇᛴᲇ = view.getLayoutDirection() == 1 ? (byte) 0 : (byte) 1;
        Resources resources = context.getResources();
        this.ᲁᲈᲁᛶ = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(1711734807));
        this.ᛷᲈᛸᲀ = new Handler();
    }

    @Override // yyds.ᛱᲇᲈ
    public final void dismiss() {
        ArrayList arrayList = this.ᛶᛲᲁᲀ;
        int size = arrayList.size();
        if (size > 0) {
            ᛱᛴᲀᲀ[] r3 = (ᛱᛴᲀᲀ[]) arrayList.toArray(new ᛱᛴᲀᲀ[size]);
            for (int i = size - 1; i >= 0; i--) {
                ᛱᛴᲀᲀ r1 = r3[i];
                if (r1.ᛶᛴᛵᲁ.ᛱᛸᛷᛸ.isShowing()) {
                    r1.ᛶᛴᛵᲁ.dismiss();
                }
            }
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ᛱᛴᲀᲀ r3;
        ArrayList arrayList = this.ᛶᛲᲁᲀ;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                r3 = null;
                break;
            }
            r3 = (ᛱᛴᲀᲀ) arrayList.get(i);
            if (!r3.ᛶᛴᛵᲁ.ᛱᛸᛷᛸ.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (r3 != null) {
            r3.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // yyds.ᛱᲇᲈ
    public final void show() {
        if (ᛶᛴᛵᲁ()) {
            return;
        }
        ArrayList arrayList = this.ᲁᲈᛳᛸ;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ᲈᛶᛱᛳ((ᛳᛱᛶᲈ) it.next());
        }
        arrayList.clear();
        View view = this.ᲁᛵᲀᛵ;
        this.ᲈᛶᛱᛳ = view;
        if (view != null) {
            boolean z = this.ᲇᲀᛴᛸ == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.ᲇᲀᛴᛸ = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.ᲁᛱᲇᛳ);
            }
            this.ᲈᛶᛱᛳ.addOnAttachStateChangeListener(this.ᛲᛴᲁᛷ);
        }
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᛲᛲᛸᲈ(ᲀᛲᲁᛲ r5) {
        for (ᛱᛴᲀᲀ r1 : this.ᛶᛲᲁᲀ) {
            if (r5 == r1.ᲈᛵᲇᛶ) {
                r1.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ.requestFocus();
                return true;
            }
        }
        if (!r5.hasVisibleItems()) {
            return false;
        }
        ᛷᲈᛸᲀ(r5);
        ᲇᛸᲁᛷ r4 = this.ᲁᛵᛵᛶ;
        if (r4 != null) {
            r4.ᲇᛸᛵᛶ(r5);
        }
        return true;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᛲᛴᲁᛷ(int i) {
        if (this.ᛵᛷᛶ != i) {
            this.ᛵᛷᛶ = i;
            View view = this.ᲁᛵᲀᛵ;
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            this.ᛸᛳᛶᲁ = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // yyds.ᛱᲇᲈ
    public final ᲀᛳᛴᛷ ᛴᛱᛲᛵ() {
        ArrayList arrayList = this.ᛶᛲᲁᲀ;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ᛱᛴᲀᲀ) arrayList.get(arrayList.size() - 1)).ᛶᛴᛵᲁ.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᛵᛷᛶ(PopupWindow.OnDismissListener onDismissListener) {
        this.ᛱᛸᛷᛸ = (ᛸᛵᲀᛱ) onDismissListener;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᛶᛲᲁᲀ(View view) {
        if (this.ᲁᛵᲀᛵ != view) {
            this.ᲁᛵᲀᛵ = view;
            int i = this.ᛵᛷᛶ;
            WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
            this.ᛸᛳᛶᲁ = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override // yyds.ᛱᲇᲈ
    public final boolean ᛶᛴᛵᲁ() {
        ArrayList arrayList = this.ᛶᛲᲁᲀ;
        return arrayList.size() > 0 && ((ᛱᛴᲀᲀ) arrayList.get(0)).ᛶᛴᛵᲁ.ᛱᛸᛷᛸ.isShowing();
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᛷᲈᛸᲀ(ᛳᛱᛶᲈ r2) {
        r2.ᲈᛵᲇᛶ(this, this.ᛲᛲᛸᲈ);
        if (ᛶᛴᛵᲁ()) {
            ᲈᛶᛱᛳ(r2);
        } else {
            this.ᲁᲈᛳᛸ.add(r2);
        }
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᛸᛲᛵᲁ(ᲇᛸᲁᛷ r1) {
        this.ᲁᛵᛵᛶ = r1;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᛸᛳᛶᲁ(boolean z) {
        this.ᛲᲀᛳᛶ = z;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᲁᛱᲇᛳ(boolean z) {
        this.ᛳᲈᲁᛲ = z;
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᲁᛵᲀᛵ(int i) {
        this.ᲈᛴᛱᲇ = true;
        this.ᲇᲈᛷᲈ = i;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final boolean ᲁᲈᲁᛶ() {
        return false;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲇᛸᛵᛶ() {
        Iterator it = this.ᛶᛲᲁᲀ.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((ᛱᛴᲀᲀ) it.next()).ᛶᛴᛵᲁ.ᲁᲈᲁᛶ.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((ᛱᛶᲈᛲ) adapter).notifyDataSetChanged();
        }
    }

    @Override // yyds.ᛷᛷᲈᲈ
    public final void ᲇᲈᛱᛵ(int i) {
        this.ᛸᛴᲈᛳ = true;
        this.ᛶᛱᛳᛸ = i;
    }

    @Override // yyds.ᛳᛳᲇᛱ
    public final void ᲈᛵᲇᛶ(ᛳᛱᛶᲈ r8, boolean z) {
        ArrayList arrayList = this.ᛶᛲᲁᲀ;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (r8 == ((ᛱᛴᲀᲀ) arrayList.get(i)).ᲈᛵᲇᛶ) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((ᛱᛴᲀᲀ) arrayList.get(i2)).ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(false);
            }
            ᛱᛴᲀᲀ r1 = (ᛱᛴᲀᲀ) arrayList.remove(i);
            ᛳᛱᛶᲈ r3 = r1.ᲈᛵᲇᛶ;
            ᛷᲈᲈᲀ r2 = r1.ᛶᛴᛵᲁ;
            ᛱᲀᛵᛵ r4 = r2.ᛱᛸᛷᛸ;
            r3.ᛸᛳᛶᲁ(this);
            if (this.ᲇᛵᲀᛷ) {
                ᛲᛶᛷᛸ.ᲈᛵᲇᛶ(r4, null);
                r4.setAnimationStyle(0);
            }
            r2.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.ᛵᲇᛴᲇ = ((ᛱᛴᲀᲀ) arrayList.get(size2 - 1)).ᲇᛲᛲᛳ;
            } else {
                View view = this.ᲁᛵᲀᛵ;
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                this.ᛵᲇᛴᲇ = view.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 != 0) {
                if (z) {
                    ((ᛱᛴᲀᲀ) arrayList.get(0)).ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(false);
                    return;
                }
                return;
            }
            dismiss();
            ᲇᛸᲁᛷ r9 = this.ᲁᛵᛵᛶ;
            if (r9 != null) {
                r9.ᲈᛵᲇᛶ(r8, true);
            }
            ViewTreeObserver viewTreeObserver = this.ᲇᲀᛴᛸ;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.ᲇᲀᛴᛸ.removeGlobalOnLayoutListener(this.ᲁᛱᲇᛳ);
                }
                this.ᲇᲀᛴᛸ = null;
            }
            this.ᲈᛶᛱᛳ.removeOnAttachStateChangeListener(this.ᛲᛴᲁᛷ);
            this.ᛱᛸᛷᛸ.onDismiss();
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x014c  */
    public final void ᲈᛶᛱᛳ(ᛳᛱᛶᲈ r19) {
        boolean z;
        int i;
        View childAt;
        ᛱᛴᲀᲀ r11;
        int i2;
        int i3;
        MenuItem item;
        ᛱᛶᲈᛲ r12;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.ᛲᛲᛸᲈ;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        ᛱᛶᲈᛲ r4 = new ᛱᛶᲈᛲ(r19, layoutInflaterFrom, this.ᲀᛵᛵᲁ, 1712062475);
        int i4 = 1;
        if (!ᛶᛴᛵᲁ() && this.ᛳᲈᲁᛲ) {
            r4.ᲁᲈᲁᛶ = true;
        } else if (ᛶᛴᛵᲁ()) {
            int size = r19.ᛷᲈᛸᲀ.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = r19.getItem(i5);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            r4.ᲁᲈᲁᛶ = z;
        }
        int width = ᛷᛷᲈᲈ.ᲁᲈᛳᛸ(r4, context, this.ᲁᲈᲁᛶ);
        ᛷᲈᲈᲀ r8 = new ᛷᲈᲈᲀ(context, null, this.ᛸᛳᛱᛷ);
        r8.ᲇᛵᲀᛷ = this.ᲇᲈᛱᛵ;
        r8.ᛵᲇᛴᲇ = this;
        ᛱᲀᛵᛵ r2 = r8.ᛱᛸᛷᛸ;
        r2.setOnDismissListener(this);
        r8.ᲈᛶᛱᛳ = this.ᲁᛵᲀᛵ;
        r8.ᛵᛷᛶ = this.ᛸᛳᛶᲁ;
        r8.ᲇᲀᛴᛸ = true;
        r2.setFocusable(true);
        r2.setInputMethodMode(2);
        r8.ᛶᛲᲁᲀ(r4);
        r8.ᛵᛷᛶ(width);
        r8.ᛵᛷᛶ = this.ᛸᛳᛶᲁ;
        ArrayList arrayList = this.ᛶᛲᲁᲀ;
        if (arrayList.size() > 0) {
            r11 = (ᛱᛴᲀᲀ) arrayList.get(arrayList.size() - 1);
            ᛳᛱᛶᲈ r13 = r11.ᲈᛵᲇᛶ;
            int size2 = r13.ᛷᲈᛸᲀ.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    i = i4;
                    item = null;
                    break;
                }
                item = r13.getItem(i6);
                if (item.hasSubMenu()) {
                    i = i4;
                    if (r19 == item.getSubMenu()) {
                        break;
                    }
                } else {
                    i = i4;
                }
                i6++;
                i4 = i;
            }
            if (item == null) {
                childAt = null;
            } else {
                ᲀᛳᛴᛷ r7 = r11.ᛶᛴᛵᲁ.ᲁᲈᲁᛶ;
                ListAdapter adapter = r7.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    r12 = (ᛱᛶᲈᛲ) headerViewListAdapter.getWrappedAdapter();
                } else {
                    r12 = (ᛱᛶᲈᛲ) adapter;
                    headersCount = 0;
                }
                int count = r12.getCount();
                int i7 = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (item == r12.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                childAt = (i7 == -1 || (firstVisiblePosition = (i7 + headersCount) - r7.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= r7.getChildCount()) ? null : r7.getChildAt(firstVisiblePosition);
            }
        } else {
            i = 1;
            childAt = null;
            r11 = null;
        }
        if (childAt != null) {
            ᛳᲇᲁᛳ.ᛶᛴᛵᲁ(r2, false);
            ᛲᛶᛷᛸ.ᛶᛴᛵᲁ(r2, null);
            ᲀᛳᛴᛷ r3 = ((ᛱᛴᲀᲀ) arrayList.get(arrayList.size() - 1)).ᛶᛴᛵᲁ.ᲁᲈᲁᛶ;
            int[] iArr = new int[2];
            r3.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.ᲈᛶᛱᛳ.getWindowVisibleDisplayFrame(rect);
            if (this.ᛵᲇᛴᲇ == i) {
                if (r3.getWidth() + iArr[0] + width > rect.right) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (iArr[0] - width < 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            boolean z2 = i2 == 1;
            this.ᛵᲇᛴᲇ = i2;
            r8.ᲈᛶᛱᛳ = childAt;
            if ((this.ᛸᛳᛶᲁ & 5) != 5) {
                i3 = 0;
                width = z2 ? childAt.getWidth() : 0 - width;
            } else if (z2) {
                i3 = 0;
            } else {
                i3 = 0;
                width = 0 - childAt.getWidth();
            }
            r8.ᛷᲈᛸᲀ = width;
            r8.ᲇᲈᛱᛵ = true;
            r8.ᛲᛴᲁᛷ = true;
            r8.ᛲᛲᛸᲈ(i3);
        } else {
            if (this.ᛸᛴᲈᛳ) {
                r8.ᛷᲈᛸᲀ = this.ᛶᛱᛳᛸ;
            }
            if (this.ᲈᛴᛱᲇ) {
                r8.ᛲᛲᛸᲈ(this.ᲇᲈᛷᲈ);
            }
            Rect rect2 = this.ᛴᛱᛲᛵ;
            r8.ᲁᛵᛵᛶ = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new ᛱᛴᲀᲀ(r8, r19, this.ᛵᲇᛴᲇ));
        r8.show();
        ᲀᛳᛴᛷ r5 = r8.ᲁᲈᲁᛶ;
        r5.setOnKeyListener(this);
        if (r11 == null && this.ᛲᲀᛳᛶ && r19.ᛸᛳᛶᲁ != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(1712062482, (ViewGroup) r5, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(r19.ᛸᛳᛶᲁ);
            r5.addHeaderView(frameLayout, null, false);
            r8.show();
        }
    }
}

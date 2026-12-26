package yyds;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᛴᲁ {
    public Object ᛴᛱᛲᛵ;
    public int ᛶᛴᛵᲁ;
    public Object ᛸᛲᛵᲁ;
    public Object ᲇᛲᛲᛳ;
    public Object ᲇᛸᛵᛶ;
    public Object ᲈᛵᲇᛶ;

    public ᛲᲁᛴᲁ() {
        this.ᲈᛵᲇᛶ = new ᛴᛲᛱᛷ[32];
        this.ᲇᛲᛲᛳ = new float[32];
        this.ᛸᛲᛵᲁ = new byte[32];
        int i = ᛲᛲᲈᛸ.ᛶᛴᛵᲁ;
        this.ᲇᛸᛵᛶ = new ᛷᛲᛱᲇ();
        this.ᛴᛱᛲᛵ = new ᛷᛲᛱᲇ();
    }

    public static ᛲᲁᛴᲁ ᛸᛳᛶᲁ(ᛲᲁᛴᲁ r7, ᲇᲈᲁᛱ r8, ᲇᲈᲁᛱ r9) {
        if (r7 == null) {
            return null;
        }
        ᲇᲈᲁᛱ r0 = (ᲇᲈᲁᛱ) r7.ᲈᛵᲇᛶ;
        ᛲᲁᛴᲁ r1 = ᛸᛳᛶᲁ((ᛲᲁᛴᲁ) r7.ᛴᛱᛲᛵ, r8, r9);
        r7.ᛴᛱᛲᛵ = r1;
        int i = r0.ᛸᛲᛵᲁ;
        ᲇᲈᲁᛱ r3 = (ᲇᲈᲁᛱ) r7.ᲇᛲᛲᛳ;
        int i2 = r3.ᛸᛲᛵᲁ;
        int i3 = r8.ᛸᛲᛵᲁ;
        int i4 = r9 == null ? Integer.MAX_VALUE : r9.ᛸᛲᛵᲁ;
        if (i3 >= i2 || i4 <= i) {
            return r7;
        }
        if (i3 <= i) {
            return i4 >= i2 ? r1 : new ᛲᲁᛴᲁ(r7, r9, r3);
        }
        if (i4 >= i2) {
            return new ᛲᲁᛴᲁ(r7, r0, r8);
        }
        r7.ᛴᛱᛲᛵ = new ᛲᲁᛴᲁ(r7, r9, r3);
        return new ᛲᲁᛴᲁ(r7, r0, r8);
    }

    public final int ᛲᛲᛸᲈ(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.ᛸᛲᛵᲁ;
        int size = arrayList.size();
        while (i2 < size) {
            ᲀᛴᛴᛷ r1 = (ᲀᛴᛴᛷ) arrayList.get(i2);
            byte b = r1.ᛶᛴᛵᲁ;
            int i3 = r1.ᲈᛵᲇᛶ;
            if (b == 8) {
                if (i3 == i) {
                    i = r1.ᛸᛲᛵᲁ;
                } else {
                    if (i3 < i) {
                        i--;
                    }
                    if (r1.ᛸᛲᛵᲁ <= i) {
                        i++;
                    }
                }
            } else if (i3 > i) {
                continue;
            } else if (b == 2) {
                int i4 = r1.ᛸᛲᛵᲁ;
                if (i < i3 + i4) {
                    return -1;
                }
                i -= i4;
            } else if (b == 1) {
                i += r1.ᛸᛲᛵᲁ;
            }
            i2++;
        }
        return i;
    }

    public final void ᛲᛴᲁᛷ(ᲀᛴᛴᛷ r4) {
        ᛳᛷᛳᛸ r0 = (ᛳᛷᛳᛸ) this.ᲇᛸᛵᛶ;
        ((ArrayList) this.ᛸᛲᛵᲁ).add(r4);
        byte b = r4.ᛶᛴᛵᲁ;
        if (b == 1) {
            r0.ᲇᛸᛵᛶ(r4.ᲈᛵᲇᛶ, r4.ᛸᛲᛵᲁ);
            return;
        }
        if (b == 2) {
            int i = r4.ᲈᛵᲇᛶ;
            int i2 = r4.ᛸᛲᛵᲁ;
            ᛶᲇᛸᛵ r1 = r0.ᛴᛱᛲᛵ;
            r1.ᛸᛲᲁᲀ(i, i2, false);
            r1.ᛶᛱᲇᛶ = true;
            return;
        }
        if (b == 4) {
            r0.ᛸᛲᛵᲁ(r4.ᲈᛵᲇᛶ, r4.ᛸᛲᛵᲁ, r4.ᲇᛲᛲᛳ);
        } else if (b == 8) {
            r0.ᛴᛱᛲᛵ(r4.ᲈᛵᲇᛶ, r4.ᛸᛲᛵᲁ);
        } else {
            ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(r4, "Unknown update op type for ");
        }
    }

    public final void ᛴᛱᛲᛵ(ᲀᛴᛴᛷ r3, int i) {
        ᛳᛷᛳᛸ r2 = (ᛳᛷᛳᛸ) this.ᲇᛸᛵᛶ;
        r2.ᛶᛴᛵᲁ(r3);
        byte b = r3.ᛶᛴᛵᲁ;
        if (b != 2) {
            if (b == 4) {
                r2.ᛸᛲᛵᲁ(i, r3.ᛸᛲᛵᲁ, r3.ᲇᛲᛲᛳ);
                return;
            } else {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("only remove and update ops can be dispatched in first pass");
                return;
            }
        }
        int i2 = r3.ᛸᛲᛵᲁ;
        ᛶᲇᛸᛵ r4 = r2.ᛴᛱᛲᛵ;
        r4.ᛸᛲᲁᲀ(i, i2, true);
        r4.ᛶᛱᲇᛶ = true;
        r4.ᛱᲀᛲᲀ.ᲇᛲᛲᛳ += i2;
    }

    public final void ᛵᛷᛶ(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ᲀᛴᛴᛷ r2 = (ᲀᛴᛴᛷ) arrayList.get(i);
            r2.ᲇᛲᛲᛳ = null;
            ((ᛴᛸᛴᛸ) this.ᲈᛵᲇᛶ).ᲇᛲᛲᛳ(r2);
        }
        arrayList.clear();
    }

    public final void ᛵᲇᛴᲇ(PorterDuff.Mode mode) {
        ᲈᛲᛶ r0 = (ᲈᛲᛶ) this.ᲇᛸᛵᛶ;
        if (r0 == null) {
            r0 = new ᲈᛲᛶ();
            this.ᲇᛸᛵᛶ = r0;
        }
        r0.ᛸᛲᛵᲁ = mode;
        r0.ᛶᛴᛵᲁ = true;
        ᛶᛴᛵᲁ();
    }

    public final void ᛶᛲᲁᲀ() {
        this.ᛶᛴᛵᲁ = -1;
        ᲁᛵᲀᛵ(null);
        ᛶᛴᛵᲁ();
    }

    public final void ᛶᛴᛵᲁ() {
        View view = (View) this.ᲈᛵᲇᛶ;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((ᲈᛲᛶ) this.ᛸᛲᛵᲁ) != null) {
                ᲈᛲᛶ r2 = (ᲈᛲᛶ) this.ᛴᛱᛲᛵ;
                if (r2 == null) {
                    r2 = new ᲈᛲᛶ();
                    this.ᛴᛱᛲᛵ = r2;
                }
                r2.ᲇᛲᛲᛳ = null;
                r2.ᲈᛵᲇᛶ = false;
                r2.ᛸᛲᛵᲁ = null;
                r2.ᛶᛴᛵᲁ = false;
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    r2.ᲈᛵᲇᛶ = true;
                    r2.ᲇᛲᛲᛳ = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    r2.ᛶᛴᛵᲁ = true;
                    r2.ᛸᛲᛵᲁ = backgroundTintMode;
                }
                if (r2.ᲈᛵᲇᛶ || r2.ᛶᛴᛵᲁ) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = ᛲᲈᛲᲇ.ᲈᛵᲇᛶ;
                    ᛱᛶᛶᲇ.ᛸᛳᛱᛷ(background, r2, drawableState);
                    return;
                }
            }
            ᲈᛲᛶ r3 = (ᲈᛲᛶ) this.ᲇᛸᛵᛶ;
            if (r3 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = ᛲᲈᛲᲇ.ᲈᛵᲇᛶ;
                ᛱᛶᛶᲇ.ᛸᛳᛱᛷ(background, r3, drawableState2);
            } else {
                ᲈᛲᛶ r5 = (ᲈᛲᛶ) this.ᛸᛲᛵᲁ;
                if (r5 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = ᛲᲈᛲᲇ.ᲈᛵᲇᛶ;
                    ᛱᛶᛶᲇ.ᛸᛳᛱᛷ(background, r5, drawableState3);
                }
            }
        }
    }

    public final void ᛷᲈᛸᲀ(AttributeSet attributeSet, int i) {
        ColorStateList colorStateList;
        View view = (View) this.ᲈᛵᲇᛶ;
        Context context = view.getContext();
        int[] iArr = ᛵᛸᛸᛵ.ᛳᲈᲁᛲ;
        ᲁᛴᛱᛵ r1 = ᲁᛴᛱᛵ.ᛵᲇᛴᲇ(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) r1.ᛲᛲᛸᲈ;
        View view2 = (View) this.ᲈᛵᲇᛶ;
        Context context2 = view2.getContext();
        TypedArray typedArray2 = (TypedArray) r1.ᛲᛲᛸᲈ;
        WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
        ᛷᛷᲁ.ᲈᛵᲇᛶ(view2, context2, iArr, attributeSet, typedArray2, i, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.ᛶᛴᛵᲁ = typedArray.getResourceId(0, -1);
                ᛲᲈᛲᲇ r11 = (ᛲᲈᛲᲇ) this.ᲇᛲᛲᛳ;
                Context context3 = view.getContext();
                int i2 = this.ᛶᛴᛵᲁ;
                synchronized (r11) {
                    try {
                        colorStateList = r11.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ(context3, i2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (colorStateList != null) {
                    ᲁᛵᲀᛵ(colorStateList);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(r1.ᲇᲈᛱᛵ(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(ᲀᛸᛳᛸ.ᲈᛵᲇᛶ(typedArray.getInt(2, -1), null));
            }
            r1.ᲈᛴᛱᲇ();
        } catch (Throwable th2) {
            r1.ᲈᛴᛱᲇ();
            throw th2;
        }
    }

    public final void ᛸᛲᛵᲁ() {
        ᛳᛷᛳᛸ r0 = (ᛳᛷᛳᛸ) this.ᲇᛸᛵᛶ;
        ᲇᛲᛲᛳ();
        ArrayList arrayList = (ArrayList) this.ᲇᛲᛲᛳ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ᲀᛴᛴᛷ r5 = (ᲀᛴᛴᛷ) arrayList.get(i);
            byte b = r5.ᛶᛴᛵᲁ;
            if (b == 1) {
                r0.ᛶᛴᛵᲁ(r5);
                r0.ᲇᛸᛵᛶ(r5.ᲈᛵᲇᛶ, r5.ᛸᛲᛵᲁ);
            } else if (b == 2) {
                r0.ᛶᛴᛵᲁ(r5);
                int i2 = r5.ᲈᛵᲇᛶ;
                int i3 = r5.ᛸᛲᛵᲁ;
                ᛶᲇᛸᛵ r8 = r0.ᛴᛱᛲᛵ;
                r8.ᛸᛲᲁᲀ(i2, i3, true);
                r8.ᛶᛱᲇᛶ = true;
                r8.ᛱᲀᛲᲀ.ᲇᛲᛲᛳ += i3;
            } else if (b == 4) {
                r0.ᛶᛴᛵᲁ(r5);
                r0.ᛸᛲᛵᲁ(r5.ᲈᛵᲇᛶ, r5.ᛸᛲᛵᲁ, r5.ᲇᛲᛲᛳ);
            } else if (b == 8) {
                r0.ᛶᛴᛵᲁ(r5);
                r0.ᛴᛱᛲᛵ(r5.ᲈᛵᲇᛶ, r5.ᛸᛲᛵᲁ);
            }
        }
        ᛵᛷᛶ(arrayList);
        this.ᛶᛴᛵᲁ = 0;
    }

    public final PorterDuff.Mode ᛸᛳᛱᛷ() {
        ᲈᛲᛶ r0 = (ᲈᛲᛶ) this.ᲇᛸᛵᛶ;
        if (r0 != null) {
            return (PorterDuff.Mode) r0.ᛸᛲᛵᲁ;
        }
        return null;
    }

    public final int ᛸᛴᲈᛳ(int i, int i2) {
        int i3;
        int i4;
        ᛴᛸᛴᛸ r0 = (ᛴᛸᛴᛸ) this.ᲈᛵᲇᛶ;
        ArrayList arrayList = (ArrayList) this.ᛸᛲᛵᲁ;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ᲀᛴᛴᛷ r4 = (ᲀᛴᛴᛷ) arrayList.get(size);
            byte b = r4.ᛶᛴᛵᲁ;
            int i5 = r4.ᲈᛵᲇᛶ;
            if (b == 8) {
                int i6 = r4.ᛸᛲᛵᲁ;
                if (i5 < i6) {
                    i4 = i6;
                    i3 = i5;
                } else {
                    i3 = i6;
                    i4 = i5;
                }
                if (i < i3 || i > i4) {
                    if (i < i5) {
                        if (i2 == 1) {
                            r4.ᲈᛵᲇᛶ = i5 + 1;
                            r4.ᛸᛲᛵᲁ = i6 + 1;
                        } else if (i2 == 2) {
                            r4.ᲈᛵᲇᛶ = i5 - 1;
                            r4.ᛸᛲᛵᲁ = i6 - 1;
                        }
                    }
                } else if (i3 == i5) {
                    if (i2 == 1) {
                        r4.ᛸᛲᛵᲁ = i6 + 1;
                    } else if (i2 == 2) {
                        r4.ᛸᛲᛵᲁ = i6 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        r4.ᲈᛵᲇᛶ = i5 + 1;
                    } else if (i2 == 2) {
                        r4.ᲈᛵᲇᛶ = i5 - 1;
                    }
                    i--;
                }
            } else if (i5 <= i) {
                if (b == 1) {
                    i -= r4.ᛸᛲᛵᲁ;
                } else if (b == 2) {
                    i += r4.ᛸᛲᛵᲁ;
                }
            } else if (i2 == 1) {
                r4.ᲈᛵᲇᛶ = i5 + 1;
            } else if (i2 == 2) {
                r4.ᲈᛵᲇᛶ = i5 - 1;
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ᲀᛴᛴᛷ r1 = (ᲀᛴᛴᛷ) arrayList.get(size2);
            byte b2 = r1.ᛶᛴᛵᲁ;
            int i7 = r1.ᛸᛲᛵᲁ;
            if (b2 == 8) {
                if (i7 == r1.ᲈᛵᲇᛶ || i7 < 0) {
                    arrayList.remove(size2);
                    r1.ᲇᛲᛲᛳ = null;
                    r0.ᲇᛲᛲᛳ(r1);
                }
            } else if (i7 <= 0) {
                arrayList.remove(size2);
                r1.ᲇᛲᛲᛳ = null;
                r0.ᲇᛲᛲᛳ(r1);
            }
        }
        return i;
    }

    public final boolean ᲀᛵᛵᲁ() {
        return ((ArrayList) this.ᲇᛲᛲᛳ).size() > 0;
    }

    public final void ᲁᛱᲇᛳ(int i) {
        ColorStateList colorStateList;
        this.ᛶᛴᛵᲁ = i;
        ᛲᲈᛲᲇ r0 = (ᛲᲈᛲᲇ) this.ᲇᛲᛲᛳ;
        if (r0 != null) {
            Context context = ((View) this.ᲈᛵᲇᛶ).getContext();
            synchronized (r0) {
                colorStateList = r0.ᛶᛴᛵᲁ.ᛲᛲᛸᲈ(context, i);
            }
        } else {
            colorStateList = null;
        }
        ᲁᛵᲀᛵ(colorStateList);
        ᛶᛴᛵᲁ();
    }

    public final void ᲁᛵᲀᛵ(ColorStateList colorStateList) {
        if (colorStateList != null) {
            ᲈᛲᛶ r0 = (ᲈᛲᛶ) this.ᛸᛲᛵᲁ;
            if (r0 == null) {
                r0 = new ᲈᛲᛶ();
                this.ᛸᛲᛵᲁ = r0;
            }
            r0.ᲇᛲᛲᛳ = colorStateList;
            r0.ᲈᛵᲇᛶ = true;
        } else {
            this.ᛸᛲᛵᲁ = null;
        }
        ᛶᛴᛵᲁ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ᲀᛴᛴᛷ ᲁᲈᛳᛸ(Object obj, int i, int i2, int i3) {
        ᲀᛴᛴᛷ r0 = (ᲀᛴᛴᛷ) ((ᛴᛸᛴᛸ) this.ᲈᛵᲇᛶ).ᛶᛴᛵᲁ();
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ = i;
            r0.ᲈᛵᲇᛶ = i2;
            r0.ᛸᛲᛵᲁ = i3;
            r0.ᲇᛲᛲᛳ = obj;
            return r0;
        }
        ᲀᛴᛴᛷ r1 = new ᲀᛴᛴᛷ();
        r1.ᛶᛴᛵᲁ = i;
        r1.ᲈᛵᲇᛶ = i2;
        r1.ᛸᛲᛵᲁ = i3;
        r1.ᲇᛲᛲᛳ = obj;
        return r1;
    }

    public final ColorStateList ᲁᲈᲁᛶ() {
        ᲈᛲᛶ r0 = (ᲈᛲᛶ) this.ᲇᛸᛵᛶ;
        if (r0 != null) {
            return (ColorStateList) r0.ᲇᛲᛲᛳ;
        }
        return null;
    }

    public final void ᲇᛲᛲᛳ() {
        ArrayList arrayList = (ArrayList) this.ᛸᛲᛵᲁ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ᛳᛷᛳᛸ) this.ᲇᛸᛵᛶ).ᛶᛴᛵᲁ((ᲀᛴᛴᛷ) arrayList.get(i));
        }
        ᛵᛷᛶ(arrayList);
        this.ᛶᛴᛵᲁ = 0;
    }

    public final void ᲇᛸᛵᛶ(ᲀᛴᛴᛷ r14) {
        int i;
        ᛴᛸᛴᛸ r0 = (ᛴᛸᛴᛸ) this.ᲈᛵᲇᛶ;
        byte b = r14.ᛶᛴᛵᲁ;
        if (b == 1 || b == 8) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("should not dispatch add or move for pre layout");
            return;
        }
        int i2 = ᛸᛴᲈᛳ(r14.ᲈᛵᲇᛶ, b);
        int i3 = r14.ᲈᛵᲇᛶ;
        byte b2 = r14.ᛶᛴᛵᲁ;
        if (b2 == 2) {
            i = 0;
        } else {
            if (b2 != 4) {
                ᛶᲀᲁᛲ.ᲁᲈᲁᛶ(r14, "op should be remove or update.");
                return;
            }
            i = 1;
        }
        int i4 = 1;
        for (int i5 = 1; i5 < r14.ᛸᛲᛵᲁ; i5++) {
            int i6 = ᛸᛴᲈᛳ((i * i5) + r14.ᲈᛵᲇᛶ, r14.ᛶᛴᛵᲁ);
            byte b3 = r14.ᛶᛴᛵᲁ;
            if (b3 == 2 ? i6 != i2 : !(b3 == 4 && i6 == i2 + 1)) {
                ᲀᛴᛴᛷ r1 = ᲁᲈᛳᛸ(r14.ᲇᛲᛲᛳ, b3, i2, i4);
                ᛴᛱᛲᛵ(r1, i3);
                r1.ᲇᛲᛲᛳ = null;
                r0.ᲇᛲᛲᛳ(r1);
                if (r14.ᛶᛴᛵᲁ == 4) {
                    i3 += i4;
                }
                i4 = 1;
                i2 = i6;
            } else {
                i4++;
            }
        }
        Object obj = r14.ᲇᛲᛲᛳ;
        r14.ᲇᛲᛲᛳ = null;
        r0.ᲇᛲᛲᛳ(r14);
        if (i4 > 0) {
            ᲀᛴᛴᛷ r15 = ᲁᲈᛳᛸ(obj, r14.ᛶᛴᛵᲁ, i2, i4);
            ᛴᛱᛲᛵ(r15, i3);
            r15.ᲇᛲᛲᛳ = null;
            r0.ᲇᛲᛲᛳ(r15);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0197  */
    /* JADX WARN: Code duplicated, block: B:103:0x019b  */
    /* JADX WARN: Code duplicated, block: B:183:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x012f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x0012 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0012 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:74:0x0131  */
    /* JADX WARN: Code duplicated, block: B:75:0x0133  */
    /* JADX WARN: Code duplicated, block: B:77:0x0139  */
    /* JADX WARN: Code duplicated, block: B:80:0x0144  */
    /* JADX WARN: Code duplicated, block: B:83:0x014f  */
    /* JADX WARN: Code duplicated, block: B:86:0x015a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0160  */
    /* JADX WARN: Code duplicated, block: B:88:0x0162  */
    /* JADX WARN: Code duplicated, block: B:90:0x0168  */
    /* JADX WARN: Code duplicated, block: B:93:0x0173  */
    /* JADX WARN: Code duplicated, block: B:96:0x017e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0189  */
    public final void ᲇᲈᛱᛵ() {
        boolean z;
        byte b;
        ᲀᛴᛴᛷ r6;
        int i;
        int i2;
        int i3;
        ᲀᛴᛴᛷ r8;
        boolean z2;
        boolean z3;
        Object obj;
        ᲀᛴᛴᛷ r9;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ᛴᛸᛴᛸ r1 = (ᛴᛸᛴᛸ) this.ᲈᛵᲇᛶ;
        ᛳᛷᛳᛸ r2 = (ᛳᛷᛳᛸ) this.ᲇᛸᛵᛶ;
        ᛶᲀᛸᛱ r3 = (ᛶᲀᛸᛱ) this.ᛴᛱᛲᛵ;
        ArrayList arrayList = (ArrayList) this.ᲇᛲᛲᛳ;
        while (true) {
            int size = arrayList.size() - 1;
            boolean z4 = false;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (((ᲀᛴᛴᛷ) arrayList.get(size)).ᛶᛴᛵᲁ == 8) {
                    if (z4) {
                        break;
                    }
                } else {
                    z4 = true;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i12 = size + 1;
            ᛲᲁᛴᲁ r13 = (ᛲᲁᛴᲁ) r3.ᛲᛲᛸᲈ;
            ᛴᛸᛴᛸ r14 = (ᛴᛸᛴᛸ) r13.ᲈᛵᲇᛶ;
            ᲀᛴᛴᛷ r15 = (ᲀᛴᛴᛷ) arrayList.get(size);
            ᲀᛴᛴᛷ r7 = (ᲀᛴᛴᛷ) arrayList.get(i12);
            byte b2 = r7.ᛶᛴᛵᲁ;
            if (b2 == 1) {
                int i13 = r15.ᛸᛲᛵᲁ;
                int i14 = r7.ᲈᛵᲇᛶ;
                int i15 = i13 < i14 ? -1 : 0;
                int i16 = r15.ᲈᛵᲇᛶ;
                if (i16 < i14) {
                    i15++;
                } else {
                    r15.ᲈᛵᲇᛶ = i16 + r7.ᛸᛲᛵᲁ;
                }
                int i17 = r7.ᲈᛵᲇᛶ;
                if (i17 <= i13) {
                    r15.ᛸᛲᛵᲁ = i13 + r7.ᛸᛲᛵᲁ;
                }
                r7.ᲈᛵᲇᛶ = i17 + i15;
                arrayList.set(size, r7);
                arrayList.set(i12, r15);
            } else if (b2 == 2) {
                int i18 = r15.ᲈᛵᲇᛶ;
                int i19 = r15.ᛸᛲᛵᲁ;
                int i20 = r7.ᲈᛵᲇᛶ;
                if (i18 < i19) {
                    if (i20 == i18 && r7.ᛸᛲᛵᲁ == i19 - i18) {
                        z2 = false;
                        z3 = true;
                    } else {
                        z2 = false;
                        z3 = false;
                    }
                } else if (i20 == i19 + 1 && r7.ᛸᛲᛵᲁ == i18 - i19) {
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = true;
                    z3 = false;
                }
                if (i19 < i20) {
                    i20--;
                    r7.ᲈᛵᲇᛶ = i20;
                } else {
                    int i21 = r7.ᛸᛲᛵᲁ;
                    if (i19 < i20 + i21) {
                        r7.ᛸᛲᛵᲁ = i21 - 1;
                        r15.ᛶᛴᛵᲁ = (byte) 2;
                        r15.ᛸᛲᛵᲁ = 1;
                        if (r7.ᛸᛲᛵᲁ == 0) {
                            arrayList.remove(i12);
                            r7.ᲇᛲᛲᛳ = null;
                            r14.ᲇᛲᛲᛳ(r7);
                        }
                    }
                }
                int i22 = r15.ᲈᛵᲇᛶ;
                if (i22 <= i20) {
                    r7.ᲈᛵᲇᛶ = i20 + 1;
                } else {
                    int i23 = i20 + r7.ᛸᛲᛵᲁ;
                    if (i22 < i23) {
                        obj = null;
                        ᲀᛴᛴᛷ r18 = r13.ᲁᲈᛳᛸ(null, 2, i22 + 1, i23 - i22);
                        r7.ᛸᛲᛵᲁ = r15.ᲈᛵᲇᛶ - r7.ᲈᛵᲇᛶ;
                        r9 = r18;
                    }
                    if (z3) {
                        arrayList.set(size, r7);
                        arrayList.remove(i12);
                        r15.ᲇᛲᛲᛳ = obj;
                        r14.ᲇᛲᛲᛳ(r15);
                    } else {
                        if (z2) {
                            if (r9 != null) {
                                i10 = r15.ᲈᛵᲇᛶ;
                                if (i10 > r9.ᲈᛵᲇᛶ) {
                                    r15.ᲈᛵᲇᛶ = i10 - r9.ᛸᛲᛵᲁ;
                                }
                                i11 = r15.ᛸᛲᛵᲁ;
                                if (i11 > r9.ᲈᛵᲇᛶ) {
                                    r15.ᛸᛲᛵᲁ = i11 - r9.ᛸᛲᛵᲁ;
                                }
                            }
                            i8 = r15.ᲈᛵᲇᛶ;
                            if (i8 > r7.ᲈᛵᲇᛶ) {
                                r15.ᲈᛵᲇᛶ = i8 - r7.ᛸᛲᛵᲁ;
                            }
                            i9 = r15.ᛸᛲᛵᲁ;
                            if (i9 > r7.ᲈᛵᲇᛶ) {
                                r15.ᛸᛲᛵᲁ = i9 - r7.ᛸᛲᛵᲁ;
                            }
                        } else {
                            if (r9 != null) {
                                i6 = r15.ᲈᛵᲇᛶ;
                                if (i6 >= r9.ᲈᛵᲇᛶ) {
                                    r15.ᲈᛵᲇᛶ = i6 - r9.ᛸᛲᛵᲁ;
                                }
                                i7 = r15.ᛸᛲᛵᲁ;
                                if (i7 >= r9.ᲈᛵᲇᛶ) {
                                    r15.ᛸᛲᛵᲁ = i7 - r9.ᛸᛲᛵᲁ;
                                }
                            }
                            i4 = r15.ᲈᛵᲇᛶ;
                            if (i4 >= r7.ᲈᛵᲇᛶ) {
                                r15.ᲈᛵᲇᛶ = i4 - r7.ᛸᛲᛵᲁ;
                            }
                            i5 = r15.ᛸᛲᛵᲁ;
                            if (i5 >= r7.ᲈᛵᲇᛶ) {
                                r15.ᛸᛲᛵᲁ = i5 - r7.ᛸᛲᛵᲁ;
                            }
                        }
                        arrayList.set(size, r7);
                        if (r15.ᲈᛵᲇᛶ != r15.ᛸᛲᛵᲁ) {
                            arrayList.set(i12, r15);
                        } else {
                            arrayList.remove(i12);
                        }
                        if (r9 != null) {
                            arrayList.add(size, r9);
                        }
                    }
                }
                obj = null;
                r9 = null;
                if (z3) {
                    arrayList.set(size, r7);
                    arrayList.remove(i12);
                    r15.ᲇᛲᛲᛳ = obj;
                    r14.ᲇᛲᛲᛳ(r15);
                } else {
                    if (z2) {
                        if (r9 != null) {
                            i10 = r15.ᲈᛵᲇᛶ;
                            if (i10 > r9.ᲈᛵᲇᛶ) {
                                r15.ᲈᛵᲇᛶ = i10 - r9.ᛸᛲᛵᲁ;
                            }
                            i11 = r15.ᛸᛲᛵᲁ;
                            if (i11 > r9.ᲈᛵᲇᛶ) {
                                r15.ᛸᛲᛵᲁ = i11 - r9.ᛸᛲᛵᲁ;
                            }
                        }
                        i8 = r15.ᲈᛵᲇᛶ;
                        if (i8 > r7.ᲈᛵᲇᛶ) {
                            r15.ᲈᛵᲇᛶ = i8 - r7.ᛸᛲᛵᲁ;
                        }
                        i9 = r15.ᛸᛲᛵᲁ;
                        if (i9 > r7.ᲈᛵᲇᛶ) {
                            r15.ᛸᛲᛵᲁ = i9 - r7.ᛸᛲᛵᲁ;
                        }
                    } else {
                        if (r9 != null) {
                            i6 = r15.ᲈᛵᲇᛶ;
                            if (i6 >= r9.ᲈᛵᲇᛶ) {
                                r15.ᲈᛵᲇᛶ = i6 - r9.ᛸᛲᛵᲁ;
                            }
                            i7 = r15.ᛸᛲᛵᲁ;
                            if (i7 >= r9.ᲈᛵᲇᛶ) {
                                r15.ᛸᛲᛵᲁ = i7 - r9.ᛸᛲᛵᲁ;
                            }
                        }
                        i4 = r15.ᲈᛵᲇᛶ;
                        if (i4 >= r7.ᲈᛵᲇᛶ) {
                            r15.ᲈᛵᲇᛶ = i4 - r7.ᛸᛲᛵᲁ;
                        }
                        i5 = r15.ᛸᛲᛵᲁ;
                        if (i5 >= r7.ᲈᛵᲇᛶ) {
                            r15.ᛸᛲᛵᲁ = i5 - r7.ᛸᛲᛵᲁ;
                        }
                    }
                    arrayList.set(size, r7);
                    if (r15.ᲈᛵᲇᛶ != r15.ᛸᛲᛵᲁ) {
                        arrayList.set(i12, r15);
                    } else {
                        arrayList.remove(i12);
                    }
                    if (r9 != null) {
                        arrayList.add(size, r9);
                    }
                }
            } else if (b2 == 4) {
                int i24 = r15.ᛸᛲᛵᲁ;
                int i25 = r7.ᲈᛵᲇᛶ;
                if (i24 < i25) {
                    r7.ᲈᛵᲇᛶ = i25 - 1;
                } else {
                    int i26 = r7.ᛸᛲᛵᲁ;
                    if (i24 < i25 + i26) {
                        r7.ᛸᛲᛵᲁ = i26 - 1;
                        r6 = r13.ᲁᲈᛳᛸ(r7.ᲇᛲᛲᛳ, 4, r15.ᲈᛵᲇᛶ, 1);
                    }
                    i = r15.ᲈᛵᲇᛶ;
                    i2 = r7.ᲈᛵᲇᛶ;
                    if (i <= i2) {
                        r7.ᲈᛵᲇᛶ = i2 + 1;
                    } else {
                        i3 = i2 + r7.ᛸᛲᛵᲁ;
                        if (i < i3) {
                            int i27 = i3 - i;
                            r8 = r13.ᲁᲈᛳᛸ(r7.ᲇᛲᛲᛳ, 4, i + 1, i27);
                            r7.ᛸᛲᛵᲁ -= i27;
                        }
                        arrayList.set(i12, r15);
                        if (r7.ᛸᛲᛵᲁ > 0) {
                            arrayList.set(size, r7);
                        } else {
                            arrayList.remove(size);
                            r7.ᲇᛲᛲᛳ = null;
                            r14.ᲇᛲᛲᛳ(r7);
                        }
                        if (r6 != null) {
                            arrayList.add(size, r6);
                        }
                        if (r8 != null) {
                            arrayList.add(size, r8);
                        }
                    }
                    r8 = null;
                    arrayList.set(i12, r15);
                    if (r7.ᛸᛲᛵᲁ > 0) {
                        arrayList.set(size, r7);
                    } else {
                        arrayList.remove(size);
                        r7.ᲇᛲᛲᛳ = null;
                        r14.ᲇᛲᛲᛳ(r7);
                    }
                    if (r6 != null) {
                        arrayList.add(size, r6);
                    }
                    if (r8 != null) {
                        arrayList.add(size, r8);
                    }
                }
                r6 = null;
                i = r15.ᲈᛵᲇᛶ;
                i2 = r7.ᲈᛵᲇᛶ;
                if (i <= i2) {
                    r7.ᲈᛵᲇᛶ = i2 + 1;
                } else {
                    i3 = i2 + r7.ᛸᛲᛵᲁ;
                    if (i < i3) {
                        int i28 = i3 - i;
                        r8 = r13.ᲁᲈᛳᛸ(r7.ᲇᛲᛲᛳ, 4, i + 1, i28);
                        r7.ᛸᛲᛵᲁ -= i28;
                    }
                    arrayList.set(i12, r15);
                    if (r7.ᛸᛲᛵᲁ > 0) {
                        arrayList.set(size, r7);
                    } else {
                        arrayList.remove(size);
                        r7.ᲇᛲᛲᛳ = null;
                        r14.ᲇᛲᛲᛳ(r7);
                    }
                    if (r6 != null) {
                        arrayList.add(size, r6);
                    }
                    if (r8 != null) {
                        arrayList.add(size, r8);
                    }
                }
                r8 = null;
                arrayList.set(i12, r15);
                if (r7.ᛸᛲᛵᲁ > 0) {
                    arrayList.set(size, r7);
                } else {
                    arrayList.remove(size);
                    r7.ᲇᛲᛲᛳ = null;
                    r14.ᲇᛲᛲᛳ(r7);
                }
                if (r6 != null) {
                    arrayList.add(size, r6);
                }
                if (r8 != null) {
                    arrayList.add(size, r8);
                }
            }
        }
        int size2 = arrayList.size();
        for (int i29 = 0; i29 < size2; i29++) {
            ᲀᛴᛴᛷ r10 = (ᲀᛴᛴᛷ) arrayList.get(i29);
            byte b3 = r10.ᛶᛴᛵᲁ;
            if (b3 == 1) {
                ᛲᛴᲁᛷ(r10);
            } else if (b3 == 2) {
                int i30 = r10.ᲈᛵᲇᛶ;
                int i31 = r10.ᛸᛲᛵᲁ + i30;
                int i32 = i30;
                int i33 = 0;
                byte b4 = -1;
                while (i32 < i31) {
                    if (r2.ᲈᛵᲇᛶ(i32) != null || ᲈᛵᲇᛶ(i32)) {
                        if (b4 == 0) {
                            ᲇᛸᛵᛶ(ᲁᲈᛳᛸ(null, 2, i30, i33));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 1;
                    } else {
                        if (b4 == 1) {
                            ᛲᛴᲁᛷ(ᲁᲈᛳᛸ(null, 2, i30, i33));
                            z = true;
                        } else {
                            z = false;
                        }
                        b = 0;
                    }
                    if (z) {
                        i32 -= i33;
                        i31 -= i33;
                        i33 = 1;
                    } else {
                        i33++;
                    }
                    i32++;
                    b4 = b;
                }
                if (i33 != r10.ᛸᛲᛵᲁ) {
                    r10.ᲇᛲᛲᛳ = null;
                    r1.ᲇᛲᛲᛳ(r10);
                    r10 = ᲁᲈᛳᛸ(null, 2, i30, i33);
                }
                if (b4 == 0) {
                    ᲇᛸᛵᛶ(r10);
                } else {
                    ᛲᛴᲁᛷ(r10);
                }
            } else if (b3 == 4) {
                int i34 = r10.ᲈᛵᲇᛶ;
                int i35 = r10.ᛸᛲᛵᲁ + i34;
                int i36 = i34;
                int i37 = 0;
                byte b5 = -1;
                while (i34 < i35) {
                    if (r2.ᲈᛵᲇᛶ(i34) != null || ᲈᛵᲇᛶ(i34)) {
                        if (b5 == 0) {
                            ᲇᛸᛵᛶ(ᲁᲈᛳᛸ(r10.ᲇᛲᛲᛳ, 4, i36, i37));
                            i36 = i34;
                            i37 = 0;
                        }
                        b5 = 1;
                    } else {
                        if (b5 == 1) {
                            ᛲᛴᲁᛷ(ᲁᲈᛳᛸ(r10.ᲇᛲᛲᛳ, 4, i36, i37));
                            i36 = i34;
                            i37 = 0;
                        }
                        b5 = 0;
                    }
                    i37++;
                    i34++;
                }
                if (i37 != r10.ᛸᛲᛵᲁ) {
                    Object obj2 = r10.ᲇᛲᛲᛳ;
                    r10.ᲇᛲᛲᛳ = null;
                    r1.ᲇᛲᛲᛳ(r10);
                    r10 = ᲁᲈᛳᛸ(obj2, 4, i36, i37);
                }
                if (b5 == 0) {
                    ᲇᛸᛵᛶ(r10);
                } else {
                    ᛲᛴᲁᛷ(r10);
                }
            } else if (b3 == 8) {
                ᛲᛴᲁᛷ(r10);
            }
        }
        arrayList.clear();
    }

    public final boolean ᲈᛵᲇᛶ(int i) {
        ArrayList arrayList = (ArrayList) this.ᛸᛲᛵᲁ;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ᲀᛴᛴᛷ r4 = (ᲀᛴᛴᛷ) arrayList.get(i2);
            byte b = r4.ᛶᛴᛵᲁ;
            if (b != 8) {
                if (b == 1) {
                    int i3 = r4.ᲈᛵᲇᛶ;
                    int i4 = r4.ᛸᛲᛵᲁ + i3;
                    while (i3 < i4) {
                        if (ᛲᛲᛸᲈ(i3, i2 + 1) == i) {
                            return true;
                        }
                        i3++;
                    }
                } else {
                    continue;
                }
            } else {
                if (ᛲᛲᛸᲈ(r4.ᛸᛲᛵᲁ, i2 + 1) == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void ᲈᛶᛱᛳ(ColorStateList colorStateList) {
        ᲈᛲᛶ r0 = (ᲈᛲᛶ) this.ᲇᛸᛵᛶ;
        if (r0 == null) {
            r0 = new ᲈᛲᛶ();
            this.ᲇᛸᛵᛶ = r0;
        }
        r0.ᲇᛲᛲᛳ = colorStateList;
        r0.ᲈᛵᲇᛶ = true;
        ᛶᛴᛵᲁ();
    }

    public ᛲᲁᛴᲁ(ᲇᲈᲁᛱ r1, ᲇᲈᲁᛱ r2, ᲇᲈᲁᛱ r3, int i, String str) {
        this.ᲈᛵᲇᛶ = r1;
        this.ᲇᛲᛲᛳ = r2;
        this.ᛸᛲᛵᲁ = r3;
        this.ᛶᛴᛵᲁ = i;
        this.ᲇᛸᛵᛶ = str;
    }

    public ᛲᲁᛴᲁ(ᛲᲁᛴᲁ r8, ᲇᲈᲁᛱ r9, ᲇᲈᲁᛱ r10) {
        this(r9, r10, (ᲇᲈᲁᛱ) r8.ᛸᛲᛵᲁ, r8.ᛶᛴᛵᲁ, (String) r8.ᲇᛸᛵᛶ);
        this.ᛴᛱᛲᛵ = (ᛲᲁᛴᲁ) r8.ᛴᛱᛲᛵ;
    }

    public ᛲᲁᛴᲁ(View view) {
        this.ᛶᛴᛵᲁ = -1;
        this.ᲈᛵᲇᛶ = view;
        this.ᲇᛲᛲᛳ = ᛲᲈᛲᲇ.ᛶᛴᛵᲁ();
    }
}

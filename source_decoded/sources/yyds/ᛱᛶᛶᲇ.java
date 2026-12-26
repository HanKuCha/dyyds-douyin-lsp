package yyds;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛶᛶᲇ {
    public static ᛱᛶᛶᲇ ᛲᛲᛸᲈ;
    public static final PorterDuff.Mode ᛴᛱᛲᛵ = PorterDuff.Mode.SRC_IN;
    public static final ᛷᲁᛵᛶ ᲁᲈᲁᛶ = new ᛷᲁᛵᛶ(6);
    public WeakHashMap ᛶᛴᛵᲁ;
    public boolean ᛸᛲᛵᲁ;
    public TypedValue ᲇᛲᛲᛳ;
    public ᲈᲇᛱᲁ ᲇᛸᛵᛶ;
    public final WeakHashMap ᲈᛵᲇᛶ = new WeakHashMap(0);

    public static synchronized PorterDuffColorFilter ᛴᛱᛲᛵ(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        ᛷᲁᛵᛶ r1 = ᲁᲈᲁᛶ;
        r1.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) r1.ᲈᛵᲇᛶ(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public static void ᛸᛳᛱᛷ(Drawable drawable, ᲈᛲᛶ r5, int[] iArr) {
        ColorStateList colorStateList;
        int[] state = drawable.getState();
        int[] iArr2 = ᲀᛸᛳᛸ.ᛶᛴᛵᲁ;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (r5.ᲈᛵᲇᛶ) {
            colorStateList = (ColorStateList) r5.ᲇᛲᛲᛳ;
        } else {
            if (!r5.ᛶᛴᛵᲁ) {
                drawable.clearColorFilter();
                return;
            }
            colorStateList = null;
        }
        PorterDuff.Mode mode = r5.ᛶᛴᛵᲁ ? (PorterDuff.Mode) r5.ᛸᛲᛵᲁ : ᛴᛱᛲᛵ;
        if (colorStateList != null && mode != null) {
            porterDuffColorFilter = ᛴᛱᛲᛵ(colorStateList.getColorForState(iArr, 0), mode);
        }
        drawable.setColorFilter(porterDuffColorFilter);
    }

    public static synchronized ᛱᛶᛶᲇ ᲇᛲᛲᛳ() {
        ᛱᛶᛶᲇ r1;
        r1 = ᛲᛲᛸᲈ;
        if (r1 == null) {
            r1 = new ᛱᛶᛶᲇ();
            ᛲᛲᛸᲈ = r1;
        }
        return r1;
    }

    public final synchronized ColorStateList ᛲᛲᛸᲈ(Context context, int i) {
        ColorStateList colorStateList;
        ᛶᛸᛷᲈ r0;
        WeakHashMap weakHashMap = this.ᛶᛴᛵᲁ;
        colorStateList = (weakHashMap == null || (r0 = (ᛶᛸᛷᲈ) weakHashMap.get(context)) == null) ? null : (ColorStateList) ᛲᲈᛴᛵ.ᛴᛱᛲᛵ(r0, i);
        if (colorStateList == null) {
            ᲈᲇᛱᲁ r1 = this.ᲇᛸᛵᛶ;
            ColorStateList colorStateList2 = r1 != null ? r1.ᛸᛲᛵᲁ(context, i) : null;
            if (colorStateList2 != null) {
                ᛶᛴᛵᲁ(context, i, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    public final void ᛶᛴᛵᲁ(Context context, int i, ColorStateList colorStateList) {
        WeakHashMap weakHashMap = this.ᛶᛴᛵᲁ;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            this.ᛶᛴᛵᲁ = weakHashMap;
        }
        ᛶᛸᛷᲈ r0 = (ᛶᛸᛷᲈ) weakHashMap.get(context);
        if (r0 == null) {
            r0 = new ᛶᛸᛷᲈ(0);
            this.ᛶᛴᛵᲁ.put(context, r0);
        }
        int i2 = r0.ᲁᲈᲁᛶ;
        if (i2 != 0 && i <= r0.ᛴᛱᛲᛵ[i2 - 1]) {
            r0.ᲈᛵᲇᛶ(i, colorStateList);
            return;
        }
        if (i2 >= r0.ᛴᛱᛲᛵ.length) {
            int i3 = (i2 + 1) << 2;
            for (int i4 = 4; i4 < 32; i4++) {
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
            }
            int i6 = i3 / 4;
            r0.ᛴᛱᛲᛵ = Arrays.copyOf(r0.ᛴᛱᛲᛵ, i6);
            r0.ᛲᛲᛸᲈ = Arrays.copyOf(r0.ᛲᛲᛸᲈ, i6);
        }
        r0.ᛴᛱᛲᛵ[i2] = i;
        r0.ᛲᛲᛸᲈ[i2] = colorStateList;
        r0.ᲁᲈᲁᛶ = i2 + 1;
    }

    public final synchronized Drawable ᛸᛲᛵᲁ(Context context, int i) {
        return ᲇᛸᛵᛶ(context, i, false);
    }

    public final Drawable ᲁᲈᲁᛶ(Context context, int i, boolean z, Drawable drawable) {
        boolean z2;
        int i2;
        PorterDuffColorFilter porterDuffColorFilter;
        ColorStateList colorStateList = ᛲᛲᛸᲈ(context, i);
        PorterDuff.Mode mode = null;
        if (colorStateList != null) {
            int[] iArr = ᲀᛸᛳᛸ.ᛶᛴᛵᲁ;
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setTintList(colorStateList);
            if (this.ᲇᛸᛵᛶ != null && i == 1711800391) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate.setTintMode(mode);
            }
            return drawableMutate;
        }
        int i3 = 1711538362;
        if (this.ᲇᛸᛵᛶ != null) {
            if (i == 1711800386) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i4 = ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, 1711538362);
                PorterDuff.Mode mode2 = ᛲᲈᛲᲇ.ᲈᛵᲇᛶ;
                ᲈᲇᛱᲁ.ᛲᛲᛸᲈ(drawableFindDrawableByLayerId, i4, mode2);
                ᲈᲇᛱᲁ.ᛲᛲᛸᲈ(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, 1711538362), mode2);
                ᲈᲇᛱᲁ.ᛲᛲᛸᲈ(layerDrawable.findDrawableByLayerId(R.id.progress), ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, 1711538360), mode2);
                return drawable;
            }
            if (i == 1711800377 || i == 1711800376 || i == 1711800378) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.background);
                int i5 = ᛱᛶᲇᲇ.ᲈᛵᲇᛶ(context, 1711538362);
                PorterDuff.Mode mode3 = ᛲᲈᛲᲇ.ᲈᛵᲇᛶ;
                ᲈᲇᛱᲁ.ᛲᛲᛸᲈ(drawableFindDrawableByLayerId2, i5, mode3);
                ᲈᲇᛱᲁ.ᛲᛲᛸᲈ(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, 1711538360), mode3);
                ᲈᲇᛱᲁ.ᛲᛲᛸᲈ(layerDrawable2.findDrawableByLayerId(R.id.progress), ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, 1711538360), mode3);
                return drawable;
            }
        }
        ᲈᲇᛱᲁ r8 = this.ᲇᛸᛵᛶ;
        boolean z3 = false;
        if (r8 != null) {
            PorterDuff.Mode mode4 = ᛲᲈᛲᲇ.ᲈᛵᲇᛶ;
            if (ᲈᲇᛱᲁ.ᛶᛴᛵᲁ((int[]) r8.ᛲᛲᛸᲈ, i)) {
                z2 = true;
                i2 = -1;
            } else {
                if (ᲈᲇᛱᲁ.ᛶᛴᛵᲁ((int[]) r8.ᛸᛳᛱᛷ, i)) {
                    i3 = 1711538360;
                } else {
                    boolean z4 = ᲈᲇᛱᲁ.ᛶᛴᛵᲁ((int[]) r8.ᲀᛵᛵᲁ, i);
                    i3 = R.attr.colorBackground;
                    if (z4) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == 1711800363) {
                        i3 = R.attr.colorForeground;
                        i2 = 41;
                        z2 = true;
                    } else {
                        if (i != 1711800345) {
                            z2 = false;
                            i3 = 0;
                        }
                        i2 = -1;
                    }
                }
                z2 = true;
                i2 = -1;
            }
            if (z2) {
                int[] iArr2 = ᲀᛸᛳᛸ.ᛶᛴᛵᲁ;
                Drawable drawableMutate2 = drawable.mutate();
                int i6 = ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, i3);
                synchronized (ᛲᲈᛲᲇ.class) {
                    porterDuffColorFilter = ᛴᛱᛲᛵ(i6, mode4);
                }
                drawableMutate2.setColorFilter(porterDuffColorFilter);
                if (i2 != -1) {
                    drawableMutate2.setAlpha(i2);
                }
                z3 = true;
            }
        }
        if (z3 || !z) {
            return drawable;
        }
        return null;
    }

    public final synchronized Drawable ᲇᛸᛵᛶ(Context context, int i, boolean z) {
        Drawable drawable;
        if (!this.ᛸᛲᛵᲁ) {
            this.ᛸᛲᛵᲁ = true;
            Drawable drawable2 = ᛸᛲᛵᲁ(context, 1711800404);
            if (drawable2 == null || !"android.graphics.drawable.VectorDrawable".equals(drawable2.getClass().getName())) {
                this.ᛸᛲᛵᲁ = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        drawable = ᲈᛵᲇᛶ(context, i);
        if (drawable == null) {
            drawable = context.getDrawable(i);
        }
        if (drawable != null) {
            drawable = ᲁᲈᲁᛶ(context, i, z, drawable);
        }
        if (drawable != null) {
            ᲀᛸᛳᛸ.ᛶᛴᛵᲁ(drawable);
        }
        return drawable;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    public final Drawable ᲈᛵᲇᛶ(Context context, int i) {
        Object obj;
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        LayerDrawable layerDrawable;
        TypedValue typedValue = this.ᲇᛲᛲᛳ;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.ᲇᛲᛲᛳ = typedValue;
        }
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            ᛴᛳᛵᛵ r3 = (ᛴᛳᛵᛵ) this.ᲈᛵᲇᛶ.get(context);
            obj = null;
            if (r3 != null && (weakReference = (WeakReference) r3.ᲈᛵᲇᛶ(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    r3.ᲇᛸᛵᛶ(j);
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.ᲇᛸᛵᛶ == null) {
            layerDrawable = null;
        } else if (i == 1711800342) {
            layerDrawable = new LayerDrawable(new Drawable[]{ᛸᛲᛵᲁ(context, 1711800341), ᛸᛲᛵᲁ(context, 1711800343)});
        } else if (i == 1711800377) {
            layerDrawable = ᲈᲇᛱᲁ.ᲇᛲᛲᛳ(this, context, 1711734843);
        } else if (i == 1711800376) {
            layerDrawable = ᲈᲇᛱᲁ.ᲇᛲᛲᛳ(this, context, 1711734844);
        } else if (i == 1711800378) {
            layerDrawable = ᲈᲇᛱᲁ.ᲇᛲᛲᛳ(this, context, 1711734845);
        } else {
            layerDrawable = null;
        }
        if (layerDrawable == null) {
            return layerDrawable;
        }
        layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
            if (constantState2 == null) {
                return layerDrawable;
            }
            ᛴᛳᛵᛵ r4 = (ᛴᛳᛵᛵ) this.ᲈᛵᲇᛶ.get(context);
            if (r4 == null) {
                r4 = new ᛴᛳᛵᛵ(obj);
                this.ᲈᛵᲇᛶ.put(context, r4);
            }
            r4.ᛸᛲᛵᲁ(j, new WeakReference(constantState2));
            return layerDrawable;
        }
    }
}

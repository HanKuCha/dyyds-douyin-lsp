package yyds;

import android.R;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.CustomCardView;
import com.android.app.CustomRecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲇᛱᲁ implements ᛷᛵᲇᛴ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public Object ᛷᲈᛸᲀ;
    public Object ᛸᛳᛱᛷ;
    public Object ᲀᛵᛵᲁ;
    public Object ᲁᲈᛳᛸ;
    public final Object ᲁᲈᲁᛶ;

    public ᲈᲇᛱᲁ(byte b) {
        this.ᛴᛱᛲᛵ = b;
        switch (b) {
            case 1:
                this.ᛲᛲᛸᲈ = new AtomicBoolean(false);
                this.ᲁᲈᲁᛶ = new CountDownLatch(1);
                this.ᲁᲈᛳᛸ = "PublicSuffixDatabase.list";
                break;
            default:
                this.ᛲᛲᛸᲈ = new int[]{1711800402, 1711800400, 1711800326};
                this.ᲁᲈᲁᛶ = new int[]{1711800350, 1711800385, 1711800357, 1711800352, 1711800353, 1711800356, 1711800355};
                this.ᛸᛳᛱᛷ = new int[]{1711800399, 1711800401, 1711800343, 1711800395, 1711800396, 1711800397, 1711800398};
                this.ᲀᛵᛵᲁ = new int[]{1711800375, 1711800341, 1711800374};
                this.ᛷᲈᛸᲀ = new int[]{1711800393, 1711800403};
                this.ᲁᲈᛳᛸ = new int[]{1711800329, 1711800335, 1711800330, 1711800336};
                break;
        }
    }

    public static void ᛲᛲᛸᲈ(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        int[] iArr = ᲀᛸᛳᛸ.ᛶᛴᛵᲁ;
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = ᛲᲈᛲᲇ.ᲈᛵᲇᛶ;
        }
        PorterDuff.Mode mode2 = ᛲᲈᛲᲇ.ᲈᛵᲇᛶ;
        synchronized (ᛲᲈᛲᲇ.class) {
            porterDuffColorFilter = ᛱᛶᛶᲇ.ᛴᛱᛲᛵ(i, mode);
        }
        drawableMutate.setColorFilter(porterDuffColorFilter);
    }

    public static boolean ᛶᛴᛵᲁ(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static LayerDrawable ᲇᛲᛲᛳ(ᛱᛶᛶᲇ r4, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawable = r4.ᛸᛲᛵᲁ(context, 1711800389);
        Drawable drawable2 = r4.ᛸᛲᛵᲁ(context, 1711800390);
        if ((drawable instanceof BitmapDrawable) && drawable.getIntrinsicWidth() == dimensionPixelSize && drawable.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawable;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawable.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawable2 instanceof BitmapDrawable) && drawable2.getIntrinsicWidth() == dimensionPixelSize && drawable2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawable2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawable2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawable2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, R.id.background);
        layerDrawable.setId(1, R.id.secondaryProgress);
        layerDrawable.setId(2, R.id.progress);
        return layerDrawable;
    }

    public static ColorStateList ᲈᛵᲇᛶ(Context context, int i) {
        int i2 = ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, 1711538361);
        int i3 = ᛱᛶᲇᲇ.ᲈᛵᲇᛶ(context, 1711538359);
        int[] iArr = ᛱᛶᲇᲇ.ᲈᛵᲇᛶ;
        int[] iArr2 = ᛱᛶᲇᲇ.ᛸᛲᛵᲁ;
        int i4 = ᛶᛸᛴᲇ.ᲈᛵᲇᛶ(i2, i);
        return new ColorStateList(new int[][]{iArr, iArr2, ᛱᛶᲇᲇ.ᲇᛲᛲᛳ, ᛱᛶᲇᲇ.ᛴᛱᛲᛵ}, new int[]{i3, i4, ᛶᛸᛴᲇ.ᲈᛵᲇᛶ(i2, i), i});
    }

    @Override // yyds.ᛷᛵᲇᛴ
    public final View getRoot() {
        switch (this.ᛴᛱᛲᛵ) {
            case 2:
                return (LinearLayout) this.ᛲᛲᛸᲈ;
            case 3:
                return (LinearLayout) this.ᛲᛲᛸᲈ;
            case 4:
                return (LinearLayout) this.ᛲᛲᛸᲈ;
            case 5:
                return (LinearLayout) this.ᛲᛲᛸᲈ;
            default:
                return (CustomCardView) this.ᛲᛲᛸᲈ;
        }
    }

    public final void ᛴᛱᛲᛵ() {
        try {
            ᲁᛴᛸᛳ r1 = new ᲁᛴᛸᛳ(ᲇᛸᛵᛶ());
            try {
                ᲈᲇᛱᲈ r0 = r1.ᲇᛸᛵᛶ(r1.ᛴᛱᛲᛵ());
                ᲈᲇᛱᲈ r2 = r1.ᲇᛸᛵᛶ(r1.ᛴᛱᛲᛵ());
                r1.close();
                synchronized (this) {
                    this.ᛸᛳᛱᛷ = r0;
                    this.ᲀᛵᛵᲁ = r2;
                }
                ((CountDownLatch) this.ᲁᲈᲁᛶ).countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    ᲀᛵᛴᛶ.ᛷᲈᛸᲀ(r1, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            ((CountDownLatch) this.ᲁᲈᲁᛶ).countDown();
            throw th3;
        }
    }

    public final ColorStateList ᛸᛲᛵᲁ(Context context, int i) {
        if (i == 1711800346) {
            return ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(context, 1711669269);
        }
        if (i == 1711800392) {
            return ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(context, 1711669272);
        }
        if (i != 1711800391) {
            if (i == 1711800334) {
                return ᲈᛵᲇᛶ(context, ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, 1711538359));
            }
            if (i == 1711800328) {
                return ᲈᛵᲇᛶ(context, 0);
            }
            if (i == 1711800333) {
                return ᲈᛵᲇᛶ(context, ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, 1711538357));
            }
            if (i == 1711800387 || i == 1711800388) {
                return ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(context, 1711669271);
            }
            if (ᛶᛴᛵᲁ((int[]) this.ᲁᲈᲁᛶ, i)) {
                return ᛱᛶᲇᲇ.ᛸᛲᛵᲁ(context, 1711538362);
            }
            if (ᛶᛴᛵᲁ((int[]) this.ᛷᲈᛸᲀ, i)) {
                return ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(context, 1711669268);
            }
            if (ᛶᛴᛵᲁ((int[]) this.ᲁᲈᛳᛸ, i)) {
                return ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(context, 1711669267);
            }
            if (i == 1711800384) {
                return ᛸᲁᛴᛵ.ᛶᛲᲁᲀ(context, 1711669270);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateList = ᛱᛶᲇᲇ.ᛸᛲᛵᲁ(context, 1711538367);
        if (colorStateList == null || !colorStateList.isStateful()) {
            iArr[0] = ᛱᛶᲇᲇ.ᲈᛵᲇᛶ;
            iArr2[0] = ᛱᛶᲇᲇ.ᲈᛵᲇᛶ(context, 1711538367);
            iArr[1] = ᛱᛶᲇᲇ.ᲇᛸᛵᛶ;
            iArr2[1] = ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, 1711538360);
            iArr[2] = ᛱᛶᲇᲇ.ᛴᛱᛲᛵ;
            iArr2[2] = ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, 1711538367);
        } else {
            int[] iArr3 = ᛱᛶᲇᲇ.ᲈᛵᲇᛶ;
            iArr[0] = iArr3;
            iArr2[0] = colorStateList.getColorForState(iArr3, 0);
            iArr[1] = ᛱᛶᲇᲇ.ᲇᛸᛵᛶ;
            iArr2[1] = ᛱᛶᲇᲇ.ᲇᛲᛲᛳ(context, 1711538360);
            iArr[2] = ᛱᛶᲇᲇ.ᛴᛱᛲᛵ;
            iArr2[2] = colorStateList.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public final void ᲁᲈᲁᛶ(ᛶᲇᛳᲈ r3) {
        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r3, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        ᛶᛱᛱᛸ.ᛷᲈᛸᲀ(r3, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) ((ᛵᛴᛸᛴ) this.ᲁᲈᲁᛶ).ᲈᛵᲇᛶ) + "')");
    }

    public final ᛷᛶᲇᛸ ᲇᛸᛵᛶ() throws IOException {
        ᛴᛸᲈᲀ r0 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
        ᛴᛸᲈᲀ r1 = ᲀᛲᲁᲈ.ᛶᛴᛵᲁ;
        if (r1 == null) {
            r1 = null;
        }
        Context context = r1 != null ? r1.ᲈᛵᲇᛶ : null;
        AssetManager assets = context != null ? context.getAssets() : null;
        if (assets != null) {
            return new ᛷᛶᲇᛸ(assets.open((String) this.ᲁᲈᛳᛸ), new ᛳᲀᲁᛲ());
        }
        if (Build.FINGERPRINT == null) {
            ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Platform applicationContext not initialized. Possibly running Android unit test without Robolectric. Android tests should run with Robolectric and call OkHttp.initialize before test");
            return null;
        }
        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("Platform applicationContext not initialized. Startup Initializer possibly disabled, call OkHttp.initialize before test.");
        return null;
    }

    public ᲈᲇᛱᲁ(ᛵᛵᛷᲀ r2, ᛵᲈᛵᛷ r3, ᲀᛷᛳᛲ r4) {
        this.ᛴᛱᛲᛵ = (byte) 7;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = new ᛴᛲᲈᛸ("", -1, "");
        ArrayList arrayList = r2.ᛸᛲᛵᲁ;
        this.ᛸᛳᛱᛷ = arrayList;
        ᲈᛴᛱᛵ.ᛶᛱᲇᛶ(arrayList, new ᲈᛷᛷᛳ(new ᛸᛲᲁᲀ((Object) this, (byte) 25)));
        throw new ᛶᛳᛵᛵ();
    }

    public ᲈᲇᛱᲁ(CustomCardView customCardView, ImageView imageView, View view, TextView textView, TextView textView2, TextView textView3) {
        this.ᛴᛱᛲᛵ = (byte) 6;
        this.ᛲᛲᛸᲈ = customCardView;
        this.ᲁᲈᲁᛶ = imageView;
        this.ᛸᛳᛱᛷ = view;
        this.ᲀᛵᛵᲁ = textView;
        this.ᛷᲈᛸᲀ = textView2;
        this.ᲁᲈᛳᛸ = textView3;
    }

    public ᲈᲇᛱᲁ(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, CustomRecyclerView customRecyclerView, TextView textView4, TextView textView5, EditText editText, TextView textView6) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = textView3;
        this.ᛸᛳᛱᛷ = customRecyclerView;
        this.ᲀᛵᛵᲁ = textView5;
        this.ᛷᲈᛸᲀ = editText;
        this.ᲁᲈᛳᛸ = textView6;
    }

    public ᲈᲇᛱᲁ(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, LinearLayout linearLayout2, ImageView imageView, TextView textView5, LinearLayout linearLayout3, TextView textView6) {
        this.ᛴᛱᛲᛵ = (byte) 5;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = textView4;
        this.ᛸᛳᛱᛷ = linearLayout2;
        this.ᲀᛵᛵᲁ = imageView;
        this.ᛷᲈᛸᲀ = textView5;
        this.ᲁᲈᛳᛸ = textView6;
    }

    public ᲈᲇᛱᲁ(LinearLayout linearLayout, Button button, Button button2, LinearLayout linearLayout2, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = button;
        this.ᛸᛳᛱᛷ = button2;
        this.ᲀᛵᛵᲁ = linearLayout2;
        this.ᛷᲈᛸᲀ = imageView;
        this.ᲁᲈᛳᛸ = textView4;
    }

    public ᲈᲇᛱᲁ(ᛵᛵᛷᲀ r5, ᛵᛴᛸᛴ r6, ᲀᛷᛳᛲ r7) {
        this.ᛴᛱᛲᛵ = (byte) 7;
        String str = r5.ᲈᛵᲇᛶ;
        this.ᛲᛲᛸᲈ = r5;
        this.ᲁᲈᲁᛶ = r6;
        this.ᛸᛳᛱᛷ = r5.ᛸᛲᛵᲁ;
        ᲁᲁᛱᛱ r8 = new ᲁᲁᛱᛱ(r5.ᛶᛴᛵᲁ, str, new ᛳᲇᲈᛲ(this, r6.ᛶᛴᛵᲁ));
        this.ᛷᲈᛸᲀ = r8;
        this.ᲀᛵᛵᲁ = new ᛷᛶᛴᲁ(new ᛸᛴᲀᲈ((Object) r8, (byte) 11), str, r7);
        r8.setWriteAheadLoggingEnabled(r5.ᲇᛸᛵᛶ == 3);
    }

    public ᲈᲇᛱᲁ(LinearLayout linearLayout, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, Button button7, Button button8, Button button9, EditText editText, EditText editText2) {
        this.ᛴᛱᛲᛵ = (byte) 4;
        this.ᛲᛲᛸᲈ = linearLayout;
        this.ᲁᲈᲁᛶ = button;
        this.ᛸᛳᛱᛷ = button2;
        this.ᲀᛵᛵᲁ = button9;
        this.ᛷᲈᛸᲀ = editText;
        this.ᲁᲈᛳᛸ = editText2;
    }
}

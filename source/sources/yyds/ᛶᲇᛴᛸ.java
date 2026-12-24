package yyds;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᲇᛴᛸ implements View.OnAttachStateChangeListener {
    public static final ExecutorService ᲀᲈᛳᲁ;
    public Integer ᛱᛸᛷᛸ;
    public final Handler ᛲᛲᛸᲈ;
    public final ᛳᛷᛸ ᛲᛴᲁᛷ;
    public Drawable ᛲᲀᛳᛶ;
    public int ᛳᲈᲁᛲ;
    public final ViewGroup ᛴᛱᛲᛵ;
    public final ᛷᛷᲇᲇ ᛵᛷᛶ;
    public Drawable ᛵᲇᛴᲇ;
    public ViewTreeObserver ᛶᛱᛳᛸ;
    public final ᛴᛵᛷᲈ ᛶᛲᲁᲀ;
    public final GradientDrawable ᛷᲈᛸᲀ;
    public int ᛸᛳᛱᛷ;
    public boolean ᛸᛳᛶᲁ;
    public ᛸᲈᛶᛴ ᛸᛴᲈᛳ;
    public int ᲀᛵᛵᲁ;
    public final ᛵᲁᲈᛶ ᲁᛱᲇᛳ;
    public boolean ᲁᛵᛵᛶ;
    public boolean ᲁᛵᲀᛵ;
    public final GradientDrawable ᲁᲈᛳᛸ;
    public final float ᲁᲈᲁᛶ;
    public String ᲇᛵᲀᛷ;
    public volatile int ᲇᲀᛴᛸ;
    public final ᛸᲀᛷᛱ ᲇᲈᛱᛵ;
    public boolean ᲇᲈᛷᲈ;
    public String ᲈᛴᛱᲇ;
    public WindowManager ᲈᛶᛱᛳ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-901466935529472L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-901578604679168L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-901647324155904L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-901771878207488L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-901832007749632L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-901900727226368L);
        ᲀᲈᛳᲁ = Executors.newSingleThreadExecutor(new ᲇᛴᛵᛷ((byte) 2));
    }

    /* JADX WARN: Type inference failed for: r14v32, types: [yyds.ᛷᛷᲇᲇ] */
    public ᛶᲇᛴᛸ(ViewGroup viewGroup, int i) {
        Integer num;
        int i2;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-900131200700416L);
        this.ᛴᛱᛲᛵ = viewGroup;
        this.ᛲᛲᛸᲈ = new Handler(Looper.getMainLooper());
        float f = viewGroup.getResources().getDisplayMetrics().density * 20.0f;
        this.ᲁᲈᲁᛶ = f;
        this.ᛸᛳᛱᛷ = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i, 0, 100) * 255) / 100, 0, 255);
        Integer num2 = ᲇᛲᛲᛳ(viewGroup.getBackground());
        if (num2 != null) {
            i2 = ᲁᛵᲀᛵ(num2.intValue());
        } else {
            Integer num3 = ᛸᛳᛱᛷ();
            if (num3 != null) {
                i2 = ᲁᛵᲀᛵ(num3.intValue());
            } else {
                Context context = viewGroup.getContext();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-900371718868992L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-908038235492352L);
                Integer num4 = ᛴᛶᛲᲀ.ᛶᛱᛳᛸ(context, R.attr.colorBackground);
                i2 = ᲁᛵᲀᛵ((num4 == null ? (num = ᛴᛶᛲᲀ.ᛶᛱᛳᛸ(context, R.attr.textColorPrimary)) == null ? (context.getResources().getConfiguration().uiMode & 48) != 32 : ᛴᛶᛲᲀ.ᲈᛴᛱᲇ(num.intValue()) < 0.62f : ᛴᛶᛲᲀ.ᲈᛴᛱᲇ(num4.intValue()) >= 0.5f) ? -1 : -15329770);
            }
        }
        this.ᲀᛵᛵᲁ = i2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        final byte b = 1;
        gradientDrawable.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setColor(this.ᲀᛵᛵᲁ);
        this.ᛷᲈᛸᲀ = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable2.setColor(ᛴᛱᛲᛵ());
        this.ᲁᲈᛳᛸ = gradientDrawable2;
        this.ᛶᛲᲁᲀ = new ᛴᛵᛷᲈ(this, (byte) 1);
        this.ᲁᛱᲇᛳ = new ᛵᲁᲈᛶ(this);
        this.ᛲᛴᲁᛷ = new ᛳᛷᛸ(this, (byte) 3);
        this.ᲇᲈᛱᛵ = new ᛸᲀᛷᛱ(this, (byte) 1);
        this.ᛵᛷᛶ = new ViewTreeObserver.OnDrawListener(this, b) { // from class: yyds.ᛷᛷᲇᲇ
            public final /* synthetic */ byte ᛶᛴᛵᲁ;
            public final /* synthetic */ Object ᲈᛵᲇᛶ;

            @Override // android.view.ViewTreeObserver.OnDrawListener
            public final native void onDraw();
        };
        this.ᛲᲀᛳᛶ = viewGroup.getBackground();
    }

    public static boolean ᲁᲈᛳᛸ(Drawable drawable, int i) {
        Object objInvoke;
        try {
            Method declaredMethod = drawable.getClass().getDeclaredMethod(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-900440438345728L), Integer.TYPE);
            declaredMethod.setAccessible(true);
            objInvoke = declaredMethod.invoke(drawable, Integer.valueOf(i));
        } catch (Throwable th) {
            objInvoke = new ᛴᲇᛴᛶ(th);
        }
        return !(objInvoke instanceof ᛴᲇᛴᛶ);
    }

    public static Integer ᲇᛲᛲᛳ(Drawable drawable) {
        ColorStateList color;
        if (drawable instanceof ColorDrawable) {
            return Integer.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (!(drawable instanceof GradientDrawable) || (color = ((GradientDrawable) drawable).getColor()) == null) {
            return null;
        }
        return Integer.valueOf(color.getDefaultColor());
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-900199920177152L);
        ᛸᛳᛶᲁ(this.ᛴᛱᛲᛵ.getBackground());
        ᲁᲈᲁᛶ();
        ᛶᛴᛵᲁ();
        if (this.ᛸᛳᛶᲁ) {
            this.ᛳᲈᲁᛲ = 24;
        }
        ᲀᛵᛵᲁ();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-900221395013632L);
        this.ᛳᲈᲁᛲ = 0;
        if (this.ᲇᲈᛷᲈ) {
            ViewGroup viewGroup = this.ᛴᛱᛲᛵ;
            ᛸᲀᛷᛱ r1 = this.ᲇᲈᛱᛵ;
            viewGroup.removeCallbacks(r1);
            this.ᛲᛲᛸᲈ.removeCallbacks(r1);
            this.ᲇᲈᛷᲈ = false;
        }
        ViewTreeObserver viewTreeObserver = this.ᛶᛱᛳᛸ;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnDrawListener(this.ᛵᛷᛶ);
        }
        this.ᛶᛱᛳᛸ = null;
        ᲈᛵᲇᛶ();
        this.ᛵᲇᛴᲇ = null;
        ᛶᛲᲁᲀ();
        ᛸᲈᛶᛴ r0 = this.ᛸᛴᲈᛳ;
        if (r0 != null) {
            Bitmap bitmap = r0.ᛶᛴᛵᲁ;
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        this.ᛸᛴᲈᛳ = null;
        this.ᲈᛴᛱᲇ = null;
    }

    public final void ᛲᛲᛸᲈ() {
        if (this.ᛳᲈᲁᛲ <= 0 || this.ᛸᛴᲈᛳ != null) {
            return;
        }
        String str = this.ᲇᛵᲀᛷ;
        if (str == null || !ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-900341654097920L), false)) {
            this.ᛳᲈᲁᛲ--;
            Map map = ᛵᛷᛲᛵ.ᛶᛴᛵᲁ;
            if (ᛵᛷᛲᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ) != null || this.ᛳᲈᲁᛲ == 0) {
                ᲀᛵᛵᲁ();
            }
        }
    }

    public final void ᛲᛴᲁᛷ() {
        if (this.ᛸᛳᛶᲁ) {
            return;
        }
        this.ᛸᛳᛶᲁ = true;
        ViewGroup viewGroup = this.ᛴᛱᛲᛵ;
        viewGroup.addOnAttachStateChangeListener(this);
        viewGroup.addOnLayoutChangeListener(this.ᛲᛴᲁᛷ);
        Map map = ᛵᛷᛲᛵ.ᛶᛴᛵᲁ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-737957530570752L);
        ᛵᛷᛲᛵ.ᲇᛲᛲᛳ.add(this.ᲁᛱᲇᛳ);
        ᛸᛳᛶᲁ(viewGroup.getBackground());
        ᛶᛴᛵᲁ();
        if (this.ᛸᛳᛶᲁ) {
            this.ᛳᲈᲁᛲ = 24;
        }
        if (viewGroup.isAttachedToWindow()) {
            ᲁᲈᲁᛶ();
        }
        if (Build.VERSION.SDK_INT < 31) {
            ᛵᛷᛶ(false);
            return;
        }
        WindowManager windowManager = (WindowManager) viewGroup.getContext().getSystemService(WindowManager.class);
        this.ᲈᛶᛱᛳ = windowManager;
        if (windowManager == null) {
            return;
        }
        try {
            windowManager.addCrossWindowBlurEnabledListener(this.ᛶᛲᲁᲀ);
            this.ᲁᛵᲀᛵ = true;
        } catch (Throwable unused) {
        }
        ᛵᛷᛶ(windowManager.isCrossWindowBlurEnabled());
    }

    public final int ᛴᛱᛲᛵ() {
        return Color.rgb(Color.red(this.ᲀᛵᛵᲁ), Color.green(this.ᲀᛵᛵᲁ), Color.blue(this.ᲀᛵᛵᲁ));
    }

    public final void ᛵᛷᛶ(boolean z) {
        if (this.ᛸᛳᛶᲁ) {
            Drawable background = this.ᛴᛱᛲᛵ.getBackground();
            if (!ᲇᛸᛵᛶ(background)) {
                ᛸᛳᛶᲁ(background);
            }
            Map map = ᛵᛷᛲᛵ.ᛶᛴᛵᲁ;
            final ᛵᛶᛱᲇ r4 = ᛵᛷᛲᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ);
            if (r4 != null) {
                if (this.ᛸᛳᛶᲁ && this.ᛴᛱᛲᛵ.isAttachedToWindow()) {
                    final int width = this.ᛴᛱᛲᛵ.getWidth();
                    final int height = this.ᛴᛱᛲᛵ.getHeight();
                    if (width <= 0 || height <= 0) {
                        if (this.ᲁᛵᛵᛶ) {
                            ᲁᛱᲇᛳ();
                            return;
                        } else {
                            ᛶᛲᲁᲀ();
                            return;
                        }
                    }
                    final String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-900277229588480L) + r4.ᛶᛴᛵᲁ + ':' + width + ':' + height;
                    ᛸᲈᛶᛴ r10 = this.ᛸᛴᲈᛳ;
                    if (r10 != null && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛴᛱᲇ, str)) {
                        String str2 = this.ᲇᛵᲀᛷ;
                        if (str2 != null && ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-900307294359552L), false)) {
                            ᲈᛵᲇᛶ();
                        }
                        this.ᛵᲇᛴᲇ = null;
                        r10.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ);
                        if (this.ᛴᛱᛲᛵ.getBackground() != r10) {
                            this.ᛴᛱᛲᛵ.setBackground(r10);
                            return;
                        }
                        return;
                    }
                    if (this.ᛱᛸᛷᛸ != null) {
                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛵᲀᛷ, str)) {
                            return;
                        } else {
                            ᲈᛵᲇᛶ();
                        }
                    }
                    this.ᛵᲇᛴᲇ = null;
                    this.ᲇᲀᛴᛸ++;
                    final int i = this.ᲇᲀᛴᛸ;
                    final int i2 = this.ᲀᛵᛵᲁ;
                    this.ᛱᛸᛷᛸ = Integer.valueOf(i);
                    this.ᲇᛵᲀᛷ = str;
                    ᲀᲈᛳᲁ.execute(new Runnable() { // from class: yyds.ᛵᛳᛶᲁ
                        /* JADX WARN: Code duplicated, block: B:107:0x01ac  */
                        /* JADX WARN: Code duplicated, block: B:83:0x016b  */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v15 */
                        /* JADX WARN: Type inference failed for: r1v3 */
                        /* JADX WARN: Type inference failed for: r1v6 */
                        /* JADX WARN: Type inference failed for: r2v1 */
                        /* JADX WARN: Type inference failed for: r2v2 */
                        /* JADX WARN: Type inference failed for: r2v26 */
                        /* JADX WARN: Type inference failed for: r2v27 */
                        /* JADX WARN: Type inference failed for: r2v29 */
                        /* JADX WARN: Type inference failed for: r2v5 */
                        /* JADX WARN: Type inference failed for: r4v1 */
                        /* JADX WARN: Type inference failed for: r4v2, types: [yyds.ᛸᲈᛶᛴ] */
                        /* JADX WARN: Type inference failed for: r4v3 */
                        /* JADX WARN: Type inference failed for: r9v1 */
                        /* JADX WARN: Type inference failed for: r9v2 */
                        /* JADX WARN: Type inference failed for: r9v4 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i3;
                            ?? r2;
                            final ?? r5;
                            int i4;
                            boolean z2;
                            Bitmap bitmap;
                            int i5;
                            ?? r3;
                            Object obj;
                            Object obj2;
                            Bitmap bitmapCopy;
                            Bitmap bitmap2;
                            int i6 = i;
                            ᛶᲇᛴᛸ r1 = this;
                            ᛵᛶᛱᲇ r6 = r4;
                            int i7 = width;
                            int i8 = height;
                            int i9 = i2;
                            String str3 = str;
                            if (i6 != r1.ᲇᲀᛴᛸ) {
                                return;
                            }
                            float f = r1.ᲁᲈᲁᛶ;
                            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738253883314176L);
                            Bitmap bitmap3 = (Bitmap) r6.ᲈᛵᲇᛶ.get();
                            if (bitmap3 == null) {
                                r1 = r1;
                                i3 = i6;
                                r6 = r6;
                                str3 = str3;
                                r2 = 0;
                                r5 = r2;
                                i4 = i3;
                            } else {
                                Bitmap bitmap4 = !bitmap3.isRecycled() ? bitmap3 : null;
                                if (bitmap4 != null) {
                                    Rect rect = r6.ᲇᛲᛲᛳ;
                                    Rect rect2 = r6.ᛸᛲᛵᲁ;
                                    if (i7 <= 0 || i8 <= 0) {
                                        z2 = false;
                                        bitmap = null;
                                    } else {
                                        try {
                                            if (bitmap4.isRecycled()) {
                                                z2 = false;
                                                bitmap = null;
                                            } else {
                                                float fMin = Math.min(1.0f, 240.0f / Math.max(i7, i8));
                                                int i10 = ᛶᛵᲈ.ᲇᛵᲀᛷ(i7 * fMin);
                                                if (i10 < 1) {
                                                    i10 = 1;
                                                }
                                                int i11 = ᛶᛵᲈ.ᲇᛵᲀᛷ(i8 * fMin);
                                                if (i11 < 1) {
                                                    i11 = 1;
                                                }
                                                if (bitmap4.getConfig() == Bitmap.Config.HARDWARE) {
                                                    bitmapCopy = bitmap4.copy(Bitmap.Config.ARGB_8888, false);
                                                    if (bitmapCopy == null) {
                                                        z2 = false;
                                                        bitmap = null;
                                                    }
                                                } else {
                                                    bitmapCopy = bitmap4;
                                                }
                                                try {
                                                    try {
                                                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                                                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-738283948085248L);
                                                        try {
                                                            Canvas canvas = new Canvas(bitmapCreateBitmap);
                                                            try {
                                                                canvas.drawColor(Color.rgb(Color.red(i9), Color.green(i9), Color.blue(i9)));
                                                                int width2 = bitmapCopy.getWidth();
                                                                int height2 = bitmapCopy.getHeight();
                                                                int iWidth = rect.width();
                                                                if (iWidth < 1) {
                                                                    iWidth = 1;
                                                                }
                                                                try {
                                                                    int iHeight = rect.height();
                                                                    if (iHeight < 1) {
                                                                        iHeight = 1;
                                                                    }
                                                                    bitmap2 = bitmapCreateBitmap;
                                                                    try {
                                                                        int iWidth2 = rect2.width();
                                                                        if (iWidth2 < 1) {
                                                                            iWidth2 = 1;
                                                                        }
                                                                        try {
                                                                            int iHeight2 = rect2.height();
                                                                            if (iHeight2 < 1) {
                                                                                iHeight2 = 1;
                                                                            }
                                                                            float f2 = iWidth;
                                                                            float f3 = width2;
                                                                            float f4 = iHeight;
                                                                            float f5 = height2;
                                                                            float fMax = Math.max(f2 / f3, f4 / f5);
                                                                            float f6 = f3 * fMax;
                                                                            float f7 = f5 * fMax;
                                                                            float f8 = ((f2 - f6) / 2.0f) + rect.left;
                                                                            float f9 = ((f4 - f7) / 2.0f) + rect.top;
                                                                            float f10 = i10 / iWidth2;
                                                                            float f11 = i11 / iHeight2;
                                                                            float f12 = rect2.left;
                                                                            float f13 = rect2.top;
                                                                            RectF rectF = new RectF((f8 - f12) * f10, (f9 - f13) * f11, ((f8 + f6) - f12) * f10, ((f9 + f7) - f13) * f11);
                                                                            z2 = false;
                                                                            try {
                                                                                canvas.drawBitmap(bitmapCopy, (Rect) null, rectF, new Paint(3));
                                                                                if (bitmapCopy != bitmap4) {
                                                                                    bitmapCopy.recycle();
                                                                                }
                                                                                bitmap = bitmap2;
                                                                            } catch (Throwable th) {
                                                                                th = th;
                                                                                try {
                                                                                    bitmap2.recycle();
                                                                                    throw th;
                                                                                } catch (Throwable th2) {
                                                                                    th = th2;
                                                                                    if (bitmapCopy != bitmap4) {
                                                                                        bitmapCopy.recycle();
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            bitmap2.recycle();
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    bitmap2 = bitmapCreateBitmap;
                                                                    bitmap2.recycle();
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                bitmap2 = bitmapCreateBitmap;
                                                                bitmap2.recycle();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        obj = new ᛴᲇᛴᛶ(th);
                                                        r3 = i6;
                                                    }
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                }
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            r1 = r1;
                                            i5 = i6;
                                            r6 = r6;
                                            str3 = str3;
                                            i6 = 0;
                                        }
                                    }
                                    obj = bitmap;
                                    r3 = z2;
                                    i5 = i6;
                                    boolean z3 = obj instanceof ᛴᲇᛴᛶ;
                                    ?? r7 = obj;
                                    if (z3) {
                                        r7 = r3;
                                    }
                                    Bitmap bitmap5 = (Bitmap) r7;
                                    r2 = r3;
                                    i3 = i5;
                                    if (bitmap5 != null) {
                                        for (int i12 = 0; i12 < 2; i12++) {
                                            try {
                                                ᛸᛴᛷᛷ.ᛴᛱᛲᛵ(bitmap5);
                                            } catch (Throwable th11) {
                                                obj2 = new ᛴᲇᛴᛶ(th11);
                                            }
                                        }
                                        obj2 = new ᛸᲈᛶᛴ(bitmap5, f, i9);
                                        if (ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2) != null) {
                                            bitmap5.recycle();
                                        }
                                        r5 = (ᛸᲈᛶᛴ) (obj2 instanceof ᛴᲇᛴᛶ ? r3 : obj2);
                                        i4 = i5;
                                    }
                                } else {
                                    r1 = r1;
                                    i3 = i6;
                                    r6 = r6;
                                    str3 = str3;
                                    r2 = 0;
                                }
                                r5 = r2;
                                i4 = i3;
                            }
                            final ᛶᲇᛴᛸ r8 = r1;
                            Handler handler = r8.ᛲᛲᛸᲈ;
                            final String str4 = str3;
                            final ᛵᛶᛱᲇ r9 = r6;
                            final int i13 = i4 == true ? 1 : 0;
                            handler.post(new Runnable() { // from class: yyds.ᛵᲀᲇᛲ
                                @Override // java.lang.Runnable
                                public final void run() throws Throwable {
                                    ᛶᲇᛴᛸ r0 = r8;
                                    int i14 = i13;
                                    ᛵᛶᛱᲇ r11 = r9;
                                    ᛸᲈᛶᛴ r12 = r5;
                                    String str5 = str4;
                                    Integer num = r0.ᛱᛸᛷᛸ;
                                    if (num != null && num.intValue() == i14) {
                                        r0.ᛱᛸᛷᛸ = null;
                                        r0.ᲇᛵᲀᛷ = null;
                                    }
                                    Map map2 = ᛵᛷᛲᛵ.ᛶᛴᛵᲁ;
                                    ᛵᛶᛱᲇ r13 = ᛵᛷᛲᛵ.ᛶᛴᛵᲁ(r0.ᛴᛱᛲᛵ);
                                    if (r0.ᛸᛳᛶᲁ && i14 == r0.ᲇᲀᛴᛸ && r0.ᛴᛱᛲᛵ.isAttachedToWindow()) {
                                        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r13 != null ? r13.ᛶᛴᛵᲁ : null, r11.ᛶᛴᛵᲁ)) {
                                            if (r12 == null) {
                                                r0.ᛶᛲᲁᲀ();
                                                return;
                                            }
                                            ᛸᲈᛶᛴ r14 = r0.ᛸᛴᲈᛳ;
                                            r0.ᛸᛴᲈᛳ = r12;
                                            r0.ᲈᛴᛱᲇ = str5;
                                            r0.ᛳᲈᲁᛲ = 0;
                                            r0.ᲁᛵᛵᛶ = false;
                                            r12.ᛶᛴᛵᲁ(r0.ᲀᛵᛵᲁ);
                                            r0.ᛴᛱᛲᛵ.setBackground(r12);
                                            if (r14 == r12 || r14 == null) {
                                                return;
                                            }
                                            Bitmap bitmap6 = r14.ᛶᛴᛵᲁ;
                                            if (bitmap6.isRecycled()) {
                                                return;
                                            }
                                            bitmap6.recycle();
                                            return;
                                        }
                                    }
                                    if (r12 != null) {
                                        Bitmap bitmap7 = r12.ᛶᛴᛵᲁ;
                                        if (bitmap7.isRecycled()) {
                                            return;
                                        }
                                        bitmap7.recycle();
                                    }
                                }
                            });
                        }
                    });
                    return;
                }
                return;
            }
            if (this.ᛸᛴᲈᛳ != null) {
                if (this.ᛳᲈᲁᛲ > 0) {
                    ᛶᛴᛵᲁ();
                } else {
                    ᛶᛲᲁᲀ();
                }
                ᛸᲈᛶᛴ r9 = this.ᛸᛴᲈᛳ;
                if (r9 != null) {
                    Bitmap bitmap = r9.ᛶᛴᛵᲁ;
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
                this.ᛸᛴᲈᛳ = null;
                this.ᲈᛴᛱᲇ = null;
            }
            if (!z || !this.ᛴᛱᛲᛵ.isAttachedToWindow()) {
                ᲈᛵᲇᛶ();
                this.ᛵᲇᛴᲇ = null;
                if (this.ᲁᛵᛵᛶ && this.ᛳᲈᲁᛲ > 0 && this.ᛴᛱᛲᛵ.isAttachedToWindow()) {
                    ᲁᛱᲇᛳ();
                    return;
                } else {
                    ᛶᛲᲁᲀ();
                    return;
                }
            }
            Drawable drawable = this.ᛵᲇᛴᲇ;
            if (drawable != null) {
                if (this.ᛴᛱᛲᛵ.getBackground() != drawable) {
                    this.ᛴᛱᛲᛵ.setBackground(drawable);
                    return;
                }
                return;
            }
            if (this.ᛸᛳᛶᲁ && this.ᛴᛱᛲᛵ.isAttachedToWindow()) {
                String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-900242869850112L) + this.ᲀᛵᛵᲁ;
                if (this.ᛱᛸᛷᛸ != null) {
                    if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛵᲀᛷ, str3)) {
                        return;
                    } else {
                        ᲈᛵᲇᛶ();
                    }
                }
                this.ᲇᲀᛴᛸ++;
                int i3 = this.ᲇᲀᛴᛸ;
                int i4 = this.ᲀᛵᛵᲁ;
                this.ᛱᛸᛷᛸ = Integer.valueOf(i3);
                this.ᲇᛵᲀᛷ = str3;
                ᲀᲈᛳᲁ.execute(new ᛲᲁᛲᲈ(i3, this, i4));
            }
        }
    }

    public final void ᛶᛲᲁᲀ() {
        this.ᲁᛵᛵᛶ = false;
        int i = this.ᲀᛵᛵᲁ;
        GradientDrawable gradientDrawable = this.ᛷᲈᛸᲀ;
        gradientDrawable.setColor(i);
        ViewGroup viewGroup = this.ᛴᛱᛲᛵ;
        if (viewGroup.getBackground() != gradientDrawable) {
            viewGroup.setBackground(gradientDrawable);
        }
    }

    public final void ᛶᛴᛵᲁ() {
        Drawable background = this.ᛴᛱᛲᛵ.getBackground();
        if (ᲇᛸᛵᛶ(background)) {
            background = null;
        }
        this.ᛲᲀᛳᛶ = background;
        this.ᲁᛵᛵᛶ = true;
        ᲁᛱᲇᛳ();
    }

    public final void ᛷᲈᛸᲀ(int i) {
        int i2 = ᛲᛸᛸᛲ.ᛸᛲᛵᲁ((ᛲᛸᛸᛲ.ᛸᛲᛵᲁ(i, 0, 100) * 255) / 100, 0, 255);
        if (i2 == this.ᛸᛳᛱᛷ) {
            return;
        }
        this.ᛸᛳᛱᛷ = i2;
        int i3 = ᲁᛵᲀᛵ(this.ᲀᛵᛵᲁ);
        this.ᲀᛵᛵᲁ = i3;
        this.ᛷᲈᛸᲀ.setColor(i3);
        ᛸᲈᛶᛴ r4 = this.ᛸᛴᲈᛳ;
        if (r4 != null) {
            r4.ᛶᛴᛵᲁ(this.ᲀᛵᛵᲁ);
        }
        Drawable drawable = this.ᛵᲇᛴᲇ;
        if (drawable != null && ᲁᲈᛳᛸ(drawable, this.ᲀᛵᛵᲁ)) {
            this.ᛴᛱᛲᛵ.invalidate();
            return;
        }
        ᲈᛵᲇᛶ();
        this.ᛵᲇᛴᲇ = null;
        ᛵᛷᛶ(ᛸᛲᛵᲁ());
    }

    public final boolean ᛸᛲᛵᲁ() {
        Object objValueOf;
        boolean z = false;
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        try {
            WindowManager windowManager = this.ᲈᛶᛱᛳ;
            if (windowManager != null && windowManager.isCrossWindowBlurEnabled()) {
                z = true;
            }
            objValueOf = Boolean.valueOf(z);
        } catch (Throwable th) {
            objValueOf = new ᛴᲇᛴᛶ(th);
        }
        Object obj = Boolean.FALSE;
        if (objValueOf instanceof ᛴᲇᛴᛶ) {
            objValueOf = obj;
        }
        return ((Boolean) objValueOf).booleanValue();
    }

    public final Integer ᛸᛳᛱᛷ() {
        Object objValueOf;
        Integer numValueOf;
        TypedValue typedValue = new TypedValue();
        ViewGroup viewGroup = this.ᛴᛱᛲᛵ;
        if (!viewGroup.getContext().getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true)) {
            return null;
        }
        if (typedValue.resourceId != 0) {
            try {
                objValueOf = Integer.valueOf(viewGroup.getContext().getColor(typedValue.resourceId));
            } catch (Throwable th) {
                objValueOf = new ᛴᲇᛴᛶ(th);
            }
            if (objValueOf instanceof ᛴᲇᛴᛶ) {
                objValueOf = null;
            }
            numValueOf = (Integer) objValueOf;
        } else {
            int i = typedValue.type;
            numValueOf = (28 > i || i >= 32) ? null : Integer.valueOf(typedValue.data);
        }
        if (numValueOf == null || Color.alpha(numValueOf.intValue()) <= 0) {
            return null;
        }
        return numValueOf;
    }

    public final void ᛸᛳᛶᲁ(Drawable drawable) {
        int i;
        if (ᲇᛸᛵᛶ(drawable)) {
            return;
        }
        Integer num = ᲇᛲᛲᛳ(drawable);
        if (num == null) {
            num = ᛸᛳᛱᛷ();
        }
        if (num == null || (i = ᲁᛵᲀᛵ(num.intValue())) == this.ᲀᛵᛵᲁ) {
            return;
        }
        this.ᲀᛵᛵᲁ = i;
        this.ᛷᲈᛸᲀ.setColor(i);
        this.ᲁᲈᛳᛸ.setColor(ᛴᛱᛲᛵ());
        ᛸᲈᛶᛴ r0 = this.ᛸᛴᲈᛳ;
        if (r0 != null) {
            r0.ᛶᛴᛵᲁ(i);
        }
        ᲈᛵᲇᛶ();
        this.ᛵᲇᛴᲇ = null;
    }

    public final void ᲀᛵᛵᲁ() {
        if (!this.ᛸᛳᛶᲁ || this.ᲇᲈᛷᲈ) {
            return;
        }
        this.ᲇᲈᛷᲈ = true;
        this.ᛴᛱᛲᛵ.postOnAnimation(this.ᲇᲈᛱᛵ);
    }

    public final void ᲁᛱᲇᛳ() {
        int i = ᛴᛱᛲᛵ();
        GradientDrawable gradientDrawable = this.ᲁᲈᛳᛸ;
        gradientDrawable.setColor(i);
        Drawable drawable = this.ᛲᲀᛳᛶ;
        ViewGroup viewGroup = this.ᛴᛱᛲᛵ;
        if (drawable != null) {
            if (viewGroup.getBackground() != drawable) {
                viewGroup.setBackground(drawable);
            }
        } else if (viewGroup.getBackground() != gradientDrawable) {
            viewGroup.setBackground(gradientDrawable);
        }
    }

    public final int ᲁᛵᲀᛵ(int i) {
        return Color.argb(this.ᛸᛳᛱᛷ, Color.red(i), Color.green(i), Color.blue(i));
    }

    public final void ᲁᲈᲁᛶ() {
        ViewTreeObserver viewTreeObserver = this.ᛶᛱᛳᛸ;
        if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            ViewTreeObserver viewTreeObserver2 = this.ᛴᛱᛲᛵ.getViewTreeObserver();
            if (viewTreeObserver2.isAlive()) {
                viewTreeObserver2.addOnDrawListener(this.ᛵᛷᛶ);
                this.ᛶᛱᛳᛸ = viewTreeObserver2;
            }
        }
    }

    public final boolean ᲇᛸᛵᛶ(Drawable drawable) {
        return drawable == this.ᛵᲇᛴᲇ || drawable == this.ᛸᛴᲈᛳ || drawable == this.ᛷᲈᛸᲀ || drawable == this.ᲁᲈᛳᛸ;
    }

    public final void ᲇᲈᛱᛵ() {
        if (this.ᛸᛳᛶᲁ) {
            this.ᛸᛳᛶᲁ = false;
            this.ᛳᲈᲁᛲ = 0;
            boolean z = this.ᲇᲈᛷᲈ;
            ViewGroup viewGroup = this.ᛴᛱᛲᛵ;
            if (z) {
                ᛸᲀᛷᛱ r1 = this.ᲇᲈᛱᛵ;
                viewGroup.removeCallbacks(r1);
                this.ᛲᛲᛸᲈ.removeCallbacks(r1);
                this.ᲇᲈᛷᲈ = false;
            }
            ᲈᛵᲇᛶ();
            viewGroup.removeOnAttachStateChangeListener(this);
            viewGroup.removeOnLayoutChangeListener(this.ᛲᛴᲁᛷ);
            Map map = ᛵᛷᛲᛵ.ᛶᛴᛵᲁ;
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-737996185276416L);
            ᛵᛷᛲᛵ.ᲇᛲᛲᛳ.remove(this.ᲁᛱᲇᛳ);
            ViewTreeObserver viewTreeObserver = this.ᛶᛱᛳᛸ;
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnDrawListener(this.ᛵᛷᛶ);
            }
            this.ᛶᛱᛳᛸ = null;
            if (Build.VERSION.SDK_INT >= 31 && this.ᲁᛵᲀᛵ) {
                try {
                    WindowManager windowManager = this.ᲈᛶᛱᛳ;
                    if (windowManager != null) {
                        windowManager.removeCrossWindowBlurEnabledListener(this.ᛶᛲᲁᲀ);
                    }
                } catch (Throwable unused) {
                }
            }
            this.ᲁᛵᲀᛵ = false;
            this.ᲈᛶᛱᛳ = null;
            if (ᲇᛸᛵᛶ(viewGroup.getBackground())) {
                viewGroup.setBackground(null);
            }
            this.ᛵᲇᛴᲇ = null;
            ᛸᲈᛶᛴ r0 = this.ᛸᛴᲈᛳ;
            if (r0 != null) {
                Bitmap bitmap = r0.ᛶᛴᛵᲁ;
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
            this.ᛸᛴᲈᛳ = null;
            this.ᲈᛴᛱᲇ = null;
        }
    }

    public final void ᲈᛵᲇᛶ() {
        this.ᲇᲀᛴᛸ++;
        this.ᛱᛸᛷᛸ = null;
        this.ᲇᛵᲀᛷ = null;
    }
}

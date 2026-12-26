package yyds;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᛶᛶ implements Runnable {
    public final ᲇᛴᲀᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᲀᛲᛴ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᛵᛶᛶ(ᲀᛲᛴ r1, ᲇᛴᲀᛲ r2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = r1;
        this.ᛲᛲᛸᲈ = r2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.ᛴᛱᛲᛵ;
        byte b2 = 1;
        ᲀᛲᛴ r3 = this.ᲁᲈᲁᛶ;
        ᲇᛴᲀᛲ r10 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r3.getClass();
                ᲀᛲᛴ.ᲇᛲᛲᛳ.postAtTime(new ᲈᛵᛶᛶ(r3, r10, b2), SystemClock.uptimeMillis() + ((long) (ᲀᛲᛴ.ᛶᛴᛵᲁ() == null ? 300 : 0)));
                break;
            default:
                WeakReference weakReference = r3.ᲈᛵᲇᛶ;
                ᲇᛸᛳᛶ r0 = weakReference != null ? (ᲇᛸᛳᛶ) weakReference.get() : null;
                if (r0 != null) {
                    r0.cancel();
                }
                Application application = r3.ᛶᛴᛵᲁ;
                Activity activity = ᲀᛲᛴ.ᛶᛴᛵᲁ();
                ᲇᛸᛳᛶ r5 = Settings.canDrawOverlays(application) ? new ᛸᛶᛴᛲ(application) : activity != null ? new ᛸᛶᛴᛲ(activity) : new ᛵᛵᛲᛷ(application);
                if (r5 instanceof ᛸᛶᛴᛲ) {
                    ᛴᛳᛳᛵ r1 = (ᛴᛳᛳᛵ) r10.ᛸᛲᛵᲁ;
                    Context context = r5.ᛶᛴᛵᲁ();
                    r1.getClass();
                    TextView textView = new TextView(context);
                    textView.setId(R.id.message);
                    textView.setGravity(17);
                    textView.setTextColor(-285212673);
                    textView.setTextSize(0, TypedValue.applyDimension(2, 14.0f, context.getResources().getDisplayMetrics()));
                    int iApplyDimension = (int) TypedValue.applyDimension(1, 24.0f, context.getResources().getDisplayMetrics());
                    int iApplyDimension2 = (int) TypedValue.applyDimension(1, 16.0f, context.getResources().getDisplayMetrics());
                    textView.setPaddingRelative(iApplyDimension, iApplyDimension2, iApplyDimension, iApplyDimension2);
                    textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(-1291845632);
                    gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()));
                    textView.setBackground(gradientDrawable);
                    textView.setZ(TypedValue.applyDimension(1, 3.0f, context.getResources().getDisplayMetrics()));
                    r5.setView(textView);
                    r5.setGravity(17, 0, 0);
                    r5.setMargin(0.0f, 0.0f);
                } else {
                    try {
                        Method method = Class.forName("android.app.compat.CompatChanges").getMethod("isChangeEnabled", Long.TYPE);
                        method.setAccessible(true);
                        z = Boolean.parseBoolean(String.valueOf(method.invoke(null, 147798919L)));
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                        e.printStackTrace();
                        z = false;
                    }
                    if (!z) {
                        ᛴᛳᛳᛵ r2 = (ᛴᛳᛳᛵ) r10.ᛸᛲᛵᲁ;
                        Context context2 = r5.ᛶᛴᛵᲁ();
                        r2.getClass();
                        TextView textView2 = new TextView(context2);
                        textView2.setId(R.id.message);
                        textView2.setGravity(17);
                        textView2.setTextColor(-285212673);
                        textView2.setTextSize(0, TypedValue.applyDimension(2, 14.0f, context2.getResources().getDisplayMetrics()));
                        int iApplyDimension3 = (int) TypedValue.applyDimension(1, 24.0f, context2.getResources().getDisplayMetrics());
                        int iApplyDimension4 = (int) TypedValue.applyDimension(1, 16.0f, context2.getResources().getDisplayMetrics());
                        textView2.setPaddingRelative(iApplyDimension3, iApplyDimension4, iApplyDimension3, iApplyDimension4);
                        textView2.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setColor(-1291845632);
                        gradientDrawable2.setCornerRadius(TypedValue.applyDimension(1, 10.0f, context2.getResources().getDisplayMetrics()));
                        textView2.setBackground(gradientDrawable2);
                        textView2.setZ(TypedValue.applyDimension(1, 3.0f, context2.getResources().getDisplayMetrics()));
                        r5.setView(textView2);
                        r5.setGravity(17, 0, 0);
                        r5.setMargin(0.0f, 0.0f);
                    }
                }
                r3.ᲈᛵᲇᛶ = new WeakReference(r5);
                r5.setDuration(r10.ᲈᛵᲇᛶ);
                r5.setText((CharSequence) r10.ᲇᛲᛲᛳ);
                r5.show();
                break;
        }
    }
}

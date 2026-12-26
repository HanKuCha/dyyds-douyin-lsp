package yyds;

import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛶᛲᛴ extends Dialog implements ᛴᛶᛲᛲ, ᛱᲀᛲᛶ, ᲇᲇᲈᲀ {
    public final ᲇᛱᛳᛶ ᛲᛲᛸᲈ;
    public ᲀᲇᛷᛶ ᛴᛱᛲᛵ;
    public final ᲇᛸᛲᛷ ᲁᲈᲁᛶ;

    public ᛷᛶᛲᛴ(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, i);
        this.ᛲᛲᛸᲈ = new ᲇᛱᛳᛶ(new ᲇᲀᛲᛱ(this, new ᛷᲀᛴᛱ(this, (byte) 23)), (byte) 15);
        this.ᲁᲈᲁᛶ = new ᲇᛸᛲᛷ(new ᲀᛱᛶ(this, (byte) 6));
    }

    public static final void ᛸᛲᛵᲁ(ᛷᛶᛲᛴ r0) {
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ᲇᛲᛲᛳ();
        super.addContentView(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.ᲁᲈᲁᛶ.ᲈᛵᲇᛶ();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            ᲇᛸᛲᛷ r1 = this.ᲁᲈᲁᛶ;
            r1.ᲇᛸᛵᛶ = onBackInvokedDispatcher;
            r1.ᲇᛲᛲᛳ();
        }
        this.ᛲᛲᛸᲈ.ᲁᛳᛵᲀ(bundle);
        ᲀᲇᛷᛶ r3 = this.ᛴᛱᛲᛵ;
        if (r3 == null) {
            r3 = new ᲀᲇᛷᛶ(this);
            this.ᛴᛱᛲᛵ = r3;
        }
        r3.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_CREATE);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0070 A[LOOP:0: B:10:0x0031->B:20:0x0070, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0073 A[EDGE_INSN: B:32:0x0073->B:21:0x0073 BREAK  A[LOOP:0: B:10:0x0031->B:20:0x0070], SYNTHETIC] */
    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        ᲇᲀᛲᛱ r1 = (ᲇᲀᛲᛱ) this.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ;
        Bundle bundle = ᛸᛴᛷᛷ.ᛲᛲᛸᲈ((ᲇᲀᛶᛲ[]) Arrays.copyOf(new ᲇᲀᛶᛲ[0], 0));
        Bundle bundle2 = r1.ᛴᛱᛲᛵ;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        synchronized (r1.ᲇᛲᛲᛳ) {
            ᛴᲀᛶᛷ r2 = r1.ᛸᛲᛵᲁ;
            Object[] objArr = r2.ᲈᛵᲇᛶ;
            Object[] objArr2 = r2.ᲇᛲᛲᛳ;
            long[] jArr = r2.ᛶᛴᛵᲁ;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                bundle.putBundle((String) objArr[i4], ((ᛲᲈᛶᲁ) objArr2[i4]).ᛶᛴᛵᲁ());
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                        if (i != length) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        if (!bundle.isEmpty()) {
            bundleOnSaveInstanceState.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        ᲀᲇᛷᛶ r0 = this.ᛴᛱᛲᛵ;
        if (r0 == null) {
            r0 = new ᲀᲇᛷᛶ(this);
            this.ᛴᛱᛲᛵ = r0;
        }
        r0.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        ᲀᲇᛷᛶ r0 = this.ᛴᛱᛲᛵ;
        if (r0 == null) {
            r0 = new ᲀᲇᛷᛶ(this);
            this.ᛴᛱᛲᛵ = r0;
        }
        r0.ᛸᛲᛵᲁ(ᛶᛴᛳᛲ.ON_DESTROY);
        this.ᛴᛱᛲᛵ = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        ᲇᛲᛲᛳ();
        super.setContentView(i);
    }

    @Override // yyds.ᛱᲀᛲᛶ
    public final ᲇᛸᛲᛷ ᛶᛴᛵᲁ() {
        return this.ᲁᲈᲁᛶ;
    }

    public final void ᲇᛲᛲᛳ() {
        getWindow().getDecorView().setTag(1711867431, this);
        getWindow().getDecorView().setTag(1711867433, this);
        getWindow().getDecorView().setTag(1711867434, this);
    }

    @Override // yyds.ᛴᛶᛲᛲ
    public final ᲀᲇᛷᛶ ᲇᛸᛵᛶ() {
        ᲀᲇᛷᛶ r0 = this.ᛴᛱᛲᛵ;
        if (r0 != null) {
            return r0;
        }
        ᲀᲇᛷᛶ r1 = new ᲀᲇᛷᛶ(this);
        this.ᛴᛱᛲᛵ = r1;
        return r1;
    }

    @Override // yyds.ᲇᲇᲈᲀ
    public final ᲇᛱᛳᛶ ᲈᛵᲇᛶ() {
        return (ᲇᛱᛳᛶ) this.ᛲᛲᛸᲈ.ᲁᲈᲁᛶ;
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        ᲇᛲᛲᛳ();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        ᲇᛲᛲᛳ();
        super.setContentView(view, layoutParams);
    }
}

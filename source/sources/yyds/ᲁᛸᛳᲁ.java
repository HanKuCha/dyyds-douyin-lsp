package yyds;

import android.app.Application;
import android.content.pm.PackageManager;
import android.view.View;
import android.widget.LinearLayout;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲁᛸᛳᲁ implements View.OnAttachStateChangeListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᛸᛳᲁ(View view, Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = view;
        this.ᲁᲈᲁᛶ = obj;
    }

    private final void ᛶᛴᛵᲁ(View view) {
    }

    private final void ᲇᛲᛲᛳ(View view) {
    }

    private final void ᲈᛵᲇᛶ(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.ᛴᛱᛲᛵ) {
            case 1:
                view.removeOnAttachStateChangeListener(this);
                ᛷᲈᛵᛲ r0 = (ᛷᲈᛵᛲ) this.ᲁᲈᲁᛶ;
                int i = DialogXBaseRelativeLayout.ᲇᲈᛷᲈ;
                byte b = 0;
                int i2 = -1;
                try {
                    Application application = ᛶᲁᛸᛵ.ᛶᛴᛵᲁ();
                    if (application != null) {
                        i2 = application.getPackageManager().getApplicationInfo(application.getPackageName(), 0).targetSdkVersion;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    e.printStackTrace();
                }
                if (i2 < 30) {
                    View view2 = (View) view.getParent();
                    ᲀᛸᛳ r3 = r0.ᲇᛸᛵᛶ;
                    if (r3 != null) {
                        view2.removeOnLayoutChangeListener(r3);
                    }
                    ᲀᛸᛳ r4 = new ᲀᛸᛳ(this, b);
                    r0.ᲇᛸᛵᛶ = r4;
                    view2.addOnLayoutChangeListener(r4);
                    view2.addOnAttachStateChangeListener(new ᲁᛸᛳᲁ(this, view2, b));
                }
                WeakHashMap weakHashMap = ᛶᛷᛶᛵ.ᛶᛴᛵᲁ;
                view.requestApplyInsets();
                break;
            case 2:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1214647360819200L);
                break;
            case 3:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-110385499213824L);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᲁᲈᲁᛶ;
        Object obj2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((View) obj2).removeOnLayoutChangeListener(((ᛷᲈᛵᛲ) ((ᲁᛸᛳᲁ) obj).ᲁᲈᲁᛶ).ᲇᛸᛵᛶ);
                break;
            case 1:
                break;
            case 2:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1214668835655680L);
                ((View) obj2).removeOnAttachStateChangeListener(this);
                View view2 = (View) obj;
                if (view2.isAttachedToWindow()) {
                    view2.post(new ᛵᲁᲈᲁ(view2, (byte) 15));
                }
                break;
            case 3:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-110406974050304L);
                ((LinearLayout) obj2).removeOnAttachStateChangeListener(this);
                ᛶᲀᛳᛲ r0 = (ᛶᲀᛳᛲ) obj;
                ᛸᛸᲇᛴ r4 = (ᛸᛸᲇᛴ) r0.ᛴᛱᛲᛵ;
                if (r4 != null) {
                    r4.ᲇᛲᛲᛳ();
                }
                r0.ᛴᛱᛲᛵ = null;
                break;
            default:
                ((View) obj2).removeOnAttachStateChangeListener(this);
                ((ᛴᛸᛸᛱ) obj).ᛵᲇᛴᲇ();
                break;
        }
    }

    public /* synthetic */ ᲁᛸᛳᲁ(Object obj, Object obj2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛲᛲᛸᲈ = obj2;
    }
}

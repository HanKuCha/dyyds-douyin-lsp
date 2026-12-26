package yyds;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᛳᛴ implements Handler.Callback {
    public volatile ᛵᛵᛱᲈ ᛶᛴᛵᲁ;
    public final ᛷᛲᛴᛲ ᲈᛵᲇᛶ = new ᛷᛲᛴᛲ(0);

    public ᲁᛸᛳᛴ() {
        File file = ᛱᛷᛷᲇ.ᲇᛲᛲᛳ;
    }

    public static Activity ᛶᛴᛵᲁ(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return ᛶᛴᛵᲁ(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return false;
    }

    public final ᛵᛵᛱᲈ ᲈᛵᲇᛶ(Context context) {
        if (context == null) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You cannot start a load on a null Context");
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    return ᲈᛵᲇᛶ(fragmentActivity.getApplicationContext());
                }
                if (fragmentActivity.isDestroyed()) {
                    ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("You cannot start a load for a destroyed activity");
                    return null;
                }
                Activity activity = ᛶᛴᛵᲁ(fragmentActivity);
                if (activity != null) {
                    activity.isFinishing();
                }
                com.bumptech.glide.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(fragmentActivity.getApplicationContext());
                throw null;
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return ᲈᛵᲇᛶ(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.ᛶᛴᛵᲁ == null) {
            synchronized (this) {
                if (this.ᛶᛴᛵᲁ == null) {
                    this.ᛶᛴᛵᲁ = new ᛵᛵᛱᲈ(com.bumptech.glide.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(context.getApplicationContext()), new ᛶᲀᲇᛶ((byte) 17), new ᛴᛳᛳᛵ((byte) 28), context.getApplicationContext());
                }
            }
        }
        return this.ᛶᛴᛵᲁ;
    }
}

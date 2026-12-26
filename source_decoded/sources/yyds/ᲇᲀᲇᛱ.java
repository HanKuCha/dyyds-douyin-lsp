package yyds;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲇᲀᲇᛱ implements Runnable {
    public final /* synthetic */ Context ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲇᲀᲇᛱ(Context context, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    @Override // java.lang.Runnable
    public final void run() {
        ᲁᛶᛳᲀ r4;
        Object systemService;
        Context context;
        byte b = this.ᛴᛱᛲᛵ;
        Context context2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                if (Build.VERSION.SDK_INT >= 33) {
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (ᛴᛵᛸᲇ.ᛶᛴᛵᲁ()) {
                            ᲇᛵᲇᛳ r2 = ᛸᲈᛷ.ᲁᲈᛳᛸ;
                            r2.getClass();
                            ᛲᛵᲇᛵ r5 = new ᛲᛵᲇᛵ(r2);
                            while (true) {
                                if (r5.hasNext()) {
                                    ᛸᲈᛷ r3 = (ᛸᲈᛷ) ((WeakReference) r5.next()).get();
                                    if (r3 != null && (context = ((ᲇᛷᲀᛳ) r3).ᲇᲈᛱᛵ) != null) {
                                        systemService = context.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                r4 = new ᲁᛶᛳᲀ(new ᲈᛸᛴᛷ(ᛷᛸᛶᲀ.ᛶᛴᛵᲁ(systemService)));
                            } else {
                                r4 = ᲁᛶᛳᲀ.ᲈᛵᲇᛶ;
                            }
                        } else {
                            r4 = ᛸᲈᛷ.ᲁᲈᲁᛶ;
                            if (r4 == null) {
                                r4 = ᲁᛶᛳᲀ.ᲈᛵᲇᛶ;
                            }
                        }
                        if (r4.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ.isEmpty()) {
                            String str = ᲁᛲᲇᛳ.ᲇᲈᛷᲈ(context2);
                            Object systemService2 = context2.getSystemService("locale");
                            if (systemService2 != null) {
                                ᛷᛸᛶᲀ.ᲈᛵᲇᛶ(systemService2, ᲀᛴᛱᛳ.ᛶᛴᛵᲁ(str));
                            }
                        }
                        context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                ᛸᲈᛷ.ᛷᲈᛸᲀ = true;
                break;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new ᲇᲀᲇᛱ(context2, (byte) 2));
                break;
            default:
                ᛳᛴᛱᛸ.ᲁᛱᲀᲈ(context2, new ᛴᛱᛴᲇ((byte) 1), ᛳᛴᛱᛸ.ᛸᛲᛵᲁ, false);
                break;
        }
    }
}

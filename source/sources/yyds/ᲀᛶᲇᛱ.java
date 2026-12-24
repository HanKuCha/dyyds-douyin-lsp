package yyds;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛶᲇᛱ implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ byte ᛶᛴᛵᲁ = 1;

    public /* synthetic */ ᲀᛶᲇᛱ() {
    }

    private final void ᛲᛲᛸᲈ(Activity activity) {
    }

    private final void ᛴᛱᛲᛵ(Activity activity) {
    }

    private final void ᛶᛴᛵᲁ(Activity activity, Bundle bundle) {
    }

    private final void ᛸᛲᛵᲁ(Activity activity) {
    }

    private final void ᲇᛲᛲᛳ(Activity activity) {
    }

    private final void ᲇᛸᛵᛶ(Activity activity, Bundle bundle) {
    }

    private final void ᲈᛵᲇᛶ(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690356408029184L);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ArrayList<View> arrayList;
        ᲈᲈᛲᛱ r2;
        WeakReference weakReference;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690249033846784L);
                synchronized (ᛲᛲᛸᛴ.ᲇᛲᛲᛳ) {
                    Set setKeySet = ᛲᛲᛸᛴ.ᛴᛱᛲᛵ.keySet();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690287688552448L);
                    arrayList = new ArrayList();
                    Iterator it = setKeySet.iterator();
                    while (true) {
                        Activity activity2 = null;
                        if (it.hasNext()) {
                            Object next = it.next();
                            ᛲᛳᲇᛶ r4 = (ᛲᛳᲇᛶ) ᛲᛲᛸᛴ.ᛴᛱᛲᛵ.get((View) next);
                            if (r4 != null && (weakReference = r4.ᛶᛴᛵᲁ) != null) {
                                activity2 = (Activity) weakReference.get();
                            }
                            if (activity2 == activity) {
                                arrayList.add(next);
                            }
                        }
                    }
                }
                ᛲᛲᛸᛴ r6 = ᛲᛲᛸᛴ.ᛶᛴᛵᲁ;
                for (View view : arrayList) {
                    r6.getClass();
                    synchronized (ᛲᛲᛸᛴ.ᲇᛲᛲᛳ) {
                        ᛲᛳᲇᛶ r3 = (ᛲᛳᲇᛶ) ᛲᛲᛸᛴ.ᛴᛱᛲᛵ.remove(view);
                        if (r3 != null) {
                            r3.ᲀᛵᛵᲁ++;
                            ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
                            r2 = ᛲᛲᛸᛴ.ᲈᛶᛱᛳ(r3, true);
                        } else {
                            r2 = null;
                        }
                        break;
                    }
                    if (r2 != null) {
                        ᛲᛲᛸᛴ.ᛶᛴᛵᲁ.getClass();
                        ᛲᛲᛸᛴ.ᲈᛵᲇᛶ(view, r2);
                    }
                }
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690433717440512L);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        ArrayList<View> arrayList;
        WeakReference weakReference;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690141659664384L);
                synchronized (ᛲᛲᛸᛴ.ᲇᛲᛲᛳ) {
                    Set setKeySet = ᛲᛲᛸᛴ.ᛴᛱᛲᛵ.keySet();
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690180314370048L);
                    arrayList = new ArrayList();
                    for (Object obj : setKeySet) {
                        ᛲᛳᲇᛶ r3 = (ᛲᛳᲇᛶ) ᛲᛲᛸᛴ.ᛴᛱᛲᛵ.get((View) obj);
                        Activity activity2 = (r3 == null || (weakReference = r3.ᛶᛴᛵᲁ) == null) ? null : (Activity) weakReference.get();
                        if (activity2 == null || activity2 == activity) {
                            arrayList.add(obj);
                        }
                        break;
                    }
                }
                ᛲᛲᛸᛴ r5 = ᛲᛲᛸᛴ.ᛶᛴᛵᲁ;
                for (View view : arrayList) {
                    r5.getClass();
                    ᛲᛲᛸᛴ.ᲇᲈᛱᛵ(view, 0);
                }
                return;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690511026851840L);
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690549681557504L);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690395062734848L);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-690472372146176L);
                break;
        }
    }

    public ᲀᛶᲇᛱ(com.bumptech.glide.ᛶᛴᛵᲁ r1) {
    }
}

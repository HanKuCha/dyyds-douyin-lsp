package yyds;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛵᲈᛳ extends ᲇᲇᛳᛳ {
    public int ᛲᛲᛸᲈ;

    @Override // yyds.ᲇᲇᛳᛳ
    public final void ᛶᛲᲁᲀ(Activity activity, ArrayList arrayList, int i) {
        ArrayList arrayList2;
        boolean z;
        PackageManager packageManager;
        ᲁᲇᛷᲀ r0 = (ᲁᲇᛷᲀ) this.ᲇᛸᛵᛶ;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList3 = new ArrayList(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ᲁᛱᛴᛵ r5 = (ᲁᛱᛴᛵ) it.next();
                if (r5.ᲇᛸᛵᛶ() > Build.VERSION.SDK_INT) {
                    arrayList3.remove(r5);
                } else {
                    List list = r5.ᛲᛲᛸᲈ();
                    if (list != null) {
                        ArrayList arrayList4 = (ArrayList) list;
                        if (!arrayList4.isEmpty()) {
                            if (r5.ᲁᲈᲁᛶ(activity) != 2) {
                                if (!arrayList4.isEmpty()) {
                                    Iterator it2 = arrayList4.iterator();
                                    while (it2.hasNext()) {
                                        if (((ᲁᛱᛴᛵ) it2.next()).ᲁᲈᲁᛶ(activity) == 2) {
                                        }
                                    }
                                }
                            }
                            arrayList3.removeAll(list);
                            break;
                        }
                    }
                }
            }
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() != 1) {
                    ArrayList arrayList5 = ((ᲁᛱᛴᛵ) arrayList3.get(0)).ᛷᲈᛸᲀ(activity);
                    int i2 = 1;
                    loop4: while (true) {
                        if (i2 < arrayList3.size()) {
                            ArrayList arrayList6 = ((ᲁᛱᛴᛵ) arrayList3.get(i2)).ᛷᲈᛸᲀ(activity);
                            if (arrayList6.size() == arrayList5.size()) {
                                int i3 = 0;
                                while (true) {
                                    if (i3 < arrayList6.size()) {
                                        if (((Intent) arrayList6.get(i3)).filterEquals((Intent) arrayList5.get(i3))) {
                                            i3++;
                                        }
                                    } else if (i2 == arrayList3.size() - 1) {
                                        arrayList2 = arrayList6;
                                        break;
                                    } else {
                                        i2++;
                                        arrayList5 = arrayList6;
                                    }
                                }
                            }
                        }
                        arrayList2 = ᲁᛲᲇᛳ.ᲀᛵᛵᲁ(activity);
                        break;
                    }
                }
                arrayList2 = ((ᲁᛱᛴᛵ) arrayList3.get(0)).ᛷᲈᛸᲀ(activity);
            } else {
                arrayList2 = ᲁᛲᲇᛳ.ᲀᛵᛵᲁ(activity);
            }
        } else {
            arrayList2 = ᲁᛲᲇᛳ.ᲀᛵᛵᲁ(activity);
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Intent intent = (Intent) it3.next();
            if (intent == null || (packageManager = activity.getPackageManager()) == null) {
                z = false;
            } else {
                z = !(Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(65536L)).isEmpty() : packageManager.queryIntentActivities(intent, 65536).isEmpty());
            }
            if (!z) {
                it3.remove();
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new Intent("android.settings.SETTINGS"));
        }
        Iterator it4 = arrayList2.iterator();
        while (it4.hasNext()) {
            Intent intent2 = (Intent) it4.next();
            if (intent2 != null) {
                try {
                    r0.startActivityForResult(intent2, i);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    if (it4.hasNext()) {
                        this.ᛲᛲᛸᲈ++;
                    }
                }
            }
        }
        ᲁᲈᛱᛷ.ᛶᛴᛵᲁ(arrayList);
    }

    @Override // yyds.ᲇᲇᛳᛳ
    public final void ᛸᛳᛱᛷ(int i) {
        Bundle arguments = ((ᲁᲇᛷᲀ) this.ᲇᛸᛵᛶ).getArguments();
        if (i != (arguments == null ? 0 : arguments.getInt("request_code"))) {
            return;
        }
        int i2 = this.ᛲᛲᛸᲈ;
        if (i2 > 0) {
            this.ᛲᛲᛸᲈ = i2 - 1;
            return;
        }
        ArrayList arrayList = ᛸᲇᛳᲈ.ᛶᛴᛵᲁ;
        synchronized (ᛸᲇᛳᲈ.class) {
            ᛸᲇᛳᲈ.ᛶᛴᛵᲁ.remove(Integer.valueOf(i));
        }
        ᛲᛲᛸᲈ();
    }
}

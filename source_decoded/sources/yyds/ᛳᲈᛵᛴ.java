package yyds;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲈᛵᛴ implements ᲇᲇᛲᛸ {
    public final Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛳᲈᛵᛴ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // yyds.ᲇᲇᛲᛸ
    public final void ᲇᛸᛵᛶ(ᛴᛶᛲᛲ r8, ᛶᛴᛳᛲ r9) {
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲇᲇᲈᲀ r4 = (ᲇᲇᲈᲀ) obj;
                if (r9 != ᛶᛴᛳᛲ.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                r8.ᲇᛸᛵᛶ().ᛴᛱᛲᛵ(this);
                Bundle bundle = r4.ᲈᛵᲇᛶ().ᲁᛱᲇᛳ("androidx.savedstate.Restarter");
                if (bundle != null) {
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    for (String str : stringArrayList) {
                        try {
                            Class<? extends U> clsAsSubclass = Class.forName(str, false, ᛳᲈᛵᛴ.class.getClassLoader()).asSubclass(ᛳᛱᲁᲇ.class);
                            try {
                                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    ((ᲈᛷᛱᛶ) ((ᛳᛱᲁᲇ) declaredConstructor.newInstance(null))).getClass();
                                    if (!(r4 instanceof ᛷᛵᲇᲁ)) {
                                        ᛶᲀᲁᛲ.ᛶᛱᛳᛸ(r4, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
                                        return;
                                    }
                                    ᛳᲀᲈᛵ r10 = ((ᛷᛵᲇᲁ) r4).ᛸᛲᛵᲁ();
                                    ᲇᛱᛳᛶ r11 = r4.ᲈᛵᲇᛶ();
                                    LinkedHashMap linkedHashMap = r10.ᲈᛵᲇᛶ;
                                    LinkedHashMap linkedHashMap2 = r10.ᲈᛵᲇᛶ;
                                    Iterator it = ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        ᛱᲁᛴᲁ r5 = (ᛱᲁᛴᲁ) linkedHashMap2.get(it.next());
                                        if (r5 != null) {
                                            ᛱᛶᲀᲁ.ᛸᛲᛵᲁ(r5, r11, r4.ᲇᛸᛵᛶ());
                                        }
                                    }
                                    if (!ᲈᛴᛱᛵ.ᛳᛷᲀᛵ(linkedHashMap2.keySet()).isEmpty()) {
                                        r11.ᲀᛱᛶ();
                                    }
                                } catch (Exception e) {
                                    ᛶᲀᲁᛲ.ᛶᛲᲁᲀ("Failed to instantiate ", str, e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            throw new RuntimeException(ᲁᛸᛵᛴ.ᛴᛱᛲᛵ("Class ", str, " wasn't found"), e3);
                        }
                    }
                    return;
                }
                return;
            case 1:
                if (r9 == ᛶᛴᛳᛲ.ON_DESTROY) {
                    ᛱᛴᲀᲁ.ᲇᛵᲀᛷ(((ᛱᛴᲀᲁ) obj).ᛵᛷᛶ());
                    return;
                }
                return;
            case 2:
                ᛵᛲᲁᲁ[] r6 = (ᛵᛲᲁᲁ[]) obj;
                if (r6.length > 0) {
                    ᛵᛲᲁᲁ r7 = r6[0];
                    throw null;
                }
                if (r6.length <= 0) {
                    return;
                }
                ᛵᛲᲁᲁ r12 = r6[0];
                throw null;
            default:
                if (r9 != ᛶᛴᛳᛲ.ON_CREATE) {
                    ᛶᲀᲁᛲ.ᛶᛱᛳᛸ(r9, "Next event must be ON_CREATE, it was ");
                    return;
                }
                r8.ᲇᛸᛵᛶ().ᛴᛱᛲᛵ(this);
                ᲈᛵᛸᛱ r13 = (ᲈᛵᛸᛱ) obj;
                if (r13.ᲈᛵᲇᛶ) {
                    return;
                }
                Bundle bundle2 = r13.ᛶᛴᛵᲁ.ᲁᛱᲇᛳ("androidx.lifecycle.internal.SavedStateHandlesProvider");
                Bundle bundle3 = ᛸᛴᛷᛷ.ᛲᛲᛸᲈ((ᲇᲀᛶᛲ[]) Arrays.copyOf(new ᲇᲀᛶᛲ[0], 0));
                Bundle bundle4 = r13.ᲇᛲᛲᛳ;
                if (bundle4 != null) {
                    bundle3.putAll(bundle4);
                }
                if (bundle2 != null) {
                    bundle3.putAll(bundle2);
                }
                r13.ᲇᛲᛲᛳ = bundle3;
                r13.ᲈᛵᲇᛶ = true;
                return;
        }
    }
}

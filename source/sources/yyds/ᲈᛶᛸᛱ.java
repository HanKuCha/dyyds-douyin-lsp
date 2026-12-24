package yyds;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᛶᛸᛱ {
    public static final ᲈᛶᛸᛱ ᛶᛴᛵᲁ;
    public static final List ᲈᛵᲇᛶ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419185057861632L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419275252174848L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419322496815104L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419421281062912L);
        ᛶᛴᛵᲁ = new ᲈᛶᛸᛱ();
        ᲈᛵᲇᛶ = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419472820670464L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419498590474240L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419524360278016L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419554425049088L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419588784787456L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419614554591232L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419640324395008L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419666094198784L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419691864002560L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419717633806336L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419743403610112L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419769173413888L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419794943217664L));
    }

    public static void ᛴᛱᛲᛵ(Context context, List list) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419008964202496L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419043323940864L);
        SharedPreferences sharedPreferences = ᛸᛲᛵᲁ(context);
        String str = ᛶᛴᛵᲁ(list);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419090568581120L), str);
        editorEdit.apply();
    }

    public static String ᛶᛴᛵᲁ(List list) {
        return ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419146403155968L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419154993090560L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419163583025152L), new ᛱᲇᲇᲀ((byte) 12), 24);
    }

    public static SharedPreferences ᛸᛲᛵᲁ(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-418807100739584L), 0);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-418897295052800L);
        return sharedPreferences;
    }

    public static String ᲇᛲᛲᛳ(Context context) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-418673956753408L);
        return ᛸᛲᛵᲁ(context).getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-418708316491776L), null);
    }

    public static void ᲇᛸᛵᛶ(Context context, String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-418442028519424L);
        SharedPreferences.Editor editorEdit = ᛸᛲᛵᲁ(context).edit();
        if (str == null) {
            editorEdit.remove(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-418476388257792L));
        } else {
            editorEdit.putString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-418575172505600L), str);
        }
        editorEdit.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [yyds.ᛶᛳᛲᲇ] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.ArrayList] */
    public static ArrayList ᲈᛵᲇᛶ(Context context) {
        ?? arrayList;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-417733358915584L);
        SharedPreferences sharedPreferences = ᛸᛲᛵᲁ(context);
        if (!sharedPreferences.getBoolean(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-417630279700480L), false)) {
            ᛴᛱᛲᛵ(context, ᲈᛵᲇᛶ);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-417681819308032L), true);
            editorEdit.apply();
        }
        String string = ᛸᛲᛵᲁ(context).getString(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-417767718653952L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-417814963294208L));
        if (string == null) {
            string = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-417827848196096L);
        }
        try {
            List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(ᛷᛶᲈᛳ.ᛲᛸᛱᛷ(string, '[', ']'), new String[]{ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-419137813221376L)}, 6);
            ArrayList arrayList2 = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(ᛷᛶᲈᛳ.ᛲᛸᛱᛷ(ᛷᛶᲈᛳ.ᛸᛸᛶᲈ((String) it.next()).toString(), '\"'));
            }
            arrayList = new ArrayList();
            for (Object obj : arrayList2) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
        } catch (Exception unused) {
            arrayList = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        }
        return new ArrayList((Collection) arrayList);
    }
}

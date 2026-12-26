package yyds;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛶᛸᛱ {
    public static final ᲈᛶᛸᛱ ᛶᛴᛵᲁ = new ᲈᛶᛸᛱ();
    public static final List ᲈᛵᲇᛶ = ᛸᲁᛴᛵ.ᲈᛴᛱᲇ("❤️ 美女", "😄 有趣", "⏰ 稍后再看", "💡 重要内容", "📚 学习", "🎵 音乐", "🎬 电影", "🍔 美食", "✈️ 旅行", "💼 工作", "🎮 游戏", "📱 科技", "🌟 灵感");

    public static String ᛶᛴᛵᲁ(List list) {
        return ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(list, ",", "[", "]", new ᛱᲇᲇᲀ((byte) 12), 24);
    }

    public static SharedPreferences ᛸᛲᛵᲁ(Context context) {
        return context.getSharedPreferences("category_preferences", 0);
    }

    public static String ᲇᛲᛲᛳ(Context context) {
        return ᛸᛲᛵᲁ(context).getString("last_selected_category", null);
    }

    public static void ᲇᛸᛵᛶ(Context context, String str) {
        SharedPreferences.Editor editorEdit = ᛸᛲᛵᲁ(context).edit();
        if (str == null) {
            editorEdit.remove("last_selected_category");
        } else {
            editorEdit.putString("last_selected_category", str);
        }
        editorEdit.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [yyds.ᛶᛳᛲᲇ] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.ArrayList] */
    public static ArrayList ᲈᛵᲇᛶ(Context context) {
        ?? arrayList;
        SharedPreferences sharedPreferences = ᛸᛲᛵᲁ(context);
        if (!sharedPreferences.getBoolean("initialized", false)) {
            ᛴᛱᛲᛵ(context, ᲈᛵᲇᛶ);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("initialized", true);
            editorEdit.apply();
        }
        String string = ᛸᛲᛵᲁ(context).getString("categories", "[]");
        if (string == null) {
            string = "[]";
        }
        try {
            List list = ᛷᛶᲈᛳ.ᛵᛵᛴ(ᛷᛶᲈᛳ.ᛲᛸᛱᛷ(string, '[', ']'), new String[]{","}, 6);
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

    public static void ᛴᛱᛲᛵ(Context context, List list) {
        SharedPreferences sharedPreferences = ᛸᛲᛵᲁ(context);
        String str = ᛶᛴᛵᲁ(list);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("categories", str);
        editorEdit.apply();
    }
}

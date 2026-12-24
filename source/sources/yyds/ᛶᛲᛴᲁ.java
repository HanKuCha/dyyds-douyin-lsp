package yyds;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛶᛲᛴᲁ {
    public static final ᛶᛲᛴᲁ ᛶᛴᛵᲁ;

    static {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133294854770688L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133324919541760L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133342099410944L);
        ᛶᛴᛵᲁ = new ᛶᛲᛴᲁ();
    }

    public static ᛵᛷᛲᛶ ᛶᛴᛵᲁ(final Context context, EditText editText, TextView textView, TextView textView2, TextView textView3, TextView textView4, ᛸᲀᛱᛶ r13) {
        String str = r13.ᛶᛴᛵᲁ;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133161710784512L)) && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133178890653696L))) {
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133217545359360L);
        }
        final ᛵᛷᛲᛶ r0 = new ᛵᛷᛲᛶ(editText, textView, textView2, textView3, textView4, str);
        String str2 = r13.ᲈᛵᲇᛶ;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132715034185728L);
        }
        editText.setText(str2);
        ᲇᛲᛲᛳ(context, r0);
        final byte b = 0;
        textView.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲈᛵᛳᛸ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                Context context2 = context;
                ᛵᛷᛲᛶ r5 = r0;
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133247610130432L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321152429330432L);
                        r5.ᛴᛱᛲᛵ = str3;
                        ᛶᛲᛴᲁ.ᛶᛴᛵᲁ.getClass();
                        ᛶᛲᛴᲁ.ᲇᛲᛲᛳ(context2, r5);
                        break;
                    default:
                        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133277674901504L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321152429330432L);
                        r5.ᛴᛱᛲᛵ = str4;
                        ᛶᛲᛴᲁ.ᛶᛴᛵᲁ.getClass();
                        ᛶᛲᛴᲁ.ᲇᛲᛲᛳ(context2, r5);
                        break;
                }
            }
        });
        final byte b2 = 1;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲈᛵᛳᛸ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                Context context2 = context;
                ᛵᛷᛲᛶ r5 = r0;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133247610130432L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321152429330432L);
                        r5.ᛴᛱᛲᛵ = str3;
                        ᛶᛲᛴᲁ.ᛶᛴᛵᲁ.getClass();
                        ᛶᛲᛴᲁ.ᲇᛲᛲᛳ(context2, r5);
                        break;
                    default:
                        String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-133277674901504L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-321152429330432L);
                        r5.ᛴᛱᛲᛵ = str4;
                        ᛶᛲᛴᲁ.ᛶᛴᛵᲁ.getClass();
                        ᛶᛲᛴᲁ.ᲇᛲᛲᛳ(context2, r5);
                        break;
                }
            }
        });
        textView3.setOnClickListener(new ᛳᲇᛷᲈ(editText, (byte) 4));
        textView4.setOnClickListener(new ᛳᲇᛷᲈ(editText, (byte) 5));
        return r0;
    }

    public static void ᲇᛲᛲᛳ(Context context, ᛵᛷᛲᛶ r11) {
        TextView textView = r11.ᲈᛵᲇᛶ;
        boolean z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r11.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132723624120320L));
        textView.setBackgroundResource(z ? 1711800586 : 1711800592);
        textView.setTextColor(context.getResources().getColor(z ? 1711669401 : 1711669495, null));
        TextView textView2 = r11.ᲇᛲᛲᛳ;
        boolean z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r11.ᛴᛱᛲᛵ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-132753688891392L));
        textView2.setBackgroundResource(z2 ? 1711800586 : 1711800592);
        textView2.setTextColor(context.getResources().getColor(z2 ? 1711669401 : 1711669495, null));
    }

    public static long ᲈᛵᲇᛶ(String str) {
        String string;
        Long l;
        if (str == null || (string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str).toString()) == null || (l = ᲇᛱᛴᛱ.ᛶᛵ(10, string)) == null) {
            return 0L;
        }
        return l.longValue();
    }
}

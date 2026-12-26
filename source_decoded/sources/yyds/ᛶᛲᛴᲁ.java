package yyds;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᛴᲁ {
    public static final ᛶᛲᛴᲁ ᛶᛴᛵᲁ = new ᛶᛲᛴᲁ();

    public static ᛵᛷᛲᛶ ᛶᛴᛵᲁ(final Context context, EditText editText, TextView textView, TextView textView2, TextView textView3, TextView textView4, ᛸᲀᛱᛶ r13) {
        String str = r13.ᛶᛴᛵᲁ;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "add") && !ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(str, "subtract")) {
            str = "direct";
        }
        final ᛵᛷᛲᛶ r0 = new ᛵᛷᛲᛶ(editText, textView, textView2, textView3, textView4, str);
        String str2 = r13.ᲈᛵᲇᛶ;
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            str2 = "0";
        }
        editText.setText(str2);
        ᲇᛲᛲᛳ(context, r0);
        final byte b = 0;
        textView.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲈᛵᛳᛸ
            /* JADX WARN: Not initialized variable reg: 0, insn: 0x0018: INVOKE (r0 I:long) STATIC call: yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long):java.lang.String A[MD:(long):java.lang.String (m)] (LINE:47), block:B:6:0x0016 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                long j;
                byte b2 = b;
                Context context2 = context;
                ᛵᛷᛲᛶ r5 = r0;
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        r5.ᛴᛱᛲᛵ = "direct";
                        ᛶᛲᛴᲁ.ᛶᛴᛵᲁ.getClass();
                        ᛶᛲᛴᲁ.ᲇᛲᛲᛳ(context2, r5);
                        break;
                    default:
                        r5.ᛴᛱᛲᛵ = "add";
                        ᛶᛲᛴᲁ.ᛶᛴᛵᲁ.getClass();
                        ᛶᛲᛴᲁ.ᲇᛲᛲᛳ(context2, r5);
                        break;
                }
            }
        });
        final byte b2 = 1;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲈᛵᛳᛸ
            /* JADX WARN: Not initialized variable reg: 0, insn: 0x0018: INVOKE (r0 I:long) STATIC call: yyds.ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(long):java.lang.String A[MD:(long):java.lang.String (m)] (LINE:47), block:B:6:0x0016 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                long j;
                byte b3 = b2;
                Context context2 = context;
                ᛵᛷᛲᛶ r5 = r0;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
                        r5.ᛴᛱᛲᛵ = "direct";
                        ᛶᛲᛴᲁ.ᛶᛴᛵᲁ.getClass();
                        ᛶᛲᛴᲁ.ᲇᛲᛲᛳ(context2, r5);
                        break;
                    default:
                        r5.ᛴᛱᛲᛵ = "add";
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
        boolean z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r11.ᛴᛱᛲᛵ, "direct");
        textView.setBackgroundResource(z ? 1711800586 : 1711800592);
        textView.setTextColor(context.getResources().getColor(z ? 1711669401 : 1711669495, null));
        TextView textView2 = r11.ᲇᛲᛲᛳ;
        boolean z2 = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r11.ᛴᛱᛲᛵ, "add");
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

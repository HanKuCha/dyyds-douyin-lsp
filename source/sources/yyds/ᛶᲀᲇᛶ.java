package yyds;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.NativeUtil;
import com.android.app.CustomRecyclerView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public class ᛶᲀᲇᛶ implements ᛱᛶᛸᲀ, ᛵᲁᲇᛶ, ᛶᲁᲀ, ᛶᛵᲈᛷ, ᛶᲀᛸᛲ, ᲇᛷᛴᛴ, ᛱᲇᛷᛷ, ᲈᛵᛶᲈ, ᛳᛳᛵᛴ, ᛲᛸᲁᛷ {
    public static final ᛶᲀᲇᛶ ᛱᛸᛷᛸ;
    public static final /* synthetic */ ᛶᲀᲇᛶ ᛲᲀᛳᛶ;
    public static final ᛵᛱᛲᲈ ᛳᲈᲁᛲ;
    public static final ᛱᛶᲁᛸ ᛵᲇᛴᲇ;
    public static final ᛶᲀᲇᛶ ᛶᛱᛳᛸ;
    public static final ᛶᲀᲇᛶ ᛸᛴᲈᛳ;
    public static final ᛶᲀᲇᛶ ᲁᛵᛵᛶ;
    public static WeakReference ᲁᲈᲁᛶ;
    public static Dialog ᲇᛵᲀᛷ;
    public static final ᛶᲀᲇᛶ ᲇᲀᛴᛸ;
    public static final ᛶᲀᲇᛶ ᲇᲈᛷᲈ;
    public static final /* synthetic */ ᛶᲀᲇᛶ ᲈᛴᛱᲇ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public static final ᛶᲀᲇᛶ ᛲᛲᛸᲈ = new ᛶᲀᲇᛶ(0);
    public static final ᛳᛸᛷᛴ ᛸᛳᛱᛷ = new ᛳᛸᛷᛴ(-1.0f, -1.0f);
    public static final ᛳᛸᛷᛴ ᲀᛵᛵᲁ = new ᛳᛸᛷᛴ(0.0f, -1.0f);
    public static final ᛳᛸᛷᛴ ᛷᲈᛸᲀ = new ᛳᛸᛷᛴ(1.0f, -1.0f);
    public static final ᛳᛸᛷᛴ ᲁᲈᛳᛸ = new ᛳᛸᛷᛴ(-1.0f, 0.0f);
    public static final ᛳᛸᛷᛴ ᛶᛲᲁᲀ = new ᛳᛸᛷᛴ(0.0f, 0.0f);
    public static final ᛳᛸᛷᛴ ᲁᛱᲇᛳ = new ᛳᛸᛷᛴ(1.0f, 0.0f);
    public static final ᛳᛸᛷᛴ ᛲᛴᲁᛷ = new ᛳᛸᛷᛴ(-1.0f, 1.0f);
    public static final ᛳᛸᛷᛴ ᲇᲈᛱᛵ = new ᛳᛸᛷᛴ(0.0f, 1.0f);
    public static final ᛳᛸᛷᛴ ᛵᛷᛶ = new ᛳᛸᛷᛴ(1.0f, 1.0f);
    public static final ᛵᛳᛵ ᛸᛳᛶᲁ = new ᛵᛳᛵ(-1.0f);
    public static final ᛵᛳᛵ ᲁᛵᲀᛵ = new ᛵᛳᛵ(0.0f);
    public static final ᲈᛳᛷᛴ ᲈᛶᛱᛳ = new ᲈᛳᛷᛴ(-1.0f);

    static {
        new ᲈᛳᛷᛴ(0.0f);
        ᛵᲇᛴᲇ = new ᛱᛶᲁᛸ((byte) 5);
        ᛸᛴᲈᛳ = new ᛶᲀᲇᛶ((byte) 3);
        ᲈᛴᛱᲇ = new ᛶᲀᲇᛶ((byte) 4);
        ᛶᛱᛳᛸ = new ᛶᲀᲇᛶ((byte) 6);
        ᲇᲈᛷᲈ = new ᛶᲀᲇᛶ((byte) 7);
        ᛳᲈᲁᛲ = new ᛵᛱᛲᲈ();
        ᛲᲀᛳᛶ = new ᛶᲀᲇᛶ((byte) 9);
        ᲁᛵᛵᛶ = new ᛶᲀᲇᛶ((byte) 10);
        ᲇᲀᛴᛸ = new ᛶᲀᲇᛶ((byte) 12);
        ᛱᛸᛷᛸ = new ᛶᲀᲇᛶ((byte) 13);
    }

    public /* synthetic */ ᛶᲀᲇᛶ(byte b) {
        this.ᛴᛱᛲᛵ = b;
    }

    public static final void ᛱᛸᛷᛸ(TextView textView, ᛶᲀᛳᛲ r16, TextView textView2, TextView textView3, TextView textView4, ᛷᛷᛳᛸ r20, Context context) {
        ᲇᛵᲀᛷ(r20, context, textView, 0, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1174562431045632L), ((ᲈᛶᲈᲇ) r16.ᛴᛱᛲᛵ).ᛶᛴᛵᲁ);
        ᲇᛵᲀᛷ(r20, context, textView2, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1174575315947520L), ((ᲈᛶᲈᲇ) r16.ᛴᛱᛲᛵ).ᲈᛵᲇᛶ);
        ᲇᛵᲀᛷ(r20, context, textView3, 2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1174588200849408L), ((ᲈᛶᲈᲇ) r16.ᛴᛱᛲᛵ).ᲇᛲᛲᛳ);
        ᲇᛵᲀᛷ(r20, context, textView4, 3, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1174601085751296L), ((ᲈᛶᲈᲇ) r16.ᛴᛱᛲᛵ).ᛸᛲᛵᲁ);
    }

    public static ᛴᛳᲈᛲ ᛲᛴᲁᛷ(String str, String str2, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-427195171868672L);
        LinkedHashMap linkedHashMap = ᛳᛱᛷᲁ.ᛶᛴᛵᲁ;
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        String str3 = (String) linkedHashMap.get(ᛴᲁᲀᛱ.ᛶᛱᛳᛸ(str));
        if (str3 == null) {
            ᲈᛴᛱᲇ(str, str2, z);
            return null;
        }
        int i = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(str3, "->", 0, false, 6);
        if (i == -1) {
            return new ᛱᛳᛳᛵ(str3);
        }
        return ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(str3, ":", i + 1, false, 4) == -1 ? new ᲁᛷᲁᛳ(str3) : new ᛱᲀᛳᲀ(str3);
    }

    public static final void ᛲᲀᛳᛶ(ᛶᲀᛳᛲ r7, ᛷᛷᛳᛸ r8, ᛶᲀᛳᛲ r9, ᛷᛷᛳᛸ r10, ᛸᛴᲇ r11, final ᛲᲁᛶᛱ r12, final boolean z) {
        if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(r12.ᲇᛸᛵᛶ) || ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r12.ᲇᛸᛵᛶ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1175679122542592L))) {
            String str = (String) r7.ᛴᛱᛲᛵ;
            final int i = r8.ᛴᛱᛲᛵ;
            String str2 = (String) r9.ᛴᛱᛲᛵ;
            final int i2 = r10.ᛴᛱᛲᛵ;
            r11.ᛶᛵ(str, 0, Integer.MAX_VALUE, i, str2, new ᲀᛸᲁᛱ() { // from class: yyds.ᲀᲀᛸᲁ
                static {
                    NativeUtil.classesInit0(159);
                }

                @Override // yyds.ᲀᛸᲁᛱ
                public final native Object ᲁᲈᲁᛶ(Object obj);
            });
            return;
        }
        synchronized (ᲁᲀᛲ.ᛶᛴᛵᲁ) {
            ᲁᲀᛲ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-636918424932352L));
        }
        Map map = ᛷᛱᛱ.ᛶᛴᛵᲁ;
        String str3 = r12.ᛸᛲᛵᲁ;
        String str4 = z ? r12.ᲇᛸᛵᛶ : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1175692007444480L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-624115127422976L);
        ᛷᛱᛱ.ᲀᛵᛵᲁ(str3, str4, null, null);
    }

    public static final void ᛳᲈᲁᛲ(Context context, ᛷᛲᲁᛶ r12, ᛸᛴᲇ r13, CustomRecyclerView customRecyclerView, LinearLayout linearLayout, LinearLayout linearLayout2, ᛶᲀᲇᲁ r17) {
        ᲈᛶᛸᛱ.ᛶᛴᛵᲁ.getClass();
        ArrayList arrayList = ᲈᛶᛸᛱ.ᲈᛵᲇᛶ(context);
        ((TextView) r13.ᲁᲈᲁᛶ).setText(arrayList.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1177444354101248L));
        if (arrayList.isEmpty()) {
            customRecyclerView.setVisibility(8);
            linearLayout.setVisibility(0);
            linearLayout2.setVisibility(8);
        } else {
            customRecyclerView.setVisibility(0);
            linearLayout.setVisibility(8);
            linearLayout2.setVisibility(0);
            customRecyclerView.setAdapter(new ᲇᛲᛷᲈ(context, arrayList, new ᛵᲇᲈᛲ(context, r17, r12, r13, customRecyclerView, linearLayout, linearLayout2), new ᛵᲇᲈᛲ(context, r12, r13, customRecyclerView, linearLayout, linearLayout2, r17)));
        }
    }

    public static void ᛵᲇᛴᲇ(Context context, String str, String str2) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432173038964736L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432207398703104L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432224578572288L);
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432254643343360L));
            sb.append(Uri.encode(str));
            if (!ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                sb.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432349132623872L));
                sb.append(Uri.encode(str2));
            }
            ᲈᛶᛱᛳ(context, sb.toString());
        } catch (Exception e) {
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432409262166016L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
            ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
            ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432439326937088L) + e.getMessage());
        }
    }

    public static void ᛶᛱᛳᛸ(Context context, String str, String str2, String str3, String str4, ᛶᲀᲇᲁ r13, int i) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        int i2 = (i & 32) != 0 ? 1711800585 : 1711800432;
        Dialog dialog = new Dialog(context);
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062494, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(1711867164);
        EditText editText = (EditText) viewInflate.findViewById(1711866375);
        TextView textView2 = (TextView) viewInflate.findViewById(1711866050);
        ((TextView) viewInflate.findViewById(1711867165)).setText(str);
        if (str2 == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str2);
            textView.setVisibility(0);
        }
        if (str3 == null) {
            editText.setVisibility(8);
        } else {
            editText.setText(str3);
            editText.setSelection(str3.length());
            editText.setVisibility(0);
        }
        textView2.setText(str4);
        textView2.setBackgroundResource(i2);
        ((TextView) viewInflate.findViewById(1711866049)).setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 17));
        textView2.setOnClickListener(new ᛲᲈᲁᛷ((Object) textView2, (Object) editText, (Object) r13, (Object) dialog, (byte) 22));
        editText.setOnEditorActionListener(new ᲀᲈᛴᛲ(textView2, (byte) 0));
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
        }
        dialog.setOnShowListener(new ᛸᛴᲈᛳ(dialog, (byte) 4));
        dialog.setOnDismissListener(new ᲈᛴᛱᲇ(dialog, (byte) 4));
        dialog.show();
        int i3 = context.getResources().getDisplayMetrics().widthPixels;
        float f = context.getResources().getDisplayMetrics().density;
        int iMin = Math.min(i3 - ((int) (40.0f * f)), (int) (360.0f * f));
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setLayout(iMin, -2);
        }
    }

    public static ᲁᛷᲁᛳ ᛸᛳᛶᲁ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-427092092653568L);
        return (ᲁᛷᲁᛳ) ᛲᛴᲁᛷ(str, null, true);
    }

    public static final void ᲀᲈᛳᲁ(ᛷᛷᛳᛸ r18, TextView textView, Context context, TextView textView2, ᛸᛴᲇ r22, TextView textView3, CustomRecyclerView customRecyclerView, CustomRecyclerView customRecyclerView2, LinearLayout linearLayout, int i) {
        ᛲᲁᲇᛱ r8 = (ᛲᲁᲇᛱ) r22.ᲁᲈᲁᛶ;
        r18.ᛴᛱᛲᛵ = i;
        if (i == 0) {
            textView.setBackgroundResource(1711800501);
            textView.setTextColor(context.getResources().getColor(1711669547, null));
            textView2.setBackgroundResource(1711800500);
            textView2.setTextColor(context.getResources().getColor(1711669509, null));
            ᲁᛵᲇᛳ r0 = new ᲁᛵᲇᛳ((Object) textView3, (Object) r22, (Object) context, (Object) customRecyclerView, (Object) customRecyclerView2, (Object) linearLayout, (byte) 7);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331427521597440L);
            ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r8, new ᛳᲁᛱᲀ(r22, r0, null, (byte) 6));
            return;
        }
        textView2.setBackgroundResource(1711800501);
        textView2.setTextColor(context.getResources().getColor(1711669547, null));
        textView.setBackgroundResource(1711800500);
        textView.setTextColor(context.getResources().getColor(1711669509, null));
        ᛴᲁᛱᛳ r11 = new ᛴᲁᛱᛳ(textView3, context, customRecyclerView2, customRecyclerView, linearLayout, (byte) 2);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331990162313216L);
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r8, new ᛳᲁᛱᲀ(r22, r11, null, (byte) 7));
    }

    public static final void ᲁᛵᛵᛶ(ᛷᛷᛳᛸ r16, ᛸᛴᲇ r17, ᛶᲀᛳᛲ r18, ᛶᲀᛳᛲ r19, ᛷᛷᛳᛸ r20, ᛶᲀᛳᛲ r21, TextView textView, TextView textView2, TextView textView3, TextView textView4, Context context, ᛷᛷᛳᛸ r27, ᛶᲀᛳᛲ r28, ᛶᲀᛳᛲ r29, LinearLayout linearLayout, ᛶᛸᲁᛴ r31) {
        int i = r16.ᛴᛱᛲᛵ + 1;
        r16.ᛴᛱᛲᛵ = i;
        String str = (String) r18.ᛴᛱᛲᛵ;
        ᲁᛲᲁᲀ r0 = new ᲁᛲᲁᲀ(i, r16, r21, textView, textView2, textView3, textView4, r20, context);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331612205191168L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331646564929536L);
        ᛲᲁᲇᛱ r13 = (ᛲᲁᲇᛱ) r17.ᲁᲈᲁᛶ;
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r13, new ᛶᛴᛷᲀ(r17, str, r0, null, (byte) 8));
        String str2 = (String) r18.ᛴᛱᛲᛵ;
        int i2 = r20.ᛴᛱᛲᛵ;
        ᲁᛲᲁᲀ r1 = new ᲁᛲᲁᲀ(i, r16, r27, r28, r19, r29, context, linearLayout, r31);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331685219635200L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1331719579373568L);
        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, r13, new ᲀᲁᛳᲇ(r17, str2, i2, r1, null));
    }

    public static ᛱᛴᲇᛲ ᲁᛵᲀᛵ(String str) {
        ᛱᛴᲇᛲ r0 = new ᛱᛴᲇᛲ(str);
        ᛱᛴᲇᛲ.ᛸᛲᛵᲁ.put(str, r0);
        return r0;
    }

    public static List ᲁᲈᛳᛸ(String str, String str2, boolean z) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-427233826574336L);
        LinkedHashMap linkedHashMap = ᛳᛱᛷᲁ.ᛶᛴᛵᲁ;
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        String str3 = (String) linkedHashMap.get(ᛴᲁᲀᛱ.ᛶᛱᛳᛸ(str));
        ᛶᛳᛲᲇ r1 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (str3 == null) {
            ᲈᛴᛱᲇ(str, str2, z);
            return r1;
        }
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-430833009168384L);
        String string = ᛷᛶᲈᛳ.ᛸᛸᛶᲈ(str3).toString();
        if (string.length() == 0) {
            return r1;
        }
        if (!ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(string, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-430880253808640L), false)) {
            int i = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(string, "->", 0, false, 6);
            return Collections.singletonList(i == -1 ? new ᛱᛳᛳᛵ(string) : ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(string, ":", i + 1, false, 4) == -1 ? new ᲁᛷᲁᛳ(string) : new ᛱᲀᛳᲀ(string));
        }
        JSONArray jSONArray = new JSONArray(string);
        ᛸᛴᛵᲈ r5 = new ᛸᛴᛵᲈ(jSONArray.length());
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            String string2 = jSONArray.getString(i2);
            ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-430888843743232L);
            int i3 = ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(string2, "->", 0, false, 6);
            r5.add(i3 == -1 ? new ᛱᛳᛳᛵ(string2) : ᛷᛶᲈᛳ.ᲇᛳᛸᛱ(string2, ":", i3 + 1, false, 4) == -1 ? new ᲁᛷᲁᛳ(string2) : new ᛱᲀᛳᲀ(string2));
        }
        return ᛸᲁᛴᛵ.ᛸᛲᛵᲁ(r5);
    }

    public static final void ᲇᛵᲀᛷ(ᛷᛷᛳᛸ r0, Context context, TextView textView, int i, String str, int i2) {
        boolean z = r0.ᛴᛱᛲᛵ == i;
        textView.setText(str + ' ' + i2);
        textView.setBackgroundResource(z ? 1711800499 : 1711800500);
        textView.setTextColor(context.getColor(z ? 1711669384 : 1711669509));
        textView.setTypeface(z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x010b  */
    /* JADX WARN: Code duplicated, block: B:23:0x010f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0117  */
    /* JADX WARN: Code duplicated, block: B:27:0x011b  */
    /* JADX WARN: Code duplicated, block: B:30:0x013b  */
    /* JADX WARN: Code duplicated, block: B:39:0x014d A[SYNTHETIC] */
    public static final void ᲇᲀᛴᛸ(LinearLayout linearLayout, ᛷᛷᛳᛸ r19, ᛶᲀᛳᛲ r20, ᛶᲀᛳᛲ r21, Context context, ᛶᛸᲁᛴ r23, ᛶᲀᛳᛲ r24) throws Throwable {
        long j;
        String str;
        int i;
        int i2;
        LinearLayout.LayoutParams layoutParams;
        linearLayout.removeAllViews();
        ᛷᛷᛳᛸ r5 = r19;
        Throwable th = null;
        List listSingletonList = Collections.singletonList(new ᲇᲀᛶᛲ(null, Integer.valueOf(r5.ᛴᛱᛲᛵ)));
        ᛶᲀᛳᛲ r6 = r20;
        Iterable<ᛲᲁᲇᛶ> iterable = (Iterable) r6.ᛴᛱᛲᛵ;
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(iterable, 10));
        for (ᛲᲁᲇᛶ r3 : iterable) {
            arrayList.add(new ᲇᲀᛶᛲ(r3.ᛶᛴᛵᲁ, Integer.valueOf(r3.ᲈᛵᲇᛶ)));
        }
        int i3 = 0;
        for (Object obj : ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(listSingletonList, arrayList)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                Throwable th2 = th;
                ᛸᲁᛴᛵ.ᛵᛱᛲᛴ();
                throw th2;
            }
            ᲇᲀᛶᛲ r0 = (ᲇᲀᛶᛲ) obj;
            String str2 = (String) r0.ᛴᛱᛲᛵ;
            int iIntValue = ((Number) r0.ᛲᛲᛸᲈ).intValue();
            boolean z = ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r21.ᛴᛱᛲᛵ, str2);
            if (str2 != null) {
                if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str2)) {
                    j = -1174532366274560L;
                } else {
                    str = str2;
                }
                Throwable th3 = th;
                TextView textView = new TextView(context);
                textView.setText(str + ' ' + iIntValue);
                textView.setGravity(17);
                textView.setIncludeFontPadding(false);
                textView.setMinHeight(((Number) r23.ᲁᲈᲁᛶ(28)).intValue());
                textView.setSingleLine();
                textView.setTextSize(2, 13.0f);
                textView.setPadding(((Number) r23.ᲁᲈᲁᛶ(14)).intValue(), ((Number) r23.ᲁᲈᲁᛶ(5)).intValue(), ((Number) r23.ᲁᲈᲁᛶ(14)).intValue(), ((Number) r23.ᲁᲈᲁᛶ(5)).intValue());
                if (z) {
                    i = 1711800499;
                } else {
                    i = 1711800500;
                }
                textView.setBackgroundResource(i);
                if (z) {
                    i2 = 1711669384;
                } else {
                    i2 = 1711669509;
                }
                textView.setTextColor(context.getColor(i2));
                textView.setOnClickListener(new ᲁᛴᛷᛴ(r21, str2, r24, linearLayout, r5, r6, context, r23));
                layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i3 > 0) {
                    layoutParams.leftMargin = ((Number) r23.ᲁᲈᲁᛶ(8)).intValue();
                }
                linearLayout.addView(textView, layoutParams);
                r5 = r19;
                r6 = r20;
                i3 = i4;
                th = th3;
            } else {
                j = -1174549546143744L;
            }
            str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(j);
            Throwable th4 = th;
            TextView textView2 = new TextView(context);
            textView2.setText(str + ' ' + iIntValue);
            textView2.setGravity(17);
            textView2.setIncludeFontPadding(false);
            textView2.setMinHeight(((Number) r23.ᲁᲈᲁᛶ(28)).intValue());
            textView2.setSingleLine();
            textView2.setTextSize(2, 13.0f);
            textView2.setPadding(((Number) r23.ᲁᲈᲁᛶ(14)).intValue(), ((Number) r23.ᲁᲈᲁᛶ(5)).intValue(), ((Number) r23.ᲁᲈᲁᛶ(14)).intValue(), ((Number) r23.ᲁᲈᲁᛶ(5)).intValue());
            if (z) {
                i = 1711800499;
            } else {
                i = 1711800500;
            }
            textView2.setBackgroundResource(i);
            if (z) {
                i2 = 1711669384;
            } else {
                i2 = 1711669509;
            }
            textView2.setTextColor(context.getColor(i2));
            textView2.setOnClickListener(new ᲁᛴᛷᛴ(r21, str2, r24, linearLayout, r5, r6, context, r23));
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i3 > 0) {
                layoutParams.leftMargin = ((Number) r23.ᲁᲈᲁᛶ(8)).intValue();
            }
            linearLayout.addView(textView2, layoutParams);
            r5 = r19;
            r6 = r20;
            i3 = i4;
            th = th4;
        }
    }

    public static void ᲇᲈᛷᲈ(Context context, ᛶᲀᲇᲁ r19, ᛷᛲᲁᛶ r20) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1173845171507200L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1173879531245568L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1173956840656896L);
        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
        Dialog dialog = new Dialog(context, R.style.Theme.Translucent.NoTitleBar);
        View viewInflate = ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062496, (ViewGroup) null, false);
        int i = 1711866046;
        if (((TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866046)) != null) {
            if (((EditText) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866377)) == null) {
                i = 1711866377;
            } else if (((ImageView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866557)) != null) {
                int i2 = 1711866615;
                LinearLayout linearLayout = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866615);
                if (linearLayout != null) {
                    i2 = 1711866619;
                    LinearLayout linearLayout2 = (LinearLayout) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866619);
                    if (linearLayout2 != null) {
                        i2 = 1711866873;
                        CustomRecyclerView customRecyclerView = (CustomRecyclerView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711866873);
                        if (customRecyclerView != null) {
                            i2 = 1711867166;
                            TextView textView = (TextView) ᛲᛸᛸᛲ.ᛶᛲᲁᲀ(viewInflate, 1711867166);
                            if (textView != null) {
                                LinearLayout linearLayout3 = (LinearLayout) viewInflate;
                                ᛸᛴᲇ r4 = new ᛸᛴᲇ(linearLayout3, linearLayout, linearLayout2, customRecyclerView, textView);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1174042740002816L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1174098574577664L);
                                dialog.setContentView(linearLayout3);
                                Window window = dialog.getWindow();
                                if (window != null) {
                                    window.setGravity(80);
                                    window.setLayout(-1, (int) (((double) context.getResources().getDisplayMetrics().heightPixels) * 0.85d));
                                    window.setWindowAnimations(R.style.Animation.InputMethod);
                                }
                                ImageView imageView = (ImageView) linearLayout3.findViewById(1711866557);
                                if (imageView != null) {
                                    imageView.setOnClickListener(new ᛶᛱᛳᛸ(dialog, (byte) 19));
                                }
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1174154409152512L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1174210243727360L);
                                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1174304733007872L);
                                customRecyclerView.setLayoutManager(new LinearLayoutManager(1));
                                new ᲇᛷᛱᛴ(new ᛶᛸᛲᲇ(new ᲇᲇᛱᛱ(), context, r20)).ᛲᛲᛸᲈ(customRecyclerView);
                                ᛳᲈᲁᛲ(context, r20, r4, customRecyclerView, linearLayout2, linearLayout, r19);
                                EditText editText = (EditText) linearLayout3.findViewById(1711866377);
                                TextView textView2 = (TextView) linearLayout3.findViewById(1711866046);
                                textView2.setOnClickListener(new ᲁᛴᛷᛴ(editText, context, r20, r4, customRecyclerView, linearLayout2, linearLayout, r19, (byte) 3));
                                editText.setOnEditorActionListener(new ᲀᲈᛴᛲ(textView2, (byte) 1));
                                dialog.setOnShowListener(new ᛸᛴᲈᛳ(dialog, (byte) 7));
                                dialog.setOnDismissListener(new ᲈᛴᛱᲇ(dialog, (byte) 7));
                                dialog.show();
                                return;
                            }
                        }
                    }
                }
                i = i2;
            } else {
                i = 1711866557;
            }
        }
        ᛱᛶᲁᛸ.ᛶᛲᲁᲀ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1428854559739904L).concat(viewInflate.getResources().getResourceName(i)));
    }

    public static void ᲈᛴᛱᲇ(String str, String str2, boolean z) {
        Object next;
        if (z) {
            if (str2 == null) {
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-428500841926656L);
                Iterator it = ᛴᲈᛵᛷ.ᛵᲈᛸᲈ.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((ᛴᲈᛵᛷ) next).ᛴᛱᛲᛵ.equals(str));
                ᛴᲈᛵᛷ r5 = (ᛴᲈᛵᛷ) next;
                str2 = r5 != null ? r5.ᛲᛲᛸᲈ : ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-428518021795840L);
            }
            String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-427272481280000L) + str + ' ' + str2;
            if (ᲁᛸᛵᛴ.ᲇᛲᛲᛳ(-940667102040064L, str3, -940568317792256L) != 0) {
                int length = str3.length();
                int i = 0;
                while (i < length) {
                    int i2 = i + 2000;
                    if (i2 > length) {
                        i2 = length;
                    }
                    String strSubstring = str3.substring(i, i2);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940602677530624L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᛸᛴᲈᛳ(strSubstring);
                    i = i2;
                }
            }
            ᛸᛳᛱ r3 = ᛸᛳᛱ.ᛶᛴᛵᲁ;
        }
    }

    public static void ᲈᛶᛱᛳ(Context context, String str) {
        Object obj;
        Class cls = ᲈᛱᛳᛳ.ᲇᛲᛲᛳ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-431696297594880L), null, 3);
        if (cls != null) {
            int i = ᲀᛱᲇᛵ.ᛶᛴᛵᲁ;
            ᛷᛲᛴᛵ r0 = ᛱᛵᲀᛸ.ᛱᛸᛷᛸ(cls);
            ((ᛷᛵᲁᛶ) r0.ᛲᛲᛸᲈ).ᛸᛲᛵᲁ = 2;
            ᛱᛱᛷᛲ r1 = r0.ᛳᲈᲁᛲ();
            r1.ᛲᛲᛸᲈ(ᲀᛴᛷᛲ.ᛲᛲᛸᲈ, ᲀᛴᛷᛲ.ᛸᛳᛱᛷ);
            r1.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-431838031515648L);
            r1.ᲁᲈᲁᛶ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-431885276155904L), ᲁᲇᛸᲁ.ᛶᛴᛵᲁ(String.class));
            r1.ᲇᲀᛴᛸ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-431988355371008L);
            ᛴᛳᲁᛳ r2 = (ᛴᛳᲁᛳ) ᲈᛴᛱᛵ.ᲈᛴᛸᲀ(r1.ᛶᛴᛵᲁ());
            if (r2 != null && (obj = r2.ᛵᛸᛵᛴ(context, str)) != null) {
                ᛳᛵᛵᛵ.ᛲᛲᛸᲈ.getClass();
                ᛳᛲᛴᲀ.ᲁᛵᛵᛶ(obj, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432151564128256L), new Object[0]);
                return;
            }
        }
        ᛶᲀᲁᛲ.ᛲᛴᲁᛷ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432125794324480L));
    }

    public final String toString() {
        switch (this.ᛴᛱᛲᛵ) {
            case 24:
                return "CompositionErrorContext";
            default:
                return super.toString();
        }
    }

    @Override // yyds.ᲇᛷᛴᛴ
    public final void ᛲᛲᛸᲈ(int i) {
    }

    @Override // yyds.ᛶᲀᛸᛲ
    public final void ᛴᛱᛲᛵ(ArrayList arrayList) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-110707621761024L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-110759161368576L);
        arrayList.isEmpty();
    }

    public final synchronized ᛱᛴᲇᛲ ᛵᛷᛶ(String str) {
        ᛱᛴᲇᛲ r1;
        String strConcat;
        LinkedHashMap linkedHashMap = ᛱᛴᲇᛲ.ᛸᛲᛵᲁ;
        r1 = (ᛱᛴᲇᛲ) linkedHashMap.get(str);
        if (r1 == null) {
            if (ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "TLS_", false)) {
                strConcat = "SSL_".concat(str.substring(4));
            } else {
                strConcat = ᲇᛱᛴᛱ.ᲇᛱᲈᛵ(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str;
            }
            r1 = (ᛱᛴᲇᛲ) linkedHashMap.get(strConcat);
            if (r1 == null) {
                r1 = new ᛱᛴᲇᛲ(str);
            }
            linkedHashMap.put(str, r1);
        }
        return r1;
    }

    @Override // yyds.ᲈᛵᛶᲈ
    public final void ᛶᛲᲁᲀ(ᲀᛱᲀᲀ r1, ᛸᲀᲈᛷ r2) {
    }

    @Override // yyds.ᲇᛷᛴᛴ
    public final Bitmap ᛶᛴᛵᲁ(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    public final void ᛷᲈᛸᲀ(ᲈᛵᲈᲈ r1) {
        r1.ᛶᛱᛳᛸ();
    }

    @Override // yyds.ᲇᛷᛴᛴ
    public final Bitmap ᛸᛲᛵᲁ(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // yyds.ᛳᛳᛵᛴ
    public final void ᛸᛳᛱᛷ(Bitmap bitmap, ᲇᛷᛴᛴ r2) {
    }

    @Override // yyds.ᛶᲁᲀ
    public final ᛳᛶᛴᲁ ᲀᛵᛵᲁ(ᛳᛶᛴᲁ r1, ᛲᛷᛴᛶ r2) {
        return r1;
    }

    @Override // yyds.ᛱᲇᛷᛷ
    public final ᛲᲇᛶᛲ ᲁᛱᲇᛳ(ᛸᲀᲈᛷ r2) {
        switch (this.ᛴᛱᛲᛵ) {
            case 21:
                return new ᲀᛵᛷᛴ(new ᛴᛶᛲᲀ((byte) 21), (byte) 0);
            default:
                return new ᛱᛶᛷᛷ((byte) 1);
        }
    }

    @Override // yyds.ᲇᛷᛴᛴ
    public final void ᲁᲈᲁᛶ() {
    }

    @Override // yyds.ᲈᛵᛶᲈ
    public final File ᲇᛲᛲᛳ(ᲀᛱᲀᲀ r1) {
        return null;
    }

    public void ᲇᛸᛵᛶ(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // yyds.ᛳᛳᛵᛴ
    public final void ᲇᲈᛱᛵ() {
    }

    @Override // yyds.ᛲᛸᲁᛷ
    public final void ᲈᛵᲇᛶ(Object obj) {
    }
}

package yyds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲇᲀᲇᛸ extends ᲈᛵᛶᛴ {
    public final ᛶᛸᛶᛳ ᛸᛲᛵᲁ;
    public final Context ᲇᛲᛲᛳ;
    public final ᛶᛸᛶᛳ ᲇᛸᛵᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲇᲀᲇᛸ(Context context, ᛶᛸᛶᛳ r4, ᛶᛸᛶᛳ r5) {
        super(new ᛱᲇᲁᛳ((byte) 1));
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424145745088512L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424180104826880L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424210169597952L);
        this.ᲇᛲᛲᛳ = context;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = r5;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424248824303616L);
        return new ᲇᛷᛲᲇ(this, ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ).inflate(1712062590, viewGroup, false));
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r10, int i) {
        String string;
        List listSingletonList;
        List listSingletonList2;
        int i2;
        String str;
        ᲇᛷᛲᲇ r11 = (ᲇᛷᛲᲇ) r10;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424278889074688L);
        Object obj = this.ᲈᛵᲇᛶ.ᛴᛱᛲᛵ.get(i);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-424308953845760L);
        final ᲀᛷᛶᛳ r9 = (ᲀᛷᛶᛳ) obj;
        ImageView imageView = r11.ᛲᲀᛳᛶ;
        final ᲇᲀᲇᛸ r0 = r11.ᲇᲀᛴᛸ;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333622249885696L);
        r11.ᲈᛶᛱᛳ.setText(r9.ᲁᲈᛳᛸ());
        r11.ᛵᲇᛴᲇ.setText((!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᲁᛱᲇᛳ(), Boolean.TRUE) || (str = r9.ᛲᛴᲁᛷ()) == null || ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str)) ? r9.ᛸᛲᛵᲁ() + '-' + r9.ᲇᛲᛲᛳ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333686674395136L) : r9.ᛸᛲᛵᲁ() + '-' + r9.ᲇᛲᛲᛳ() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333648019689472L) + r9.ᛲᛴᲁᛷ());
        List list = r9.ᛶᛲᲁᲀ();
        List<ᛳᛵᛳ> list2 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
        if (list == null) {
            list = list2;
        }
        int size = list.size();
        List list3 = r9.ᲇᛸᛵᛶ();
        if (list3 == null) {
            list3 = list2;
        }
        int size2 = list3.size();
        TextView textView = r11.ᛸᛴᲈᛳ;
        ᲁᲇᛵᛱ r5 = ᲁᲇᛵᛱ.ᛶᛴᛵᲁ;
        String str2 = r9.ᲈᛵᲇᛶ();
        r5.getClass();
        String str3 = ᲁᲇᛵᛱ.ᲈᛵᲇᛶ(str2);
        if (str3.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333699559297024L))) {
            StringBuilder sb = new StringBuilder();
            sb.append(size2);
            string = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-1333725329100800L, sb);
        } else if (str3.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333742508969984L))) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(size);
            sb2.append(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333768278773760L));
            sb2.append(size2);
            string = ᲁᛴᛸᛱ.ᛶᛲᲁᲀ(-1333789753610240L, sb2);
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(size);
            sb3.append((char) 26465);
            string = sb3.toString();
        }
        textView.setText(string);
        List list4 = r9.ᛶᛲᲁᲀ();
        List list5 = list4;
        if (list4 == null) {
            list5 = list2;
        }
        List list6 = r9.ᲇᛸᛵᛶ();
        if (list6 != null) {
            list2 = list6;
        }
        ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list2, 10));
        for (ᛳᛵᛳ r4 : list2) {
            StringBuilder sb4 = new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333806933479424L));
            String str4 = r4.ᛶᛴᛵᲁ();
            if (ᛷᛶᲈᛳ.ᛲᲁᛷᛶ(str4)) {
                str4 = r4.ᲇᛲᛲᛳ();
            }
            sb4.append(str4);
            arrayList.add(sb4.toString());
        }
        TextView textView2 = r11.ᲈᛴᛱᲇ;
        ᲁᲇᛵᛱ r6 = ᲁᲇᛵᛱ.ᛶᛴᛵᲁ;
        String str5 = r9.ᲈᛵᲇᛶ();
        r6.getClass();
        String str6 = ᲁᲇᛵᛱ.ᲈᛵᲇᛶ(str5);
        if (str6.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333832703283200L))) {
            boolean zIsEmpty = arrayList.isEmpty();
            listSingletonList2 = arrayList;
            if (zIsEmpty) {
                listSingletonList2 = Collections.singletonList(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333858473086976L));
            }
        } else {
            if (str6.equals(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333879947923456L))) {
                ArrayList arrayList2 = ᲈᛴᛱᛵ.ᲈᛵᛷᛶ(list5, arrayList);
                boolean zIsEmpty2 = arrayList2.isEmpty();
                listSingletonList = arrayList2;
                if (zIsEmpty2) {
                    listSingletonList = Collections.singletonList(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333905717727232L));
                }
            } else {
                boolean zIsEmpty3 = list5.isEmpty();
                listSingletonList = list5;
                if (zIsEmpty3) {
                    listSingletonList = Collections.singletonList(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333927192563712L));
                }
            }
            listSingletonList2 = listSingletonList;
        }
        textView2.setText(ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(listSingletonList2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333948667400192L), null, null, null, 62));
        List list7 = ᛵᛷᛳᛵ.ᲈᛵᲇᛶ();
        final byte b = 0;
        if (list7.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it = list7.iterator();
            i2 = 0;
            while (it.hasNext()) {
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲈᛶᛶᛱ) it.next()).ᲇᛸᛵᛶ(), r9.ᲀᛵᛵᲁ()) && (i2 = i2 + 1) < 0) {
                    ᛸᲁᛴᛵ.ᛷᲀᛴᛱ();
                    throw null;
                }
            }
        }
        TextView textView3 = r11.ᲇᲈᛷᲈ;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(i2);
        sb5.append((char) 20010);
        textView3.setText(sb5.toString());
        r11.ᛶᛱᛳᛸ.setOnClickListener(new ᛵᲇᛴᲇ(r11, (byte) 5));
        r11.ᛳᲈᲁᛲ.setOnClickListener(new View.OnClickListener(r0) { // from class: yyds.ᛴᲁᛷᛶ
            public final /* synthetic */ ᲇᲀᲇᛸ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = r0;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ᲀᛷᛶᛳ r1 = r9;
                ᲇᲀᲇᛸ r2 = this.ᛲᛲᛸᲈ;
                switch (b2) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        r2.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(r1);
                        break;
                    default:
                        r2.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(r1);
                        break;
                }
            }
        });
        final byte b2 = 1;
        imageView.setOnClickListener(new View.OnClickListener(r0) { // from class: yyds.ᛴᲁᛷᛶ
            public final /* synthetic */ ᲇᲀᲇᛸ ᛲᛲᛸᲈ;

            {
                this.ᛲᛲᛸᲈ = r0;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ᲀᛷᛶᛳ r1 = r9;
                ᲇᲀᲇᛸ r2 = this.ᛲᛲᛸᲈ;
                switch (b3) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        r2.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(r1);
                        break;
                    default:
                        r2.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(r1);
                        break;
                }
            }
        });
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r9.ᲀᛵᛵᲁ(), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1333957257334784L))) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
    }
}

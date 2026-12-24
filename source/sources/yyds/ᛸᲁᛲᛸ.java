package yyds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛸᲁᛲᛸ extends ᛱᛶᛴᛷ {
    public final SimpleDateFormat ᛲᛲᛸᲈ;
    public int ᛴᛱᛲᛵ;
    public final ᛲᛷᲇᛱ ᛸᛲᛵᲁ;
    public final ᲁᲈᛳᛸ ᲇᛲᛲᛳ;
    public final ᛲᛷᲇᛱ ᲇᛸᛵᛶ;
    public final ArrayList ᲈᛵᲇᛶ;

    public ᛸᲁᛲᛸ(ArrayList arrayList, ᲁᲈᛳᛸ r4, ᛲᛷᲇᛱ r5, ᛲᛷᲇᛱ r6) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-314761517993984L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-314787287797760L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-314838827405312L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-314898956947456L);
        this.ᲈᛵᲇᛶ = arrayList;
        this.ᲇᛲᛲᛳ = r4;
        this.ᛸᛲᛵᲁ = r5;
        this.ᲇᛸᛵᛶ = r6;
        this.ᛴᛱᛲᛵ = -1;
        this.ᛲᛲᛸᲈ = new SimpleDateFormat(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-314959086489600L), Locale.getDefault());
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315010626097152L);
        ᛴᲁᲀᛱ r2 = ᛴᲁᲀᛱ.ᛶᛴᛵᲁ;
        Context context = viewGroup.getContext();
        r2.getClass();
        ᛴᲁᲀᛱ.ᲇᛲᛲᛳ(context);
        return new ᲁᛷᲀᛶ(ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(viewGroup.getContext()).inflate(1712062596, viewGroup, false));
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        return this.ᲈᛵᲇᛶ.size();
    }

    public final void ᲁᲈᲁᛶ(int i) {
        int i2 = this.ᛴᛱᛲᛵ;
        this.ᛴᛱᛲᛵ = i;
        ArrayList arrayList = this.ᲈᛵᲇᛶ;
        if (i2 >= 0 && i2 < arrayList.size()) {
            ᛸᛲᛵᲁ(i2);
        }
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        ᛸᛲᛵᲁ(i);
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r9, int i) {
        final ᲁᛷᲀᛶ r10 = (ᲁᛷᲀᛶ) r9;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315040690868224L);
        ᛶᲇᲇᲇ r0 = (ᛶᲇᲇᲇ) this.ᲈᛵᲇᛶ.get(i);
        r10.ᲈᛶᛱᛳ.setText(r0.ᛸᛲᛵᲁ);
        r10.ᛵᲇᛴᲇ.setText(r0.ᲈᛵᲇᛶ);
        TextView textView = r10.ᛸᛴᲈᛳ;
        long j = r0.ᛴᛱᛲᛵ / 1000;
        final byte b = 2;
        textView.setText(ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Long.valueOf(j / 60), Long.valueOf(j % 60)}, 2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-315070755639296L), -315113705312256L));
        r10.ᲈᛴᛱᲇ.setText(this.ᛲᛲᛸᲈ.format(new Date(r0.ᛲᛲᛸᲈ)));
        final byte b2 = 0;
        final byte b3 = 1;
        r10.ᲇᲈᛷᲈ.setImageResource(i == this.ᛴᛱᛲᛵ ? 1711800699 : 1711800700);
        r10.ᛶᛱᛳᛸ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲈᲈᛲᛲ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                ᛸᲁᛲᛸ r1 = this;
                ᲁᛷᲀᛶ r2 = r10;
                switch (b4) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ArrayList arrayList = r1.ᲈᛵᲇᛶ;
                        int i2 = r2.ᲇᛲᛲᛳ();
                        if (i2 != -1 && i2 < arrayList.size()) {
                            r1.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ(Integer.valueOf(i2), arrayList.get(i2));
                            break;
                        }
                        break;
                    case 1:
                        ArrayList arrayList2 = r1.ᲈᛵᲇᛶ;
                        int i3 = r2.ᲇᛲᛲᛳ();
                        if (i3 != -1 && i3 < arrayList2.size()) {
                            r1.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(arrayList2.get(i3));
                            break;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = r1.ᲈᛵᲇᛶ;
                        int i4 = r2.ᲇᛲᛲᛳ();
                        if (i4 != -1 && i4 < arrayList3.size()) {
                            r1.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(arrayList3.get(i4));
                            break;
                        }
                        break;
                }
            }
        });
        r10.ᛳᲈᲁᛲ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲈᲈᛲᛲ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b3;
                ᛸᲁᛲᛸ r1 = this;
                ᲁᛷᲀᛶ r2 = r10;
                switch (b4) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ArrayList arrayList = r1.ᲈᛵᲇᛶ;
                        int i2 = r2.ᲇᛲᛲᛳ();
                        if (i2 != -1 && i2 < arrayList.size()) {
                            r1.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ(Integer.valueOf(i2), arrayList.get(i2));
                            break;
                        }
                        break;
                    case 1:
                        ArrayList arrayList2 = r1.ᲈᛵᲇᛶ;
                        int i3 = r2.ᲇᛲᛲᛳ();
                        if (i3 != -1 && i3 < arrayList2.size()) {
                            r1.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(arrayList2.get(i3));
                            break;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = r1.ᲈᛵᲇᛶ;
                        int i4 = r2.ᲇᛲᛲᛳ();
                        if (i4 != -1 && i4 < arrayList3.size()) {
                            r1.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(arrayList3.get(i4));
                            break;
                        }
                        break;
                }
            }
        });
        r10.ᛲᲀᛳᛶ.setOnClickListener(new View.OnClickListener() { // from class: yyds.ᲈᲈᛲᛲ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                ᛸᲁᛲᛸ r1 = this;
                ᲁᛷᲀᛶ r2 = r10;
                switch (b4) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ArrayList arrayList = r1.ᲈᛵᲇᛶ;
                        int i2 = r2.ᲇᛲᛲᛳ();
                        if (i2 != -1 && i2 < arrayList.size()) {
                            r1.ᲇᛲᛲᛳ.ᛴᛱᛲᛵ(Integer.valueOf(i2), arrayList.get(i2));
                            break;
                        }
                        break;
                    case 1:
                        ArrayList arrayList2 = r1.ᲈᛵᲇᛶ;
                        int i3 = r2.ᲇᛲᛲᛳ();
                        if (i3 != -1 && i3 < arrayList2.size()) {
                            r1.ᛸᛲᛵᲁ.ᲁᲈᲁᛶ(arrayList2.get(i3));
                            break;
                        }
                        break;
                    default:
                        ArrayList arrayList3 = r1.ᲈᛵᲇᛶ;
                        int i4 = r2.ᲇᛲᛲᛳ();
                        if (i4 != -1 && i4 < arrayList3.size()) {
                            r1.ᲇᛸᛵᛶ.ᲁᲈᲁᛶ(arrayList3.get(i4));
                            break;
                        }
                        break;
                }
            }
        });
    }
}

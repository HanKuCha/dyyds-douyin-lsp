package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲁᲈᛵᲇ implements View.OnClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ Object ᛶᛲᲁᲀ;
    public final /* synthetic */ Serializable ᛷᲈᛸᲀ;
    public final /* synthetic */ Object ᛸᛳᛱᛷ;
    public final /* synthetic */ Serializable ᲀᛵᛵᲁ;
    public final /* synthetic */ Serializable ᲁᲈᛳᛸ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᲈᛵᲇ(Context context, ᛶᲀᛳᛲ r3, ᛶᲀᛳᛲ r4, ᛶᲀᛳᛲ r5, ᛶᲀᛳᛲ r6, ᛶᲀᛳᛲ r7, ᛵᲈᛸᛸ r8) {
        this.ᛴᛱᛲᛵ = (byte) 2;
        this.ᛲᛲᛸᲈ = context;
        this.ᛸᛳᛱᛷ = r8;
        this.ᲁᲈᲁᛶ = r3;
        this.ᲀᛵᛵᲁ = r4;
        this.ᛷᲈᛸᲀ = r5;
        this.ᲁᲈᛳᛸ = r6;
        this.ᛶᛲᲁᲀ = r7;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ᛵᛲᲈᲀ r8;
        byte b = this.ᛴᛱᛲᛵ;
        Object obj = this.ᛸᛳᛱᛷ;
        Object obj2 = this.ᛶᛲᲁᲀ;
        Serializable serializable = this.ᲁᲈᛳᛸ;
        Serializable serializable2 = this.ᛷᲈᛸᲀ;
        Serializable serializable3 = this.ᲀᛵᛵᲁ;
        Object obj3 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                String[] strArr = {ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336537002184704L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336558477021184L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336571361923072L)};
                new AlertDialog.Builder((Context) obj3).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336584246824960L)).setItems(strArr, new ᛲᲁᛶᛲ(this.ᲁᲈᲁᛶ, (ᛵᲈᛸᛸ) obj, strArr, (ᛶᲀᛳᛲ) serializable3, (ᛶᲀᛳᛲ) serializable2, (ᛶᲀᛳᛲ) serializable, (ᛶᲀᛳᛲ) obj2)).show();
                break;
            case 1:
                Context context = (Context) obj3;
                final ᛵᲈᛸᛸ r12 = (ᛵᲈᛸᛸ) obj;
                final ᛶᲀᛳᛲ r14 = (ᛶᲀᛳᛲ) serializable3;
                final ᛶᲀᛳᛲ r15 = (ᛶᲀᛳᛲ) serializable2;
                final ᛶᲀᛳᛲ r16 = (ᛶᲀᛳᛲ) serializable;
                final ᛶᲀᛳᛲ r17 = (ᛶᲀᛳᛲ) obj2;
                final List list = ᛵᛷᛳᛵ.ᲇᛲᛲᛳ();
                String[] strArr2 = {ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336605721661440L)};
                ArrayList arrayList = new ArrayList(ᛶᛸᲁᲈ.ᛶᛵ(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ᲀᛷᛶᛳ) it.next()).ᲁᲈᛳᛸ());
                }
                Object[] array = arrayList.toArray(new String[0]);
                int length = array.length;
                Object[] objArrCopyOf = Arrays.copyOf(strArr2, 1 + length);
                System.arraycopy(array, 0, objArrCopyOf, 1, length);
                final String[] strArr3 = (String[]) objArrCopyOf;
                final ᛶᲀᛳᛲ r10 = this.ᲁᲈᲁᛶ;
                new AlertDialog.Builder(context).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336627196497920L)).setItems(strArr3, new DialogInterface.OnClickListener() { // from class: yyds.ᛳᲀᛵᲇ
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        String str;
                        if (i == 0) {
                            str = null;
                        } else {
                            str = ((ᲀᛷᛶᛳ) list.get(i - 1)).ᲀᛵᛵᲁ();
                        }
                        ᛶᲀᛳᛲ r3 = r10;
                        r3.ᛴᛱᛲᛵ = str;
                        ᛵᲈᛸᛸ r5 = r12;
                        r5.ᛸᛳᛱᛷ.setText(strArr3[i]);
                        ᛳᛷᲁᲈ.ᲈᛵᲇᛶ(r14, r15, r16, r3, r17, r5);
                    }
                }).show();
                break;
            case 2:
                Context context2 = (Context) obj3;
                ᛴᛳᛳᛵ.ᛲᛲᛱᲀ(context2, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-336820470026240L), null, ᛸᲁᛷᲀ.ᛲᛲᛸᲈ, new ᛷᛲᲈᛸ((ᛵᲈᛸᛸ) obj, context2, this.ᲁᲈᲁᛶ, (ᛶᲀᛳᛲ) serializable3, (ᛶᲀᛳᛲ) serializable2, (ᛶᲀᛳᛲ) serializable, (ᛶᲀᛳᛲ) obj2), 4);
                break;
            default:
                String str = (String) obj3;
                String str2 = (String) serializable3;
                String str3 = (String) serializable2;
                String str4 = (String) serializable;
                AlertDialog alertDialog = (AlertDialog) obj2;
                ᲀᛸᲁᛱ r3 = (ᲀᛸᲁᛱ) obj;
                String string = UUID.randomUUID().toString();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109616700067840L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                ᛵᛲᲈᲀ.ᛲᛲᛸᲈ.getClass();
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1395547088359424L);
                ᛵᛲᲈᲀ[] r1 = ᛵᛲᲈᲀ.values();
                int length2 = r1.length;
                int i = 0;
                while (true) {
                    if (i < length2) {
                        r8 = r1[i];
                        if (!r8.ᛴᛱᛲᛵ.equals(str4)) {
                            i++;
                        }
                    } else {
                        r8 = null;
                    }
                }
                if (r8 == null) {
                    r8 = ᛵᛲᲈᲀ.ᲁᲈᲁᛶ;
                }
                ᲈᛶᛶᛱ r9 = new ᲈᛶᛶᛱ(string, str, str2, str3, jCurrentTimeMillis, r8, ((ᲀᛷᛶᛳ) this.ᲁᲈᲁᛶ.ᛴᛱᛲᛵ).ᲀᛵᛵᲁ(), 512);
                ᛷᛷᛶᛶ r0 = ᛵᛷᛳᛵ.ᛶᛴᛵᲁ;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-858585982046208L);
                ArrayList arrayList2 = new ArrayList(ᛵᛷᛳᛵ.ᲈᛵᲇᛶ());
                Iterator it2 = arrayList2.iterator();
                int i2 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        ᲈᛶᛶᛱ r5 = (ᲈᛶᛶᛱ) it2.next();
                        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5.ᛷᲈᛸᲀ(), r9.ᛷᲈᛸᲀ()) || r5.ᲀᛵᛵᲁ() != r9.ᲀᛵᛵᲁ()) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 >= 0) {
                    arrayList2.set(i2, r9);
                } else {
                    arrayList2.add(r9);
                }
                ᛵᛷᛳᛵ.ᲁᲈᲁᛶ(arrayList2);
                ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-109676829609984L));
                alertDialog.dismiss();
                r3.ᲁᲈᲁᛶ(r9);
                break;
        }
    }

    public /* synthetic */ ᲁᲈᛵᲇ(Context context, ᛶᲀᛳᛲ r2, ᛵᲈᛸᛸ r3, ᛶᲀᛳᛲ r4, ᛶᲀᛳᛲ r5, ᛶᲀᛳᛲ r6, ᛶᲀᛳᛲ r7, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = context;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
        this.ᲀᛵᛵᲁ = r4;
        this.ᛷᲈᛸᲀ = r5;
        this.ᲁᲈᛳᛸ = r6;
        this.ᛶᛲᲁᲀ = r7;
    }

    public /* synthetic */ ᲁᲈᛵᲇ(String str, String str2, String str3, String str4, ᛶᲀᛳᛲ r6, AlertDialog alertDialog, ᲀᛸᲁᛱ r8) {
        this.ᛴᛱᛲᛵ = (byte) 3;
        this.ᛲᛲᛸᲈ = str;
        this.ᲀᛵᛵᲁ = str2;
        this.ᛷᲈᛸᲀ = str3;
        this.ᲁᲈᛳᛸ = str4;
        this.ᲁᲈᲁᛶ = r6;
        this.ᛶᛲᲁᲀ = alertDialog;
        this.ᛸᛳᛱᛷ = r8;
    }
}

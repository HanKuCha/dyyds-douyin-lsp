package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.android.app.CustomRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᛲᲈᛱ implements View.OnClickListener {
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛲᛴᲁᛷ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛳᲇᲁᛱ ᛵᛷᛶ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᛵᲇᛴᲇ;
    public final /* synthetic */ TextView ᛶᛲᲁᲀ;
    public final /* synthetic */ ᛷᲈᛱᲈ ᛷᲈᛸᲀ;
    public final /* synthetic */ LinkedHashSet ᛸᛳᛱᛷ;
    public final /* synthetic */ TextView ᛸᛳᛶᲁ;
    public final /* synthetic */ Handler ᛸᛴᲈᛳ;
    public final /* synthetic */ TextView ᲀᛵᛵᲁ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᲁᛱᲇᛳ;
    public final /* synthetic */ CustomRecyclerView ᲁᛵᲀᛵ;
    public final /* synthetic */ TextView ᲁᲈᛳᛸ;
    public final /* synthetic */ Context ᲁᲈᲁᛶ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲇᲈᛱᛵ;
    public final /* synthetic */ EditText ᲈᛶᛱᛳ;

    public /* synthetic */ ᛲᲈᛱ(ᲇᲇᛱᛱ r1, ᛶᲀᛳᛲ r2, Context context, LinkedHashSet linkedHashSet, TextView textView, ᛷᲈᛱᲈ r6, TextView textView2, TextView textView3, ᲇᲇᛱᛱ r9, ᛶᲀᛳᛲ r10, ᛶᲀᛳᛲ r11, ᛳᲇᲁᛱ r12, TextView textView4, CustomRecyclerView customRecyclerView, EditText editText, ᛶᲀᛳᛲ r16, Handler handler) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = context;
        this.ᛸᛳᛱᛷ = linkedHashSet;
        this.ᲀᛵᛵᲁ = textView;
        this.ᛷᲈᛸᲀ = r6;
        this.ᲁᲈᛳᛸ = textView2;
        this.ᛶᛲᲁᲀ = textView3;
        this.ᲁᛱᲇᛳ = r9;
        this.ᛲᛴᲁᛷ = r10;
        this.ᲇᲈᛱᛵ = r11;
        this.ᛵᛷᛶ = r12;
        this.ᛸᛳᛶᲁ = textView4;
        this.ᲁᛵᲀᛵ = customRecyclerView;
        this.ᲈᛶᛱᛳ = editText;
        this.ᛵᲇᛴᲇ = r16;
        this.ᛸᛴᲈᛳ = handler;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        final LinkedHashSet linkedHashSet;
        final ᲇᲇᛱᛱ r1 = this.ᛴᛱᛲᛵ;
        if (r1.ᛴᛱᛲᛵ) {
            return;
        }
        final ᛶᲀᛳᛲ r10 = this.ᛲᛲᛸᲈ;
        Iterable iterable = (Iterable) r10.ᛴᛱᛲᛵ;
        final ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            linkedHashSet = this.ᛸᛳᛱᛷ;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            if (linkedHashSet.contains(((ᛳᛵᛳ) next).ᲇᛲᛲᛳ())) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343486259269632L));
            return;
        }
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(this.ᲁᲈᲁᛶ).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343533503909888L)).setMessage(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343554978746368L) + arrayList.size() + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343593633452032L)).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343670942863360L), (DialogInterface.OnClickListener) null);
        String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343683827765248L);
        final TextView textView = this.ᲀᛵᛵᲁ;
        final ᛷᲈᛱᲈ r3 = this.ᛷᲈᛸᲀ;
        final TextView textView2 = this.ᲁᲈᛳᛸ;
        final TextView textView3 = this.ᛶᛲᲁᲀ;
        final ᲇᲇᛱᛱ r8 = this.ᲁᛱᲇᛳ;
        final ᛶᲀᛳᛲ r9 = this.ᛲᛴᲁᛷ;
        final ᛶᲀᛳᛲ r11 = this.ᲇᲈᛱᛵ;
        final ᛳᲇᲁᛱ r12 = this.ᛵᛷᛶ;
        final TextView textView4 = this.ᛸᛳᛶᲁ;
        final CustomRecyclerView customRecyclerView = this.ᲁᛵᲀᛵ;
        final EditText editText = this.ᲈᛶᛱᛳ;
        final ᛶᲀᛳᛲ r2 = this.ᛵᲇᛴᲇ;
        final Handler handler = this.ᛸᛴᲈᛳ;
        negativeButton.setPositiveButton(str, new DialogInterface.OnClickListener() { // from class: yyds.ᛲᛶᛶᛴ
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ᲇᲇᛱᛱ r5 = r1;
                r5.ᛴᛱᛲᛵ = true;
                String str2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-343451899531264L);
                TextView textView5 = textView;
                textView5.setText(str2);
                LinkedHashSet linkedHashSet2 = linkedHashSet;
                TextView textView6 = textView2;
                TextView textView7 = textView3;
                ᛴᛵᲈᛷ.ᲈᛶᛱᛳ(linkedHashSet2, textView6, textView7, r5);
                ᛳᛶᲈᲇ r4 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛷᲀᛸᛱ r6 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                ArrayList arrayList2 = arrayList;
                ᲇᲇᛱᛱ r7 = r8;
                ᛶᲀᛳᛲ r13 = r9;
                ᛷᲈᛱᲈ r14 = r3;
                ᛸᲁᲇᛱ.ᛵᛷᛶ(2, r6, r14, new ᛸᛸᲈᛶ(arrayList2, r7, r5, linkedHashSet2, r13, r14, r10, r11, r12, textView4, customRecyclerView, textView5, editText, textView6, textView7, r2, handler, null));
            }
        }).show();
    }
}

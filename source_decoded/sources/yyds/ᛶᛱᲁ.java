package yyds;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᲁ implements AdapterView.OnItemClickListener {
    public final /* synthetic */ Object ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛶᛱᲁ(Object obj, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.ᛴᛱᛲᛵ;
        int i2 = 0;
        byte b2 = 1;
        Object obj = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᲈᲁᛷ r8 = (ᛴᲈᲁᛷ) obj;
                ᛴᲈᲁᛷ r9 = r8.ᲇᛳᛸᛱ;
                ArrayList arrayList = r8.ᛵᛵᛴ;
                if (arrayList != null && i >= 0 && i < arrayList.size()) {
                    i = ((Integer) r8.ᛵᛵᛴ.get(i)).intValue();
                }
                Boolean bool = (Boolean) r8.ᲀᛷᛲᲈ.get(Integer.valueOf(i));
                if (bool == null ? true : bool.booleanValue()) {
                    ᛱᛴᲀᲁ.ᛸᛴᲈᛳ(view);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - r8.ᛲᛶᲀᲀ > 100) {
                        r8.ᛲᛶᲀᲀ = jCurrentTimeMillis;
                        float fAbs = Math.abs(r8.ᛲᛸᛱᛷ - r8.dialogImpl.ᲇᛲᛲᛳ.getY());
                        ᛱᛴᲀᲁ.ᲇᲀᛴᛸ("#Click:deltaY= " + fAbs);
                        if (fAbs <= r8.ᲁᲈᲁᛶ(15.0f)) {
                            r8.ᛷᲇᛲᛷ = i;
                            ᛱᛴᲀᲁ.ᲇᲀᛴᛸ("### onMenuItemClickListener=" + r8.ᛸᲁᲈᲀ);
                            int i3 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r8.ᲈᲇᛱᲀ);
                            if (i3 == 0) {
                                ᛶᛱᛷᛲ r10 = r8.ᛸᲁᲈᲀ;
                                if (r10 == null) {
                                    r8.ᛶᛵ();
                                } else {
                                    r10.ᲈᛵᲇᛶ(i, r9);
                                    r8.ᛶᛵ();
                                }
                            } else if (i3 == 1) {
                                ᛶᛱᛷᛲ r11 = r8.ᛸᲁᲈᲀ;
                                if (r11 == null) {
                                    r8.ᛶᛵᛵᛷ.notifyDataSetInvalidated();
                                } else {
                                    r11.ᲈᛵᲇᛶ(i, r9);
                                    r8.ᛶᛵ();
                                }
                            } else if (i3 == 2) {
                                ᛶᛱᛷᛲ r12 = r8.ᛸᲁᲈᲀ;
                                if (r12 == null) {
                                    boolean zContains = r8.ᛲᲁᛷᛶ.contains(Integer.valueOf(i));
                                    ArrayList arrayList2 = r8.ᛲᲁᛷᛶ;
                                    if (zContains) {
                                        arrayList2.remove(new Integer(i));
                                    } else {
                                        arrayList2.add(Integer.valueOf(i));
                                    }
                                    r8.ᛶᛵᛵᛷ.notifyDataSetInvalidated();
                                    r8.ᲇᲀᛵᛴ = new int[r8.ᛲᲁᛷᛶ.size()];
                                    r8.ᛷᛵᲈᛱ = new CharSequence[r8.ᛲᲁᛷᛶ.size()];
                                    while (i2 < r8.ᛲᲁᛷᛶ.size()) {
                                        r8.ᲇᲀᛵᛴ[i2] = ((Integer) r8.ᛲᲁᛷᛶ.get(i2)).intValue();
                                        r8.ᛷᛵᲈᛱ[i2] = (CharSequence) r8.ᛳᛵᲀᛶ.get(r8.ᲇᲀᛵᛴ[i2]);
                                        i2++;
                                    }
                                } else {
                                    r12.ᲈᛵᲇᛶ(i, r9);
                                    r8.ᛶᛵ();
                                }
                            }
                        }
                    }
                }
                break;
            case 1:
                ᛱᲈᲈ r13 = (ᛱᲈᲈ) obj;
                Boolean bool2 = (Boolean) r13.ᲀᛷᛲᲈ.get(Integer.valueOf(i));
                if (bool2 == null ? true : bool2.booleanValue()) {
                    ᛱᛴᲀᲁ.ᛸᛴᲈᛳ(view);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (jCurrentTimeMillis2 - r13.ᛳᛵᲀᛶ > 100) {
                        r13.ᛳᛵᲀᛶ = jCurrentTimeMillis2;
                        if (Math.abs(r13.ᛶᛵᛵᛷ - r13.dialogImpl.bkg.getY()) <= r13.ᲁᲈᲁᛶ(15.0f)) {
                            r13.ᛷᲇᛲᛷ = i;
                            int i4 = ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(r13.ᲈᛵᛷᛶ);
                            if (i4 == 0) {
                                ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᛵᛲᛷᛳ(r13, b2));
                            } else if (i4 == 1) {
                                r13.ᛸᛲᛱᲀ.notifyDataSetInvalidated();
                            } else if (i4 == 2) {
                                boolean zContains2 = r13.ᛲᲁᛷᛶ.contains(Integer.valueOf(i));
                                ArrayList arrayList3 = r13.ᛲᲁᛷᛶ;
                                if (zContains2) {
                                    arrayList3.remove(new Integer(i));
                                } else {
                                    arrayList3.add(Integer.valueOf(i));
                                }
                                r13.ᛸᛲᛱᲀ.notifyDataSetInvalidated();
                                r13.ᛱᲀᛲᲀ = new int[r13.ᛲᲁᛷᛶ.size()];
                                r13.ᛵᛵᛴ = new CharSequence[r13.ᛲᲁᛷᛶ.size()];
                                while (i2 < r13.ᛲᲁᛷᛶ.size()) {
                                    r13.ᛱᲀᛲᲀ[i2] = ((Integer) r13.ᛲᲁᛷᛶ.get(i2)).intValue();
                                    r13.ᛵᛵᛴ[i2] = (CharSequence) r13.ᛸᲀᲇᛲ.get(r13.ᛱᲀᛲᲀ[i2]);
                                    i2++;
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                ᛲᛲᲀᛳ r14 = (ᛲᛲᲀᛳ) obj;
                ᛱᛵᲈᛵ r15 = r14.ᲁᛱᲀᲈ;
                r15.setSelection(i);
                if (r15.getOnItemClickListener() != null) {
                    r15.performItemClick(view, i, r14.ᲀᲈᛳᲁ.getItemId(i));
                }
                r14.dismiss();
                break;
            default:
                ((SearchView) obj).ᲁᲈᛳᛸ(i);
                break;
        }
    }
}

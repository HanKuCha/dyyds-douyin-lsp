package yyds;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᛲᛱᛱ extends ᲈᲇᛱᲀ {
    public final /* synthetic */ Context ᛷᲈᛸᲀ;
    public final /* synthetic */ int ᲀᛵᛵᲁ;
    public final /* synthetic */ ᛷᛷᛳᛸ ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲀᛲᛱᛱ(ᲈᛱᛶᛷ r1, int i, Context context, ᛷᛷᛳᛸ r4) {
        super(r1);
        this.ᲀᛵᛵᲁ = i;
        this.ᛷᲈᛸᲀ = context;
        this.ᲁᲈᛳᛸ = r4;
    }

    public static final void ᛷᲈᛸᲀ(ᛷᛷᛳᛸ r2, ᛷᛷᛳᛸ r3, ᛷᛷᛳᛸ r4, ᛷᛷᛳᛸ r5, ᛷᛷᛳᛸ r6, View view, TextView textView) {
        String str;
        int iArgb = Color.argb(r3.ᛴᛱᛲᛵ, r4.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ, r6.ᛴᛱᛲᛵ);
        r2.ᛴᛱᛲᛵ = iArgb;
        view.setBackground(ᛱᲁᛸᛴ.ᲈᛵᲇᛶ(iArgb, false));
        if (r3.ᛴᛱᛲᛵ == 255) {
            str = ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Integer.valueOf(r2.ᛴᛱᛲᛵ & 16777215)}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399917834571776L), -399943604375552L);
        } else {
            str = ᲁᛸᛵᛴ.ᲁᲈᛳᛸ(new Object[]{Long.valueOf(((long) r2.ᛴᛱᛲᛵ) & 4294967295L)}, 1, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399995143983104L), -400020913786880L);
        }
        textView.setText(str);
    }

    public static final void ᲀᛵᛵᲁ(ᛷᛷᛳᛸ r3, ᛷᛷᛳᛸ r4, ᛷᛷᛳᛸ r5, ᛷᛷᛳᛸ r6, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, SeekBar seekBar4, TextView textView, TextView textView2, TextView textView3, TextView textView4, ᛷᛷᛳᛸ r15, View view, TextView textView5, ᛶᲀᛳᛲ r18, ArrayList arrayList, int i, View view2) {
        Object next;
        r3.ᛴᛱᛲᛵ = Color.red(i);
        r4.ᛴᛱᛲᛵ = Color.green(i);
        r5.ᛴᛱᛲᛵ = Color.blue(i);
        r6.ᛴᛱᛲᛵ = Color.alpha(i);
        seekBar.setProgress(r3.ᛴᛱᛲᛵ);
        seekBar2.setProgress(r4.ᛴᛱᛲᛵ);
        seekBar3.setProgress(r5.ᛴᛱᛲᛵ);
        seekBar4.setProgress(r6.ᛴᛱᛲᛵ);
        textView.setText(String.valueOf(r3.ᛴᛱᛲᛵ));
        textView2.setText(String.valueOf(r4.ᛴᛱᛲᛵ));
        textView3.setText(String.valueOf(r5.ᛴᛱᛲᛵ));
        textView4.setText(String.valueOf(r6.ᛴᛱᛲᛵ));
        ᛷᲈᛸᲀ(r15, r6, r3, r4, r5, view, textView5);
        View view3 = (View) r18.ᛴᛱᛲᛵ;
        if (view3 != null) {
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((ᲇᲀᛶᛲ) next).ᛴᛱᛲᛵ, view3));
            ᲇᲀᛶᛲ r7 = (ᲇᲀᛶᛲ) next;
            if (r7 != null) {
                view3.setBackground(ᛱᲁᛸᛴ.ᲈᛵᲇᛶ(((Number) r7.ᛲᛲᛸᲈ).intValue(), false));
            }
        }
        view2.setBackground(ᛱᲁᛸᛴ.ᲈᛵᲇᛶ(i, true));
        r18.ᛴᛱᛲᛵ = view2;
    }

    @Override // yyds.ᲈᲇᛱᲀ
    public final void ᛸᛳᛱᛷ(ᛱᛴᲀᲁ r62, View view, ᛷᛵᲇᛴ r64) {
        int i;
        SeekBar seekBar;
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398745308499968L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398775373271040L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398783963205632L);
        final View viewFindViewById = view.findViewById(1711866222);
        final TextView textView = (TextView) view.findViewById(1711867169);
        SeekBar seekBar2 = (SeekBar) view.findViewById(1711866932);
        SeekBar seekBar3 = (SeekBar) view.findViewById(1711866931);
        SeekBar seekBar4 = (SeekBar) view.findViewById(1711866930);
        SeekBar seekBar5 = (SeekBar) view.findViewById(1711866929);
        TextView textView2 = (TextView) view.findViewById(1711867192);
        TextView textView3 = (TextView) view.findViewById(1711867180);
        TextView textView4 = (TextView) view.findViewById(1711867162);
        TextView textView5 = (TextView) view.findViewById(1711867160);
        GridLayout gridLayout = (GridLayout) view.findViewById(1711866220);
        GridLayout gridLayout2 = (GridLayout) view.findViewById(1711866852);
        TextView textView6 = (TextView) view.findViewById(1711867191);
        final ᛷᛷᛳᛸ r8 = new ᛷᛷᛳᛸ();
        int i2 = this.ᲀᛵᛵᲁ;
        r8.ᛴᛱᛲᛵ = Color.red(i2);
        final ᛷᛷᛳᛸ r6 = new ᛷᛷᛳᛸ();
        r6.ᛴᛱᛲᛵ = Color.green(i2);
        ᛷᛷᛳᛸ r7 = new ᛷᛷᛳᛸ();
        r7.ᛴᛱᛲᛵ = Color.blue(i2);
        ᛷᛷᛳᛸ r9 = new ᛷᛷᛳᛸ();
        r9.ᛴᛱᛲᛵ = Color.alpha(i2);
        final ArrayList arrayList = new ArrayList();
        final ᛶᲀᛳᛲ r21 = new ᛶᲀᛳᛲ();
        seekBar2.setProgress(r8.ᛴᛱᛲᛵ);
        seekBar3.setProgress(r6.ᛴᛱᛲᛵ);
        seekBar4.setProgress(r7.ᛴᛱᛲᛵ);
        seekBar5.setProgress(r9.ᛴᛱᛲᛵ);
        textView2.setText(String.valueOf(r8.ᛴᛱᛲᛵ));
        textView3.setText(String.valueOf(r6.ᛴᛱᛲᛵ));
        textView4.setText(String.valueOf(r7.ᛴᛱᛲᛵ));
        textView5.setText(String.valueOf(r9.ᛴᛱᛲᛵ));
        TextView textView7 = textView3;
        ᛷᛷᛳᛸ r3 = this.ᲁᲈᛳᛸ;
        final TextView textView8 = textView4;
        final TextView textView9 = textView5;
        GridLayout gridLayout3 = gridLayout;
        SeekBar seekBar6 = seekBar2;
        ᛷᲈᛸᲀ(r3, r9, r8, r6, r7, viewFindViewById, textView);
        final ᛷᛷᛳᛸ r18 = r3;
        final ᛷᛷᛳᛸ r10 = r7;
        Context context = this.ᛷᲈᛸᲀ;
        float f = context.getResources().getDisplayMetrics().density;
        int i3 = (int) (32.0f * f);
        int i4 = (int) (3.0f * f);
        int i5 = ((context.getResources().getDisplayMetrics().widthPixels - i3) / 8) - (i4 << 1);
        ArrayList arrayList2 = ᛱᲁᛸᛴ.ᛶᛴᛵᲁ();
        ᛷᛷᛳᛸ r63 = r9;
        byte b = 0;
        if (arrayList2.isEmpty()) {
            i = i4;
            seekBar = seekBar5;
        } else {
            textView6.setVisibility(0);
            gridLayout2.setVisibility(0);
            gridLayout2.removeAllViews();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                final int iIntValue = ((Number) it.next()).intValue();
                final View view2 = new View(context);
                Iterator it2 = it;
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i5, i5);
                marginLayoutParams.setMargins(i4, i4, i4, i4);
                view2.setLayoutParams(marginLayoutParams);
                int i6 = i4;
                view2.setBackground(ᛱᲁᛸᛴ.ᲈᛵᲇᛶ(iIntValue, false));
                final byte b2 = 1;
                GridLayout gridLayout4 = gridLayout3;
                final SeekBar seekBar7 = seekBar3;
                final SeekBar seekBar8 = seekBar4;
                final SeekBar seekBar9 = seekBar5;
                final TextView textView10 = textView2;
                final ᛷᛷᛳᛸ r11 = r10;
                final TextView textView11 = textView7;
                final SeekBar seekBar10 = seekBar6;
                final ᛷᛷᛳᛸ r12 = r63;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: yyds.ᛵᲀᛵᛶ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        switch (b2) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                ᲀᛲᛱᛱ.ᲀᛵᛵᲁ(r8, r6, r11, r12, seekBar10, seekBar7, seekBar8, seekBar9, textView10, textView11, textView8, textView9, r18, viewFindViewById, textView, r21, arrayList, iIntValue, view2);
                                break;
                            default:
                                ᲀᛲᛱᛱ.ᲀᛵᛵᲁ(r8, r6, r11, r12, seekBar10, seekBar7, seekBar8, seekBar9, textView10, textView11, textView8, textView9, r18, viewFindViewById, textView, r21, arrayList, iIntValue, view2);
                                break;
                        }
                    }
                };
                r10 = r11;
                view2.setOnClickListener(onClickListener);
                gridLayout2.addView(view2);
                r63 = r12;
                seekBar6 = seekBar10;
                seekBar4 = seekBar8;
                textView7 = textView11;
                textView8 = textView8;
                textView9 = textView9;
                gridLayout3 = gridLayout4;
                b = 0;
                textView2 = textView10;
                r18 = r18;
                seekBar3 = seekBar7;
                i5 = i5;
                it = it2;
                seekBar5 = seekBar9;
                i4 = i6;
            }
            i = i4;
            seekBar = seekBar5;
        }
        byte b3 = b;
        int i7 = i5;
        ViewGroup viewGroup = gridLayout3;
        final TextView textView12 = textView2;
        final TextView textView13 = textView;
        final ᛷᛷᛳᛸ r4 = r63;
        SeekBar seekBar11 = seekBar3;
        SeekBar seekBar12 = seekBar4;
        final ᛷᛷᛳᛸ r13 = r18;
        SeekBar seekBar13 = seekBar6;
        final TextView textView14 = textView9;
        final TextView textView15 = textView8;
        final TextView textView16 = textView7;
        final byte b4 = 0;
        Context context2 = context;
        ᛶᲀᛳᛲ r0 = r21;
        ArrayList arrayList3 = arrayList;
        TextView textView17 = textView12;
        seekBar13.setOnSeekBarChangeListener(new ᛳᛲᲁᛵ(r0, new ᲀᛸᲁᛱ() { // from class: yyds.ᲈᛸᛷᛷ
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj) {
                byte b5 = b4;
                ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                TextView textView18 = textView12;
                int iIntValue2 = ((Integer) obj).intValue();
                switch (b5) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛷᛷᛳᛸ r5 = r8;
                        r5.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r4, r5, r6, r10, viewFindViewById, textView13);
                        break;
                    case 1:
                        ᛷᛷᛳᛸ r14 = r8;
                        r14.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r4, r6, r14, r10, viewFindViewById, textView13);
                        break;
                    case 2:
                        ᛷᛷᛳᛸ r15 = r8;
                        r15.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r4, r6, r10, r15, viewFindViewById, textView13);
                        break;
                    default:
                        ᛷᛷᛳᛸ r16 = r8;
                        r16.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r16, r4, r6, r10, viewFindViewById, textView13);
                        break;
                }
                return r1;
            }
        }, b3));
        final byte b5 = 1;
        seekBar11.setOnSeekBarChangeListener(new ᛳᛲᲁᛵ(r0, new ᲀᛸᲁᛱ() { // from class: yyds.ᲈᛸᛷᛷ
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj) {
                byte b6 = b5;
                ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                TextView textView18 = textView16;
                int iIntValue2 = ((Integer) obj).intValue();
                switch (b6) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛷᛷᛳᛸ r5 = r6;
                        r5.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r4, r5, r8, r10, viewFindViewById, textView13);
                        break;
                    case 1:
                        ᛷᛷᛳᛸ r14 = r6;
                        r14.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r4, r8, r14, r10, viewFindViewById, textView13);
                        break;
                    case 2:
                        ᛷᛷᛳᛸ r15 = r6;
                        r15.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r4, r8, r10, r15, viewFindViewById, textView13);
                        break;
                    default:
                        ᛷᛷᛳᛸ r16 = r6;
                        r16.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r16, r4, r8, r10, viewFindViewById, textView13);
                        break;
                }
                return r1;
            }
        }, b3));
        final byte b6 = 2;
        final ᛷᛷᛳᛸ r5 = r10;
        ᲀᛸᲁᛱ r14 = new ᲀᛸᲁᛱ() { // from class: yyds.ᲈᛸᛷᛷ
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj) {
                byte b7 = b6;
                ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                TextView textView18 = textView15;
                int iIntValue2 = ((Integer) obj).intValue();
                switch (b7) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛷᛷᛳᛸ r15 = r5;
                        r15.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r4, r15, r8, r6, viewFindViewById, textView13);
                        break;
                    case 1:
                        ᛷᛷᛳᛸ r16 = r5;
                        r16.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r4, r8, r16, r6, viewFindViewById, textView13);
                        break;
                    case 2:
                        ᛷᛷᛳᛸ r17 = r5;
                        r17.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r4, r8, r6, r17, viewFindViewById, textView13);
                        break;
                    default:
                        ᛷᛷᛳᛸ r19 = r5;
                        r19.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r19, r4, r8, r6, viewFindViewById, textView13);
                        break;
                }
                return r1;
            }
        };
        final ᛷᛷᛳᛸ r15 = r5;
        final ᛷᛷᛳᛸ r16 = r4;
        seekBar12.setOnSeekBarChangeListener(new ᛳᛲᲁᛵ(r0, r14, b3));
        final byte b7 = 3;
        ᲀᛸᲁᛱ r17 = new ᲀᛸᲁᛱ() { // from class: yyds.ᲈᛸᛷᛷ
            @Override // yyds.ᲀᛸᲁᛱ
            public final Object ᲁᲈᲁᛶ(Object obj) {
                byte b8 = b7;
                ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
                TextView textView18 = textView14;
                int iIntValue2 = ((Integer) obj).intValue();
                switch (b8) {
                    case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                        ᛷᛷᛳᛸ r19 = r16;
                        r19.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r8, r19, r6, r15, viewFindViewById, textView13);
                        break;
                    case 1:
                        ᛷᛷᛳᛸ r110 = r16;
                        r110.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r8, r6, r110, r15, viewFindViewById, textView13);
                        break;
                    case 2:
                        ᛷᛷᛳᛸ r111 = r16;
                        r111.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r8, r6, r15, r111, viewFindViewById, textView13);
                        break;
                    default:
                        ᛷᛷᛳᛸ r112 = r16;
                        r112.ᛴᛱᛲᛵ = iIntValue2;
                        textView18.setText(String.valueOf(iIntValue2));
                        ᲀᛲᛱᛱ.ᛷᲈᛸᲀ(r13, r112, r8, r6, r15, viewFindViewById, textView13);
                        break;
                }
                return r1;
            }
        };
        ᛷᛷᛳᛸ r19 = r13;
        seekBar.setOnSeekBarChangeListener(new ᛳᛲᲁᛵ(r0, r17, b3));
        String[] strArr = {ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398818322944000L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398852682682368L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398887042420736L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398921402159104L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398955761897472L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-398990121635840L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399024481374208L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399058841112576L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399093200850944L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399127560589312L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399161920327680L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399196280066048L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399230639804416L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399264999542784L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399299359281152L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399333719019520L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399368078757888L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399402438496256L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399436798234624L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399471157972992L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399505517711360L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399539877449728L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399574237188096L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399608596926464L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399642956664832L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399677316403200L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399711676141568L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399746035879936L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399780395618304L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399814755356672L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399849115095040L), ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-399883474833408L)};
        int i8 = b3;
        while (i8 < 32) {
            final int color = Color.parseColor(strArr[i8]);
            Context context3 = context2;
            final View view3 = new View(context3);
            final ᛶᲀᛳᛲ r22 = r0;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(i7, i7);
            int i9 = i;
            marginLayoutParams2.setMargins(i9, i9, i9, i9);
            view3.setLayoutParams(marginLayoutParams2);
            view3.setBackground(ᛱᲁᛸᛴ.ᲈᛵᲇᛶ(color, false));
            final ArrayList arrayList4 = arrayList3;
            arrayList4.add(new ᲇᲀᛶᛲ(view3, Integer.valueOf(color)));
            int i10 = i8;
            final byte b8 = 0;
            final ᛷᛷᛳᛸ r23 = r15;
            final ᛷᛷᛳᛸ r20 = r16;
            final TextView textView18 = textView17;
            final TextView textView19 = textView13;
            final SeekBar seekBar14 = seekBar11;
            final TextView textView20 = textView14;
            final ᛷᛷᛳᛸ r110 = r19;
            final SeekBar seekBar15 = seekBar12;
            final TextView textView21 = textView16;
            final TextView textView22 = textView15;
            final SeekBar seekBar16 = seekBar13;
            final SeekBar seekBar17 = seekBar;
            View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: yyds.ᛵᲀᛵᛶ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    switch (b8) {
                        case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                            ᲀᛲᛱᛱ.ᲀᛵᛵᲁ(r8, r6, r23, r20, seekBar16, seekBar14, seekBar15, seekBar17, textView18, textView21, textView22, textView20, r110, viewFindViewById, textView19, r22, arrayList4, color, view3);
                            break;
                        default:
                            ᲀᛲᛱᛱ.ᲀᛵᛵᲁ(r8, r6, r23, r20, seekBar16, seekBar14, seekBar15, seekBar17, textView18, textView21, textView22, textView20, r110, viewFindViewById, textView19, r22, arrayList4, color, view3);
                            break;
                    }
                }
            };
            r16 = r20;
            r15 = r23;
            seekBar11 = seekBar14;
            textView13 = textView19;
            view3.setOnClickListener(onClickListener2);
            viewGroup.addView(view3);
            seekBar12 = seekBar15;
            r19 = r110;
            textView14 = textView20;
            textView15 = textView22;
            textView16 = textView21;
            textView17 = textView18;
            seekBar = seekBar17;
            arrayList3 = arrayList4;
            i = i9;
            context2 = context3;
            i8 = i10 + 1;
            seekBar13 = seekBar16;
            r0 = r22;
        }
    }
}

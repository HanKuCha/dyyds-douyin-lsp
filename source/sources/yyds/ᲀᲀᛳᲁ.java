package yyds;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲀᲀᛳᲁ extends ᛱᛶᛴᛷ {
    public final ᲀᛸᲁᛱ ᛴᛱᛲᛵ;
    public final List ᛸᛲᛵᲁ;
    public final Context ᲇᛲᛲᛳ;
    public final int ᲇᛸᛵᛶ;
    public final /* synthetic */ byte ᲈᛵᲇᛶ = 0;

    public ᲀᲀᛳᲁ(Context context, List list, int i, ᛶᛸᲁᛴ r6) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1402711093809152L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1402745453547520L);
        this.ᲇᛲᛲᛳ = context;
        this.ᛸᛲᛵᲁ = list;
        this.ᲇᛸᛵᛶ = i;
        this.ᛴᛱᛲᛵ = r6;
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final ᛳᛵᲁᲈ ᛴᛱᛲᛵ(ViewGroup viewGroup, int i) {
        byte b = this.ᲈᛵᲇᛶ;
        Context context = this.ᲇᛲᛲᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1402788403220480L);
                return new ᛶᛸᛱᛶ(ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062650, viewGroup, false));
            default:
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1329954347814912L);
                return new ᲈᛷᛱᛸ(ᛱᲇᲀᲈ.ᛶᛴᛵᲁ(context).inflate(1712062643, viewGroup, false));
        }
    }

    @Override // yyds.ᛱᛶᛴᛷ
    public final int ᛶᛴᛵᲁ() {
        byte b = this.ᲈᛵᲇᛶ;
        List list = this.ᛸᛲᛵᲁ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                break;
        }
        return list.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yyds.ᛱᛶᛴᛷ
    public final void ᲇᛸᛵᛶ(ᛳᛵᲁᲈ r13, int i) {
        byte b = this.ᲈᛵᲇᛶ;
        int i2 = this.ᲇᛸᛵᛶ;
        List list = this.ᛸᛲᛵᲁ;
        Object[] objArr = 0;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᛸᛱᛶ r14 = (ᛶᛸᛱᛶ) r13;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1402818467991552L);
                ᛲᲁᲇᛶ r15 = (ᛲᲁᲇᛶ) list.get(i);
                r14.ᲈᛶᛱᛳ.setText(r15.ᛶᛴᛵᲁ);
                TextView textView = r14.ᛵᲇᛴᲇ;
                int i3 = r15.ᲈᛵᲇᛶ;
                textView.setText(String.valueOf(i3));
                int i4 = i2 > 0 ? (int) ((((double) i3) * 100.0d) / ((double) i2)) : 0;
                TextView textView2 = r14.ᛸᛴᲈᛳ;
                StringBuilder sb = new StringBuilder();
                sb.append(i4);
                sb.append('%');
                textView2.setText(sb.toString());
                r14.ᲈᛴᛱᲇ.setProgress(i4);
                r14.ᛶᛱᛳᛸ.setOnClickListener(new ᛲᛲᛸᲈ(this, r15, (byte) 3));
                break;
            default:
                ᲈᛷᛱᛸ r16 = (ᲈᛷᛱᛸ) r13;
                ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1329984412585984L);
                ImageView imageView = r16.ᲈᛶᛱᛳ;
                final ᛲᲀᛳᲇ r17 = (ᛲᲀᛳᲇ) list.get(i);
                TextView textView3 = r16.ᛵᲇᛴᲇ;
                String str = r17.ᲈᛵᲇᛶ;
                String str2 = r17.ᲇᛲᛲᛳ;
                int i5 = r17.ᛸᛲᛵᲁ;
                if (str == null) {
                    str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1330014477357056L);
                }
                textView3.setText(str);
                r16.ᛸᛴᲈᛳ.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1330035952193536L) + r17.ᛶᛴᛵᲁ);
                r16.ᲈᛴᛱᲇ.setText(String.valueOf(i5));
                int i6 = i2 > 0 ? (int) ((((double) i5) * 100.0d) / ((double) i2)) : 0;
                TextView textView4 = r16.ᛶᛱᛳᛸ;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i6);
                sb2.append('%');
                textView4.setText(sb2.toString());
                r16.ᲇᲈᛷᲈ.setProgress(i6);
                if (str2 != null && str2.length() != 0) {
                    try {
                        ((ᛱᲁᛸᲇ) ((ᛱᲁᛸᲇ) com.bumptech.glide.ᛶᛴᛵᲁ.ᛸᛲᛵᲁ(this.ᲇᛲᛲᛳ).ᲇᛲᛲᛳ(str2).ᲈᛵᲇᛶ()).ᲇᛸᛵᛶ(ᲇᛲᛲᛵ.ᲈᛵᲇᛶ)).ᛳᲈᲁᛲ(imageView);
                    } catch (Exception e) {
                        String str3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1330061721997312L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                        ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                        ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str3, e);
                    }
                }
                final Object[] objArr2 = objArr == true ? 1 : 0;
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᛲᛸᲈ
                    public final /* synthetic */ ᲀᲀᛳᲁ ᛲᛲᛸᲈ;

                    {
                        this.ᛲᛲᛸᲈ = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = objArr2;
                        ᛲᲀᛳᲇ r4 = r17;
                        ᲀᲀᛳᲁ r6 = this.ᛲᛲᛸᲈ;
                        switch (b2) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                try {
                                    ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(r6.ᲇᛲᛲᛳ, r4.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432469391708160L));
                                } catch (Exception e2) {
                                    String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1330100376702976L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, e2);
                                    return;
                                }
                                break;
                            case 1:
                                try {
                                    ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(r6.ᲇᛲᛲᛳ, r4.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432469391708160L));
                                } catch (Exception e3) {
                                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1330139031408640L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, e3);
                                    return;
                                }
                                break;
                            default:
                                ((ᛶᛸᲁᛴ) r6.ᛴᛱᛲᛵ).ᲁᲈᲁᛶ(r4);
                                break;
                        }
                    }
                });
                final byte b2 = 1;
                r16.ᛶᛴᛵᲁ.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᛲᛸᲈ
                    public final /* synthetic */ ᲀᲀᛳᲁ ᛲᛲᛸᲈ;

                    {
                        this.ᛲᛲᛸᲈ = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b3 = b2;
                        ᛲᲀᛳᲇ r4 = r17;
                        ᲀᲀᛳᲁ r6 = this.ᛲᛲᛸᲈ;
                        switch (b3) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                try {
                                    ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(r6.ᲇᛲᛲᛳ, r4.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432469391708160L));
                                } catch (Exception e2) {
                                    String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1330100376702976L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, e2);
                                    return;
                                }
                                break;
                            case 1:
                                try {
                                    ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(r6.ᲇᛲᛲᛳ, r4.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432469391708160L));
                                } catch (Exception e3) {
                                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1330139031408640L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, e3);
                                    return;
                                }
                                break;
                            default:
                                ((ᛶᛸᲁᛴ) r6.ᛴᛱᛲᛵ).ᲁᲈᲁᛶ(r4);
                                break;
                        }
                    }
                });
                final byte b3 = 2;
                r16.ᛳᲈᲁᛲ.setOnClickListener(new View.OnClickListener(this) { // from class: yyds.ᛲᛸᲈ
                    public final /* synthetic */ ᲀᲀᛳᲁ ᛲᛲᛸᲈ;

                    {
                        this.ᛲᛲᛸᲈ = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b4 = b3;
                        ᛲᲀᛳᲇ r4 = r17;
                        ᲀᲀᛳᲁ r6 = this.ᛲᛲᛸᲈ;
                        switch (b4) {
                            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                                try {
                                    ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(r6.ᲇᛲᛲᛳ, r4.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432469391708160L));
                                } catch (Exception e2) {
                                    String str4 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1330100376702976L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str4, e2);
                                    return;
                                }
                                break;
                            case 1:
                                try {
                                    ᛶᲀᲇᛶ.ᛵᲇᛴᲇ(r6.ᲇᛲᛲᛳ, r4.ᛶᛴᛵᲁ, ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-432469391708160L));
                                } catch (Exception e3) {
                                    String str5 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1330139031408640L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str5, e3);
                                    return;
                                }
                                break;
                            default:
                                ((ᛶᛸᲁᛴ) r6.ᛴᛱᛲᛵ).ᲁᲈᲁᛶ(r4);
                                break;
                        }
                    }
                });
                break;
        }
    }

    public ᲀᲀᛳᲁ(Context context, List list, int i, ᛶᛸᲁᛴ r6, byte b) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1329877038403584L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-1329911398141952L);
        this.ᲇᛲᛲᛳ = context;
        this.ᛸᛲᛵᲁ = list;
        this.ᲇᛸᛵᛶ = i;
        this.ᛴᛱᛲᛵ = r6;
    }
}

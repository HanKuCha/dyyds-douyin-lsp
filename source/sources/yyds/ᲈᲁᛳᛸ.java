package yyds;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᲈᲁᛳᛸ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ ᲇᲀᛲᲇ ᛶᛲᲁᲀ;
    public final /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ byte ᲀᛵᛵᲁ;
    public final /* synthetic */ Context ᲁᲈᛳᛸ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲈᲁᛳᛸ(Object obj, Context context, ᲇᲀᛲᲇ r3, ᛲᛲᛷ r4, byte b) {
        super(2, r4);
        this.ᲀᛵᛵᲁ = b;
        this.ᛷᲈᛸᲀ = obj;
        this.ᲁᲈᛳᛸ = context;
        this.ᛶᛲᲁᲀ = r3;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        byte b = this.ᲀᛵᛵᲁ;
        byte b2 = 0;
        byte b3 = 1;
        ᛲᛱᛴᲀ r8 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲇᲀᛲᲇ r9 = this.ᛶᛲᲁᲀ;
        Context context = this.ᲁᲈᛳᛸ;
        Object obj2 = this.ᛷᲈᛸᲀ;
        ᛲᛲᛷ r11 = null;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ((String) obj2);
                    ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                    boolean z = ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context);
                    TextView textView = r9.ᛸᛳᛱᛷ;
                    if (z) {
                        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319614831038464L));
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context, r9, r11, b2));
                    } else {
                        textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319460212215808L));
                    }
                }
                Throwable th = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th != null) {
                    String message = th.getMessage();
                    if (message == null) {
                        message = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-122583206334464L);
                    }
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(message);
                }
                break;
            case 1:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ((String) obj2);
                    ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                    boolean z2 = ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context);
                    TextView textView2 = r9.ᲁᛱᲇᛳ;
                    if (z2) {
                        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319408672608256L));
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context, r9, r11, b3));
                    } else {
                        textView2.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319348543066112L));
                    }
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th2 != null) {
                    String message2 = th2.getMessage();
                    if (message2 == null) {
                        message2 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-134334236856320L);
                    }
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(message2);
                }
                break;
            case 2:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-401129015349248L));
                    new AlertDialog.Builder(context).setTitle(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319133794701312L)).setMessage(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319155269537792L)).setPositiveButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319314183327744L), new ᲁᛳᛶᛲ(context, r9, b2)).setNegativeButton(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319335658164224L), (DialogInterface.OnClickListener) null).show();
                }
                Throwable th3 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th3 != null) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-401163375087616L) + th3.getMessage());
                }
                break;
            default:
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ((String) obj2);
                    ᛸᛶᛴᛶ.ᛶᛴᛵᲁ.getClass();
                    boolean z3 = ᛸᛶᛴᛶ.ᛴᛱᛲᛵ(context);
                    TextView textView3 = r9.ᲁᛱᲇᛳ;
                    if (z3) {
                        textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319408672608256L));
                        ᛸᲁᲇᛱ.ᛵᛷᛶ(3, null, ᲁᲇᲇᛵ.ᲈᛵᲇᛶ(), new ᛱᲀᛴᲀ(context, r9, r11, b3));
                    } else {
                        textView3.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-319348543066112L));
                    }
                }
                Throwable th4 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th4 != null) {
                    String message3 = th4.getMessage();
                    if (message3 == null) {
                        message3 = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-377936191950848L);
                    }
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(message3);
                }
                break;
        }
        return r8;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᲀᛵᛵᲁ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛷᲈᛱᲈ r3 = (ᛷᲈᛱᲈ) obj;
        ᛲᛲᛷ r4 = (ᛲᛲᛷ) obj2;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ᲈᲁᛳᛸ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
            case 1:
                ((ᲈᲁᛳᛸ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
            case 2:
                ((ᲈᲁᛳᛸ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
            default:
                ((ᲈᲁᛳᛸ) ᲁᲈᛳᛸ(r3, r4)).ᛲᛴᲁᛷ(r1);
                break;
        }
        return r1;
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r9) {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᲈᲁᛳᛸ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r9, (byte) 0);
            case 1:
                return new ᲈᲁᛳᛸ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r9, (byte) 1);
            case 2:
                return new ᲈᲁᛳᛸ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r9, (byte) 2);
            default:
                return new ᲈᲁᛳᛸ(this.ᛷᲈᛸᲀ, this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, r9, (byte) 3);
        }
    }
}

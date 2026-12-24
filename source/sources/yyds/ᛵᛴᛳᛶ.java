package yyds;

import android.app.Dialog;
import android.content.Context;
import android.widget.TextView;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛵᛴᛳᛶ extends ᛸᛶᛶᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ long ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛸᛲᲁᲀ ᛵᛷᛶ;
    public final /* synthetic */ File ᛶᛲᲁᲀ;
    public /* synthetic */ Object ᛷᲈᛸᲀ;
    public final /* synthetic */ ᲇᲇᛱᛱ ᛸᛳᛶᲁ;
    public boolean ᲀᛵᛵᲁ;
    public final /* synthetic */ Context ᲁᛱᲇᛳ;
    public final /* synthetic */ TextView ᲁᛵᲀᛵ;
    public final /* synthetic */ Dialog ᲁᲈᛳᛸ;
    public final /* synthetic */ long ᲇᲈᛱᛵ;
    public final /* synthetic */ TextView ᲈᛶᛱᛳ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛵᛴᛳᛶ(Dialog dialog, File file, Context context, long j, long j2, ᛸᛲᲁᲀ r8, ᲇᲇᛱᛱ r9, TextView textView, TextView textView2, ᛲᛲᛷ r12) {
        super(2, r12);
        this.ᲁᲈᛳᛸ = dialog;
        this.ᛶᛲᲁᲀ = file;
        this.ᲁᛱᲇᛳ = context;
        this.ᛲᛴᲁᛷ = j;
        this.ᲇᲈᛱᛵ = j2;
        this.ᛵᛷᛶ = r8;
        this.ᛸᛳᛶᲁ = r9;
        this.ᲁᛵᲀᛵ = textView;
        this.ᲈᛶᛱᛳ = textView2;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00cd  */
    @Override // yyds.ᛲᛲᛷᛲ
    public final Object ᛲᛴᲁᛷ(Object obj) {
        Object obj2;
        ᛳᛴᛵᛴ r2;
        ᛷᲈᛱᲈ r1 = (ᛷᲈᛱᲈ) this.ᛷᲈᛸᲀ;
        boolean z = this.ᲀᛵᛵᲁ;
        try {
            if (!z) {
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
                File file = this.ᛶᛲᲁᲀ;
                Context context = this.ᲁᛱᲇᛳ;
                long j = this.ᛲᛴᲁᛷ;
                long j2 = this.ᲇᲈᛱᛵ;
                ᛳᛶᲈᲇ r13 = ᛲᲁᲀᛶ.ᛶᛴᛵᲁ;
                ᛷᲀᛸᛱ r14 = ᛷᲀᛸᛱ.ᛲᛲᛸᲈ;
                ᛶᛲᛴᲈ r4 = new ᛶᛲᛴᲈ(file, context, j, j2, null);
                this.ᛷᲈᛸᲀ = r1;
                this.ᲀᛵᛵᲁ = true;
                obj = ᛸᲁᲇᛱ.ᛲᲀᛳᛶ(r14, r4, this);
                ᛱᲇᛶ r0 = ᛱᲇᛶ.ᛴᛱᛲᛵ;
                if (obj == r0) {
                    return r0;
                }
            } else {
                if (!z) {
                    ᛱᛶᲁᛸ.ᲁᲈᛳᛸ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-387376530067456L));
                    return null;
                }
                ᲈᲀᛳᛷ.ᲇᲀᛴᛸ(obj);
            }
            obj2 = (ᛳᛴᛵᛴ) obj;
        } catch (Throwable th) {
            obj2 = new ᛴᲇᛴᛶ(th);
        }
        if (ᲀᛷᛷᛱ.ᛲᲀᛳᛶ(r1)) {
            Dialog dialog = this.ᲁᲈᛳᛸ;
            if (dialog.isShowing()) {
                if (!(obj2 instanceof ᛴᲇᛴᛶ)) {
                    this.ᛵᛷᛶ.ᲁᲈᲁᛶ(((ᛳᛴᛵᛴ) obj2).ᛶᛴᛵᲁ);
                    dialog.dismiss();
                }
                Throwable th2 = ᲈᲈᲇᛲ.ᛶᛴᛵᲁ(obj2);
                if (th2 != null) {
                    String str = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-387243386081280L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940770181255168L);
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-940804540993536L);
                    ᛴᲁᲀᛱ.ᛶᛴᛵᲁ.getClass();
                    ᛴᲁᲀᛱ.ᲈᛴᛱᲇ(str, th2);
                    ᛱᛶᲀᲁ.ᛵᛸᛵᛴ(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-387290630721536L));
                    this.ᛸᛳᛶᲁ.ᛴᛱᛲᛵ = false;
                    dialog.setCancelable(true);
                    dialog.setCanceledOnTouchOutside(true);
                    this.ᲁᛵᲀᛵ.setEnabled(true);
                    TextView textView = this.ᲈᛶᛱᛳ;
                    textView.setEnabled(true);
                    textView.setAlpha(1.0f);
                    textView.setText(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-387350760263680L));
                }
            } else {
                r2 = (ᛳᛴᛵᛴ) (obj2 instanceof ᛴᲇᛴᛶ ? null : obj2);
                if (r2 != null) {
                    r2.ᛶᛴᛵᲁ.delete();
                }
            }
        } else {
            r2 = (ᛳᛴᛵᛴ) (obj2 instanceof ᛴᲇᛴᛶ ? null : obj2);
            if (r2 != null) {
                r2.ᛶᛴᛵᲁ.delete();
            }
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        return ((ᛵᛴᛳᛶ) ᲁᲈᛳᛸ((ᛷᲈᛱᲈ) obj, (ᛲᛲᛷ) obj2)).ᛲᛴᲁᛷ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
    }

    @Override // yyds.ᛲᛲᛷᛲ
    public final ᛲᛲᛷ ᲁᲈᛳᛸ(Object obj, ᛲᛲᛷ r15) {
        ᛵᛴᛳᛶ r0 = new ᛵᛴᛳᛶ(this.ᲁᲈᛳᛸ, this.ᛶᛲᲁᲀ, this.ᲁᛱᲇᛳ, this.ᛲᛴᲁᛷ, this.ᲇᲈᛱᛵ, this.ᛵᛷᛶ, this.ᛸᛳᛶᲁ, this.ᲁᛵᲀᛵ, this.ᲈᛶᛱᛳ, r15);
        r0.ᛷᲈᛸᲀ = obj;
        return r0;
    }
}

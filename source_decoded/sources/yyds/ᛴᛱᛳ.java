package yyds;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛱᛳ implements ᛵᲁᛴᛱ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᛱᛳ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    public final String toString() {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((ᲀᛸᲁᛱ) obj).getClass().getSimpleName() + '@' + ᛳᛲᛵᲁ.ᛷᲈᛸᲀ(this) + ']';
            default:
                return "DisposeOnCancel[" + ((ᛳᛸᲈᛴ) obj) + ']';
        }
    }

    @Override // yyds.ᛵᲁᛴᛱ
    public final void ᛶᛴᛵᲁ(Throwable th) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((ᲀᛸᲁᛱ) obj).ᲁᲈᲁᛶ(th);
                break;
            default:
                ((ᛳᛸᲈᛴ) obj).ᛶᛴᛵᲁ();
                break;
        }
    }
}

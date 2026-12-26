package yyds;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲁᛴᛳ extends ContentObserver {
    public final /* synthetic */ byte ᛶᛴᛵᲁ = 0;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛳᲁᛴᛳ(ᛵᛴᛲᛶ r2) {
        super(new Handler());
        this.ᲈᛵᲇᛶ = r2;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.ᛶᛴᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛵᛴᛲᛶ r1 = (ᛵᛴᛲᛶ) this.ᲈᛵᲇᛶ;
                if (r1.ᛲᛲᛸᲈ && (cursor = r1.ᲁᲈᲁᛶ) != null && !cursor.isClosed()) {
                    r1.ᛴᛱᛲᛵ = r1.ᲁᲈᲁᛶ.requery();
                    break;
                }
                break;
            default:
                super.onChange(z);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛳᲁᛴᛳ(ᲁᲁᛴ r2, Handler handler) {
        super(handler);
        this.ᲈᛵᲇᛶ = r2;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        switch (this.ᛶᛴᛵᲁ) {
            case 1:
                ((ᲁᲁᛴ) this.ᲈᛵᲇᛶ).ᛸᛳᛶᲁ(ᛲᛱᛴᲀ.ᛶᛴᛵᲁ);
                break;
            default:
                super.onChange(z, uri);
                break;
        }
    }
}

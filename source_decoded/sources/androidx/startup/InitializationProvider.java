package androidx.startup;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Trace;
import yyds.ᛱᛵᲀᛸ;
import yyds.ᛸᲀᲈᛷ;
import yyds.ᲀᛸᛳᲀ;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class InitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw new IllegalStateException("Not allowed.");
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x003c */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            throw new ᲀᛸᛳᲀ("Context cannot be null");
        }
        if (context.getApplicationContext() == null) {
            return true;
        }
        ᛸᲀᲈᛷ r0 = ᛸᲀᲈᛷ.ᲈᛶᛱᛳ(context);
        Class<?> cls = getClass();
        Context context2 = (Context) r0.ᛸᛳᛱᛷ;
        try {
            ᛱᛵᲀᛸ.ᲀᛵᛵᲁ("Startup");
            r0.ᛲᛴᲁᛷ(context2.getPackageManager().getProviderInfo(new ComponentName(context2, cls), 128).metaData);
            Trace.endSection();
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            throw new ᲀᛸᛳᲀ(e);
        }
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }
}

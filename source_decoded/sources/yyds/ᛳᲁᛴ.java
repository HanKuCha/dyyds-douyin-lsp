package yyds;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛳᲁᛴ {
    public static final ᛵᛳᛲᛵ ᛶᛴᛵᲁ = new ᛵᛳᛲᛵ(2);
    public static final ᲇᛶᛸᛲ ᲈᛵᲇᛶ = new ᲇᛶᛸᛲ(0);

    public static ᛷᛲᲈᛲ ᛶᛴᛵᲁ(Context context, List list) {
        ᛷᛲᲈᛲ r6;
        String str;
        Typeface typeface;
        ᛱᛵᲀᛸ.ᲀᛵᛵᲁ("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                ᲈᛵᛱᛷ r3 = (ᲈᛵᛱᛷ) list.get(i);
                if (Build.VERSION.SDK_INT < 31 || (typeface = ᛲᲁᛸ.ᲇᛸᛵᛶ((str = r3.ᲇᛸᛵᛶ))) == null || ᛲᲁᛸ.ᛴᛱᛲᛵ(typeface) == null) {
                    ProviderInfo providerInfo = ᲈᛵᲇᛶ(context.getPackageManager(), r3, context.getResources());
                    if (providerInfo == null) {
                        r6 = new ᛷᛲᲈᛲ((byte) 1);
                        return r6;
                    }
                    arrayList.add(ᲇᛲᛲᛳ(context, r3, providerInfo.authority));
                } else {
                    arrayList.add(new ᛳᛳᛶ[]{new ᛳᛳᛶ(str, r3.ᛴᛱᛲᛵ)});
                }
            }
            r6 = new ᛷᛲᲈᛲ();
            r6.ᛶᛴᛵᲁ = false;
            r6.ᲈᛵᲇᛶ = arrayList;
            return r6;
        } finally {
            Trace.endSection();
        }
    }

    public static ᛳᛳᛶ[] ᲇᛲᛲᛳ(Context context, ᲈᛵᛱᛷ r21, String str) {
        String[] strArr;
        ᛱᛵᲀᛸ.ᲀᛵᛵᲁ("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
            Cursor cursorQuery = null;
            try {
                String[] strArr2 = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                ᛱᛵᲀᛸ.ᲀᛵᛵᲁ("ContentQueryWrapper.query");
                try {
                    String str2 = r21.ᛴᛱᛲᛵ;
                    String str3 = r21.ᲇᛲᛲᛳ;
                    if (str2 == null) {
                        strArr = new String[]{str3};
                        break;
                    }
                    int length = str2.length();
                    int iCharCount = 0;
                    while (true) {
                        if (iCharCount >= length) {
                            strArr = new String[]{str3};
                            break;
                        }
                        int iCodePointAt = str2.codePointAt(iCharCount);
                        if (!Character.isWhitespace(iCodePointAt)) {
                            strArr = new String[]{str3, "VF"};
                            break;
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                    String[] strArr3 = strArr;
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        try {
                            cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr2, "query = ?", strArr3, null, null);
                        } catch (RemoteException e) {
                            Log.w("FontsProvider", "Unable to query the content provider", e);
                        }
                    }
                    Trace.endSection();
                    if (cursorQuery != null && cursorQuery.getCount() > 0) {
                        int columnIndex = cursorQuery.getColumnIndex("result_code");
                        arrayList = new ArrayList();
                        int columnIndex2 = cursorQuery.getColumnIndex("_id");
                        int columnIndex3 = cursorQuery.getColumnIndex("file_id");
                        int columnIndex4 = cursorQuery.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursorQuery.getColumnIndex("font_weight");
                        int columnIndex6 = cursorQuery.getColumnIndex("font_italic");
                        while (cursorQuery.moveToNext()) {
                            int i = columnIndex != -1 ? cursorQuery.getInt(columnIndex) : 0;
                            arrayList.add(new ᛳᛳᛶ(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorQuery.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorQuery.getLong(columnIndex3)), columnIndex4 != -1 ? cursorQuery.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursorQuery.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorQuery.getInt(columnIndex6) == 1, r21.ᛴᛱᛲᛵ, i));
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.close();
                    }
                    ᛳᛳᛶ[] r0 = (ᛳᛳᛶ[]) arrayList.toArray(new ᛳᛳᛶ[0]);
                    Trace.endSection();
                    return r0;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } catch (Throwable th2) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public static ProviderInfo ᲈᛵᲇᛶ(PackageManager packageManager, ᲈᛵᛱᛷ r10, Resources resources) {
        ᲇᛶᛸᛲ r0 = ᲈᛵᲇᛶ;
        ᛵᛳᛲᛵ r1 = ᛶᛴᛵᲁ;
        ᛱᛵᲀᛸ.ᲀᛵᛵᲁ("FontProvider.getProvider");
        try {
            List list = r10.ᛸᛲᛵᲁ;
            String str = r10.ᛶᛴᛵᲁ;
            String str2 = r10.ᲈᛵᲇᛶ;
            if (list == null) {
                list = ᛳᛲᛵᲁ.ᛲᲀᛳᛶ(resources, 0);
            }
            ᲁᛳᛱᲈ r11 = new ᲁᛳᛱᲈ();
            r11.ᛶᛴᛵᲁ = str;
            r11.ᲈᛵᲇᛶ = str2;
            r11.ᲇᛲᛲᛳ = list;
            ProviderInfo providerInfoResolveContentProvider = (ProviderInfo) r1.ᲈᛵᲇᛶ(r11);
            if (providerInfoResolveContentProvider == null) {
                providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
                if (providerInfoResolveContentProvider == null) {
                    throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
                }
                if (!providerInfoResolveContentProvider.packageName.equals(str2)) {
                    throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
                }
                Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                Collections.sort(arrayList, r0);
                for (int i = 0; i < list.size(); i++) {
                    ArrayList arrayList2 = new ArrayList((Collection) list.get(i));
                    Collections.sort(arrayList2, r0);
                    if (arrayList.size() == arrayList2.size()) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= arrayList.size()) {
                                r1.ᲇᛲᛲᛳ(r11, providerInfoResolveContentProvider);
                            } else {
                                if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                }
                Trace.endSection();
                return null;
            }
            Trace.endSection();
            return providerInfoResolveContentProvider;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}

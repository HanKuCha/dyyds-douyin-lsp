package yyds;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛲᛲᛷ implements ᛲᲇᛶᛲ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final Object ᲇᛲᛲᛳ;
    public final Object ᲈᛵᲇᛶ;

    public ᲇᛲᛲᛷ(Context context, ᛴᛵᛴᛲ r3) {
        this.ᛶᛴᛵᲁ = (byte) 1;
        this.ᲈᛵᲇᛶ = context.getApplicationContext();
        this.ᲇᛲᛲᛳ = r3;
    }

    public final String toString() {
        switch (this.ᛶᛴᛵᲁ) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.ᲈᛵᲇᛶ).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final ᲀᛱᛸᛷ ᛶᛴᛵᲁ(Object obj, int i, int i2, ᛲᛷᛴᛶ r12) {
        ᲀᛱᛸᛷ r6;
        Uri uri;
        byte b = this.ᛶᛴᛵᲁ;
        ᲀᛱᛸᛷ r3 = null;
        Object obj2 = this.ᲈᛵᲇᛶ;
        Object obj3 = this.ᲇᛲᛲᛳ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Uri uri2 = (Uri) obj;
                return new ᲀᛱᛸᛷ(new ᲇᛸᛷᛳ(uri2), ((ᛸᛶᛷᲈ) obj3).ᛸᛳᛱᛷ((AssetManager) obj2, uri2.toString().substring(22)));
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) r12.ᲇᛲᛲᛳ(ᛸᛵᛶᛱ.ᲈᛵᲇᛶ);
                return new ᲀᛱᛸᛷ(new ᲇᛸᛷᛳ(num), new ᛷᲇᛴᛵ(theme, theme != null ? theme.getResources() : ((Context) obj2).getResources(), (ᛴᛵᛴᛲ) obj3, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                ᲀᛱᲀᲀ r5 = null;
                for (int i3 = 0; i3 < size; i3++) {
                    ᛲᲇᛶᛲ r7 = (ᛲᲇᛶᛲ) arrayList.get(i3);
                    if (r7.ᲈᛵᲇᛶ(obj) && (r6 = r7.ᛶᛴᛵᲁ(obj, i, i2, r12)) != null) {
                        r5 = r6.ᛶᛴᛵᲁ;
                        arrayList2.add(r6.ᲈᛵᲇᛶ);
                    }
                }
                if (arrayList2.isEmpty() || r5 == null) {
                    return null;
                }
                return new ᲀᛱᛸᛷ(r5, new ᲁᛸᛲᛵ(arrayList2, (ᛸᲀᲈᛷ) obj3));
            case 3:
                Integer num2 = (Integer) obj;
                try {
                    uri = Uri.parse("android.resource://" + ((Resources) obj3).getResourcePackageName(num2.intValue()) + '/' + num2);
                    break;
                } catch (Resources.NotFoundException e) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        Log.w("ResourceLoader", "Received invalid resource id: " + num2, e);
                    }
                    uri = null;
                }
                if (uri != null) {
                    return ((ᛲᲇᛶᛲ) obj2).ᛶᛴᛵᲁ(uri, i, i2, r12);
                }
                return null;
            default:
                Uri uri3 = (Uri) obj;
                ᛲᲇᛶᛲ r8 = (ᛲᲇᛶᛲ) obj3;
                List<String> pathSegments = uri3.getPathSegments();
                if (pathSegments.size() == 1) {
                    try {
                        int i4 = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (i4 != 0) {
                            r3 = r8.ᛶᛴᛵᲁ(Integer.valueOf(i4), i, i2, r12);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return r3;
                    } catch (NumberFormatException e2) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return r3;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e2);
                        return r3;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                Context context = (Context) obj2;
                int identifier = context.getResources().getIdentifier(pathSegments2.get(1), pathSegments2.get(0), context.getPackageName());
                if (identifier != 0) {
                    return r8.ᛶᛴᛵᲁ(Integer.valueOf(identifier), i, i2, r12);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
    }

    @Override // yyds.ᛲᲇᛶᛲ
    public final boolean ᲈᛵᲇᛶ(Object obj) {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                return true;
            case 2:
                Iterator it = ((ArrayList) obj2).iterator();
                while (it.hasNext()) {
                    if (((ᛲᲇᛶᛲ) it.next()).ᲈᛵᲇᛶ(obj)) {
                        return true;
                    }
                }
                return false;
            case 3:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) obj2).getPackageName().equals(uri2.getAuthority());
        }
    }

    public ᲇᛲᛲᛷ(Resources resources, ᛲᲇᛶᛲ r3) {
        this.ᛶᛴᛵᲁ = (byte) 3;
        this.ᲇᛲᛲᛳ = resources;
        this.ᲈᛵᲇᛶ = r3;
    }

    public /* synthetic */ ᲇᛲᛲᛷ(Object obj, Object obj2, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
        this.ᲇᛲᛲᛳ = obj2;
    }

    public ᲇᛲᛲᛷ(Context context, ᛲᲇᛶᛲ r3) {
        this.ᛶᛴᛵᲁ = (byte) 4;
        this.ᲈᛵᲇᛶ = context.getApplicationContext();
        this.ᲇᛲᛲᛳ = r3;
    }
}

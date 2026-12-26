package yyds;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᲁᛷ extends ᛷᛸᛳᲀ {
    public final /* synthetic */ byte ᲀᛵᛵᲁ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᛳᛶᲁᛷ(ContentResolver contentResolver, Uri uri, boolean z, byte b) {
        super(contentResolver, uri, z);
        this.ᲀᛵᛵᲁ = b;
    }

    @Override // yyds.ᛷᛸᛳᲀ
    public final Object ᛴᛱᛲᛵ(ContentResolver contentResolver, Uri uri) throws FileNotFoundException {
        byte b = this.ᲀᛵᛵᲁ;
        boolean z = this.ᛴᛱᛲᛵ;
        ContentResolver contentResolver2 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = (z && ᛱᲈᛳᛲ.ᲈᛶᛱᛳ(uri) && SdkExtensions.getExtensionVersion(30) >= 17) ? MediaStore.openAssetFileDescriptor(contentResolver2, uri, "r", null) : contentResolver2.openAssetFileDescriptor(uri, "r");
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    return assetFileDescriptorOpenAssetFileDescriptor;
                }
                ᛶᲀᲁᛲ.ᛲᲀᛳᛶ(uri, "FileDescriptor is null for: ");
                return null;
            default:
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor2 = (z && ᛱᲈᛳᛲ.ᲈᛶᛱᛳ(uri) && SdkExtensions.getExtensionVersion(30) >= 17) ? MediaStore.openAssetFileDescriptor(contentResolver2, uri, "r", null) : contentResolver2.openAssetFileDescriptor(uri, "r");
                if (assetFileDescriptorOpenAssetFileDescriptor2 != null) {
                    return assetFileDescriptorOpenAssetFileDescriptor2.getParcelFileDescriptor();
                }
                ᛶᲀᲁᛲ.ᛲᲀᛳᛶ(uri, "FileDescriptor is null for: ");
                return null;
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final Class ᛶᛴᛵᲁ() {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return AssetFileDescriptor.class;
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // yyds.ᛷᛸᛳᲀ
    public final void ᲇᛲᛲᛳ(Object obj) throws IOException {
        switch (this.ᲀᛵᛵᲁ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ((AssetFileDescriptor) obj).close();
                break;
            default:
                ((ParcelFileDescriptor) obj).close();
                break;
        }
    }
}

package yyds;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ext.SdkExtensions;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛷᛸᛳᲀ implements ᛴᛴᲁᛲ {
    public final Uri ᛲᛲᛸᲈ;
    public final boolean ᛴᛱᛲᛵ;
    public Object ᛸᛳᛱᛷ;
    public final ContentResolver ᲁᲈᲁᛶ;

    public ᛷᛸᛳᲀ(ContentResolver contentResolver, Uri uri, boolean z) {
        this.ᲁᲈᲁᛶ = contentResolver;
        this.ᛲᛲᛸᲈ = uri;
        this.ᛴᛱᛲᛵ = z;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void cancel() {
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    public Object ᛴᛱᛲᛵ(ContentResolver contentResolver, Uri uri) throws FileNotFoundException {
        Uri uriLookupContact;
        InputStream inputStreamOpenContactPhotoInputStream;
        int iMatch = ᲀᛱᲈᛳ.ᲀᛵᛵᲁ.match(uri);
        if (iMatch == 1) {
            uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
            if (uriLookupContact != null) {
                throw new FileNotFoundException("Contact cannot be found");
            }
            inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriLookupContact, true);
        } else if (iMatch == 3) {
            inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
        } else if (iMatch == 5) {
            uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
            if (uriLookupContact != null) {
                throw new FileNotFoundException("Contact cannot be found");
            }
            inputStreamOpenContactPhotoInputStream = ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uriLookupContact, true);
        } else if (this.ᛴᛱᛲᛵ && ᛱᲈᛳᛲ.ᲈᛶᛱᛳ(uri) && SdkExtensions.getExtensionVersion(30) >= 17) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = MediaStore.openAssetFileDescriptor(contentResolver, uri, "r", null);
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                ᛶᲀᲁᛲ.ᛲᲀᛳᛶ(uri, "FileDescriptor is null for: ");
                return null;
            }
            try {
                inputStreamOpenContactPhotoInputStream = assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
            } catch (IOException e) {
                try {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                } catch (Exception unused) {
                }
                throw ((FileNotFoundException) new FileNotFoundException("Unable to create stream").initCause(e));
            }
        } else {
            inputStreamOpenContactPhotoInputStream = contentResolver.openInputStream(uri);
        }
        if (inputStreamOpenContactPhotoInputStream != null) {
            return inputStreamOpenContactPhotoInputStream;
        }
        ᛶᲀᲁᛲ.ᛲᲀᛳᛶ(uri, "InputStream is null for ");
        return null;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᛸᛲᛵᲁ(ᲁᛱᲀᛳ r2, ᲁᛴᲁᛱ r3) {
        try {
            Object obj = ᛴᛱᛲᛵ(this.ᲁᲈᲁᛶ, this.ᛲᛲᛸᲈ);
            this.ᛸᛳᛱᛷ = obj;
            r3.ᛴᛱᛲᛵ(obj);
        } catch (FileNotFoundException e) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e);
            }
            r3.ᲇᛲᛲᛳ(e);
        }
    }

    public void ᲇᛲᛲᛳ(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final int ᲇᛸᛵᛶ() {
        return 1;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᲈᛵᲇᛶ() {
        Object obj = this.ᛸᛳᛱᛷ;
        if (obj != null) {
            try {
                ᲇᛲᛲᛳ(obj);
            } catch (IOException unused) {
            }
        }
    }
}

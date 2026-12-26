package yyds;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲁᲈᲈ implements ᛴᛴᲁᛲ {
    public final int ᛲᛲᛸᲈ;
    public final ᲀᲈᛷᲇ ᛴᛱᛲᛵ;
    public InputStream ᛸᛳᛱᛷ;
    public volatile boolean ᲀᛵᛵᲁ;
    public HttpURLConnection ᲁᲈᲁᛶ;

    public ᛸᲁᲈᲈ(ᲀᲈᛷᲇ r1, int i) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = i;
    }

    public static int ᲇᛲᛲᛳ(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void cancel() {
        this.ᲀᛵᛵᲁ = true;
    }

    public final InputStream ᛴᛱᛲᛵ(URL url, int i, URL url2, Map map) throws ᛸᛷᛷᛳ {
        if (i >= 5) {
            throw new ᛸᛷᛷᛳ("Too many (> 5) redirects!", -1, (IOException) null);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new ᛸᛷᛷᛳ("In re-direct loop", -1, (IOException) null);
                }
            } catch (URISyntaxException unused) {
            }
        }
        int i2 = this.ᛲᛲᛸᲈ;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setConnectTimeout(i2);
            httpURLConnection.setReadTimeout(i2);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.ᲁᲈᲁᛶ = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.ᛸᛳᛱᛷ = this.ᲁᲈᲁᛶ.getInputStream();
                if (this.ᲀᛵᛵᲁ) {
                    return null;
                }
                int i3 = ᲇᛲᛲᛳ(this.ᲁᲈᲁᛶ);
                int i4 = i3 / 100;
                if (i4 == 2) {
                    HttpURLConnection httpURLConnection2 = this.ᲁᲈᲁᛶ;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.ᛸᛳᛱᛷ = new ᲁᛱᛸᛳ(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                            }
                            this.ᛸᛳᛱᛷ = httpURLConnection2.getInputStream();
                        }
                        return this.ᛸᛳᛱᛷ;
                    } catch (IOException e) {
                        throw new ᛸᛷᛷᛳ("Failed to obtain InputStream", ᲇᛲᛲᛳ(httpURLConnection2), e);
                    }
                }
                if (i4 != 3) {
                    if (i3 == -1) {
                        throw new ᛸᛷᛷᛳ("Http request failed", i3, (IOException) null);
                    }
                    try {
                        throw new ᛸᛷᛷᛳ(this.ᲁᲈᲁᛶ.getResponseMessage(), i3, (IOException) null);
                    } catch (IOException e2) {
                        throw new ᛸᛷᛷᛳ("Failed to get a response message", i3, e2);
                    }
                }
                String headerField = this.ᲁᲈᲁᛶ.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    throw new ᛸᛷᛷᛳ("Received empty or null redirect url", i3, (IOException) null);
                }
                try {
                    URL url3 = new URL(url, headerField);
                    ᲈᛵᲇᛶ();
                    return ᛴᛱᛲᛵ(url3, i + 1, url, map);
                } catch (MalformedURLException e3) {
                    throw new ᛸᛷᛷᛳ("Bad redirect url: " + headerField, i3, e3);
                }
            } catch (IOException e4) {
                throw new ᛸᛷᛷᛳ("Failed to connect or obtain data", ᲇᛲᛲᛳ(this.ᲁᲈᲁᛶ), e4);
            }
        } catch (IOException e5) {
            throw new ᛸᛷᛷᛳ("URL.openConnection threw", 0, e5);
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final Class ᛶᛴᛵᲁ() {
        return InputStream.class;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᛸᛲᛵᲁ(ᲁᛱᲀᛳ r9, ᲁᛴᲁᛱ r10) {
        ᲀᲈᛷᲇ r11 = this.ᛴᛱᛲᛵ;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            r10.ᛴᛱᛲᛵ(ᛴᛱᛲᛵ(r11.ᛸᛲᛵᲁ(), 0, null, r11.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ()));
        } catch (IOException e) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e);
            }
            r10.ᲇᛲᛲᛳ(e);
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + ᛸᲁᛴᛵ.ᛲᛴᲁᛷ(jElapsedRealtimeNanos));
            }
        }
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final int ᲇᛸᛵᛶ() {
        return 2;
    }

    @Override // yyds.ᛴᛴᲁᛲ
    public final void ᲈᛵᲇᛶ() {
        InputStream inputStream = this.ᛸᛳᛱᛷ;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.ᲁᲈᲁᛶ;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.ᲁᲈᲁᛶ = null;
    }
}

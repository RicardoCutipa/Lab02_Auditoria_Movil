package com.mopub.common;

import android.net.Uri;
import android.os.AsyncTask;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import o.zu;
/* loaded from: classes3.dex */
public class c extends AsyncTask {
    public final a a;

    /* loaded from: classes3.dex */
    public interface a {
        void a(String str, Throwable th);

        void onSuccess(String str);
    }

    public c(a aVar) {
        this.a = aVar;
    }

    public static void c(String str, a aVar) {
        try {
            zu.b(new c(aVar), str);
        } catch (Exception e) {
            aVar.a("Failed to resolve url", e);
        }
    }

    public static String e(String str, HttpURLConnection httpURLConnection) {
        URI uri = new URI(str);
        int responseCode = httpURLConnection.getResponseCode();
        String headerField = httpURLConnection.getHeaderField("Location");
        if (responseCode >= 300 && responseCode < 400) {
            try {
                return uri.resolve(headerField).toString();
            } catch (IllegalArgumentException unused) {
                throw new URISyntaxException(headerField, "Unable to parse invalid URL");
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a */
    public String doInBackground(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            int i = 0;
            try {
                String str = strArr[0];
                String str2 = null;
                while (str != null && i < 10) {
                    if (!UrlAction.OPEN_IN_APP_BROWSER.shouldTryHandlingUrl(Uri.parse(str))) {
                        return str;
                    }
                    i++;
                    str2 = str;
                    str = b(str);
                }
                return str2;
            } catch (IOException | URISyntaxException unused) {
            }
        }
        return null;
    }

    public final String b(String str) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        } catch (Throwable th) {
            th = th;
        }
        try {
            httpURLConnection.setInstanceFollowRedirects(false);
            String e = e(str, httpURLConnection);
            httpURLConnection.disconnect();
            return e;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection2 = httpURLConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
            throw th;
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: d */
    public void onPostExecute(String str) {
        super.onPostExecute(str);
        if (!isCancelled() && str != null) {
            this.a.onSuccess(str);
        } else {
            onCancelled();
        }
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        this.a.a("Task for resolving url was cancelled", null);
    }
}

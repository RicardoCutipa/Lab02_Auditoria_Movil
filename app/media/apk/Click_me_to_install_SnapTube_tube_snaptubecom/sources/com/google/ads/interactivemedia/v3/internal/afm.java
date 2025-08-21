package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.net.Uri;
/* loaded from: classes2.dex */
public final class afm {
    private String a = "ad.doubleclick.net";
    private String[] b = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
    private afi c;

    public afm(afi afiVar) {
        this.c = afiVar;
    }

    private final boolean b(Uri uri) {
        uri.getClass();
        try {
            return uri.getHost().equals(this.a);
        } catch (NullPointerException unused) {
            return false;
        }
    }

    public final boolean a(Uri uri) {
        uri.getClass();
        try {
            String host = uri.getHost();
            for (String str : this.b) {
                if (host.endsWith(str)) {
                    return true;
                }
            }
        } catch (NullPointerException unused) {
        }
        return false;
    }

    public final afi a() {
        return this.c;
    }

    public final Uri a(Uri uri, Context context) throws afn {
        return a(uri, context, null, false);
    }

    private final Uri a(Uri uri, Context context, String str, boolean z) throws afn {
        try {
            boolean b = b(uri);
            if (b) {
                if (uri.toString().contains("dc_ms=")) {
                    throw new afn("Parameter already exists: dc_ms");
                }
            } else if (uri.getQueryParameter("ms") != null) {
                throw new afn("Query parameter already exists: ms");
            }
            String a = this.c.a(context);
            if (b) {
                String uri2 = uri.toString();
                int indexOf = uri2.indexOf(";adurl");
                if (indexOf != -1) {
                    int i = indexOf + 1;
                    return Uri.parse(uri2.substring(0, i) + "dc_ms=" + a + ";" + uri2.substring(i));
                }
                String encodedPath = uri.getEncodedPath();
                int indexOf2 = uri2.indexOf(encodedPath);
                return Uri.parse(uri2.substring(0, encodedPath.length() + indexOf2) + ";dc_ms=" + a + ";" + uri2.substring(indexOf2 + encodedPath.length()));
            }
            String uri3 = uri.toString();
            int indexOf3 = uri3.indexOf("&adurl");
            if (indexOf3 == -1) {
                indexOf3 = uri3.indexOf("?adurl");
            }
            if (indexOf3 != -1) {
                int i2 = indexOf3 + 1;
                return Uri.parse(uri3.substring(0, i2) + "ms=" + a + "&" + uri3.substring(i2));
            }
            return uri.buildUpon().appendQueryParameter("ms", a).build();
        } catch (UnsupportedOperationException unused) {
            throw new afn("Provided Uri is not in a valid state");
        }
    }
}

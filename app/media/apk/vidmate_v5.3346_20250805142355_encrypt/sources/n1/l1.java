package n1;

import android.net.Uri;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class l1 {

    /* renamed from: a  reason: collision with root package name */
    public static final d.b<String, Uri> f2927a = new d.b<>();

    public static synchronized Uri a() {
        Uri uri;
        String str;
        synchronized (l1.class) {
            d.b<String, Uri> bVar = f2927a;
            uri = bVar.get("com.google.android.gms.measurement");
            if (uri == null) {
                String valueOf = String.valueOf(Uri.encode("com.google.android.gms.measurement"));
                if (valueOf.length() != 0) {
                    str = "content://com.google.android.gms.phenotype/".concat(valueOf);
                } else {
                    str = new String("content://com.google.android.gms.phenotype/");
                }
                uri = Uri.parse(str);
                bVar.put("com.google.android.gms.measurement", uri);
            }
        }
        return uri;
    }
}

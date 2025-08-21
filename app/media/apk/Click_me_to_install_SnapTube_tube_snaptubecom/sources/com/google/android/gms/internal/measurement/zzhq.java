package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import o.mt;
/* loaded from: classes2.dex */
public final class zzhq {
    @GuardedBy("PhenotypeConstants.class")
    private static final mt zza = new mt();

    public static synchronized Uri zza(String str) {
        synchronized (zzhq.class) {
            mt mtVar = zza;
            Uri uri = (Uri) mtVar.get("com.google.android.gms.measurement");
            if (uri == null) {
                Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
                mtVar.put("com.google.android.gms.measurement", parse);
                return parse;
            }
            return uri;
        }
    }
}

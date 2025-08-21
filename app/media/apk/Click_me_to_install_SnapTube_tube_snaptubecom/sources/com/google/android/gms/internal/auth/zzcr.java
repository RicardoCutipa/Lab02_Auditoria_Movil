package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import o.mt;
/* loaded from: classes2.dex */
public final class zzcr {
    @GuardedBy("PhenotypeConstants.class")
    private static final mt zza = new mt();

    public static synchronized Uri zza(String str) {
        synchronized (zzcr.class) {
            mt mtVar = zza;
            Uri uri = (Uri) mtVar.get("com.google.android.gms.auth_account");
            if (uri == null) {
                Uri parse = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
                mtVar.put("com.google.android.gms.auth_account", parse);
                return parse;
            }
            return uri;
        }
    }
}

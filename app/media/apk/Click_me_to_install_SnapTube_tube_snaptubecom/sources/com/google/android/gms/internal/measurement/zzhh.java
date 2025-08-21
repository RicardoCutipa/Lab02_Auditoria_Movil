package com.google.android.gms.internal.measurement;

import android.net.Uri;
import javax.annotation.Nullable;
import o.xa7;
/* loaded from: classes2.dex */
public final class zzhh {
    private final xa7 zza;

    public zzhh(xa7 xa7Var) {
        this.zza = xa7Var;
    }

    @Nullable
    public final String zza(@Nullable Uri uri, @Nullable String str, @Nullable String str2, String str3) {
        xa7 xa7Var;
        if (uri != null) {
            xa7Var = (xa7) this.zza.get(uri.toString());
        } else {
            xa7Var = null;
        }
        if (xa7Var == null) {
            return null;
        }
        return (String) xa7Var.get("".concat(str3));
    }
}

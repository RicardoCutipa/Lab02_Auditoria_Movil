package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
/* loaded from: classes2.dex */
final class zzmd {
    public static final int zza(int i, Object obj, Object obj2) {
        zzmc zzmcVar = (zzmc) obj;
        zzmb zzmbVar = (zzmb) obj2;
        if (!zzmcVar.isEmpty()) {
            Iterator it2 = zzmcVar.entrySet().iterator();
            if (!it2.hasNext()) {
                return 0;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
        return 0;
    }

    public static final Object zzb(Object obj, Object obj2) {
        zzmc zzmcVar = (zzmc) obj;
        zzmc zzmcVar2 = (zzmc) obj2;
        if (!zzmcVar2.isEmpty()) {
            if (!zzmcVar.zze()) {
                zzmcVar = zzmcVar.zzb();
            }
            zzmcVar.zzd(zzmcVar2);
        }
        return zzmcVar;
    }
}

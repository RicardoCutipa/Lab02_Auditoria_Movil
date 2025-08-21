package com.google.android.gms.internal.measurement;

import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class zzma implements zzmu {
    private static final zzmg zza = new zzly();
    private final zzmg zzb;

    public zzma() {
        zzmg zzmgVar;
        zzkw zza2 = zzkw.zza();
        try {
            zzmgVar = (zzmg) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(QuickDownloadConfigProvider.METHOD_GET_INSTANCE, null).invoke(null, null);
        } catch (Exception unused) {
            zzmgVar = zza;
        }
        zzlz zzlzVar = new zzlz(zza2, zzmgVar);
        byte[] bArr = zzlj.zzd;
        this.zzb = zzlzVar;
    }

    private static boolean zzb(zzmf zzmfVar) {
        if (zzmfVar.zzc() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzmu
    public final zzmt zza(Class cls) {
        zzmv.zzC(cls);
        zzmf zzb = this.zzb.zzb(cls);
        if (zzb.zzb()) {
            if (zzlb.class.isAssignableFrom(cls)) {
                return zzmm.zzc(zzmv.zzz(), zzkq.zzb(), zzb.zza());
            }
            return zzmm.zzc(zzmv.zzy(), zzkq.zza(), zzb.zza());
        } else if (zzlb.class.isAssignableFrom(cls)) {
            if (zzb(zzb)) {
                return zzml.zzl(cls, zzb, zzmo.zzb(), zzlw.zzd(), zzmv.zzz(), zzkq.zzb(), zzme.zzb());
            }
            return zzml.zzl(cls, zzb, zzmo.zzb(), zzlw.zzd(), zzmv.zzz(), null, zzme.zzb());
        } else if (zzb(zzb)) {
            return zzml.zzl(cls, zzb, zzmo.zza(), zzlw.zzc(), zzmv.zzy(), zzkq.zza(), zzme.zza());
        } else {
            return zzml.zzl(cls, zzb, zzmo.zza(), zzlw.zzc(), zzmv.zzy(), null, zzme.zza());
        }
    }
}

package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class zzml<T> implements zzmt<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zznu.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzmi zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzlw zzm;
    private final zznk zzn;
    private final zzko zzo;
    private final zzmn zzp;
    private final zzmd zzq;

    private zzml(int[] iArr, Object[] objArr, int i, int i2, zzmi zzmiVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzmn zzmnVar, zzlw zzlwVar, zznk zznkVar, zzko zzkoVar, zzmd zzmdVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = z;
        boolean z3 = false;
        if (zzkoVar != null && zzkoVar.zzc(zzmiVar)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzp = zzmnVar;
        this.zzm = zzlwVar;
        this.zzn = zznkVar;
        this.zzo = zzkoVar;
        this.zzg = zzmiVar;
        this.zzq = zzmdVar;
    }

    private final zzlf zzA(int i) {
        int i2 = i / 3;
        return (zzlf) this.zzd[i2 + i2 + 1];
    }

    private final zzmt zzB(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzmt zzmtVar = (zzmt) this.zzd[i3];
        if (zzmtVar != null) {
            return zzmtVar;
        }
        zzmt zzb2 = zzmq.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzb2;
        return zzb2;
    }

    private final Object zzC(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzD(Object obj, int i) {
        zzmt zzB = zzB(i);
        int zzy = zzy(i) & 1048575;
        if (!zzP(obj, i)) {
            return zzB.zze();
        }
        Object object = zzb.getObject(obj, zzy);
        if (zzS(object)) {
            return object;
        }
        Object zze = zzB.zze();
        if (object != null) {
            zzB.zzg(zze, object);
        }
        return zze;
    }

    private final Object zzE(Object obj, int i, int i2) {
        zzmt zzB = zzB(i2);
        if (!zzT(obj, i, i2)) {
            return zzB.zze();
        }
        Object object = zzb.getObject(obj, zzy(i2) & 1048575);
        if (zzS(object)) {
            return object;
        }
        Object zze = zzB.zze();
        if (object != null) {
            zzB.zzg(zze, object);
        }
        return zze;
    }

    private static Field zzF(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzG(Object obj) {
        if (zzS(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    private final void zzH(Object obj, Object obj2, int i) {
        if (!zzP(obj2, i)) {
            return;
        }
        Unsafe unsafe = zzb;
        long zzy = zzy(i) & 1048575;
        Object object = unsafe.getObject(obj2, zzy);
        if (object != null) {
            zzmt zzB = zzB(i);
            if (!zzP(obj, i)) {
                if (!zzS(object)) {
                    unsafe.putObject(obj, zzy, object);
                } else {
                    Object zze = zzB.zze();
                    zzB.zzg(zze, object);
                    unsafe.putObject(obj, zzy, zze);
                }
                zzJ(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzy);
            if (!zzS(object2)) {
                Object zze2 = zzB.zze();
                zzB.zzg(zze2, object2);
                unsafe.putObject(obj, zzy, zze2);
                object2 = zze2;
            }
            zzB.zzg(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
    }

    private final void zzI(Object obj, Object obj2, int i) {
        int i2 = this.zzc[i];
        if (!zzT(obj2, i2, i)) {
            return;
        }
        Unsafe unsafe = zzb;
        long zzy = zzy(i) & 1048575;
        Object object = unsafe.getObject(obj2, zzy);
        if (object != null) {
            zzmt zzB = zzB(i);
            if (!zzT(obj, i2, i)) {
                if (!zzS(object)) {
                    unsafe.putObject(obj, zzy, object);
                } else {
                    Object zze = zzB.zze();
                    zzB.zzg(zze, object);
                    unsafe.putObject(obj, zzy, zze);
                }
                zzK(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, zzy);
            if (!zzS(object2)) {
                Object zze2 = zzB.zze();
                zzB.zzg(zze2, object2);
                unsafe.putObject(obj, zzy, zze2);
                object2 = zze2;
            }
            zzB.zzg(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
    }

    private final void zzJ(Object obj, int i) {
        int zzv = zzv(i);
        long j = 1048575 & zzv;
        if (j == 1048575) {
            return;
        }
        zznu.zzq(obj, j, (1 << (zzv >>> 20)) | zznu.zzc(obj, j));
    }

    private final void zzK(Object obj, int i, int i2) {
        zznu.zzq(obj, zzv(i2) & 1048575, i);
    }

    private final void zzL(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzy(i) & 1048575, obj2);
        zzJ(obj, i);
    }

    private final void zzM(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzy(i2) & 1048575, obj2);
        zzK(obj, i, i2);
    }

    private final void zzN(zzoc zzocVar, int i, Object obj, int i2) throws IOException {
        if (obj == null) {
            return;
        }
        zzmb zzmbVar = (zzmb) zzC(i2);
        throw null;
    }

    private final boolean zzO(Object obj, Object obj2, int i) {
        if (zzP(obj, i) == zzP(obj2, i)) {
            return true;
        }
        return false;
    }

    private final boolean zzP(Object obj, int i) {
        int zzv = zzv(i);
        long j = zzv & 1048575;
        if (j == 1048575) {
            int zzy = zzy(i);
            long j2 = zzy & 1048575;
            switch (zzx(zzy)) {
                case 0:
                    if (Double.doubleToRawLongBits(zznu.zza(obj, j2)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(zznu.zzb(obj, j2)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (zznu.zzd(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (zznu.zzd(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (zznu.zzc(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (zznu.zzd(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (zznu.zzc(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return zznu.zzw(obj, j2);
                case 8:
                    Object zzf = zznu.zzf(obj, j2);
                    if (zzf instanceof String) {
                        if (((String) zzf).isEmpty()) {
                            return false;
                        }
                        return true;
                    } else if (zzf instanceof zzka) {
                        if (zzka.zzb.equals(zzf)) {
                            return false;
                        }
                        return true;
                    } else {
                        throw new IllegalArgumentException();
                    }
                case 9:
                    if (zznu.zzf(obj, j2) == null) {
                        return false;
                    }
                    return true;
                case 10:
                    if (zzka.zzb.equals(zznu.zzf(obj, j2))) {
                        return false;
                    }
                    return true;
                case 11:
                    if (zznu.zzc(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 12:
                    if (zznu.zzc(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (zznu.zzc(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (zznu.zzd(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (zznu.zzc(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (zznu.zzd(obj, j2) == 0) {
                        return false;
                    }
                    return true;
                case 17:
                    if (zznu.zzf(obj, j2) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        }
        if ((zznu.zzc(obj, j) & (1 << (zzv >>> 20))) == 0) {
            return false;
        }
        return true;
    }

    private final boolean zzQ(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzP(obj, i);
        }
        if ((i3 & i4) != 0) {
            return true;
        }
        return false;
    }

    private static boolean zzR(Object obj, int i, zzmt zzmtVar) {
        return zzmtVar.zzk(zznu.zzf(obj, i & 1048575));
    }

    private static boolean zzS(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzlb) {
            return ((zzlb) obj).zzbR();
        }
        return true;
    }

    private final boolean zzT(Object obj, int i, int i2) {
        if (zznu.zzc(obj, zzv(i2) & 1048575) == i) {
            return true;
        }
        return false;
    }

    private static boolean zzU(Object obj, long j) {
        return ((Boolean) zznu.zzf(obj, j)).booleanValue();
    }

    private static final void zzV(int i, Object obj, zzoc zzocVar) throws IOException {
        if (obj instanceof String) {
            zzocVar.zzF(i, (String) obj);
        } else {
            zzocVar.zzd(i, (zzka) obj);
        }
    }

    public static zznl zzd(Object obj) {
        zzlb zzlbVar = (zzlb) obj;
        zznl zznlVar = zzlbVar.zzc;
        if (zznlVar == zznl.zzc()) {
            zznl zzf = zznl.zzf();
            zzlbVar.zzc = zzf;
            return zzf;
        }
        return zznlVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x038b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.measurement.zzml zzl(java.lang.Class r32, com.google.android.gms.internal.measurement.zzmf r33, com.google.android.gms.internal.measurement.zzmn r34, com.google.android.gms.internal.measurement.zzlw r35, com.google.android.gms.internal.measurement.zznk r36, com.google.android.gms.internal.measurement.zzko r37, com.google.android.gms.internal.measurement.zzmd r38) {
        /*
            Method dump skipped, instructions count: 1013
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzml.zzl(java.lang.Class, com.google.android.gms.internal.measurement.zzmf, com.google.android.gms.internal.measurement.zzmn, com.google.android.gms.internal.measurement.zzlw, com.google.android.gms.internal.measurement.zznk, com.google.android.gms.internal.measurement.zzko, com.google.android.gms.internal.measurement.zzmd):com.google.android.gms.internal.measurement.zzml");
    }

    private static double zzm(Object obj, long j) {
        return ((Double) zznu.zzf(obj, j)).doubleValue();
    }

    private static float zzn(Object obj, long j) {
        return ((Float) zznu.zzf(obj, j)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zzo(Object obj) {
        int i;
        int zzx;
        int zzx2;
        int zzy;
        int zzx3;
        int zzx4;
        int zzx5;
        int zzx6;
        int zzt;
        int zzh;
        int zzx7;
        int zzx8;
        int i2;
        int zzx9;
        int zzx10;
        int zzx11;
        int zzx12;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        int i7 = 0;
        while (i4 < this.zzc.length) {
            int zzy2 = zzy(i4);
            int[] iArr = this.zzc;
            int i8 = iArr[i4];
            int zzx13 = zzx(zzy2);
            if (zzx13 <= 17) {
                int i9 = iArr[i4 + 2];
                int i10 = i9 & i3;
                int i11 = i9 >>> 20;
                if (i10 != i6) {
                    i7 = unsafe.getInt(obj, i10);
                    i6 = i10;
                }
                i = 1 << i11;
            } else {
                i = 0;
            }
            long j = zzy2 & i3;
            switch (zzx13) {
                case 0:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzx = zzki.zzx(i8 << 3);
                        zzx4 = zzx + 8;
                        i5 += zzx4;
                        break;
                    }
                case 1:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzx2 = zzki.zzx(i8 << 3);
                        zzx4 = zzx2 + 4;
                        i5 += zzx4;
                        break;
                    }
                case 2:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzy = zzki.zzy(unsafe.getLong(obj, j));
                        zzx3 = zzki.zzx(i8 << 3);
                        i5 += zzx3 + zzy;
                        break;
                    }
                case 3:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzy = zzki.zzy(unsafe.getLong(obj, j));
                        zzx3 = zzki.zzx(i8 << 3);
                        i5 += zzx3 + zzy;
                        break;
                    }
                case 4:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzy = zzki.zzu(unsafe.getInt(obj, j));
                        zzx3 = zzki.zzx(i8 << 3);
                        i5 += zzx3 + zzy;
                        break;
                    }
                case 5:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzx = zzki.zzx(i8 << 3);
                        zzx4 = zzx + 8;
                        i5 += zzx4;
                        break;
                    }
                case 6:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzx2 = zzki.zzx(i8 << 3);
                        zzx4 = zzx2 + 4;
                        i5 += zzx4;
                        break;
                    }
                case 7:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzx4 = zzki.zzx(i8 << 3) + 1;
                        i5 += zzx4;
                        break;
                    }
                case 8:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzka) {
                            int i12 = zzki.zzb;
                            int zzd = ((zzka) object).zzd();
                            zzx5 = zzki.zzx(zzd) + zzd;
                            zzx6 = zzki.zzx(i8 << 3);
                            zzx4 = zzx6 + zzx5;
                            i5 += zzx4;
                            break;
                        } else {
                            zzy = zzki.zzw((String) object);
                            zzx3 = zzki.zzx(i8 << 3);
                            i5 += zzx3 + zzy;
                            break;
                        }
                    }
                case 9:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzx4 = zzmv.zzn(i8, unsafe.getObject(obj, j), zzB(i4));
                        i5 += zzx4;
                        break;
                    }
                case 10:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        int i13 = zzki.zzb;
                        int zzd2 = ((zzka) unsafe.getObject(obj, j)).zzd();
                        zzx5 = zzki.zzx(zzd2) + zzd2;
                        zzx6 = zzki.zzx(i8 << 3);
                        zzx4 = zzx6 + zzx5;
                        i5 += zzx4;
                        break;
                    }
                case 11:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzy = zzki.zzx(unsafe.getInt(obj, j));
                        zzx3 = zzki.zzx(i8 << 3);
                        i5 += zzx3 + zzy;
                        break;
                    }
                case 12:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzy = zzki.zzu(unsafe.getInt(obj, j));
                        zzx3 = zzki.zzx(i8 << 3);
                        i5 += zzx3 + zzy;
                        break;
                    }
                case 13:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzx2 = zzki.zzx(i8 << 3);
                        zzx4 = zzx2 + 4;
                        i5 += zzx4;
                        break;
                    }
                case 14:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzx = zzki.zzx(i8 << 3);
                        zzx4 = zzx + 8;
                        i5 += zzx4;
                        break;
                    }
                case 15:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        int i14 = unsafe.getInt(obj, j);
                        zzx3 = zzki.zzx(i8 << 3);
                        zzy = zzki.zzx((i14 >> 31) ^ (i14 + i14));
                        i5 += zzx3 + zzy;
                        break;
                    }
                case 16:
                    if ((i & i7) == 0) {
                        break;
                    } else {
                        long j2 = unsafe.getLong(obj, j);
                        i5 += zzki.zzx(i8 << 3) + zzki.zzy((j2 >> 63) ^ (j2 + j2));
                        break;
                    }
                case 17:
                    if ((i7 & i) == 0) {
                        break;
                    } else {
                        zzx4 = zzki.zzt(i8, (zzmi) unsafe.getObject(obj, j), zzB(i4));
                        i5 += zzx4;
                        break;
                    }
                case 18:
                    zzx4 = zzmv.zzg(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzx4;
                    break;
                case 19:
                    zzx4 = zzmv.zze(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzx4;
                    break;
                case 20:
                    zzx4 = zzmv.zzl(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzx4;
                    break;
                case 21:
                    zzx4 = zzmv.zzw(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzx4;
                    break;
                case 22:
                    zzx4 = zzmv.zzj(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzx4;
                    break;
                case 23:
                    zzx4 = zzmv.zzg(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzx4;
                    break;
                case 24:
                    zzx4 = zzmv.zze(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzx4;
                    break;
                case 25:
                    zzx4 = zzmv.zza(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzx4;
                    break;
                case 26:
                    zzt = zzmv.zzt(i8, (List) unsafe.getObject(obj, j));
                    i5 += zzt;
                    break;
                case 27:
                    zzt = zzmv.zzo(i8, (List) unsafe.getObject(obj, j), zzB(i4));
                    i5 += zzt;
                    break;
                case 28:
                    zzt = zzmv.zzb(i8, (List) unsafe.getObject(obj, j));
                    i5 += zzt;
                    break;
                case 29:
                    zzt = zzmv.zzu(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzt;
                    break;
                case 30:
                    zzt = zzmv.zzc(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzt;
                    break;
                case 31:
                    zzt = zzmv.zze(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzt;
                    break;
                case 32:
                    zzt = zzmv.zzg(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzt;
                    break;
                case 33:
                    zzt = zzmv.zzp(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzt;
                    break;
                case 34:
                    zzt = zzmv.zzr(i8, (List) unsafe.getObject(obj, j), false);
                    i5 += zzt;
                    break;
                case 35:
                    zzh = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 36:
                    zzh = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 37:
                    zzh = zzmv.zzm((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 38:
                    zzh = zzmv.zzx((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 39:
                    zzh = zzmv.zzk((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 40:
                    zzh = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 41:
                    zzh = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 42:
                    int i15 = zzmv.zza;
                    zzh = ((List) unsafe.getObject(obj, j)).size();
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 43:
                    zzh = zzmv.zzv((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 44:
                    zzh = zzmv.zzd((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 45:
                    zzh = zzmv.zzf((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 46:
                    zzh = zzmv.zzh((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 47:
                    zzh = zzmv.zzq((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 48:
                    zzh = zzmv.zzs((List) unsafe.getObject(obj, j));
                    if (zzh > 0) {
                        zzx7 = zzki.zzx(zzh);
                        zzx8 = zzki.zzx(i8 << 3);
                        i2 = zzx8 + zzx7;
                        i5 += i2 + zzh;
                    }
                    break;
                case 49:
                    zzt = zzmv.zzi(i8, (List) unsafe.getObject(obj, j), zzB(i4));
                    i5 += zzt;
                    break;
                case 50:
                    zzmd.zza(i8, unsafe.getObject(obj, j), zzC(i4));
                    break;
                case 51:
                    if (zzT(obj, i8, i4)) {
                        zzx9 = zzki.zzx(i8 << 3);
                        zzt = zzx9 + 8;
                        i5 += zzt;
                    }
                    break;
                case 52:
                    if (zzT(obj, i8, i4)) {
                        zzx10 = zzki.zzx(i8 << 3);
                        zzt = zzx10 + 4;
                        i5 += zzt;
                    }
                    break;
                case 53:
                    if (zzT(obj, i8, i4)) {
                        zzh = zzki.zzy(zzz(obj, j));
                        i2 = zzki.zzx(i8 << 3);
                        i5 += i2 + zzh;
                    }
                    break;
                case 54:
                    if (zzT(obj, i8, i4)) {
                        zzh = zzki.zzy(zzz(obj, j));
                        i2 = zzki.zzx(i8 << 3);
                        i5 += i2 + zzh;
                    }
                    break;
                case 55:
                    if (zzT(obj, i8, i4)) {
                        zzh = zzki.zzu(zzp(obj, j));
                        i2 = zzki.zzx(i8 << 3);
                        i5 += i2 + zzh;
                    }
                    break;
                case 56:
                    if (zzT(obj, i8, i4)) {
                        zzx9 = zzki.zzx(i8 << 3);
                        zzt = zzx9 + 8;
                        i5 += zzt;
                    }
                    break;
                case 57:
                    if (zzT(obj, i8, i4)) {
                        zzx10 = zzki.zzx(i8 << 3);
                        zzt = zzx10 + 4;
                        i5 += zzt;
                    }
                    break;
                case 58:
                    if (zzT(obj, i8, i4)) {
                        zzt = zzki.zzx(i8 << 3) + 1;
                        i5 += zzt;
                    }
                    break;
                case 59:
                    if (zzT(obj, i8, i4)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzka) {
                            int i16 = zzki.zzb;
                            int zzd3 = ((zzka) object2).zzd();
                            zzx11 = zzki.zzx(zzd3) + zzd3;
                            zzx12 = zzki.zzx(i8 << 3);
                            zzt = zzx12 + zzx11;
                            i5 += zzt;
                        } else {
                            zzh = zzki.zzw((String) object2);
                            i2 = zzki.zzx(i8 << 3);
                            i5 += i2 + zzh;
                        }
                    }
                    break;
                case 60:
                    if (zzT(obj, i8, i4)) {
                        zzt = zzmv.zzn(i8, unsafe.getObject(obj, j), zzB(i4));
                        i5 += zzt;
                    }
                    break;
                case 61:
                    if (zzT(obj, i8, i4)) {
                        int i17 = zzki.zzb;
                        int zzd4 = ((zzka) unsafe.getObject(obj, j)).zzd();
                        zzx11 = zzki.zzx(zzd4) + zzd4;
                        zzx12 = zzki.zzx(i8 << 3);
                        zzt = zzx12 + zzx11;
                        i5 += zzt;
                    }
                    break;
                case 62:
                    if (zzT(obj, i8, i4)) {
                        zzh = zzki.zzx(zzp(obj, j));
                        i2 = zzki.zzx(i8 << 3);
                        i5 += i2 + zzh;
                    }
                    break;
                case 63:
                    if (zzT(obj, i8, i4)) {
                        zzh = zzki.zzu(zzp(obj, j));
                        i2 = zzki.zzx(i8 << 3);
                        i5 += i2 + zzh;
                    }
                    break;
                case 64:
                    if (zzT(obj, i8, i4)) {
                        zzx10 = zzki.zzx(i8 << 3);
                        zzt = zzx10 + 4;
                        i5 += zzt;
                    }
                    break;
                case 65:
                    if (zzT(obj, i8, i4)) {
                        zzx9 = zzki.zzx(i8 << 3);
                        zzt = zzx9 + 8;
                        i5 += zzt;
                    }
                    break;
                case 66:
                    if (zzT(obj, i8, i4)) {
                        int zzp = zzp(obj, j);
                        i2 = zzki.zzx(i8 << 3);
                        zzh = zzki.zzx((zzp >> 31) ^ (zzp + zzp));
                        i5 += i2 + zzh;
                    }
                    break;
                case 67:
                    if (zzT(obj, i8, i4)) {
                        long zzz = zzz(obj, j);
                        i5 += zzki.zzx(i8 << 3) + zzki.zzy((zzz >> 63) ^ (zzz + zzz));
                    }
                    break;
                case 68:
                    if (zzT(obj, i8, i4)) {
                        zzt = zzki.zzt(i8, (zzmi) unsafe.getObject(obj, j), zzB(i4));
                        i5 += zzt;
                    }
                    break;
            }
            i4 += 3;
            i3 = 1048575;
        }
        zznk zznkVar = this.zzn;
        int zza2 = i5 + zznkVar.zza(zznkVar.zzd(obj));
        if (!this.zzh) {
            return zza2;
        }
        this.zzo.zza(obj);
        throw null;
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zznu.zzf(obj, j)).intValue();
    }

    private final int zzq(Object obj, byte[] bArr, int i, int i2, int i3, long j, zzjn zzjnVar) throws IOException {
        Unsafe unsafe = zzb;
        Object zzC = zzC(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((zzmc) object).zze()) {
            zzmc zzb2 = zzmc.zza().zzb();
            zzmd.zzb(zzb2, object);
            unsafe.putObject(obj, j, zzb2);
        }
        zzmb zzmbVar = (zzmb) zzC;
        throw null;
    }

    private final int zzr(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzjn zzjnVar) throws IOException {
        boolean z;
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(zzjo.zzp(bArr, i))));
                    int i9 = i + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i9;
                }
                break;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(zzjo.zzb(bArr, i))));
                    int i10 = i + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i10;
                }
                break;
            case 53:
            case 54:
                if (i5 == 0) {
                    int zzm = zzjo.zzm(bArr, i, zzjnVar);
                    unsafe.putObject(obj, j, Long.valueOf(zzjnVar.zzb));
                    unsafe.putInt(obj, j2, i4);
                    return zzm;
                }
                break;
            case 55:
            case 62:
                if (i5 == 0) {
                    int zzj = zzjo.zzj(bArr, i, zzjnVar);
                    unsafe.putObject(obj, j, Integer.valueOf(zzjnVar.zza));
                    unsafe.putInt(obj, j2, i4);
                    return zzj;
                }
                break;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(zzjo.zzp(bArr, i)));
                    int i11 = i + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                break;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(zzjo.zzb(bArr, i)));
                    int i12 = i + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i12;
                }
                break;
            case 58:
                if (i5 == 0) {
                    int zzm2 = zzjo.zzm(bArr, i, zzjnVar);
                    if (zzjnVar.zzb != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    unsafe.putObject(obj, j, Boolean.valueOf(z));
                    unsafe.putInt(obj, j2, i4);
                    return zzm2;
                }
                break;
            case 59:
                if (i5 == 2) {
                    int zzj2 = zzjo.zzj(bArr, i, zzjnVar);
                    int i13 = zzjnVar.zza;
                    if (i13 == 0) {
                        unsafe.putObject(obj, j, "");
                    } else if ((i6 & 536870912) != 0 && !zznz.zze(bArr, zzj2, zzj2 + i13)) {
                        throw zzll.zzc();
                    } else {
                        unsafe.putObject(obj, j, new String(bArr, zzj2, i13, zzlj.zzb));
                        zzj2 += i13;
                    }
                    unsafe.putInt(obj, j2, i4);
                    return zzj2;
                }
                break;
            case 60:
                if (i5 == 2) {
                    Object zzE = zzE(obj, i4, i8);
                    int zzo = zzjo.zzo(zzE, zzB(i8), bArr, i, i2, zzjnVar);
                    zzM(obj, i4, i8, zzE);
                    return zzo;
                }
                break;
            case 61:
                if (i5 == 2) {
                    int zza2 = zzjo.zza(bArr, i, zzjnVar);
                    unsafe.putObject(obj, j, zzjnVar.zzc);
                    unsafe.putInt(obj, j2, i4);
                    return zza2;
                }
                break;
            case 63:
                if (i5 == 0) {
                    int zzj3 = zzjo.zzj(bArr, i, zzjnVar);
                    int i14 = zzjnVar.zza;
                    zzlf zzA = zzA(i8);
                    if (zzA != null && !zzA.zza(i14)) {
                        zzd(obj).zzj(i3, Long.valueOf(i14));
                    } else {
                        unsafe.putObject(obj, j, Integer.valueOf(i14));
                        unsafe.putInt(obj, j2, i4);
                    }
                    return zzj3;
                }
                break;
            case 66:
                if (i5 == 0) {
                    int zzj4 = zzjo.zzj(bArr, i, zzjnVar);
                    unsafe.putObject(obj, j, Integer.valueOf(zzke.zzb(zzjnVar.zza)));
                    unsafe.putInt(obj, j2, i4);
                    return zzj4;
                }
                break;
            case 67:
                if (i5 == 0) {
                    int zzm3 = zzjo.zzm(bArr, i, zzjnVar);
                    unsafe.putObject(obj, j, Long.valueOf(zzke.zzc(zzjnVar.zzb)));
                    unsafe.putInt(obj, j2, i4);
                    return zzm3;
                }
                break;
            case 68:
                if (i5 == 3) {
                    Object zzE2 = zzE(obj, i4, i8);
                    int zzn = zzjo.zzn(zzE2, zzB(i8), bArr, i, i2, (i3 & (-8)) | 4, zzjnVar);
                    zzM(obj, i4, i8, zzE2);
                    return zzn;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:119:0x0230 -> B:120:0x0231). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x0281 -> B:141:0x0282). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x01b5 -> B:88:0x01b6). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int zzs(java.lang.Object r18, byte[] r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, long r29, com.google.android.gms.internal.measurement.zzjn r31) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzml.zzs(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.measurement.zzjn):int");
    }

    private final int zzt(int i) {
        if (i >= this.zze && i <= this.zzf) {
            return zzw(i, 0);
        }
        return -1;
    }

    private final int zzu(int i, int i2) {
        if (i >= this.zze && i <= this.zzf) {
            return zzw(i, i2);
        }
        return -1;
    }

    private final int zzv(int i) {
        return this.zzc[i + 2];
    }

    private final int zzw(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int zzx(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzy(int i) {
        return this.zzc[i + 1];
    }

    private static long zzz(Object obj, long j) {
        return ((Long) zznu.zzf(obj, j)).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final int zza(Object obj) {
        int zzx;
        int zzx2;
        int zzy;
        int zzx3;
        int zzx4;
        int zzx5;
        int zzx6;
        int zzn;
        int zzx7;
        int zzy2;
        int zzx8;
        int zzx9;
        if (this.zzi) {
            Unsafe unsafe = zzb;
            int i = 0;
            for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
                int zzy3 = zzy(i2);
                int zzx10 = zzx(zzy3);
                int i3 = this.zzc[i2];
                int i4 = zzy3 & 1048575;
                if (zzx10 >= zzkt.zzJ.zza() && zzx10 <= zzkt.zzW.zza()) {
                    int i5 = this.zzc[i2 + 2];
                }
                long j = i4;
                switch (zzx10) {
                    case 0:
                        if (zzP(obj, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (zzP(obj, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (zzP(obj, i2)) {
                            zzy = zzki.zzy(zznu.zzd(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (zzP(obj, i2)) {
                            zzy = zzki.zzy(zznu.zzd(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (zzP(obj, i2)) {
                            zzy = zzki.zzu(zznu.zzc(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (zzP(obj, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (zzP(obj, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (zzP(obj, i2)) {
                            zzx4 = zzki.zzx(i3 << 3);
                            zzn = zzx4 + 1;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (zzP(obj, i2)) {
                            Object zzf = zznu.zzf(obj, j);
                            if (zzf instanceof zzka) {
                                int i6 = i3 << 3;
                                int i7 = zzki.zzb;
                                int zzd = ((zzka) zzf).zzd();
                                zzx5 = zzki.zzx(zzd) + zzd;
                                zzx6 = zzki.zzx(i6);
                                zzn = zzx6 + zzx5;
                                i += zzn;
                                break;
                            } else {
                                zzy = zzki.zzw((String) zzf);
                                zzx3 = zzki.zzx(i3 << 3);
                                i += zzx3 + zzy;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (zzP(obj, i2)) {
                            zzn = zzmv.zzn(i3, zznu.zzf(obj, j), zzB(i2));
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (zzP(obj, i2)) {
                            int i8 = i3 << 3;
                            int i9 = zzki.zzb;
                            int zzd2 = ((zzka) zznu.zzf(obj, j)).zzd();
                            zzx5 = zzki.zzx(zzd2) + zzd2;
                            zzx6 = zzki.zzx(i8);
                            zzn = zzx6 + zzx5;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (zzP(obj, i2)) {
                            zzy = zzki.zzx(zznu.zzc(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (zzP(obj, i2)) {
                            zzy = zzki.zzu(zznu.zzc(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (zzP(obj, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (zzP(obj, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (zzP(obj, i2)) {
                            int zzc = zznu.zzc(obj, j);
                            zzx3 = zzki.zzx(i3 << 3);
                            zzy = zzki.zzx((zzc >> 31) ^ (zzc + zzc));
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (zzP(obj, i2)) {
                            long zzd3 = zznu.zzd(obj, j);
                            zzx7 = zzki.zzx(i3 << 3);
                            zzy2 = zzki.zzy((zzd3 + zzd3) ^ (zzd3 >> 63));
                            zzn = zzx7 + zzy2;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (zzP(obj, i2)) {
                            zzn = zzki.zzt(i3, (zzmi) zznu.zzf(obj, j), zzB(i2));
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        zzn = zzmv.zzg(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 19:
                        zzn = zzmv.zze(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 20:
                        zzn = zzmv.zzl(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 21:
                        zzn = zzmv.zzw(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 22:
                        zzn = zzmv.zzj(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 23:
                        zzn = zzmv.zzg(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 24:
                        zzn = zzmv.zze(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 25:
                        zzn = zzmv.zza(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 26:
                        zzn = zzmv.zzt(i3, (List) zznu.zzf(obj, j));
                        i += zzn;
                        break;
                    case 27:
                        zzn = zzmv.zzo(i3, (List) zznu.zzf(obj, j), zzB(i2));
                        i += zzn;
                        break;
                    case 28:
                        zzn = zzmv.zzb(i3, (List) zznu.zzf(obj, j));
                        i += zzn;
                        break;
                    case 29:
                        zzn = zzmv.zzu(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 30:
                        zzn = zzmv.zzc(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 31:
                        zzn = zzmv.zze(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 32:
                        zzn = zzmv.zzg(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 33:
                        zzn = zzmv.zzp(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 34:
                        zzn = zzmv.zzr(i3, (List) zznu.zzf(obj, j), false);
                        i += zzn;
                        break;
                    case 35:
                        zzy = zzmv.zzh((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i10 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i10);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        zzy = zzmv.zzf((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i11 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i11);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        zzy = zzmv.zzm((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i12 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i12);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        zzy = zzmv.zzx((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i13 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i13);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        zzy = zzmv.zzk((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i14 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i14);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        zzy = zzmv.zzh((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i15 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i15);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        zzy = zzmv.zzf((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i16 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i16);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        int i17 = zzmv.zza;
                        zzy = ((List) unsafe.getObject(obj, j)).size();
                        if (zzy > 0) {
                            int i18 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i18);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        zzy = zzmv.zzv((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i19 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i19);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        zzy = zzmv.zzd((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i20 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i20);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        zzy = zzmv.zzf((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i21 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i21);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        zzy = zzmv.zzh((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i22 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i22);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        zzy = zzmv.zzq((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i23 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i23);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        zzy = zzmv.zzs((List) unsafe.getObject(obj, j));
                        if (zzy > 0) {
                            int i24 = i3 << 3;
                            zzx8 = zzki.zzx(zzy);
                            zzx9 = zzki.zzx(i24);
                            zzx3 = zzx9 + zzx8;
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        zzn = zzmv.zzi(i3, (List) zznu.zzf(obj, j), zzB(i2));
                        i += zzn;
                        break;
                    case 50:
                        zzmd.zza(i3, zznu.zzf(obj, j), zzC(i2));
                        break;
                    case 51:
                        if (zzT(obj, i3, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (zzT(obj, i3, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (zzT(obj, i3, i2)) {
                            zzy = zzki.zzy(zzz(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (zzT(obj, i3, i2)) {
                            zzy = zzki.zzy(zzz(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (zzT(obj, i3, i2)) {
                            zzy = zzki.zzu(zzp(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (zzT(obj, i3, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (zzT(obj, i3, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (zzT(obj, i3, i2)) {
                            zzx4 = zzki.zzx(i3 << 3);
                            zzn = zzx4 + 1;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (zzT(obj, i3, i2)) {
                            Object zzf2 = zznu.zzf(obj, j);
                            if (zzf2 instanceof zzka) {
                                int i25 = i3 << 3;
                                int i26 = zzki.zzb;
                                int zzd4 = ((zzka) zzf2).zzd();
                                zzx5 = zzki.zzx(zzd4) + zzd4;
                                zzx6 = zzki.zzx(i25);
                                zzn = zzx6 + zzx5;
                                i += zzn;
                                break;
                            } else {
                                zzy = zzki.zzw((String) zzf2);
                                zzx3 = zzki.zzx(i3 << 3);
                                i += zzx3 + zzy;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (zzT(obj, i3, i2)) {
                            zzn = zzmv.zzn(i3, zznu.zzf(obj, j), zzB(i2));
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (zzT(obj, i3, i2)) {
                            int i27 = i3 << 3;
                            int i28 = zzki.zzb;
                            int zzd5 = ((zzka) zznu.zzf(obj, j)).zzd();
                            zzx5 = zzki.zzx(zzd5) + zzd5;
                            zzx6 = zzki.zzx(i27);
                            zzn = zzx6 + zzx5;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (zzT(obj, i3, i2)) {
                            zzy = zzki.zzx(zzp(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (zzT(obj, i3, i2)) {
                            zzy = zzki.zzu(zzp(obj, j));
                            zzx3 = zzki.zzx(i3 << 3);
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (zzT(obj, i3, i2)) {
                            zzx2 = zzki.zzx(i3 << 3);
                            zzn = zzx2 + 4;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (zzT(obj, i3, i2)) {
                            zzx = zzki.zzx(i3 << 3);
                            zzn = zzx + 8;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (zzT(obj, i3, i2)) {
                            int zzp = zzp(obj, j);
                            zzx3 = zzki.zzx(i3 << 3);
                            zzy = zzki.zzx((zzp >> 31) ^ (zzp + zzp));
                            i += zzx3 + zzy;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (zzT(obj, i3, i2)) {
                            long zzz = zzz(obj, j);
                            zzx7 = zzki.zzx(i3 << 3);
                            zzy2 = zzki.zzy((zzz + zzz) ^ (zzz >> 63));
                            zzn = zzx7 + zzy2;
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (zzT(obj, i3, i2)) {
                            zzn = zzki.zzt(i3, (zzmi) zznu.zzf(obj, j), zzB(i2));
                            i += zzn;
                            break;
                        } else {
                            break;
                        }
                }
            }
            zznk zznkVar = this.zzn;
            return i + zznkVar.zza(zznkVar.zzd(obj));
        }
        return zzo(obj);
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final int zzb(Object obj) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int length = this.zzc.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int zzy = zzy(i4);
            int i5 = this.zzc[i4];
            long j = 1048575 & zzy;
            int i6 = 37;
            switch (zzx(zzy)) {
                case 0:
                    i = i3 * 53;
                    doubleToLongBits = Double.doubleToLongBits(zznu.zza(obj, j));
                    byte[] bArr = zzlj.zzd;
                    i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i3 * 53;
                    floatToIntBits = Float.floatToIntBits(zznu.zzb(obj, j));
                    i3 = i2 + floatToIntBits;
                    break;
                case 2:
                    i = i3 * 53;
                    doubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr2 = zzlj.zzd;
                    i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i3 * 53;
                    doubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr3 = zzlj.zzd;
                    i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i3 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i3 = i2 + floatToIntBits;
                    break;
                case 5:
                    i = i3 * 53;
                    doubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr4 = zzlj.zzd;
                    i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i3 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i3 = i2 + floatToIntBits;
                    break;
                case 7:
                    i2 = i3 * 53;
                    floatToIntBits = zzlj.zza(zznu.zzw(obj, j));
                    i3 = i2 + floatToIntBits;
                    break;
                case 8:
                    i2 = i3 * 53;
                    floatToIntBits = ((String) zznu.zzf(obj, j)).hashCode();
                    i3 = i2 + floatToIntBits;
                    break;
                case 9:
                    Object zzf = zznu.zzf(obj, j);
                    if (zzf != null) {
                        i6 = zzf.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 10:
                    i2 = i3 * 53;
                    floatToIntBits = zznu.zzf(obj, j).hashCode();
                    i3 = i2 + floatToIntBits;
                    break;
                case 11:
                    i2 = i3 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i3 = i2 + floatToIntBits;
                    break;
                case 12:
                    i2 = i3 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i3 = i2 + floatToIntBits;
                    break;
                case 13:
                    i2 = i3 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i3 = i2 + floatToIntBits;
                    break;
                case 14:
                    i = i3 * 53;
                    doubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr5 = zzlj.zzd;
                    i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i3 * 53;
                    floatToIntBits = zznu.zzc(obj, j);
                    i3 = i2 + floatToIntBits;
                    break;
                case 16:
                    i = i3 * 53;
                    doubleToLongBits = zznu.zzd(obj, j);
                    byte[] bArr6 = zzlj.zzd;
                    i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    Object zzf2 = zznu.zzf(obj, j);
                    if (zzf2 != null) {
                        i6 = zzf2.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i3 * 53;
                    floatToIntBits = zznu.zzf(obj, j).hashCode();
                    i3 = i2 + floatToIntBits;
                    break;
                case 50:
                    i2 = i3 * 53;
                    floatToIntBits = zznu.zzf(obj, j).hashCode();
                    i3 = i2 + floatToIntBits;
                    break;
                case 51:
                    if (zzT(obj, i5, i4)) {
                        i = i3 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzm(obj, j));
                        byte[] bArr7 = zzlj.zzd;
                        i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = Float.floatToIntBits(zzn(obj, j));
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzT(obj, i5, i4)) {
                        i = i3 * 53;
                        doubleToLongBits = zzz(obj, j);
                        byte[] bArr8 = zzlj.zzd;
                        i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzT(obj, i5, i4)) {
                        i = i3 * 53;
                        doubleToLongBits = zzz(obj, j);
                        byte[] bArr9 = zzlj.zzd;
                        i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = zzp(obj, j);
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzT(obj, i5, i4)) {
                        i = i3 * 53;
                        doubleToLongBits = zzz(obj, j);
                        byte[] bArr10 = zzlj.zzd;
                        i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = zzp(obj, j);
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = zzlj.zza(zzU(obj, j));
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = ((String) zznu.zzf(obj, j)).hashCode();
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = zznu.zzf(obj, j).hashCode();
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = zznu.zzf(obj, j).hashCode();
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = zzp(obj, j);
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = zzp(obj, j);
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = zzp(obj, j);
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzT(obj, i5, i4)) {
                        i = i3 * 53;
                        doubleToLongBits = zzz(obj, j);
                        byte[] bArr11 = zzlj.zzd;
                        i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = zzp(obj, j);
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzT(obj, i5, i4)) {
                        i = i3 * 53;
                        doubleToLongBits = zzz(obj, j);
                        byte[] bArr12 = zzlj.zzd;
                        i3 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzT(obj, i5, i4)) {
                        i2 = i3 * 53;
                        floatToIntBits = zznu.zzf(obj, j).hashCode();
                        i3 = i2 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i3 * 53) + this.zzn.zzd(obj).hashCode();
        if (!this.zzh) {
            return hashCode;
        }
        this.zzo.zza(obj);
        throw null;
    }

    public final int zzc(Object obj, byte[] bArr, int i, int i2, int i3, zzjn zzjnVar) throws IOException {
        Unsafe unsafe;
        int i4;
        Object obj2;
        zzml<T> zzmlVar;
        byte b;
        int zzt;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        Object obj3;
        zzjn zzjnVar2;
        int i11;
        int i12;
        int i13;
        byte[] bArr2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        byte[] bArr3;
        int i21;
        int i22;
        zzml<T> zzmlVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i23 = i2;
        int i24 = i3;
        zzjn zzjnVar3 = zzjnVar;
        zzG(obj);
        Unsafe unsafe2 = zzb;
        int i25 = -1;
        int i26 = i;
        int i27 = -1;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        int i31 = 1048575;
        while (true) {
            if (i26 < i23) {
                int i32 = i26 + 1;
                byte b2 = bArr4[i26];
                if (b2 < 0) {
                    int zzk = zzjo.zzk(b2, bArr4, i32, zzjnVar3);
                    b = zzjnVar3.zza;
                    i32 = zzk;
                } else {
                    b = b2;
                }
                int i33 = b >>> 3;
                if (i33 > i27) {
                    zzt = zzmlVar2.zzu(i33, i28 / 3);
                } else {
                    zzt = zzmlVar2.zzt(i33);
                }
                int i34 = zzt;
                if (i34 == i25) {
                    i5 = i33;
                    i6 = i32;
                    i7 = b;
                    i8 = i30;
                    unsafe = unsafe2;
                    i9 = i24;
                    i10 = 0;
                } else {
                    int i35 = b & 7;
                    int[] iArr = zzmlVar2.zzc;
                    int i36 = iArr[i34 + 1];
                    int zzx = zzx(i36);
                    int i37 = b;
                    long j = i36 & 1048575;
                    if (zzx <= 17) {
                        int i38 = iArr[i34 + 2];
                        int i39 = 1 << (i38 >>> 20);
                        int i40 = i38 & 1048575;
                        if (i40 != i31) {
                            if (i31 != 1048575) {
                                unsafe2.putInt(obj4, i31, i30);
                            }
                            i13 = i40;
                            i12 = unsafe2.getInt(obj4, i40);
                        } else {
                            i12 = i30;
                            i13 = i31;
                        }
                        switch (zzx) {
                            case 0:
                                bArr2 = bArr;
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i17 = i32;
                                i18 = i39;
                                i19 = i37;
                                if (i35 == 1) {
                                    zznu.zzo(obj4, j, Double.longBitsToDouble(zzjo.zzp(bArr2, i17)));
                                    i26 = i17 + 8;
                                    i30 = i12 | i18;
                                    i23 = i2;
                                    bArr4 = bArr2;
                                    i28 = i15;
                                    i27 = i14;
                                    i29 = i19;
                                    i25 = -1;
                                    i31 = i16;
                                    i24 = i3;
                                    break;
                                } else {
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            case 1:
                                bArr2 = bArr;
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i17 = i32;
                                i18 = i39;
                                i19 = i37;
                                if (i35 == 5) {
                                    zznu.zzp(obj4, j, Float.intBitsToFloat(zzjo.zzb(bArr2, i17)));
                                    i26 = i17 + 4;
                                    i30 = i12 | i18;
                                    i23 = i2;
                                    bArr4 = bArr2;
                                    i28 = i15;
                                    i27 = i14;
                                    i29 = i19;
                                    i25 = -1;
                                    i31 = i16;
                                    i24 = i3;
                                    break;
                                } else {
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            case 2:
                            case 3:
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i17 = i32;
                                i19 = i37;
                                if (i35 == 0) {
                                    int zzm = zzjo.zzm(bArr, i17, zzjnVar3);
                                    unsafe2.putLong(obj, j, zzjnVar3.zzb);
                                    i30 = i12 | i39;
                                    bArr4 = bArr;
                                    i28 = i15;
                                    i26 = zzm;
                                    i27 = i14;
                                    i29 = i19;
                                    i25 = -1;
                                    i31 = i16;
                                    i23 = i2;
                                    i24 = i3;
                                    break;
                                } else {
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i17 = i32;
                                i18 = i39;
                                i19 = i37;
                                if (i35 == 0) {
                                    i26 = zzjo.zzj(bArr2, i17, zzjnVar3);
                                    unsafe2.putInt(obj4, j, zzjnVar3.zza);
                                    i30 = i12 | i18;
                                    i23 = i2;
                                    bArr4 = bArr2;
                                    i28 = i15;
                                    i27 = i14;
                                    i29 = i19;
                                    i25 = -1;
                                    i31 = i16;
                                    i24 = i3;
                                    break;
                                } else {
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i20 = i37;
                                i18 = i39;
                                if (i35 == 1) {
                                    i19 = i20;
                                    i17 = i32;
                                    unsafe2.putLong(obj, j, zzjo.zzp(bArr2, i32));
                                    i26 = i17 + 8;
                                    i30 = i12 | i18;
                                    i23 = i2;
                                    bArr4 = bArr2;
                                    i28 = i15;
                                    i27 = i14;
                                    i29 = i19;
                                    i25 = -1;
                                    i31 = i16;
                                    i24 = i3;
                                    break;
                                } else {
                                    i19 = i20;
                                    i17 = i32;
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            case 6:
                            case 13:
                                bArr3 = bArr;
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i20 = i37;
                                if (i35 == 5) {
                                    unsafe2.putInt(obj4, j, zzjo.zzb(bArr3, i32));
                                    i26 = i32 + 4;
                                    i30 = i12 | i39;
                                    bArr4 = bArr3;
                                    i28 = i15;
                                    i29 = i20;
                                    i27 = i14;
                                    i25 = -1;
                                    i31 = i16;
                                    i23 = i2;
                                    i24 = i3;
                                    break;
                                } else {
                                    i19 = i20;
                                    i17 = i32;
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            case 7:
                                bArr3 = bArr;
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i20 = i37;
                                if (i35 == 0) {
                                    i26 = zzjo.zzm(bArr3, i32, zzjnVar3);
                                    zznu.zzm(obj4, j, zzjnVar3.zzb != 0);
                                    i30 = i12 | i39;
                                    bArr4 = bArr3;
                                    i28 = i15;
                                    i29 = i20;
                                    i27 = i14;
                                    i25 = -1;
                                    i31 = i16;
                                    i23 = i2;
                                    i24 = i3;
                                    break;
                                } else {
                                    i19 = i20;
                                    i17 = i32;
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            case 8:
                                bArr3 = bArr;
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i20 = i37;
                                if (i35 == 2) {
                                    if ((536870912 & i36) == 0) {
                                        i26 = zzjo.zzg(bArr3, i32, zzjnVar3);
                                    } else {
                                        i26 = zzjo.zzh(bArr3, i32, zzjnVar3);
                                    }
                                    unsafe2.putObject(obj4, j, zzjnVar3.zzc);
                                    i30 = i12 | i39;
                                    bArr4 = bArr3;
                                    i28 = i15;
                                    i29 = i20;
                                    i27 = i14;
                                    i25 = -1;
                                    i31 = i16;
                                    i23 = i2;
                                    i24 = i3;
                                    break;
                                } else {
                                    i19 = i20;
                                    i17 = i32;
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i20 = i37;
                                if (i35 == 2) {
                                    Object zzD = zzmlVar2.zzD(obj4, i15);
                                    i26 = zzjo.zzo(zzD, zzmlVar2.zzB(i15), bArr, i32, i2, zzjnVar);
                                    zzmlVar2.zzL(obj4, i15, zzD);
                                    i30 = i12 | i39;
                                    bArr4 = bArr3;
                                    i28 = i15;
                                    i29 = i20;
                                    i27 = i14;
                                    i25 = -1;
                                    i31 = i16;
                                    i23 = i2;
                                    i24 = i3;
                                    break;
                                } else {
                                    i19 = i20;
                                    i17 = i32;
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            case 10:
                                bArr3 = bArr;
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i20 = i37;
                                if (i35 == 2) {
                                    i26 = zzjo.zza(bArr3, i32, zzjnVar3);
                                    unsafe2.putObject(obj4, j, zzjnVar3.zzc);
                                    i30 = i12 | i39;
                                    bArr4 = bArr3;
                                    i28 = i15;
                                    i29 = i20;
                                    i27 = i14;
                                    i25 = -1;
                                    i31 = i16;
                                    i23 = i2;
                                    i24 = i3;
                                    break;
                                } else {
                                    i19 = i20;
                                    i17 = i32;
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            case 12:
                                bArr3 = bArr;
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i20 = i37;
                                if (i35 == 0) {
                                    i26 = zzjo.zzj(bArr3, i32, zzjnVar3);
                                    int i41 = zzjnVar3.zza;
                                    zzlf zzA = zzmlVar2.zzA(i15);
                                    if (zzA != null && !zzA.zza(i41)) {
                                        zzd(obj).zzj(i20, Long.valueOf(i41));
                                        i28 = i15;
                                        i30 = i12;
                                        i29 = i20;
                                        i27 = i14;
                                        i25 = -1;
                                        i23 = i2;
                                        i24 = i3;
                                        bArr4 = bArr3;
                                        i31 = i16;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i41);
                                        i30 = i12 | i39;
                                        bArr4 = bArr3;
                                        i28 = i15;
                                        i29 = i20;
                                        i27 = i14;
                                        i25 = -1;
                                        i31 = i16;
                                        i23 = i2;
                                        i24 = i3;
                                        break;
                                    }
                                } else {
                                    i19 = i20;
                                    i17 = i32;
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                                break;
                            case 15:
                                bArr3 = bArr;
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i20 = i37;
                                if (i35 == 0) {
                                    i26 = zzjo.zzj(bArr3, i32, zzjnVar3);
                                    unsafe2.putInt(obj4, j, zzke.zzb(zzjnVar3.zza));
                                    i30 = i12 | i39;
                                    bArr4 = bArr3;
                                    i28 = i15;
                                    i29 = i20;
                                    i27 = i14;
                                    i25 = -1;
                                    i31 = i16;
                                    i23 = i2;
                                    i24 = i3;
                                    break;
                                } else {
                                    i19 = i20;
                                    i17 = i32;
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            case 16:
                                i14 = i33;
                                i15 = i34;
                                i16 = i13;
                                i20 = i37;
                                if (i35 == 0) {
                                    int zzm2 = zzjo.zzm(bArr, i32, zzjnVar3);
                                    unsafe2.putLong(obj, j, zzke.zzc(zzjnVar3.zzb));
                                    i30 = i12 | i39;
                                    bArr4 = bArr;
                                    i26 = zzm2;
                                    i28 = i15;
                                    i29 = i20;
                                    i27 = i14;
                                    i25 = -1;
                                    i31 = i16;
                                    i23 = i2;
                                    i24 = i3;
                                    break;
                                } else {
                                    i19 = i20;
                                    i17 = i32;
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                            default:
                                if (i35 == 3) {
                                    Object zzD2 = zzmlVar2.zzD(obj4, i34);
                                    i26 = zzjo.zzn(zzD2, zzmlVar2.zzB(i34), bArr, i32, i2, (i33 << 3) | 4, zzjnVar);
                                    zzmlVar2.zzL(obj4, i34, zzD2);
                                    i30 = i12 | i39;
                                    bArr4 = bArr;
                                    i31 = i13;
                                    i28 = i34;
                                    i29 = i37;
                                    i27 = i33;
                                    i25 = -1;
                                    i23 = i2;
                                    i24 = i3;
                                    break;
                                } else {
                                    i14 = i33;
                                    i15 = i34;
                                    i16 = i13;
                                    i17 = i32;
                                    i19 = i37;
                                    i31 = i16;
                                    i9 = i3;
                                    unsafe = unsafe2;
                                    i10 = i15;
                                    i8 = i12;
                                    i6 = i17;
                                    i5 = i14;
                                    i7 = i19;
                                    break;
                                }
                        }
                    } else {
                        int i42 = i32;
                        if (zzx != 27) {
                            i8 = i30;
                            i21 = i31;
                            if (zzx <= 49) {
                                unsafe = unsafe2;
                                i10 = i34;
                                i5 = i33;
                                i26 = zzs(obj, bArr, i42, i2, i37, i33, i35, i34, i36, zzx, j, zzjnVar);
                                if (i26 != i42) {
                                    zzmlVar2 = this;
                                    obj4 = obj;
                                    bArr4 = bArr;
                                    i23 = i2;
                                    i24 = i3;
                                    zzjnVar3 = zzjnVar;
                                    i30 = i8;
                                    i29 = i37;
                                    i31 = i21;
                                    i28 = i10;
                                    i27 = i5;
                                    unsafe2 = unsafe;
                                    i25 = -1;
                                } else {
                                    i6 = i26;
                                    i7 = i37;
                                    i31 = i21;
                                    i9 = i3;
                                }
                            } else {
                                unsafe = unsafe2;
                                i10 = i34;
                                i5 = i33;
                                i22 = i42;
                                if (zzx != 50) {
                                    i26 = zzr(obj, bArr, i22, i2, i37, i5, i35, i36, zzx, j, i10, zzjnVar);
                                    if (i26 != i22) {
                                        zzmlVar2 = this;
                                        obj4 = obj;
                                        bArr4 = bArr;
                                        i23 = i2;
                                        i24 = i3;
                                        zzjnVar3 = zzjnVar;
                                        i30 = i8;
                                        i29 = i37;
                                        i31 = i21;
                                        i28 = i10;
                                        i27 = i5;
                                        unsafe2 = unsafe;
                                        i25 = -1;
                                    } else {
                                        i6 = i26;
                                        i7 = i37;
                                        i31 = i21;
                                        i9 = i3;
                                    }
                                } else if (i35 == 2) {
                                    i26 = zzq(obj, bArr, i22, i2, i10, j, zzjnVar);
                                    if (i26 != i22) {
                                        zzmlVar2 = this;
                                        obj4 = obj;
                                        bArr4 = bArr;
                                        i23 = i2;
                                        i24 = i3;
                                        zzjnVar3 = zzjnVar;
                                        i30 = i8;
                                        i29 = i37;
                                        i31 = i21;
                                        i28 = i10;
                                        i27 = i5;
                                        unsafe2 = unsafe;
                                        i25 = -1;
                                    } else {
                                        i6 = i26;
                                        i7 = i37;
                                        i31 = i21;
                                        i9 = i3;
                                    }
                                }
                            }
                        } else if (i35 == 2) {
                            zzli zzliVar = (zzli) unsafe2.getObject(obj4, j);
                            if (!zzliVar.zzc()) {
                                int size = zzliVar.size();
                                zzliVar = zzliVar.zzd(size == 0 ? 10 : size + size);
                                unsafe2.putObject(obj4, j, zzliVar);
                            }
                            i26 = zzjo.zze(zzmlVar2.zzB(i34), i37, bArr, i42, i2, zzliVar, zzjnVar);
                            i23 = i2;
                            i28 = i34;
                            i27 = i33;
                            i30 = i30;
                            i29 = i37;
                            i31 = i31;
                            i25 = -1;
                            bArr4 = bArr;
                            i24 = i3;
                        } else {
                            i8 = i30;
                            i21 = i31;
                            unsafe = unsafe2;
                            i10 = i34;
                            i5 = i33;
                            i22 = i42;
                        }
                        i9 = i3;
                        i6 = i22;
                        i7 = i37;
                        i31 = i21;
                    }
                }
                if (i7 != i9 || i9 == 0) {
                    int i43 = i9;
                    if (this.zzh) {
                        zzjnVar2 = zzjnVar;
                        zzkn zzknVar = zzjnVar2.zzd;
                        if (zzknVar != zzkn.zza) {
                            i11 = i5;
                            if (zzknVar.zzb(this.zzg, i11) == null) {
                                i26 = zzjo.zzi(i7, bArr, i6, i2, zzd(obj), zzjnVar);
                                obj3 = obj;
                                i23 = i2;
                                i29 = i7;
                                zzmlVar2 = this;
                                i27 = i11;
                                obj4 = obj3;
                                i30 = i8;
                                i28 = i10;
                                i25 = -1;
                                bArr4 = bArr;
                                i24 = i43;
                                zzjnVar3 = zzjnVar2;
                                unsafe2 = unsafe;
                            } else {
                                zzky zzkyVar = (zzky) obj;
                                throw null;
                            }
                        } else {
                            obj3 = obj;
                        }
                    } else {
                        obj3 = obj;
                        zzjnVar2 = zzjnVar;
                    }
                    i11 = i5;
                    i26 = zzjo.zzi(i7, bArr, i6, i2, zzd(obj), zzjnVar);
                    i23 = i2;
                    i29 = i7;
                    zzmlVar2 = this;
                    i27 = i11;
                    obj4 = obj3;
                    i30 = i8;
                    i28 = i10;
                    i25 = -1;
                    bArr4 = bArr;
                    i24 = i43;
                    zzjnVar3 = zzjnVar2;
                    unsafe2 = unsafe;
                } else {
                    zzmlVar = this;
                    obj2 = obj;
                    i4 = i9;
                    i26 = i6;
                    i29 = i7;
                    i30 = i8;
                }
            } else {
                unsafe = unsafe2;
                i4 = i24;
                obj2 = obj4;
                zzmlVar = zzmlVar2;
            }
        }
        if (i31 != 1048575) {
            unsafe.putInt(obj2, i31, i30);
        }
        for (int i44 = zzmlVar.zzk; i44 < zzmlVar.zzl; i44++) {
            int i45 = zzmlVar.zzj[i44];
            int i46 = zzmlVar.zzc[i45];
            Object zzf = zznu.zzf(obj2, zzmlVar.zzy(i45) & 1048575);
            if (zzf != null && zzmlVar.zzA(i45) != null) {
                zzmc zzmcVar = (zzmc) zzf;
                zzmb zzmbVar = (zzmb) zzmlVar.zzC(i45);
                throw null;
            }
        }
        if (i4 == 0) {
            if (i26 != i2) {
                throw zzll.zze();
            }
        } else if (i26 > i2 || i29 != i4) {
            throw zzll.zze();
        }
        return i26;
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final Object zze() {
        return ((zzlb) this.zzg).zzbD();
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzf(Object obj) {
        if (!zzS(obj)) {
            return;
        }
        if (obj instanceof zzlb) {
            zzlb zzlbVar = (zzlb) obj;
            zzlbVar.zzbP(Integer.MAX_VALUE);
            zzlbVar.zzb = 0;
            zzlbVar.zzbN();
        }
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int zzy = zzy(i);
            int i2 = 1048575 & zzy;
            int zzx = zzx(zzy);
            long j = i2;
            if (zzx != 9) {
                if (zzx != 60 && zzx != 68) {
                    switch (zzx) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            this.zzm.zza(obj, j);
                            break;
                        case 50:
                            Unsafe unsafe = zzb;
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((zzmc) object).zzc();
                                unsafe.putObject(obj, j, object);
                                break;
                            } else {
                                break;
                            }
                    }
                } else if (zzT(obj, this.zzc[i], i)) {
                    zzB(i).zzf(zzb.getObject(obj, j));
                }
            }
            if (zzP(obj, i)) {
                zzB(i).zzf(zzb.getObject(obj, j));
            }
        }
        this.zzn.zzg(obj);
        if (this.zzh) {
            this.zzo.zzb(obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzg(Object obj, Object obj2) {
        zzG(obj);
        obj2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int zzy = zzy(i);
            int i2 = this.zzc[i];
            long j = 1048575 & zzy;
            switch (zzx(zzy)) {
                case 0:
                    if (zzP(obj2, i)) {
                        zznu.zzo(obj, j, zznu.zza(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzP(obj2, i)) {
                        zznu.zzp(obj, j, zznu.zzb(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzP(obj2, i)) {
                        zznu.zzm(obj, j, zznu.zzw(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzP(obj2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzH(obj, obj2, i);
                    break;
                case 10:
                    if (zzP(obj2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzP(obj2, i)) {
                        zznu.zzq(obj, j, zznu.zzc(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzP(obj2, i)) {
                        zznu.zzr(obj, j, zznu.zzd(obj2, j));
                        zzJ(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzH(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzm.zzb(obj, obj2, j);
                    break;
                case 50:
                    int i3 = zzmv.zza;
                    zznu.zzs(obj, j, zzmd.zzb(zznu.zzf(obj, j), zznu.zzf(obj2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzT(obj2, i2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzK(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzI(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzT(obj2, i2, i)) {
                        zznu.zzs(obj, j, zznu.zzf(obj2, j));
                        zzK(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzI(obj, obj2, i);
                    break;
            }
        }
        zzmv.zzB(this.zzn, obj, obj2);
        if (!this.zzh) {
            return;
        }
        this.zzo.zza(obj2);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x02f0, code lost:
        if (r0 != r24) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02f2, code lost:
        r14 = r31;
        r12 = r32;
        r13 = r34;
        r11 = r35;
        r2 = r15;
        r1 = r23;
        r6 = r25;
        r7 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0305, code lost:
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0335, code lost:
        if (r0 != r14) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0354, code lost:
        if (r0 != r14) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    @Override // com.google.android.gms.internal.measurement.zzmt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzh(java.lang.Object r31, byte[] r32, int r33, int r34, com.google.android.gms.internal.measurement.zzjn r35) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzml.zzh(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.zzjn):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final void zzi(Object obj, zzoc zzocVar) throws IOException {
        int i;
        int i2 = 1048575;
        if (this.zzi) {
            if (!this.zzh) {
                int length = this.zzc.length;
                for (int i3 = 0; i3 < length; i3 += 3) {
                    int zzy = zzy(i3);
                    int i4 = this.zzc[i3];
                    switch (zzx(zzy)) {
                        case 0:
                            if (zzP(obj, i3)) {
                                zzocVar.zzf(i4, zznu.zza(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 1:
                            if (zzP(obj, i3)) {
                                zzocVar.zzo(i4, zznu.zzb(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 2:
                            if (zzP(obj, i3)) {
                                zzocVar.zzt(i4, zznu.zzd(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 3:
                            if (zzP(obj, i3)) {
                                zzocVar.zzJ(i4, zznu.zzd(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 4:
                            if (zzP(obj, i3)) {
                                zzocVar.zzr(i4, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 5:
                            if (zzP(obj, i3)) {
                                zzocVar.zzm(i4, zznu.zzd(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 6:
                            if (zzP(obj, i3)) {
                                zzocVar.zzk(i4, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 7:
                            if (zzP(obj, i3)) {
                                zzocVar.zzb(i4, zznu.zzw(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 8:
                            if (zzP(obj, i3)) {
                                zzV(i4, zznu.zzf(obj, zzy & 1048575), zzocVar);
                                break;
                            } else {
                                break;
                            }
                        case 9:
                            if (zzP(obj, i3)) {
                                zzocVar.zzv(i4, zznu.zzf(obj, zzy & 1048575), zzB(i3));
                                break;
                            } else {
                                break;
                            }
                        case 10:
                            if (zzP(obj, i3)) {
                                zzocVar.zzd(i4, (zzka) zznu.zzf(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 11:
                            if (zzP(obj, i3)) {
                                zzocVar.zzH(i4, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 12:
                            if (zzP(obj, i3)) {
                                zzocVar.zzi(i4, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 13:
                            if (zzP(obj, i3)) {
                                zzocVar.zzw(i4, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 14:
                            if (zzP(obj, i3)) {
                                zzocVar.zzy(i4, zznu.zzd(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 15:
                            if (zzP(obj, i3)) {
                                zzocVar.zzA(i4, zznu.zzc(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 16:
                            if (zzP(obj, i3)) {
                                zzocVar.zzC(i4, zznu.zzd(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 17:
                            if (zzP(obj, i3)) {
                                zzocVar.zzq(i4, zznu.zzf(obj, zzy & 1048575), zzB(i3));
                                break;
                            } else {
                                break;
                            }
                        case 18:
                            zzmv.zzF(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 19:
                            zzmv.zzJ(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 20:
                            zzmv.zzM(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 21:
                            zzmv.zzU(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 22:
                            zzmv.zzL(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 23:
                            zzmv.zzI(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 24:
                            zzmv.zzH(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 25:
                            zzmv.zzD(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 26:
                            zzmv.zzS(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar);
                            break;
                        case 27:
                            zzmv.zzN(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, zzB(i3));
                            break;
                        case 28:
                            zzmv.zzE(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar);
                            break;
                        case 29:
                            zzmv.zzT(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 30:
                            zzmv.zzG(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 31:
                            zzmv.zzO(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 32:
                            zzmv.zzP(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 33:
                            zzmv.zzQ(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 34:
                            zzmv.zzR(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, false);
                            break;
                        case 35:
                            zzmv.zzF(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 36:
                            zzmv.zzJ(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 37:
                            zzmv.zzM(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 38:
                            zzmv.zzU(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 39:
                            zzmv.zzL(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 40:
                            zzmv.zzI(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 41:
                            zzmv.zzH(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 42:
                            zzmv.zzD(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 43:
                            zzmv.zzT(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 44:
                            zzmv.zzG(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 45:
                            zzmv.zzO(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 46:
                            zzmv.zzP(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 47:
                            zzmv.zzQ(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 48:
                            zzmv.zzR(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, true);
                            break;
                        case 49:
                            zzmv.zzK(i4, (List) zznu.zzf(obj, zzy & 1048575), zzocVar, zzB(i3));
                            break;
                        case 50:
                            zzN(zzocVar, i4, zznu.zzf(obj, zzy & 1048575), i3);
                            break;
                        case 51:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzf(i4, zzm(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 52:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzo(i4, zzn(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 53:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzt(i4, zzz(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 54:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzJ(i4, zzz(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 55:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzr(i4, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 56:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzm(i4, zzz(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 57:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzk(i4, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 58:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzb(i4, zzU(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 59:
                            if (zzT(obj, i4, i3)) {
                                zzV(i4, zznu.zzf(obj, zzy & 1048575), zzocVar);
                                break;
                            } else {
                                break;
                            }
                        case 60:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzv(i4, zznu.zzf(obj, zzy & 1048575), zzB(i3));
                                break;
                            } else {
                                break;
                            }
                        case 61:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzd(i4, (zzka) zznu.zzf(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 62:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzH(i4, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 63:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzi(i4, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 64:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzw(i4, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 65:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzy(i4, zzz(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 66:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzA(i4, zzp(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 67:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzC(i4, zzz(obj, zzy & 1048575));
                                break;
                            } else {
                                break;
                            }
                        case 68:
                            if (zzT(obj, i4, i3)) {
                                zzocVar.zzq(i4, zznu.zzf(obj, zzy & 1048575), zzB(i3));
                                break;
                            } else {
                                break;
                            }
                    }
                }
                zznk zznkVar = this.zzn;
                zznkVar.zzi(zznkVar.zzd(obj), zzocVar);
                return;
            }
            this.zzo.zza(obj);
            throw null;
        } else if (!this.zzh) {
            int length2 = this.zzc.length;
            Unsafe unsafe = zzb;
            int i5 = 0;
            int i6 = 1048575;
            int i7 = 0;
            while (i5 < length2) {
                int zzy2 = zzy(i5);
                int[] iArr = this.zzc;
                int i8 = iArr[i5];
                int zzx = zzx(zzy2);
                if (zzx <= 17) {
                    int i9 = iArr[i5 + 2];
                    int i10 = i9 & i2;
                    if (i10 != i6) {
                        i7 = unsafe.getInt(obj, i10);
                        i6 = i10;
                    }
                    i = 1 << (i9 >>> 20);
                } else {
                    i = 0;
                }
                long j = zzy2 & i2;
                switch (zzx) {
                    case 0:
                        if ((i7 & i) != 0) {
                            zzocVar.zzf(i8, zznu.zza(obj, j));
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 1:
                        if ((i7 & i) != 0) {
                            zzocVar.zzo(i8, zznu.zzb(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 2:
                        if ((i7 & i) != 0) {
                            zzocVar.zzt(i8, unsafe.getLong(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 3:
                        if ((i7 & i) != 0) {
                            zzocVar.zzJ(i8, unsafe.getLong(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 4:
                        if ((i7 & i) != 0) {
                            zzocVar.zzr(i8, unsafe.getInt(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 5:
                        if ((i7 & i) != 0) {
                            zzocVar.zzm(i8, unsafe.getLong(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 6:
                        if ((i7 & i) != 0) {
                            zzocVar.zzk(i8, unsafe.getInt(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 7:
                        if ((i7 & i) != 0) {
                            zzocVar.zzb(i8, zznu.zzw(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 8:
                        if ((i7 & i) != 0) {
                            zzV(i8, unsafe.getObject(obj, j), zzocVar);
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 9:
                        if ((i7 & i) != 0) {
                            zzocVar.zzv(i8, unsafe.getObject(obj, j), zzB(i5));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 10:
                        if ((i7 & i) != 0) {
                            zzocVar.zzd(i8, (zzka) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 11:
                        if ((i7 & i) != 0) {
                            zzocVar.zzH(i8, unsafe.getInt(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 12:
                        if ((i7 & i) != 0) {
                            zzocVar.zzi(i8, unsafe.getInt(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 13:
                        if ((i7 & i) != 0) {
                            zzocVar.zzw(i8, unsafe.getInt(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 14:
                        if ((i7 & i) != 0) {
                            zzocVar.zzy(i8, unsafe.getLong(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 15:
                        if ((i7 & i) != 0) {
                            zzocVar.zzA(i8, unsafe.getInt(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 16:
                        if ((i7 & i) != 0) {
                            zzocVar.zzC(i8, unsafe.getLong(obj, j));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 17:
                        if ((i7 & i) != 0) {
                            zzocVar.zzq(i8, unsafe.getObject(obj, j), zzB(i5));
                        } else {
                            continue;
                        }
                        i5 += 3;
                        i2 = 1048575;
                    case 18:
                        zzmv.zzF(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                        i5 += 3;
                        i2 = 1048575;
                    case 19:
                        zzmv.zzJ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                        i5 += 3;
                        i2 = 1048575;
                    case 20:
                        zzmv.zzM(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                        i5 += 3;
                        i2 = 1048575;
                    case 21:
                        zzmv.zzU(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                        i5 += 3;
                        i2 = 1048575;
                    case 22:
                        zzmv.zzL(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                        i5 += 3;
                        i2 = 1048575;
                    case 23:
                        zzmv.zzI(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                        i5 += 3;
                        i2 = 1048575;
                    case 24:
                        zzmv.zzH(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                        i5 += 3;
                        i2 = 1048575;
                    case 25:
                        zzmv.zzD(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        continue;
                        i5 += 3;
                        i2 = 1048575;
                    case 26:
                        zzmv.zzS(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar);
                        break;
                    case 27:
                        zzmv.zzN(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, zzB(i5));
                        break;
                    case 28:
                        zzmv.zzE(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar);
                        break;
                    case 29:
                        zzmv.zzT(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        break;
                    case 30:
                        zzmv.zzG(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        break;
                    case 31:
                        zzmv.zzO(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        break;
                    case 32:
                        zzmv.zzP(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        break;
                    case 33:
                        zzmv.zzQ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        break;
                    case 34:
                        zzmv.zzR(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, false);
                        break;
                    case 35:
                        zzmv.zzF(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 36:
                        zzmv.zzJ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 37:
                        zzmv.zzM(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 38:
                        zzmv.zzU(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 39:
                        zzmv.zzL(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 40:
                        zzmv.zzI(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 41:
                        zzmv.zzH(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 42:
                        zzmv.zzD(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 43:
                        zzmv.zzT(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 44:
                        zzmv.zzG(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 45:
                        zzmv.zzO(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 46:
                        zzmv.zzP(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 47:
                        zzmv.zzQ(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 48:
                        zzmv.zzR(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, true);
                        break;
                    case 49:
                        zzmv.zzK(this.zzc[i5], (List) unsafe.getObject(obj, j), zzocVar, zzB(i5));
                        break;
                    case 50:
                        zzN(zzocVar, i8, unsafe.getObject(obj, j), i5);
                        break;
                    case 51:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzf(i8, zzm(obj, j));
                            break;
                        }
                        break;
                    case 52:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzo(i8, zzn(obj, j));
                            break;
                        }
                        break;
                    case 53:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzt(i8, zzz(obj, j));
                            break;
                        }
                        break;
                    case 54:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzJ(i8, zzz(obj, j));
                            break;
                        }
                        break;
                    case 55:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzr(i8, zzp(obj, j));
                            break;
                        }
                        break;
                    case 56:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzm(i8, zzz(obj, j));
                            break;
                        }
                        break;
                    case 57:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzk(i8, zzp(obj, j));
                            break;
                        }
                        break;
                    case 58:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzb(i8, zzU(obj, j));
                            break;
                        }
                        break;
                    case 59:
                        if (zzT(obj, i8, i5)) {
                            zzV(i8, unsafe.getObject(obj, j), zzocVar);
                            break;
                        }
                        break;
                    case 60:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzv(i8, unsafe.getObject(obj, j), zzB(i5));
                            break;
                        }
                        break;
                    case 61:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzd(i8, (zzka) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 62:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzH(i8, zzp(obj, j));
                            break;
                        }
                        break;
                    case 63:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzi(i8, zzp(obj, j));
                            break;
                        }
                        break;
                    case 64:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzw(i8, zzp(obj, j));
                            break;
                        }
                        break;
                    case 65:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzy(i8, zzz(obj, j));
                            break;
                        }
                        break;
                    case 66:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzA(i8, zzp(obj, j));
                            break;
                        }
                        break;
                    case 67:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzC(i8, zzz(obj, j));
                            break;
                        }
                        break;
                    case 68:
                        if (zzT(obj, i8, i5)) {
                            zzocVar.zzq(i8, unsafe.getObject(obj, j), zzB(i5));
                            break;
                        }
                        break;
                }
                i5 += 3;
                i2 = 1048575;
            }
            zznk zznkVar2 = this.zzn;
            zznkVar2.zzi(zznkVar2.zzd(obj), zzocVar);
        } else {
            this.zzo.zza(obj);
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final boolean zzj(Object obj, Object obj2) {
        boolean zzV;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int zzy = zzy(i);
            long j = zzy & 1048575;
            switch (zzx(zzy)) {
                case 0:
                    if (zzO(obj, obj2, i) && Double.doubleToLongBits(zznu.zza(obj, j)) == Double.doubleToLongBits(zznu.zza(obj2, j))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzO(obj, obj2, i) && Float.floatToIntBits(zznu.zzb(obj, j)) == Float.floatToIntBits(zznu.zzb(obj2, j))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzO(obj, obj2, i) && zznu.zzd(obj, j) == zznu.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzO(obj, obj2, i) && zznu.zzd(obj, j) == zznu.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzO(obj, obj2, i) && zznu.zzd(obj, j) == zznu.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzO(obj, obj2, i) && zznu.zzw(obj, j) == zznu.zzw(obj2, j)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzO(obj, obj2, i) && zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (zzO(obj, obj2, i) && zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zzO(obj, obj2, i) && zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzO(obj, obj2, i) && zznu.zzd(obj, j) == zznu.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzO(obj, obj2, i) && zznu.zzc(obj, j) == zznu.zzc(obj2, j)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzO(obj, obj2, i) && zznu.zzd(obj, j) == zznu.zzd(obj2, j)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (zzO(obj, obj2, i) && zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzV = zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j));
                    break;
                case 50:
                    zzV = zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long zzv = zzv(i) & 1048575;
                    if (zznu.zzc(obj, zzv) == zznu.zzc(obj2, zzv) && zzmv.zzV(zznu.zzf(obj, j), zznu.zzf(obj2, j))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zzV) {
                return false;
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        this.zzo.zza(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzmt
    public final boolean zzk(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.zzk) {
            int i6 = this.zzj[i5];
            int i7 = this.zzc[i6];
            int zzy = zzy(i6);
            int i8 = this.zzc[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = zzb.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                i = i3;
                i2 = i4;
            }
            if ((268435456 & zzy) != 0 && !zzQ(obj, i6, i, i2, i10)) {
                return false;
            }
            int zzx = zzx(zzy);
            if (zzx != 9 && zzx != 17) {
                if (zzx != 27) {
                    if (zzx != 60 && zzx != 68) {
                        if (zzx != 49) {
                            if (zzx == 50 && !((zzmc) zznu.zzf(obj, zzy & 1048575)).isEmpty()) {
                                zzmb zzmbVar = (zzmb) zzC(i6);
                                throw null;
                            }
                        }
                    } else if (zzT(obj, i7, i6) && !zzR(obj, zzy, zzB(i6))) {
                        return false;
                    }
                }
                List list = (List) zznu.zzf(obj, zzy & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzmt zzB = zzB(i6);
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        if (!zzB.zzk(list.get(i11))) {
                            return false;
                        }
                    }
                    continue;
                }
            } else if (zzQ(obj, i6, i, i2, i10) && !zzR(obj, zzy, zzB(i6))) {
                return false;
            }
            i5++;
            i3 = i;
            i4 = i2;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        throw null;
    }
}

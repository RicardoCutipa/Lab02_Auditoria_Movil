package o;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzix;
import com.google.android.gms.internal.measurement.zzja;
import com.google.android.gms.internal.measurement.zzjb;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.internal.zzhe;
import com.google.firebase.abt.FirebaseABTesting;
import com.mbridge.msdk.MBridgeConstans;
/* loaded from: classes2.dex */
public abstract class jk9 {
    public static final zzjb a = zzjb.zzi("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire");
    public static final zzja b = zzja.zzj("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");
    public static final zzja c = zzja.zzi("auto", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "am");
    public static final zzja d = zzja.zzh("_r", "_dbg");
    public static final zzja e;
    public static final zzja f;

    static {
        zzix zzixVar = new zzix();
        zzixVar.zza(zzhe.zza);
        zzixVar.zza(zzhe.zzb);
        e = zzixVar.zzb();
        f = zzja.zzh("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    public static boolean a(String str, String str2, Bundle bundle) {
        char c2;
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!d(str) || bundle == null) {
            return false;
        }
        zzja zzjaVar = d;
        int size = zzjaVar.size();
        int i = 0;
        while (i < size) {
            boolean containsKey = bundle.containsKey((String) zzjaVar.get(i));
            i++;
            if (containsKey) {
                return false;
            }
        }
        int hashCode = str.hashCode();
        if (hashCode != 101200) {
            if (hashCode != 101230) {
                if (hashCode == 3142703 && str.equals("fiam")) {
                    c2 = 2;
                }
                c2 = 65535;
            } else {
                if (str.equals("fdl")) {
                    c2 = 1;
                }
                c2 = 65535;
            }
        } else {
            if (str.equals(AppMeasurement.FCM_ORIGIN)) {
                c2 = 0;
            }
            c2 = 65535;
        }
        if (c2 != 0) {
            if (c2 != 1) {
                if (c2 != 2) {
                    return false;
                }
                bundle.putString("_cis", "fiam_integration");
                return true;
            }
            bundle.putString("_cis", "fdl_integration");
            return true;
        }
        bundle.putString("_cis", "fcm_integration");
        return true;
    }

    public static boolean b(String str, Bundle bundle) {
        if (b.contains(str)) {
            return false;
        }
        if (bundle != null) {
            zzja zzjaVar = d;
            int size = zzjaVar.size();
            int i = 0;
            while (i < size) {
                boolean containsKey = bundle.containsKey((String) zzjaVar.get(i));
                i++;
                if (containsKey) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static boolean c(String str) {
        if (!a.contains(str)) {
            return true;
        }
        return false;
    }

    public static boolean d(String str) {
        if (!c.contains(str)) {
            return true;
        }
        return false;
    }

    public static boolean e(String str, String str2) {
        if (!"_ce1".equals(str2) && !"_ce2".equals(str2)) {
            if ("_ln".equals(str2)) {
                if (str.equals(AppMeasurement.FCM_ORIGIN) || str.equals("fiam")) {
                    return true;
                }
                return false;
            } else if (e.contains(str2)) {
                return false;
            } else {
                zzja zzjaVar = f;
                int size = zzjaVar.size();
                int i = 0;
                while (i < size) {
                    boolean matches = str2.matches((String) zzjaVar.get(i));
                    i++;
                    if (matches) {
                        return false;
                    }
                }
                return true;
            }
        } else if (str.equals(AppMeasurement.FCM_ORIGIN) || str.equals(FirebaseABTesting.OriginService.REMOTE_CONFIG)) {
            return true;
        } else {
            return false;
        }
    }
}

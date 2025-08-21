package z1;

import android.os.Bundle;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.4.0 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final HashSet f4839a = new HashSet(Arrays.asList("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"));

    /* renamed from: b  reason: collision with root package name */
    public static final List<String> f4840b = Arrays.asList("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* renamed from: c  reason: collision with root package name */
    public static final List<String> f4841c = Arrays.asList("auto", "app", "am");

    /* renamed from: d  reason: collision with root package name */
    public static final List<String> f4842d = Arrays.asList("_r", "_dbg");
    public static final List<String> e;

    /* renamed from: f  reason: collision with root package name */
    public static final List<String> f4843f;

    static {
        String[][] strArr = {c1.a.f369r, c1.a.f370s};
        int i6 = 0;
        for (int i7 = 0; i7 < 2; i7++) {
            i6 += strArr[i7].length;
        }
        Object[] copyOf = Arrays.copyOf(strArr[0], i6);
        int length = strArr[0].length;
        for (int i8 = 1; i8 < 2; i8++) {
            String[] strArr2 = strArr[i8];
            System.arraycopy(strArr2, 0, copyOf, length, strArr2.length);
            length += strArr2.length;
        }
        e = Arrays.asList((String[]) copyOf);
        f4843f = Arrays.asList("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    public static boolean a(String str) {
        if (!f4841c.contains(str)) {
            return true;
        }
        return false;
    }

    public static boolean b(String str, Bundle bundle) {
        if (f4840b.contains(str)) {
            return false;
        }
        if (bundle != null) {
            for (String str2 : f4842d) {
                if (bundle.containsKey(str2)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static boolean c(String str, String str2) {
        if (!"_ce1".equals(str2) && !"_ce2".equals(str2)) {
            if ("_ln".equals(str2)) {
                if (str.equals("fcm") || str.equals("fiam")) {
                    return true;
                }
                return false;
            } else if (e.contains(str2)) {
                return false;
            } else {
                for (String str3 : f4843f) {
                    if (str2.matches(str3)) {
                        return false;
                    }
                }
                return true;
            }
        } else if (str.equals("fcm") || str.equals("frc")) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean d(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!a(str) || bundle == null) {
            return false;
        }
        for (String str3 : f4842d) {
            if (bundle.containsKey(str3)) {
                return false;
            }
        }
        char c6 = 65535;
        int hashCode = str.hashCode();
        if (hashCode != 101200) {
            if (hashCode != 101230) {
                if (hashCode == 3142703 && str.equals("fiam")) {
                    c6 = 2;
                }
            } else if (str.equals("fdl")) {
                c6 = 1;
            }
        } else if (str.equals("fcm")) {
            c6 = 0;
        }
        if (c6 != 0) {
            if (c6 != 1) {
                if (c6 != 2) {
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
}

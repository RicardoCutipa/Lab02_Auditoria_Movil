package o;

import android.text.TextUtils;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes4.dex */
public class xs0 {
    public static boolean a = false;
    public static final Set b = new HashSet(3);
    public static final Set c = new HashSet(3);
    public static final Set d;
    public static final Set e;
    public static final Set f;

    static {
        HashSet hashSet = new HashSet();
        d = hashSet;
        HashSet hashSet2 = new HashSet();
        e = hashSet2;
        HashSet hashSet3 = new HashSet(2);
        f = hashSet3;
        hashSet3.add(CleanBaseActivity.i);
        hashSet3.add(CleanBaseActivity.h);
        hashSet.add("clean_from_notify");
        hashSet.add("boost_from_notify");
        hashSet.add("clean_from_toolbar");
        hashSet.add("boost_from_toolbar");
        hashSet.add("notification_residual");
        hashSet.add("notification_apk");
        hashSet.add("from_short_cut");
        hashSet.add("toolsbar");
        hashSet2.add(CleanBaseActivity.f);
        hashSet2.add(CleanBaseActivity.m);
        hashSet2.add(CleanBaseActivity.d);
        hashSet2.add(CleanBaseActivity.e);
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1495852863:
                if (str.equals("large_files_found_notification_entrance")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1092265848:
                if (str.equals("clean_from_notify")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1087268699:
                if (str.equals("run_out_notification_entrance")) {
                    c2 = 2;
                    break;
                }
                break;
            case 237866722:
                if (str.equals("boost_from_notify")) {
                    c2 = 3;
                    break;
                }
                break;
            case 464798706:
                if (str.equals("recharge_notification_entrance")) {
                    c2 = 4;
                    break;
                }
                break;
            case 595233003:
                if (str.equals("notification")) {
                    c2 = 5;
                    break;
                }
                break;
            case 1611842760:
                if (str.equals("notification_apk")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    public static boolean b(String str, String str2) {
        if (!e.contains(str2) && !d.contains(str)) {
            return false;
        }
        return true;
    }

    public static void c(boolean z) {
        if (a) {
            return;
        }
        a = z;
    }
}

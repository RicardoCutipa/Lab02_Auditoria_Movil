package o;

import android.text.TextUtils;
import android.util.Pair;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class cs1 {
    public static int a(int i) {
        if (i != 0) {
            if (i == 1 || i == 3) {
                return R.drawable.ic_storage_sd_card;
            }
            if (i != 4) {
                return R.drawable.ic_download_path_folder;
            }
            return R.drawable.ic_download_path_back;
        }
        return R.drawable.ic_storage_phone;
    }

    public static List b(String str, List list) {
        String str2;
        String str3;
        ArrayList arrayList = new ArrayList();
        String str4 = File.separator;
        arrayList.add(str4);
        if (str4.equals(str)) {
            return arrayList;
        }
        Iterator it2 = list.iterator();
        while (true) {
            str2 = "";
            if (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                String str5 = (String) pair.first;
                if (!TextUtils.isEmpty(str5) && str.startsWith((String) pair.first)) {
                    int length = str5.length() + 1;
                    if (length > str.length()) {
                        str3 = "";
                    } else {
                        str3 = str.substring(length);
                    }
                    if (str5.startsWith(File.separator)) {
                        str5 = str5.substring(1);
                    }
                    arrayList.add(str5);
                }
            } else {
                str3 = null;
                break;
            }
        }
        if (str3 == null) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException("no suitable root storage, curDir = " + str));
        } else {
            str2 = str3;
        }
        String[] split = str2.split(File.separator);
        if (split.length > 0) {
            for (String str6 : split) {
                if (!TextUtils.isEmpty(str6)) {
                    arrayList.add(str6);
                }
            }
        }
        return arrayList;
    }
}

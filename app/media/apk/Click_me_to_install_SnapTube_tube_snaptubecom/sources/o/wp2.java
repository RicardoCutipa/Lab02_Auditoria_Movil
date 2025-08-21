package o;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import o.up2;
/* loaded from: classes4.dex */
public class wp2 {
    public static List a(List list, long j) {
        boolean z;
        if (j > 900 && GlobalConfig.isNeedFilterM4AInLargeAudio()) {
            z = true;
        } else {
            z = false;
        }
        return b(list, true, true, z);
    }

    public static List b(List list, boolean z, boolean z2, boolean z3) {
        return new up2.a().e(z).f(z2).g(z3).d().c(list);
    }

    public static List c(List list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Format format = (Format) it2.next();
            if (format.isImage()) {
                arrayList.add(format);
            }
        }
        return arrayList;
    }

    public static List d(List list, String str) {
        return e(list, str, true, true);
    }

    public static List e(List list, String str, boolean z, boolean z2) {
        return new up2.a().e(z).f(z2).d().e(list, str);
    }

    public static Map f() {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<String, ?> entry : g().getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null && (value instanceof Integer)) {
                Integer num = (Integer) value;
                if (num.intValue() > 0) {
                    treeMap.put(key, num);
                }
            }
        }
        return treeMap;
    }

    public static SharedPreferences g() {
        return PhoenixApplication.y().getSharedPreferences("sp.snap_format_download_num", 0);
    }

    public static void h(String str) {
        int i;
        if (!TextUtils.isEmpty(str) && (i = g().getInt(str, 0)) < Integer.MAX_VALUE) {
            g().edit().putInt(str, i + 1).apply();
        }
    }
}

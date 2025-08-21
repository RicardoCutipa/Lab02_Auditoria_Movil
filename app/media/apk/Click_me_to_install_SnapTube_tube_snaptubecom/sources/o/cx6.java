package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.premium.configs.Config;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.ref.SoftReference;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
/* loaded from: classes4.dex */
public class cx6 {
    public static String a;
    public static SoftReference b;

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.hashCode();
        if (!str.equals("tube_xiaomi_as")) {
            if (!str.equals("tube_oppo_as")) {
                return null;
            }
            return "oppo_filter.txt";
        }
        return "xiaomi_filter.txt";
    }

    public static synchronized Set b(Context context, String str) {
        SoftReference softReference;
        Set set;
        synchronized (cx6.class) {
            if (TextUtils.equals(str, a) && (softReference = b) != null && (set = (Set) softReference.get()) != null) {
                return set;
            }
            return c(context, str);
        }
    }

    public static Set c(Context context, String str) {
        String a2 = a(str);
        if (a2 != null) {
            LinkedList linkedList = new LinkedList();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(a2)));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    linkedList.add(readLine);
                }
                bufferedReader.close();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            HashSet hashSet = new HashSet(linkedList);
            b = new SoftReference(hashSet);
            a = str;
            return hashSet;
        }
        return null;
    }

    public static boolean d(Context context, String str) {
        Set b2;
        String T = Config.T();
        if (!e(T) || (b2 = b(context, T)) == null) {
            return false;
        }
        String replace = str.toLowerCase().replace("*", "");
        String[] split = replace.split(" ");
        if (b2.contains(replace.replace(" ", ""))) {
            return true;
        }
        for (String str2 : split) {
            if (b2.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(String str) {
        if (!TextUtils.equals(str, "tube_oppo_as") && !TextUtils.equals(str, "tube_xiaomi_as")) {
            return false;
        }
        return true;
    }
}

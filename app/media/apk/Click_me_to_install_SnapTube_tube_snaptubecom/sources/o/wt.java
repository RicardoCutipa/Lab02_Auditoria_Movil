package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes4.dex */
public class wt {
    public static volatile wt c;
    public final SharedPreferences a;
    public final Set b = new HashSet();

    public wt(Context context) {
        this.a = context.getSharedPreferences("pref.push.arrived_campaignIds", 0);
        d();
    }

    public static wt b(Context context) {
        if (c == null) {
            synchronized (wt.class) {
                try {
                    if (c == null) {
                        c = new wt(context);
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static boolean c(String str) {
        String pushBlacklist = GlobalConfig.getPushBlacklist();
        if (TextUtils.isEmpty(pushBlacklist)) {
            return false;
        }
        for (String str2 : pushBlacklist.split(RequestTimeModel.DELIMITER)) {
            if (TextUtils.equals(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public synchronized boolean a(String str) {
        if (this.b.contains(str)) {
            return false;
        }
        this.b.add(str);
        SharedPreferences.Editor edit = this.a.edit();
        edit.putLong("arrived_campaignId_" + str, System.currentTimeMillis()).apply();
        return true;
    }

    public final void d() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(6, -30);
        long time = calendar.getTime().getTime();
        HashSet<String> hashSet = new HashSet();
        for (Map.Entry<String, ?> entry : this.a.getAll().entrySet()) {
            if (entry.getKey().startsWith("arrived_campaignId_") && (entry.getValue() instanceof Long)) {
                if (((Long) entry.getValue()).longValue() < time) {
                    hashSet.add(entry.getKey());
                } else {
                    this.b.add(entry.getKey().substring(19));
                }
            }
        }
        if (!hashSet.isEmpty()) {
            SharedPreferences.Editor edit = this.a.edit();
            for (String str : hashSet) {
                edit.remove(str);
            }
            edit.apply();
        }
    }
}

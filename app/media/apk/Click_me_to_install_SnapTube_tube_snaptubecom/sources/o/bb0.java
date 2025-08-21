package o;

import android.content.Context;
import android.text.TextUtils;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class bb0 implements h93 {
    public int a = 0;
    public boolean b = false;
    public Context c;

    public bb0(Context context) {
        this.c = context;
    }

    @Override // o.h93
    public boolean a() {
        if (!e()) {
            return false;
        }
        return this.b;
    }

    @Override // o.h93
    public boolean b(String str) {
        if (!e()) {
            return false;
        }
        boolean z = this.b;
        Iterator it2 = d().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (str.contains((String) it2.next())) {
                this.b = true;
                this.a++;
                break;
            }
        }
        if (z || !this.b) {
            return false;
        }
        return true;
    }

    @Override // o.h93
    public boolean c() {
        if (!e() || this.a > 5) {
            return false;
        }
        return true;
    }

    public final List d() {
        String string = this.c.getApplicationContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.blocked_key_list", "deny.yemen.net.ye|<div>");
        if (TextUtils.isEmpty(string)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, string.split("\\|"));
        return arrayList;
    }

    public boolean e() {
        return this.c.getApplicationContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.bypass_network_blockade", true);
    }
}

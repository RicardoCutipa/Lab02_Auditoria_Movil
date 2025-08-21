package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.adLog.model.SnapDataMap;
import java.util.Map;
import o.fp;
/* loaded from: classes4.dex */
public class ig4 extends qu {

    /* loaded from: classes4.dex */
    public class a extends fp.h {
        public final /* synthetic */ nf3 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, nf3 nf3Var) {
            super(str);
            this.b = nf3Var;
        }

        @Override // o.fp.h
        public void a(String str) {
            this.b.setProperty("md5", str);
            this.b.setProperty("from_own_channel", Boolean.valueOf(fp.k(ig4.this.b).l(this.a).contains(str)));
            ig4.this.c(this.b);
        }
    }

    /* loaded from: classes4.dex */
    public class b extends fp.j {
        public final /* synthetic */ nf3 b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, nf3 nf3Var, String str2) {
            super(str);
            this.b = nf3Var;
            this.c = str2;
        }

        @Override // o.fp.j
        public void a(String str) {
            this.b.setProperty("md5", str);
            this.b.setProperty("from_own_channel", Boolean.valueOf(fp.k(ig4.this.b).l(this.c).contains(str)));
            ig4.this.c(this.b);
        }
    }

    public ig4(Context context) {
        super(context);
    }

    @Override // o.qu
    public boolean b(nf3 nf3Var) {
        String eventName = nf3Var.getEventName();
        String action = nf3Var.getAction();
        String str = (String) nf3Var.getPropertyMap().get("app_package");
        if (TextUtils.isEmpty((String) nf3Var.getPropertyMap().get("md5")) && ((TextUtils.equals(eventName, "AdTrack") && TextUtils.equals(action, "ad_install")) || ((TextUtils.equals(eventName, "PlayerGuideInstall") && TextUtils.equals(action, "installed_detected")) || ((TextUtils.equals(eventName, "Task") && TextUtils.equals(action, "ok") && !TextUtils.isEmpty(str)) || TextUtils.equals(eventName, "Launch") || ((TextUtils.equals(eventName, "Ad") && TextUtils.equals(action, "ad_install_end")) || (TextUtils.equals(eventName, "Launch") && TextUtils.equals(action, "internal_deep_link_start"))))))) {
            return true;
        }
        return false;
    }

    @Override // o.qu
    public void d(nf3 nf3Var) {
        String eventName = nf3Var.getEventName();
        Map propertyMap = nf3Var.getPropertyMap();
        if (TextUtils.equals(eventName, "AdTrack")) {
            String str = (String) propertyMap.get("ad_pkg_name_url");
            if (TextUtils.isEmpty(str)) {
                str = (String) propertyMap.get(SnapDataMap.KEY_PACKAGE_NAME);
            }
            f(str, nf3Var);
        } else if (TextUtils.equals(eventName, "PlayerGuideInstall")) {
            f((String) propertyMap.get("arg3"), nf3Var);
        } else if (TextUtils.equals(eventName, "Task")) {
            propertyMap.remove("app_package");
            propertyMap.remove("file_path");
            e((String) propertyMap.get("app_package"), (String) propertyMap.get("file_path"), nf3Var);
        } else if (TextUtils.equals(eventName, "Launch")) {
            f((String) propertyMap.get("target_package_name"), nf3Var);
        } else if (TextUtils.equals(eventName, "Ad")) {
            f((String) propertyMap.get("arg3"), nf3Var);
        } else if (TextUtils.equals(eventName, "Launch")) {
            f((String) propertyMap.get("target_package_name"), nf3Var);
        }
    }

    public final void e(String str, String str2, nf3 nf3Var) {
        fp.k(this.b).i(str, new b(str2, nf3Var, str));
    }

    public final void f(String str, nf3 nf3Var) {
        fp.k(this.b).j(new a(str, nf3Var));
    }
}

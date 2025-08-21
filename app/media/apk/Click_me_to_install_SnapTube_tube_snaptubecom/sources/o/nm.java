package o;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.text.TextUtils;
import com.dayuwuxian.clean.notification.CleanNotification;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.ThreadPool;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o.zl;
import snap.clean.boost.fast.security.master.data.AppJunkRule;
import snap.clean.boost.fast.security.master.data.CleanRule;
/* loaded from: classes2.dex */
public class nm implements w83 {
    public static final String a = "nm";

    public static /* synthetic */ void h(Context context, String str, StringBuilder sb) {
        PackageManager packageManager = context.getPackageManager();
        try {
            sb.append(packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 128)));
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void j(String str, Context context, AppJunkRule appJunkRule) {
        if (appJunkRule == null) {
            ProductionEnv.d(a, "app junk rule is null");
            return;
        }
        BigDecimal bigDecimal = new BigDecimal(0);
        ArrayList arrayList = new ArrayList();
        Iterator<CleanRule> it2 = appJunkRule.getRules().iterator();
        int i = 0;
        while (it2.hasNext()) {
            File file = new File(Environment.getExternalStorageDirectory() + it2.next().getPath());
            if (file.length() > 0) {
                arrayList.add(file.getPath());
                bigDecimal = bigDecimal.add(new BigDecimal(di2.F(file)));
                i++;
            }
            String str2 = a;
            ProductionEnv.d(str2, "path:" + file.getPath() + "\tsize:" + file.length());
        }
        if (!arrayList.isEmpty()) {
            ar0.z(bigDecimal, appJunkRule.getApp(), arrayList, str, i, context);
        }
    }

    @Override // o.w83
    public void a(final Context context, final String str) {
        String str2 = a;
        ProductionEnv.d(str2, "detected app uninstalled: " + str);
        AppUtil.j0();
        if (!TextUtils.isEmpty(str) && CleanNotification.UNINSTALL_RESIDUAL.canNotify()) {
            ir0.P("app_uninstalled", str);
            if (GlobalConfig.isNewUninstallNotifyStrategy()) {
                ar0.y(str);
            } else {
                jb1.s(GlobalConfig.getAppContext()).r(str).B(ou6.c()).s(xh.c()).x(new l31() { // from class: o.lm
                    @Override // o.l31
                    public final void accept(Object obj) {
                        nm.j(str, context, (AppJunkRule) obj);
                    }
                }, new l31() { // from class: o.mm
                    @Override // o.l31
                    public final void accept(Object obj) {
                        nm.k((Throwable) obj);
                    }
                });
            }
        }
    }

    @Override // o.w83
    public void b(final Context context, final String str) {
        String str2 = a;
        ProductionEnv.d(str2, "detected app installed: " + str);
        AppUtil.j0();
        if (!CleanNotification.INSTALL_RESIDUAL.canNotify()) {
            return;
        }
        final StringBuilder sb = new StringBuilder();
        ThreadPool.a(new Runnable() { // from class: o.jm
            @Override // java.lang.Runnable
            public final void run() {
                nm.h(context, str, sb);
            }
        });
        new zl(new zl.a() { // from class: o.km
            @Override // o.zl.a
            public final void a(List list) {
                nm.this.i(str, sb, context, list);
            }
        }).execute(new Void[0]);
    }

    public final String g(String str) {
        String[] split = str.split(".");
        if (split.length > 0) {
            return split[split.length - 1];
        }
        return str;
    }

    public final /* synthetic */ void i(String str, StringBuilder sb, Context context, List list) {
        String sb2;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            vw3 vw3Var = (vw3) it2.next();
            if ((!TextUtils.isEmpty(vw3Var.c()) && vw3Var.c().contains(str)) || (!TextUtils.isEmpty(vw3Var.f()) && vw3Var.f().contains(str))) {
                long d = vw3Var.d();
                String g = vw3Var.g();
                if (sb.length() <= 0) {
                    sb2 = g(str);
                } else {
                    sb2 = sb.toString();
                }
                ar0.u(new BigDecimal(d), sb2, g, str, context);
                return;
            }
        }
    }

    public static /* synthetic */ void k(Throwable th) {
    }
}

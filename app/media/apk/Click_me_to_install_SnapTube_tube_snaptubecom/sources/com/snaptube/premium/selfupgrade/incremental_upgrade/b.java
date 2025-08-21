package com.snaptube.premium.selfupgrade.incremental_upgrade;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.ThreadPool;
import java.util.Date;
import o.fb1;
import o.ml3;
import o.mr;
import o.nf3;
import o.ng4;
import o.no5;
import o.uf7;
import o.vv7;
/* loaded from: classes4.dex */
public class b {
    public boolean a;
    public boolean b;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ ml3 a;
        public final /* synthetic */ String b;

        public a(ml3 ml3Var, String str) {
            this.a = ml3Var;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ReportPropertyBuilder.e().setEventName("Upgrade").setAction("full_upgrade_error").setProperty("trigger_campaign", this.a.V).setProperty("trigger_tag", this.a.V).setProperty("previous_upgrade_time", b.d(Config.r1())).setProperty("previous_version_code", Integer.valueOf(Config.s1())).setProperty("config_type", this.a.W()).setProperty("arg3", vv7.Q(GlobalConfig.getAppContext())).setProperty("arg4", this.a.getVersion()).setProperty("config_result", this.a.V()).setProperty("file_size", Long.valueOf((this.a.Y() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)).setProperty("error", this.b).setProperty("upgrade_md5", this.a.v).reportEvent();
        }
    }

    /* renamed from: com.snaptube.premium.selfupgrade.incremental_upgrade.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class RunnableC0435b implements Runnable {
        public final /* synthetic */ UpgradeConfig a;
        public final /* synthetic */ boolean b;

        public RunnableC0435b(UpgradeConfig upgradeConfig, boolean z) {
            this.a = upgradeConfig;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            TaskInfo N0 = TaskInfoDBUtils.N0(com.snaptube.premium.selfupgrade.incremental_upgrade.a.o(this.a, new ml3()).w);
            if (N0 instanceof ml3) {
                ml3 ml3Var = (ml3) N0;
                nf3 eventName = ReportPropertyBuilder.e().setEventName("Upgrade");
                StringBuilder sb = new StringBuilder();
                if (this.b) {
                    str = "show_";
                } else {
                    str = "click_";
                }
                sb.append(str);
                sb.append("about_dialog");
                nf3 property = eventName.setAction(sb.toString()).setProperty("arg2", Boolean.valueOf(this.a.isApkExist())).setProperty("trigger_campaign", ml3Var.V).setProperty("arg3", vv7.Q(GlobalConfig.getAppContext())).setProperty("arg4", b.h(this.a)).setProperty("file_size", Long.valueOf((ml3Var.Y() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)).setProperty("time_cost", Long.valueOf(b.c(ml3Var))).setProperty("download_time", b.d(ml3Var.X())).setProperty("md5", ng4.b(ml3Var.i())).setProperty("card_id", 3002);
                if (!this.b) {
                    property.setProperty("trigger_pos", "upgrade_main_page");
                }
                property.reportEvent();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ UpgradeConfig b;

        public c(String str, UpgradeConfig upgradeConfig) {
            this.a = str;
            this.b = upgradeConfig;
        }

        @Override // java.lang.Runnable
        public void run() {
            ReportPropertyBuilder.e().setEventName("Upgrade").setAction("full_upgrade_start").setProperty("trigger_campaign", this.a).setProperty("trigger_tag", Config.v()).setProperty("previous_upgrade_time", b.d(Config.r1())).setProperty("previous_version_code", Integer.valueOf(Config.s1())).setProperty("config_type", b.g(this.b)).setProperty("arg3", vv7.Q(GlobalConfig.getAppContext())).setProperty("arg4", b.h(this.b)).setProperty("config_result", CheckSelfUpgradeManager.H(this.b)).setProperty("upgrade_md5", b.f(this.b)).reportEvent();
        }
    }

    /* loaded from: classes4.dex */
    public class d implements Runnable {
        public final /* synthetic */ ml3 a;

        public d(ml3 ml3Var) {
            this.a = ml3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ReportPropertyBuilder.e().setEventName("Upgrade").setAction("full_upgrade_begin").setProperty("trigger_campaign", this.a.V).setProperty("trigger_tag", this.a.U()).setProperty("previous_upgrade_time", b.d(Config.r1())).setProperty("previous_version_code", Integer.valueOf(Config.s1())).setProperty("config_type", this.a.W()).setProperty("arg3", vv7.Q(GlobalConfig.getAppContext())).setProperty("arg4", this.a.getVersion()).setProperty("config_result", this.a.V()).setProperty("upgrade_md5", this.a.v).setProperty("arg2", Integer.valueOf(this.a.c)).setProperty("full_url", this.a.w0).setProperty("position_source", this.a.V).setProperty("signature", this.a.v).reportEvent();
        }
    }

    /* loaded from: classes4.dex */
    public class e implements Runnable {
        public final /* synthetic */ ml3 a;

        public e(ml3 ml3Var) {
            this.a = ml3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ReportPropertyBuilder.e().setEventName("Upgrade").setAction("full_upgrade_done").setProperty("trigger_campaign", this.a.V).setProperty("trigger_tag", this.a.U()).setProperty("previous_upgrade_time", b.d(Config.r1())).setProperty("previous_version_code", Integer.valueOf(Config.s1())).setProperty("config_type", this.a.W()).setProperty("arg3", vv7.Q(GlobalConfig.getAppContext())).setProperty("arg4", this.a.getVersion()).setProperty("config_result", this.a.V()).setProperty("file_size", Long.valueOf((this.a.Y() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)).setProperty("time_cost", Long.valueOf(b.c(this.a))).setProperty("upgrade_md5", this.a.v).setProperty("md5", ng4.b(this.a.i())).setProperty("arg2", Integer.valueOf(this.a.c)).setProperty("full_url", this.a.w0).setProperty("position_source", this.a.V).setProperty("signature", this.a.v).reportEvent();
        }
    }

    /* loaded from: classes4.dex */
    public class f implements Runnable {
        public final /* synthetic */ UpgradeConfig a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ boolean d;

        public f(UpgradeConfig upgradeConfig, String str, String str2, boolean z) {
            this.a = upgradeConfig;
            this.b = str;
            this.c = str2;
            this.d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ml3 ml3Var;
            String str;
            String str2;
            String U;
            String W;
            long X;
            TaskInfo N0 = TaskInfoDBUtils.N0(com.snaptube.premium.selfupgrade.incremental_upgrade.a.o(this.a, new ml3()).w);
            if (N0 instanceof ml3) {
                ml3Var = (ml3) N0;
            } else {
                ml3Var = null;
            }
            String str3 = "";
            if (!this.a.canFullUpdate()) {
                str = "";
            } else {
                str = b.f(this.a);
            }
            nf3 eventName = ReportPropertyBuilder.e().setEventName("Upgrade");
            nf3 action = eventName.setAction("show_" + this.b);
            if (ml3Var == null) {
                str2 = this.c;
            } else {
                str2 = ml3Var.V;
            }
            nf3 property = action.setProperty("trigger_campaign", str2);
            if (ml3Var == null) {
                U = Config.v();
            } else {
                U = ml3Var.U();
            }
            nf3 property2 = property.setProperty("trigger_tag", U).setProperty("previous_upgrade_time", b.d(Config.r1())).setProperty("previous_version_code", Integer.valueOf(Config.s1()));
            if (ml3Var == null) {
                W = b.g(this.a);
            } else {
                W = ml3Var.W();
            }
            nf3 property3 = property2.setProperty("config_type", W).setProperty("arg3", vv7.Q(GlobalConfig.getAppContext())).setProperty("arg4", b.h(this.a)).setProperty("config_result", CheckSelfUpgradeManager.H(this.a)).setProperty("file_size", Long.valueOf((b.e(this.a) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)).setProperty("time_cost", Long.valueOf(b.c(ml3Var))).setProperty("is_downloaded", Boolean.valueOf(this.d)).setProperty("scene", this.c);
            if (ml3Var == null) {
                X = 0;
            } else {
                X = ml3Var.X();
            }
            nf3 property4 = property3.setProperty("download_time", b.d(X)).setProperty("upgrade_md5", b.f(this.a));
            if (ml3Var != null) {
                str3 = ml3Var.i();
            }
            property4.setProperty("md5", ng4.b(str3)).setProperty("card_id", 3002).setProperty("signature", str).setProperty("is_not_an_official_version", Boolean.valueOf(uf7.c(PhoenixApplication.y(), true))).reportEvent();
        }
    }

    /* loaded from: classes4.dex */
    public class g implements Runnable {
        public final /* synthetic */ UpgradeConfig a;
        public final /* synthetic */ String b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        public g(UpgradeConfig upgradeConfig, String str, boolean z, String str2, String str3) {
            this.a = upgradeConfig;
            this.b = str;
            this.c = z;
            this.d = str2;
            this.e = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ml3 ml3Var;
            String str;
            String U;
            String W;
            long X;
            String i;
            TaskInfo N0 = TaskInfoDBUtils.N0(com.snaptube.premium.selfupgrade.incremental_upgrade.a.o(this.a, new ml3()).w);
            if (N0 instanceof ml3) {
                ml3Var = (ml3) N0;
            } else {
                ml3Var = null;
            }
            String str2 = "click_" + this.b;
            if (!this.c) {
                str2 = "click_upgrade_page_not_now";
            }
            nf3 action = ReportPropertyBuilder.e().setEventName("Upgrade").setAction(str2);
            if (ml3Var == null) {
                str = this.d;
            } else {
                str = ml3Var.V;
            }
            nf3 property = action.setProperty("trigger_campaign", str);
            if (ml3Var == null) {
                U = Config.v();
            } else {
                U = ml3Var.U();
            }
            nf3 property2 = property.setProperty("trigger_tag", U).setProperty("previous_upgrade_time", b.d(Config.r1())).setProperty("previous_version_code", Integer.valueOf(Config.s1()));
            if (ml3Var == null) {
                W = b.g(this.a);
            } else {
                W = ml3Var.W();
            }
            nf3 property3 = property2.setProperty("config_type", W).setProperty("arg3", vv7.Q(GlobalConfig.getAppContext())).setProperty("arg4", b.h(this.a)).setProperty("config_result", CheckSelfUpgradeManager.H(this.a)).setProperty("file_size", Long.valueOf((b.e(this.a) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)).setProperty("time_cost", Long.valueOf(b.c(ml3Var))).setProperty("is_downloaded", Boolean.valueOf(this.a.isApkExist())).setProperty("scene", this.d);
            if (ml3Var == null) {
                X = 0;
            } else {
                X = ml3Var.X();
            }
            nf3 property4 = property3.setProperty("download_time", b.d(X)).setProperty("trigger_pos", this.e).setProperty("upgrade_md5", b.f(this.a));
            if (ml3Var == null) {
                i = "";
            } else {
                i = ml3Var.i();
            }
            property4.setProperty("md5", ng4.b(i)).reportEvent();
        }
    }

    /* loaded from: classes4.dex */
    public class h implements Runnable {
        public final /* synthetic */ ml3 a;
        public final /* synthetic */ UpgradeConfig b;

        public h(ml3 ml3Var, UpgradeConfig upgradeConfig) {
            this.a = ml3Var;
            this.b = upgradeConfig;
        }

        @Override // java.lang.Runnable
        public void run() {
            String b = ng4.b(this.a.i());
            String f = b.f(this.b);
            ReportPropertyBuilder.e().setEventName("Upgrade").setAction("upgrade_install").setProperty("trigger_campaign", this.a.V).setProperty("trigger_tag", this.a.U()).setProperty("previous_upgrade_time", b.d(Config.r1())).setProperty("previous_version_code", Integer.valueOf(Config.s1())).setProperty("config_type", this.a.W()).setProperty("arg3", vv7.Q(GlobalConfig.getAppContext())).setProperty("arg4", this.a.getVersion()).setProperty("config_result", this.a.V()).setProperty("file_size", Long.valueOf((this.a.Y() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)).setProperty("time_cost", Long.valueOf(b.c(this.a))).setProperty("is_downloaded", Boolean.valueOf(this.b.isApkExist())).setProperty("scene", this.a.Z()).setProperty("download_time", b.d(this.a.X())).setProperty("trigger_pos", this.a.b0()).setProperty("upgrade_md5", f).setProperty("md5", b).setProperty("is_md5_correct", Boolean.valueOf(b.equals(f))).reportEvent();
            Config.q6(this.a.w);
        }
    }

    /* loaded from: classes4.dex */
    public class i implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            TaskInfo N0 = TaskInfoDBUtils.N0(Config.t1());
            if (N0 instanceof ml3) {
                ml3 ml3Var = (ml3) N0;
                ReportPropertyBuilder.e().setEventName("Upgrade").setAction("upgrade_from").setProperty("trigger_campaign", ml3Var.V).setProperty("trigger_tag", ml3Var.U()).setProperty("previous_upgrade_time", b.d(Config.r1())).setProperty("previous_version_code", Integer.valueOf(Config.s1())).setProperty("config_type", ml3Var.W()).setProperty("arg3", ml3Var.t0).setProperty("arg4", ml3Var.getVersion()).setProperty("config_result", ml3Var.V()).setProperty("file_size", Long.valueOf((ml3Var.Y() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)).setProperty("time_cost", Long.valueOf(b.c(ml3Var))).setProperty("is_downloaded", Boolean.TRUE).setProperty("scene", ml3Var.b0()).setProperty("download_time", b.d(ml3Var.X())).setProperty("trigger_pos", ml3Var.b0()).setProperty("upgrade_md5", ml3Var.v).setProperty("md5", ng4.b(ml3Var.i())).reportEvent();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class j implements Runnable {
        public final /* synthetic */ UpgradeConfig a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public j(UpgradeConfig upgradeConfig, String str, String str2) {
            this.a = upgradeConfig;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ml3 ml3Var;
            String str;
            String U;
            String W;
            long X;
            String i;
            TaskInfo N0 = TaskInfoDBUtils.N0(com.snaptube.premium.selfupgrade.incremental_upgrade.a.o(this.a, new ml3()).w);
            if (N0 instanceof ml3) {
                ml3Var = (ml3) N0;
            } else {
                ml3Var = null;
            }
            nf3 action = ReportPropertyBuilder.e().setEventName("Upgrade").setAction(this.b);
            if (ml3Var == null) {
                str = this.c;
            } else {
                str = ml3Var.V;
            }
            nf3 property = action.setProperty("trigger_campaign", str);
            if (ml3Var == null) {
                U = Config.v();
            } else {
                U = ml3Var.U();
            }
            nf3 property2 = property.setProperty("trigger_tag", U).setProperty("previous_upgrade_time", b.d(Config.r1())).setProperty("previous_version_code", Integer.valueOf(Config.s1()));
            if (ml3Var == null) {
                W = b.g(this.a);
            } else {
                W = ml3Var.W();
            }
            nf3 property3 = property2.setProperty("config_type", W).setProperty("arg3", vv7.Q(GlobalConfig.getAppContext())).setProperty("arg4", b.h(this.a)).setProperty("config_result", CheckSelfUpgradeManager.H(this.a)).setProperty("file_size", Long.valueOf((b.e(this.a) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)).setProperty("time_cost", Long.valueOf(b.c(ml3Var))).setProperty("is_downloaded", Boolean.TRUE).setProperty("scene", this.c);
            if (ml3Var == null) {
                X = 0;
            } else {
                X = ml3Var.X();
            }
            nf3 property4 = property3.setProperty("download_time", b.d(X)).setProperty("upgrade_md5", b.f(this.a));
            if (ml3Var == null) {
                i = "";
            } else {
                i = ml3Var.i();
            }
            property4.setProperty("md5", ng4.b(i)).reportEvent();
        }
    }

    /* loaded from: classes4.dex */
    public interface k {
        void R0(b bVar);
    }

    public b(Context context) {
        ((k) fb1.a(context)).R0(this);
    }

    public static long c(ml3 ml3Var) {
        if (ml3Var == null) {
            return 0L;
        }
        return (ml3Var.X() / 1000) - ml3Var.m;
    }

    public static String d(long j2) {
        return mr.a().format((Date) new java.sql.Date(j2));
    }

    public static long e(UpgradeConfig upgradeConfig) {
        if (upgradeConfig != null) {
            return upgradeConfig.getFullFileSize();
        }
        return 0L;
    }

    public static String f(UpgradeConfig upgradeConfig) {
        if (upgradeConfig != null) {
            return upgradeConfig.getFullMd5();
        }
        return "";
    }

    public static String g(UpgradeConfig upgradeConfig) {
        if (upgradeConfig != null) {
            if (upgradeConfig.getPriority() == UpgradeConfig.UpdatePriority.STRONG) {
                return upgradeConfig.getPriority().name() + "-" + upgradeConfig.isStrictForceUpdate();
            }
            return upgradeConfig.getPriority().name();
        }
        return "";
    }

    public static String h(UpgradeConfig upgradeConfig) {
        if (upgradeConfig != null) {
            return upgradeConfig.getVersion();
        }
        return "";
    }

    public static void i(String str, String str2) {
        ReportPropertyBuilder.e().setEventName("Upgrade").setAction("check_config").setProperty("config_type", str).setProperty("previous_upgrade_time", d(Config.r1())).setProperty("previous_version_code", Integer.valueOf(Config.s1())).setProperty("trigger_tag", str2).reportEvent();
    }

    public static void j(String str, UpgradeConfig upgradeConfig, String str2) {
        Config.o5(str2);
        nf3 property = ReportPropertyBuilder.e().setEventName("Upgrade").setAction("check_config_result").setProperty("previous_upgrade_time", d(Config.r1())).setProperty("previous_version_code", Integer.valueOf(Config.s1())).setProperty("trigger_tag", str2).setProperty("config_result", str);
        if ("CanFullUpgrade".equals(str) || "CanPathUpgrade".equals(str)) {
            property.setProperty("config_type", g(upgradeConfig)).setProperty("arg3", vv7.Q(GlobalConfig.getAppContext())).setProperty("arg4", h(upgradeConfig)).setProperty("upgrade_md5", f(upgradeConfig));
        }
        property.reportEvent();
    }

    public static void k(UpgradeConfig upgradeConfig, String str, boolean z, String str2, String str3) {
        if (upgradeConfig == null) {
            return;
        }
        ThreadPool.a(new g(upgradeConfig, str, z, str2, str3));
    }

    public static void l(ml3 ml3Var, String str) {
        if (ml3Var == null) {
            return;
        }
        ThreadPool.a(new a(ml3Var, str));
    }

    public static void m(String str, UpgradeConfig upgradeConfig, String str2) {
        if (upgradeConfig == null) {
            return;
        }
        ThreadPool.a(new j(upgradeConfig, str, str2));
    }

    public static void q(UpgradeConfig upgradeConfig, String str) {
        ThreadPool.a(new c(str, upgradeConfig));
    }

    public static void r(boolean z, String str) {
        ReportPropertyBuilder.e().setEventName("Upgrade").setAction("upgrade_install").setProperty("config_type", Boolean.valueOf(z)).setProperty("install_apk_from", str).setProperty("can_write_external_storage", Boolean.valueOf(no5.c())).reportEvent();
    }

    public static void s(ml3 ml3Var, UpgradeConfig upgradeConfig) {
        if (upgradeConfig != null && ml3Var != null) {
            ThreadPool.a(new h(ml3Var, upgradeConfig));
        }
    }

    public static void t() {
        ReportPropertyBuilder.e().setEventName("Upgrade").setAction("show_new_version_tips").reportEvent();
    }

    public static void u(UpgradeConfig upgradeConfig, boolean z) {
        if (upgradeConfig == null) {
            return;
        }
        ThreadPool.a(new RunnableC0435b(upgradeConfig, z));
    }

    public static void v() {
        ReportPropertyBuilder.e().setEventName("Upgrade").setAction("show_second_dialog").reportEvent();
    }

    public static void w(boolean z) {
        ReportPropertyBuilder.e().setEventName("Upgrade").setAction("click_second_dialog").setProperty("arg1", Boolean.valueOf(z)).reportEvent();
    }

    public static void x(UpgradeConfig upgradeConfig, String str, boolean z, String str2) {
        if (upgradeConfig == null) {
            return;
        }
        ThreadPool.a(new f(upgradeConfig, str, str2, z));
    }

    public static void y() {
        int A1 = Config.A1();
        int P = vv7.P(PhoenixApplication.y());
        if (A1 == 0) {
            Config.s6(P);
        } else if (A1 == P) {
        } else {
            Config.s6(P);
            Config.o6(System.currentTimeMillis());
            Config.p6(A1);
            CheckSelfUpgradeManager.X(0L);
            ThreadPool.a(new i());
        }
    }

    public void n(ml3 ml3Var) {
        if (ml3Var == null) {
            l(new ml3(), "info == null");
        } else if (this.b) {
        } else {
            ThreadPool.a(new e(ml3Var));
            this.b = true;
        }
    }

    public void o(ml3 ml3Var) {
        if (ml3Var == null) {
            ml3Var = new ml3();
        }
        ml3Var.z0 = 0L;
        l(ml3Var, "task info is null or status is not finish or filepath is null or download file not exist");
        this.a = true;
    }

    public void p(ml3 ml3Var) {
        if (ml3Var == null) {
            l(new ml3(), "info == null");
            return;
        }
        this.b = false;
        ml3Var.z0 = System.currentTimeMillis();
        ThreadPool.a(new d(ml3Var));
    }
}

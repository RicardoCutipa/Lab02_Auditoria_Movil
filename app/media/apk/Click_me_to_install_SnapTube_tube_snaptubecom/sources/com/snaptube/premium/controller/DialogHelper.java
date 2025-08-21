package com.snaptube.premium.controller;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Environment;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.controller.DialogHelper;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.view.b;
import com.wandoujia.base.view.c;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import o.cr3;
import o.dd8;
import o.di2;
import o.eb8;
import o.fm;
import o.i56;
import o.ih3;
import o.je2;
import o.nf1;
import o.nf3;
import o.rm;
import o.sq5;
import o.ta4;
import o.tg8;
import o.tt0;
import o.tu2;
import o.vu2;
import o.vv7;
import o.wq7;
import o.x77;
import o.zp7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class DialogHelper {
    public static final Companion a = new Companion(null);

    /* loaded from: classes4.dex */
    public static final class Companion {

        /* loaded from: classes4.dex */
        public static final class a implements sq5.b {
            public final /* synthetic */ String a;
            public final /* synthetic */ long b;
            public final /* synthetic */ Context c;

            public a(String str, long j, Context context) {
                this.a = str;
                this.b = j;
                this.c = context;
            }

            @Override // o.sq5.b
            public void a(View view, sq5 sq5Var) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                cr3.f(sq5Var, "dialog");
                Companion companion = DialogHelper.a;
                companion.k("click_no_space_clean_junk_popup_clean", "junk_available", this.a, this.b);
                companion.j(this.c);
            }

            @Override // o.sq5.b
            public void b(View view, sq5 sq5Var) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                cr3.f(sq5Var, "dialog");
            }

            @Override // o.sq5.b
            public void c(sq5 sq5Var) {
                cr3.f(sq5Var, "dialog");
            }
        }

        /* loaded from: classes4.dex */
        public static final class b implements sq5.b {
            public final /* synthetic */ Context a;

            public b(Context context) {
                this.a = context;
            }

            @Override // o.sq5.b
            public void a(View view, sq5 sq5Var) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                cr3.f(sq5Var, "dialog");
                x77.r0(this.a, "like_us_popup", "expo", "", false);
            }

            @Override // o.sq5.b
            public void b(View view, sq5 sq5Var) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                cr3.f(sq5Var, "dialog");
            }

            @Override // o.sq5.b
            public void c(sq5 sq5Var) {
                cr3.f(sq5Var, "dialog");
            }
        }

        /* loaded from: classes4.dex */
        public static final class c implements sq5.b {
            public final /* synthetic */ String a;
            public final /* synthetic */ long b;
            public final /* synthetic */ Context c;

            public c(String str, long j, Context context) {
                this.a = str;
                this.b = j;
                this.c = context;
            }

            @Override // o.sq5.b
            public void a(View view, sq5 sq5Var) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                cr3.f(sq5Var, "dialog");
                Companion companion = DialogHelper.a;
                companion.k("click_no_space_clean_junk_popup_clean", "no_enough_space", this.a, this.b);
                companion.j(this.c);
            }

            @Override // o.sq5.b
            public void b(View view, sq5 sq5Var) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                cr3.f(sq5Var, "dialog");
            }

            @Override // o.sq5.b
            public void c(sq5 sq5Var) {
                cr3.f(sq5Var, "dialog");
            }
        }

        /* loaded from: classes4.dex */
        public static final class d implements sq5.b {
            public final /* synthetic */ Context a;

            public d(Context context) {
                this.a = context;
            }

            @Override // o.sq5.b
            public void a(View view, sq5 sq5Var) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                cr3.f(sq5Var, "dialog");
                NavigationManager.k1(this.a, "download_format_extract_fail");
            }

            @Override // o.sq5.b
            public void b(View view, sq5 sq5Var) {
                sq5.b.a.b(this, view, sq5Var);
            }

            @Override // o.sq5.b
            public void c(sq5 sq5Var) {
                sq5.b.a.a(this, sq5Var);
            }
        }

        public Companion() {
        }

        public static final void m(StringBuilder sb, DialogInterface dialogInterface, int i) {
            cr3.f(sb, "$stringBuilder");
            String sb2 = sb.toString();
            cr3.e(sb2, "stringBuilder.toString()");
            tt0.a(sb2);
        }

        public static final void o(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }

        public static /* synthetic */ Dialog s(Companion companion, Context context, String str, int i, boolean z, tu2 tu2Var, tu2 tu2Var2, boolean z2, String str2, int i2, Object obj) {
            int i3;
            boolean z3;
            tu2 tu2Var3;
            tu2 tu2Var4;
            if ((i2 & 4) != 0) {
                i3 = R.string.check_video;
            } else {
                i3 = i;
            }
            if ((i2 & 8) != 0) {
                z3 = true;
            } else {
                z3 = z;
            }
            if ((i2 & 16) != 0) {
                tu2Var3 = null;
            } else {
                tu2Var3 = tu2Var;
            }
            if ((i2 & 32) != 0) {
                tu2Var4 = null;
            } else {
                tu2Var4 = tu2Var2;
            }
            return companion.r(context, str, i3, z3, tu2Var3, tu2Var4, z2, str2);
        }

        public final void e(nf3 nf3Var) {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null && externalStorageDirectory.exists()) {
                long x = di2.x(externalStorageDirectory.getAbsolutePath());
                nf3Var.setProperty("internal_total_storage_size", Long.valueOf(di2.b(x))).setProperty("used_internal_storage_size", Long.valueOf(di2.b(x - di2.y(externalStorageDirectory.getAbsolutePath()))));
            }
        }

        public final Dialog f(Context context, long j, String str) {
            if (context == null) {
                return null;
            }
            zp7 zp7Var = zp7.a;
            String string = context.getString(R.string.clean_description_v1);
            cr3.e(string, "context.getString(com.wa…ing.clean_description_v1)");
            String format = String.format(string, Arrays.copyOf(new Object[]{rm.q(j, 2)}, 1));
            cr3.e(format, "format(...)");
            k("no_space_clean_junk_popup", "junk_available", str, j);
            return sq5.a.f654o.a(context).t(R.drawable.pic_clean).F(format).C(R.string.clean_description_v2).A(R.string.clean_setting_clean).e(new a(str, j, context)).b();
        }

        public final Dialog g(Context context, int i) {
            if (context == null) {
                return null;
            }
            sq5.a z = sq5.a.f654o.a(context).z(ContextCompat.getDrawable(context, R.drawable.pic_share));
            zp7 zp7Var = zp7.a;
            String string = context.getString(R.string.share_snaptube_dialog_title);
            cr3.e(string, "context.getString(com.wa…re_snaptube_dialog_title)");
            String format = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            cr3.e(format, "format(...)");
            return z.F(format).D(context.getString(R.string.share_snaptube_dialog_subtitle)).B(context.getString(R.string.share_snaptube_dialog_button)).e(new b(context)).b();
        }

        public final Dialog h(Context context, long j, String str) {
            String string;
            if (context == null) {
                return null;
            }
            if (j > 0) {
                zp7 zp7Var = zp7.a;
                String string2 = context.getString(R.string.clean_description_v1);
                cr3.e(string2, "context.getString(com.wa…ing.clean_description_v1)");
                string = String.format(string2, Arrays.copyOf(new Object[]{rm.q(j, 2)}, 1));
                cr3.e(string, "format(...)");
            } else {
                string = context.getString(R.string.clean_description_v2);
                cr3.e(string, "{\n        context.getStr…n_description_v2)\n      }");
            }
            k("no_space_clean_junk_popup", "no_enough_space", str, j);
            return sq5.a.f654o.a(context).t(R.drawable.pic_clean_warn).E(R.string.clean_title).D(string).A(R.string.clean_setting_clean).e(new c(str, j, context)).b();
        }

        public final String i(Context context) {
            ih3.b c2 = tg8.a(context).c();
            if (c2 != null) {
                return c2.getUserId();
            }
            return null;
        }

        public final void j(Context context) {
            NavigationManager.F0(context, "dialog");
        }

        public final void k(String str, String str2, String str3, long j) {
            nf3 e = ReportPropertyBuilder.e();
            e.setEventName("Clean");
            e.setAction(str);
            e.setProperty("cause", str2);
            e.setProperty("position_source", str3);
            Companion companion = DialogHelper.a;
            cr3.e(e, "this");
            companion.e(e);
            e.setProperty("total_scan_size", Long.valueOf(di2.b(j)));
            e.reportEvent();
        }

        public final void l(Context context) {
            cr3.f(context, "context");
            c.e eVar = new c.e(context);
            eVar.n("恭喜你，中得一颗彩蛋!!!");
            final StringBuilder sb = new StringBuilder();
            sb.append("UDID: ");
            sb.append(eb8.g(context));
            sb.append("\n");
            sb.append("UID: ");
            sb.append(i(context));
            sb.append("\n");
            sb.append("手机制造商: ");
            sb.append(Build.MANUFACTURER);
            sb.append("\n");
            sb.append("手机品牌: ");
            sb.append(Build.BRAND);
            sb.append("\n");
            sb.append("手机型号: ");
            sb.append(Build.MODEL);
            sb.append("\n");
            sb.append("安卓版本: ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append("\n");
            sb.append("Application Id: ");
            sb.append("com.snaptube.premium");
            sb.append("\n");
            sb.append("版本: ");
            sb.append(vv7.Q(context));
            sb.append(".");
            sb.append(vv7.P(context));
            sb.append("\n");
            sb.append("初始渠道: ");
            sb.append(Config.T());
            sb.append("\n");
            sb.append("渠道: ");
            sb.append(Config.u0());
            sb.append("\n");
            sb.append("插件版本: ");
            sb.append("\n");
            String pluginCurrentVersions = PluginId.getPluginCurrentVersions();
            cr3.e(pluginCurrentVersions, "getPluginCurrentVersions()");
            sb.append(wq7.F(pluginCurrentVersions, '|', '\n', false, 4, null));
            sb.append("FCM TokenID: ");
            sb.append(GlobalConfig.getFcmToken());
            sb.append("\n");
            sb.append("GMS Available: ");
            sb.append(je2.a(context));
            sb.append("\n");
            sb.append("Random Id: ");
            sb.append(Config.q4());
            sb.append("\n");
            sb.append("shine enable: ");
            sb.append(Config.s3());
            sb.append("\n");
            sb.append("region : ");
            sb.append(i56.c(context));
            sb.append("\n");
            sb.append("RandomId: ");
            sb.append(Config.x1());
            sb.append("\n");
            sb.append("ApkComment: ");
            sb.append(fm.d(context));
            eVar.g(sb.toString()).l("复制到剪贴板", new DialogInterface.OnClickListener() { // from class: o.bm1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DialogHelper.Companion.m(sb, dialogInterface, i);
                }
            }).i("取消", null).p();
        }

        public final void n(Context context, DialogInterface.OnClickListener onClickListener) {
            cr3.f(context, "context");
            cr3.f(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            c.e g = new b.a(context).g(context.getString(R.string.download_task_again));
            String string = context.getString(R.string.cancel);
            cr3.e(string, "context.getString(com.wa…jia.base.R.string.cancel)");
            Locale locale = Locale.getDefault();
            cr3.e(locale, "getDefault()");
            String upperCase = string.toUpperCase(locale);
            cr3.e(upperCase, "toUpperCase(...)");
            c.e i = g.i(upperCase, new DialogInterface.OnClickListener() { // from class: o.am1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    DialogHelper.Companion.o(dialogInterface, i2);
                }
            });
            String string2 = context.getString(R.string.download);
            cr3.e(string2, "context.getString(com.wa…a.base.R.string.download)");
            Locale locale2 = Locale.getDefault();
            cr3.e(locale2, "getDefault()");
            String upperCase2 = string2.toUpperCase(locale2);
            cr3.e(upperCase2, "toUpperCase(...)");
            i.l(upperCase2, onClickListener).c(false).e(true).p();
        }

        public final void p(Context context, String str) {
            cr3.f(context, "context");
            cr3.f(str, "title");
            sq5.a.f654o.a(context).t(R.drawable.pic_youtube).F(str).A(R.string.ok).b().show();
        }

        public final void q(Context context, String str) {
            cr3.f(context, "context");
            cr3.f(str, "title");
            sq5.a.f654o.a(context).t(R.drawable.pic_youtube).F(str).A(R.string.youtube_sign_in).e(new d(context)).b().show();
        }

        public final Dialog r(final Context context, final String str, int i, final boolean z, final tu2 tu2Var, final tu2 tu2Var2, final boolean z2, final String str2) {
            int i2;
            cr3.f(context, "context");
            sq5.a a2 = sq5.a.f654o.a(context);
            if (z2) {
                i2 = R.string.sign_in_expired_tip;
            } else {
                i2 = R.string.sign_in_required_tip;
            }
            sq5 b2 = a2.E(i2).t(R.drawable.pic_youtube).A(R.string.youtube_sign_in).w(i).c(z).e(new sq5.b() { // from class: com.snaptube.premium.controller.DialogHelper$Companion$showYtbYtbUnauthorizedLogin$dialog$1
                @Override // o.sq5.b
                public void a(View view, sq5 sq5Var) {
                    cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                    cr3.f(sq5Var, "dialog");
                    NavigationManager.l1(context, "");
                    tu2 tu2Var3 = tu2Var;
                    if (tu2Var3 != null) {
                        tu2Var3.invoke();
                    }
                    if (!z) {
                        sq5Var.dismiss();
                    }
                    final boolean z3 = z2;
                    ta4.a(new vu2() { // from class: com.snaptube.premium.controller.DialogHelper$Companion$showYtbYtbUnauthorizedLogin$dialog$1$onClickPositive$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // o.vu2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((nf3) obj);
                            return dd8.a;
                        }

                        public final void invoke(@NotNull nf3 nf3Var) {
                            cr3.f(nf3Var, "$this$reportEvent");
                            nf3Var.setEventName("Click");
                            nf3Var.setAction(z3 ? "click_401expired_popup_sign_in" : "click_401login_popup_sign_in");
                        }
                    });
                }

                @Override // o.sq5.b
                public void b(View view, sq5 sq5Var) {
                    cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                    cr3.f(sq5Var, "dialog");
                    String str3 = str;
                    if (str3 != null) {
                        NavigationManager.n1(context, str3, "", false, "", "", true);
                    }
                    tu2 tu2Var3 = tu2Var2;
                    if (tu2Var3 != null) {
                        tu2Var3.invoke();
                    }
                    if (!z) {
                        sq5Var.dismiss();
                    }
                    final boolean z3 = z2;
                    ta4.a(new vu2() { // from class: com.snaptube.premium.controller.DialogHelper$Companion$showYtbYtbUnauthorizedLogin$dialog$1$onClickNegative$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // o.vu2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((nf3) obj);
                            return dd8.a;
                        }

                        public final void invoke(@NotNull nf3 nf3Var) {
                            cr3.f(nf3Var, "$this$reportEvent");
                            nf3Var.setEventName("Click");
                            nf3Var.setAction(z3 ? "click_401expired_popup_check" : "click_401login_popup_check");
                        }
                    });
                }

                @Override // o.sq5.b
                public void c(sq5 sq5Var) {
                    sq5.b.a.a(this, sq5Var);
                }
            }).b();
            b2.show();
            ta4.a(new vu2() { // from class: com.snaptube.premium.controller.DialogHelper$Companion$showYtbYtbUnauthorizedLogin$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((nf3) obj);
                    return dd8.a;
                }

                public final void invoke(@NotNull nf3 nf3Var) {
                    cr3.f(nf3Var, "$this$reportEvent");
                    nf3Var.setEventName("Exposure");
                    nf3Var.setAction(z2 ? "ytb_401expired_popup" : "ytb_401login_popup");
                    nf3Var.setProperty("from", str2);
                }
            });
            return b2;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    public static final void a(Context context, DialogInterface.OnClickListener onClickListener) {
        a.n(context, onClickListener);
    }

    public static final Dialog b(Context context, String str, int i, boolean z, tu2 tu2Var, tu2 tu2Var2, boolean z2, String str2) {
        return a.r(context, str, i, z, tu2Var, tu2Var2, z2, str2);
    }
}

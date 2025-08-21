package com.snaptube.premium.notification;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.BatteryCleanActivity;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.activity.OuterScanActivity;
import com.snaptube.premium.activity.PhoneBoostActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.ac5;
import o.ai;
import o.as7;
import o.ca8;
import o.co1;
import o.cp;
import o.cr3;
import o.d61;
import o.dd8;
import o.f46;
import o.go3;
import o.jb1;
import o.kv2;
import o.l31;
import o.lp2;
import o.nd5;
import o.nf1;
import o.nf3;
import o.nn1;
import o.no5;
import o.o58;
import o.ou6;
import o.rm;
import o.v45;
import o.vc5;
import o.vu2;
import o.w3;
import o.xd0;
import o.xh;
import o.xj7;
import o.xp0;
import o.yn5;
import o.zb5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class NotificationToolBarHelper {
    public static co1 b;
    public static NotificationCompat.e c;
    public static long d;
    public static boolean e;
    public static b f;
    public static volatile boolean h;
    public static final Companion a = new Companion(null);
    public static AtomicReference g = new AtomicReference(new LinkedHashSet());

    /* loaded from: classes4.dex */
    public static final class Companion {
        public Companion() {
        }

        public static final Boolean S() {
            return Boolean.valueOf(ac5.k(GlobalConfig.getAppContext()));
        }

        public static final nd5 T(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            return (nd5) vu2Var.invoke(obj);
        }

        public static final void U(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            vu2Var.invoke(obj);
        }

        public static final void V(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            vu2Var.invoke(obj);
        }

        public static /* synthetic */ void Y(Companion companion, Context context, boolean z, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            companion.X(context, z);
        }

        public static final Boolean Z() {
            return Boolean.valueOf(ac5.k(GlobalConfig.getAppContext()));
        }

        public static final nd5 a0(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            return (nd5) vu2Var.invoke(obj);
        }

        public static final void b0(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            vu2Var.invoke(obj);
        }

        public static final void c0(vu2 vu2Var, Object obj) {
            cr3.f(vu2Var, "$tmp0");
            vu2Var.invoke(obj);
        }

        public static /* synthetic */ void s(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            companion.r(z);
        }

        public final Notification A(Context context, RemoteViews remoteViews) {
            cr3.f(context, "context");
            cr3.f(remoteViews, "remoteViews");
            ArrayList arrayList = new ArrayList();
            String string = context.getString(R.string.clean_setting_clean);
            cr3.e(string, "context.getString(com.wa…ring.clean_setting_clean)");
            arrayList.add(new zb5("clean_junk", string, 1));
            String string2 = context.getString(R.string.clean_home_ram_boost);
            cr3.e(string2, "context.getString(com.wa…ing.clean_home_ram_boost)");
            arrayList.add(new zb5("clean_boost", string2, 1));
            String string3 = context.getString(R.string.battery);
            cr3.e(string3, "context.getString(com.wa…ia.base.R.string.battery)");
            arrayList.add(new zb5("clean_battery_saver", string3, 1));
            RemoteViews F = F(remoteViews, context, arrayList, 0L);
            if (F != null) {
                return NotificationToolBarHelper.a.D(context, F);
            }
            return null;
        }

        public final PendingIntent B(Context context) {
            Intent intent = new Intent(context, NotificationToolBarReceiver.class);
            intent.setAction("phoenix.intent.action.CLOSE_TOOLBAR");
            intent.putExtra("from", "form_toolbar");
            intent.putExtra("target_path", "/setting_notification");
            intent.putExtra("key_toolbar_setting_start_from", 2);
            intent.putExtra("app_start_pos", "toolbar");
            intent.putExtra("app_start_pos_new", "toolbar_close");
            xj7.a.d(intent);
            Context applicationContext = context.getApplicationContext();
            cr3.e(applicationContext, "context.applicationContext");
            return yn5.g(applicationContext, new Random().nextInt(100), intent, 134217728);
        }

        public final PendingIntent C(Context context) {
            Intent intent = new Intent(context, ExploreActivity.class);
            intent.setAction("phoenix.intent.action.BLANK_TOOLBAR");
            intent.putExtra("from", "form_toolbar");
            intent.putExtra("app_start_pos", "toolbar");
            intent.putExtra("app_start_pos_new", "toolbar_blank");
            intent.addFlags(335544320);
            xj7.a.d(intent);
            return yn5.d(context, new Random().nextInt(100), intent, 268435456);
        }

        public final Notification D(Context context, RemoteViews remoteViews) {
            cr3.f(context, "context");
            cr3.f(remoteViews, "remoteViews");
            Context applicationContext = context.getApplicationContext();
            cr3.e(applicationContext, "context.applicationContext");
            NotificationToolBarHelper.e = v45.o(applicationContext);
            NotificationCompat.e eVar = NotificationToolBarHelper.c;
            if (eVar == null) {
                NotificationToolBarHelper.c = STNotification.TOOLS_BAR.builderWithIcon().M(-1).r(remoteViews).n(NotificationToolBarHelper.a.C(context)).B(true);
                NotificationCompat.e eVar2 = NotificationToolBarHelper.c;
                if (eVar2 != null) {
                    if (ai.d()) {
                        eVar2.q(remoteViews);
                    }
                    if (GlobalConfig.isSetGroupForToolbarEnable()) {
                        eVar2.w(context.getResources().getString(R.string.tools_bar_tittle));
                    }
                }
            } else {
                eVar.F(R.drawable.ic_stat_snaptube).k(ContextCompat.getColor(GlobalConfig.getAppContext(), R.color.lib_orange70));
                eVar.r(remoteViews);
                if (ai.d()) {
                    eVar.q(remoteViews);
                }
                com.snaptube.premium.notification.a aVar = com.snaptube.premium.notification.a.a;
                Notification c = eVar.c();
                cr3.e(c, "it.build()");
                aVar.d(10216, c);
            }
            NotificationCompat.e eVar3 = NotificationToolBarHelper.c;
            if (eVar3 != null) {
                return eVar3.c();
            }
            return null;
        }

        public final void E(Context context, RemoteViews remoteViews, zb5 zb5Var, long j, boolean z) {
            int i;
            int i2;
            int i3;
            Triple triple = new Triple(0, 0, 0);
            String b = zb5Var.b();
            int hashCode = b.hashCode();
            if (hashCode != -847610754) {
                if (hashCode != -513695187) {
                    if (hashCode == -77244819 && b.equals("clean_battery_saver")) {
                        remoteViews.setOnClickPendingIntent(R.id.my_files_container, w(context, "phoenix.intent.action.BATTERY_SAVER_TOOLBAR", zb5Var));
                        triple = new Triple(Integer.valueOf((int) R.id.file_notify_img), Integer.valueOf((int) R.id.file_notify_txt), Integer.valueOf((int) R.drawable.ic_battery_saveer_notification));
                    }
                } else if (b.equals("clean_boost")) {
                    remoteViews.setOnClickPendingIntent(R.id.boost_container, x(context, "phoenix.intent.action.BOOST_TOOLBAR", zb5Var));
                    triple = new Triple(Integer.valueOf((int) R.id.boost_notify_img), Integer.valueOf((int) R.id.boost_notify_txt), Integer.valueOf((int) R.drawable.ic_notification_boost));
                }
            } else if (b.equals("clean_junk")) {
                remoteViews.setOnClickPendingIntent(R.id.clean_container, y(context, "phoenix.intent.action.CLEAN_TOOLBAR", j, zb5Var));
                triple = new Triple(Integer.valueOf((int) R.id.clean_notify_img), Integer.valueOf((int) R.id.clean_notify_txt), Integer.valueOf((int) R.drawable.ic_notification_normal_clean));
            }
            if (((Number) triple.getFirst()).intValue() != 0 && ((Number) triple.getSecond()).intValue() != 0 && ((Number) triple.getThird()).intValue() != 0) {
                remoteViews.setImageViewResource(((Number) triple.getFirst()).intValue(), ((Number) triple.getThird()).intValue());
                if (z) {
                    i = R.color.lib_red60;
                } else {
                    i = R.color.lib_red40;
                }
                int color = ContextCompat.getColor(context, i);
                if (z) {
                    i2 = R.color.lib_gray100;
                } else {
                    i2 = R.color.lib_gray10;
                }
                int color2 = ContextCompat.getColor(context, i2);
                int intValue = ((Number) triple.getFirst()).intValue();
                if (zb5Var.a() == 3) {
                    i3 = color;
                } else {
                    i3 = color2;
                }
                O(remoteViews, intValue, i3);
                int intValue2 = ((Number) triple.getSecond()).intValue();
                if (zb5Var.a() != 3) {
                    color = color2;
                }
                P(remoteViews, intValue2, color);
                remoteViews.setTextViewText(((Number) triple.getSecond()).intValue(), zb5Var.c());
            }
        }

        public final RemoteViews F(RemoteViews remoteViews, Context context, List list, long j) {
            cr3.f(remoteViews, "remoteViews");
            cr3.f(context, "context");
            cr3.f(list, "list");
            Context applicationContext = context.getApplicationContext();
            cr3.e(applicationContext, "context.applicationContext");
            boolean o2 = v45.o(applicationContext);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                NotificationToolBarHelper.a.E(context, remoteViews, (zb5) it2.next(), j, o2);
            }
            remoteViews.setImageViewResource(R.id.more_setting, R.drawable.ic_notification_cancel);
            remoteViews.setOnClickPendingIntent(R.id.more_setting, B(context));
            return remoteViews;
        }

        public final boolean G(List list) {
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            if (NotificationToolBarHelper.e != v45.o(appContext)) {
                return false;
            }
            Set N0 = CollectionsKt___CollectionsKt.N0(list);
            boolean a = cr3.a((Set) NotificationToolBarHelper.g.getAndSet(N0), N0);
            K(a);
            if (a && !I()) {
                return false;
            }
            return a;
        }

        public final boolean H() {
            b bVar = NotificationToolBarHelper.f;
            if (bVar != null) {
                return bVar.a();
            }
            return false;
        }

        public final boolean I() {
            if (NotificationToolBarHelper.c != null) {
                return true;
            }
            return false;
        }

        public final void J(Notification notification) {
            if (notification != null) {
                try {
                    Companion companion = NotificationToolBarHelper.a;
                    NotificationToolBarHelper.d = System.currentTimeMillis();
                    com.snaptube.premium.notification.a.a.d(10216, notification);
                    NotificationToolBarHelper.a.L();
                } catch (Exception e) {
                    ProductionEnv.logException("NotificationToolBarHelper", e);
                }
            }
        }

        public final void K(boolean z) {
            try {
                Result.a aVar = Result.Companion;
                nf3 e = ReportPropertyBuilder.e();
                cr3.e(e, "this");
                e.setEventName("Trigger");
                e.setAction("notification_data_change");
                e.setProperty("is_result_empty", Boolean.valueOf(z));
                e.setProperty("arg_bool", Boolean.valueOf(I()));
                e.reportEvent();
                Result.m508constructorimpl(dd8.a);
            } catch (Throwable th) {
                Result.a aVar2 = Result.Companion;
                Result.m508constructorimpl(c.a(th));
            }
        }

        public final void L() {
            o58.g(xp0.y());
        }

        public final void M(Intent intent, zb5 zb5Var) {
            Pair a;
            int a2 = zb5Var.a();
            if (a2 != 1) {
                if (a2 != 2) {
                    if (a2 != 3) {
                        a = ca8.a(Boolean.FALSE, "empty");
                    } else {
                        a = ca8.a(Boolean.TRUE, "strong");
                    }
                } else {
                    a = ca8.a(Boolean.TRUE, "weak");
                }
            } else {
                a = ca8.a(Boolean.FALSE, "empty");
            }
            intent.putExtra("is_have_guide_badge", ((Boolean) a.getFirst()).booleanValue());
            intent.putExtra("guide_badge_type", (String) a.getSecond());
        }

        public final void N(List list) {
            String h = xp0.c.h();
            Iterator it2 = list.iterator();
            boolean z = false;
            while (it2.hasNext()) {
                zb5 zb5Var = (zb5) it2.next();
                if (!z && zb5Var.a() == 2 && (cr3.a(zb5Var.b(), h) || xp0.c.a(zb5Var.b()))) {
                    xp0.c.m(zb5Var.b());
                    xp0.c.n(zb5Var.b());
                    zb5Var.d(3);
                    z = true;
                }
            }
        }

        public final void O(RemoteViews remoteViews, int i, int i2) {
            remoteViews.setInt(i, "setColorFilter", i2);
        }

        public final void P(RemoteViews remoteViews, int i, int i2) {
            remoteViews.setTextColor(i, i2);
        }

        public final void Q(final Context context) {
            cr3.f(context, "context");
            if (!GlobalConfig.isCleanToolBarEnable()) {
                return;
            }
            ProductionEnv.debugLog("NotificationToolBarHelper", "showResidentNotify");
            as7.a(NotificationToolBarHelper.b);
            vc5 l = vc5.l(new Callable() { // from class: o.rb5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Boolean S;
                    S = NotificationToolBarHelper.Companion.S();
                    return S;
                }
            });
            final NotificationToolBarHelper$Companion$showLocalNotify$2 notificationToolBarHelper$Companion$showLocalNotify$2 = new vu2() { // from class: com.snaptube.premium.notification.NotificationToolBarHelper$Companion$showLocalNotify$2
                @Override // o.vu2
                public final nd5 invoke(@NotNull Boolean bool) {
                    cr3.f(bool, "enable");
                    if (!bool.booleanValue()) {
                        return vc5.q(-1L);
                    }
                    return jb1.s(GlobalConfig.getAppContext()).k();
                }
            };
            vc5 s = l.h(new kv2() { // from class: o.sb5
                @Override // o.kv2
                public final Object apply(Object obj) {
                    nd5 T;
                    T = NotificationToolBarHelper.Companion.T(vu2.this, obj);
                    return T;
                }
            }).B(ou6.c()).s(xh.c());
            final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.notification.NotificationToolBarHelper$Companion$showLocalNotify$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).longValue());
                    return dd8.a;
                }

                public final void invoke(long j) {
                    if (j == -1) {
                        return;
                    }
                    NotificationToolBarHelper.a.R(context, j);
                    RxBus.d().g(1265, Long.valueOf(j));
                }
            };
            l31 l31Var = new l31() { // from class: o.tb5
                @Override // o.l31
                public final void accept(Object obj) {
                    NotificationToolBarHelper.Companion.U(vu2.this, obj);
                }
            };
            final NotificationToolBarHelper$Companion$showLocalNotify$4 notificationToolBarHelper$Companion$showLocalNotify$4 = new vu2() { // from class: com.snaptube.premium.notification.NotificationToolBarHelper$Companion$showLocalNotify$4
                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable Throwable th) {
                    if (th != null) {
                        th.printStackTrace();
                    }
                }
            };
            NotificationToolBarHelper.b = s.x(l31Var, new l31() { // from class: o.ub5
                @Override // o.l31
                public final void accept(Object obj) {
                    NotificationToolBarHelper.Companion.V(vu2.this, obj);
                }
            });
        }

        public final void R(Context context, long j) {
            cr3.f(context, "context");
            Context applicationContext = context.getApplicationContext();
            cr3.e(applicationContext, "context.applicationContext");
            W(applicationContext, j);
        }

        public final void W(Context context, long j) {
            ProductionEnv.debugLog("NotificationToolBarHelper", "showNotify");
            xd0.d(d61.a(nn1.b()), null, null, new NotificationToolBarHelper$Companion$showNotify$1(context, j, null), 3, null);
        }

        public final void X(final Context context, final boolean z) {
            cr3.f(context, "context");
            if (!GlobalConfig.isCleanToolBarEnable()) {
                return;
            }
            ProductionEnv.debugLog("NotificationToolBarHelper", "showResidentNotify");
            as7.a(NotificationToolBarHelper.b);
            vc5 l = vc5.l(new Callable() { // from class: o.vb5
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Boolean Z;
                    Z = NotificationToolBarHelper.Companion.Z();
                    return Z;
                }
            });
            final NotificationToolBarHelper$Companion$showResidentNotify$2 notificationToolBarHelper$Companion$showResidentNotify$2 = new vu2() { // from class: com.snaptube.premium.notification.NotificationToolBarHelper$Companion$showResidentNotify$2
                @Override // o.vu2
                public final nd5 invoke(@NotNull Boolean bool) {
                    cr3.f(bool, "enable");
                    if (!bool.booleanValue()) {
                        return vc5.q(-1L);
                    }
                    return jb1.s(GlobalConfig.getAppContext()).k();
                }
            };
            vc5 s = l.h(new kv2() { // from class: o.wb5
                @Override // o.kv2
                public final Object apply(Object obj) {
                    nd5 a0;
                    a0 = NotificationToolBarHelper.Companion.a0(vu2.this, obj);
                    return a0;
                }
            }).B(ou6.c()).s(xh.c());
            final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.notification.NotificationToolBarHelper$Companion$showResidentNotify$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke(((Number) obj).longValue());
                    return dd8.a;
                }

                public final void invoke(long j) {
                    if (j == -1) {
                        return;
                    }
                    NotificationToolBarHelper.Companion companion = NotificationToolBarHelper.a;
                    Context applicationContext = context.getApplicationContext();
                    cr3.e(applicationContext, "context.applicationContext");
                    companion.t(applicationContext, j, z);
                    RxBus.d().g(1265, Long.valueOf(j));
                }
            };
            l31 l31Var = new l31() { // from class: o.xb5
                @Override // o.l31
                public final void accept(Object obj) {
                    NotificationToolBarHelper.Companion.b0(vu2.this, obj);
                }
            };
            final NotificationToolBarHelper$Companion$showResidentNotify$4 notificationToolBarHelper$Companion$showResidentNotify$4 = new vu2() { // from class: com.snaptube.premium.notification.NotificationToolBarHelper$Companion$showResidentNotify$4
                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return dd8.a;
                }

                public final void invoke(@Nullable Throwable th) {
                    if (th != null) {
                        th.printStackTrace();
                    }
                }
            };
            NotificationToolBarHelper.b = s.x(l31Var, new l31() { // from class: o.yb5
                @Override // o.l31
                public final void accept(Object obj) {
                    NotificationToolBarHelper.Companion.c0(vu2.this, obj);
                }
            });
        }

        public final void d0(Context context, String str) {
            cr3.f(context, "context");
            if (str != null && TextUtils.equals(str, go3.d)) {
                Y(NotificationToolBarHelper.a, context, false, 2, null);
            }
        }

        public final void e0(Context context) {
            cr3.f(context, "context");
            boolean z = NotificationToolBarHelper.e;
            Context applicationContext = context.getApplicationContext();
            cr3.e(applicationContext, "context.applicationContext");
            if (z != v45.o(applicationContext)) {
                Y(this, context, false, 2, null);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00c5  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00d1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object n(java.util.ArrayList r10, android.content.Context r11, kotlin.coroutines.Continuation r12) {
            /*
                r9 = this;
                boolean r0 = r12 instanceof com.snaptube.premium.notification.NotificationToolBarHelper$Companion$addBatteryNotificationData$1
                if (r0 == 0) goto L13
                r0 = r12
                com.snaptube.premium.notification.NotificationToolBarHelper$Companion$addBatteryNotificationData$1 r0 = (com.snaptube.premium.notification.NotificationToolBarHelper$Companion$addBatteryNotificationData$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.snaptube.premium.notification.NotificationToolBarHelper$Companion$addBatteryNotificationData$1 r0 = new com.snaptube.premium.notification.NotificationToolBarHelper$Companion$addBatteryNotificationData$1
                r0.<init>(r9, r12)
            L18:
                java.lang.Object r12 = r0.result
                java.lang.Object r1 = o.dr3.f()
                int r2 = r0.label
                r3 = 2
                java.lang.String r4 = "context.getString(com.wa…ia.base.R.string.battery)"
                r5 = 2131820692(0x7f110094, float:1.9274106E38)
                r6 = 1
                java.lang.String r7 = "clean_battery_saver"
                if (r2 == 0) goto L42
                if (r2 != r6) goto L3a
                java.lang.Object r10 = r0.L$1
                r11 = r10
                android.content.Context r11 = (android.content.Context) r11
                java.lang.Object r10 = r0.L$0
                java.util.ArrayList r10 = (java.util.ArrayList) r10
                kotlin.c.b(r12)
                goto L7a
            L3a:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L42:
                kotlin.c.b(r12)
                boolean r12 = com.snaptube.premium.notification.NotificationToolBarHelper.h
                if (r12 != 0) goto L6d
                boolean r12 = o.xp0.c.j(r7)
                if (r12 == 0) goto L50
                goto L6d
            L50:
                java.lang.String r12 = o.xp0.c.f(r7)
                o.zb5 r0 = new o.zb5
                java.lang.String r11 = r11.getString(r5)
                o.cr3.e(r11, r4)
                if (r12 == 0) goto L65
                int r12 = r12.length()
                if (r12 != 0) goto L66
            L65:
                r3 = 1
            L66:
                r0.<init>(r7, r11, r3)
                r10.add(r0)
                goto Ld8
            L6d:
                r0.L$0 = r10
                r0.L$1 = r11
                r0.label = r6
                java.lang.Object r12 = com.dayuwuxian.clean.util.BatteryUtil.o(r0)
                if (r12 != r1) goto L7a
                return r1
            L7a:
                java.lang.Number r12 = (java.lang.Number) r12
                int r12 = r12.intValue()
                com.dayuwuxian.clean.util.BatteryUtil r0 = com.dayuwuxian.clean.util.BatteryUtil.a
                int r0 = r0.l()
                int r1 = o.xp0.a.c()
                if (r12 <= r1) goto L9a
                int r1 = o.xp0.a.b()
                if (r0 >= r1) goto L9a
                boolean r1 = o.xp0.J()
                if (r1 == 0) goto L9a
                r1 = 1
                goto L9b
            L9a:
                r1 = 0
            L9b:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r8 = "getDataList battery appAmount:"
                r2.append(r8)
                r2.append(r12)
                java.lang.String r12 = " isDisplayDetailBattery:"
                r2.append(r12)
                r2.append(r1)
                java.lang.String r12 = r2.toString()
                java.lang.String r2 = "NotificationToolBarHelper"
                com.snaptube.util.ProductionEnv.debugLog(r2, r12)
                o.zb5 r12 = new o.zb5
                java.lang.String r11 = r11.getString(r5)
                o.cr3.e(r11, r4)
                if (r1 == 0) goto Lc5
                goto Lc6
            Lc5:
                r3 = 1
            Lc6:
                r12.<init>(r7, r11, r3)
                r10.add(r12)
                o.xp0.c.k(r7)
                if (r1 == 0) goto Ld8
                java.lang.String r10 = java.lang.String.valueOf(r0)
                o.xp0.c.l(r7, r10)
            Ld8:
                o.dd8 r10 = o.dd8.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.notification.NotificationToolBarHelper.Companion.n(java.util.ArrayList, android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final void o(ArrayList arrayList, Context context) {
            float f;
            int i;
            int i2 = 2;
            boolean z = false;
            if (!NotificationToolBarHelper.h && !xp0.c.j("clean_boost")) {
                String f2 = xp0.c.f("clean_boost");
                try {
                    cr3.e(f2, "lastDataStr");
                    i = Integer.parseInt(f2);
                } catch (Exception unused) {
                    i = 0;
                }
                if (!TextUtils.isEmpty(f2) && i > 0 && xp0.L()) {
                    if (i > xp0.a.h() && i - (f46.b().d() * 100) > xp0.a.d() && xp0.L()) {
                        z = true;
                    }
                    String f3 = rm.f(i);
                    cr3.e(f3, "formatNoScalePercent(curPercent.toDouble())");
                    if (!z) {
                        i2 = 1;
                    }
                    arrayList.add(new zb5("clean_boost", f3, i2));
                    return;
                }
                String string = context.getString(R.string.clean_home_ram_boost);
                cr3.e(string, "context.getString(com.wa…ing.clean_home_ram_boost)");
                arrayList.add(new zb5("clean_boost", string, 1));
                return;
            }
            try {
                f = f46.b().c();
            } catch (Exception unused2) {
                f = 0.0f;
            }
            float f4 = 100;
            float f5 = f * f4;
            String valueOf = String.valueOf((int) f5);
            if (f5 > xp0.a.h() && (f - f46.b().d()) * f4 > xp0.a.d() && xp0.L()) {
                z = true;
            }
            ProductionEnv.debugLog("NotificationToolBarHelper", "getDataList boost:" + f5 + " isDisplayPercent:" + z);
            String f6 = rm.f((double) f5);
            cr3.e(f6, "formatNoScalePercent(fl.toDouble())");
            if (!z) {
                i2 = 1;
            }
            arrayList.add(new zb5("clean_boost", f6, i2));
            xp0.c.k("clean_boost");
            xp0.c.l("clean_boost", valueOf);
        }

        public final void p(long j, ArrayList arrayList, Context context) {
            String string;
            boolean z;
            int i = 2;
            if (j > 0 && xp0.I(300000L)) {
                string = rm.r(j, 2);
            } else {
                string = context.getString(R.string.clean_setting_clean);
            }
            if (xp0.I(300000L) && j > xp0.c.i()) {
                z = true;
            } else {
                z = false;
            }
            ProductionEnv.debugLog("NotificationToolBarHelper", "getDataList junk:" + j + " isDisplayDetailSize:" + z);
            cr3.e(string, "junkText");
            if (!z) {
                i = 1;
            }
            arrayList.add(new zb5("clean_junk", string, i));
        }

        public final void q(Context context, long j, boolean z) {
            NotificationToolBarHelper.f = ToolbarService.d.a(context, j, z);
        }

        public final void r(boolean z) {
            Object systemService = GlobalConfig.getAppContext().getSystemService("notification");
            cr3.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            ((NotificationManager) systemService).cancel(10216);
            NotificationToolBarHelper.c = null;
            ((Set) NotificationToolBarHelper.g.get()).clear();
            u(z);
        }

        public final void t(Context context, long j, boolean z) {
            lp2.a aVar = lp2.f;
            Context y = PhoenixApplication.y();
            cr3.e(y, "getAppContext()");
            boolean g = aVar.a(y).g();
            if (!ai.g() && (!ai.d() || g)) {
                b bVar = NotificationToolBarHelper.f;
                if (bVar != null && bVar.a()) {
                    W(context, j);
                    return;
                } else {
                    q(context, j, z);
                    return;
                }
            }
            W(context, j);
        }

        public final void u(boolean z) {
            if (!ai.g()) {
                b bVar = NotificationToolBarHelper.f;
                if (bVar != null) {
                    bVar.h(z);
                }
                NotificationToolBarHelper.f = null;
            }
        }

        public final void v(Context context, long j) {
            cr3.f(context, "context");
            if (GlobalConfig.isCleanToolBarEnable() && ac5.k(GlobalConfig.getAppContext()) && NotificationToolBarHelper.c != null) {
                xd0.d(d61.a(nn1.c()), null, null, new NotificationToolBarHelper$Companion$forceRefreshJunkSize$1$1(context, j, null), 3, null);
            }
        }

        public final PendingIntent w(Context context, String str, zb5 zb5Var) {
            Intent intent = new Intent(context, BatteryCleanActivity.class);
            intent.setAction(str);
            intent.putExtra("clean_from", "clean_from_toolbar");
            intent.putExtra("fragment_name", CleanBaseActivity.m);
            intent.putExtra("app_start_pos", "toolbar");
            intent.putExtra("app_start_pos_new", "toolbar_battery");
            M(intent, zb5Var);
            xj7.a.d(intent);
            return yn5.d(context, 0, intent, 134217728);
        }

        public final PendingIntent x(Context context, String str, zb5 zb5Var) {
            Intent intent = new Intent(context, PhoneBoostActivity.class);
            intent.setAction(str);
            intent.putExtra("clean_from", "toolsbar");
            intent.putExtra("fragment_name", CleanBaseActivity.m);
            intent.putExtra("app_start_pos", "toolbar");
            intent.putExtra("app_start_pos_new", "toolbar_boost");
            M(intent, zb5Var);
            xj7.a.d(intent);
            return yn5.d(context, 0, intent, 134217728);
        }

        public final PendingIntent y(Context context, String str, long j, zb5 zb5Var) {
            if (no5.g()) {
                Intent intent = new Intent(context, OuterScanActivity.class);
                intent.setAction(str);
                intent.putExtra("clean_from", "clean_from_toolbar");
                intent.putExtra("junk_info_size", j);
                intent.putExtra("app_start_pos", "toolbar");
                intent.putExtra("app_start_pos_new", "toolbar_clean");
                M(intent, zb5Var);
                xj7.a.d(intent);
                return yn5.d(context, 0, intent, 134217728);
            }
            Intent intent2 = new Intent(context, ExploreActivity.class);
            intent2.setAction(str);
            intent2.putExtra("clean_from", "clean_from_toolbar");
            intent2.putExtra("junk_info_size", j);
            intent2.putExtra("app_start_pos", "toolbar");
            intent2.putExtra("app_start_pos_new", "toolbar_clean");
            M(intent2, zb5Var);
            xj7.a.d(intent2);
            return yn5.d(context, 0, intent2, 134217728);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object z(android.content.Context r5, long r6, kotlin.coroutines.Continuation r8) {
            /*
                r4 = this;
                boolean r0 = r8 instanceof com.snaptube.premium.notification.NotificationToolBarHelper$Companion$getDataList$1
                if (r0 == 0) goto L13
                r0 = r8
                com.snaptube.premium.notification.NotificationToolBarHelper$Companion$getDataList$1 r0 = (com.snaptube.premium.notification.NotificationToolBarHelper$Companion$getDataList$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.snaptube.premium.notification.NotificationToolBarHelper$Companion$getDataList$1 r0 = new com.snaptube.premium.notification.NotificationToolBarHelper$Companion$getDataList$1
                r0.<init>(r4, r8)
            L18:
                java.lang.Object r8 = r0.result
                java.lang.Object r1 = o.dr3.f()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L39
                if (r2 != r3) goto L31
                java.lang.Object r5 = r0.L$1
                java.util.ArrayList r5 = (java.util.ArrayList) r5
                java.lang.Object r6 = r0.L$0
                com.snaptube.premium.notification.NotificationToolBarHelper$Companion r6 = (com.snaptube.premium.notification.NotificationToolBarHelper.Companion) r6
                kotlin.c.b(r8)
                goto L5d
            L31:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L39:
                kotlin.c.b(r8)
                java.lang.String r8 = "NotificationToolBarHelper"
                java.lang.String r2 = "toolbar notification update"
                com.snaptube.util.ProductionEnv.debugLog(r8, r2)
                java.util.ArrayList r8 = new java.util.ArrayList
                r8.<init>()
                r4.p(r6, r8, r5)
                r4.o(r8, r5)
                r0.L$0 = r4
                r0.L$1 = r8
                r0.label = r3
                java.lang.Object r5 = r4.n(r8, r5, r0)
                if (r5 != r1) goto L5b
                return r1
            L5b:
                r6 = r4
                r5 = r8
            L5d:
                r6.N(r5)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.notification.NotificationToolBarHelper.Companion.z(android.content.Context, long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class a extends cp.a {
        public a() {
            super(false);
        }

        @Override // o.cp.a
        public void c(boolean z, Activity activity) {
            cr3.f(activity, "activity");
            if (Math.abs(System.currentTimeMillis() - NotificationToolBarHelper.d) <= xp0.c.d()) {
                boolean z2 = NotificationToolBarHelper.e;
                Context applicationContext = activity.getApplicationContext();
                cr3.e(applicationContext, "activity.applicationContext");
                if (z2 == v45.o(applicationContext)) {
                    return;
                }
            }
            Companion.Y(NotificationToolBarHelper.a, activity, false, 2, null);
        }
    }

    static {
        cp.a.a(new a());
        rx.c g2 = RxBus.d().c(1270).g(RxBus.f);
        final Companion.AnonymousClass2 anonymousClass2 = new vu2() { // from class: com.snaptube.premium.notification.NotificationToolBarHelper.Companion.2
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                Companion companion = NotificationToolBarHelper.a;
                Context appContext = GlobalConfig.getAppContext();
                cr3.e(appContext, "getAppContext()");
                Companion.Y(companion, appContext, false, 2, null);
            }
        };
        g2.r0(new w3() { // from class: o.qb5
            @Override // o.w3
            public final void call(Object obj) {
                NotificationToolBarHelper.b(vu2.this, obj);
            }
        });
    }

    public static final void b(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }
}

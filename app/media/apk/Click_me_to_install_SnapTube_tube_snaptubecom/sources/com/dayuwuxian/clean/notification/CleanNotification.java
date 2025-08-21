package com.dayuwuxian.clean.notification;

import android.app.Notification;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.core.app.NotificationCompat;
import com.snaptube.player_guide.c;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.premium.notification.a;
import com.snaptube.premium.push_lib.protocol.PushEntityV1;
import com.wandoujia.base.config.GlobalConfig;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import o.ac5;
import o.bc5;
import o.br0;
import o.cr3;
import o.r48;
import o.xp0;
import o.zq0;
import org.jetbrains.annotations.NotNull;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum UNINSTALL_RESIDUAL uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:368)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:333)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:318)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:289)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001f\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0012R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2¨\u00063"}, d2 = {"Lcom/dayuwuxian/clean/notification/CleanNotification;", "", "", "isSwitchOn", "Lcom/dayuwuxian/clean/notification/Category;", "category", "", "notificationId", "<init>", "(Ljava/lang/String;IZLcom/dayuwuxian/clean/notification/Category;I)V", "canNotify", "()Z", "Landroid/content/Context;", "context", "Landroidx/core/app/NotificationCompat$e;", "builder", "(Landroid/content/Context;)Landroidx/core/app/NotificationCompat$e;", "getNotifyCount", "()I", "getTodayNotifyCount", "", "getTimeOutMillis", "()J", "Lo/dd8;", PushEntityV1.Notification.TYPE_NOTIFY, "(Landroid/content/Context;Landroidx/core/app/NotificationCompat$e;)V", "onNotificationClicked", "()V", "Lo/bc5;", "b", "()Lo/bc5;", c.a, "Z", "Lcom/dayuwuxian/clean/notification/Category;", "getCategory", "()Lcom/dayuwuxian/clean/notification/Category;", "I", "getNotificationId", "Lo/r48;", "todayPersistenceCounter", "Lo/r48;", "UNINSTALL_RESIDUAL", "INSTALL_RESIDUAL", "CHARGING_BATTERY_SAVER", "CLEAN_JUNK", "PHONE_BOOST", "BATTERY_DRAINING", "APP_MANAGER", "SELDOM_APP_CLEAN", "WHATSAPP_CLEAN", "CLEAN_LARGE_FILE", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public final class CleanNotification {
    public static final CleanNotification APP_MANAGER;
    public static final CleanNotification BATTERY_DRAINING;
    public static final CleanNotification CHARGING_BATTERY_SAVER;
    public static final CleanNotification CLEAN_JUNK;
    public static final CleanNotification CLEAN_LARGE_FILE;
    public static final CleanNotification INSTALL_RESIDUAL;
    public static final CleanNotification PHONE_BOOST;
    public static final CleanNotification SELDOM_APP_CLEAN;
    public static final CleanNotification UNINSTALL_RESIDUAL;
    public static final CleanNotification WHATSAPP_CLEAN;
    public static final /* synthetic */ CleanNotification[] a;
    @NotNull
    private final Category category;
    private final boolean isSwitchOn;
    private final int notificationId;
    @NotNull
    private final r48 todayPersistenceCounter;

    static {
        boolean H = xp0.H();
        Category category = Category.REAL_TIME;
        UNINSTALL_RESIDUAL = new CleanNotification("UNINSTALL_RESIDUAL", 0, H, category, 10214);
        INSTALL_RESIDUAL = new CleanNotification("INSTALL_RESIDUAL", 1, GlobalConfig.isInstallCleanNotificationEnabled(), category, 10213);
        CHARGING_BATTERY_SAVER = new CleanNotification("CHARGING_BATTERY_SAVER", 2, GlobalConfig.isBatteryChargingNotifyEnable(), category, 10220);
        boolean isCleanNotifyEnable = GlobalConfig.isCleanNotifyEnable();
        Category category2 = Category.NORMAL;
        CLEAN_JUNK = new CleanNotification("CLEAN_JUNK", 3, isCleanNotifyEnable, category2, 10212);
        PHONE_BOOST = new CleanNotification("PHONE_BOOST", 4, GlobalConfig.isBoostNotifyEnable(), category2, 10215);
        BATTERY_DRAINING = new CleanNotification("BATTERY_DRAINING", 5, GlobalConfig.isBatteryLowNotifyEnable(), category2, 10219);
        APP_MANAGER = new CleanNotification("APP_MANAGER", 6, br0.k(), category2, 10218);
        SELDOM_APP_CLEAN = new CleanNotification("SELDOM_APP_CLEAN", 7, br0.l(), category2, 10217);
        WHATSAPP_CLEAN = new CleanNotification("WHATSAPP_CLEAN", 8, br0.m(), category2, 10221);
        CLEAN_LARGE_FILE = new CleanNotification("CLEAN_LARGE_FILE", 9, GlobalConfig.isCleanNotifyEnable(), category2, 10222);
        a = a();
    }

    public CleanNotification(String str, int i, boolean z, Category category, int i2) {
        this.isSwitchOn = z;
        this.category = category;
        this.notificationId = i2;
        SharedPreferences v = xp0.v();
        cr3.e(v, "getSharedPreferences()");
        this.todayPersistenceCounter = new r48(v);
    }

    public static final /* synthetic */ CleanNotification[] a() {
        return new CleanNotification[]{UNINSTALL_RESIDUAL, INSTALL_RESIDUAL, CHARGING_BATTERY_SAVER, CLEAN_JUNK, PHONE_BOOST, BATTERY_DRAINING, APP_MANAGER, SELDOM_APP_CLEAN, WHATSAPP_CLEAN, CLEAN_LARGE_FILE};
    }

    public static CleanNotification valueOf(String str) {
        return (CleanNotification) Enum.valueOf(CleanNotification.class, str);
    }

    public static CleanNotification[] values() {
        return (CleanNotification[]) a.clone();
    }

    public final bc5 b() {
        bc5 h = br0.h(this);
        cr3.e(h, "getNotificationStrategy(this)");
        return h;
    }

    @NotNull
    public final NotificationCompat.e builder(@NotNull Context context) {
        cr3.f(context, "context");
        NotificationCompat.e D = STNotification.CLEANER.builderWithIcon().h(true).N(System.currentTimeMillis()).s(-1).L(new long[0]).D(2);
        cr3.e(D, "CLEANER.builderWithIcon(…ationCompat.PRIORITY_MAX)");
        ac5.o(context, D, this.notificationId, getTimeOutMillis());
        return D;
    }

    public final void c() {
        r48 r48Var = this.todayPersistenceCounter;
        String lowerCase = name().toLowerCase();
        cr3.e(lowerCase, "toLowerCase(...)");
        r48Var.c("clean_day_notify_count_info_" + lowerCase);
        xp0.E(this);
    }

    public final boolean canNotify() {
        if (!this.isSwitchOn || !ac5.g()) {
            return false;
        }
        bc5 b = b();
        int b2 = b.b();
        if (b2 >= 0 && getTodayNotifyCount() >= b2) {
            return false;
        }
        int c = b.c();
        if (c >= 0 && getNotifyCount() >= c) {
            return false;
        }
        if (b.d() && xp0.A(this)) {
            return false;
        }
        long b3 = this.todayPersistenceCounter.b(zq0.a("clean_day_notify_count_info_", this));
        long a2 = b.a();
        if (a2 > 0 && b3 > 0 && System.currentTimeMillis() - b3 <= TimeUnit.MINUTES.toMillis(a2)) {
            return false;
        }
        return true;
    }

    @NotNull
    public final Category getCategory() {
        return this.category;
    }

    public final int getNotificationId() {
        return this.notificationId;
    }

    public final int getNotifyCount() {
        return xp0.d(this);
    }

    public final long getTimeOutMillis() {
        return TimeUnit.MINUTES.toMillis(br0.i(this));
    }

    public final int getTodayNotifyCount() {
        r48 r48Var = this.todayPersistenceCounter;
        String lowerCase = name().toLowerCase();
        cr3.e(lowerCase, "toLowerCase(...)");
        return r48Var.a("clean_day_notify_count_info_" + lowerCase);
    }

    public final void notify(@NotNull Context context, @NotNull NotificationCompat.e eVar) {
        cr3.f(context, "context");
        cr3.f(eVar, "builder");
        a aVar = a.a;
        int i = this.notificationId;
        Notification c = eVar.c();
        cr3.e(c, "builder.build()");
        aVar.d(i, c);
        c();
    }

    public final void onNotificationClicked() {
        xp0.s0(this, true);
    }
}

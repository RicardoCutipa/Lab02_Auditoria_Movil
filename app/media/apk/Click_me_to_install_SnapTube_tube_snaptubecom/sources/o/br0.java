package o;

import android.content.SharedPreferences;
import com.dayuwuxian.clean.CleanModule;
import com.dayuwuxian.clean.notification.CleanNotification;
import com.dayuwuxian.clean.specialclean.SpecialScanBean;
import com.google.gson.JsonSyntaxException;
import com.snaptube.util.ProductionEnv;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class br0 extends zg5 {
    public static final int a = (int) TimeUnit.HOURS.toMinutes(2);

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CleanNotification.values().length];
            a = iArr;
            try {
                iArr[CleanNotification.CLEAN_JUNK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CleanNotification.PHONE_BOOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[CleanNotification.CLEAN_LARGE_FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[CleanNotification.BATTERY_DRAINING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[CleanNotification.CHARGING_BATTERY_SAVER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[CleanNotification.APP_MANAGER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[CleanNotification.SELDOM_APP_CLEAN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static int d() {
        return zg5.b().getInt("key.boost_notify_last_boost_interval", 60);
    }

    public static int e(CleanModule cleanModule) {
        SharedPreferences b = zg5.b();
        return b.getInt("key.clean_cache_validity_minutes_" + cleanModule.name().toLowerCase(), 480);
    }

    public static bc5 f(CleanNotification cleanNotification) {
        switch (a.a[cleanNotification.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return new bc5(2, Integer.MAX_VALUE, false, 480L);
            case 4:
            case 5:
                return new bc5(Integer.MAX_VALUE, Integer.MAX_VALUE, false, 30L);
            case 6:
                return new bc5(1, 3, true, 480L);
            case 7:
                return new bc5(1, Integer.MAX_VALUE, false, 480L);
            default:
                return bc5.f;
        }
    }

    public static SpecialScanBean g() {
        SpecialScanBean specialScanBean = new SpecialScanBean();
        specialScanBean.setPackageName("com.whatsapp");
        SpecialScanBean.SpecialScanTypeBean specialScanTypeBean = new SpecialScanBean.SpecialScanTypeBean();
        specialScanTypeBean.setType("Cache");
        specialScanTypeBean.setPathList(Collections.singletonList("/storage/emulated/0/android/data/com.whatsapp/cache"));
        SpecialScanBean.SpecialScanTypeBean specialScanTypeBean2 = new SpecialScanBean.SpecialScanTypeBean();
        specialScanTypeBean2.setType("Images");
        specialScanTypeBean2.setPathList(Arrays.asList("/storage/emulated/0/WhatsApp/Media/WhatsApp Images", "/storage/emulated/0/Android/media/com.whatsapp/WhatsApp/Media/WhatsApp Images"));
        SpecialScanBean.SpecialScanTypeBean specialScanTypeBean3 = new SpecialScanBean.SpecialScanTypeBean();
        specialScanTypeBean3.setType("Video");
        specialScanTypeBean3.setPathList(Arrays.asList("/storage/emulated/0/WhatsApp/Media/WhatsApp Video", "/storage/emulated/0/Android/media/com.whatsapp/WhatsApp/Media/WhatsApp Video"));
        SpecialScanBean.SpecialScanTypeBean specialScanTypeBean4 = new SpecialScanBean.SpecialScanTypeBean();
        specialScanTypeBean4.setType("Audio");
        specialScanTypeBean4.setPathList(Arrays.asList("/storage/emulated/0/WhatsApp/Media/WhatsApp Audio", "/storage/emulated/0/Android/media/com.whatsapp/WhatsApp/Media/WhatsApp Audio"));
        SpecialScanBean.SpecialScanTypeBean specialScanTypeBean5 = new SpecialScanBean.SpecialScanTypeBean();
        specialScanTypeBean5.setType("Documents");
        specialScanTypeBean5.setPathList(Arrays.asList("/storage/emulated/0/WhatsApp/Media/WhatsApp Documents", "/storage/emulated/0/Android/media/com.whatsapp/WhatsApp/Media/WhatsApp Documents"));
        SpecialScanBean.SpecialScanTypeBean specialScanTypeBean6 = new SpecialScanBean.SpecialScanTypeBean();
        specialScanTypeBean6.setType("Stickers");
        specialScanTypeBean6.setPathList(Arrays.asList("/storage/emulated/0/WhatsApp/Media/WhatsApp Stickers", "/storage/emulated/0/Android/media/com.whatsapp/WhatsApp/Media/WhatsApp Stickers"));
        specialScanTypeBean6.setSupportExtList(Collections.singletonList("webp"));
        SpecialScanBean.SpecialScanTypeBean specialScanTypeBean7 = new SpecialScanBean.SpecialScanTypeBean();
        specialScanTypeBean7.setType("VoiceNotes");
        specialScanTypeBean7.setPathList(Arrays.asList("/storage/emulated/0/WhatsApp/Media/WhatsApp Voice Notes", "/storage/emulated/0/Android/media/com.whatsapp/WhatsApp/Media/WhatsApp Voice Notes"));
        specialScanTypeBean7.setSupportExtList(Collections.singletonList("opus"));
        specialScanBean.setTypeList(Arrays.asList(specialScanTypeBean, specialScanTypeBean2, specialScanTypeBean3, specialScanTypeBean4, specialScanTypeBean5, specialScanTypeBean6, specialScanTypeBean7));
        return specialScanBean;
    }

    public static bc5 h(CleanNotification cleanNotification) {
        bc5 bc5Var;
        SharedPreferences b = zg5.b();
        try {
            bc5Var = (bc5) d03.b(b.getString("key.clean_notify_strategy_" + cleanNotification.name().toLowerCase(), ""), bc5.class);
        } catch (JsonSyntaxException e) {
            e.printStackTrace();
            bc5Var = null;
        }
        if (bc5Var == null) {
            return f(cleanNotification);
        }
        return bc5Var;
    }

    public static int i(CleanNotification cleanNotification) {
        SharedPreferences b = zg5.b();
        return b.getInt("key.clean_notification_timeout_minutes_" + cleanNotification.name().toLowerCase(), a);
    }

    public static SpecialScanBean j() {
        String string = zg5.b().getString("key.dt_placement_id_regex", null);
        if (string != null && !string.isEmpty()) {
            try {
                return (SpecialScanBean) d03.b(string, SpecialScanBean.class);
            } catch (JsonSyntaxException e) {
                ProductionEnv.printStacktrace(e);
                return g();
            }
        }
        return g();
    }

    public static boolean k() {
        return zg5.c().getBoolean("key.app_manager_notification_enabled", false);
    }

    public static boolean l() {
        return zg5.c().getBoolean("key.seldom_app_notification_enabled", false);
    }

    public static boolean m() {
        return zg5.c().getBoolean("key.whatsapp_notification_enabled", true);
    }
}

package o;
/* loaded from: classes4.dex */
public abstract class ag2 extends zg5 {
    public static String d() {
        return zg5.b().getString("key.faq_article_id_lock_file", "");
    }

    public static String e() {
        return zg5.b().getString("key.faq_article_id_security_email", "");
    }

    public static String f() {
        return zg5.b().getString("key.intercom_api_key", "android_sdk-9715810e7809110d63579310ec8dee68d22dbd70");
    }

    public static String g() {
        return zg5.b().getString("key.intercom_app_id", "cwd4x10g");
    }

    public static int h() {
        return zg5.b().getInt("key.live_chat_launch_initialize_interval_days", 3);
    }

    public static boolean i() {
        return zg5.c().getBoolean("key.is_faq_article_enabled", true);
    }

    public static boolean j() {
        return zg5.c().getBoolean("key.intercom_in_app_message_enabled", true);
    }

    public static boolean k() {
        return zg5.c().getBoolean("key.feedback_is_update_user_attrs_enabled", true);
    }
}

package o;

import android.content.Intent;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.whatsapp.WhatsAppStatusActivity;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class j19 {
    public static String a = "";

    public static void a(Intent intent) {
        String string = intent.getExtras().getString(IntentUtil.POS);
        if (!TextUtils.isEmpty(string)) {
            if (string.contains(WhatsAppStatusActivity.k)) {
                a = "homepage_add_click";
            } else if (string.contains(WhatsAppStatusActivity.l)) {
                a = "download_whatsapp_status_popup";
            } else if (string.contains("speeddial_activity")) {
                a = "browser";
            } else if (string.contains("youtube_foryou_speeddial")) {
                a = "native";
            } else if (string.contains(WhatsAppStatusActivity.m)) {
                a = "tool_center";
            }
        }
    }

    public static void b(String str, boolean z) {
        String str2;
        if (z) {
            str2 = "enter_WA_from_help_page";
        } else {
            str2 = "enter_WA_from_empty_page";
        }
        ReportPropertyBuilder.e().setEventName("Click").setProperty("position_source", str).setAction("whatsapp_page").setProperty("extra_info", str2).setProperty("card_id", 3002).reportEvent();
    }

    public static void c(String str, boolean z) {
        String str2;
        if (z) {
            str2 = "close_whatsapp_help_page";
        } else {
            str2 = "close_whatsapp_empty_page";
        }
        ReportPropertyBuilder.e().setEventName("Click").setAction("whatsapp_page").setProperty("position_source", str).setProperty("extra_info", str2).setProperty("card_id", 3002).reportEvent();
    }

    public static void d(String str, int i) {
        ReportPropertyBuilder.e().setEventName("Exposure").setAction("whatsapp_page").setProperty("position_source", str).setProperty("extra_info", "start_whatsapp_activity").setProperty("card_id", 3002).setProperty("media_count", Integer.valueOf(i)).setProperty("wa_package_name", Config.w2()).setProperty("wa_version", z19.n(PhoenixApplication.y())).reportEvent();
    }

    public static void e(String str, boolean z) {
        String str2;
        nf3 property = ReportPropertyBuilder.e().setEventName("Exposure").setAction("whatsapp_page").setProperty("position_source", str);
        if (z) {
            str2 = "show_whatsapp_help_page";
        } else {
            str2 = "show_whatsapp_empty_page";
        }
        property.setProperty("extra_info", str2).setProperty("card_id", 3002).reportEvent();
    }

    public static void f(int i, boolean z) {
        String str;
        boolean z2;
        if (z) {
            str = "whatsapp_status_auto_refresh";
        } else {
            str = "whatsapp_status_manual_refresh";
        }
        HashMap hashMap = new HashMap();
        if (i > 0) {
            hashMap.put("task_amount", Integer.valueOf(i));
        }
        if (i <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        hashMap.put("is_result_empty", Boolean.valueOf(z2));
        h(str, hashMap);
    }

    public static void g(boolean z) {
        ReportPropertyBuilder.e().setEventName("Click").setAction("whatsapp_page").setProperty("is_wa_status_bubble", Boolean.valueOf(z)).reportEvent();
    }

    public static void h(String str, Map map) {
        ReportPropertyBuilder.e().setEventName("Click").setAction(str).b(map).reportEvent();
    }

    public static void i() {
        ReportPropertyBuilder.e().setEventName("Exposure").setAction("whatsapp_status_no_permission_popup").reportEvent();
    }

    public static void j(int i) {
        ReportPropertyBuilder.e().setEventName("MediaScan").setAction("wa_scan_complete").setProperty("media_count", Integer.valueOf(i)).reportEvent();
    }

    public static void k() {
        h("click_whatsapp_status_storage_auth_request_popup_allow", new HashMap());
    }

    public static void l() {
        ReportPropertyBuilder.e().setEventName("Exposure").setAction("whatsapp_status_storage_auth_request_popup").reportEvent();
    }
}

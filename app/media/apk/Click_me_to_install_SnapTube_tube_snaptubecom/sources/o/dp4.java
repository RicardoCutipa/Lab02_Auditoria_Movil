package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
/* loaded from: classes4.dex */
public final class dp4 {
    public static final dp4 a = new dp4();

    public static final void a(String str) {
        ReportPropertyBuilder.e().setEventName("Click").setAction("click_view_image").setProperty("position_source", "share_local_media").setProperty("content_url", str).reportEvent();
    }

    public static final void b(String str, String str2) {
        ReportPropertyBuilder.e().setEventName("Click").setAction("click_view_image").setProperty("position_source", "myfiles_download").setProperty("title", str2).setProperty("content_url", str).reportEvent();
    }

    public static final void c() {
        ReportPropertyBuilder.e().setEventName("Click").setAction("click_myfile_search").reportEvent();
    }

    public static final void d(String str) {
        cr3.f(str, IntentUtil.POS);
        ReportPropertyBuilder.e().setEventName("Click").setAction("click_single_delete").setProperty("position_source", str).reportEvent();
    }

    public static final void e() {
        ReportPropertyBuilder.e().setEventName("Vault").setAction("click_vault_search").reportEvent();
    }
}

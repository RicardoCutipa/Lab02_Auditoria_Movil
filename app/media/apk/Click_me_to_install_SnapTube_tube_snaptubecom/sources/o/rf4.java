package o;

import android.support.v4.media.MediaMetadataCompat;
import com.snaptube.premium.files.downloaded.DownloadedTaskViewModel;
import com.snaptube.premium.log.ReportPropertyBuilder;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class rf4 {
    public static final rf4 a = new rf4();

    public static /* synthetic */ void c(rf4 rf4Var, String str, String str2, MediaMetadataCompat mediaMetadataCompat, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        rf4Var.b(str, str2, mediaMetadataCompat);
    }

    public final void a(String str, MediaMetadataCompat mediaMetadataCompat, boolean z) {
        String str2;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Exposure");
        reportPropertyBuilder.setAction("music_detail_full_lyrics_popup");
        reportPropertyBuilder.setProperty("trigger_tag", str);
        DownloadedTaskViewModel.a aVar = DownloadedTaskViewModel.j;
        reportPropertyBuilder.setProperty("music_task_amount", Integer.valueOf(aVar.b()));
        reportPropertyBuilder.setProperty("video_task_amount", Integer.valueOf(aVar.c()));
        if (z) {
            str2 = "private";
        } else {
            str2 = "public";
        }
        reportPropertyBuilder.setProperty("content_type", str2);
        HashMap hashMap = new HashMap();
        com.snaptube.premium.preview.log.b.a.a(hashMap, mediaMetadataCompat);
        reportPropertyBuilder.b(hashMap);
        reportPropertyBuilder.reportEvent();
    }

    public final void b(String str, String str2, MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(str, "action");
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.setProperty("trigger_tag", str2);
        DownloadedTaskViewModel.a aVar = DownloadedTaskViewModel.j;
        reportPropertyBuilder.setProperty("music_task_amount", Integer.valueOf(aVar.b()));
        reportPropertyBuilder.setProperty("video_task_amount", Integer.valueOf(aVar.c()));
        HashMap hashMap = new HashMap();
        com.snaptube.premium.preview.log.b.a.a(hashMap, mediaMetadataCompat);
        reportPropertyBuilder.b(hashMap);
        reportPropertyBuilder.reportEvent();
    }
}

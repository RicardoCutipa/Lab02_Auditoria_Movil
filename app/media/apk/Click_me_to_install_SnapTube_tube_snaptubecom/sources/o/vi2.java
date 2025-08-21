package o;

import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public final class vi2 {
    public static final vi2 a = new vi2();

    public static final void b(String str) {
        cr3.f(str, "action");
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("FilesReporter", "reportDownloadedClick");
    }

    public static final void c(String str) {
        cr3.f(str, "action");
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("FilesReporter", "reportDownloadedClick");
    }

    public static final void d(String str) {
        cr3.f(str, "action");
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("FilesReporter", "reportFilesDownloadingClick");
    }

    public static final void e() {
        bo6.K().h("/mything/download/downloading", null);
        ProductionEnv.d("FilesReporter", "reportDownloadingExpose");
    }

    public static final void f() {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Exposure");
        reportPropertyBuilder.setAction("myfiles_downloaded_exposure");
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("FilesReporter", "reportFilesDownloadedExpose ");
    }

    public static final void g() {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        reportPropertyBuilder.setAction("click_myfiles_downloading");
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("FilesReporter", "reportFilesDownloadingClick");
    }

    public static final void h() {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Exposure");
        reportPropertyBuilder.setAction("myfiles_downloading_exposure");
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("FilesReporter", "reportFilesDownloadingExpose ");
    }

    public static final void i(List list) {
        Integer num;
        bo6.K().h("/mything/download", a.a(list));
        if (list != null) {
            num = Integer.valueOf(list.size());
        } else {
            num = null;
        }
        ProductionEnv.d("FilesReporter", "reportFilesScreenExposure dataSize = " + num);
    }

    public final nf3 a(List list) {
        int i;
        int i2;
        nf3 e = ReportPropertyBuilder.e();
        int i3 = 0;
        if (list != null) {
            Iterator it2 = list.iterator();
            i = 0;
            i2 = 0;
            while (it2.hasNext()) {
                DownloadData downloadData = (DownloadData) it2.next();
                if (downloadData.k()) {
                    i++;
                } else if (downloadData.i()) {
                    i3++;
                } else if (downloadData.j()) {
                    i2++;
                }
            }
        } else {
            i = 0;
            i2 = 0;
        }
        e.setProperty("myfile_music_count", Integer.valueOf(i3)).setProperty("myfile_video_count", Integer.valueOf(i)).setProperty("myfile_image_count", Integer.valueOf(i2)).setProperty("is_installed_larkplayer", Boolean.valueOf(yz3.e()));
        cr3.e(e, "reportPropertyBuilder");
        return e;
    }
}

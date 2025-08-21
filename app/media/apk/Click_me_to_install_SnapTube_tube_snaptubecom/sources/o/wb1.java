package o;

import com.wandoujia.mtdownload.dashmpd.download.DashMpdDownloadHelper;
import java.io.File;
/* loaded from: classes4.dex */
public final class wb1 {
    public static final wb1 a = new wb1();

    public static final void a(String str) {
        DashMpdDownloadHelper.a aVar;
        String k;
        File file;
        String name;
        if (str != null && (k = (aVar = DashMpdDownloadHelper.c).k(str)) != null) {
            File parentFile = new File(k).getParentFile();
            if (parentFile != null) {
                file = parentFile.getParentFile();
            } else {
                file = null;
            }
            if (file != null && (name = file.getName()) != null) {
                cr3.e(name, "name");
                if (wq7.M(name, ".", false, 2, null)) {
                    aVar.a(file.getAbsolutePath());
                    return;
                }
            }
            aVar.a(k);
        }
    }

    public static final boolean b(String str) {
        if (str != null && str.length() != 0) {
            return cr3.a("1", og8.i(str, "is_ffmpeg_merge"));
        }
        return false;
    }

    public static final boolean c(String str) {
        if (str != null && str.length() != 0) {
            return cr3.a("1", og8.i(str, "is_dash_url"));
        }
        return false;
    }
}

package o;

import android.os.Environment;
import android.text.TextUtils;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes3.dex */
public class uf2 {
    public static StringBuilder a(StringBuilder sb, String str) {
        if (!TextUtils.isEmpty(str)) {
            sb.append(",exist:");
            sb.append(di2.v(str));
            sb.append(",can_write:");
            sb.append(di2.c(str));
            sb.append(",write_test:");
            sb.append(di2.d(new File(str)));
            sb.append(",available_size:");
            sb.append(di2.y(str));
            sb.append(",all_size:");
            sb.append(di2.x(str));
        }
        sb.append("; ");
        return sb;
    }

    public static String b() {
        File[] i;
        StringBuilder sb = new StringBuilder();
        sb.append(",write_permission:");
        sb.append(no5.c());
        String w = q99.w(GlobalConfig.ContentDir.AUDIO);
        String w2 = q99.w(GlobalConfig.ContentDir.VIDEO);
        sb.append("; audioDir:");
        sb.append(w);
        sb.append(", fileCount:");
        sb.append(di2.R(w));
        a(sb, w);
        sb.append("videoDir:");
        sb.append(w2);
        sb.append(", fileCount:");
        sb.append(di2.R(w2));
        a(sb, w2);
        String K = Config.K();
        sb.append("download_root:");
        sb.append(K);
        boolean j3 = Config.j3();
        sb.append("; downloadDirChangedByUser: ");
        sb.append(j3);
        List<String> l = ap7.n().l();
        if (l.isEmpty()) {
            sb.append("; refresh");
            ap7.n().y();
            l = ap7.n().l();
        }
        sb.append("; storage_dirs[");
        for (String str : l) {
            sb.append(str);
            sb.append(RequestTimeModel.DELIMITER);
        }
        sb.append("]");
        List<String> p = ap7.p();
        sb.append("mounted_dirs[");
        for (String str2 : p) {
            sb.append(str2);
            a(sb, str2);
        }
        sb.append("]");
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        sb.append("; external_storage:");
        sb.append(absolutePath);
        sb.append(",state:");
        sb.append(Environment.getExternalStorageState());
        a(sb, absolutePath);
        String h = ap7.n().h();
        sb.append("; best_storage:");
        sb.append(h);
        a(sb, h);
        if (!l.contains(absolutePath) && (i = ap7.i()) != null) {
            sb.append("; external_media_dirs[");
            for (File file : i) {
                if (file != null) {
                    a(sb, file.getPath());
                }
            }
            sb.append("]");
        }
        return sb.toString();
    }
}

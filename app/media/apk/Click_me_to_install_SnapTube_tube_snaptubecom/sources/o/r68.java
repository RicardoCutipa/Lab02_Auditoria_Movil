package o;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes4.dex */
public class r68 {
    public static StringBuilder a(StringBuilder sb, String str) {
        if (!TextUtils.isEmpty(str)) {
            long y = di2.y(str);
            sb.append(",e:");
            sb.append(di2.v(str));
            sb.append(",w:");
            sb.append(di2.c(str));
            sb.append(",wt:");
            sb.append(di2.d(new File(str)));
            sb.append(",v:");
            sb.append(y);
            sb.append(",a:");
            sb.append(di2.x(str));
            sb.append(",fc:");
            sb.append(di2.R(str));
            if (y <= 0) {
                sb.append(",d:");
                sb.append(h(str));
            }
        }
        sb.append("; ");
        return sb;
    }

    public static StringBuilder b(StringBuilder sb, File file, File file2) {
        String sb2;
        boolean z;
        boolean z2;
        boolean z3;
        try {
            sb.append("summary:");
            sb.append(i(file));
            sb.append(RequestTimeModel.DELIMITER);
            sb.append(i(file2));
            sb.append(RequestTimeModel.DELIMITER);
            sb.append(j(file, file2));
            sb.append(";");
            if (file == null) {
                sb.append("srcFile is null;");
            } else {
                sb.append("src path:");
                sb.append(file.getAbsolutePath());
                sb.append(", exist:");
                sb.append(file.exists());
                sb.append(", canRead:");
                sb.append(file.canRead());
                sb.append(", length:");
                sb.append(file.length());
                sb.append("; ");
            }
            if (file2 == null) {
                sb.append("dstFile is null;");
            } else {
                sb.append("dst path:");
                sb.append(file2.getAbsolutePath());
                sb.append(", exist:");
                sb.append(file2.exists());
                sb.append(", canWrite:");
                sb.append(file2.canWrite());
                sb.append(", length:");
                sb.append(file2.length());
                sb.append("; ");
            }
            boolean z4 = false;
            File dir = PhoenixApplication.y().getDir("plugins", 0);
            String o2 = ny5.o(PluginId.FFMPEG);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(dir.getAbsolutePath());
            String str = File.separator;
            sb3.append(str);
            sb3.append(PluginId.PLUGIN_FFMPEG);
            sb3.append("_");
            sb3.append(o2);
            sb3.append(str);
            sb3.append("lib");
            String str2 = sb3.toString() + "/libffmpeg.so";
            File file3 = new File(str2);
            sb.append(", libDir exist:");
            sb.append(!TextUtils.isEmpty(sb2));
            sb.append(", libFile exist:");
            sb.append(file3.exists());
            sb.append(", libFile isFile:");
            if (file3.exists() && file3.isFile()) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(", libFile canExec:");
            if (file3.exists() && file3.canExecute()) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            sb.append(", libFile canWR:");
            if (file3.exists() && file3.canWrite()) {
                z3 = true;
            } else {
                z3 = false;
            }
            sb.append(z3);
            sb.append("_");
            if (file3.exists() && file3.canRead()) {
                z4 = true;
            }
            sb.append(z4);
            sb.append(", libPath:");
            sb.append(str2);
            sb.append(", abis:");
            sb.append(Arrays.toString(vv7.h()));
            sb.append(", canWriteStorage:");
            sb.append(no5.n("android.permission.WRITE_EXTERNAL_STORAGE"));
            sb.append(", canReadStorage:");
            sb.append(no5.n("android.permission.READ_EXTERNAL_STORAGE"));
            sb.append(", canManageStorage:");
            sb.append(no5.b());
        } catch (Throwable th) {
            ProductionEnv.logException("TmpDebugException", th);
        }
        return sb;
    }

    public static String c(String str, String str2, String str3) {
        String str4;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str);
            File file2 = new File(str2);
            long y = di2.y(str);
            long length = file.length();
            if (str3 == null) {
                str3 = "";
            }
            StringBuilder sb = new StringBuilder(str3);
            sb.append(" available space：");
            sb.append(y);
            sb.append(" need space: ");
            sb.append(length);
            sb.append(" isFull: ");
            if (y <= length) {
                str4 = "true";
            } else {
                str4 = "false";
            }
            sb.append(str4);
            sb.append(";");
            b(sb, file, file2);
            return sb.toString();
        }
        return str3;
    }

    public static String d(File file, File file2) {
        StringBuilder sb = new StringBuilder();
        b(sb, file, file2);
        return sb.toString();
    }

    public static String e(String str) {
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            sb.append(",file path is empty!");
        } else {
            File file = new File(str);
            sb.append(",f:");
            sb.append(str);
            sb.append(",e:");
            sb.append(file.exists());
            sb.append(",w:");
            sb.append(file.canWrite());
            sb.append(",l:");
            sb.append(file.length());
            sb.append(",pe:");
            sb.append(file.getParentFile().exists());
        }
        return sb.toString();
    }

    public static String f(long j) {
        File[] i;
        String K = Config.K();
        StringBuilder sb = new StringBuilder();
        boolean d = com.phoenix.download.b.d(j);
        sb.append(",ES:");
        sb.append(d);
        sb.append(",DES:");
        sb.append(com.phoenix.download.b.e(K, j));
        sb.append(",s:");
        sb.append(j);
        sb.append(",WP:");
        sb.append(no5.c());
        sb.append(",RP:");
        sb.append(no5.d());
        sb.append(",md:");
        sb.append(Config.j3());
        sb.append(",lc:");
        sb.append(Config.M0());
        sb.append("DR:");
        sb.append(K);
        a(sb, K);
        List<String> l = ap7.n().l();
        if (l.isEmpty()) {
            sb.append(",refresh");
            ap7.n().y();
            l = ap7.n().l();
        }
        sb.append(",SD[");
        for (String str : l) {
            sb.append(str);
            sb.append(RequestTimeModel.DELIMITER);
        }
        sb.append("]");
        List<String> p = ap7.p();
        sb.append(",ML[");
        for (String str2 : p) {
            sb.append(str2);
            a(sb, str2);
        }
        sb.append("]");
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        sb.append("ET:");
        sb.append(absolutePath);
        sb.append(",state:");
        sb.append(Environment.getExternalStorageState());
        a(sb, absolutePath);
        String h = ap7.n().h();
        sb.append("BE:");
        sb.append(h);
        a(sb, h);
        if (!l.contains(absolutePath) && (i = ap7.i()) != null) {
            sb.append(",ETM[");
            for (File file : i) {
                if (file != null) {
                    String path = file.getPath();
                    if (TextUtils.equals(path, h)) {
                        sb.append("best;");
                    } else {
                        sb.append(path);
                        a(sb, path);
                    }
                }
            }
            sb.append("]");
        }
        return sb.toString();
    }

    public static String g(VideoInfo videoInfo, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(", formatTag:");
        sb.append(str);
        sb.append(", finalTag");
        sb.append(str2);
        sb.append(", v[");
        if (videoInfo != null && videoInfo.getFormats() != null) {
            for (Format format : videoInfo.getFormats()) {
                sb.append("t:");
                sb.append(format.getTag());
                sb.append(", m:");
                sb.append(format.getMime());
                sb.append("; ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static String h(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        try {
            if (TextUtils.isEmpty(str)) {
                sb.append("empty");
            } else if (!di2.v(str)) {
                sb.append("not exists");
            } else {
                StatFs statFs = new StatFs(str);
                long blockSizeLong = statFs.getBlockSizeLong();
                long availableBlocksLong = statFs.getAvailableBlocksLong();
                long availableBytes = statFs.getAvailableBytes();
                sb.append(blockSizeLong);
                sb.append(RequestTimeModel.DELIMITER);
                sb.append(availableBlocksLong);
                sb.append(RequestTimeModel.DELIMITER);
                sb.append(availableBytes);
            }
        } catch (Exception e) {
            sb.append("e:");
            sb.append(e.getMessage());
            e.printStackTrace();
        }
        sb.append("]");
        return sb.toString();
    }

    public static boolean i(File file) {
        String str;
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        if (file != null) {
            str = file.getAbsolutePath();
        } else {
            str = null;
        }
        if (str != null && str.startsWith(absolutePath)) {
            return true;
        }
        return false;
    }

    public static boolean j(File file, File file2) {
        if (file != null && file2 != null) {
            String absolutePath = file.getAbsolutePath();
            String absolutePath2 = file2.getAbsolutePath();
            if (!TextUtils.isEmpty(absolutePath) && !TextUtils.isEmpty(absolutePath2)) {
                int indexOf = absolutePath.indexOf("/snaptube");
                int indexOf2 = absolutePath2.indexOf("/snaptube");
                if (indexOf > 0 && indexOf == indexOf2) {
                    return TextUtils.equals(absolutePath.substring(0, indexOf), absolutePath2.substring(0, indexOf2));
                }
            }
        }
        return false;
    }
}

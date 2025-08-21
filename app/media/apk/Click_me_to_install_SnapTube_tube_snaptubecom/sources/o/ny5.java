package o;

import android.text.TextUtils;
import com.dayuwuxian.em.api.proto.PluginInfo;
import com.phoenix.download.DownloadInfo;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.download.rpc.DownloadConstants;
import com.wandoujia.download.utils.StorageUtil;
import com.wandoujia.em.common.proto.plugin.PluginQuery;
import com.wandoujia.em.common.proto.plugin.PluginQueryRequest;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes3.dex */
public abstract class ny5 {
    public static final Pattern a = PluginId.VERSION_PATTERN;
    public static String b = "";
    public static long c = 0;
    public static Comparator d = new a();

    /* loaded from: classes3.dex */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(String str, String str2) {
            String[] split = str.split("\\.");
            String[] split2 = str2.split("\\.");
            int i = 0;
            while (i < split.length && i < split2.length && split[i].equals(split2[i])) {
                i++;
            }
            if (i < split.length && i < split2.length) {
                try {
                    return Integer.signum(Integer.valueOf(split[i]).compareTo(Integer.valueOf(split2[i])));
                } catch (NumberFormatException e) {
                    ProductionEnv.throwExceptForDebugging("UnExpectedException", e);
                    return Integer.signum(split.length - split2.length);
                }
            }
            return Integer.signum(split.length - split2.length);
        }
    }

    public static /* synthetic */ boolean A(File file, String str) {
        int lastIndexOf = str.lastIndexOf("_");
        if (lastIndexOf <= 0) {
            return false;
        }
        return a.matcher(str.substring(lastIndexOf + 1)).matches();
    }

    public static void B(String str, String str2, boolean z) {
        nf3 action = new ReportPropertyBuilder().setEventName("Analysis").setAction("load_plugin");
        bo6.K().g(action.setProperty("plugin", str + "_" + str2).setProperty("success", Boolean.valueOf(z)));
    }

    public static void C() {
        bo6.K().g(new ReportPropertyBuilder().setEventName("Analysis").setAction("plugin_query"));
    }

    public static boolean D(String str, String str2, String... strArr) {
        File r = r(str, str2);
        if (r != null && r.exists()) {
            for (String str3 : strArr) {
                System.load(i(str, str2, str3));
            }
            return true;
        }
        throw new UnsatisfiedLinkError("lib dir not exists");
    }

    public static void c(PluginId pluginId, String str) {
        File q = q(pluginId.getName(), str);
        if (q != null) {
            di2.q(q);
        }
        TaskInfo N0 = TaskInfoDBUtils.N0(h(pluginId.getName(), str));
        if (N0 != null) {
            TaskInfoDBUtils.h(N0.a);
            di2.s(N0.i());
        }
    }

    public static void d(PluginId pluginId, String str, Set set) {
        String[] k;
        if (TextUtils.isEmpty(str) || (k = k(pluginId.getName())) == null) {
            return;
        }
        for (String str2 : k) {
            if (d.compare(str2, str) < 0 && !set.contains(str2)) {
                c(pluginId, str2);
            }
        }
    }

    public static rx.c e() {
        C();
        PluginId[] values = PluginId.values();
        PluginQuery[] pluginQueryArr = new PluginQuery[values.length];
        for (int i = 0; i < values.length; i++) {
            pluginQueryArr[i] = values[i].toPluginQuery();
        }
        PluginQueryRequest pluginQueryRequest = new PluginQueryRequest();
        LinkedList linkedList = new LinkedList(Arrays.asList(vv7.h()));
        linkedList.add("noarch");
        pluginQueryRequest.setCpuAbisList(linkedList);
        pluginQueryRequest.setPluginsList(Arrays.asList(pluginQueryArr));
        return PhoenixApplication.B().b().u().a(aw3.c(pluginQueryRequest));
    }

    public static String f(PluginInfo pluginInfo) {
        return g(pluginInfo.name, pluginInfo.version);
    }

    public static String g(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return str + "_" + str2 + ".apk";
        }
        return null;
    }

    public static String h(String str, String str2) {
        return "com.snaptube.premium.plugins." + str + "_" + str2;
    }

    public static String i(String str, String str2, String str3) {
        return new File(r(str, str2), "lib" + str3 + ".so").getAbsolutePath();
    }

    public static TaskInfo j(PluginInfo pluginInfo, String str) {
        PluginId fromName;
        File T;
        if (pluginInfo == null || !w(pluginInfo) || !pluginInfo.supported.booleanValue() || (fromName = PluginId.fromName(pluginInfo.name)) == null || !y(fromName.getRequiredMinVersion(), pluginInfo.version)) {
            return null;
        }
        String h = h(pluginInfo.name, pluginInfo.version);
        String str2 = h + ".apk";
        String m = m();
        if (TextUtils.isEmpty(m)) {
            m = StorageUtil.e(DownloadConstants.ResourceType.APP);
        }
        if (!TextUtils.isEmpty(m)) {
            T = new File(new File(m), str2);
        } else {
            T = q99.T(h + str2);
        }
        TaskInfo taskInfo = new TaskInfo(TaskInfo.TaskType.TASK_PLUGIN);
        taskInfo.k = pluginInfo.name + "_" + pluginInfo.version;
        taskInfo.P(T.getAbsolutePath());
        taskInfo.i = TaskInfo.TaskStatus.PENDING;
        taskInfo.r = DownloadInfo.ContentType.APP;
        taskInfo.w = h;
        taskInfo.x = false;
        taskInfo.B = TaskInfo.ContentType.PLUGIN;
        taskInfo.v = pluginInfo.md5;
        taskInfo.f487o = pluginInfo.url;
        taskInfo.F = s(h);
        taskInfo.V = str;
        return taskInfo;
    }

    public static String[] k(final String str) {
        String[] list;
        if (TextUtils.isEmpty(str) || (list = t().list(new FilenameFilter() { // from class: o.my5
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                boolean z;
                z = ny5.z(str, file, str2);
                return z;
            }
        })) == null) {
            return null;
        }
        int length = list.length;
        String[] strArr = new String[length];
        int length2 = str.length();
        for (int i = 0; i < length; i++) {
            strArr[i] = list[i].substring(length2 + 1);
        }
        return strArr;
    }

    public static String l() {
        File t = t();
        if (!TextUtils.isEmpty(b) && c == t.lastModified()) {
            return b;
        }
        c = t.lastModified();
        String[] list = t.list(new FilenameFilter() { // from class: o.ly5
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                boolean A;
                A = ny5.A(file, str);
                return A;
            }
        });
        if (list != null) {
            StringBuilder sb = new StringBuilder();
            for (String str : list) {
                sb.append(str);
                sb.append(RequestTimeModel.DELIMITER);
            }
            b = sb.toString();
        }
        return b;
    }

    public static String m() {
        File file = new File(PhoenixApplication.y().getFilesDir(), "plugin");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (file.exists()) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public static File n(String str, String str2) {
        File q;
        String g = g(str, str2);
        if (TextUtils.isEmpty(g) || (q = q(str, str2)) == null) {
            return null;
        }
        return new File(q, g);
    }

    public static String o(PluginId pluginId) {
        String[] k = k(pluginId.getName());
        if (k == null) {
            return null;
        }
        List asList = Arrays.asList(k);
        Collections.sort(asList, d);
        for (int size = asList.size() - 1; size >= 0; size--) {
            String str = (String) asList.get(size);
            if (x(pluginId.getName(), str) && y(pluginId.getRequiredMinVersion(), str)) {
                return str;
            }
        }
        return null;
    }

    public static File p(PluginInfo pluginInfo) {
        return q(pluginInfo.name, pluginInfo.version);
    }

    public static File q(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return new File(t(), str + "_" + str2);
        }
        return null;
    }

    public static File r(String str, String str2) {
        File q = q(str, str2);
        if (q == null) {
            return null;
        }
        return new File(q, "lib");
    }

    public static String s(String str) {
        int lastIndexOf;
        if (TextUtils.isEmpty(str) || !str.startsWith("com.snaptube.premium.plugins.") || 29 >= (lastIndexOf = str.lastIndexOf(95))) {
            return null;
        }
        return str.substring(29, lastIndexOf);
    }

    public static File t() {
        return PhoenixApplication.y().getDir("plugins", 0);
    }

    public static boolean u(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        if (split.length <= 0 || split2.length <= 0 || !TextUtils.equals(split[0], split2[0])) {
            return false;
        }
        return true;
    }

    public static boolean v(String str, String str2) {
        if (!TextUtils.isEmpty(str) && (!u(str, str2) || d.compare(str, str2) >= 0)) {
            return false;
        }
        return true;
    }

    public static boolean w(PluginInfo pluginInfo) {
        if (pluginInfo == null || TextUtils.isEmpty(pluginInfo.name)) {
            return false;
        }
        Boolean bool = pluginInfo.supported;
        if (bool == null) {
            ProductionEnv.throwExceptForDebugging(new Throwable("pluginInfo.supported is null! name: " + pluginInfo.name + ", version: " + pluginInfo.version + ", url: " + pluginInfo.url + ", md5: " + pluginInfo.md5 + ", cpuabi: " + pluginInfo.cpu_abi + ". abi: " + e08.y(Arrays.asList(vv7.h()), RequestTimeModel.DELIMITER) + ", ver: " + PluginId.getPluginCurrentVersions()));
            return false;
        } else if (!bool.booleanValue()) {
            return true;
        } else {
            if (TextUtils.isEmpty(pluginInfo.version) || TextUtils.isEmpty(pluginInfo.cpu_abi) || TextUtils.isEmpty(pluginInfo.url) || TextUtils.isEmpty(pluginInfo.md5)) {
                return false;
            }
            return true;
        }
    }

    public static boolean x(String str, String str2) {
        File n = n(str, str2);
        if (n != null && n.exists() && n.isFile()) {
            return true;
        }
        return false;
    }

    public static boolean y(String str, String str2) {
        if (u(str, str2) && d.compare(str, str2) <= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean z(String str, File file, String str2) {
        int length = str.length();
        if (length >= str2.length()) {
            return false;
        }
        String substring = str2.substring(length + 1);
        if (!str2.startsWith(str) || !a.matcher(substring).matches()) {
            return false;
        }
        return true;
    }
}

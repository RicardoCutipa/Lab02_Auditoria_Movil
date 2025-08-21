package j3;

import android.content.Context;
import android.os.StatFs;
import android.util.Log;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Pattern;
/* compiled from: InitWorkflowHelper.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f2079a;

    /* renamed from: b  reason: collision with root package name */
    public static final g3.c f2080b;

    /* renamed from: c  reason: collision with root package name */
    public static PluginConfig f2081c;

    static {
        g3.c a6 = g3.c.a();
        y4.f.e(a6, "Instance(...)");
        f2080b = a6;
    }

    public static PluginConfig a(Context context) {
        y4.f.f(context, "context");
        if (f2081c == null) {
            InputStream open = context.getAssets().open("config.json");
            y4.f.e(open, "open(...)");
            PluginConfig pluginConfig = null;
            try {
                pluginConfig = d(open, null);
            } catch (Exception e) {
                Log.w("InitWorkflowHelper", "ignore parse config exception: " + e);
            }
            f2081c = pluginConfig;
        }
        return f2081c;
    }

    public static boolean b(Context context, int i6) {
        y4.f.f(context, "context");
        StatFs statFs = new StatFs(context.getFilesDir().getAbsolutePath());
        if (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong() > (i6 << 20)) {
            return true;
        }
        return false;
    }

    public static PluginConfig c(File file) {
        String str = null;
        if (file != null && file.exists()) {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                PluginConfig d2 = d(fileInputStream, file.getParentFile());
                c1.a.j(fileInputStream, null);
                return d2;
            } finally {
            }
        } else {
            StringBuilder sb = new StringBuilder();
            if (file != null) {
                str = file.getName();
            }
            if (str == null) {
                str = "config";
            }
            throw new FileNotFoundException(k3.e.f(sb, str, " not exist"));
        }
    }

    public static PluginConfig d(InputStream inputStream, File file) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder("");
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                    sb.append("\n");
                } else {
                    PluginConfig parseFromJson = PluginConfig.parseFromJson(sb.toString(), file);
                    y4.f.e(parseFromJson, "parseFromJson(...)");
                    c1.a.j(bufferedReader, null);
                    return parseFromJson;
                }
            } finally {
            }
        }
    }

    public static PluginConfig e(File file) {
        try {
            return c(file);
        } catch (Exception e) {
            Log.w("InitWorkflowHelper", "ignore exception: " + e);
            return null;
        }
    }

    public static long f(String str) {
        boolean z5;
        if (str != null && str.length() != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            return 0L;
        }
        try {
            Pattern compile = Pattern.compile("\\.");
            y4.f.e(compile, "compile(...)");
            y4.f.f(str, "input");
            String replaceAll = compile.matcher(str).replaceAll("");
            y4.f.e(replaceAll, "replaceAll(...)");
            return Long.parseLong(replaceAll);
        } catch (Exception e) {
            e.printStackTrace();
            return -1L;
        }
    }

    public static String g(String str) {
        y4.f.f(str, "vStr");
        if (str.length() > 4) {
            String substring = str.substring(str.length() - 4);
            y4.f.e(substring, "substring(...)");
            return k3.e.e(e5.g.y(str, substring, "."), substring);
        }
        return str;
    }
}

package com.nemo.vidmate.update;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.update.a;
import com.tencent.shadow.core.host.HostBridge;
import com.tencent.shadow.core.manager.installplugin.AppCacheFolderManager;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.dynamic.host.PluginManager;
import com.tencent.shadow.dynamic.impl.MyPluginManager;
import com.video.fun.app.R;
import e3.d;
import j3.g;
import java.io.File;
import java.util.List;
import java.util.Map;
import y4.f;
/* compiled from: UpdateControlActivity.kt */
/* loaded from: classes.dex */
public final class UpdateControlActivity extends Activity implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public TextView f1059a;

    public static void a(String str, File file, StringBuilder sb) {
        PluginConfig.FileInfo fileInfo;
        Map<String, PluginConfig.FileInfo> map;
        PluginConfig e = j3.c.e(file);
        if (e != null && (map = e.plugins) != null) {
            fileInfo = map.get("vidmate");
        } else {
            fileInfo = null;
        }
        if (e != null && fileInfo != null) {
            sb.append(str + "Version=" + fileInfo.pluginVersion + '\n');
            sb.append(str + "UUID=" + e.UUID + '\n');
            sb.append(str + "Hash=" + fileInfo.hash + '\n');
            return;
        }
        sb.append(str + " is null\n");
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"SetTextI18n"})
    public void onClick(View view) {
        Integer num;
        String str;
        ActivityManager activityManager = null;
        if (view != null) {
            num = Integer.valueOf(view.getId());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == R.id.backBtn) {
            onBackPressed();
        } else if (num != null && num.intValue() == R.id.rollbackBtn) {
            d.e.delete();
            Object systemService = getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                activityManager = (ActivityManager) systemService;
            }
            if (activityManager != null) {
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
                f.e(runningAppProcesses, "getRunningAppProcesses(...)");
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    Process.killProcess(runningAppProcessInfo.pid);
                }
            }
        } else if (num != null && num.intValue() == R.id.checkUpdateBtn) {
            a aVar = a.C0015a.f1061a;
            if (aVar != null) {
                aVar.d();
            }
        } else if (num != null && num.intValue() == R.id.checkUpdateInPlugin) {
            Object safeCall$default = HostBridge.safeCall$default(y2.f.f4785a, "checkPluginUpdate", null, 2, null);
            if (f.a(Boolean.TRUE, safeCall$default)) {
                Toast.makeText(this, "checkPluginUpdate called", 1).show();
                return;
            }
            Log.w("PlugUpd.Host", "fail to call checkPluginUpdate from host, ex: " + safeCall$default);
            Toast.makeText(this, "fail to call: " + safeCall$default, 1).show();
        } else if (num != null && num.intValue() == R.id.showFileInfoBtn) {
            StringBuilder sb = new StringBuilder();
            File appDir = AppCacheFolderManager.getAppDir(new File(getFilesDir().getPath() + "/ShadowPluginManager", "UnpackedPlugin"), "shadow");
            f.c(appDir);
            g.a(appDir, sb, 0, "");
            StringBuilder sb2 = new StringBuilder();
            File file = d.f1200b;
            f.e(file, "runningConfigFile");
            a("runningConfig", file, sb2);
            File file2 = d.f1202d;
            f.e(file2, "newConfigFile");
            a("newConfig", file2, sb2);
            File file3 = d.f1201c;
            f.e(file3, "downloadedConfigFile");
            a("downloadedConfig", file3, sb2);
            TextView textView = this.f1059a;
            if (textView != null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(sb2.toString());
                sb3.append("newPluginFile=");
                File file4 = d.f1199a;
                if (file4 == null || !file4.exists()) {
                    str = "";
                } else {
                    try {
                        str = g.c(file4);
                    } catch (Exception e) {
                        str = e.toString();
                    }
                }
                sb3.append(str);
                sb3.append("\nrunOkFile=");
                sb3.append(d.e.exists());
                sb3.append("\ncanNotUpdateVersion=");
                sb3.append(d.f1204g.getString("KEY_CANNOT_UPDATE_VERSION", ""));
                sb3.append("\n插件文件夹：\n");
                sb3.append((Object) sb);
                textView.setText(sb3.toString());
            }
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_update_control);
        this.f1059a = (TextView) findViewById(R.id.textView);
        findViewById(R.id.rollbackBtn);
        findViewById(R.id.checkUpdateBtn);
        findViewById(R.id.showFileInfoBtn);
        PluginManager a6 = MyApplication.a();
        f.d(a6, "null cannot be cast to non-null type com.tencent.shadow.dynamic.impl.MyPluginManager");
        MyPluginManager myPluginManager = (MyPluginManager) a6;
    }
}

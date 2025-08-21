package o;

import android.util.Base64;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.R;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import o.xq5;
/* loaded from: classes4.dex */
public final class xq5 implements ya0 {
    public static final a a = new a(null);
    public static final String b = "pinterest.com";
    public static final Pattern c = Pattern.compile("data:image/(.*);base64,.*$");

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public static final void g(TaskInfoDBUtils.m mVar) {
            if (mVar != null && mVar.a) {
                q18.c(new Runnable() { // from class: o.vq5
                    @Override // java.lang.Runnable
                    public final void run() {
                        xq5.a.h();
                    }
                });
            } else {
                q18.c(new Runnable() { // from class: o.wq5
                    @Override // java.lang.Runnable
                    public final void run() {
                        xq5.a.i();
                    }
                });
            }
        }

        public static final void h() {
            q48.l(GlobalConfig.getAppContext(), R.string.toast_file_exist);
        }

        public static final void i() {
            q48.l(GlobalConfig.getAppContext(), R.string.start_download);
        }

        public final xa0 e(String str, String str2) {
            FileOutputStream fileOutputStream;
            try {
                Matcher matcher = xq5.c.matcher(str2);
                if (!matcher.find()) {
                    return null;
                }
                String group = matcher.group(1);
                if (group == null) {
                    group = "";
                }
                String str3 = "image/" + group;
                String y = q99.y("", q99.E(str3));
                byte[] decode = Base64.decode(new Regex("data:image/" + group + ";base64,").replaceFirst(str2, ""), 0);
                cr3.e(decode, "decode(\n          base64…\"),\n          0\n        )");
                String str4 = "Pinterest" + System.currentTimeMillis();
                File file = new File(y, str4 + "." + group);
                fileOutputStream = new FileOutputStream(file, false);
                try {
                    fileOutputStream.write(decode);
                    String a = lg4.a(GlobalConfig.getAppContext(), file.getAbsolutePath());
                    cr3.e(a, "md5");
                    String absolutePath = file.getAbsolutePath();
                    cr3.e(absolutePath, "file.absolutePath");
                    cr3.e(y, "downloadDir");
                    f(str, a, absolutePath, y, str4);
                    String absolutePath2 = file.getAbsolutePath();
                    cr3.e(absolutePath2, "file.absolutePath");
                    return new xa0(str, absolutePath2, str3);
                } catch (Exception unused) {
                    jd3.b(fileOutputStream);
                    return null;
                }
            } catch (Exception unused2) {
                fileOutputStream = null;
            }
        }

        public final void f(String str, String str2, String str3, String str4, String str5) {
            TaskInfo taskInfo = new TaskInfo(TaskInfo.TaskType.TASK_BLOB);
            taskInfo.w = str2;
            taskInfo.Q(str);
            taskInfo.k = str5;
            taskInfo.l = str3;
            taskInfo.i = TaskInfo.TaskStatus.PENDING;
            taskInfo.r = DownloadInfo.ContentType.IMAGE;
            taskInfo.B = TaskInfo.ContentType.IMAGE;
            taskInfo.x = true;
            taskInfo.f487o = str3;
            taskInfo.d = new File(str3).length();
            taskInfo.P(str3);
            TaskInfoDBUtils.l(taskInfo, null, str4, taskInfo.k, new TaskInfoDBUtils.n() { // from class: o.uq5
                @Override // com.snaptube.taskManager.provider.TaskInfoDBUtils.n
                public final void a(TaskInfoDBUtils.m mVar) {
                    xq5.a.g(mVar);
                }
            });
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.ya0
    public boolean a(String str) {
        cr3.f(str, "url");
        return StringsKt__StringsKt.R(str, b, false, 2, null);
    }

    @Override // o.ya0
    public String b(String str) {
        cr3.f(str, "url");
        return "javascript: var xhr = new XMLHttpRequest();xhr.open('GET', '" + str + "', true);xhr.responseType = 'blob';xhr.onload = function(e) {    if (this.status == 200) {        var blobFile = this.response;        var reader = new FileReader();        reader.readAsDataURL(blobFile);        reader.onloadend = function() {            base64data = reader.result;            BlobDownloader.getBase64FromBlobData(base64data, '" + str + "');        }    }};xhr.send();";
    }

    @Override // o.ya0
    public xa0 c(String str, String str2) {
        cr3.f(str, "url");
        cr3.f(str2, "base64");
        return a.e(str, str2);
    }
}

package com.snaptube.premium.history;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.history.data.HistoryRepository;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.datasets.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.b;
import o.cr3;
import o.di2;
import o.i14;
import o.ng4;
import o.og8;
import o.tu2;
import o.y23;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class DownloadHistoryHelper {
    public static final DownloadHistoryHelper a = new DownloadHistoryHelper();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.premium.history.DownloadHistoryHelper$repository$2
        @Override // o.tu2
        @NotNull
        public final HistoryRepository invoke() {
            return new HistoryRepository(null, 1, null);
        }
    });

    public static final void d(List list) {
        cr3.f(list, "taskList");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            y23 b2 = a.b((TaskInfo) it2.next());
            if (b2 != null) {
                arrayList.add(b2);
            }
        }
        a.i().b(arrayList);
    }

    public static final List f() {
        List d = a.i().d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : d) {
            if (di2.v((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final void j(TaskInfo taskInfo) {
        cr3.f(taskInfo, "task");
        DownloadHistoryHelper downloadHistoryHelper = a;
        y23 b2 = downloadHistoryHelper.b(taskInfo);
        if (b2 != null) {
            downloadHistoryHelper.i().f(b2);
        }
    }

    public static final void o(TaskInfo taskInfo) {
        cr3.f(taskInfo, "task");
        DownloadHistoryHelper downloadHistoryHelper = a;
        y23 b2 = downloadHistoryHelper.b(taskInfo);
        if (b2 != null) {
            downloadHistoryHelper.i().g(b2);
        }
    }

    public final TaskInfo a(y23 y23Var) {
        long j;
        cr3.f(y23Var, "history");
        TaskInfo.b s = new TaskInfo.b().t(y23Var.m()).e(h(y23Var.i())).d(g(y23Var.i())).o(y23Var.c()).j(y23Var.g(), false).h(y23Var.j()).s(y23Var.a());
        boolean z = true;
        if (y23Var.n() != 1) {
            z = false;
        }
        TaskInfo a2 = s.l(z).m(y23Var.d()).a();
        File file = new File(y23Var.j());
        if (file.exists()) {
            j = file.length();
        } else {
            j = 0;
        }
        a2.d = j;
        a2.m = y23Var.b() / 1000;
        a2.i = TaskInfo.TaskStatus.FINISH;
        a2.c = 100;
        a2.t = false;
        a2.f487o = y23Var.c();
        cr3.e(a2, "Builder().setTitle(histo…story.downloadUrl\n      }");
        return a2;
    }

    public final y23 b(TaskInfo taskInfo) {
        a aVar;
        String str = null;
        if (!l(taskInfo)) {
            return null;
        }
        String n = taskInfo.n();
        cr3.e(n, "task.referrer");
        String c = c(n);
        String str2 = taskInfo.k;
        long m = m(taskInfo);
        String n2 = taskInfo.n();
        int ordinal = taskInfo.B.ordinal();
        long currentTimeMillis = System.currentTimeMillis();
        String n3 = n(taskInfo);
        String str3 = taskInfo.p;
        String i = taskInfo.i();
        String str4 = taskInfo.l;
        if (taskInfo instanceof a) {
            aVar = (a) taskInfo;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            str = aVar.r0;
        }
        if (str == null) {
            str = "";
        }
        String str5 = str;
        boolean z = taskInfo.G;
        String str6 = taskInfo.n0;
        long j = taskInfo.s;
        cr3.e(str2, "title");
        cr3.e(n2, "referrer");
        cr3.e(i, "filePath");
        return new y23(c, str2, m, ordinal, currentTimeMillis, n2, i, n3, str3, str4, str5, z ? 1 : 0, str6, j);
    }

    public final String c(String str) {
        try {
            String e = ng4.e(str);
            cr3.e(e, "{\n      MD5Utils.md5Digest(source)\n    }");
            return e;
        } catch (Exception unused) {
            return String.valueOf(str.hashCode());
        }
    }

    public final y23 e(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        return i().c(str);
    }

    public final DownloadInfo.ContentType g(int i) {
        if (i == TaskInfo.ContentType.VIDEO.ordinal()) {
            return DownloadInfo.ContentType.VIDEO;
        }
        if (i == TaskInfo.ContentType.AUDIO.ordinal()) {
            return DownloadInfo.ContentType.AUDIO;
        }
        if (i == TaskInfo.ContentType.IMAGE.ordinal()) {
            return DownloadInfo.ContentType.IMAGE;
        }
        if (i == TaskInfo.ContentType.APK.ordinal()) {
            return DownloadInfo.ContentType.APP;
        }
        return DownloadInfo.ContentType.UNKNOWN;
    }

    public final TaskInfo.ContentType h(int i) {
        TaskInfo.ContentType contentType = TaskInfo.ContentType.VIDEO;
        if (i != contentType.ordinal()) {
            TaskInfo.ContentType contentType2 = TaskInfo.ContentType.AUDIO;
            if (i != contentType2.ordinal()) {
                TaskInfo.ContentType contentType3 = TaskInfo.ContentType.IMAGE;
                if (i != contentType3.ordinal()) {
                    TaskInfo.ContentType contentType4 = TaskInfo.ContentType.APK;
                    if (i != contentType4.ordinal()) {
                        TaskInfo.ContentType contentType5 = TaskInfo.ContentType.SELF_UPGRADE_APK;
                        if (i != contentType5.ordinal()) {
                            TaskInfo.ContentType contentType6 = TaskInfo.ContentType.PLUGIN;
                            if (i != contentType6.ordinal()) {
                                TaskInfo.ContentType contentType7 = TaskInfo.ContentType.PATCH;
                                if (i != contentType7.ordinal()) {
                                    TaskInfo.ContentType contentType8 = TaskInfo.ContentType.EXTENSION;
                                    if (i != contentType8.ordinal()) {
                                        TaskInfo.ContentType contentType9 = TaskInfo.ContentType.LYRIC;
                                        if (i != contentType9.ordinal()) {
                                            return TaskInfo.ContentType.UNKNOWN;
                                        }
                                        return contentType9;
                                    }
                                    return contentType8;
                                }
                                return contentType7;
                            }
                            return contentType6;
                        }
                        return contentType5;
                    }
                    return contentType4;
                }
                return contentType3;
            }
            return contentType2;
        }
        return contentType;
    }

    public final HistoryRepository i() {
        return (HistoryRepository) b.getValue();
    }

    public final boolean k(TaskInfo.ContentType contentType) {
        if (contentType != TaskInfo.ContentType.VIDEO && contentType != TaskInfo.ContentType.IMAGE && contentType != TaskInfo.ContentType.APK && contentType != TaskInfo.ContentType.AUDIO) {
            return false;
        }
        return true;
    }

    public final boolean l(TaskInfo taskInfo) {
        String str;
        String i;
        if (taskInfo.x) {
            TaskInfo.ContentType contentType = taskInfo.B;
            cr3.e(contentType, "task.contentType2");
            if (k(contentType) && (str = taskInfo.k) != null && str.length() > 0) {
                String n = taskInfo.n();
                cr3.e(n, "task.referrer");
                if (n.length() > 0 && (i = taskInfo.i()) != null && i.length() > 0 && !TextUtils.equals(taskInfo.p, "extract_audio")) {
                    return true;
                }
            }
        }
        return false;
    }

    public final long m(TaskInfo taskInfo) {
        File file = new File(taskInfo.i());
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    public final String n(TaskInfo taskInfo) {
        if (taskInfo.B == TaskInfo.ContentType.APK) {
            return "";
        }
        String f = og8.f(taskInfo.n());
        cr3.e(f, "{\n      UrlUtil.getFilte…urce(task.referrer)\n    }");
        return f;
    }
}

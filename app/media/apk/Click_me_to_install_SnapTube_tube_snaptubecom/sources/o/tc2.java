package o;

import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.download.utils.StorageUtil;
import java.io.File;
import java.util.Map;
/* loaded from: classes4.dex */
public class tc2 {
    public static long a(long j, float f) {
        if (f > 0.0f) {
            return ((float) j) / f;
        }
        return 0L;
    }

    public static void b(String str, String str2, String str3) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task").setAction(str).setProperty("error", str3).setProperty("signature", str2);
        bo6.K().g(reportPropertyBuilder);
    }

    public static void c(TaskInfo taskInfo, String str, long j, String str2, String str3) {
        d(taskInfo, str, j, str2, str3, 0L);
    }

    public static void d(TaskInfo taskInfo, String str, long j, String str2, String str3, long j2) {
        boolean z;
        if (taskInfo == null) {
            ProductionEnv.throwExceptForDebugging(new Throwable("ffmpeg taskinfo is null action: " + str + " status: " + str2 + " runTimeInMillis: " + j + " details: " + str3));
        } else if (taskInfo.b != TaskInfo.TaskType.UNKNOWN) {
            long currentTimeMillis = (System.currentTimeMillis() / 1000) - taskInfo.m;
            TaskInfo.ContentType contentType = taskInfo.B;
            if (contentType == null) {
                contentType = TaskInfo.ContentType.UNKNOWN;
            }
            File parentFile = new File(taskInfo.i()).getParentFile();
            if (parentFile != null) {
                z = di2.v(parentFile.getAbsolutePath());
            } else {
                z = false;
            }
            boolean o2 = StorageUtil.o(taskInfo.i());
            long e = e(j2, taskInfo.i());
            long a = a(e, ((float) j) / 1000.0f);
            ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
            reportPropertyBuilder.setEventName("Task").setAction(str).setProperty("category", taskInfo.e()).setProperty("error", str3).setProperty("signature", str2).setProperty(IntentUtil.DURATION, Long.valueOf(j)).setProperty("speed", Long.valueOf(a)).setProperty("file_size", Long.valueOf(e)).setProperty("download_duration", Long.valueOf(currentTimeMillis)).setProperty("content_url", taskInfo.n()).setProperty("file_type", contentType.name()).setProperty("format_tag", bw2.k(taskInfo.p)).setProperty("file_extension", di2.C(taskInfo.i())).setProperty("dir_exists", String.valueOf(z)).setProperty("fail_times", Integer.valueOf(taskInfo.C)).setProperty("removable_disk", String.valueOf(o2)).setProperty(SiteExtractLog.INFO_HOST, og8.j(taskInfo.n())).setProperty("is_batch_download", Boolean.valueOf(taskInfo.f0)).setProperty(GuardianManager.COUNT, Integer.valueOf(taskInfo.g0));
            Map o3 = taskInfo.o();
            if (o3 != null) {
                for (Map.Entry entry : o3.entrySet()) {
                    if (((String) entry.getKey()).equals(Format.Fields.ORIGIN_TAG)) {
                        reportPropertyBuilder.setProperty((String) entry.getKey(), entry.getValue());
                    }
                }
            }
            if (z) {
                long y = di2.y(parentFile.getAbsolutePath());
                reportPropertyBuilder.setProperty("free_size", String.valueOf(StorageUtil.r(y))).setProperty("shortage_size", String.valueOf(StorageUtil.r(taskInfo.d - y)));
            }
            bo6.K().g(reportPropertyBuilder);
        }
    }

    public static long e(long j, String str) {
        if (j > 0) {
            return j;
        }
        if (str != null) {
            File file = new File(str);
            if (file.exists() && file.length() > 0) {
                return file.length();
            }
        }
        return 0L;
    }
}

package o;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import o.t27;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.work.AppCacheScanWorker;
import snap.clean.boost.fast.security.master.work.OverallScanWorker;
/* loaded from: classes2.dex */
public abstract class ms0 {
    public static final t27 a(Map map, int i) {
        cr3.f(map, "<this>");
        GarbageType garbageType = GarbageType.TYPE_APK;
        Pair a = ca8.a(garbageType, "scan_apk_junk_size");
        GarbageType garbageType2 = GarbageType.TYPE_AD;
        Pair a2 = ca8.a(garbageType2, "scan_ad_junk_size");
        GarbageType garbageType3 = GarbageType.TYPE_TEMP;
        Pair a3 = ca8.a(garbageType3, "scan_temp_junk_size");
        GarbageType garbageType4 = GarbageType.TYPE_COMPRESSED_FILE;
        Pair a4 = ca8.a(garbageType4, "compressed_files_size");
        GarbageType garbageType5 = GarbageType.TYPE_EMPTY_DIR;
        Pair a5 = ca8.a(garbageType5, "empty_folders_size");
        GarbageType garbageType6 = GarbageType.TYPE_LARGE_FILE_IMAGE;
        Pair a6 = ca8.a(garbageType6, "image_file_size");
        GarbageType garbageType7 = GarbageType.TYPE_LARGE_FILE_VIDEO;
        Pair a7 = ca8.a(garbageType7, "video_file_size");
        GarbageType garbageType8 = GarbageType.TYPE_LARGE_FILE_AUDIO;
        Pair a8 = ca8.a(garbageType8, "voice_file_size");
        GarbageType garbageType9 = GarbageType.TYPE_TRASH;
        Pair a9 = ca8.a(garbageType9, "trash_file_size");
        GarbageType garbageType10 = GarbageType.TYPE_THUMB;
        Pair a10 = ca8.a(garbageType10, "thumbnail_file_size");
        GarbageType garbageType11 = GarbageType.TYPE_APP_CACHE;
        Pair a11 = ca8.a(garbageType11, "scan_app_cache_size");
        GarbageType garbageType12 = GarbageType.TYPE_APP_FILE;
        Pair a12 = ca8.a(garbageType12, "scan_app_file_junk_size");
        GarbageType garbageType13 = GarbageType.TYPE_APP_CACHE_IN_SYSTEM;
        Pair a13 = ca8.a(garbageType13, "scan_system_cache_size");
        GarbageType garbageType14 = GarbageType.TYPE_UNINSTALL;
        Map j = kotlin.collections.d.j(a, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, ca8.a(garbageType14, "scan_uninstall_junk_size"));
        Map j2 = kotlin.collections.d.j(ca8.a(garbageType, "apk_task_amount"), ca8.a(garbageType2, "ad_task_amount"), ca8.a(garbageType3, "temp_task_amount"), ca8.a(garbageType4, "compressed_files_task_amount"), ca8.a(garbageType5, "empty_folders_task_amount"), ca8.a(garbageType6, "image_task_amount"), ca8.a(garbageType7, "video_task_amount"), ca8.a(garbageType8, "voice_task_amount"), ca8.a(garbageType9, "trash_task_amount"), ca8.a(garbageType10, "thumbnail_task_amount"), ca8.a(garbageType11, "app_cache_task_amount"), ca8.a(garbageType12, "app_file_task_amount"), ca8.a(garbageType13, "app_cache_in_system_amount"), ca8.a(garbageType14, "uninstall_task_amount"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long j3 = 0;
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            GarbageType garbageType15 = (GarbageType) entry.getKey();
            Pair a14 = ((t68) entry.getValue()).a();
            if (garbageType15 != GarbageType.TYPE_LARGE_FILE_IMAGE && garbageType15 != GarbageType.TYPE_LARGE_FILE_VIDEO && garbageType15 != GarbageType.TYPE_LARGE_FILE_AUDIO) {
                j3 += ((Number) a14.getFirst()).longValue();
                i2 += ((Number) a14.getSecond()).intValue();
            }
            Map map2 = j;
            String str = (String) map2.get(garbageType15);
            if (str != null) {
                linkedHashMap.put(str, Float.valueOf(rs.a(((Number) a14.getFirst()).longValue())));
            }
            String str2 = (String) j2.get(garbageType15);
            if (str2 != null) {
                linkedHashMap2.put(str2, a14.getSecond());
            }
            j = map2;
        }
        t27.a aVar = t27.e;
        if (i == aVar.c()) {
            linkedHashMap.put("over_scan_file_size", Float.valueOf(rs.a(j3)));
            linkedHashMap2.put("over_scan_file_amount", Integer.valueOf(i2));
        } else if (i == aVar.a()) {
            linkedHashMap.put("app_cache_scan_file_size", Float.valueOf(rs.a(j3)));
            linkedHashMap2.put("app_cache_scan_file_amount", Integer.valueOf(i2));
        } else if (i == aVar.d()) {
            linkedHashMap.put("rule_scan_file_size", Float.valueOf(rs.a(j3)));
            linkedHashMap2.put("rule_scan_file_amount", Integer.valueOf(i2));
        }
        return new t27(linkedHashMap, linkedHashMap2, j3, i2);
    }

    public static final t27 b(Map map, int i) {
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        cr3.f(map, "<this>");
        if (i == t27.e.e()) {
            z = true;
        } else {
            z = false;
        }
        GarbageType garbageType = GarbageType.TYPE_APK;
        if (z) {
            str = "scan_apk_junk_size";
        } else {
            str = "clean_apk_junk_size";
        }
        Pair a = ca8.a(garbageType, str);
        GarbageType garbageType2 = GarbageType.TYPE_AD;
        if (z) {
            str2 = "scan_ad_junk_size";
        } else {
            str2 = "clean_ad_junk_size";
        }
        Pair a2 = ca8.a(garbageType2, str2);
        GarbageType garbageType3 = GarbageType.TYPE_TEMP;
        if (z) {
            str3 = "scan_temp_junk_size";
        } else {
            str3 = "clean_temp_junk_size";
        }
        Pair a3 = ca8.a(garbageType3, str3);
        GarbageType garbageType4 = GarbageType.TYPE_COMPRESSED_FILE;
        if (z) {
            str4 = "compressed_files_size";
        } else {
            str4 = "clean_compressed_files_size";
        }
        Pair a4 = ca8.a(garbageType4, str4);
        GarbageType garbageType5 = GarbageType.TYPE_EMPTY_DIR;
        if (z) {
            str5 = "empty_folders_size";
        } else {
            str5 = "clean_empty_folders_size";
        }
        Pair a5 = ca8.a(garbageType5, str5);
        GarbageType garbageType6 = GarbageType.TYPE_LARGE_FILE_IMAGE;
        Pair a6 = ca8.a(garbageType6, "image_file_size");
        GarbageType garbageType7 = GarbageType.TYPE_LARGE_FILE_VIDEO;
        Pair a7 = ca8.a(garbageType7, "video_file_size");
        GarbageType garbageType8 = GarbageType.TYPE_LARGE_FILE_AUDIO;
        Pair a8 = ca8.a(garbageType8, "voice_file_size");
        GarbageType garbageType9 = GarbageType.TYPE_TRASH;
        if (z) {
            str6 = "trash_file_size";
        } else {
            str6 = "clean_trash_file_size";
        }
        Pair a9 = ca8.a(garbageType9, str6);
        GarbageType garbageType10 = GarbageType.TYPE_THUMB;
        if (z) {
            str7 = "thumbnail_file_size";
        } else {
            str7 = "clean_thumbnail_file_size";
        }
        Pair a10 = ca8.a(garbageType10, str7);
        GarbageType garbageType11 = GarbageType.TYPE_APP_CACHE;
        if (z) {
            str8 = "scan_app_cache_size";
        } else {
            str8 = "clean_app_cache_size";
        }
        Pair a11 = ca8.a(garbageType11, str8);
        GarbageType garbageType12 = GarbageType.TYPE_APP_FILE;
        if (z) {
            str9 = "scan_app_file_junk_size";
        } else {
            str9 = "clean_app_file_junk_size";
        }
        Pair a12 = ca8.a(garbageType12, str9);
        GarbageType garbageType13 = GarbageType.TYPE_APP_CACHE_IN_SYSTEM;
        if (z) {
            str10 = "scan_system_cache_size";
        } else {
            str10 = "clean_system_cache_size";
        }
        Pair a13 = ca8.a(garbageType13, str10);
        GarbageType garbageType14 = GarbageType.TYPE_UNINSTALL;
        if (z) {
            str11 = "scan_uninstall_junk_size";
        } else {
            str11 = "clean_uninstall_junk_size";
        }
        Map j = kotlin.collections.d.j(a, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, ca8.a(garbageType14, str11));
        Map j2 = kotlin.collections.d.j(ca8.a(garbageType, "apk_task_amount"), ca8.a(garbageType2, "ad_task_amount"), ca8.a(garbageType3, "temp_task_amount"), ca8.a(garbageType4, "compressed_files_task_amount"), ca8.a(garbageType5, "empty_folders_task_amount"), ca8.a(garbageType6, "image_task_amount"), ca8.a(garbageType7, "video_task_amount"), ca8.a(garbageType8, "voice_task_amount"), ca8.a(garbageType9, "trash_task_amount"), ca8.a(garbageType10, "thumbnail_task_amount"), ca8.a(garbageType11, "app_cache_task_amount"), ca8.a(garbageType12, "app_file_task_amount"), ca8.a(garbageType13, "app_cache_in_system_amount"), ca8.a(garbageType14, "uninstall_task_amount"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long j3 = 0;
        int i2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            GarbageType garbageType15 = (GarbageType) entry.getKey();
            Pair a14 = ((u68) entry.getValue()).a();
            if (garbageType15 != GarbageType.TYPE_LARGE_FILE_IMAGE && garbageType15 != GarbageType.TYPE_LARGE_FILE_VIDEO && garbageType15 != GarbageType.TYPE_LARGE_FILE_AUDIO) {
                j3 += ((Number) a14.getFirst()).longValue();
                i2 += ((Number) a14.getSecond()).intValue();
            }
            String str12 = (String) j.get(garbageType15);
            if (str12 != null) {
                linkedHashMap.put(str12, Float.valueOf(rs.a(((Number) a14.getFirst()).longValue())));
            }
            String str13 = (String) j2.get(garbageType15);
            if (str13 != null) {
                linkedHashMap2.put(str13, a14.getSecond());
            }
        }
        t27.a aVar = t27.e;
        if (i == aVar.e()) {
            linkedHashMap.put("total_scan_size", Float.valueOf(rs.a(j3)));
            linkedHashMap2.put("task_amount", Integer.valueOf(i2));
        } else if (i == aVar.b()) {
            linkedHashMap.put("total_clean_size", Float.valueOf(rs.a(j3)));
            linkedHashMap2.put("task_amount", Integer.valueOf(i2));
        } else if (i == aVar.c()) {
            linkedHashMap.put("over_scan_file_size", Float.valueOf(rs.a(j3)));
            linkedHashMap2.put("over_scan_file_amount", Integer.valueOf(i2));
        } else if (i == aVar.a()) {
            linkedHashMap.put("app_cache_scan_file_size", Float.valueOf(rs.a(j3)));
            linkedHashMap2.put("app_cache_scan_file_amount", Integer.valueOf(i2));
        } else if (i == aVar.d()) {
            linkedHashMap.put("rule_scan_file_size", Float.valueOf(rs.a(j3)));
            linkedHashMap2.put("rule_scan_file_amount", Integer.valueOf(i2));
        }
        return new t27(linkedHashMap, linkedHashMap2, j3, i2);
    }

    public static final t27 c(t27... t27VarArr) {
        cr3.f(t27VarArr, "info");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        long j = 0;
        int i = 0;
        for (t27 t27Var : t27VarArr) {
            for (Map.Entry entry : t27Var.g().entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            for (Map.Entry entry2 : t27Var.f().entrySet()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
            j += t27Var.i();
            i += t27Var.h();
        }
        return new t27(linkedHashMap, linkedHashMap2, j, i);
    }

    public static final void d(String str, long j) {
        long elapsedRealtime;
        cr3.f(str, "from");
        if (j == 0) {
            elapsedRealtime = tb6.d(OverallScanWorker.Companion.a(), AppCacheScanWorker.Companion.a());
        } else {
            elapsedRealtime = SystemClock.elapsedRealtime() - j;
        }
        long j2 = elapsedRealtime;
        mt b = OverallScanWorker.Companion.b();
        t27.a aVar = t27.e;
        t27 c = c(a(b, aVar.c()), a(AppCacheScanWorker.Companion.b(), aVar.a()));
        ir0.L("clean_pre_scan_end", j2, Float.valueOf(rs.a(c.i())), c.h(), str, c.g(), c.f());
    }
}

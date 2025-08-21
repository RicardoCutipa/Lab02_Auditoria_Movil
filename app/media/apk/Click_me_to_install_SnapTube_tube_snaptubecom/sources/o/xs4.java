package o;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
/* loaded from: classes5.dex */
public abstract class xs4 {
    public static final HashMap a = new HashMap();
    public static final HashMap b;
    public static final List c;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        ArrayList arrayList = new ArrayList(4);
        c = arrayList;
        arrayList.add("dcim/.thumbnails");
        arrayList.add("pictures/.thumbnails");
        arrayList.add("movies/.thumbnails");
        arrayList.add("music/.thumbnails");
        hashMap.put("asm", "text/x-asm");
        hashMap.put("def", "text/plain");
        hashMap.put("in", "text/plain");
        hashMap.put(DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "text/plain");
        hashMap.put("list", "text/plain");
        hashMap.put("log", "text/plain");
        hashMap.put("pl", "text/plain");
        hashMap.put("prop", "text/plain");
        hashMap.put("properties", "text/plain");
        hashMap.put(DownloadCommon.DOWNLOAD_REPORT_RETRY_COUNT, "text/plain");
        hashMap.put("epub", "application/epub+zip");
        hashMap.put("ibooks", "application/x-ibooks+zip");
        hashMap.put("ifb", "text/calendar");
        hashMap.put("eml", "message/rfc822");
        hashMap.put("msg", "application/vnd.ms-outlook");
        hashMap.put("ace", "application/x-ace-compressed");
        hashMap.put("bz", "application/x-bzip");
        hashMap.put("bz2", "application/x-bzip2");
        hashMap.put("cab", "application/vnd.ms-cab-compressed");
        hashMap.put("gz", "application/x-gzip");
        hashMap.put("lrf", "application/octet-stream");
        hashMap.put("jar", "application/java-archive");
        hashMap.put("xz", "application/x-xz");
        hashMap.put("Z", "application/x-compress");
        hashMap.put("bat", "application/x-msdownload");
        hashMap.put("ksh", "text/plain");
        hashMap.put(com.mbridge.msdk.foundation.entity.b.JSON_KEY_SH, "application/x-sh");
        hashMap.put("db", "application/octet-stream");
        hashMap.put("db3", "application/octet-stream");
        hashMap.put("otf", "x-font-otf");
        hashMap.put("ttf", "x-font-ttf");
        hashMap.put("psf", "x-font-linux-psf");
        hashMap.put("cgm", "image/cgm");
        hashMap.put("btif", "image/prs.btif");
        hashMap.put("dwg", "image/vnd.dwg");
        hashMap.put("dxf", "image/vnd.dxf");
        hashMap.put("fbs", "image/vnd.fastbidsheet");
        hashMap.put("fpx", "image/vnd.fpx");
        hashMap.put("fst", "image/vnd.fst");
        hashMap.put("mdi", "image/vnd.ms-mdi");
        hashMap.put("npx", "image/vnd.net-fpx");
        hashMap.put("xif", "image/vnd.xiff");
        hashMap.put("pct", "image/x-pict");
        hashMap.put("pic", "image/x-pict");
        hashMap.put("adp", "audio/adpcm");
        hashMap.put("au", "audio/basic");
        hashMap.put("snd", "audio/basic");
        hashMap.put("m2a", MimeTypes.AUDIO_MPEG);
        hashMap.put("m3a", MimeTypes.AUDIO_MPEG);
        hashMap.put("oga", "audio/ogg");
        hashMap.put("spx", "audio/ogg");
        hashMap.put("aac", "audio/x-aac");
        hashMap.put("mka", "audio/x-matroska");
        hashMap.put("jpgv", "video/jpeg");
        hashMap.put("jpgm", "video/jpm");
        hashMap.put("jpm", "video/jpm");
        hashMap.put("mj2", "video/mj2");
        hashMap.put("mjp2", "video/mj2");
        hashMap.put("mpa", MimeTypes.VIDEO_MPEG);
        hashMap.put("ogv", "video/ogg");
        hashMap.put("flv", "video/x-flv");
        hashMap.put("mkv", "video/x-matroska");
    }

    public static String a(String str) {
        return str.substring(str.lastIndexOf(File.separatorChar) + 1);
    }

    public static boolean b(File file) {
        return gi2.e(file.getAbsolutePath()).endsWith(".apk");
    }

    public static boolean c(String str) {
        return str.endsWith(".apk");
    }

    public static boolean d(String str) {
        if (!str.endsWith(".bz") && !str.endsWith(".bza") && !str.endsWith(".car") && !str.endsWith(".gz") && !str.endsWith(".rar") && !str.endsWith(".rz") && !str.endsWith(".tar") && !str.endsWith(".tbz") && !str.endsWith(".tbz2") && !str.endsWith(".tgz") && !str.endsWith(".7z") && !str.endsWith(".zip") && !str.endsWith(".zz")) {
            return false;
        }
        return true;
    }

    public static boolean e(String str) {
        if (!str.endsWith(".log") && !str.endsWith(".xlog")) {
            return false;
        }
        return true;
    }

    public static boolean f(String str) {
        if (!str.endsWith(".tmp") && !str.endsWith(".temp") && !str.endsWith(".cache")) {
            return false;
        }
        return true;
    }

    public static boolean g(String str) {
        for (String str2 : c) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(String str) {
        if (!str.contains("trash") && !str.contains("recycle")) {
            return false;
        }
        return true;
    }

    public static boolean i(String str) {
        if (!str.endsWith(".trash") && !a(str).startsWith(".trash")) {
            return false;
        }
        return true;
    }
}

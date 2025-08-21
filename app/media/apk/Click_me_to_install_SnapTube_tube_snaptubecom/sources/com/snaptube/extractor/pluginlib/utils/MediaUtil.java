package com.snaptube.extractor.pluginlib.utils;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.video.videoextractor.impl.facebook.FacebookCodec;
import com.snaptube.video.videoextractor.impl.instagram.InstagramCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import o.dd2;
/* loaded from: classes3.dex */
public abstract class MediaUtil {
    public static final String[] a;
    public static final String[] b;
    public static final String[] c;
    public static final String[] d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static final Set h;

    /* loaded from: classes3.dex */
    public enum MediaType {
        UNKNOWN,
        VIDEO,
        AUDIO,
        IMAGE,
        MOVIE
    }

    static {
        String[] strArr = {"avi", "mov", "asf", "wmv", DownloadInfo.EXT_MP4, "3gp", "gp3", "mkv", "flv", "f4v", "rmvb", "rm", "asx", "mpg", "mpeg", "m4v", CampaignEx.JSON_KEY_ST_TS};
        a = strArr;
        String[] strArr2 = {"wma", "mp3", "wav", "aac", "ape", "m4a", "ogg", "spf", "flac"};
        b = strArr2;
        String[] strArr3 = {"jpg", "jpeg", "gif", "png", "bmp", "webp"};
        c = strArr3;
        String[] strArr4 = {"amr", "wma", "avi", "asf", "rm", "rmvb", "dat"};
        d = strArr4;
        HashSet hashSet = new HashSet();
        e = hashSet;
        HashSet hashSet2 = new HashSet();
        f = hashSet2;
        HashSet hashSet3 = new HashSet();
        g = hashSet3;
        HashSet hashSet4 = new HashSet();
        h = hashSet4;
        hashSet.addAll(Arrays.asList(strArr));
        hashSet2.addAll(Arrays.asList(strArr2));
        hashSet3.addAll(Arrays.asList(strArr3));
        hashSet4.addAll(Arrays.asList(strArr4));
    }

    public static String a(String str) {
        int lastIndexOf;
        if (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(".")) < 0 || lastIndexOf >= str.length() - 1) {
            return "";
        }
        return str.substring(lastIndexOf + 1).toUpperCase();
    }

    public static String b(String str) {
        if (!TextUtils.isEmpty(str)) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
            if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                return c(str);
            }
            return mimeTypeFromExtension;
        }
        return "";
    }

    public static String c(String str) {
        if (e.contains(str)) {
            return "video/" + str;
        } else if (f.contains(str)) {
            return "audio/" + str;
        } else if (g.contains(str)) {
            return "image/" + str;
        } else {
            return null;
        }
    }

    public static boolean d(String str) {
        if (r(str) == MediaType.AUDIO) {
            return true;
        }
        return false;
    }

    public static boolean e(String str) {
        if (r(str) == MediaType.IMAGE) {
            return true;
        }
        return false;
    }

    public static boolean f(String str) {
        return "m4a".equalsIgnoreCase(str);
    }

    public static boolean g(String str) {
        return "mp3".equalsIgnoreCase(str);
    }

    public static boolean h(String str) {
        if (!g(str) && !f(str)) {
            return false;
        }
        return true;
    }

    public static boolean i(String str) {
        if (!g(str) && !f(str) && !m(str)) {
            return false;
        }
        return true;
    }

    public static boolean j(String str) {
        return DownloadInfo.EXT_MP4.equalsIgnoreCase(str);
    }

    public static boolean k(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        File file = new File(str);
        if (!file.exists() || file.length() <= 0) {
            return true;
        }
        long length = new File(str).length();
        String a2 = a(str);
        if (j(a2) && length <= 261) {
            return true;
        }
        if (g(a2) && length <= 266) {
            return true;
        }
        if (m(a2) && length <= 266) {
            return true;
        }
        return false;
    }

    public static boolean l(String str) {
        if (!InstagramCodec.VIDEO_TO_MP3.getTag().equals(str) && !FacebookCodec.FBAudio.VIDEO_TO_MP3.getTag().equals(str) && !dd2.j(str) && !o(str)) {
            return false;
        }
        return true;
    }

    public static boolean m(String str) {
        return "spf".equalsIgnoreCase(str);
    }

    public static boolean n(String str) {
        if (r(str) == MediaType.VIDEO) {
            return true;
        }
        return false;
    }

    public static boolean o(String str) {
        if (!YoutubeCodec.M4A_MOCK_WITH_MP4.getTag().equals(str) && !dd2.k(str)) {
            return false;
        }
        return true;
    }

    public static boolean p(String str) {
        if (!InstagramCodec.VIDEO_TO_MP3.getTag().equals(str) && !FacebookCodec.FBAudio.VIDEO_TO_MP3.getTag().equals(str) && !YoutubeCodec.MP3_MOCK_128K_WITH_MP4.getTag().equals(str)) {
            return false;
        }
        return true;
    }

    public static String q(String str) {
        String extensionFromMimeType;
        int indexOf;
        if (str == null) {
            extensionFromMimeType = null;
        } else {
            extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(str);
        }
        if (TextUtils.isEmpty(extensionFromMimeType) && str != null && (indexOf = str.indexOf(47)) >= 0) {
            extensionFromMimeType = str.substring(indexOf + 1);
        }
        if (!TextUtils.isEmpty(extensionFromMimeType) && !"*".equals(extensionFromMimeType)) {
            return extensionFromMimeType;
        }
        return "dat";
    }

    public static MediaType r(String str) {
        if (TextUtils.isEmpty(str)) {
            return MediaType.UNKNOWN;
        }
        String lowerCase = str.toLowerCase();
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
        if (TextUtils.isEmpty(mimeTypeFromExtension)) {
            mimeTypeFromExtension = c(lowerCase);
        }
        return s(mimeTypeFromExtension);
    }

    public static MediaType s(String str) {
        if (str == null) {
            return MediaType.UNKNOWN;
        }
        if (str.startsWith("video/")) {
            return MediaType.VIDEO;
        }
        if (str.startsWith("audio/")) {
            return MediaType.AUDIO;
        }
        if (str.startsWith("image/")) {
            return MediaType.IMAGE;
        }
        if (str.startsWith("movie/")) {
            return MediaType.MOVIE;
        }
        return MediaType.UNKNOWN;
    }

    public static MediaType t(String str) {
        return r(MimeTypeMap.getFileExtensionFromUrl(str));
    }
}

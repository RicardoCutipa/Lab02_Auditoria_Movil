package o;

import com.snaptube.premium.ffmpegkit.FFmpegKitConfig;
import com.snaptube.premium.ffmpegkit.Level;
/* loaded from: classes4.dex */
public class h15 {
    public static final String[] a = {"avutil", "swscale", "swresample", "avcodec", "avformat", "avfilter", "avdevice"};
    public static final String[] b = {"chromaprint", "openh264", "rubberband", "snappy", "srt", "tesseract", "x265", "zimg", "libilbc"};

    public static boolean a() {
        if (System.getProperty("enable.ffmpeg.kit.test.mode") == null) {
            return true;
        }
        return false;
    }

    public static int b() {
        if (a()) {
            return FFmpegKitConfig.getNativeLogLevel();
        }
        return Level.AV_LOG_DEBUG.getValue();
    }
}

package o;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.taskManager.task.TaskException;
import com.snaptube.video.videoextractor.impl.facebook.FacebookCodec;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class cq2 {
    public static long b(Format format) {
        if (format == null) {
            return 0L;
        }
        if (format.getFileSize() > 0) {
            return format.getFileSize();
        }
        return format.getSize();
    }

    public static long c(List list, Format format) {
        long j = 0;
        if (list == null) {
            if (format == null) {
                return 0L;
            }
            return format.getSize();
        } else if (format == null) {
            return 0L;
        } else {
            Format[] formatArr = null;
            try {
                if (YoutubeCodec.isYoutubeWebMTag(format.getTag())) {
                    formatArr = l(false, list, format);
                } else if (YoutubeCodec.isYoutubeHDTag(format.getTag())) {
                    formatArr = k(false, list, format);
                } else if (bm8.a(format.getTag(), list)) {
                    formatArr = j(list, format);
                }
            } catch (Exception unused) {
            }
            if (formatArr != null) {
                for (Format format2 : formatArr) {
                    if (format2 != null) {
                        j += b(format2);
                    }
                }
                return j;
            }
            return b(format);
        }
    }

    public static TaskInfo d(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return (TaskInfo) Collections.max(list, new Comparator() { // from class: o.bq2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int e;
                e = cq2.e((TaskInfo) obj, (TaskInfo) obj2);
                return e;
            }
        });
    }

    public static /* synthetic */ int e(TaskInfo taskInfo, TaskInfo taskInfo2) {
        return Math.max(i(taskInfo), i(taskInfo2));
    }

    public static String f(Format format) {
        StringBuilder sb = new StringBuilder();
        sb.append("format[");
        if (format != null) {
            sb.append("t=");
            sb.append(format.getTag());
            sb.append(", q=");
            sb.append(format.getQuality());
            sb.append(", a=");
            sb.append(format.getAlias());
            sb.append(", c=");
            sb.append(format.getCodec());
            sb.append(", m=");
            sb.append(format.getMime());
            sb.append(", e=");
            sb.append(format.getExt());
            sb.append(", v=");
            sb.append(format.isValid());
            sb.append("; ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static String g(List list) {
        StringBuilder sb = new StringBuilder();
        sb.append("formats[");
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Format format = (Format) it2.next();
                sb.append("t=");
                sb.append(format.getTag());
                sb.append(", q=");
                sb.append(format.getQuality());
                sb.append(", a=");
                sb.append(format.getAlias());
                sb.append(", c=");
                sb.append(format.getCodec());
                sb.append(", m=");
                sb.append(format.getMime());
                sb.append(", e=");
                sb.append(format.getExt());
                sb.append(", v=");
                sb.append(format.isValid());
                sb.append("; ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static String h(Format format, Format format2, Format format3, List list) {
        return "t:" + f(format) + ", v:" + f(format2) + ", a:" + f(format3) + ", list" + g(list);
    }

    public static int i(TaskInfo taskInfo) {
        YoutubeCodec queryCodec;
        String j = taskInfo.j();
        if (TextUtils.isEmpty(j) || (queryCodec = YoutubeCodec.queryCodec(j)) == null) {
            return 0;
        }
        return Format.getOrder(queryCodec.getQualityId(), queryCodec.getCodecId());
    }

    public static Format[] j(List list, Format format) {
        Format[] formatArr = new Format[2];
        formatArr[0] = format;
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Format format2 = (Format) it2.next();
            if (FacebookCodec.d(format2.getTag())) {
                formatArr[1] = format2;
                break;
            }
        }
        if (formatArr[1] != null) {
            return formatArr;
        }
        throw new TaskException(TaskError.HD_AUDIO_STREAM_NOT_FOUND, null);
    }

    public static Format[] k(boolean z, List list, Format format) {
        Format format2;
        Format[] formatArr = new Format[2];
        Iterator it2 = list.iterator();
        Format format3 = null;
        while (it2.hasNext()) {
            Format format4 = (Format) it2.next();
            if (TextUtils.equals(format4.getTag(), YoutubeCodec.M4A_128K.getTag()) || TextUtils.equals(format4.getTag(), YoutubeCodec.M4A_256K.getTag())) {
                if (format3 == null || format3.getQuality() < format4.getQuality()) {
                    format3 = format4;
                }
            }
        }
        if (format3 != null) {
            formatArr[1] = format3;
            Iterator it3 = list.iterator();
            while (true) {
                if (it3.hasNext()) {
                    format2 = (Format) it3.next();
                    if (TextUtils.equals(format2.getTag(), format.getTag())) {
                        break;
                    }
                } else {
                    format2 = null;
                    break;
                }
            }
            if (format2 != null) {
                if (YoutubeCodec.isYoutubeHDTag(format2.getTag())) {
                    if (z) {
                        YoutubeCodec originCodec = YoutubeCodec.getOriginCodec(format2.getTag());
                        if (originCodec != null) {
                            try {
                                format2 = format2.m77clone();
                                hb9.a(originCodec, format2);
                            } catch (CloneNotSupportedException e) {
                                throw new TaskException(TaskError.CLONE_VIDEO_FORMAT_FAILED, e.toString());
                            }
                        } else {
                            throw new TaskException(TaskError.UNKNOWN_FORMAT, format2.getTag());
                        }
                    }
                    formatArr[0] = format2;
                    return formatArr;
                }
                throw new TaskException(TaskError.UNKNOWN_FORMAT, format2.getTag());
            }
            throw new TaskException(TaskError.HD_VIDEO_FORMAT_NOT_FOUND, null);
        }
        throw new TaskException(TaskError.HD_AUDIO_STREAM_NOT_FOUND, null);
    }

    public static Format[] l(boolean z, List list, Format format) {
        Format format2;
        YoutubeCodec originCodec;
        Format[] formatArr = new Format[2];
        Iterator it2 = list.iterator();
        Format format3 = null;
        while (it2.hasNext()) {
            Format format4 = (Format) it2.next();
            if ((YoutubeCodec.isWebM2Mp3Tag(format4.getTag()) && !YoutubeCodec.isBitrateMockMp3Tag(format4.getTag())) || TextUtils.equals(format4.getMime(), MimeTypes.AUDIO_WEBM)) {
                if (format3 == null || format3.getQuality() < format4.getQuality()) {
                    format3 = format4;
                }
            }
        }
        if (format3 != null) {
            if (z && (originCodec = YoutubeCodec.getOriginCodec(format3.getTag())) != null) {
                hb9.a(originCodec, format3);
            }
            formatArr[1] = format3;
            Iterator it3 = list.iterator();
            while (true) {
                if (it3.hasNext()) {
                    format2 = (Format) it3.next();
                    if (TextUtils.equals(format2.getTag(), format.getTag())) {
                        break;
                    }
                } else {
                    format2 = null;
                    break;
                }
            }
            if (format2 != null) {
                if (YoutubeCodec.isYoutubeWebMTag(format2.getTag())) {
                    if (z) {
                        YoutubeCodec originCodec2 = YoutubeCodec.getOriginCodec(format2.getTag());
                        if (originCodec2 != null) {
                            try {
                                format2 = format2.m77clone();
                                hb9.a(originCodec2, format2);
                            } catch (CloneNotSupportedException e) {
                                throw new TaskException(TaskError.CLONE_VIDEO_FORMAT_FAILED, e.toString());
                            }
                        } else {
                            throw new TaskException(TaskError.UNKNOWN_FORMAT, format2.getTag());
                        }
                    }
                    formatArr[0] = format2;
                    return formatArr;
                }
                throw new TaskException(TaskError.UNKNOWN_FORMAT, format2.getTag());
            }
            throw new TaskException(TaskError.HD_VIDEO_FORMAT_NOT_FOUND, null);
        }
        throw new TaskException(TaskError.HD_AUDIO_STREAM_NOT_FOUND, null);
    }
}

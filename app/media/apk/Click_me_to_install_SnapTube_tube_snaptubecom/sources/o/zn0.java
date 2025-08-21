package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.taskManager.datasets.TaskInfo;
/* loaded from: classes4.dex */
public final class zn0 {
    public static final zn0 a = new zn0();

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MediaUtil.MediaType.values().length];
            try {
                iArr[MediaUtil.MediaType.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaUtil.MediaType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaUtil.MediaType.IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public final String a(Format format) {
        int i;
        if (format != null && format.getMime() != null) {
            MediaUtil.MediaType s = MediaUtil.s(format.getMime());
            if (s == null) {
                i = -1;
            } else {
                i = a.a[s.ordinal()];
            }
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return TaskInfo.ContentType.UNKNOWN.name();
                    }
                    return TaskInfo.ContentType.IMAGE.name();
                }
                return TaskInfo.ContentType.VIDEO.name();
            }
            return TaskInfo.ContentType.AUDIO.name();
        }
        return TaskInfo.ContentType.UNKNOWN.name();
    }
}

package o;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.SparseArray;
import com.snaptube.premium.R;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes4.dex */
public class wx7 {
    public static final SparseArray a;
    public static final a b;

    /* loaded from: classes4.dex */
    public static class a {
        public int a;
        public int b;
        public Bitmap c;

        public a(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    static {
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(TaskInfo.ContentType.AUDIO.ordinal(), new a(R.drawable.bg_files_default_music_cover, R.drawable.ic_music));
        sparseArray.put(TaskInfo.ContentType.VIDEO.ordinal(), new a(R.drawable.bg_files_default_video_cover, R.drawable.ic_youtube));
        sparseArray.put(TaskInfo.ContentType.IMAGE.ordinal(), new a(R.drawable.bg_files_default_image_cover, R.drawable.ic_image));
        b = new a(R.drawable.bg_files_default_other_cover, R.drawable.ic_more_horizontal);
    }

    public static boolean a(TaskInfo taskInfo) {
        if (no5.c()) {
            return true;
        }
        if (taskInfo == null) {
            return false;
        }
        String i = taskInfo.i();
        if (TextUtils.isEmpty(i)) {
            return false;
        }
        File parentFile = new File(i).getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (parentFile != null && parentFile.canWrite()) {
            return true;
        }
        return false;
    }

    public static Bitmap b(TaskInfo taskInfo) {
        a c = c(taskInfo);
        Bitmap bitmap = c.c;
        if (bitmap != null) {
            return bitmap;
        }
        Context c2 = x6.c();
        if (c2 == null) {
            c2 = GlobalConfig.getAppContext();
        }
        Bitmap e = gk3.e(gk3.i(c2, c.a, c.b), Bitmap.Config.ARGB_8888);
        c.c = e;
        return e;
    }

    public static a c(TaskInfo taskInfo) {
        a aVar = (a) a.get(taskInfo.B.ordinal());
        if (aVar == null) {
            return b;
        }
        return aVar;
    }

    public static int d(TaskInfo taskInfo) {
        return c(taskInfo).a;
    }

    public static boolean e(TaskInfo taskInfo) {
        if (taskInfo == null || taskInfo.b != TaskInfo.TaskType.TASK_DIRECT_DOWNLOAD || taskInfo.B != TaskInfo.ContentType.EXTENSION) {
            return false;
        }
        return true;
    }

    public static List f(List list) {
        LinkedList linkedList = new LinkedList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            LocalVideoAlbumInfo S = ((TaskInfo) it2.next()).S();
            if (S != null) {
                linkedList.add(S);
            }
        }
        return linkedList;
    }
}

package o;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.phoenix.card.models.CardViewModel;
import com.phoenix.view.button.SubActionButton;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public class xi0 implements CardViewModel {
    public final TaskInfo a;

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[TaskInfo.ContentType.values().length];
            b = iArr;
            try {
                iArr[TaskInfo.ContentType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[TaskInfo.ContentType.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[TaskInfo.ContentType.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[TaskInfo.ContentType.APK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[TaskInfo.ContentType.PATCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[TaskInfo.TaskStatus.values().length];
            a = iArr2;
            try {
                iArr2[TaskInfo.TaskStatus.FINISH.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[TaskInfo.TaskStatus.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[TaskInfo.TaskStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[TaskInfo.TaskStatus.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[TaskInfo.TaskStatus.WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public xi0(TaskInfo taskInfo) {
        this.a = taskInfo;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public List A(View view) {
        ArrayList arrayList = new ArrayList();
        if (m()) {
            Activity i = vv7.i(view.getContext());
            if (!TextUtils.isEmpty(this.a.n()) && (i instanceof AppCompatActivity)) {
                FragmentManager supportFragmentManager = ((AppCompatActivity) i).getSupportFragmentManager();
                String n = this.a.n();
                TaskInfo taskInfo = this.a;
                dr7.f(i, supportFragmentManager, arrayList, n, taskInfo.k, taskInfo.l, taskInfo.s, "downloading_item");
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new SubActionButton.f(PhoenixApplication.y().getString(R.string.delete), (int) R.drawable.ic_delete, new dh0(this.a, view.getContext())));
        ArrayList arrayList3 = new ArrayList();
        if (!arrayList.isEmpty()) {
            arrayList3.add(arrayList);
        }
        if (!arrayList2.isEmpty()) {
            arrayList3.add(arrayList2);
        }
        return arrayList3;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public List C() {
        return null;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public /* synthetic */ boolean E(View view) {
        return wi0.a(this, view);
    }

    @Override // com.phoenix.card.models.CardViewModel
    public CharSequence a(TextView textView) {
        if (getMediaType() == CardViewModel.MediaType.APK && !TextUtils.isEmpty(this.a.t())) {
            return this.a.t();
        }
        return this.a.g();
    }

    public TaskInfo b() {
        return this.a;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public u3 c(View view) {
        TaskInfo taskInfo = this.a;
        if ((taskInfo instanceof com.snaptube.taskManager.datasets.a) && taskInfo.i == TaskInfo.TaskStatus.FINISH && !TextUtils.equals("com.snaptube.premium", ((hh3) taskInfo).getPackageName())) {
            return new m04(this.a);
        }
        TaskInfo taskInfo2 = this.a;
        if (((taskInfo2 instanceof ml3) || (taskInfo2 instanceof com.snaptube.taskManager.datasets.a)) && taskInfo2.i == TaskInfo.TaskStatus.FINISH) {
            return new jo3(this.a);
        }
        return null;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public List d(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SubActionButton.f(PhoenixApplication.y().getString(R.string.delete), (int) R.drawable.ic_cancel, new dh0(this.a, view.getContext())));
        if (m()) {
            Activity i = vv7.i(view.getContext());
            if (!TextUtils.isEmpty(this.a.n()) && (i instanceof AppCompatActivity)) {
                FragmentManager supportFragmentManager = ((AppCompatActivity) i).getSupportFragmentManager();
                String n = this.a.n();
                TaskInfo taskInfo = this.a;
                dr7.f(i, supportFragmentManager, arrayList, n, taskInfo.k, taskInfo.l, taskInfo.s, "downloading_item");
            }
            dr7.j(PhoenixApplication.y(), arrayList, this.a.n(), this.a.k, "downloading_item");
        }
        return arrayList;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public u3 f(View view) {
        return null;
    }

    public String g() {
        String i = this.a.i();
        TaskInfo taskInfo = this.a;
        return k(i, taskInfo.l, taskInfo.z);
    }

    @Override // com.phoenix.card.models.CardViewModel
    public CharSequence getDescription() {
        return null;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public String getIcon() {
        if (this.a.b == TaskInfo.TaskType.TASK_PATCH) {
            return bk6.a(GlobalConfig.getAppContext(), R.drawable.icon);
        }
        String g = g();
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        return ii0.b(this.a.r);
    }

    @Override // com.phoenix.card.models.CardViewModel
    public CardViewModel.MediaType getMediaType() {
        int i = a.b[this.a.B.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        return CardViewModel.MediaType.UNKNOWN;
                    }
                    return CardViewModel.MediaType.APK;
                }
                return CardViewModel.MediaType.VIDEO;
            }
            return CardViewModel.MediaType.AUDIO;
        }
        return CardViewModel.MediaType.IMAGE;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public CharSequence i(TextView textView) {
        int i;
        TaskInfo taskInfo = this.a;
        TaskInfo.TaskStatus taskStatus = taskInfo.i;
        if (taskStatus == TaskInfo.TaskStatus.RUNNING) {
            return taskInfo.j;
        }
        int i2 = a.a[taskStatus.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return fi0.b(PhoenixApplication.y().getString(R.string.convert_media_file_warning), PhoenixApplication.y().getResources().getColor(R.color.card_warning_text_color));
                    }
                    return PhoenixApplication.y().getString(R.string.status_paused);
                } else if (!z35.G(PhoenixApplication.y()) && t57.n()) {
                    return PhoenixApplication.y().getString(R.string.status_pending_for_wifi);
                } else {
                    return PhoenixApplication.y().getString(R.string.status_pending);
                }
            }
            String K = Config.K();
            if (com.phoenix.download.b.e(K, this.a.d) && vv7.e0(K)) {
                i = R.string.status_failed;
            } else {
                i = R.string.status_failed_no_enough_space;
            }
            return fi0.b(PhoenixApplication.y().getString(i), PhoenixApplication.y().getResources().getColor(R.color.card_warning_text_color));
        }
        TaskInfo taskInfo2 = this.a;
        if (!(taskInfo2 instanceof com.snaptube.taskManager.datasets.a) && !(taskInfo2 instanceof ml3)) {
            return PhoenixApplication.y().getString(R.string.status_success);
        }
        return PhoenixApplication.y().getString(R.string.app_download_status_success);
    }

    public String k(String str, String str2, boolean z) {
        String C = di2.C(str);
        if (str != null && z && MediaUtil.i(C)) {
            return str;
        }
        if (MediaUtil.e(C)) {
            return str;
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        return str;
    }

    @Override // com.phoenix.card.models.CardViewModel
    /* renamed from: l */
    public String getTag() {
        return null;
    }

    public final boolean m() {
        TaskInfo.TaskType taskType;
        TaskInfo taskInfo = this.a;
        if (taskInfo != null && ((taskType = taskInfo.b) == TaskInfo.TaskType.TASK_VIDEO || taskType == TaskInfo.TaskType.TASK_1080P || taskType == TaskInfo.TaskType.TASK_WEBM || taskType == TaskInfo.TaskType.TASK_DIRECT_DOWNLOAD || taskType == TaskInfo.TaskType.TASK_MP3 || taskType == TaskInfo.TaskType.TASK_WEBM_MP3 || taskType == TaskInfo.TaskType.TASK_M4A)) {
            return true;
        }
        return false;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public u3 z(View view) {
        return null;
    }
}

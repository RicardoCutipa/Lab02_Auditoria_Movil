package o;

import android.content.Context;
import android.content.DialogInterface;
import com.snaptube.premium.R;
import com.snaptube.premium.reyclerbin.DeleteDownloadHelper;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.wandoujia.base.view.c;
import java.util.LinkedList;
/* loaded from: classes3.dex */
public class dh0 implements u3 {
    public TaskInfo a;
    public Context b;

    /* loaded from: classes3.dex */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dh0.this.b();
        }
    }

    public dh0(TaskInfo taskInfo, Context context) {
        this.a = taskInfo;
        this.b = context;
    }

    public final void b() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        TaskInfo taskInfo = this.a;
        if (taskInfo instanceof com.snaptube.taskManager.datasets.a) {
            linkedList.add(taskInfo.i());
        } else {
            linkedList2.add(taskInfo);
        }
        new DeleteDownloadHelper(this.b, linkedList, linkedList2).i(0L);
    }

    @Override // o.u3
    public void execute() {
        new c.e(this.b).m(R.string.delete_download_dialog_title).f(R.string.delete_single_download_tasks_tips).k(R.string.delete_all_uppercase, new a()).h(R.string.cancel, null).p();
    }
}

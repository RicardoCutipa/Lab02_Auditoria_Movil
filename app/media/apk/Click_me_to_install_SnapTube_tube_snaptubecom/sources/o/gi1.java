package o;

import android.content.Context;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.premium.R;
import com.snaptube.taskManager.datasets.TaskInfo;
/* loaded from: classes4.dex */
public final class gi1 {
    public final Context a;
    public final TextView b;
    public final ProgressBar c;

    /* loaded from: classes4.dex */
    public final class a implements gn7 {
        public a() {
        }

        @Override // o.gn7
        public void a(TaskCardModel taskCardModel) {
            int i;
            cr3.f(taskCardModel, "taskCardModel");
            TaskInfo b = taskCardModel.p().b();
            if (b.u()) {
                if (b.o0 && b.i == TaskInfo.TaskStatus.PENDING) {
                    i = R.string.status_pending;
                } else {
                    i = R.string.converting;
                }
                gi1.this.c().setText(fi0.b(gi1.this.a().getString(i), ContextCompat.getColor(gi1.this.a(), R.color.content_soft)));
                gi1.this.b().setProgressDrawable(ContextCompat.getDrawable(gi1.this.a(), R.drawable.bg_progress_bar_download_paused));
                return;
            }
            gi1.this.c().setTextColor(ContextCompat.getColor(gi1.this.a(), R.color.system_main));
            gi1.this.b().setProgressDrawable(ContextCompat.getDrawable(gi1.this.a(), R.drawable.bg_progress_bar_downloading));
        }
    }

    /* loaded from: classes4.dex */
    public final class b implements gn7 {
        public b() {
        }

        @Override // o.gn7
        public void a(TaskCardModel taskCardModel) {
            cr3.f(taskCardModel, "taskCardModel");
            gi1.this.b().setProgressDrawable(ContextCompat.getDrawable(gi1.this.a(), R.drawable.bg_progress_bar_download_failed));
        }
    }

    /* loaded from: classes4.dex */
    public final class c implements gn7 {
        public c() {
        }

        @Override // o.gn7
        public void a(TaskCardModel taskCardModel) {
            cr3.f(taskCardModel, "taskCardModel");
            gi1.this.c().setText(fi0.b(gi1.this.a().getString(R.string.paused), ContextCompat.getColor(gi1.this.a(), R.color.content_soft)));
            gi1.this.b().setProgressDrawable(ContextCompat.getDrawable(gi1.this.a(), R.drawable.bg_progress_bar_download_paused));
        }
    }

    public gi1(Context context, TextView textView, ProgressBar progressBar) {
        cr3.f(context, "context");
        cr3.f(textView, "downloadSpeed");
        cr3.f(progressBar, "downloadProgress");
        this.a = context;
        this.b = textView;
        this.c = progressBar;
    }

    public final Context a() {
        return this.a;
    }

    public final ProgressBar b() {
        return this.c;
    }

    public final TextView c() {
        return this.b;
    }
}

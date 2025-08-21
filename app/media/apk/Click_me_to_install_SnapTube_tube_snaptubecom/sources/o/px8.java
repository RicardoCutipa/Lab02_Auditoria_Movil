package o;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.VaultActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.taskManager.datasets.TaskInfo;
/* loaded from: classes3.dex */
public class px8 implements u3 {
    public Context a;
    public TaskInfo b;

    public px8(Context context, TaskInfo taskInfo) {
        this.b = taskInfo;
        this.a = context;
    }

    private void c() {
        Context i;
        Context context = this.a;
        if (context != null && (i = e7.i(context)) != null) {
            xp0.p0(Config.y());
            if (xp0.R("clean_from_download")) {
                aq0 aq0Var = new aq0(i);
                aq0Var.e(R.string.no_enough_space_clean_message).g(R.string.retry).i(R.string.clean_clean_up).c(false).h(new DialogInterface.OnClickListener() { // from class: o.ox8
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        px8.this.b(dialogInterface, i2);
                    }
                });
                Drawable drawable = ContextCompat.getDrawable(i, R.drawable.shape_corner_4dp_bg);
                if (drawable != null && (vv7.i(i) instanceof VaultActivity)) {
                    drawable.setColorFilter(ContextCompat.getColor(i, R.color.vault_dialog_bg_color), PorterDuff.Mode.SRC_ATOP);
                }
                aq0Var.l(drawable);
                aq0Var.show();
                ir0.A("install_fail_lead");
            }
        }
    }

    public final /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (i != -2) {
            NavigationManager.W(this.a, "clean_from_download");
            ir0.v("install_fail_lead");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
    @Override // o.u3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void execute() {
        /*
            r5 = this;
            com.snaptube.taskManager.datasets.TaskInfo r0 = r5.b
            if (r0 == 0) goto L85
            boolean r0 = com.snaptube.premium.configs.Config.X3()
            r1 = 0
            if (r0 == 0) goto L73
            com.snaptube.taskManager.datasets.TaskInfo r0 = r5.b
            java.lang.String r0 = r0.q
            boolean r0 = com.snaptube.extractor.pluginlib.youtube.YoutubeCodec.isWebM2Mp3Tag(r0)
            if (r0 != 0) goto L55
            com.snaptube.taskManager.datasets.TaskInfo r0 = r5.b
            java.lang.String r0 = r0.q
            boolean r0 = com.snaptube.extractor.pluginlib.youtube.YoutubeCodec.isMp3Tag(r0)
            if (r0 == 0) goto L21
            goto L55
        L21:
            com.snaptube.taskManager.datasets.TaskInfo r0 = r5.b
            java.lang.String r0 = r0.q
            boolean r0 = com.snaptube.extractor.pluginlib.youtube.YoutubeCodec.isYoutubeWebMTag(r0)
            if (r0 == 0) goto L3a
            com.snaptube.taskManager.datasets.TaskInfo r0 = r5.b
            java.lang.String r0 = r0.i()
            com.snaptube.taskManager.datasets.TaskInfo r3 = r5.b
            long r3 = r3.d
            long r3 = com.snaptube.taskManager.FfmpegTaskScheduler.j(r0, r3)
            goto L74
        L3a:
            com.snaptube.taskManager.datasets.TaskInfo r0 = r5.b
            java.lang.String r0 = r0.q
            java.lang.String r3 = "extract_audio"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L73
            com.snaptube.taskManager.datasets.TaskInfo r0 = r5.b
            java.lang.String r0 = r0.i()
            com.snaptube.taskManager.datasets.TaskInfo r3 = r5.b
            long r3 = r3.d
            long r3 = com.snaptube.taskManager.FfmpegTaskScheduler.j(r0, r3)
            goto L74
        L55:
            java.io.File r0 = new java.io.File
            com.wandoujia.base.config.GlobalConfig$ContentDir r3 = com.wandoujia.base.config.GlobalConfig.ContentDir.AUDIO
            java.lang.String r3 = o.q99.w(r3)
            com.snaptube.taskManager.datasets.TaskInfo r4 = r5.b
            java.lang.String r4 = com.snaptube.taskManager.task.video.g.r1(r4)
            r0.<init>(r3, r4)
            java.lang.String r0 = r0.getAbsolutePath()
            com.snaptube.taskManager.datasets.TaskInfo r3 = r5.b
            long r3 = r3.d
            long r3 = com.snaptube.taskManager.FfmpegTaskScheduler.j(r0, r3)
            goto L74
        L73:
            r3 = r1
        L74:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L82
            com.snaptube.taskManager.datasets.TaskInfo r0 = r5.b
            long r0 = r0.a
            com.snaptube.taskManager.datasets.TaskInfo$TaskStatus r2 = com.snaptube.taskManager.datasets.TaskInfo.TaskStatus.PENDING
            com.snaptube.taskManager.provider.TaskInfoDBUtils.t(r0, r2)
            goto L85
        L82:
            r5.c()
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.px8.execute():void");
    }
}

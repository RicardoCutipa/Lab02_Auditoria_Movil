package com.nemo.vidmate.host;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ProgressBar;
import android.widget.RemoteViews;
import android.widget.TextView;
import com.nemo.vidmate.MyApplication;
import com.nemo.vidmate.update.a;
import com.video.fun.app.R;
import java.lang.ref.SoftReference;
import y2.e;
/* loaded from: classes.dex */
public class MainActivity extends Activity {

    /* renamed from: b  reason: collision with root package name */
    public static int[] f1046b = {R.layout.download_notify_video, R.layout.download_notify_video_finish, R.layout.download_notify, R.layout.download_notify_ex, R.layout.private_msg_notification, R.layout.notice_update, R.layout.view_resident_notice, R.layout.view_resident_notice_v1, R.layout.view_resident_notice_v2, R.layout.aaaa_notification_float, R.layout.aaaa_notification_fullpic, R.layout.aaaa_notification_singlepic, R.layout.aaaa_notification_singlepic_ex, R.layout.aaaa_notification_singlepictitle, R.layout.view_single_apk_downloaded, R.layout.view_multi_apk_downloaded, R.layout.view_prayer_reminder_notice, R.layout.music_player_big_notification, R.layout.music_player_small_complete_notification, R.layout.music_player_small_simple_notification, R.layout.task_finish_notify, R.layout.view_resident_notice_v3};

    /* renamed from: c  reason: collision with root package name */
    public static boolean f1047c = false;

    /* renamed from: a  reason: collision with root package name */
    public e f1048a;

    public static void a(Context context) {
        if (!f1047c) {
            f1047c = true;
            int[] iArr = f1046b;
            for (int i6 = 0; i6 < 22; i6++) {
                new RemoteViews(context.getPackageName(), iArr[i6]).apply(context, null);
            }
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getIntent().getComponent().getClassName();
        a(this);
        setContentView(R.layout.host_welcome);
        if (MyApplication.f1035k) {
            e eVar = new e((ProgressBar) findViewById(R.id.progressBar), new Handler(Looper.getMainLooper()));
            this.f1048a = eVar;
            eVar.f4779b = new SoftReference<>((TextView) findViewById(R.id.textView));
        }
        String str = MyApplication.f1032h;
        if (str != null && !str.equals(getPackageName())) {
            startActivity(new Intent(this, WelcomeActivity.class));
            finish();
            System.exit(0);
        }
        a aVar = a.C0015a.f1061a;
        if (aVar != null) {
            aVar.c(this, getIntent().getComponent().getClassName().replace("host.MainActivity", "MainActivity"), new b3.a(this));
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Handler handler;
        e eVar = this.f1048a;
        if (eVar != null && (handler = eVar.f4780c) != null) {
            System.out.println("ProgressBarController.cancelProgress");
            handler.removeCallbacks(eVar.e);
            handler.post(eVar.f4782f);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        e eVar = this.f1048a;
        if (eVar != null) {
            MyApplication.f1031g.getSharedPreferences("shadow", 0).edit().putInt("loadProgress", eVar.f4781d).commit();
        }
        finish();
        overridePendingTransition(0, 0);
    }
}

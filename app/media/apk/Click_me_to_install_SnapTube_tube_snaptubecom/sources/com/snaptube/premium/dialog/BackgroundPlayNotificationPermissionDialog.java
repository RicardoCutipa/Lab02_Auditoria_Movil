package com.snaptube.premium.dialog;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.notification.STNotification;
import o.ac5;
import o.eo5;
import o.i24;
import o.n24;
import o.r22;
/* loaded from: classes4.dex */
public class BackgroundPlayNotificationPermissionDialog extends r22 implements View.OnClickListener, i24 {
    public TextView a;
    public Button b;

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void activityResume() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 26 && !STNotification.DOWNLOAD_AND_PLAY.isChannelEnabled()) {
            z = false;
        } else {
            z = true;
        }
        if (Config.j4() && z) {
            dismiss();
        }
    }

    @Override // o.r22
    public int c() {
        return R.layout.dialog_enable_background_play_layout;
    }

    @Override // o.r22
    public void d() {
        this.a = (TextView) findViewById(R.id.tv_close);
        this.b = (Button) findViewById(R.id.btn_allow);
        this.a.setOnClickListener(this);
        this.b.setOnClickListener(this);
    }

    public final void e(Context context) {
        if (!Config.j4()) {
            com.snaptube.premium.notification.a.a.b(context, STNotification.DOWNLOAD_AND_PLAY.getChannelId());
            NavigationManager.u0(context);
            eo5.b(true, "other_download");
        } else if (Build.VERSION.SDK_INT >= 26) {
            STNotification sTNotification = STNotification.DOWNLOAD_AND_PLAY;
            if (!sTNotification.isChannelEnabled()) {
                com.snaptube.premium.notification.a.a.b(context, sTNotification.getChannelId());
                NavigationManager.t0(context, sTNotification.getChannelId());
                eo5.b(true, "other_download");
            }
        }
        ac5.n(context, "Channel_Id_Media_Bar", true);
    }

    public final void f() {
        dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.btn_allow) {
            if (id == R.id.tv_close) {
                f();
                return;
            }
            return;
        }
        e(view.getContext());
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        n24.a(getContext(), this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        n24.b(getContext(), this);
    }
}

package com.snaptube.premium.dialog;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.BaseDialogFragment;
import com.snaptube.premium.notification.STNotification;
import o.ac5;
import o.eo5;
import o.jo5;
import o.vl1;
/* loaded from: classes4.dex */
public class GeneralNotificationPermissionDialog extends BaseDialogFragment implements View.OnClickListener {
    public vl1 d;
    public int e;

    public static GeneralNotificationPermissionDialog I2(int i) {
        GeneralNotificationPermissionDialog generalNotificationPermissionDialog = new GeneralNotificationPermissionDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("key_dialog_message", i);
        generalNotificationPermissionDialog.setArguments(bundle);
        return generalNotificationPermissionDialog;
    }

    private void J2(Context context) {
        jo5.a("permission_granted", "push_permission", "Dialog", "manual_trigger");
        if (!Config.j4()) {
            com.snaptube.premium.notification.a.a.b(context, STNotification.PUSH.getChannelId());
            NavigationManager.u0(context);
            eo5.b(true, "other_download");
        } else if (Build.VERSION.SDK_INT >= 26) {
            STNotification sTNotification = STNotification.PUSH;
            if (!sTNotification.isChannelEnabled()) {
                com.snaptube.premium.notification.a.a.b(context, sTNotification.getChannelId());
                NavigationManager.t0(context, sTNotification.getChannelId());
                eo5.b(true, "other_download");
            }
        }
        ac5.n(context, "Channel_Id_Push", true);
        dismiss();
    }

    private void K2() {
        jo5.a("permission_denied", "push_permission", "Dialog", "manual_trigger");
        dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.btn_allow) {
            if (id == R.id.tv_close) {
                K2();
                return;
            }
            return;
        }
        J2(view.getContext());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() == null) {
            this.e = R.string.notification_guide_detailview;
        } else {
            this.e = getArguments().getInt("key_dialog_message");
        }
    }

    @Override // com.snaptube.premium.fragment.BaseDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        vl1 c = vl1.c(layoutInflater);
        this.d = c;
        ConstraintLayout b = c.b();
        this.d.c.setOnClickListener(this);
        this.d.f.setOnClickListener(this);
        this.d.d.setText(this.e);
        jo5.a("permission_request", "push_permission", "Dialog", "manual_trigger");
        return b;
    }
}

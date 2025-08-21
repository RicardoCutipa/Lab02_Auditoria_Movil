package com.snaptube.premium.receiver;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.media.session.MediaButtonReceiver;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.premium.service.playback.PlayerType;
/* loaded from: classes4.dex */
public abstract class BaseMediaButtonReceiver extends MediaButtonReceiver {
    public abstract PlayerType c();

    public final void d(Context context, int i, PlayerType playerType) {
        if (i != 79) {
            if (i != 126) {
                if (i != 127) {
                    switch (i) {
                        case 85:
                            break;
                        case 86:
                            PlayerService.x(context, playerType);
                            return;
                        case 87:
                            PlayerService.t(context, playerType);
                            return;
                        case 88:
                            PlayerService.u(context, playerType);
                            return;
                        default:
                            return;
                    }
                } else {
                    PlayerService.q(context, playerType);
                    return;
                }
            } else {
                PlayerService.r(context, playerType);
                return;
            }
        }
        PlayerService.y(context, playerType);
    }

    @Override // androidx.media.session.MediaButtonReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        KeyEvent keyEvent;
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action) && "android.intent.action.MEDIA_BUTTON".equals(action) && (extras = intent.getExtras()) != null && (keyEvent = (KeyEvent) extras.get("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0) {
            d(context, keyEvent.getKeyCode(), c());
        }
    }
}

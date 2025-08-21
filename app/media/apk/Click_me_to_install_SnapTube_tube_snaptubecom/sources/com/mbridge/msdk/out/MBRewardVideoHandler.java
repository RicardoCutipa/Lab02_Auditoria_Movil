package com.mbridge.msdk.out;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.c.b;
import com.mbridge.msdk.foundation.tools.ab;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.newreward.b.d;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeRefactor;
import com.mbridge.msdk.reward.b.a;
import com.mbridge.msdk.video.bt.module.b.g;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class MBRewardVideoHandler implements BaseExtraInterfaceForHandler {
    private static final String AD_TYPE = "rv";
    private static final String REFACTOR_SWITCH_REWARD_VIDEO = "new_bridge_reward_video";
    private static final String TAG = "MBRewardVideoHandler";
    private a controller;
    private d newController;
    private boolean refactorAvailable = false;
    private String unitId;

    public MBRewardVideoHandler(Context context, String str, String str2) {
        if (c.m().c() == null && context != null) {
            c.m().b(context);
        }
        if (context instanceof Activity) {
            c.m().a(context);
        }
        String e = ai.e(str2);
        if (!TextUtils.isEmpty(e)) {
            ai.b(str2, e);
        }
        initMBRewardVideoHandler(str, str2);
    }

    private void initMBNewRewardVideoHandler(String str, String str2) {
        this.unitId = str2;
        if (this.newController == null) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            this.newController = new d(94, str, str2, false);
        }
    }

    private void initMBRewardVideoHandler(String str, String str2) {
        boolean isAvailable = MBridgeRefactor.getInstance().isAvailable("new_bridge_reward_video");
        this.refactorAvailable = isAvailable;
        if (isAvailable) {
            initMBNewRewardVideoHandler(str, str2);
            return;
        }
        this.unitId = str2;
        try {
            if (this.controller == null) {
                a aVar = new a();
                this.controller = aVar;
                aVar.a(false);
            }
            this.controller.b(str, str2);
        } catch (Throwable th) {
            ad.a(TAG, th.getMessage(), th);
        }
    }

    public void clearBitmapCache() {
        try {
            b.a(c.m().c()).c();
        } catch (Throwable th) {
            ad.b(TAG, th.getMessage());
        }
    }

    public void clearVideoCache() {
        if (this.refactorAvailable) {
            return;
        }
        try {
            if (this.controller != null) {
                ab.b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        if (this.refactorAvailable) {
            d dVar = this.newController;
            if (dVar == null) {
                return "";
            }
            return dVar.d();
        }
        a aVar = this.controller;
        if (aVar == null) {
            return "";
        }
        return aVar.d();
    }

    public String getRequestId() {
        if (this.refactorAvailable) {
            d dVar = this.newController;
            if (dVar == null) {
                return "";
            }
            return dVar.c();
        }
        a aVar = this.controller;
        if (aVar == null) {
            return "";
        }
        return aVar.a();
    }

    public boolean isReady() {
        if (this.refactorAvailable) {
            d dVar = this.newController;
            if (dVar == null) {
                return false;
            }
            return dVar.b();
        }
        a aVar = this.controller;
        if (aVar == null) {
            return false;
        }
        return aVar.d(true);
    }

    public void load() {
        if (this.refactorAvailable) {
            d dVar = this.newController;
            if (dVar != null) {
                dVar.a(true, "");
            }
        } else if (this.controller != null) {
            this.controller.a(true, com.mbridge.msdk.foundation.same.report.d.c.a().a(0, 94, this.unitId, true, 2));
        }
    }

    public void loadFormSelfFilling() {
        if (this.refactorAvailable) {
            d dVar = this.newController;
            if (dVar != null) {
                dVar.a(false, "");
            }
        } else if (this.controller != null) {
            this.controller.a(false, com.mbridge.msdk.foundation.same.report.d.c.a().a(0, 94, this.unitId, true, 1));
        }
    }

    public void playVideoMute(int i) {
        if (this.refactorAvailable) {
            d dVar = this.newController;
            if (dVar != null) {
                dVar.a(i);
                return;
            }
            return;
        }
        a aVar = this.controller;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        if (this.refactorAvailable) {
            MBridgeGlobalCommon.setAlertDialogText(this.unitId, str, str2, str3, str4);
            return;
        }
        a aVar = this.controller;
        if (aVar != null) {
            aVar.a(str, str2, str3, str4);
        }
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        c.m().a(this.unitId, jSONObject);
    }

    public void setRewardPlus(boolean z) {
        if (this.refactorAvailable) {
            d dVar = this.newController;
            if (dVar != null) {
                dVar.a(z);
                return;
            }
            return;
        }
        a aVar = this.controller;
        if (aVar != null) {
            aVar.c(z);
        }
    }

    public void setRewardVideoListener(g gVar) {
        if (this.refactorAvailable) {
            d dVar = this.newController;
            if (dVar != null) {
                dVar.a(new RewardVideoListenerWrapper(gVar));
            }
        } else if (this.controller != null) {
            if (com.mbridge.msdk.f.b.a()) {
                this.controller.a(new com.mbridge.msdk.video.bt.module.b.a(gVar, this.unitId, false));
            } else {
                this.controller.a(new com.mbridge.msdk.video.bt.module.b.a(gVar));
            }
        }
    }

    public void show() {
        if (this.refactorAvailable) {
            d dVar = this.newController;
            if (dVar != null) {
                dVar.a("");
            }
        } else if (this.controller != null) {
            this.controller.a((String) null, (String) null, (String) null, com.mbridge.msdk.foundation.same.report.d.c.a().a(0, 94, this.unitId, false, -1));
        }
    }

    public void show(String str) {
        if (this.refactorAvailable) {
            d dVar = this.newController;
            if (dVar != null) {
                dVar.a("");
            }
        } else if (this.controller != null) {
            this.controller.a((String) null, str, (String) null, com.mbridge.msdk.foundation.same.report.d.c.a().a(0, 94, this.unitId, false, -1));
        }
    }

    public MBRewardVideoHandler(String str, String str2) {
        String e = ai.e(str2);
        if (!TextUtils.isEmpty(e)) {
            ai.b(str2, e);
        }
        initMBRewardVideoHandler(str, str2);
    }

    public void show(String str, String str2) {
        if (this.refactorAvailable) {
            d dVar = this.newController;
            if (dVar != null) {
                dVar.a("");
            }
        } else if (this.controller != null) {
            this.controller.a((String) null, str, str2, com.mbridge.msdk.foundation.same.report.d.c.a().a(0, 94, this.unitId, false, -1));
        }
    }
}

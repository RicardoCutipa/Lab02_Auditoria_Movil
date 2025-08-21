package com.mbridge.msdk.newinterstitial.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.ab;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.newreward.b.d;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeRefactor;
import com.mbridge.msdk.out.BaseExtraInterfaceForHandler;
import com.mbridge.msdk.reward.b.a;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class MBBidInterstitialVideoHandler implements BaseExtraInterfaceForHandler {
    private a a;
    private d b;
    private boolean c = false;
    public String mUnitId;

    public MBBidInterstitialVideoHandler(Context context, String str, String str2) {
        if (c.m().c() == null && context != null) {
            c.m().b(context);
        }
        String e = ai.e(str2);
        if (!TextUtils.isEmpty(e)) {
            ai.b(str2, e);
        }
        a(str, str2);
    }

    private void a(String str, String str2) {
        boolean isAvailable = MBridgeRefactor.getInstance().isAvailable(MBridgeRefactor.REFACTOR_SWITCH_NEW_INTERSTITIAL_VIDEO);
        this.c = isAvailable;
        if (isAvailable) {
            b(str, str2);
            return;
        }
        try {
            this.mUnitId = str2;
            if (this.a == null) {
                a aVar = new a();
                this.a = aVar;
                aVar.a(true);
                this.a.b(true);
            }
            this.a.b(str, str2);
        } catch (Throwable th) {
            ad.a("MBBidInterstitialVideoHandler", th.getMessage(), th);
        }
    }

    private void b(String str, String str2) {
        this.mUnitId = str2;
        if (this.b == null) {
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            this.b = new d(287, str, str2, true);
        }
    }

    public void clearVideoCache() {
        if (this.c) {
            return;
        }
        try {
            if (this.a != null) {
                ab.b();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getCreativeIdWithUnitId() {
        if (this.c) {
            d dVar = this.b;
            if (dVar == null) {
                return "";
            }
            return dVar.d();
        }
        a aVar = this.a;
        if (aVar == null) {
            return "";
        }
        return aVar.d();
    }

    public String getRequestId() {
        if (this.c) {
            d dVar = this.b;
            if (dVar == null) {
                return "";
            }
            return dVar.c();
        }
        a aVar = this.a;
        if (aVar == null) {
            return "";
        }
        return aVar.a();
    }

    public boolean isBidReady() {
        if (this.c) {
            d dVar = this.b;
            if (dVar == null) {
                return false;
            }
            return dVar.b();
        }
        a aVar = this.a;
        if (aVar == null) {
            return false;
        }
        return aVar.d(true);
    }

    public void loadFormSelfFilling() {
        if (this.c) {
            d dVar = this.b;
            if (dVar != null) {
                dVar.a(false, "");
            }
        } else if (this.a != null) {
            this.a.a(false, com.mbridge.msdk.foundation.same.report.d.c.a().a(1, 287, this.mUnitId, true, 1));
        }
    }

    public void loadFromBid(String str) {
        if (this.c) {
            d dVar = this.b;
            if (dVar != null) {
                dVar.a(true, str);
            }
        } else if (this.a != null) {
            this.a.a(true, str, com.mbridge.msdk.foundation.same.report.d.c.a().a(1, 287, this.mUnitId, true, 2));
        }
    }

    public void playVideoMute(int i) {
        if (this.c) {
            d dVar = this.b;
            if (dVar != null) {
                dVar.a(i);
                return;
            }
            return;
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    public void setAlertDialogText(String str, String str2, String str3, String str4) {
        if (this.c) {
            MBridgeGlobalCommon.setAlertDialogText(this.mUnitId, str, str2, str3, str4);
            return;
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(str, str2, str3, str4);
        }
    }

    @Override // com.mbridge.msdk.out.BaseExtraInterfaceForHandler
    public void setExtraInfo(JSONObject jSONObject) {
        c.m().a(this.mUnitId, jSONObject);
    }

    public void setIVRewardEnable(int i, int i2) {
        if (this.c) {
            d dVar = this.b;
            if (dVar != null) {
                dVar.a(i, com.mbridge.msdk.foundation.same.a.J, i2);
                return;
            }
            return;
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(i, com.mbridge.msdk.foundation.same.a.J, i2);
        }
    }

    public void setInterstitialVideoListener(NewInterstitialListener newInterstitialListener) {
        if (this.c) {
            d dVar = this.b;
            if (dVar != null) {
                dVar.a(new NewInterstitialListenerWrapper(newInterstitialListener));
                return;
            }
            return;
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(new com.mbridge.msdk.newinterstitial.a.a(newInterstitialListener));
        }
    }

    public void setRewardVideoListener(NewInterstitialListener newInterstitialListener) {
        if (this.c) {
            d dVar = this.b;
            if (dVar != null) {
                dVar.a(new NewInterstitialListenerWrapper(newInterstitialListener));
                return;
            }
            return;
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(new com.mbridge.msdk.newinterstitial.a.a(newInterstitialListener));
        }
    }

    public void showFromBid() {
        if (this.c) {
            d dVar = this.b;
            if (dVar != null) {
                dVar.a("");
            }
        } else if (this.a != null) {
            this.a.a((String) null, (String) null, (String) null, com.mbridge.msdk.foundation.same.report.d.c.a().a(1, 287, this.mUnitId, false, -1));
        }
    }

    public void setIVRewardEnable(int i, double d) {
        if (this.c) {
            d dVar = this.b;
            if (dVar != null) {
                dVar.a(i, com.mbridge.msdk.foundation.same.a.I, (int) (d * 100.0d));
                return;
            }
            return;
        }
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(i, com.mbridge.msdk.foundation.same.a.I, (int) (d * 100.0d));
        }
    }

    public MBBidInterstitialVideoHandler(String str, String str2) {
        a(str, str2);
    }
}

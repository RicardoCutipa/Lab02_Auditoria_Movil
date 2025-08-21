package com.bytedance.sdk.openadsdk.Zd.EW;

import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.fg;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class dZO {
    private static volatile boolean EW = false;
    private static volatile boolean NP = true;
    private static final AtomicBoolean lc = new AtomicBoolean(false);

    public static void EW() {
        if (lc.compareAndSet(false, true)) {
            if (BinderPoolService.EW) {
                boolean[] Me = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Me();
                if (Me != null && Me.length >= 2) {
                    EW = Me[0];
                    NP = Me[1];
                } else {
                    EW = false;
                    NP = true;
                }
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("log_switcher", "adn", Boolean.valueOf(EW));
                com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("log_switcher", "mediation", Boolean.valueOf(NP));
                fg.NP("MultiLogLibSwitcher", "useNewLinForAdn = " + EW);
                fg.NP("MultiLogLibSwitcher", "useNewLinForMediation = " + NP);
                return;
            }
            EW = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("log_switcher", "adn", false);
            NP = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("log_switcher", "mediation", true);
            fg.NP("MultiLogLibSwitcher", "sub process useNewLinForAdn = " + EW);
            fg.NP("MultiLogLibSwitcher", "sub process useNewLinForMediation = " + NP);
        }
    }

    public static boolean NP() {
        if (EW && NP) {
            return false;
        }
        return true;
    }

    public static boolean lc() {
        return NP;
    }
}

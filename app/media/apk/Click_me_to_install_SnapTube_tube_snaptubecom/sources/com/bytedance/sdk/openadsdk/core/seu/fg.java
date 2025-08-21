package com.bytedance.sdk.openadsdk.core.seu;

import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.MP;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class fg extends com.bytedance.sdk.component.adexpress.NP.EW<EW> {
    AtomicBoolean EW = new AtomicBoolean(false);
    private EW NP;
    private com.bytedance.sdk.component.adexpress.NP.lc Zd;
    private final com.bytedance.sdk.component.adexpress.NP.dms bTk;
    private final View lc;
    private com.bytedance.sdk.component.adexpress.NP.oIF oA;

    public fg(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.component.adexpress.NP.dms dmsVar) {
        this.lc = view;
        this.bTk = dmsVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP() {
        float realWidth;
        if (this.EW.get()) {
            return;
        }
        com.bytedance.sdk.component.adexpress.NP.lc lcVar = this.Zd;
        if (lcVar != null && lcVar.EW((du) this.lc, 0)) {
            this.bTk.oA().oIF();
            EW ew = (EW) this.lc.findViewWithTag("tt_express_backup_fl_tag_26");
            this.NP = ew;
            if (ew != null) {
                com.bytedance.sdk.component.adexpress.NP.Wd wd = new com.bytedance.sdk.component.adexpress.NP.Wd();
                EW ew2 = this.NP;
                float f = 0.0f;
                if (ew2 == null) {
                    realWidth = 0.0f;
                } else {
                    realWidth = ew2.getRealWidth();
                }
                EW ew3 = this.NP;
                if (ew3 != null) {
                    f = ew3.getRealHeight();
                }
                wd.EW(true);
                wd.EW(realWidth);
                wd.NP(f);
                this.oA.EW(this.NP, wd);
                return;
            }
            this.oA.EW(107, "backupview is null");
            return;
        }
        this.oA.EW(107, "backup false");
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.Zd
    public void EW(com.bytedance.sdk.component.adexpress.NP.oIF oif) {
        this.oA = oif;
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.fg.1
            @Override // java.lang.Runnable
            public void run() {
                fg.this.NP();
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.Zd
    /* renamed from: EW */
    public EW oA() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.EW
    public void EW(com.bytedance.sdk.component.adexpress.NP.lc lcVar) {
        this.Zd = lcVar;
    }
}

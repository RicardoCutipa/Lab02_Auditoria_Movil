package com.bytedance.sdk.openadsdk.core.dms;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;
/* loaded from: classes.dex */
public class oIF {
    protected VastProperties Zd;
    private final AdEvents bTk;
    protected String lc;
    private final AdSession oA;
    private boolean oIF = false;
    protected boolean EW = false;
    protected int NP = 0;

    public oIF(AdSession adSession, AdEvents adEvents, View view) {
        this.oA = adSession;
        this.bTk = adEvents;
        this.lc = adSession.getAdSessionId();
        EW(view);
    }

    public void EW(float f, boolean z) {
    }

    public void NP(int i) {
    }

    public void Zd() {
        EW(3);
    }

    public void lc() {
        EW(4);
    }

    public void EW(boolean z) {
    }

    public void NP() {
        EW(1);
    }

    public void EW(boolean z, float f) {
    }

    public void EW(View view) {
        AdSession adSession;
        if (view == null || (adSession = this.oA) == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    public void EW(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.oA;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        }
    }

    public boolean EW() {
        return this.EW;
    }

    public void EW(int i) {
        int i2;
        if (this.oA == null || this.bTk == null || !oA.lc()) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 || (i2 = this.NP) == 0 || i2 == 4) {
                        return;
                    }
                    this.oA.finish();
                    this.EW = false;
                } else if (this.oIF) {
                    return;
                } else {
                    int i3 = this.NP;
                    if (i3 != 1 && i3 != 2) {
                        return;
                    }
                    this.bTk.impressionOccurred();
                    this.oIF = true;
                }
            } else if (this.NP != 0) {
                return;
            } else {
                this.oA.start();
                if (this.Zd == null) {
                    this.Zd = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                }
                this.bTk.loaded(this.Zd);
                this.EW = true;
                this.Zd = null;
            }
        } else if (this.NP != 0) {
            return;
        } else {
            this.oA.start();
            this.bTk.loaded();
            this.EW = true;
        }
        this.NP = i;
    }

    public void EW(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair<View, FriendlyObstructionPurpose> pair : set) {
            EW((View) pair.first, (FriendlyObstructionPurpose) pair.second);
        }
    }
}

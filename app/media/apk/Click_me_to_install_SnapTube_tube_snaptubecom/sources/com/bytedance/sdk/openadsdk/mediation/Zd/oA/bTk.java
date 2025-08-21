package com.bytedance.sdk.openadsdk.mediation.Zd.oA;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.rHn;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public abstract class bTk extends oA {
    protected Map<Integer, Integer> QK;
    protected boolean gJT;

    public bTk(Context context, String str) {
        super(context, str);
        this.QK = new HashMap();
        this.gJT = false;
    }

    public int AJB(int i) {
        for (int i2 = 0; i2 < this.Jjt.size(); i2++) {
            int i3 = i + i2 + 1;
            if (i3 < this.Jjt.size()) {
                Integer num = this.Jjt.get(i3);
                int intValue = num.intValue();
                Integer num2 = this.QK.get(num);
                if (intValue > 0 && num2 != null && num2.intValue() == 0) {
                    return i3;
                }
            }
        }
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void EW(int i, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.Zd()) {
            NP(i, z);
        } else {
            super.EW(i, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void FEW() {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.Zd()) {
            Gx();
            XS();
            return;
        }
        super.FEW();
    }

    public void Gx() {
        for (int i = 0; i < this.Jjt.size(); i++) {
            this.QK.put(this.Jjt.get(i), 0);
        }
    }

    public void NP(int i, boolean z) {
        if (this.EW.get() || this.NP.get()) {
            return;
        }
        if (i < this.Jjt.size()) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... Start executing index:" + i + "layer:" + this.Jjt.get(i) + " config configuration. ..........");
        }
        if (this.oKp) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... have been called Destroy method, no longer continue to advertise requests");
            return;
        }
        if (i >= this.Jjt.size() || this.phC.Zd(this.Jjt.get(i).intValue())) {
            if (this.phC.oIF()) {
                if (this.UtC.size() <= 0 && this.Mw.size() <= 0 && this.PS.size() <= 0) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... all advertisements have been loaded and no advertisement returns ...");
                    NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20005, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20005)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... All advertisements have been loaded and there are advertisements returning ..............invokeAdLoadedOnMSDKThread");
                if (dms()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "If there is client bidding and the conditions for triggering a successful callback are met, then a successful callback is given....");
                    Uo();
                    return;
                }
            }
            if (z) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Layer operation...the advertisement of this layer has been loaded, isFromFailCallback is true....");
                return;
            } else if (i >= this.Jjt.size()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... index >= totalSize .........");
                return;
            } else if (this.Jjt.get(i).intValue() == -100 && du()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... This layer of advertisements have been loaded, PRO and ClientBidding multi -order base advertisement is parallel, and the P layer has been executed and and the PRE has been executed. All requests fail, no need to request the next layer ... ");
                return;
            }
        }
        Integer num = this.Jjt.get(i);
        int intValue = num.intValue();
        if (!this.phC.Zd(intValue)) {
            if (intValue < -100) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Layer operation...Start executing P-layer advertisement....");
            } else if (intValue == -100) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... Start executing clientBidding and multi -order base price layer advertisements ...");
            } else if (intValue == 0) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Layer operation...began to execute serverBidding layer advertisement...hasServerBidding: " + PS());
            } else {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Layer operation...began to execute common layer advertisement....");
            }
            if (intValue == 0 && PS() && !this.phC.dZO()) {
                this.phC.NP(true);
                if (Zd(intValue)) {
                    this.QK.put(num, 3);
                    NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW("wrong render type"), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                    return;
                }
                EW(this.kso, this.dZO, this.oA.get(num), !k_());
                for (int i2 = 0; i2 < Yx(); i2++) {
                    int i3 = i + i2 + 1;
                    if (i3 < this.Jjt.size()) {
                        EW(i3, false);
                    }
                }
                return;
            }
            if (intValue < -100) {
                this.Zw = intValue;
            } else {
                this.vx = intValue;
            }
            this.phC.oA(intValue);
            this.phC.EW(intValue, true);
            Integer num2 = this.QK.get(num);
            if (num2 != null && num2.intValue() == 0) {
                this.QK.put(num, 1);
            }
            if (!oA(intValue)) {
                this.QK.put(num, 3);
                EW(i, intValue, false);
                return;
            }
            if (intValue == -100) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Layer operation...ClientBidding, multi-level, ServerBidding advertisements initiate requests at the same time...");
                EW(i + 1, false);
            }
            if (intValue == 0) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... Serverbidding, ordinary advertisements initiate requests at the same time ...");
                for (int i4 = 0; i4 < Yx(); i4++) {
                    int i5 = i + i4 + 1;
                    if (i5 < this.Jjt.size()) {
                        EW(i5, false);
                    }
                }
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "layer operation ... INDEX:" + i + "layer:" + this.Jjt.get(i) + "has been loaded over , Start executing the next layer ........... " + intValue);
        EW(i, intValue, false);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void QK() {
        super.QK();
        if (this.Jjt.size() > this.QK.size()) {
            for (Integer num : this.Jjt) {
                if (!this.QK.containsKey(num)) {
                    this.QK.put(num, 0);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc
    public void Wd() {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.Zd()) {
            lc();
        } else {
            super.Wd();
        }
    }

    public void XS() {
        if (rHn.NP(this.Jjt)) {
            return;
        }
        int intValue = this.Jjt.get(0).intValue();
        if (intValue < -100) {
            for (int i = 0; i < Yx(); i++) {
                if (i < this.Jjt.size() && this.Jjt.get(i).intValue() < -100) {
                    EW(i, false);
                }
            }
        } else if (intValue != -100 && intValue != 0) {
            for (int i2 = 0; i2 < Yx(); i2++) {
                if (i2 < this.Jjt.size()) {
                    EW(i2, false);
                }
            }
        } else {
            EW(0, false);
        }
    }

    public boolean YB(int i) {
        List<Jjt> list;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        Handler handler;
        Handler handler2;
        Map<Integer, List<Jjt>> map = this.oA;
        if (map == null || (list = map.get(Integer.valueOf(i))) == null || list.size() == 0) {
            return false;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "loadAdByLoadSort start... Execute the current loading level: loadSort:" + i + "  waterFallConfig.size:" + list.size());
        if (list.get(0) != null && list.get(0).PS() == 100) {
            z = true;
        } else {
            z = false;
        }
        if (list.get(0) != null && (list.get(0).PS() == 1 || list.get(0).PS() == 3)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (list.get(0) != null && list.get(0).PS() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (list.get(0) != null && list.get(0).PS() == 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z2) {
            this.phC.NP(list.size());
        }
        this.phC.EW(i, list.size());
        Message obtain = Message.obtain();
        if (z) {
            obtain.what = 4;
            obtain.obj = com.bytedance.sdk.openadsdk.mediation.YB.Jjt.EW(i);
        } else if (z2) {
            obtain.what = 5;
        } else if (z4) {
            obtain.what = 1;
            obtain.arg1 = 10003;
            obtain.obj = com.bytedance.sdk.openadsdk.mediation.YB.Jjt.EW(i);
        }
        if (z2) {
            j = this.uZU;
        } else {
            j = this.Uo;
        }
        if (!z3 && (handler2 = this.oIF) != null) {
            if (obtain.what == 4) {
                handler2.removeMessages(4, com.bytedance.sdk.openadsdk.mediation.YB.Jjt.EW(i));
            } else if (obtain.arg1 == 10003) {
                handler2.removeMessages(1, com.bytedance.sdk.openadsdk.mediation.YB.Jjt.EW(i));
            } else {
                handler2.removeMessages(1);
            }
            this.oIF.sendMessageDelayed(obtain, j);
        }
        if (this.jio != 0 && (handler = this.oIF) != null) {
            handler.removeMessages(3);
            this.oIF.sendEmptyMessageDelayed(3, this.jio);
        }
        boolean z5 = false;
        for (int i2 = 0; i2 < list.size(); i2++) {
            try {
                if (EW(list.get(i2), list.size())) {
                    z5 = true;
                }
            } catch (Exception unused) {
            }
        }
        return z5;
    }

    public void Zd(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        int i;
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar;
        if (this.oIF != null && btk != null) {
            lc(btk.dms());
            EW(btk.dms(), btk.YB(), btk.ypP(), com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(btk.NP(), btk.EW()), 0, "Profit Load");
            lc(list, btk);
            if (btk.dZO() == 0 && !rHn.NP(list)) {
                String rkJ = list.get(0).rkJ();
                if (NP(rkJ)) {
                    this.du.addAll(list);
                    this.QK.put(Integer.valueOf(list.get(0).oKp()), 3);
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "returned ordinary advertisements were filtered by Server Bidding ... Slotid:" + rkJ);
                    return;
                }
            }
            if (!btk.lc()) {
                this.phC.EW(btk.dms());
            }
            if (k_()) {
                NP(list, btk);
            }
            Zd(list);
            lc(list);
            if (btk.lc()) {
                this.sq = 2;
                Uo();
            } else if (!this.EW.get() && !this.NP.get()) {
                if (!rHn.NP(list) && list.get(0).ktR() && xW()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "P layer advertisement has successfully returned to loadsort:" + list.get(0).XDO() + ", showsort:" + list.get(0).XDO());
                    this.QK.put(Integer.valueOf(list.get(0).oKp()), 2);
                    Uo();
                } else if (((!PS() && !UtC()) || (PS() && fg() && ((i = this.sq) == 2 || i == 3))) && !rHn.NP(list) && WDI() && (((oAVar = this.Zd) != null && oAVar.oA() && this.MP.EW()) || (!this.MP.lc() && list.get(0).pi()))) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Normal layer advertisement has successfully returned loadSort:" + list.get(0).XDO() + " ,showSort:" + list.get(0).oKp());
                    if (dms()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Satisfies the return conditions of the advertisement...return directly...");
                        Uo();
                    }
                } else if (btk.lc() && !this.MP.lc() && WDI() && dms()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "severbidding ads return the result and meet the clientBidding waiting time, there is an advertisement in the advertisement pool directly ...");
                    Uo();
                } else if (this.phC.oIF() && dms()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "all levels and all Waterfall have been completed directly ...");
                    Uo();
                }
            }
        }
    }

    public int dZO(int i) {
        for (int i2 = 0; i2 < this.Jjt.size(); i2++) {
            int i3 = i + i2 + 1;
            if (i3 < this.Jjt.size()) {
                Integer num = this.Jjt.get(i3);
                num.intValue();
                Integer num2 = this.QK.get(num);
                if (num2 != null && num2.intValue() == 0) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public void lc(int i, boolean z) {
        int seu = seu(i);
        if (seu >= 0) {
            EW(seu, z);
        } else if (yh() && !this.gJT) {
            this.gJT = true;
            int dZO = dZO(i);
            if (dZO > 0) {
                if (this.Jjt.get(dZO).intValue() > 0) {
                    for (int i2 = 0; i2 < Yx(); i2++) {
                        int i3 = dZO + i2;
                        if (i3 < this.Jjt.size()) {
                            EW(i3, z);
                        }
                    }
                } else if (this.Jjt.get(dZO).intValue() == 0) {
                    EW(dZO, z);
                } else if (!du()) {
                    EW(dZO, z);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    @JProtect
    public boolean oA(int i) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.Zd()) {
            return YB(i);
        }
        return super.oA(i);
    }

    public int seu(int i) {
        for (int i2 = 0; i2 < this.Jjt.size(); i2++) {
            int i3 = i + i2 + 1;
            if (i3 < this.Jjt.size()) {
                Integer num = this.Jjt.get(i3);
                int intValue = num.intValue();
                Integer num2 = this.QK.get(num);
                if (intValue < -100 && num2 != null && num2.intValue() == 0) {
                    return i3;
                }
            }
        }
        return -1;
    }

    public boolean yh() {
        Integer num;
        for (int i = 0; i < this.Jjt.size(); i++) {
            if (this.Jjt.get(i).intValue() < -100 && (num = this.QK.get(this.Jjt.get(i))) != null && (num.intValue() == 0 || num.intValue() == 1)) {
                return false;
            }
        }
        return true;
    }

    public int ypP(int i) {
        int i2 = -1;
        for (int i3 = 0; i3 < this.Jjt.size(); i3++) {
            if (this.Jjt.get(i3).intValue() == i) {
                i2 = i3;
            }
        }
        return i2;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc
    @JProtect
    public void ypP() {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.Zd()) {
            this.gJT = false;
            XS();
            Wd();
            return;
        }
        super.ypP();
    }

    public void EW(int i, int i2, boolean z) {
        int AJB;
        if (i2 < -100) {
            lc(i, z);
        } else if (i2 == -100) {
            EW(i + 1, z);
        } else if (i2 == 0) {
            for (int i3 = 0; i3 < Yx(); i3++) {
                int i4 = i + i3 + 1;
                if (i4 < this.Jjt.size()) {
                    EW(i4, z);
                }
            }
        } else if (!this.MP.NP() && (AJB = AJB(i)) >= 0) {
            EW(AJB, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    @JProtect
    public void EW(Message message) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.Zd()) {
            NP(message);
        } else {
            super.EW(message);
        }
    }

    public void lc(com.bytedance.sdk.openadsdk.mediation.NP.EW ew, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list3;
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar;
        int AJB;
        int i;
        if (this.oIF == null || btk == null) {
            return;
        }
        lc(btk.dms());
        NP((List<com.bytedance.sdk.openadsdk.mediation.lc.lc>) null, ew);
        if (ew != null) {
            EW(btk.dms(), btk.YB(), btk.ypP(), com.bytedance.sdk.openadsdk.mediation.lc.EW.EW(btk.NP(), btk.EW()), ew.lc, ew.Zd);
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "ad load fail...........adnName:" + btk.YB() + " ,slotId:" + btk.dms() + ",slotType:" + btk.dZO() + ",loadSort:" + btk.seu() + ",showSort:" + btk.AJB() + " ，adError:" + ew.toString());
        }
        if (btk.dZO() == 0 && NP(btk.dms())) {
            return;
        }
        if (!btk.lc()) {
            this.phC.EW(btk.dms());
        }
        this.phC.EW(btk.seu(), btk.dms());
        if (btk.oA() || btk.Zd()) {
            this.phC.lc();
            eUA();
        }
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.oA() && dms() && this.MP.EW() && (!PS() || (PS() && fg() && ((i = this.sq) == 2 || i == 3)))) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "price mode ... waterfall best price");
            Uo();
        } else if (btk.lc()) {
            if (!this.MP.lc() && WDI() && dms()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "severbidding ads have a return result and meet the advertisement pool in the advertisement pool when the clientBidding wait time ...");
                Uo();
                return;
            }
            this.sq = 2;
            if (jio()) {
                Uo();
            } else {
                NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20006, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20006)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
            }
        } else if (this.EW.get() || this.NP.get()) {
        } else {
            List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list4 = this.UtC;
            if ((list4 != null && list4.size() > 0) || (((list = this.Mw) != null && list.size() > 0) || (((list2 = this.PS) != null && list2.size() > 0) || ((list3 = this.du) != null && list3.size() > 0)))) {
                if (!this.phC.EW() && this.phC.oIF() && dms()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "all levels and all Waterfall have been completed directly ...");
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "There are advertisements in the current advertisement pool and the return conditions of client bididing are met...Give a successful callback...");
                    Uo();
                    return;
                }
            } else if (!this.phC.EW() && this.phC.oIF() && (lcVar = this.dZO) != null && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.mediation.Zd.YB.EW.EW(lcVar.AJB()))) {
                NP(ew, btk);
                return;
            }
            Integer num = this.QK.get(Integer.valueOf(btk.AJB()));
            if (btk.AJB() < -100) {
                if (num != null && num.intValue() != 4) {
                    Handler handler = this.oIF;
                    if (handler != null) {
                        handler.removeMessages(4, com.bytedance.sdk.openadsdk.mediation.YB.Jjt.EW(btk.AJB()));
                    }
                    this.QK.put(Integer.valueOf(btk.AJB()), 3);
                    int ypP = ypP(btk.AJB());
                    if (ypP >= 0) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current level is: " + btk.AJB() + "The P layer request failed -----onAdFailed--》 Load the next layer -nextIdx= " + ypP);
                        lc(ypP, true);
                    }
                }
            } else if (btk.oIF() && num != null && num.intValue() != 4) {
                Handler handler2 = this.oIF;
                if (handler2 != null) {
                    handler2.removeMessages(1, com.bytedance.sdk.openadsdk.mediation.YB.Jjt.EW(btk.AJB()));
                }
                if (!this.MP.NP()) {
                    this.QK.put(Integer.valueOf(btk.AJB()), 3);
                    int ypP2 = ypP(btk.AJB());
                    if (ypP2 >= 0 && (AJB = AJB(ypP2)) >= 0) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current level is: " + btk.AJB() + "The normal layer request failed -----onAdFailed--》 Load the next layer -nextIdx= " + AJB);
                        EW(AJB, true);
                    }
                }
            }
            if ((this.phC.EW() || this.phC.oIF()) && dms()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "all ads have failed to load ....");
                NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20005, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20005)), btk);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA, com.bytedance.sdk.openadsdk.mediation.EW.oA.EW
    @JProtect
    public void EW(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.Zd()) {
            Zd(list, btk);
        } else {
            super.EW(list, btk);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA, com.bytedance.sdk.openadsdk.mediation.EW.oA.EW
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk btk) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null && oAVar.Zd()) {
            lc(ew, btk);
        } else {
            super.EW(ew, btk);
        }
    }

    public void NP(Message message) {
        int ypP;
        int AJB;
        int ypP2;
        int AJB2;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2;
        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list3;
        int i = message.what;
        if (i != 10) {
            switch (i) {
                case 1:
                    if (message.arg1 == 10003) {
                        Integer num = (Integer) message.obj;
                        int intValue = num.intValue();
                        this.QK.put(num, 4);
                        if (PS() && !fg()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current layer timeout .... Server Bidding's request has not returned, and continue to execute the next layer of ordinary layer (not necessarily executed) .... mttcommonadpoolist.size () =" + this.Mw.size());
                            if (this.MP.NP() || (ypP2 = ypP(intValue)) < 0 || (AJB2 = AJB(ypP2)) < 0) {
                                return;
                            }
                            EW(AJB2, false);
                            return;
                        } else if (!WDI()) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current layer timeout .... The ordinary advertising pool has no advertisement to try to execute the lower level (not necessarily executed) .... mttcommonadpoolist.size () =" + this.Mw.size());
                            if (this.MP.NP() || (ypP = ypP(intValue)) < 0 || (AJB = AJB(ypP)) < 0) {
                                return;
                            }
                            EW(AJB, false);
                            return;
                        } else {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current layer timeout .... The advertising pool already has an advertisement that does not execute the lower level .... mttcommonadpoolist.size () =" + this.Mw.size());
                            if (dms()) {
                                com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
                                if (oAVar != null && oAVar.oA() && this.Mw.size() >= MP()) {
                                    if (this.MP.EW()) {
                                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "price mode, best price REQUEST_TIME_OUT_LEVEL  ...Give a successful callback...");
                                        Uo();
                                        return;
                                    }
                                    return;
                                }
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current layer timeout .... Advertising pools have not executed the lower level and meet the return conditions of client bidding .... mttComMonpoolist.size () =" + this.Mw.size());
                                Uo();
                                return;
                            }
                            return;
                        }
                    }
                    return;
                case 2:
                    Jd();
                    return;
                case 3:
                    ltG();
                    return;
                case 4:
                    Integer num2 = (Integer) message.obj;
                    int intValue2 = num2.intValue();
                    Integer num3 = this.QK.get(num2);
                    if (num3 != null && num3.intValue() == 1) {
                        this.QK.put(num2, 4);
                    }
                    if (!xW()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current layer timed out...the P-layer advertising pool has no advertisements or the number is not up to the standard, try to execute the lower layer (not necessarily executed)....mTTPAdPoolList.size()=" + this.UtC.size());
                        int ypP3 = ypP(intValue2);
                        if (ypP3 >= 0) {
                            lc(ypP3, false);
                            return;
                        }
                        return;
                    }
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.lc(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "The current layer timed out...the advertisement pool already has a P-type advertisement and does not execute the lower layer...mTTPAdPoolList.size()=" + this.UtC.size());
                    Uo();
                    return;
                case 5:
                    this.PVN.set(true);
                    if (PS() && fg()) {
                        if (WDI()) {
                            com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar2 = this.Zd;
                            if (oAVar2 != null && oAVar2.oA() && this.Mw.size() >= MP()) {
                                if (this.MP.EW()) {
                                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "REQUEST_TIME_OUT_LEVEL_CLENT price mode, best price ...Give a successful callback...");
                                    Uo();
                                }
                            } else {
                                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "severbidding advertisement successfully returned and reached clientBidding, the number of advertisements in the advertising pool is satisfied ... directly ...");
                                Uo();
                            }
                        }
                        if (this.phC.EW() || !this.phC.oIF()) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "all ads have been loaded ...");
                        List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list4 = this.UtC;
                        if ((list4 != null && list4.size() > 0) || (((list = this.Mw) != null && list.size() > 0) || (((list2 = this.PS) != null && list2.size() > 0) || ((list3 = this.du) != null && list3.size() > 0)))) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "severbidding advertisement returns and reaches clientBidding, all the advertisements have returned results ... directly ...");
                            Uo();
                            return;
                        }
                        NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20005, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20005)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
                        return;
                    }
                    return;
                case 6:
                    super.EW(message);
                    return;
                default:
                    return;
            }
        }
        this.sq = 2;
        if (jio()) {
            Uo();
        } else {
            NP(new com.bytedance.sdk.openadsdk.mediation.NP.EW(20006, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(20006)), (com.bytedance.sdk.openadsdk.mediation.Zd.oIF.bTk) null);
        }
    }

    private void lc() {
        if (WDI()) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "Throw a successful callback_The number of advertisements in the advertisement pool is satisfied and directly returns...");
            if (dms()) {
                com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
                if (oAVar != null && oAVar.oA() && this.Mw.size() >= MP()) {
                    if (this.MP.EW()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "price mode, best price ...Give a successful callback...");
                        Uo();
                        return;
                    }
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP(PAGUserInfoForSegment.TAG, com.bytedance.sdk.openadsdk.mediation.EW.lc.NP.EW(this.bTk) + "There are advertisements in the current advertisement pool and the return conditions of client bididing are met...Give a successful callback...");
                Uo();
            }
        }
    }
}

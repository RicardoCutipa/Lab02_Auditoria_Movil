package com.bytedance.sdk.openadsdk.Jjt;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ypP;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements Comparable<EW> {
    private final String NP;
    private long Wd;
    private int lc;
    private int oA;
    private int oIF;
    private final ArrayList<Long> EW = new ArrayList<>();
    private final ArrayList<Long> Zd = new ArrayList<>();
    private final ArrayList<Long> bTk = new ArrayList<>();
    private final ArrayList<Long> dZO = new ArrayList<>();
    private final HashMap<String, NP> seu = new HashMap<>();
    private int AJB = 0;
    private int YB = 0;
    private final HashMap<String, NP> ypP = new HashMap<>();
    private int dms = 0;
    private final ArrayList<String> Jjt = new ArrayList<>();

    public EW(String str) {
        this.NP = str;
    }

    private void NP(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        long j;
        HashSet hashSet;
        HashSet hashSet2;
        HashSet hashSet3;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        int[] ypP = com.bytedance.sdk.openadsdk.bTk.EW.EW().ypP();
        long j2 = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        if (ypP != null) {
            int i4 = 0;
            while (i4 < ypP.length) {
                int i5 = ypP[i4];
                long j3 = elapsedRealtime - (i5 * j2);
                Iterator<String> it2 = this.ypP.keySet().iterator();
                long j4 = 0;
                while (it2.hasNext()) {
                    String next = it2.next();
                    Iterator<String> it3 = it2;
                    NP np = this.ypP.get(next);
                    if (np != null) {
                        long EW = np.EW(j3, elapsedRealtime);
                        j4 += EW;
                        if (EW <= 0 && i4 == ypP.length - 1) {
                            hashSet4.add(next);
                        }
                    }
                    it2 = it3;
                }
                if (j4 != 0) {
                    jSONObject.put("lp_stay_t_".concat(String.valueOf(i5)), j4);
                    hashSet2 = hashSet4;
                    hashSet3 = hashSet5;
                    long optInt = jSONObject2.optInt("lp_stay_t_".concat(String.valueOf(i5))) + j4;
                    if (optInt != 0) {
                        jSONObject2.put("lp_stay_t_".concat(String.valueOf(i5)), optInt);
                    }
                } else {
                    hashSet2 = hashSet4;
                    hashSet3 = hashSet5;
                }
                i4++;
                hashSet4 = hashSet2;
                hashSet5 = hashSet3;
                j2 = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            }
        }
        HashSet hashSet6 = hashSet4;
        HashSet hashSet7 = hashSet5;
        int[] dms = com.bytedance.sdk.openadsdk.bTk.EW.EW().dms();
        if (dms != null) {
            int i6 = 0;
            while (i6 < dms.length) {
                int i7 = dms[i6];
                long j5 = elapsedRealtime - (i7 * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
                Iterator<String> it4 = this.seu.keySet().iterator();
                int i8 = 0;
                long j6 = 0;
                while (it4.hasNext()) {
                    String next2 = it4.next();
                    Iterator<String> it5 = it4;
                    NP np2 = this.seu.get(next2);
                    if (np2 != null) {
                        long EW2 = np2.EW(j5, elapsedRealtime);
                        j6 += EW2;
                        if (EW2 > 20000) {
                            i8++;
                        }
                        if (EW2 <= 0 && i6 == dms.length - 1) {
                            hashSet = hashSet7;
                            hashSet.add(next2);
                            hashSet7 = hashSet;
                            it4 = it5;
                        }
                    }
                    hashSet = hashSet7;
                    hashSet7 = hashSet;
                    it4 = it5;
                }
                HashSet hashSet8 = hashSet7;
                if (j6 != 0) {
                    jSONObject.put("v_stay_t_".concat(String.valueOf(i7)), j6);
                    j = elapsedRealtime;
                    long optInt2 = jSONObject2.optInt("v_stay_t_".concat(String.valueOf(i7))) + j6;
                    if (optInt2 != 0) {
                        jSONObject2.put("v_stay_t_".concat(String.valueOf(i7)), optInt2);
                    }
                } else {
                    j = elapsedRealtime;
                }
                if (i8 != 0) {
                    jSONObject.put("v_20s_play_c_".concat(String.valueOf(i7)), i8);
                    int optInt3 = jSONObject2.optInt("v_20s_play_c_".concat(String.valueOf(i7))) + i8;
                    if (optInt3 != 0) {
                        jSONObject2.put("v_20s_play_c_".concat(String.valueOf(i7)), optInt3);
                    }
                }
                i6++;
                hashSet7 = hashSet8;
                elapsedRealtime = j;
            }
        }
        HashSet hashSet9 = hashSet7;
        if (!hashSet6.isEmpty()) {
            Iterator it6 = hashSet6.iterator();
            while (it6.hasNext()) {
                this.ypP.remove((String) it6.next());
            }
        }
        if (!hashSet9.isEmpty()) {
            Iterator it7 = hashSet9.iterator();
            while (it7.hasNext()) {
                this.seu.remove((String) it7.next());
            }
        }
        if (com.bytedance.sdk.openadsdk.bTk.EW.EW().Jjt() && (i3 = this.AJB) != 0) {
            jSONObject.put("v_stay_t_s", i3);
            int optInt4 = jSONObject2.optInt("v_stay_t_s") + this.AJB;
            if (optInt4 != 0) {
                jSONObject2.put("v_stay_t_s", optInt4);
            }
        }
        if (com.bytedance.sdk.openadsdk.bTk.EW.EW().Wd() && (i2 = this.dms) != 0) {
            jSONObject.put("lp_stay_t_s", i2);
            int optInt5 = jSONObject2.optInt("lp_stay_t_s") + this.dms;
            if (optInt5 != 0) {
                jSONObject2.put("lp_stay_t_s", optInt5);
            }
        }
        if (!com.bytedance.sdk.openadsdk.bTk.EW.EW().PS() || (i = this.YB) == 0) {
            return;
        }
        jSONObject.put("v_30p_play_c_s", i);
        int optInt6 = jSONObject2.optInt("v_30p_play_c_s") + this.YB;
        if (optInt6 != 0) {
            jSONObject2.put("v_30p_play_c_s", optInt6);
        }
    }

    public void EW(@NonNull String str, @Nullable String str2) {
        NP np;
        NP np2;
        NP np3;
        NP np4;
        NP np5;
        NP np6;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1908685858:
                if (str.equals("landingContinue")) {
                    c = 0;
                    break;
                }
                break;
            case -1769688545:
                if (str.equals("landingPause")) {
                    c = 1;
                    break;
                }
                break;
            case -1766371189:
                if (str.equals("landingStart")) {
                    c = 2;
                    break;
                }
                break;
            case -1643912491:
                if (str.equals("feed_over")) {
                    c = 3;
                    break;
                }
                break;
            case -1643892427:
                if (str.equals("feed_play")) {
                    c = 4;
                    break;
                }
                break;
            case 3529469:
                if (str.equals("show")) {
                    c = 5;
                    break;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    c = 6;
                    break;
                }
                break;
            case 533457448:
                if (str.equals("feed_continue")) {
                    c = 7;
                    break;
                }
                break;
            case 566194974:
                if (str.equals("feed_break")) {
                    c = '\b';
                    break;
                }
                break;
            case 578633749:
                if (str.equals("feed_pause")) {
                    c = '\t';
                    break;
                }
                break;
            case 695109002:
                if (str.equals("landingFinish")) {
                    c = '\n';
                    break;
                }
                break;
            case 702698279:
                if (str.equals("videoPercent30")) {
                    c = 11;
                    break;
                }
                break;
            case 1338624943:
                if (str.equals("videoForceBreak")) {
                    c = '\f';
                    break;
                }
                break;
            case 1671642405:
                if (str.equals("dislike")) {
                    c = '\r';
                    break;
                }
                break;
            case 1912965437:
                if (str.equals("play_error")) {
                    c = 14;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (TextUtils.isEmpty(str2) || (np = this.ypP.get(str2)) == null) {
                    return;
                }
                np.Zd(SystemClock.elapsedRealtime());
                return;
            case 1:
                if (TextUtils.isEmpty(str2) || (np2 = this.ypP.get(str2)) == null) {
                    return;
                }
                np2.lc(SystemClock.elapsedRealtime());
                return;
            case 2:
                if (TextUtils.isEmpty(str2) || this.ypP.get(str2) != null) {
                    return;
                }
                NP np7 = new NP();
                this.ypP.put(str2, np7);
                np7.EW(SystemClock.elapsedRealtime());
                return;
            case 3:
            case '\b':
            case '\f':
            case 14:
                if (TextUtils.isEmpty(str2) || (np3 = this.seu.get(str2)) == null || np3.EW() == NP.oA) {
                    return;
                }
                np3.NP(SystemClock.elapsedRealtime());
                if (com.bytedance.sdk.openadsdk.bTk.EW.EW().Jjt()) {
                    this.AJB = (int) (this.AJB + np3.EW(this.Wd, SystemClock.elapsedRealtime()));
                    return;
                }
                return;
            case 4:
                this.bTk.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.bTk.EW.EW().dZO()) {
                    this.oIF++;
                }
                if (TextUtils.isEmpty(str2) || this.seu.get(str2) != null) {
                    return;
                }
                NP np8 = new NP();
                this.seu.put(str2, np8);
                np8.EW(SystemClock.elapsedRealtime());
                return;
            case 5:
                this.EW.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.bTk.EW.EW().bTk()) {
                    this.lc++;
                    return;
                }
                return;
            case 6:
                if (this.Jjt.contains(str2)) {
                    return;
                }
                if (this.Jjt.size() > 50) {
                    this.Jjt.subList(0, 25).clear();
                }
                this.Jjt.add(str2);
                this.Zd.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (com.bytedance.sdk.openadsdk.bTk.EW.EW().oIF()) {
                    this.oA++;
                    return;
                }
                return;
            case 7:
                if (TextUtils.isEmpty(str2) || (np4 = this.seu.get(str2)) == null) {
                    return;
                }
                np4.Zd(SystemClock.elapsedRealtime());
                return;
            case '\t':
                if (TextUtils.isEmpty(str2) || (np5 = this.seu.get(str2)) == null) {
                    return;
                }
                np5.lc(SystemClock.elapsedRealtime());
                return;
            case '\n':
                if (TextUtils.isEmpty(str2) || (np6 = this.ypP.get(str2)) == null || np6.EW() == NP.oA) {
                    return;
                }
                np6.NP(SystemClock.elapsedRealtime());
                if (com.bytedance.sdk.openadsdk.bTk.EW.EW().Wd()) {
                    this.dms = (int) (this.dms + np6.EW(this.Wd, SystemClock.elapsedRealtime()));
                    return;
                }
                return;
            case 11:
                if (com.bytedance.sdk.openadsdk.bTk.EW.EW().PS()) {
                    this.YB++;
                    return;
                }
                return;
            case '\r':
                this.dZO.add(Long.valueOf(SystemClock.elapsedRealtime()));
                return;
            default:
                return;
        }
    }

    public JSONObject EW(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            EW(jSONObject2, jSONObject);
            NP(jSONObject2, jSONObject);
        } catch (Throwable th) {
            ypP.NP(th.getMessage());
        }
        return jSONObject2;
    }

    public String NP() {
        return this.NP;
    }

    private void EW(String str, JSONObject jSONObject, ArrayList<Long> arrayList, int[] iArr, long j, JSONObject jSONObject2) throws JSONException {
        int size = arrayList.size() - 1;
        int i = 0;
        for (int i2 : iArr) {
            long j2 = j - (i2 * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            while (size >= 0 && arrayList.get(size).longValue() >= j2) {
                i++;
                size--;
            }
            if (i != 0) {
                jSONObject.put(str + i2, i);
                int optInt = jSONObject2.optInt(str + i2) + i;
                if (optInt != 0) {
                    jSONObject2.put(str + i2, optInt);
                }
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    private void EW(@NonNull JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        int i;
        int i2;
        int i3;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        EW("show_c_", jSONObject, this.EW, com.bytedance.sdk.openadsdk.bTk.EW.EW().seu(), elapsedRealtime, jSONObject2);
        EW("click_c_", jSONObject, this.Zd, com.bytedance.sdk.openadsdk.bTk.EW.EW().AJB(), elapsedRealtime, jSONObject2);
        EW("v_play_c_", jSONObject, this.bTk, com.bytedance.sdk.openadsdk.bTk.EW.EW().YB(), elapsedRealtime, jSONObject2);
        EW("dislike_c_", jSONObject, this.dZO, com.bytedance.sdk.openadsdk.bTk.EW.EW().Mw(), elapsedRealtime, jSONObject2);
        if (com.bytedance.sdk.openadsdk.bTk.EW.EW().bTk() && (i3 = this.lc) != 0) {
            jSONObject.put("show_c_s", i3);
            int optInt = jSONObject2.optInt("show_c_s") + this.lc;
            if (optInt != 0) {
                jSONObject2.put("show_c_s", optInt);
            }
        }
        if (com.bytedance.sdk.openadsdk.bTk.EW.EW().oIF() && (i2 = this.oA) != 0) {
            jSONObject.put("click_c_s", i2);
            int optInt2 = jSONObject2.optInt("click_c_s") + this.oA;
            if (optInt2 != 0) {
                jSONObject2.put("click_c_s", optInt2);
            }
        }
        if (!com.bytedance.sdk.openadsdk.bTk.EW.EW().dZO() || (i = this.oIF) == 0) {
            return;
        }
        jSONObject.put("v_play_c_s", i);
        int optInt3 = jSONObject2.optInt("v_play_c_s") + this.oIF;
        if (optInt3 != 0) {
            jSONObject2.put("v_play_c_s", optInt3);
        }
    }

    public void EW() {
        this.Wd = SystemClock.elapsedRealtime();
        this.YB = 0;
        this.oA = 0;
        this.lc = 0;
        this.dms = 0;
        this.AJB = 0;
        this.oIF = 0;
    }

    @Override // java.lang.Comparable
    /* renamed from: EW */
    public int compareTo(EW ew) {
        return ew.lc - this.lc;
    }
}

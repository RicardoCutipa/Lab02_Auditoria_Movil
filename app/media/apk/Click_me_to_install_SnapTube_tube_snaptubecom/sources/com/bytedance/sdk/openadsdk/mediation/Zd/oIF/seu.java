package com.bytedance.sdk.openadsdk.mediation.Zd.oIF;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Map;
/* loaded from: classes.dex */
public class seu {
    private int AJB;
    private final long EW = SystemClock.elapsedRealtime();
    private long NP;
    private int Zd;
    private long bTk;
    private long dZO;
    private long lc;
    private long oA;
    private long oIF;
    private long seu;

    public void EW() {
        this.NP = SystemClock.elapsedRealtime();
    }

    public void NP() {
        this.lc = SystemClock.elapsedRealtime();
    }

    public void Zd() {
        this.oA = SystemClock.elapsedRealtime();
    }

    public long lc() {
        return this.NP;
    }

    public long oA() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.EW;
        long j2 = elapsedRealtime - j;
        long j3 = this.NP;
        this.oIF = j3 - j;
        long j4 = this.lc;
        this.dZO = j4 - j3;
        long j5 = this.oA;
        this.seu = j5 - j4;
        this.bTk = elapsedRealtime - j5;
        return j2;
    }

    public void EW(int i) {
        this.Zd = i;
    }

    public void EW(String str) {
        this.AJB = str.getBytes().length;
    }

    public void EW(@NonNull Map<String, Object> map) {
        try {
            map.put("client_start_time", Long.valueOf(this.oIF));
            map.put("network_time", Long.valueOf(this.dZO));
            map.put("server_time", Integer.valueOf(this.Zd));
            map.put("client_end_time", Long.valueOf(this.seu));
            map.put("switch_thread_time", Long.valueOf(this.bTk));
            map.put(Format.Fields.SIZE, Integer.valueOf(this.AJB));
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA("ServerBiddingDurationModel", "add extra info error", th);
        }
    }
}

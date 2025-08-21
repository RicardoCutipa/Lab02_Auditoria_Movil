package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Wd implements com.bytedance.sdk.component.adexpress.lc {
    public final int AJB;
    public final float EW;
    public final boolean Jjt;
    public int Mw;
    public final float NP;
    public JSONObject PS;
    public boolean UtC;
    public SparseArray<lc.EW> Wd;
    public final String YB;
    public final float Zd;
    public final long bTk;
    public final int dZO;
    public JSONObject dms;
    public final float lc;
    public final long oA;
    public final int oIF;
    public final int seu;
    public int ypP;

    /* loaded from: classes.dex */
    public static class EW {
        private int AJB;
        private int Jjt;
        private JSONObject Mw;
        private long NP;
        private boolean UtC;
        private JSONObject Wd;
        private int YB;
        private float Zd;
        private float bTk;
        private int dZO;
        private int dms;
        private long lc;
        private float oA;
        private float oIF;
        private int seu;
        private String ypP;
        private boolean PS = false;
        protected SparseArray<lc.EW> EW = new SparseArray<>();

        public EW EW(int i) {
            this.Jjt = i;
            return this;
        }

        public EW NP(int i) {
            this.dms = i;
            return this;
        }

        public EW Zd(float f) {
            this.oIF = f;
            return this;
        }

        public EW bTk(int i) {
            this.YB = i;
            return this;
        }

        public EW lc(float f) {
            this.bTk = f;
            return this;
        }

        public EW oA(int i) {
            this.AJB = i;
            return this;
        }

        public EW EW(JSONObject jSONObject) {
            this.Wd = jSONObject;
            return this;
        }

        public EW NP(long j) {
            this.lc = j;
            return this;
        }

        public EW Zd(int i) {
            this.seu = i;
            return this;
        }

        public EW lc(int i) {
            this.dZO = i;
            return this;
        }

        public EW EW(boolean z) {
            this.UtC = z;
            return this;
        }

        public EW NP(float f) {
            this.oA = f;
            return this;
        }

        public EW EW(long j) {
            this.NP = j;
            return this;
        }

        public EW NP(JSONObject jSONObject) {
            this.Mw = jSONObject;
            return this;
        }

        public EW EW(float f) {
            this.Zd = f;
            return this;
        }

        public EW NP(boolean z) {
            this.PS = z;
            return this;
        }

        public EW EW(String str) {
            this.ypP = str;
            return this;
        }

        public EW EW(SparseArray<lc.EW> sparseArray) {
            this.EW = sparseArray;
            return this;
        }

        public Wd EW() {
            return new Wd(this);
        }
    }

    private Wd(@NonNull EW ew) {
        this.UtC = false;
        this.EW = ew.oIF;
        this.NP = ew.bTk;
        this.lc = ew.oA;
        this.Zd = ew.Zd;
        this.oA = ew.lc;
        this.bTk = ew.NP;
        this.oIF = ew.dZO;
        this.dZO = ew.seu;
        this.seu = ew.AJB;
        this.AJB = ew.YB;
        this.YB = ew.ypP;
        this.Wd = ew.EW;
        this.Jjt = ew.UtC;
        this.ypP = ew.dms;
        this.dms = ew.Wd;
        this.Mw = ew.Jjt;
        this.PS = ew.Mw;
        this.UtC = ew.PS;
    }
}

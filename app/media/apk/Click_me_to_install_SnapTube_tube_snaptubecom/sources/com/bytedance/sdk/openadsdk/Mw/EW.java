package com.bytedance.sdk.openadsdk.Mw;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes.dex */
public class EW {
    private static Context Zd;
    private static final long oA = System.currentTimeMillis();
    private NP EW;
    private com.bytedance.sdk.openadsdk.Mw.lc.EW NP;
    private Boolean lc;
    private int bTk = 0;
    private final ArrayList<Zd> oIF = new ArrayList<>();
    private Runnable dZO = new Runnable() { // from class: com.bytedance.sdk.openadsdk.Mw.EW.2
        @Override // java.lang.Runnable
        public void run() {
            EW ew = EW.this;
            ew.lc = Boolean.valueOf(ew.EW.isMonitorOpen());
            if (!EW.this.lc.booleanValue()) {
                return;
            }
            EW ew2 = EW.this;
            ew2.EW(ew2.oIF);
            EW.this.oIF.clear();
        }
    };
    private Runnable seu = new Runnable() { // from class: com.bytedance.sdk.openadsdk.Mw.EW.4
        @Override // java.lang.Runnable
        public void run() {
            int i;
            String str;
            String str2;
            String str3;
            ArrayList arrayList;
            String str4 = "BusMonitorCenter";
            String str5 = "is_init";
            String str6 = "mediation";
            try {
                SQLiteDatabase NP = com.bytedance.sdk.openadsdk.Mw.EW.EW.NP();
                if (NP != null) {
                    String[] strArr = {"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", Format.Fields.TAG, "label", CampaignEx.JSON_KEY_TIMESTAMP, "mediation", "is_init", "extra"};
                    String[] strArr2 = {String.valueOf(EW.oA)};
                    try {
                        int max = Math.max(10, EW.this.EW.getOnceLogCount());
                        if (max > 100) {
                            i = 10;
                        } else {
                            i = max;
                        }
                        Cursor query = NP.query("monitor_table", strArr, "timestamp <= ?", strArr2, null, null, null, String.valueOf(i));
                        if (query != null) {
                            ArrayList arrayList2 = new ArrayList();
                            int i2 = i;
                            ArrayList arrayList3 = new ArrayList();
                            while (query.moveToNext()) {
                                str = str4;
                                try {
                                    com.bytedance.sdk.openadsdk.Mw.NP.EW ew = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                    if (query.getColumnIndex("_id") >= 0) {
                                        arrayList = arrayList2;
                                        str2 = str5;
                                        str3 = str6;
                                        long j = query.getLong(query.getColumnIndex("_id"));
                                        ew.EW(j);
                                        arrayList3.add(String.valueOf(j));
                                    } else {
                                        str2 = str5;
                                        str3 = str6;
                                        arrayList = arrayList2;
                                    }
                                    if (query.getColumnIndex("sdk_version") >= 0) {
                                        ew.EW(query.getString(query.getColumnIndex("sdk_version")));
                                    }
                                    if (query.getColumnIndex("scene") >= 0) {
                                        ew.NP(query.getString(query.getColumnIndex("scene")));
                                    }
                                    if (query.getColumnIndex("start_count") >= 0) {
                                        ew.EW(query.getInt(query.getColumnIndex("start_count")));
                                    }
                                    if (query.getColumnIndex("success_count") >= 0) {
                                        ew.NP(query.getInt(query.getColumnIndex("success_count")));
                                    }
                                    if (query.getColumnIndex("fail_count") >= 0) {
                                        ew.lc(query.getInt(query.getColumnIndex("fail_count")));
                                    }
                                    if (query.getColumnIndex("rit") >= 0) {
                                        ew.lc(query.getString(query.getColumnIndex("rit")));
                                    }
                                    if (query.getColumnIndex(Format.Fields.TAG) >= 0) {
                                        ew.Zd(query.getString(query.getColumnIndex(Format.Fields.TAG)));
                                    }
                                    if (query.getColumnIndex("label") >= 0) {
                                        ew.oA(query.getString(query.getColumnIndex("label")));
                                    }
                                    String str7 = str3;
                                    if (query.getColumnIndex(str7) >= 0) {
                                        ew.bTk(query.getString(query.getColumnIndex(str7)));
                                    }
                                    String str8 = str2;
                                    if (query.getColumnIndex(str8) >= 0) {
                                        ew.Zd(query.getInt(query.getColumnIndex(str8)));
                                    }
                                    if (query.getColumnIndex("extra") >= 0) {
                                        ew.oIF(query.getString(query.getColumnIndex("extra")));
                                    }
                                    arrayList2 = arrayList;
                                    arrayList2.add(ew);
                                    str4 = str;
                                    str6 = str7;
                                    str5 = str8;
                                } catch (Throwable th) {
                                    th = th;
                                    str4 = str;
                                    Log.e(str4, th.getMessage());
                                }
                            }
                            str = str4;
                            query.close();
                            str4 = str;
                            Log.i(str4, "exec upload ...");
                            if (!arrayList2.isEmpty()) {
                                try {
                                    EW.this.EW.onMonitorUpload(arrayList2);
                                    SQLiteDatabase EW = com.bytedance.sdk.openadsdk.Mw.EW.EW.EW();
                                    if (EW != null && EW.isOpen()) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("_id IN (");
                                        for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                                            sb.append("?");
                                            if (i3 < arrayList3.size() - 1) {
                                                sb.append(RequestTimeModel.DELIMITER);
                                            }
                                        }
                                        sb.append(")");
                                        EW.delete("monitor_table", sb.toString(), (String[]) arrayList3.toArray(new String[0]));
                                        if (EW.this.NP != null) {
                                            EW.this.NP.EW(EW.oA);
                                        }
                                    }
                                    if (arrayList2.size() >= i2 && EW.this.bTk <= 1000) {
                                        EW.this.EW(false);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    Log.e(str4, th.getMessage());
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    };

    private EW(NP np) {
        try {
            this.EW = new BusMonitorDependWrapper(np);
            this.NP = new com.bytedance.sdk.openadsdk.Mw.lc.EW(np.getContext());
            Zd = np.getContext();
        } catch (Throwable th) {
            Log.e("BusMonitorCenter", th.getMessage());
        }
    }

    public static /* synthetic */ int Zd(EW ew) {
        int i = ew.bTk;
        ew.bTk = i + 1;
        return i;
    }

    private boolean lc() {
        if (this.lc == null) {
            NP np = this.EW;
            if (np == null || np.getContext() == null || this.EW.getHandler() == null) {
                return false;
            }
        } else {
            NP np2 = this.EW;
            if (np2 == null || np2.getContext() == null || !this.EW.isMonitorOpen() || this.EW.getHandler() == null) {
                return false;
            }
        }
        return true;
    }

    public static EW EW(NP np) {
        return new EW(np);
    }

    public static Context EW() {
        Context context = Zd;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public void EW(final Zd zd) {
        if (zd == null || !lc()) {
            return;
        }
        this.EW.getHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Mw.EW.1
            @Override // java.lang.Runnable
            public void run() {
                EW ew = EW.this;
                ew.lc = Boolean.valueOf(ew.EW.isMonitorOpen());
                if (!EW.this.lc.booleanValue()) {
                    return;
                }
                EW.this.oIF.add(zd);
                if (EW.this.oIF.size() >= 10) {
                    EW ew2 = EW.this;
                    ew2.EW(ew2.oIF);
                    EW.this.oIF.clear();
                }
            }
        });
        this.EW.getHandler().removeCallbacks(this.dZO);
        this.EW.getHandler().postDelayed(this.dZO, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(List<Zd> list) {
        com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel;
        if (list == null || list.isEmpty()) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                SQLiteDatabase EW = com.bytedance.sdk.openadsdk.Mw.EW.EW.EW();
                if (EW != null) {
                    try {
                        EW.beginTransaction();
                        for (int i = 0; i < list.size(); i++) {
                            Zd zd = list.get(i);
                            if (zd != null && (generatorModel = zd.generatorModel()) != null) {
                                Cursor query = EW.query("monitor_table", new String[]{"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", Format.Fields.TAG, "label", CampaignEx.JSON_KEY_TIMESTAMP, "mediation", "is_init", "extra"}, new StringBuilder("sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND extra = ?").toString(), new String[]{generatorModel.NP(), generatorModel.lc(), generatorModel.oIF(), generatorModel.dZO(), generatorModel.seu(), generatorModel.YB(), String.valueOf(generatorModel.ypP()), generatorModel.dms()}, null, null, null);
                                if (query != null) {
                                    if (query.moveToNext()) {
                                        if (query.getColumnIndex("_id") >= 0) {
                                            generatorModel.EW(query.getLong(query.getColumnIndex("_id")));
                                        }
                                        if (query.getColumnIndex("start_count") >= 0) {
                                            generatorModel.EW(query.getInt(query.getColumnIndex("start_count")) + generatorModel.Zd());
                                        }
                                        if (query.getColumnIndex("success_count") >= 0) {
                                            generatorModel.NP(query.getInt(query.getColumnIndex("success_count")) + generatorModel.oA());
                                        }
                                        if (query.getColumnIndex("fail_count") >= 0) {
                                            generatorModel.lc(query.getInt(query.getColumnIndex("fail_count")) + generatorModel.bTk());
                                        }
                                        if (query.getColumnIndex(CampaignEx.JSON_KEY_TIMESTAMP) >= 0) {
                                            generatorModel.NP(Math.min(query.getLong(query.getColumnIndex(CampaignEx.JSON_KEY_TIMESTAMP)), generatorModel.AJB()));
                                        }
                                    }
                                    query.close();
                                }
                                ContentValues contentValues = new ContentValues();
                                if (generatorModel.EW() > 0) {
                                    contentValues.put("_id", Long.valueOf(generatorModel.EW()));
                                }
                                contentValues.put("sdk_version", generatorModel.NP());
                                contentValues.put("scene", generatorModel.lc());
                                contentValues.put("start_count", Integer.valueOf(generatorModel.Zd()));
                                contentValues.put("success_count", Integer.valueOf(generatorModel.oA()));
                                contentValues.put("fail_count", Integer.valueOf(generatorModel.bTk()));
                                contentValues.put("rit", generatorModel.oIF());
                                contentValues.put(Format.Fields.TAG, generatorModel.dZO());
                                contentValues.put("label", generatorModel.seu());
                                contentValues.put(CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(generatorModel.AJB()));
                                contentValues.put("mediation", generatorModel.YB());
                                contentValues.put("is_init", Integer.valueOf(generatorModel.ypP()));
                                contentValues.put("extra", generatorModel.dms());
                                EW.insertWithOnConflict("monitor_table", null, contentValues, 5);
                            }
                        }
                        Log.i("BusMonitorCenter", "exec save size = " + list.size());
                        EW.setTransactionSuccessful();
                    } catch (Throwable th) {
                        th = th;
                        sQLiteDatabase = EW;
                        try {
                            Log.e("BusMonitorCenter", th.getMessage());
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.endTransaction();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Throwable th3) {
                                    Log.e("BusMonitorCenter", th3.getMessage());
                                }
                            }
                            throw th2;
                        }
                    }
                }
                if (EW != null) {
                    EW.endTransaction();
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            Log.e("BusMonitorCenter", th5.getMessage());
        }
    }

    public void EW(final boolean z) {
        NP np = this.EW;
        if (np == null || np.getHandler() == null || this.EW.getContext() == null || this.NP == null || !this.EW.isMonitorOpen()) {
            return;
        }
        this.EW.getHandler().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Mw.EW.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EW.Zd(EW.this);
                    if (z) {
                        long EW = EW.this.NP.EW();
                        if (EW == 0) {
                            EW.this.NP.EW(System.currentTimeMillis());
                            return;
                        } else if (EW.oA - EW < EW.this.EW.getUploadIntervalTime()) {
                            return;
                        }
                    }
                    if (EW.this.EW.getHandler() != null) {
                        EW.this.EW.getHandler().post(EW.this.seu);
                    }
                } catch (Throwable th) {
                    Log.e("BusMonitorCenter", th.getMessage());
                }
            }
        }, Math.max(this.EW.getOnceLogInterval(), 10000));
    }
}

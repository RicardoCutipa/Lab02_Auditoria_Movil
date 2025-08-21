package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.an;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.net.URLEncoder;
/* loaded from: classes3.dex */
public class q extends a<com.mbridge.msdk.foundation.entity.n> {
    private static final String a = "com.mbridge.msdk.foundation.db.q";
    private static q b;

    private q(g gVar) {
        super(gVar);
    }

    public static q a(g gVar) {
        if (b == null) {
            synchronized (q.class) {
                try {
                    if (b == null) {
                        b = new q(gVar);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
        if (r1 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0029, code lost:
        if (r1 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized int a() {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            r1 = 0
            java.lang.String r2 = "select count(*) from reward_report"
            android.database.sqlite.SQLiteDatabase r3 = r4.getReadableDatabase()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            android.database.Cursor r1 = r3.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            if (r1 == 0) goto L1e
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            if (r2 == 0) goto L1e
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            goto L1e
        L1a:
            r0 = move-exception
            goto L2e
        L1c:
            r2 = move-exception
            goto L26
        L1e:
            if (r1 == 0) goto L2c
        L20:
            r1.close()     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L2c
            goto L2c
        L24:
            r0 = move-exception
            goto L34
        L26:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L2c
            goto L20
        L2c:
            monitor-exit(r4)
            return r0
        L2e:
            if (r1 == 0) goto L33
            r1.close()     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L33
        L33:
            throw r0     // Catch: java.lang.Throwable -> L24
        L34:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L24
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.q.a():int");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:55:0x01c9
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    public final synchronized java.util.List<com.mbridge.msdk.foundation.entity.n> a(java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.q.a(java.lang.String):java.util.List");
    }

    public final synchronized long a(com.mbridge.msdk.foundation.entity.n nVar) {
        try {
            if (nVar != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("key", nVar.a());
                    contentValues.put(GuardianManager.NETWORK_TYPE, Integer.valueOf(nVar.k()));
                    contentValues.put("network_str", nVar.l());
                    contentValues.put("isCompleteView", Integer.valueOf(nVar.w()));
                    contentValues.put("watchedMillis", Integer.valueOf(nVar.x()));
                    contentValues.put(MRAIDPresenter.VIDEO_LENGTH, Integer.valueOf(nVar.p()));
                    if (!TextUtils.isEmpty(nVar.r())) {
                        contentValues.put("offerUrl", nVar.r());
                    }
                    if (!TextUtils.isEmpty(nVar.h())) {
                        contentValues.put("reason", URLEncoder.encode(nVar.h(), "utf-8"));
                    }
                    contentValues.put(DbParams.KEY_CHANNEL_RESULT, Integer.valueOf(nVar.m()));
                    contentValues.put(IntentUtil.DURATION, nVar.n());
                    contentValues.put("videoSize", Long.valueOf(nVar.o()));
                    contentValues.put("type", nVar.t());
                    String s = nVar.s();
                    if (!TextUtils.isEmpty(s)) {
                        contentValues.put(CampaignEx.ENDCARD_URL, s);
                    }
                    String q = nVar.q();
                    if (!TextUtils.isEmpty(q)) {
                        contentValues.put(CampaignEx.JSON_KEY_VIDEO_URL, q);
                    }
                    String f = nVar.f();
                    if (!TextUtils.isEmpty(f)) {
                        contentValues.put("rid", f);
                    }
                    String g = nVar.g();
                    if (!TextUtils.isEmpty(g)) {
                        contentValues.put("rid_n", g);
                    }
                    String z = nVar.z();
                    if (!TextUtils.isEmpty(z)) {
                        contentValues.put("template_url", z);
                    }
                    String v = nVar.v();
                    if (!TextUtils.isEmpty(v)) {
                        contentValues.put(CampaignEx.JSON_KEY_IMAGE_URL, v);
                    }
                    String d = nVar.d();
                    if (!TextUtils.isEmpty(d)) {
                        contentValues.put("ad_type", URLEncoder.encode(d, "utf-8"));
                    }
                    contentValues.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, nVar.c());
                    contentValues.put("campaignId", nVar.e());
                    if ("2000039".equals(nVar.a())) {
                        String a2 = com.mbridge.msdk.foundation.entity.n.a(nVar);
                        if (an.b(a2)) {
                            contentValues.put("h5_click_data", a2);
                        }
                    }
                    String b2 = nVar.b();
                    if (!TextUtils.isEmpty(b2)) {
                        contentValues.put("resource_type", URLEncoder.encode(b2, "utf-8"));
                    }
                    String j = nVar.j();
                    if (!TextUtils.isEmpty(j)) {
                        contentValues.put("device_id", URLEncoder.encode(j, "utf-8"));
                    }
                    String i = nVar.i();
                    if (!TextUtils.isEmpty(i)) {
                        contentValues.put("creative", URLEncoder.encode(i, "utf-8"));
                    }
                    contentValues.put(CampaignEx.JSON_KEY_NEW_INTERSTITIAL_AD_SPACE_T, Integer.valueOf(nVar.u()));
                    return getWritableDatabase().insert("reward_report", null, contentValues);
                } catch (Exception e) {
                    e.printStackTrace();
                    ad.b(a, e.getMessage());
                }
            }
            return -1L;
        } catch (Throwable th) {
            throw th;
        }
    }
}

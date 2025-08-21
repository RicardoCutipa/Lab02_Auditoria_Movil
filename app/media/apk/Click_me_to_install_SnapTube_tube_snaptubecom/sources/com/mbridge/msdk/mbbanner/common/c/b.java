package com.mbridge.msdk.mbbanner.common.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.b;
import com.mbridge.msdk.foundation.same.net.h.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.an;
import com.mbridge.msdk.foundation.tools.ao;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.out.MBridgeIds;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
/* loaded from: classes3.dex */
public class b {
    private static final String a = "b";
    private Context b;
    private com.mbridge.msdk.mbbanner.common.a.c d;
    private com.mbridge.msdk.mbbanner.common.util.a e;
    private com.mbridge.msdk.mbbanner.common.b.b f;
    private com.mbridge.msdk.mbbanner.common.b.d g;
    private int c = 0;
    private volatile boolean h = false;
    private Timer i = new Timer();
    private volatile List<String> j = new ArrayList();
    private volatile boolean k = false;
    private volatile boolean l = false;
    private volatile boolean m = false;
    private String n = "";

    /* loaded from: classes3.dex */
    public static class a implements com.mbridge.msdk.foundation.same.c.c {
        private b a;
        private String b;
        private CampaignEx c;

        public a(b bVar, String str, CampaignEx campaignEx) {
            this.a = bVar;
            this.b = str;
            this.c = campaignEx;
        }

        @Override // com.mbridge.msdk.foundation.same.c.c
        public final void onFailedLoad(String str, String str2) {
            if (MBridgeConstans.DEBUG) {
                ad.c(b.a, "DownloadImageListener campaign image fail");
            }
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(this.b, 1, str2, false, this.c);
            }
        }

        @Override // com.mbridge.msdk.foundation.same.c.c
        public final void onSuccessLoad(Bitmap bitmap, String str) {
            if (MBridgeConstans.DEBUG) {
                ad.c(b.a, "DownloadImageListener campaign image success");
            }
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(this.b, 1, str, true, this.c);
            }
        }
    }

    public b(Context context, com.mbridge.msdk.mbbanner.common.a.c cVar, com.mbridge.msdk.mbbanner.common.b.b bVar, com.mbridge.msdk.mbbanner.common.util.a aVar) {
        this.b = context.getApplicationContext();
        this.d = cVar;
        this.f = bVar;
        this.e = aVar;
    }

    private int b(String str) {
        try {
            int b = this.d.b();
            if (b > this.d.c()) {
                return 0;
            }
            return b;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    private void a(String str) {
        if (this.m) {
            return;
        }
        if ((this.k || this.l) && this.j.size() == 0) {
            ad.c(a, "在子线程处理业务逻辑 完成");
            this.h = true;
            this.m = true;
            this.i.cancel();
            this.e.a(this.f, str);
            this.g.a(str);
        }
    }

    public final void a(String str, int i, String str2, boolean z, CampaignEx campaignEx) {
        if (z) {
            if (i == 1) {
                ad.c(a, "downloadResource--> Success Image");
                synchronized (this) {
                    try {
                        this.j.remove(str2);
                        if (this.j.size() == 0) {
                            a(str);
                        }
                    } finally {
                    }
                }
                return;
            } else if (i == 2) {
                ad.c(a, "downloadResource--> Success banner_html");
                this.l = true;
                a(str);
                return;
            } else if (i == 3) {
                ad.c(a, "downloadResource--> Success banner_url");
                this.k = true;
                a(str);
                return;
            } else {
                return;
            }
        }
        if (i == -1) {
            String str3 = a;
            ad.b(str3, " unitId =" + str + " --> time out!");
        }
        this.i.cancel();
        String str4 = a;
        ad.c(str4, "在子线程处理业务逻辑 完成");
        ad.c(str4, "downloadResource--> Fail");
        this.h = true;
        com.mbridge.msdk.foundation.c.b bVar = new com.mbridge.msdk.foundation.c.b(880027);
        MBridgeIds mBridgeIds = new MBridgeIds();
        mBridgeIds.setUnitId(str);
        bVar.a(mBridgeIds);
        bVar.a(campaignEx);
        this.e.b(this.f, bVar);
        this.g.a(str);
    }

    public final void a(String str, String str2, com.mbridge.msdk.mbbanner.common.a.b bVar, com.mbridge.msdk.mbbanner.common.b.d dVar) {
        boolean z;
        try {
            ad.c(a, "requestCampaign--> started");
            this.g = dVar;
            com.mbridge.msdk.mbbanner.common.f.a aVar = new com.mbridge.msdk.mbbanner.common.f.a() { // from class: com.mbridge.msdk.mbbanner.common.c.b.2
                @Override // com.mbridge.msdk.mbbanner.common.f.a
                public final void a(CampaignUnit campaignUnit) {
                    try {
                        ad.c(b.a, "requestCampaign--> Succeed");
                        b.this.e.a(b.this.f, campaignUnit, this.unitId);
                        b.a(b.this, this.unitId, campaignUnit);
                    } catch (Exception e) {
                        String str3 = b.a;
                        ad.c(str3, "requestCampaign--> Fail with exception = " + e.getMessage());
                        com.mbridge.msdk.foundation.c.b bVar2 = new com.mbridge.msdk.foundation.c.b(880000);
                        bVar2.a(new MBridgeIds(this.placementId, this.unitId));
                        bVar2.a((campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().isEmpty()) ? null : campaignUnit.getAds().get(0));
                        bVar2.a((Throwable) e);
                        b.this.e.a(b.this.f, bVar2);
                        b.this.g.a(this.unitId);
                    }
                }

                @Override // com.mbridge.msdk.mbbanner.common.f.a
                public final void a(int i, String str3) {
                    String str4 = b.a;
                    ad.c(str4, "requestCampaign--> Fail errorCode:" + i + " msg:" + str3);
                    com.mbridge.msdk.foundation.c.b bVar2 = new com.mbridge.msdk.foundation.c.b(880003);
                    bVar2.a(i + "#" + str3);
                    bVar2.a(new MBridgeIds(this.placementId, this.unitId));
                    b.this.e.a(b.this.f, bVar2);
                    b.this.g.a(this.unitId);
                }
            };
            aVar.setUnitId(str2);
            aVar.setPlacementId(str);
            aVar.setAdType(296);
            com.mbridge.msdk.mbbanner.common.e.a aVar2 = new com.mbridge.msdk.mbbanner.common.e.a(this.b);
            this.c = b(str2);
            e a2 = com.mbridge.msdk.mbbanner.common.a.d.a(false, this.b, str2, this.d.a(), this.c, bVar);
            String d = ai.d(str2);
            if (!TextUtils.isEmpty(d)) {
                a2.a("j", d);
            }
            String c = bVar.c();
            if (TextUtils.isEmpty(c)) {
                z = false;
            } else {
                aVar.a(c);
                z = true;
            }
            this.e.a(z);
            aVar2.choiceV3OrV5BySetting(1, a2, aVar, c);
        } catch (Exception e) {
            ad.b(a, e.getMessage());
            com.mbridge.msdk.foundation.c.b bVar2 = new com.mbridge.msdk.foundation.c.b(880002);
            bVar2.a(new MBridgeIds(str, str2));
            this.e.a(this.f, bVar2);
            this.g.a(str2);
        }
    }

    private List<CampaignEx> a(final String str, CampaignUnit campaignUnit) {
        ArrayList arrayList = new ArrayList();
        if (campaignUnit != null) {
            try {
                if (campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                    ArrayList<CampaignEx> ads = campaignUnit.getAds();
                    String str2 = a;
                    ad.c(str2, "getNeedShowList 总共返回的campaign有：" + ads.size());
                    for (int i = 0; i < ads.size(); i++) {
                        final CampaignEx campaignEx = ads.get(i);
                        if (campaignEx != null) {
                            if (campaignEx.getOfferType() != 99) {
                                if (TextUtils.isEmpty(campaignEx.getBannerUrl()) && TextUtils.isEmpty(campaignEx.getBannerHtml()) && TextUtils.isEmpty(campaignEx.getImageUrl())) {
                                }
                                if (ai.c(campaignEx)) {
                                    campaignEx.setRtinsType(ai.c(this.b, campaignEx.getPackageName()) ? 1 : 2);
                                }
                                if (com.mbridge.msdk.foundation.same.b.a(this.b, campaignEx)) {
                                    arrayList.add(campaignEx);
                                } else {
                                    ai.a(str, campaignEx, com.mbridge.msdk.foundation.same.a.x);
                                    this.n = "APP ALREADY INSTALLED";
                                }
                                final Context context = this.b;
                                try {
                                    com.mbridge.msdk.foundation.same.b.a(campaignEx, context, null, new b.a() { // from class: com.mbridge.msdk.mbbanner.common.c.b.3
                                        @Override // com.mbridge.msdk.foundation.same.b.a
                                        public final void a(String str3, com.mbridge.msdk.foundation.same.report.d.b bVar) {
                                            if (!TextUtils.isEmpty(str3)) {
                                                com.mbridge.msdk.foundation.same.report.d.d dVar = new com.mbridge.msdk.foundation.same.report.d.d();
                                                dVar.a("unit_id", str);
                                                bVar.a(str3, dVar);
                                                try {
                                                    com.mbridge.msdk.foundation.same.report.d.c.a().a(str3, bVar, campaignEx, context, r5);
                                                } catch (Exception e) {
                                                    if (MBridgeConstans.DEBUG) {
                                                        e.printStackTrace();
                                                    }
                                                }
                                            }
                                        }
                                    });
                                } catch (Exception e) {
                                    if (MBridgeConstans.DEBUG) {
                                        e.printStackTrace();
                                    }
                                }
                            }
                        }
                    }
                    String str3 = a;
                    ad.c(str3, "getNeedShowList 返回有以下带有视频素材的campaign：" + arrayList.size());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return arrayList;
    }

    private void a(String str, List<CampaignEx> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (CampaignEx campaignEx : list) {
            if (!TextUtils.isEmpty(campaignEx.getImageUrl())) {
                this.j.add(campaignEx.getImageUrl());
                com.mbridge.msdk.foundation.same.c.b.a(this.b).a(campaignEx.getImageUrl(), new a(this, str, campaignEx));
            }
        }
    }

    private String a(String str, String str2, CampaignEx campaignEx) {
        File file;
        Throwable th;
        File file2;
        FileOutputStream fileOutputStream;
        String str3 = "";
        if (!TextUtils.isEmpty(str2)) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    try {
                        String a2 = com.mbridge.msdk.foundation.same.b.e.a(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_HTML);
                        String md5 = SameMD5.getMD5(ao.b(str2));
                        if (TextUtils.isEmpty(md5)) {
                            md5 = String.valueOf(System.currentTimeMillis());
                        }
                        file2 = new File(a2, md5.concat(".html"));
                        Uri.parse(str2).getPath();
                        fileOutputStream = new FileOutputStream(file2);
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                fileOutputStream.write(str2.getBytes());
                fileOutputStream.flush();
                str3 = file2.getAbsolutePath();
                fileOutputStream.close();
            } catch (Exception e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                e.printStackTrace();
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                file = new File(str3);
                if (!file.exists()) {
                }
                a(str, 2, str2, false, campaignEx);
                return str3;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
            file = new File(str3);
            if (!file.exists() && file.isFile() && file.canRead()) {
                a(str, 2, str2, true, campaignEx);
            } else {
                a(str, 2, str2, false, campaignEx);
            }
        }
        return str3;
    }

    public static /* synthetic */ void a(b bVar, final String str, final CampaignUnit campaignUnit) {
        com.mbridge.msdk.foundation.c.b bVar2;
        CampaignEx campaignEx;
        if (campaignUnit == null) {
            com.mbridge.msdk.foundation.c.b bVar3 = new com.mbridge.msdk.foundation.c.b(880003);
            MBridgeIds mBridgeIds = new MBridgeIds();
            mBridgeIds.setUnitId(str);
            bVar3.a(mBridgeIds);
            bVar.e.a(bVar.f, bVar3);
            bVar.g.a(str);
            return;
        }
        List<CampaignEx> a2 = bVar.a(str, campaignUnit);
        new Thread(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.c.b.4
            @Override // java.lang.Runnable
            public final void run() {
                ad.c(b.a, "在单独子线程保存数据库 开始");
                k.a(h.a(b.this.b)).a();
                CampaignUnit campaignUnit2 = campaignUnit;
                if (campaignUnit2 != null && campaignUnit2.getAds() != null && campaignUnit.getAds().size() > 0) {
                    BannerUtils.uisList(b.this.b, campaignUnit.getAds());
                }
                ad.c(b.a, "在单独子线程保存数据库 完成");
            }
        }).start();
        int i = 0;
        if (a2 != null && a2.size() != 0) {
            String str2 = a;
            ad.c(str2, "在子线程处理业务逻辑 开始");
            final CampaignEx campaignEx2 = a2.get(0);
            bVar.i.schedule(new TimerTask() { // from class: com.mbridge.msdk.mbbanner.common.c.b.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    if (!b.this.h) {
                        b.this.h = true;
                        b.this.a(str, -1, "", false, campaignEx2);
                    }
                }
            }, (long) MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
            bVar.d.a(campaignUnit.getSessionId());
            int i2 = bVar.c;
            try {
                if (a2.size() > 0) {
                    i2 += a2.size();
                }
                if (i2 > bVar.d.c()) {
                    ad.c(str2, "saveNextOffset 重置offset为0");
                    i2 = 0;
                }
                ad.c(str2, "saveNextOffset 算出 下次的offset是:" + i2);
                if (an.b(str)) {
                    bVar.d.a(i2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            String trim = campaignEx2.getBannerUrl().trim();
            if (!TextUtils.isEmpty(trim)) {
                if (!TextUtils.isEmpty(trim)) {
                    com.mbridge.msdk.mbbanner.common.b.e eVar = new com.mbridge.msdk.mbbanner.common.b.e(bVar, str, campaignEx2);
                    com.mbridge.msdk.foundation.same.report.d.b bVar4 = new com.mbridge.msdk.foundation.same.report.d.b();
                    bVar4.a(campaignEx2);
                    H5DownLoadManager.getInstance().download(bVar4, trim, eVar);
                }
                if (a2.size() > 0) {
                    while (i < a2.size()) {
                        a2.get(i).setBannerUrl(campaignEx2.getBannerUrl());
                        a2.get(i).setHasMBTplMark(true);
                        i++;
                    }
                }
            } else {
                String trim2 = campaignEx2.getBannerHtml().trim();
                if (!TextUtils.isEmpty(trim2)) {
                    String a3 = bVar.a(str, trim2, campaignEx2);
                    if (a2.size() > 0) {
                        while (i < a2.size()) {
                            a2.get(i).setBannerHtml(a3);
                            a2.get(i).setHasMBTplMark(trim2.contains("<MBTPLMARK>"));
                            i++;
                        }
                    }
                } else {
                    bVar.l = true;
                    bVar.k = true;
                }
            }
            bVar.a(str, a2);
            return;
        }
        ad.c(a, "tryDownloadOnLoadSuccess 返回的campaign 没有符合下载规则的");
        if (bVar.n.contains("INSTALLED")) {
            bVar2 = new com.mbridge.msdk.foundation.c.b(880021, "APP ALREADY INSTALLED");
        } else {
            bVar2 = new com.mbridge.msdk.foundation.c.b(880003);
        }
        MBridgeIds mBridgeIds2 = new MBridgeIds();
        mBridgeIds2.setUnitId(str);
        bVar2.a(mBridgeIds2);
        if (campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0 && (campaignEx = campaignUnit.getAds().get(0)) != null) {
            bVar2.a(campaignEx);
        }
        bVar.e.a(bVar.f, bVar2);
        bVar.g.a(str);
    }
}

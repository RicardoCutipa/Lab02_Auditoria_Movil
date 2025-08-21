package com.mbridge.msdk.newreward.function.d.c;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.newreward.a.c.a;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import java.io.File;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
abstract class r extends q implements OnDownloadStateListener<com.mbridge.msdk.newreward.function.d.a.b>, OnProgressStateListener<com.mbridge.msdk.newreward.function.d.a.b>, a.InterfaceC0310a {
    private com.mbridge.msdk.newreward.function.d.a.b a;
    private com.mbridge.msdk.newreward.function.d.a.a b;
    private b c;
    private String d;
    private String e;
    private DownloadMessage f;
    private DownloadRequest g;
    private String h;
    private String i;
    private x j;
    private String k = com.mbridge.msdk.foundation.same.b.e.a(com.mbridge.msdk.foundation.same.b.c.MBRIDGE_700_XML) + File.separator;
    private boolean l;

    public r(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.a.a aVar, b bVar2) {
        this.l = false;
        this.a = bVar;
        this.b = aVar;
        this.c = bVar2;
        this.d = bVar2.j();
        String a = com.mbridge.msdk.newreward.function.h.a.a(this.d);
        this.e = a;
        String replace = a.replace(".zip", "").replace(".xml", "");
        this.i = this.k + replace;
        this.c.a(true);
        File a2 = a(this.i);
        if (a2 != null && a2.exists()) {
            this.l = true;
            this.c.a(1);
            this.c.a(a2);
            this.c.b(true);
            this.c.a(false);
        }
    }

    public abstract String a();

    @Override // com.mbridge.msdk.newreward.function.d.c.p
    public void a(int i, x xVar) {
        this.j = xVar;
        if (xVar != null) {
            xVar.a(this.a, this.b, this);
        }
        if (this.l) {
            if (xVar != null) {
                xVar.b(this.a, this.b, this);
            }
        } else if (TextUtils.isEmpty(this.d)) {
            if (this.c.c()) {
                if (xVar != null) {
                    xVar.b(this.a, this.b, this);
                }
            } else if (xVar != null) {
                xVar.a(this.a, this.b, this, new MBridgeError(5, MBridgeError.ERROR_MESSAGE_DOWNLOAD_RESOURCE_URL_ERROR));
            }
        } else {
            int v = this.a.v();
            this.h = UUID.randomUUID().toString();
            long j = v;
            com.mbridge.msdk.newreward.a.c.a.a().a(this.h, j, this);
            this.f = new DownloadMessage(this.a, this.d, this.e, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_ZIP);
            DownloadRequest build = MBDownloadManager.getInstance().download(this.f).withReadTimeout(j).withConnectTimeout(j).withWriteTimeout(j).withDownloadPriority(DownloadPriority.HIGH).withHttpRetryCounter(1).withDirectoryPathInternal(this.k).withDownloadStateListener(this).withProgressStateListener(this).with("do_us_fi_re", Boolean.toString(true)).build();
            this.g = build;
            build.start();
        }
    }

    public com.mbridge.msdk.newreward.function.d.a.a b() {
        return this.b;
    }

    public com.mbridge.msdk.newreward.function.d.a.b c() {
        return this.a;
    }

    public a<?> d() {
        return this.c;
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public void onCancelDownload(DownloadMessage<com.mbridge.msdk.newreward.function.d.a.b> downloadMessage) {
        int i;
        if (MBridgeConstans.DEBUG) {
            ad.a("MBridgeDownloader", "onCancelDownload:  " + d().j());
        }
        com.mbridge.msdk.newreward.a.c.a.a().a(this.h);
        String str = this.g.get("cache", MBridgeConstans.API_REUQEST_CATEGORY_APP);
        b bVar = this.c;
        if (TextUtils.equals(str, MBridgeConstans.API_REUQEST_CATEGORY_APP)) {
            i = 2;
        } else {
            i = 1;
        }
        bVar.a(i);
        this.c.b(false);
        this.c.a(false);
        if (this.c.c()) {
            x xVar = this.j;
            if (xVar != null) {
                xVar.b(this.a, this.b, this);
                return;
            }
            return;
        }
        x xVar2 = this.j;
        if (xVar2 != null) {
            xVar2.a(this.a, this.b, this, new MBridgeError(4, MBridgeError.ERROR_MESSAGE_DOWNLOAD_DOWNLOAD_TIMEOUT));
        }
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public void onDownloadComplete(DownloadMessage<com.mbridge.msdk.newreward.function.d.a.b> downloadMessage) {
        x xVar;
        com.mbridge.msdk.newreward.function.d.a.b bVar;
        com.mbridge.msdk.newreward.function.d.a.a aVar;
        MBridgeError mBridgeError;
        x xVar2;
        int i;
        if (MBridgeConstans.DEBUG) {
            ad.a("MBridgeDownloader", "onDownloadComplete:  " + d().j() + " " + downloadMessage.getSaveFilePath());
        }
        com.mbridge.msdk.newreward.a.c.a.a().a(this.h);
        try {
            try {
                MBResourceManager.getInstance().unZip(downloadMessage.getSaveFilePath(), this.k);
                String str = this.g.get("cache", MBridgeConstans.API_REUQEST_CATEGORY_APP);
                b bVar2 = this.c;
                if (TextUtils.equals(str, MBridgeConstans.API_REUQEST_CATEGORY_APP)) {
                    i = 2;
                } else {
                    i = 1;
                }
                bVar2.a(i);
                this.c.b(true);
                this.c.a(false);
                this.c.a(a(this.i));
                this.c.a(2);
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    ad.a("MBridgeDownloader", "onDownloadComplete.unZip: " + e.getMessage());
                }
                if (this.c.c()) {
                    xVar2 = this.j;
                    if (xVar2 == null) {
                        return;
                    }
                } else {
                    xVar = this.j;
                    if (xVar != null) {
                        bVar = this.a;
                        aVar = this.b;
                        mBridgeError = new MBridgeError(6, MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR);
                    } else {
                        return;
                    }
                }
            }
            if (this.c.c()) {
                xVar2 = this.j;
                if (xVar2 == null) {
                    return;
                }
                xVar2.b(this.a, this.b, this);
                return;
            }
            xVar = this.j;
            if (xVar != null) {
                bVar = this.a;
                aVar = this.b;
                mBridgeError = new MBridgeError(6, MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR);
                xVar.a(bVar, aVar, this, mBridgeError);
            }
        } catch (Throwable th) {
            if (this.c.c()) {
                x xVar3 = this.j;
                if (xVar3 != null) {
                    xVar3.b(this.a, this.b, this);
                }
            } else {
                x xVar4 = this.j;
                if (xVar4 != null) {
                    xVar4.a(this.a, this.b, this, new MBridgeError(6, MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR));
                }
            }
            throw th;
        }
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public void onDownloadError(DownloadMessage<com.mbridge.msdk.newreward.function.d.a.b> downloadMessage, DownloadError downloadError) {
        int i;
        String str;
        com.mbridge.msdk.newreward.a.c.a.a().a(this.h);
        String str2 = this.g.get("cache", MBridgeConstans.API_REUQEST_CATEGORY_APP);
        b bVar = this.c;
        if (TextUtils.equals(str2, MBridgeConstans.API_REUQEST_CATEGORY_APP)) {
            i = 2;
        } else {
            i = 1;
        }
        bVar.a(i);
        this.c.b(false);
        this.c.a(false);
        if (this.j != null) {
            b bVar2 = this.c;
            if (bVar2 != null) {
                int h = bVar2.h();
                if (h != 2) {
                    if (h != 3) {
                        if (h == 4) {
                            str = MBridgeError.ERROR_MESSAGE_DOWNLOAD_EC_TEMPLATE_ERROR;
                        }
                    } else {
                        str = MBridgeError.ERROR_MESSAGE_DOWNLOAD_BIG_TEMPLATE_ERROR;
                    }
                } else {
                    str = MBridgeError.ERROR_MESSAGE_DOWNLOAD_VIDEO_TEMPLATE_ERROR;
                }
                MBridgeError mBridgeError = new MBridgeError(2, str);
                mBridgeError.setException(downloadError.getException());
                this.j.a(this.a, this.b, this, mBridgeError);
            }
            str = MBridgeError.ERROR_MESSAGE_DOWNLOAD_NETWORK_ERROR;
            MBridgeError mBridgeError2 = new MBridgeError(2, str);
            mBridgeError2.setException(downloadError.getException());
            this.j.a(this.a, this.b, this, mBridgeError2);
        }
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public void onDownloadStart(DownloadMessage<com.mbridge.msdk.newreward.function.d.a.b> downloadMessage) {
    }

    @Override // com.mbridge.msdk.foundation.download.OnProgressStateListener
    public void onProgress(DownloadMessage<com.mbridge.msdk.newreward.function.d.a.b> downloadMessage, DownloadProgress downloadProgress) {
    }

    private File b(String str) {
        JSONArray jSONArray;
        String a = com.mbridge.msdk.newreward.function.h.a.a(new File(str + File.separator + "template_config.json"));
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        try {
            jSONArray = new JSONArray(a);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                ad.a("MBridgeDownloader", "findTemplateFile: " + e.getMessage());
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("xml_type", "");
                if (!TextUtils.isEmpty(optString) && TextUtils.equals(optString, a())) {
                    File file = new File(str + File.separator + optJSONObject.optString("name", ""));
                    if (file.exists()) {
                        return file;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.mbridge.msdk.newreward.a.c.a.InterfaceC0310a
    public void a(String str, long j) {
        if (MBridgeConstans.DEBUG) {
            ad.a("MBridgeDownloader", "onTimeout: " + str + " " + d().j());
        }
        DownloadRequest downloadRequest = this.g;
        if (downloadRequest != null) {
            downloadRequest.cancel(this.f);
        }
    }

    private File a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str + ".xml");
        return (file.isFile() && file.exists()) ? file : b(str);
    }
}

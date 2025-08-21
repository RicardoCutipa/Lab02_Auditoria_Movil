package com.phoenix.download;

import com.google.gson.reflect.TypeToken;
import com.phoenix.download.DownloadInfo;
import com.wandoujia.download.rpc.h;
import java.util.HashMap;
import o.d03;
import o.dd1;
import org.apache.http.util.LangUtils;
/* loaded from: classes3.dex */
public class DownloadInfoSingle implements DownloadInfo {
    public final h a;
    public HashMap b = null;

    public DownloadInfoSingle(h hVar) {
        this.a = hVar;
    }

    public final HashMap a() {
        return (HashMap) d03.c(this.a.i, new TypeToken<HashMap<String, String>>() { // from class: com.phoenix.download.DownloadInfoSingle.1
        }.getType());
    }

    @Override // com.phoenix.download.DownloadInfo
    public long c() {
        return this.a.c();
    }

    @Override // com.phoenix.download.DownloadInfo
    public h d() {
        return this.a;
    }

    @Override // com.phoenix.download.DownloadInfo
    public long e() {
        return this.a.r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && getId() == ((DownloadInfoSingle) obj).getId()) {
            return true;
        }
        return false;
    }

    @Override // com.phoenix.download.DownloadInfo
    public String f(String str) {
        if ("running_description".equals(str)) {
            return this.a.e;
        }
        if (this.b == null) {
            this.b = a();
        }
        HashMap hashMap = this.b;
        if (hashMap == null) {
            return null;
        }
        return (String) hashMap.get(str);
    }

    @Override // com.phoenix.download.DownloadInfo
    public String g() {
        return this.a.b;
    }

    @Override // com.phoenix.download.DownloadInfo
    public DownloadInfo.ContentType getContentType() {
        return dd1.b(this.a.g);
    }

    @Override // com.phoenix.download.DownloadInfo
    public String getFilePath() {
        return this.a.m;
    }

    @Override // com.phoenix.download.DownloadInfo
    public long getId() {
        return this.a.a;
    }

    @Override // com.phoenix.download.DownloadInfo
    public DownloadInfo.Status getStatus() {
        return dd1.c(this.a.d());
    }

    @Override // com.phoenix.download.DownloadInfo
    public String getTitle() {
        return this.a.d;
    }

    @Override // com.phoenix.download.DownloadInfo
    public String h() {
        return this.a.h;
    }

    public int hashCode() {
        return LangUtils.hashCode(17, Long.valueOf(getId()));
    }

    @Override // com.phoenix.download.DownloadInfo
    public long i() {
        return this.a.f;
    }

    @Override // com.phoenix.download.DownloadInfo
    public boolean isVisible() {
        return this.a.p;
    }

    @Override // com.phoenix.download.DownloadInfo
    public long j() {
        return this.a.t;
    }

    @Override // com.phoenix.download.DownloadInfo
    public String k() {
        return this.a.b();
    }
}

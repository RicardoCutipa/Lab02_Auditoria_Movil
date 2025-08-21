package com.wandoujia.em.common.proto;

import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import net.pubnative.mediation.broadcast.MediationEventBus;
import o.dr4;
import o.nz2;
import o.pm3;
import o.vu6;
import o.xj5;
/* loaded from: classes4.dex */
public final class DownloadInfo implements Externalizable, dr4, vu6 {
    static final DownloadInfo DEFAULT_INSTANCE = new DownloadInfo();
    private static final HashMap<String, Integer> __fieldMap;
    private String format;
    private List<DownloadPart> parts;
    private String provider;
    private String size;

    static {
        HashMap<String, Integer> hashMap = new HashMap<>();
        __fieldMap = hashMap;
        hashMap.put(MediationEventBus.PARAM_PROVIDER, 1);
        hashMap.put(SnaptubeAdModel.KEY_FORMAT, 2);
        hashMap.put(Format.Fields.SIZE, 3);
        hashMap.put("parts", 4);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != obj2 && (obj == null || !obj.equals(obj2))) {
            return false;
        }
        return true;
    }

    public static DownloadInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static vu6 getSchema() {
        return DEFAULT_INSTANCE;
    }

    @Override // o.dr4
    public vu6 cachedSchema() {
        return DEFAULT_INSTANCE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DownloadInfo.class != obj.getClass()) {
            return false;
        }
        DownloadInfo downloadInfo = (DownloadInfo) obj;
        if (a(this.provider, downloadInfo.provider) && a(this.format, downloadInfo.format) && a(this.size, downloadInfo.size) && a(this.parts, downloadInfo.parts)) {
            return true;
        }
        return false;
    }

    public String getFieldName(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return "parts";
                }
                return Format.Fields.SIZE;
            }
            return SnaptubeAdModel.KEY_FORMAT;
        }
        return MediationEventBus.PARAM_PROVIDER;
    }

    public int getFieldNumber(String str) {
        Integer num = __fieldMap.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String getFormat() {
        return this.format;
    }

    public List<DownloadPart> getPartsList() {
        return this.parts;
    }

    public String getProvider() {
        return this.provider;
    }

    public String getSize() {
        return this.size;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.provider, this.format, this.size, this.parts});
    }

    @Override // o.vu6
    public boolean isInitialized(DownloadInfo downloadInfo) {
        return true;
    }

    public String messageFullName() {
        return DownloadInfo.class.getName();
    }

    public String messageName() {
        return DownloadInfo.class.getSimpleName();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        nz2.a(objectInput, this, this);
    }

    public void setFormat(String str) {
        this.format = str;
    }

    public void setPartsList(List<DownloadPart> list) {
        this.parts = list;
    }

    public void setProvider(String str) {
        this.provider = str;
    }

    public void setSize(String str) {
        this.size = str;
    }

    public String toString() {
        return "DownloadInfo{provider=" + this.provider + ", format=" + this.format + ", size=" + this.size + ", parts=" + this.parts + '}';
    }

    public Class<DownloadInfo> typeClass() {
        return DownloadInfo.class;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        nz2.b(objectOutput, this, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.vu6
    public void mergeFrom(pm3 pm3Var, DownloadInfo downloadInfo) throws IOException {
        while (true) {
            int b = pm3Var.b(this);
            if (b == 0) {
                return;
            }
            if (b == 1) {
                downloadInfo.provider = pm3Var.readString();
            } else if (b == 2) {
                downloadInfo.format = pm3Var.readString();
            } else if (b == 3) {
                downloadInfo.size = pm3Var.readString();
            } else if (b != 4) {
                pm3Var.a(b, this);
            } else {
                if (downloadInfo.parts == null) {
                    downloadInfo.parts = new ArrayList();
                }
                downloadInfo.parts.add(pm3Var.c(null, DownloadPart.getSchema()));
            }
        }
    }

    @Override // o.vu6
    public DownloadInfo newMessage() {
        return new DownloadInfo();
    }

    @Override // o.vu6
    public void writeTo(xj5 xj5Var, DownloadInfo downloadInfo) throws IOException {
        String str = downloadInfo.provider;
        if (str != null) {
            xj5Var.h(1, str, false);
        }
        String str2 = downloadInfo.format;
        if (str2 != null) {
            xj5Var.h(2, str2, false);
        }
        String str3 = downloadInfo.size;
        if (str3 != null) {
            xj5Var.h(3, str3, false);
        }
        List<DownloadPart> list = downloadInfo.parts;
        if (list != null) {
            for (DownloadPart downloadPart : list) {
                if (downloadPart != null) {
                    xj5Var.d(4, downloadPart, DownloadPart.getSchema(), true);
                }
            }
        }
    }
}

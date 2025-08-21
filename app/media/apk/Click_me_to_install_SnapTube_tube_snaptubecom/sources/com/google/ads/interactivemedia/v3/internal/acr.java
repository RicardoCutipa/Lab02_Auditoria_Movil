package com.google.ads.interactivemedia.v3.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class acr extends acj {
    private final int appVersion;
    private final String packageName;

    public acr(int i, String str) {
        this.appVersion = i;
        if (str != null) {
            this.packageName = str;
            return;
        }
        throw new NullPointerException("Null packageName");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acj
    public final int appVersion() {
        return this.appVersion;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof acj) {
            acj acjVar = (acj) obj;
            if (this.appVersion == acjVar.appVersion() && this.packageName.equals(acjVar.packageName())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.appVersion ^ 1000003) * 1000003) ^ this.packageName.hashCode();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.acj
    public final String packageName() {
        return this.packageName;
    }

    public final String toString() {
        int i = this.appVersion;
        String str = this.packageName;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 51);
        sb.append("MarketAppInfo{appVersion=");
        sb.append(i);
        sb.append(", packageName=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }
}

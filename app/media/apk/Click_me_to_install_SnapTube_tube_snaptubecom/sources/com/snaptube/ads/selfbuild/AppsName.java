package com.snaptube.ads.selfbuild;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.Serializable;
import java.util.Set;
import o.d03;
/* loaded from: classes3.dex */
public class AppsName implements Serializable {
    private Set<AppItem> appList;
    private Set<AppItem> installedList;
    private String udid;
    private Set<AppItem> uninstalledList;

    /* loaded from: classes3.dex */
    public static class AppItem implements Serializable {
        private long installTime;
        @NonNull
        private String packageName;

        public AppItem(@NonNull String str, long j) {
            this.packageName = str;
            this.installTime = j;
        }

        public boolean equals(Object obj) {
            if (obj instanceof AppItem) {
                return TextUtils.equals(((AppItem) obj).getPackageName(), this.packageName);
            }
            return super.equals(obj);
        }

        public long getInstallTime() {
            return this.installTime;
        }

        public String getPackageName() {
            return this.packageName;
        }

        public int hashCode() {
            return this.packageName.hashCode();
        }

        public void setInstallTime(long j) {
            this.installTime = j;
        }

        public void setPackageName(@NonNull String str) {
            this.packageName = str;
        }
    }

    public Set<AppItem> getAppList() {
        return this.appList;
    }

    public Set<AppItem> getInstalledList() {
        return this.installedList;
    }

    public String getUdid() {
        return this.udid;
    }

    public Set<AppItem> getUninstalledList() {
        return this.uninstalledList;
    }

    public void setAppList(Set<AppItem> set) {
        this.appList = set;
    }

    public void setInstalledList(Set<AppItem> set) {
        this.installedList = set;
    }

    public void setUdid(String str) {
        this.udid = str;
    }

    public void setUninstalledList(Set<AppItem> set) {
        this.uninstalledList = set;
    }

    public String toJsonString() {
        return d03.h(this);
    }
}

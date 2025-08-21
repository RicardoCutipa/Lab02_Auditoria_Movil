package com.snaptube.premium.selfupgrade.incremental_upgrade;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import java.io.File;
import java.io.Serializable;
import o.lc5;
import o.ng4;
@Keep
/* loaded from: classes4.dex */
public class UpgradeConfig implements Serializable {
    public static final UpgradeConfig NEWEST = new UpgradeConfig();
    public static final String STATUS_PENDING = "pending";
    public static final String STATUS_READY = "ready";
    public static final long serialVersionUID = 1;
    private String filePath;
    private UpgradeInfo fullInfo;
    private UpgradeMeta meta;
    private UpgradeInfo patchInfo;
    private boolean stop;
    public boolean update;

    /* loaded from: classes4.dex */
    public static class PackageInfo implements Serializable {
        public String md5;
        public long size;
        public String url;
    }

    /* loaded from: classes4.dex */
    public enum UpdatePriority {
        NORMAL,
        STRONG,
        MID
    }

    /* loaded from: classes4.dex */
    public static class UpgradeInfo implements Serializable {
        public int backoff;
        public PackageInfo packageInfo;
        public String status;
    }

    /* loaded from: classes4.dex */
    public static class UpgradeMeta implements Serializable {
        public static final long serialVersionUID = 1;
        public String changeLog;
        public boolean isForceUpdate;
        public int notifyInterval;
        public String popupBannerUrl;
        public int popupInterval;
        public UpdatePriority priority;
        public String subTitle;
        public String title;
        public String version;
    }

    private boolean isFileExist() {
        String filePath = getFilePath();
        if (!TextUtils.isEmpty(filePath) && new File(filePath).exists()) {
            return true;
        }
        return false;
    }

    public boolean canFullUpdate() {
        PackageInfo packageInfo;
        UpgradeInfo upgradeInfo = this.fullInfo;
        if (upgradeInfo != null && (packageInfo = upgradeInfo.packageInfo) != null && !TextUtils.isEmpty(packageInfo.url)) {
            return true;
        }
        return false;
    }

    public boolean canPatchUpdate() {
        PackageInfo packageInfo;
        UpgradeInfo upgradeInfo = this.patchInfo;
        if (upgradeInfo == null || !STATUS_READY.equals(upgradeInfo.status) || (packageInfo = this.patchInfo.packageInfo) == null || TextUtils.isEmpty(packageInfo.url)) {
            return false;
        }
        return true;
    }

    public boolean deleteApk() {
        String filePath = getFilePath();
        if (TextUtils.isEmpty(filePath)) {
            return false;
        }
        return new File(filePath).delete();
    }

    public int getBackOffTime() {
        if (usePatchUpdate() && STATUS_PENDING.equals(this.patchInfo.status)) {
            return this.patchInfo.backoff;
        }
        return 0;
    }

    public String getBigVersion() {
        String[] split;
        UpgradeMeta upgradeMeta = this.meta;
        if (upgradeMeta == null || TextUtils.isEmpty(upgradeMeta.version) || (split = this.meta.version.split("\\.")) == null || split.length < 2) {
            return "";
        }
        return split[0] + "." + split[1];
    }

    public String getChangeLog() {
        UpgradeMeta upgradeMeta = this.meta;
        if (upgradeMeta != null && !TextUtils.isEmpty(upgradeMeta.changeLog)) {
            return this.meta.changeLog;
        }
        return "";
    }

    public String getFilePath() {
        UpgradeConfig F;
        if (TextUtils.isEmpty(this.filePath) && (F = CheckSelfUpgradeManager.F()) != null && getVersionCode() == F.getVersionCode()) {
            this.filePath = F.filePath;
        }
        return this.filePath;
    }

    public long getFullFileSize() {
        PackageInfo packageInfo;
        UpgradeInfo upgradeInfo = this.fullInfo;
        if (upgradeInfo != null && (packageInfo = upgradeInfo.packageInfo) != null) {
            return packageInfo.size;
        }
        return 0L;
    }

    public String getFullMd5() {
        PackageInfo packageInfo;
        UpgradeInfo upgradeInfo = this.fullInfo;
        if (upgradeInfo != null && (packageInfo = upgradeInfo.packageInfo) != null && !TextUtils.isEmpty(packageInfo.md5)) {
            return this.fullInfo.packageInfo.md5;
        }
        return "";
    }

    public String getFullUrl() {
        PackageInfo packageInfo;
        UpgradeInfo upgradeInfo = this.fullInfo;
        if (upgradeInfo != null && (packageInfo = upgradeInfo.packageInfo) != null && !TextUtils.isEmpty(packageInfo.url)) {
            return this.fullInfo.packageInfo.url;
        }
        return "";
    }

    public long getNotifyInterval() {
        UpgradeMeta upgradeMeta = this.meta;
        if (upgradeMeta == null) {
            return 0L;
        }
        return upgradeMeta.notifyInterval;
    }

    public String getPatchMd5() {
        PackageInfo packageInfo;
        UpgradeInfo upgradeInfo = this.patchInfo;
        if (upgradeInfo != null && (packageInfo = upgradeInfo.packageInfo) != null && !TextUtils.isEmpty(packageInfo.md5)) {
            return this.patchInfo.packageInfo.md5;
        }
        return "";
    }

    public String getPatchUrl() {
        PackageInfo packageInfo;
        UpgradeInfo upgradeInfo = this.patchInfo;
        if (upgradeInfo != null && (packageInfo = upgradeInfo.packageInfo) != null && !TextUtils.isEmpty(packageInfo.url)) {
            return this.patchInfo.packageInfo.url;
        }
        return "";
    }

    public String getPopupBanner() {
        UpgradeMeta upgradeMeta = this.meta;
        if (upgradeMeta == null) {
            return "";
        }
        return upgradeMeta.popupBannerUrl;
    }

    public long getPopupInterval() {
        UpgradeMeta upgradeMeta = this.meta;
        if (upgradeMeta == null) {
            return 0L;
        }
        return upgradeMeta.popupInterval;
    }

    public UpdatePriority getPriority() {
        UpgradeMeta upgradeMeta = this.meta;
        if (upgradeMeta == null) {
            return null;
        }
        return upgradeMeta.priority;
    }

    public String getUpdateLog() {
        UpgradeMeta upgradeMeta = this.meta;
        if (upgradeMeta == null) {
            return "";
        }
        return upgradeMeta.changeLog;
    }

    public String getUpdateTitle() {
        UpgradeMeta upgradeMeta = this.meta;
        if (upgradeMeta == null) {
            return "";
        }
        return upgradeMeta.title;
    }

    public String getVersion() {
        UpgradeMeta upgradeMeta = this.meta;
        if (upgradeMeta == null) {
            return "";
        }
        return upgradeMeta.version;
    }

    public int getVersionCode() {
        String version = getVersion();
        if (TextUtils.isEmpty(version)) {
            return -1;
        }
        String[] split = version.split("\\.");
        if (split.length != 4) {
            return -1;
        }
        return lc5.d(split[3], -1);
    }

    public boolean isApkExist() {
        return isFileExist();
    }

    public boolean isApkMd5Correct() {
        String fullMd5 = getFullMd5();
        if (fullMd5 == null) {
            return false;
        }
        return fullMd5.equals(ng4.b(getFilePath()));
    }

    public boolean isNormalUpdate() {
        if (getPriority() == UpdatePriority.NORMAL) {
            return true;
        }
        return false;
    }

    public boolean isStop() {
        return this.stop;
    }

    public boolean isStrictForceUpdate() {
        UpgradeMeta upgradeMeta = this.meta;
        if (upgradeMeta != null && upgradeMeta.isForceUpdate) {
            return true;
        }
        return false;
    }

    public boolean isStrongUpdate() {
        if (getPriority() == UpdatePriority.STRONG) {
            return true;
        }
        return false;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public boolean usePatchUpdate() {
        if (this.patchInfo != null) {
            return true;
        }
        return false;
    }
}

package com.dayuwuxian.clean.bean;

import android.content.pm.ApplicationInfo;
import androidx.annotation.Keep;
import com.chad.library.adapter.base.entity.node.BaseExpandNode;
import com.chad.library.adapter.base.entity.node.BaseNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o.ko;
import o.lc5;
import org.jetbrains.annotations.Nullable;
@Keep
/* loaded from: classes2.dex */
public class AppInfo extends BaseExpandNode {
    private AppSize appSize;
    private boolean isCheck;
    private long mLastUsedTime;
    private String mName;
    private long mSize;
    private int launchCount = -1;
    private ko appIconBean = new ko("", null);

    @Keep
    /* loaded from: classes2.dex */
    public static class AppSize extends BaseExpandNode {
        private long appDataSize;
        private long appSize;

        public AppSize(long j, long j2) {
            this.appSize = j;
            this.appDataSize = j2;
        }

        public static AppSize convertFromString(String str) {
            String[] split = str.split(":");
            return new AppSize(lc5.e(split[0]), lc5.e(split[1]));
        }

        public static String covertToString(AppSize appSize) {
            return appSize.getAppSize() + ":" + appSize.getAppDataSize();
        }

        public long getAppDataSize() {
            return this.appDataSize;
        }

        public long getAppSize() {
            return this.appSize;
        }

        @Override // com.chad.library.adapter.base.entity.node.BaseNode
        @Nullable
        public List<BaseNode> getChildNode() {
            return Collections.emptyList();
        }
    }

    public AppInfo() {
        setExpanded(false);
    }

    public boolean equals(@androidx.annotation.Nullable Object obj) {
        if ((obj instanceof AppInfo) && ((AppInfo) obj).getPackageName().equals(getPackageName())) {
            return true;
        }
        return false;
    }

    public ko getAppIconBean() {
        return this.appIconBean;
    }

    public AppSize getAppSize() {
        return this.appSize;
    }

    @Override // com.chad.library.adapter.base.entity.node.BaseNode
    @Nullable
    public List<BaseNode> getChildNode() {
        ArrayList arrayList = new ArrayList();
        AppSize appSize = this.appSize;
        if (appSize != null) {
            arrayList.add(appSize);
        }
        return arrayList;
    }

    public long getLastUsedTime() {
        return this.mLastUsedTime;
    }

    public int getLaunchCount() {
        return this.launchCount;
    }

    public String getName() {
        return this.mName;
    }

    public String getPackageName() {
        return this.appIconBean.b();
    }

    public long getSize() {
        AppSize appSize = this.appSize;
        if (appSize != null) {
            return appSize.getAppSize() + this.appSize.getAppDataSize();
        }
        return 0L;
    }

    public boolean isCheck() {
        return this.isCheck;
    }

    public void setAppSize(AppSize appSize) {
        this.appSize = appSize;
    }

    public void setApplicationInfo(ApplicationInfo applicationInfo) {
        this.appIconBean.c(applicationInfo);
    }

    public void setCheck(boolean z) {
        this.isCheck = z;
    }

    public AppInfo setLastUsedTime(long j) {
        this.mLastUsedTime = j;
        return this;
    }

    public AppInfo setLaunchCount(int i) {
        this.launchCount = i;
        return this;
    }

    public AppInfo setName(String str) {
        this.mName = str;
        return this;
    }

    public AppInfo setPackageName(String str) {
        this.appIconBean.d(str);
        return this;
    }

    public AppInfo setSize(long j) {
        this.mSize = j;
        return this;
    }

    public String toString() {
        return "AppInfo{, mName='" + this.mName + "', mPackageName='" + this.appIconBean.b() + "', mSize=" + this.mSize + ", mInstallTime=" + this.mLastUsedTime + '}';
    }
}

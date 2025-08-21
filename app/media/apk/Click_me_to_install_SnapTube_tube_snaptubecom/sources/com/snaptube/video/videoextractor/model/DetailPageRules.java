package com.snaptube.video.videoextractor.model;

import java.io.Serializable;
import java.util.List;
/* loaded from: classes4.dex */
public class DetailPageRules implements Serializable {
    private static final long serialVersionUID = -6880903033737770101L;
    private SiteRules siteRules;
    private int version;

    /* loaded from: classes4.dex */
    public static class SiteRules implements Serializable {
        private static final long serialVersionUID = 3808111470817263587L;
        private String checkSum;
        private List<SiteSupportRules> siteList;

        public SiteRules() {
        }

        public boolean canEqual(Object obj) {
            return obj instanceof SiteRules;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SiteRules)) {
                return false;
            }
            SiteRules siteRules = (SiteRules) obj;
            if (!siteRules.canEqual(this)) {
                return false;
            }
            String checkSum = getCheckSum();
            String checkSum2 = siteRules.getCheckSum();
            if (checkSum != null ? !checkSum.equals(checkSum2) : checkSum2 != null) {
                return false;
            }
            List<SiteSupportRules> siteList = getSiteList();
            List<SiteSupportRules> siteList2 = siteRules.getSiteList();
            if (siteList != null ? siteList.equals(siteList2) : siteList2 == null) {
                return true;
            }
            return false;
        }

        public String getCheckSum() {
            return this.checkSum;
        }

        public List<SiteSupportRules> getSiteList() {
            return this.siteList;
        }

        public int hashCode() {
            int hashCode;
            String checkSum = getCheckSum();
            int i = 0;
            if (checkSum == null) {
                hashCode = 0;
            } else {
                hashCode = checkSum.hashCode();
            }
            List<SiteSupportRules> siteList = getSiteList();
            int i2 = (hashCode + 31) * 31;
            if (siteList != null) {
                i = siteList.hashCode();
            }
            return i2 + i;
        }

        public void setCheckSum(String str) {
            this.checkSum = str;
        }

        public void setSiteList(List<SiteSupportRules> list) {
            this.siteList = list;
        }

        public String toString() {
            return "DetailPageRules.SiteRules(checkSum=" + getCheckSum() + ", siteList=" + getSiteList() + ")";
        }

        public SiteRules(String str, List<SiteSupportRules> list) {
            this.checkSum = str;
            this.siteList = list;
        }
    }

    public DetailPageRules() {
    }

    public boolean canEqual(Object obj) {
        return obj instanceof DetailPageRules;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DetailPageRules)) {
            return false;
        }
        DetailPageRules detailPageRules = (DetailPageRules) obj;
        if (!detailPageRules.canEqual(this) || getVersion() != detailPageRules.getVersion()) {
            return false;
        }
        SiteRules siteRules = getSiteRules();
        SiteRules siteRules2 = detailPageRules.getSiteRules();
        if (siteRules != null ? siteRules.equals(siteRules2) : siteRules2 == null) {
            return true;
        }
        return false;
    }

    public SiteRules getSiteRules() {
        return this.siteRules;
    }

    public int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int hashCode;
        SiteRules siteRules = getSiteRules();
        int version = (getVersion() + 31) * 31;
        if (siteRules == null) {
            hashCode = 0;
        } else {
            hashCode = siteRules.hashCode();
        }
        return version + hashCode;
    }

    public void setSiteRules(SiteRules siteRules) {
        this.siteRules = siteRules;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public String toString() {
        return "DetailPageRules(version=" + getVersion() + ", siteRules=" + getSiteRules() + ")";
    }

    public DetailPageRules(int i, SiteRules siteRules) {
        this.version = i;
        this.siteRules = siteRules;
    }
}

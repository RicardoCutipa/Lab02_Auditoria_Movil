package com.snaptube.video.videoextractor.model;

import java.io.Serializable;
import java.util.List;
/* loaded from: classes4.dex */
public class SiteSupportRules implements Serializable {
    private static final long serialVersionUID = 2498959746735057187L;
    private String blackHostRegex;
    private String hostSuffix;
    private List<String> videoPagePatternList;

    public SiteSupportRules() {
    }

    public boolean canEqual(Object obj) {
        return obj instanceof SiteSupportRules;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SiteSupportRules)) {
            return false;
        }
        SiteSupportRules siteSupportRules = (SiteSupportRules) obj;
        if (!siteSupportRules.canEqual(this)) {
            return false;
        }
        String hostSuffix = getHostSuffix();
        String hostSuffix2 = siteSupportRules.getHostSuffix();
        if (hostSuffix != null ? !hostSuffix.equals(hostSuffix2) : hostSuffix2 != null) {
            return false;
        }
        List<String> videoPagePatternList = getVideoPagePatternList();
        List<String> videoPagePatternList2 = siteSupportRules.getVideoPagePatternList();
        if (videoPagePatternList != null ? !videoPagePatternList.equals(videoPagePatternList2) : videoPagePatternList2 != null) {
            return false;
        }
        String blackHostRegex = getBlackHostRegex();
        String blackHostRegex2 = siteSupportRules.getBlackHostRegex();
        if (blackHostRegex != null ? blackHostRegex.equals(blackHostRegex2) : blackHostRegex2 == null) {
            return true;
        }
        return false;
    }

    public String getBlackHostRegex() {
        return this.blackHostRegex;
    }

    public String getHostSuffix() {
        return this.hostSuffix;
    }

    public List<String> getVideoPagePatternList() {
        return this.videoPagePatternList;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String hostSuffix = getHostSuffix();
        int i = 0;
        if (hostSuffix == null) {
            hashCode = 0;
        } else {
            hashCode = hostSuffix.hashCode();
        }
        List<String> videoPagePatternList = getVideoPagePatternList();
        int i2 = (hashCode + 31) * 31;
        if (videoPagePatternList == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = videoPagePatternList.hashCode();
        }
        int i3 = i2 + hashCode2;
        String blackHostRegex = getBlackHostRegex();
        int i4 = i3 * 31;
        if (blackHostRegex != null) {
            i = blackHostRegex.hashCode();
        }
        return i4 + i;
    }

    public void setBlackHostRegex(String str) {
        this.blackHostRegex = str;
    }

    public void setHostSuffix(String str) {
        this.hostSuffix = str;
    }

    public void setVideoPagePatternList(List<String> list) {
        this.videoPagePatternList = list;
    }

    public String toString() {
        return "SiteSupportRules{hostSuffix='" + this.hostSuffix + "', videoPagePatternList=" + this.videoPagePatternList + '}';
    }

    public SiteSupportRules(String str, List<String> list, String str2) {
        this.hostSuffix = str;
        this.videoPagePatternList = list;
        this.blackHostRegex = str2;
    }
}

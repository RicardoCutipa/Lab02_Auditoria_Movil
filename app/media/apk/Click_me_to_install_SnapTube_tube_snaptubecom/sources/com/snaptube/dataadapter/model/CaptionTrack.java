package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public class CaptionTrack {
    private String baseUrl;
    private Boolean isTranslatable;
    private String languageCode;
    private String name;

    /* loaded from: classes3.dex */
    public static class CaptionTrackBuilder {
        private String baseUrl;
        private Boolean isTranslatable;
        private String languageCode;
        private String name;

        public CaptionTrackBuilder baseUrl(String str) {
            this.baseUrl = str;
            return this;
        }

        public CaptionTrack build() {
            return new CaptionTrack(this.baseUrl, this.languageCode, this.isTranslatable, this.name);
        }

        public CaptionTrackBuilder isTranslatable(Boolean bool) {
            this.isTranslatable = bool;
            return this;
        }

        public CaptionTrackBuilder languageCode(String str) {
            this.languageCode = str;
            return this;
        }

        public CaptionTrackBuilder name(String str) {
            this.name = str;
            return this;
        }

        public String toString() {
            String str = this.baseUrl;
            String str2 = this.languageCode;
            Boolean bool = this.isTranslatable;
            String str3 = this.name;
            return "CaptionTrack.CaptionTrackBuilder(baseUrl=" + str + ", languageCode=" + str2 + ", isTranslatable=" + bool + ", name=" + str3 + ")";
        }
    }

    public CaptionTrack(String str, String str2, Boolean bool, String str3) {
        this.baseUrl = str;
        this.languageCode = str2;
        this.isTranslatable = bool;
        this.name = str3;
    }

    public static CaptionTrackBuilder builder() {
        return new CaptionTrackBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof CaptionTrack;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CaptionTrack)) {
            return false;
        }
        CaptionTrack captionTrack = (CaptionTrack) obj;
        if (!captionTrack.canEqual(this)) {
            return false;
        }
        Boolean isTranslatable = getIsTranslatable();
        Boolean isTranslatable2 = captionTrack.getIsTranslatable();
        if (isTranslatable != null ? !isTranslatable.equals(isTranslatable2) : isTranslatable2 != null) {
            return false;
        }
        String baseUrl = getBaseUrl();
        String baseUrl2 = captionTrack.getBaseUrl();
        if (baseUrl != null ? !baseUrl.equals(baseUrl2) : baseUrl2 != null) {
            return false;
        }
        String languageCode = getLanguageCode();
        String languageCode2 = captionTrack.getLanguageCode();
        if (languageCode != null ? !languageCode.equals(languageCode2) : languageCode2 != null) {
            return false;
        }
        String name = getName();
        String name2 = captionTrack.getName();
        if (name != null ? name.equals(name2) : name2 == null) {
            return true;
        }
        return false;
    }

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public Boolean getIsTranslatable() {
        return this.isTranslatable;
    }

    public String getLanguageCode() {
        return this.languageCode;
    }

    public String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        Boolean isTranslatable = getIsTranslatable();
        int i = 43;
        if (isTranslatable == null) {
            hashCode = 43;
        } else {
            hashCode = isTranslatable.hashCode();
        }
        String baseUrl = getBaseUrl();
        int i2 = (hashCode + 59) * 59;
        if (baseUrl == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = baseUrl.hashCode();
        }
        int i3 = i2 + hashCode2;
        String languageCode = getLanguageCode();
        int i4 = i3 * 59;
        if (languageCode == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = languageCode.hashCode();
        }
        int i5 = i4 + hashCode3;
        String name = getName();
        int i6 = i5 * 59;
        if (name != null) {
            i = name.hashCode();
        }
        return i6 + i;
    }

    public void setBaseUrl(String str) {
        this.baseUrl = str;
    }

    public void setIsTranslatable(Boolean bool) {
        this.isTranslatable = bool;
    }

    public void setLanguageCode(String str) {
        this.languageCode = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        String baseUrl = getBaseUrl();
        String languageCode = getLanguageCode();
        Boolean isTranslatable = getIsTranslatable();
        String name = getName();
        return "CaptionTrack(baseUrl=" + baseUrl + ", languageCode=" + languageCode + ", isTranslatable=" + isTranslatable + ", name=" + name + ")";
    }
}

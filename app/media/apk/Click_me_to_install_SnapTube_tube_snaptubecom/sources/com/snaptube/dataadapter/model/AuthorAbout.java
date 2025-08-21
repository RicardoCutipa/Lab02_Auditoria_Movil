package com.snaptube.dataadapter.model;

import java.util.List;
/* loaded from: classes3.dex */
public class AuthorAbout {
    private String country;
    private String countryLabel;
    private String description;
    private String descriptionLabel;
    private String detailsLabel;
    private String joinedText;
    private List<NavigationEndpoint> primaryLinks;
    private String primaryLinksLabel;
    private String statsLabel;
    private String subscriberCountText;
    private String viewsText;

    /* loaded from: classes3.dex */
    public static class AuthorAboutBuilder {
        private String country;
        private String countryLabel;
        private String description;
        private String descriptionLabel;
        private String detailsLabel;
        private String joinedText;
        private List<NavigationEndpoint> primaryLinks;
        private String primaryLinksLabel;
        private String statsLabel;
        private String subscriberCountText;
        private String viewsText;

        public AuthorAbout build() {
            return new AuthorAbout(this.description, this.descriptionLabel, this.detailsLabel, this.country, this.countryLabel, this.statsLabel, this.viewsText, this.joinedText, this.subscriberCountText, this.primaryLinksLabel, this.primaryLinks);
        }

        public AuthorAboutBuilder country(String str) {
            this.country = str;
            return this;
        }

        public AuthorAboutBuilder countryLabel(String str) {
            this.countryLabel = str;
            return this;
        }

        public AuthorAboutBuilder description(String str) {
            this.description = str;
            return this;
        }

        public AuthorAboutBuilder descriptionLabel(String str) {
            this.descriptionLabel = str;
            return this;
        }

        public AuthorAboutBuilder detailsLabel(String str) {
            this.detailsLabel = str;
            return this;
        }

        public AuthorAboutBuilder joinedText(String str) {
            this.joinedText = str;
            return this;
        }

        public AuthorAboutBuilder primaryLinks(List<NavigationEndpoint> list) {
            this.primaryLinks = list;
            return this;
        }

        public AuthorAboutBuilder primaryLinksLabel(String str) {
            this.primaryLinksLabel = str;
            return this;
        }

        public AuthorAboutBuilder statsLabel(String str) {
            this.statsLabel = str;
            return this;
        }

        public AuthorAboutBuilder subscriberCountText(String str) {
            this.subscriberCountText = str;
            return this;
        }

        public String toString() {
            String str = this.description;
            String str2 = this.descriptionLabel;
            String str3 = this.detailsLabel;
            String str4 = this.country;
            String str5 = this.countryLabel;
            String str6 = this.statsLabel;
            String str7 = this.viewsText;
            String str8 = this.joinedText;
            String str9 = this.subscriberCountText;
            String str10 = this.primaryLinksLabel;
            List<NavigationEndpoint> list = this.primaryLinks;
            return "AuthorAbout.AuthorAboutBuilder(description=" + str + ", descriptionLabel=" + str2 + ", detailsLabel=" + str3 + ", country=" + str4 + ", countryLabel=" + str5 + ", statsLabel=" + str6 + ", viewsText=" + str7 + ", joinedText=" + str8 + ", subscriberCountText=" + str9 + ", primaryLinksLabel=" + str10 + ", primaryLinks=" + list + ")";
        }

        public AuthorAboutBuilder viewsText(String str) {
            this.viewsText = str;
            return this;
        }
    }

    public AuthorAbout(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List<NavigationEndpoint> list) {
        this.description = str;
        this.descriptionLabel = str2;
        this.detailsLabel = str3;
        this.country = str4;
        this.countryLabel = str5;
        this.statsLabel = str6;
        this.viewsText = str7;
        this.joinedText = str8;
        this.subscriberCountText = str9;
        this.primaryLinksLabel = str10;
        this.primaryLinks = list;
    }

    public static AuthorAboutBuilder builder() {
        return new AuthorAboutBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof AuthorAbout;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AuthorAbout)) {
            return false;
        }
        AuthorAbout authorAbout = (AuthorAbout) obj;
        if (!authorAbout.canEqual(this)) {
            return false;
        }
        String description = getDescription();
        String description2 = authorAbout.getDescription();
        if (description != null ? !description.equals(description2) : description2 != null) {
            return false;
        }
        String descriptionLabel = getDescriptionLabel();
        String descriptionLabel2 = authorAbout.getDescriptionLabel();
        if (descriptionLabel != null ? !descriptionLabel.equals(descriptionLabel2) : descriptionLabel2 != null) {
            return false;
        }
        String detailsLabel = getDetailsLabel();
        String detailsLabel2 = authorAbout.getDetailsLabel();
        if (detailsLabel != null ? !detailsLabel.equals(detailsLabel2) : detailsLabel2 != null) {
            return false;
        }
        String country = getCountry();
        String country2 = authorAbout.getCountry();
        if (country != null ? !country.equals(country2) : country2 != null) {
            return false;
        }
        String countryLabel = getCountryLabel();
        String countryLabel2 = authorAbout.getCountryLabel();
        if (countryLabel != null ? !countryLabel.equals(countryLabel2) : countryLabel2 != null) {
            return false;
        }
        String statsLabel = getStatsLabel();
        String statsLabel2 = authorAbout.getStatsLabel();
        if (statsLabel != null ? !statsLabel.equals(statsLabel2) : statsLabel2 != null) {
            return false;
        }
        String viewsText = getViewsText();
        String viewsText2 = authorAbout.getViewsText();
        if (viewsText != null ? !viewsText.equals(viewsText2) : viewsText2 != null) {
            return false;
        }
        String joinedText = getJoinedText();
        String joinedText2 = authorAbout.getJoinedText();
        if (joinedText != null ? !joinedText.equals(joinedText2) : joinedText2 != null) {
            return false;
        }
        String subscriberCountText = getSubscriberCountText();
        String subscriberCountText2 = authorAbout.getSubscriberCountText();
        if (subscriberCountText != null ? !subscriberCountText.equals(subscriberCountText2) : subscriberCountText2 != null) {
            return false;
        }
        String primaryLinksLabel = getPrimaryLinksLabel();
        String primaryLinksLabel2 = authorAbout.getPrimaryLinksLabel();
        if (primaryLinksLabel != null ? !primaryLinksLabel.equals(primaryLinksLabel2) : primaryLinksLabel2 != null) {
            return false;
        }
        List<NavigationEndpoint> primaryLinks = getPrimaryLinks();
        List<NavigationEndpoint> primaryLinks2 = authorAbout.getPrimaryLinks();
        if (primaryLinks != null ? primaryLinks.equals(primaryLinks2) : primaryLinks2 == null) {
            return true;
        }
        return false;
    }

    public String getCountry() {
        return this.country;
    }

    public String getCountryLabel() {
        return this.countryLabel;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDescriptionLabel() {
        return this.descriptionLabel;
    }

    public String getDetailsLabel() {
        return this.detailsLabel;
    }

    public String getJoinedText() {
        return this.joinedText;
    }

    public List<NavigationEndpoint> getPrimaryLinks() {
        return this.primaryLinks;
    }

    public String getPrimaryLinksLabel() {
        return this.primaryLinksLabel;
    }

    public String getStatsLabel() {
        return this.statsLabel;
    }

    public String getSubscriberCountText() {
        return this.subscriberCountText;
    }

    public String getViewsText() {
        return this.viewsText;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        String description = getDescription();
        int i = 43;
        if (description == null) {
            hashCode = 43;
        } else {
            hashCode = description.hashCode();
        }
        String descriptionLabel = getDescriptionLabel();
        int i2 = (hashCode + 59) * 59;
        if (descriptionLabel == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = descriptionLabel.hashCode();
        }
        int i3 = i2 + hashCode2;
        String detailsLabel = getDetailsLabel();
        int i4 = i3 * 59;
        if (detailsLabel == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = detailsLabel.hashCode();
        }
        int i5 = i4 + hashCode3;
        String country = getCountry();
        int i6 = i5 * 59;
        if (country == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = country.hashCode();
        }
        int i7 = i6 + hashCode4;
        String countryLabel = getCountryLabel();
        int i8 = i7 * 59;
        if (countryLabel == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = countryLabel.hashCode();
        }
        int i9 = i8 + hashCode5;
        String statsLabel = getStatsLabel();
        int i10 = i9 * 59;
        if (statsLabel == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = statsLabel.hashCode();
        }
        int i11 = i10 + hashCode6;
        String viewsText = getViewsText();
        int i12 = i11 * 59;
        if (viewsText == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = viewsText.hashCode();
        }
        int i13 = i12 + hashCode7;
        String joinedText = getJoinedText();
        int i14 = i13 * 59;
        if (joinedText == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = joinedText.hashCode();
        }
        int i15 = i14 + hashCode8;
        String subscriberCountText = getSubscriberCountText();
        int i16 = i15 * 59;
        if (subscriberCountText == null) {
            hashCode9 = 43;
        } else {
            hashCode9 = subscriberCountText.hashCode();
        }
        int i17 = i16 + hashCode9;
        String primaryLinksLabel = getPrimaryLinksLabel();
        int i18 = i17 * 59;
        if (primaryLinksLabel == null) {
            hashCode10 = 43;
        } else {
            hashCode10 = primaryLinksLabel.hashCode();
        }
        int i19 = i18 + hashCode10;
        List<NavigationEndpoint> primaryLinks = getPrimaryLinks();
        int i20 = i19 * 59;
        if (primaryLinks != null) {
            i = primaryLinks.hashCode();
        }
        return i20 + i;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public void setCountryLabel(String str) {
        this.countryLabel = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDescriptionLabel(String str) {
        this.descriptionLabel = str;
    }

    public void setDetailsLabel(String str) {
        this.detailsLabel = str;
    }

    public void setJoinedText(String str) {
        this.joinedText = str;
    }

    public void setPrimaryLinks(List<NavigationEndpoint> list) {
        this.primaryLinks = list;
    }

    public void setPrimaryLinksLabel(String str) {
        this.primaryLinksLabel = str;
    }

    public void setStatsLabel(String str) {
        this.statsLabel = str;
    }

    public void setSubscriberCountText(String str) {
        this.subscriberCountText = str;
    }

    public void setViewsText(String str) {
        this.viewsText = str;
    }

    public String toString() {
        String description = getDescription();
        String descriptionLabel = getDescriptionLabel();
        String detailsLabel = getDetailsLabel();
        String country = getCountry();
        String countryLabel = getCountryLabel();
        String statsLabel = getStatsLabel();
        String viewsText = getViewsText();
        String joinedText = getJoinedText();
        String subscriberCountText = getSubscriberCountText();
        String primaryLinksLabel = getPrimaryLinksLabel();
        List<NavigationEndpoint> primaryLinks = getPrimaryLinks();
        return "AuthorAbout(description=" + description + ", descriptionLabel=" + descriptionLabel + ", detailsLabel=" + detailsLabel + ", country=" + country + ", countryLabel=" + countryLabel + ", statsLabel=" + statsLabel + ", viewsText=" + viewsText + ", joinedText=" + joinedText + ", subscriberCountText=" + subscriberCountText + ", primaryLinksLabel=" + primaryLinksLabel + ", primaryLinks=" + primaryLinks + ")";
    }
}

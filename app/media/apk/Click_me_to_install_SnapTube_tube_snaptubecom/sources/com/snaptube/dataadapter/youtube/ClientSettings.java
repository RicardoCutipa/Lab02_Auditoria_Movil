package com.snaptube.dataadapter.youtube;

import lombok.NonNull;
import o.di6;
/* loaded from: classes3.dex */
public final class ClientSettings {
    private final String clientName;
    @NonNull
    private final String clientVersion;
    private final String csn;
    private final String gl;
    private final String hl;
    private final String identityToken;
    private final String innerTubeContextHl;
    private final String innertubeApiKey;
    private final String pageCl;
    private final String pageLabel;
    private final String requestDomain;
    private final String requestLanguage;
    private final Type type;
    private final String variantsChecksum;
    private final String visitorData;
    private final String xsrfToken;

    /* loaded from: classes3.dex */
    public static class ClientSettingsBuilder {
        private String clientName;
        private String clientVersion;
        private String csn;
        private String gl;
        private String hl;
        private String identityToken;
        private String innerTubeContextHl;
        private String innertubeApiKey;
        private String pageCl;
        private String pageLabel;
        private String requestDomain;
        private String requestLanguage;
        private Type type;
        private String variantsChecksum;
        private String visitorData;
        private String xsrfToken;

        public ClientSettings build() {
            return new ClientSettings(this.type, this.clientName, this.clientVersion, this.identityToken, this.pageCl, this.pageLabel, this.variantsChecksum, this.xsrfToken, this.csn, this.requestLanguage, this.innerTubeContextHl, this.requestDomain, this.innertubeApiKey, this.visitorData, this.gl, this.hl);
        }

        public ClientSettingsBuilder clientName(String str) {
            this.clientName = str;
            return this;
        }

        public ClientSettingsBuilder clientVersion(@NonNull String str) {
            if (str != null) {
                this.clientVersion = str;
                return this;
            }
            throw new NullPointerException("clientVersion is marked non-null but is null");
        }

        public ClientSettingsBuilder csn(String str) {
            this.csn = str;
            return this;
        }

        public ClientSettingsBuilder gl(String str) {
            this.gl = str;
            return this;
        }

        public ClientSettingsBuilder hl(String str) {
            this.hl = str;
            return this;
        }

        public ClientSettingsBuilder identityToken(String str) {
            this.identityToken = str;
            return this;
        }

        public ClientSettingsBuilder innerTubeContextHl(String str) {
            this.innerTubeContextHl = str;
            return this;
        }

        public ClientSettingsBuilder innertubeApiKey(String str) {
            this.innertubeApiKey = str;
            return this;
        }

        public ClientSettingsBuilder pageCl(String str) {
            this.pageCl = str;
            return this;
        }

        public ClientSettingsBuilder pageLabel(String str) {
            this.pageLabel = str;
            return this;
        }

        public ClientSettingsBuilder requestDomain(String str) {
            this.requestDomain = str;
            return this;
        }

        public ClientSettingsBuilder requestLanguage(String str) {
            this.requestLanguage = str;
            return this;
        }

        public String toString() {
            Type type = this.type;
            String str = this.clientName;
            String str2 = this.clientVersion;
            String str3 = this.identityToken;
            String str4 = this.pageCl;
            String str5 = this.pageLabel;
            String str6 = this.variantsChecksum;
            String str7 = this.xsrfToken;
            String str8 = this.csn;
            String str9 = this.requestLanguage;
            String str10 = this.innerTubeContextHl;
            String str11 = this.requestDomain;
            String str12 = this.innertubeApiKey;
            String str13 = this.visitorData;
            String str14 = this.gl;
            String str15 = this.hl;
            return "ClientSettings.ClientSettingsBuilder(type=" + type + ", clientName=" + str + ", clientVersion=" + str2 + ", identityToken=" + str3 + ", pageCl=" + str4 + ", pageLabel=" + str5 + ", variantsChecksum=" + str6 + ", xsrfToken=" + str7 + ", csn=" + str8 + ", requestLanguage=" + str9 + ", innerTubeContextHl=" + str10 + ", requestDomain=" + str11 + ", innertubeApiKey=" + str12 + ", visitorData=" + str13 + ", gl=" + str14 + ", hl=" + str15 + ")";
        }

        public ClientSettingsBuilder type(Type type) {
            this.type = type;
            return this;
        }

        public ClientSettingsBuilder variantsChecksum(String str) {
            this.variantsChecksum = str;
            return this;
        }

        public ClientSettingsBuilder visitorData(String str) {
            this.visitorData = str;
            return this;
        }

        public ClientSettingsBuilder xsrfToken(String str) {
            this.xsrfToken = str;
            return this;
        }
    }

    /* loaded from: classes3.dex */
    public enum Type {
        MOBILE,
        DESKTOP,
        MOBILE_NULL,
        DESKTOP_NULL,
        DESKTOP_MUSIC
    }

    public ClientSettings(Type type, String str, @NonNull String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        if (str2 == null) {
            throw new NullPointerException("clientVersion is marked non-null but is null");
        }
        this.type = type;
        this.clientName = str;
        this.clientVersion = str2;
        this.identityToken = str3;
        this.pageCl = str4;
        this.pageLabel = str5;
        this.variantsChecksum = str6;
        this.xsrfToken = str7;
        this.csn = str8;
        this.requestLanguage = str9;
        this.innerTubeContextHl = str10;
        this.requestDomain = str11;
        this.innertubeApiKey = str12;
        this.visitorData = str13;
        this.gl = str14;
        this.hl = str15;
    }

    public static ClientSettingsBuilder builder() {
        return new ClientSettingsBuilder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientSettings)) {
            return false;
        }
        ClientSettings clientSettings = (ClientSettings) obj;
        Type type = getType();
        Type type2 = clientSettings.getType();
        if (type != null ? !type.equals(type2) : type2 != null) {
            return false;
        }
        String clientName = getClientName();
        String clientName2 = clientSettings.getClientName();
        if (clientName != null ? !clientName.equals(clientName2) : clientName2 != null) {
            return false;
        }
        String clientVersion = getClientVersion();
        String clientVersion2 = clientSettings.getClientVersion();
        if (clientVersion != null ? !clientVersion.equals(clientVersion2) : clientVersion2 != null) {
            return false;
        }
        String identityToken = getIdentityToken();
        String identityToken2 = clientSettings.getIdentityToken();
        if (identityToken != null ? !identityToken.equals(identityToken2) : identityToken2 != null) {
            return false;
        }
        String pageCl = getPageCl();
        String pageCl2 = clientSettings.getPageCl();
        if (pageCl != null ? !pageCl.equals(pageCl2) : pageCl2 != null) {
            return false;
        }
        String pageLabel = getPageLabel();
        String pageLabel2 = clientSettings.getPageLabel();
        if (pageLabel != null ? !pageLabel.equals(pageLabel2) : pageLabel2 != null) {
            return false;
        }
        String variantsChecksum = getVariantsChecksum();
        String variantsChecksum2 = clientSettings.getVariantsChecksum();
        if (variantsChecksum != null ? !variantsChecksum.equals(variantsChecksum2) : variantsChecksum2 != null) {
            return false;
        }
        String xsrfToken = getXsrfToken();
        String xsrfToken2 = clientSettings.getXsrfToken();
        if (xsrfToken != null ? !xsrfToken.equals(xsrfToken2) : xsrfToken2 != null) {
            return false;
        }
        String csn = getCsn();
        String csn2 = clientSettings.getCsn();
        if (csn != null ? !csn.equals(csn2) : csn2 != null) {
            return false;
        }
        String requestLanguage = getRequestLanguage();
        String requestLanguage2 = clientSettings.getRequestLanguage();
        if (requestLanguage != null ? !requestLanguage.equals(requestLanguage2) : requestLanguage2 != null) {
            return false;
        }
        String innerTubeContextHl = getInnerTubeContextHl();
        String innerTubeContextHl2 = clientSettings.getInnerTubeContextHl();
        if (innerTubeContextHl != null ? !innerTubeContextHl.equals(innerTubeContextHl2) : innerTubeContextHl2 != null) {
            return false;
        }
        String requestDomain = getRequestDomain();
        String requestDomain2 = clientSettings.getRequestDomain();
        if (requestDomain != null ? !requestDomain.equals(requestDomain2) : requestDomain2 != null) {
            return false;
        }
        String innertubeApiKey = getInnertubeApiKey();
        String innertubeApiKey2 = clientSettings.getInnertubeApiKey();
        if (innertubeApiKey != null ? !innertubeApiKey.equals(innertubeApiKey2) : innertubeApiKey2 != null) {
            return false;
        }
        String visitorData = getVisitorData();
        String visitorData2 = clientSettings.getVisitorData();
        if (visitorData != null ? !visitorData.equals(visitorData2) : visitorData2 != null) {
            return false;
        }
        String gl = getGl();
        String gl2 = clientSettings.getGl();
        if (gl != null ? !gl.equals(gl2) : gl2 != null) {
            return false;
        }
        String hl = getHl();
        String hl2 = clientSettings.getHl();
        if (hl != null ? hl.equals(hl2) : hl2 == null) {
            return true;
        }
        return false;
    }

    public String getClientName() {
        return this.clientName;
    }

    @NonNull
    public String getClientVersion() {
        return this.clientVersion;
    }

    public String getCsn() {
        return this.csn;
    }

    public String getGl() {
        return this.gl;
    }

    public String getHl() {
        return this.hl;
    }

    public String getIdentityToken() {
        return this.identityToken;
    }

    public String getInnerTubeContextHl() {
        return this.innerTubeContextHl;
    }

    public String getInnertubeApiKey() {
        return this.innertubeApiKey;
    }

    public String getPageCl() {
        return this.pageCl;
    }

    public String getPageLabel() {
        return this.pageLabel;
    }

    public String getRequestDomain() {
        return this.requestDomain;
    }

    public String getRequestLanguage() {
        return this.requestLanguage;
    }

    public Type getType() {
        return this.type;
    }

    public String getVariantsChecksum() {
        return this.variantsChecksum;
    }

    public String getVisitorData() {
        return this.visitorData;
    }

    public String getXsrfToken() {
        return this.xsrfToken;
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
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        Type type = getType();
        int i = 43;
        if (type == null) {
            hashCode = 43;
        } else {
            hashCode = type.hashCode();
        }
        String clientName = getClientName();
        int i2 = (hashCode + 59) * 59;
        if (clientName == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = clientName.hashCode();
        }
        int i3 = i2 + hashCode2;
        String clientVersion = getClientVersion();
        int i4 = i3 * 59;
        if (clientVersion == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = clientVersion.hashCode();
        }
        int i5 = i4 + hashCode3;
        String identityToken = getIdentityToken();
        int i6 = i5 * 59;
        if (identityToken == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = identityToken.hashCode();
        }
        int i7 = i6 + hashCode4;
        String pageCl = getPageCl();
        int i8 = i7 * 59;
        if (pageCl == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = pageCl.hashCode();
        }
        int i9 = i8 + hashCode5;
        String pageLabel = getPageLabel();
        int i10 = i9 * 59;
        if (pageLabel == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = pageLabel.hashCode();
        }
        int i11 = i10 + hashCode6;
        String variantsChecksum = getVariantsChecksum();
        int i12 = i11 * 59;
        if (variantsChecksum == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = variantsChecksum.hashCode();
        }
        int i13 = i12 + hashCode7;
        String xsrfToken = getXsrfToken();
        int i14 = i13 * 59;
        if (xsrfToken == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = xsrfToken.hashCode();
        }
        int i15 = i14 + hashCode8;
        String csn = getCsn();
        int i16 = i15 * 59;
        if (csn == null) {
            hashCode9 = 43;
        } else {
            hashCode9 = csn.hashCode();
        }
        int i17 = i16 + hashCode9;
        String requestLanguage = getRequestLanguage();
        int i18 = i17 * 59;
        if (requestLanguage == null) {
            hashCode10 = 43;
        } else {
            hashCode10 = requestLanguage.hashCode();
        }
        int i19 = i18 + hashCode10;
        String innerTubeContextHl = getInnerTubeContextHl();
        int i20 = i19 * 59;
        if (innerTubeContextHl == null) {
            hashCode11 = 43;
        } else {
            hashCode11 = innerTubeContextHl.hashCode();
        }
        int i21 = i20 + hashCode11;
        String requestDomain = getRequestDomain();
        int i22 = i21 * 59;
        if (requestDomain == null) {
            hashCode12 = 43;
        } else {
            hashCode12 = requestDomain.hashCode();
        }
        int i23 = i22 + hashCode12;
        String innertubeApiKey = getInnertubeApiKey();
        int i24 = i23 * 59;
        if (innertubeApiKey == null) {
            hashCode13 = 43;
        } else {
            hashCode13 = innertubeApiKey.hashCode();
        }
        int i25 = i24 + hashCode13;
        String visitorData = getVisitorData();
        int i26 = i25 * 59;
        if (visitorData == null) {
            hashCode14 = 43;
        } else {
            hashCode14 = visitorData.hashCode();
        }
        int i27 = i26 + hashCode14;
        String gl = getGl();
        int i28 = i27 * 59;
        if (gl == null) {
            hashCode15 = 43;
        } else {
            hashCode15 = gl.hashCode();
        }
        int i29 = i28 + hashCode15;
        String hl = getHl();
        int i30 = i29 * 59;
        if (hl != null) {
            i = hl.hashCode();
        }
        return i30 + i;
    }

    public void inject(di6.a aVar) {
        Headers.addIfNonNull(aVar, Headers.YOUTUBE_CLIENT_NAME, this.clientName);
        Headers.addIfNonNull(aVar, Headers.YOUTUBE_CLIENT_VERSION, this.clientVersion);
        Headers.addIfNonNull(aVar, Headers.YOUTUBE_ID_TOKEN, this.identityToken);
        Headers.addIfNonNull(aVar, Headers.YOUTUBE_PAGE_CL, this.pageCl);
        Headers.addIfNonNull(aVar, Headers.YOUTUBE_PAGE_LABEL, this.pageLabel);
        Headers.addIfNonNull(aVar, Headers.YOUTUBE_VARIANTS_CHECKSUM, this.variantsChecksum);
        Headers.addIfNonNull(aVar, Headers.ACCEPT_LANGUAGE, this.innerTubeContextHl);
        Headers.addIfNonNull(aVar, Headers.YOUTUBE_VISITOR_ID, this.visitorData);
    }

    public String toString() {
        Type type = getType();
        String clientName = getClientName();
        String clientVersion = getClientVersion();
        String identityToken = getIdentityToken();
        String pageCl = getPageCl();
        String pageLabel = getPageLabel();
        String variantsChecksum = getVariantsChecksum();
        String xsrfToken = getXsrfToken();
        String csn = getCsn();
        String requestLanguage = getRequestLanguage();
        String innerTubeContextHl = getInnerTubeContextHl();
        String requestDomain = getRequestDomain();
        String innertubeApiKey = getInnertubeApiKey();
        String visitorData = getVisitorData();
        String gl = getGl();
        String hl = getHl();
        return "ClientSettings(type=" + type + ", clientName=" + clientName + ", clientVersion=" + clientVersion + ", identityToken=" + identityToken + ", pageCl=" + pageCl + ", pageLabel=" + pageLabel + ", variantsChecksum=" + variantsChecksum + ", xsrfToken=" + xsrfToken + ", csn=" + csn + ", requestLanguage=" + requestLanguage + ", innerTubeContextHl=" + innerTubeContextHl + ", requestDomain=" + requestDomain + ", innertubeApiKey=" + innertubeApiKey + ", visitorData=" + visitorData + ", gl=" + gl + ", hl=" + hl + ")";
    }
}

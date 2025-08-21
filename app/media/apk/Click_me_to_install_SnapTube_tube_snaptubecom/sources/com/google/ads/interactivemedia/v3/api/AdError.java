package com.google.ads.interactivemedia.v3.api;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.vungle.ads.internal.protos.Sdk;
/* loaded from: classes2.dex */
public final class AdError extends Exception {
    private final AdErrorCode a;
    private final AdErrorType b;

    /* loaded from: classes2.dex */
    public enum AdErrorCode {
        INTERNAL_ERROR(-1),
        VAST_MALFORMED_RESPONSE(100),
        UNKNOWN_AD_RESPONSE(TTAdConstant.IMAGE_MODE_1010),
        VAST_LOAD_TIMEOUT(Sdk.SDKError.Reason.MRAID_ERROR_VALUE),
        VAST_TOO_MANY_REDIRECTS(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE),
        VIDEO_PLAY_ERROR(400),
        VAST_MEDIA_LOAD_TIMEOUT(402),
        VAST_LINEAR_ASSET_MISMATCH(403),
        OVERLAY_AD_PLAYING_FAILED(500),
        OVERLAY_AD_LOADING_FAILED(PglCryptUtils.INPUT_INVALID),
        VAST_NONLINEAR_ASSET_MISMATCH(PglCryptUtils.COMPRESS_FAILED),
        COMPANION_AD_LOADING_FAILED(603),
        UNKNOWN_ERROR(900),
        VAST_EMPTY_RESPONSE(1009),
        FAILED_TO_REQUEST_ADS(1005),
        VAST_ASSET_NOT_FOUND(1007),
        ADS_REQUEST_NETWORK_ERROR(TTAdConstant.IMAGE_MODE_1012),
        INVALID_ARGUMENTS(1101),
        PLAYLIST_NO_CONTENT_TRACKING(1205);
        
        private final int a;

        AdErrorCode(int i) {
            this.a = i;
        }

        public final boolean equals(int i) {
            if (this.a == i) {
                return true;
            }
            return false;
        }

        public final int getErrorNumber() {
            return this.a;
        }

        @Override // java.lang.Enum
        public final String toString() {
            String name = name();
            int i = this.a;
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 41);
            sb.append("AdErrorCode [name: ");
            sb.append(name);
            sb.append(", number: ");
            sb.append(i);
            sb.append("]");
            return sb.toString();
        }
    }

    /* loaded from: classes2.dex */
    public enum AdErrorType {
        LOAD,
        PLAY
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AdError(com.google.ads.interactivemedia.v3.api.AdError.AdErrorType r6, int r7, java.lang.String r8) {
        /*
            r5 = this;
            com.google.ads.interactivemedia.v3.api.AdError$AdErrorCode[] r0 = com.google.ads.interactivemedia.v3.api.AdError.AdErrorCode.values()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L14
            r3 = r0[r2]
            int r4 = r3.getErrorNumber()
            if (r4 != r7) goto L11
            goto L1d
        L11:
            int r2 = r2 + 1
            goto L6
        L14:
            r0 = 1204(0x4b4, float:1.687E-42)
            if (r0 != r7) goto L1b
            com.google.ads.interactivemedia.v3.api.AdError$AdErrorCode r3 = com.google.ads.interactivemedia.v3.api.AdError.AdErrorCode.INTERNAL_ERROR
            goto L1d
        L1b:
            com.google.ads.interactivemedia.v3.api.AdError$AdErrorCode r3 = com.google.ads.interactivemedia.v3.api.AdError.AdErrorCode.UNKNOWN_ERROR
        L1d:
            r5.<init>(r6, r3, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.api.AdError.<init>(com.google.ads.interactivemedia.v3.api.AdError$AdErrorType, int, java.lang.String):void");
    }

    public final AdErrorCode getErrorCode() {
        return this.a;
    }

    public final int getErrorCodeNumber() {
        return this.a.getErrorNumber();
    }

    public final AdErrorType getErrorType() {
        return this.b;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return super.getMessage();
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(this.a);
        String message = getMessage();
        StringBuilder sb = new StringBuilder(valueOf.length() + 45 + valueOf2.length() + String.valueOf(message).length());
        sb.append("AdError [errorType: ");
        sb.append(valueOf);
        sb.append(", errorCode: ");
        sb.append(valueOf2);
        sb.append(", message: ");
        sb.append(message);
        sb.append("]");
        return sb.toString();
    }

    public AdError(AdErrorType adErrorType, AdErrorCode adErrorCode, String str) {
        super(str);
        this.b = adErrorType;
        this.a = adErrorCode;
    }
}

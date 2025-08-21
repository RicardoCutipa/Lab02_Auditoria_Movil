package com.mopub.mraid;

import androidx.annotation.NonNull;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
/* loaded from: classes3.dex */
public enum MraidJavascriptCommand {
    CLOSE("close"),
    EXPAND("expand") { // from class: com.mopub.mraid.MraidJavascriptCommand.1
        @Override // com.mopub.mraid.MraidJavascriptCommand
        public boolean requiresClick(@NonNull PlacementType placementType) {
            if (placementType == PlacementType.INLINE) {
                return true;
            }
            return false;
        }
    },
    USE_CUSTOM_CLOSE("usecustomclose"),
    OPEN(MRAIDPresenter.OPEN) { // from class: com.mopub.mraid.MraidJavascriptCommand.2
        @Override // com.mopub.mraid.MraidJavascriptCommand
        public boolean requiresClick(@NonNull PlacementType placementType) {
            return true;
        }
    },
    RESIZE("resize") { // from class: com.mopub.mraid.MraidJavascriptCommand.3
        @Override // com.mopub.mraid.MraidJavascriptCommand
        public boolean requiresClick(@NonNull PlacementType placementType) {
            return true;
        }
    },
    SET_ORIENTATION_PROPERTIES(MRAIDPresenter.SET_ORIENTATION_PROPERTIES),
    PLAY_VIDEO("playVideo") { // from class: com.mopub.mraid.MraidJavascriptCommand.4
        @Override // com.mopub.mraid.MraidJavascriptCommand
        public boolean requiresClick(@NonNull PlacementType placementType) {
            if (placementType == PlacementType.INLINE) {
                return true;
            }
            return false;
        }
    },
    STORE_PICTURE(SnapAdConstants.VALUE_FEATURE_STORE_PICTURE) { // from class: com.mopub.mraid.MraidJavascriptCommand.5
        @Override // com.mopub.mraid.MraidJavascriptCommand
        public boolean requiresClick(@NonNull PlacementType placementType) {
            return true;
        }
    },
    CREATE_CALENDAR_EVENT("createCalendarEvent") { // from class: com.mopub.mraid.MraidJavascriptCommand.6
        @Override // com.mopub.mraid.MraidJavascriptCommand
        public boolean requiresClick(@NonNull PlacementType placementType) {
            return true;
        }
    },
    UNSPECIFIED("");
    
    @NonNull
    private final String mJavascriptString;

    public static MraidJavascriptCommand fromJavascriptString(@NonNull String str) {
        MraidJavascriptCommand[] values;
        for (MraidJavascriptCommand mraidJavascriptCommand : values()) {
            if (mraidJavascriptCommand.mJavascriptString.equals(str)) {
                return mraidJavascriptCommand;
            }
        }
        return UNSPECIFIED;
    }

    public boolean requiresClick(@NonNull PlacementType placementType) {
        return false;
    }

    public String toJavascriptString() {
        return this.mJavascriptString;
    }

    MraidJavascriptCommand(String str) {
        this.mJavascriptString = str;
    }
}

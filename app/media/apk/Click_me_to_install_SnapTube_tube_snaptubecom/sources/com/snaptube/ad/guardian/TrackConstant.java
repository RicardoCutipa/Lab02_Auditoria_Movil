package com.snaptube.ad.guardian;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/snaptube/ad/guardian/TrackConstant;", "", "()V", "CONFIG_INSTALL_API_PATH", "", "SCAN_INTERVAL", "", "SCAN_MAX_COUNT", "", "ad_guardian_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TrackConstant {
    @NotNull
    public static final String CONFIG_INSTALL_API_PATH = "/v1/c2s/listen";
    @NotNull
    public static final TrackConstant INSTANCE = new TrackConstant();
    public static final long SCAN_INTERVAL = 1000;
    public static final int SCAN_MAX_COUNT = 300;
}

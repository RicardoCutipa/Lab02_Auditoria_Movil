package com.snaptube.premium.preview.audio.viewmodel;

import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.localplay.background.DynamicBackgroundManager;
import kotlin.coroutines.Continuation;
import o.az3;
import o.cr3;
import o.gt8;
import o.io2;
import o.m03;
import o.mo2;
import o.nn1;
import o.xd0;
/* loaded from: classes4.dex */
public final class AudioPreviewViewModel extends gt8 {
    public AudioPreviewViewModel() {
        DynamicBackgroundManager.a.g();
    }

    private final boolean t(PlayerGuideAdPos playerGuideAdPos) {
        return m03.b0().b(playerGuideAdPos);
    }

    public final boolean C(PlayerGuideAdPos playerGuideAdPos, String str, Long l) {
        cr3.f(playerGuideAdPos, "playerGuideAdPos");
        if (str == null || str.length() == 0 || !t(playerGuideAdPos)) {
            return false;
        }
        m03.b0().w(playerGuideAdPos, az3.a.k(playerGuideAdPos, str, l));
        return true;
    }

    @Override // o.gt8
    public void onCleared() {
        DynamicBackgroundManager.a.h();
        super.onCleared();
    }

    public final Object s(String str, Continuation continuation) {
        return xd0.g(nn1.b(), new AudioPreviewViewModel$getMetaFromPlayId$2(str, null), continuation);
    }

    public final io2 y(String str) {
        cr3.f(str, "fileName");
        return mo2.E(new AudioPreviewViewModel$loadLyrics$1(str, null));
    }
}

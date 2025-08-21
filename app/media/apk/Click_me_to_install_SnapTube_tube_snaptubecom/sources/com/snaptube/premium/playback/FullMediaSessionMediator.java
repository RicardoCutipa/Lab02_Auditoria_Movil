package com.snaptube.premium.playback;

import android.content.Intent;
import kotlin.Metadata;
import o.cr3;
import o.ho4;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/snaptube/premium/playback/FullMediaSessionMediator;", "Lo/ho4;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Lo/dd8;", "K", "(Landroid/content/Intent;)V", "onPlay", "onPause", "onSkipToNext", "onSkipToPrevious", "onStop", "U", "O", "", "Q", "()Z", "A", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public abstract class FullMediaSessionMediator implements ho4 {
    @Override // o.ho4
    public boolean A() {
        return true;
    }

    @Override // o.pc3
    public void K(Intent intent) {
        cr3.f(intent, "intent");
    }

    @Override // o.pc3
    public void O() {
    }

    @Override // o.ho4
    public boolean Q() {
        return true;
    }

    @Override // o.pc3
    public void U() {
    }

    @Override // o.pc3
    public void onPause() {
    }

    @Override // o.pc3
    public void onPlay() {
    }

    @Override // o.pc3
    public void onSkipToNext() {
    }

    @Override // o.pc3
    public void onSkipToPrevious() {
    }

    @Override // o.pc3
    public void onStop() {
    }
}

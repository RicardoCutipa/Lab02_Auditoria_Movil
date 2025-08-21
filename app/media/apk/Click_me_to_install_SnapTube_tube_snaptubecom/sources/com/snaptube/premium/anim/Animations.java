package com.snaptube.premium.anim;

import o.e67;
import o.fa6;
import o.t70;
/* loaded from: classes3.dex */
public enum Animations {
    SHAKE(e67.class),
    PULSE(fa6.class);
    
    private Class animatorClazz;

    Animations(Class cls) {
        this.animatorClazz = cls;
    }

    public t70 getAnimator() {
        try {
            return (t70) this.animatorClazz.newInstance();
        } catch (Exception unused) {
            throw new Error("Can not init animatorClazz instance");
        }
    }
}

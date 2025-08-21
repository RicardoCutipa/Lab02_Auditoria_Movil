package com.snaptube.premium.activity;

import com.snaptube.player_guide.IPlayerGuide;
import dagger.internal.InjectedFieldSignature;
import o.lc3;
import o.o7;
import o.tb;
import o.yp4;
/* loaded from: classes3.dex */
public abstract class d implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.activity.CleanActivity.adCache")
    public static void a(CleanActivity cleanActivity, o7 o7Var) {
        cleanActivity.q = o7Var;
    }

    @InjectedFieldSignature("com.snaptube.premium.activity.CleanActivity.adRepositoryService")
    public static void b(CleanActivity cleanActivity, tb tbVar) {
        cleanActivity.p = tbVar;
    }

    @InjectedFieldSignature("com.snaptube.premium.activity.CleanActivity.mediaDB")
    public static void c(CleanActivity cleanActivity, lc3 lc3Var) {
        cleanActivity.n = lc3Var;
    }

    @InjectedFieldSignature("com.snaptube.premium.activity.CleanActivity.playerGuide")
    public static void d(CleanActivity cleanActivity, IPlayerGuide iPlayerGuide) {
        cleanActivity.f411o = iPlayerGuide;
    }
}

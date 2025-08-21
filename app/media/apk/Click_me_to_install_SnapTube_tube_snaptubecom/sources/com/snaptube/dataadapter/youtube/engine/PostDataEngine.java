package com.snaptube.dataadapter.youtube.engine;

import com.google.firebase.perf.FirebasePerformance;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.youtube.SessionStore;
import java.io.IOException;
import javax.annotation.Nullable;
import o.di6;
import o.ee5;
import o.qp2;
/* loaded from: classes3.dex */
public class PostDataEngine extends CommonDataEngine {
    public PostDataEngine(ee5 ee5Var, SessionStore sessionStore) {
        super(ee5Var, sessionStore);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.CommonDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public String getEngineName() {
        String engineName = super.getEngineName();
        return engineName + "_post";
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataAdapter
    public di6 onBuildRequest(String str, @Nullable Continuation continuation, @Nullable qp2 qp2Var) throws IOException {
        di6 onBuildRequest = super.onBuildRequest(str, continuation, qp2Var);
        if (onBuildRequest.h().equals(FirebasePerformance.HttpMethod.GET)) {
            return onBuildRequest.i().k(new qp2.a().c()).b();
        }
        return onBuildRequest;
    }
}

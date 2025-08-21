package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import java.util.List;
/* loaded from: classes2.dex */
public final class adm extends ImageView implements View.OnClickListener {
    private final CompanionData a;
    private final aeb b;
    private final String c;
    private final List<CompanionAdSlot.ClickListener> d;

    public adm(Context context, aeb aebVar, CompanionData companionData, String str, List<CompanionAdSlot.ClickListener> list) {
        super(context);
        this.b = aebVar;
        this.a = companionData;
        this.c = str;
        this.d = list;
        setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        this.b.a(this.a.companionId(), this.c);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        for (CompanionAdSlot.ClickListener clickListener : this.d) {
            clickListener.onCompanionAdClick();
        }
        this.b.c(this.a.clickThroughUrl());
    }
}

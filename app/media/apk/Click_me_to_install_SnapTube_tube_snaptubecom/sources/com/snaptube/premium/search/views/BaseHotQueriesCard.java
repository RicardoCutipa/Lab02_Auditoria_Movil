package com.snaptube.premium.search.views;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.snaptube.premium.search.model.BaseHotQueries;
/* loaded from: classes4.dex */
public abstract class BaseHotQueriesCard extends LinearLayout {

    /* loaded from: classes4.dex */
    public interface a {
    }

    public BaseHotQueriesCard(Context context) {
        super(context);
    }

    public abstract void setHotQueries(BaseHotQueries baseHotQueries);

    public void setOnHotQueryClickListener(a aVar) {
    }

    public BaseHotQueriesCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @TargetApi(11)
    public BaseHotQueriesCard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

package com.snaptube.premium.notification.notifycard.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.snaptube.premium.notification.notifycard.generator.INotifyCardGenerator$EntryType;
/* loaded from: classes4.dex */
public abstract class NotifyCardView extends RelativeLayout {
    public INotifyCardGenerator$EntryType a;

    /* loaded from: classes4.dex */
    public interface a {
    }

    public NotifyCardView(Context context) {
        super(context);
        this.a = INotifyCardGenerator$EntryType.OTHER;
    }

    public void setEntryType(INotifyCardGenerator$EntryType iNotifyCardGenerator$EntryType) {
        this.a = iNotifyCardGenerator$EntryType;
    }

    public void setOnHandledListener(a aVar) {
    }

    public NotifyCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = INotifyCardGenerator$EntryType.OTHER;
    }

    public NotifyCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = INotifyCardGenerator$EntryType.OTHER;
    }
}

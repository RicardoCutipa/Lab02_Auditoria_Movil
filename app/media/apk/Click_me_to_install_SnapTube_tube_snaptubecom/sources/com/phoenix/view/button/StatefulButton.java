package com.phoenix.view.button;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.TouchDelegate;
import android.view.View;
import android.widget.DyTextView;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes3.dex */
public class StatefulButton extends DyTextView {
    public com.phoenix.view.button.a a;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ com.phoenix.view.button.a a;

        public a(com.phoenix.view.button.a aVar) {
            this.a = aVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a.a() != null) {
                this.a.a().execute();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect rect = new Rect();
            StatefulButton.this.getHitRect(rect);
            rect.top -= 50;
            rect.left -= 50;
            rect.right += 50;
            rect.bottom += 50;
            TouchDelegate touchDelegate = new TouchDelegate(rect, StatefulButton.this);
            if (View.class.isInstance(StatefulButton.this.getParent())) {
                ((View) StatefulButton.this.getParent()).setTouchDelegate(touchDelegate);
            }
        }
    }

    public StatefulButton(Context context) {
        super(context);
    }

    public com.phoenix.view.button.a getState() {
        return this.a;
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        com.phoenix.view.button.a aVar = this.a;
        if (aVar != null) {
            View.mergeDrawableStates(onCreateDrawableState, new int[]{aVar.c()});
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ((View) getParent()).post(new b());
    }

    public void setState(com.phoenix.view.button.a aVar) {
        if (aVar == null) {
            ProductionEnv.errorLog("StatefulButton", "The state cannot be null when setState.");
            return;
        }
        this.a = aVar;
        setEnabled(aVar.f());
        setText(aVar.d());
        setVisibility(aVar.e());
        setOnClickListener(new a(aVar));
        refreshDrawableState();
    }

    public StatefulButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public StatefulButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

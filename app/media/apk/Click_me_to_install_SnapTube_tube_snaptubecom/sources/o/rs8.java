package o;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.mopub.mraid.AdAlertGestureListener;
import com.mopub.mraid.AdReport;
/* loaded from: classes3.dex */
public class rs8 extends GestureDetector {
    public final View a;
    public AdAlertGestureListener b;

    public rs8(Context context, View view, AdReport adReport) {
        this(context, view, new AdAlertGestureListener(view, adReport));
    }

    public boolean a() {
        return this.b.c();
    }

    public final boolean b(MotionEvent motionEvent, View view) {
        if (motionEvent == null || view == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (x < 0.0f || x > view.getWidth() || y < 0.0f || y > view.getHeight()) {
            return false;
        }
        return true;
    }

    public void c() {
        this.b.h();
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2 && !b(motionEvent, this.a)) {
                c();
            }
        } else {
            this.b.a();
        }
        return onTouchEvent;
    }

    public rs8(Context context, View view, AdAlertGestureListener adAlertGestureListener) {
        super(context, adAlertGestureListener);
        this.b = adAlertGestureListener;
        this.a = view;
        setIsLongpressEnabled(false);
    }
}

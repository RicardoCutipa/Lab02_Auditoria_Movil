package com.snaptube.ui;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.Touch;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import io.intercom.android.sdk.models.carousel.ActionType;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import o.cr3;
import o.i14;
import o.nf1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class LocalLinkMovementMethod extends LinkMovementMethod {
    public static final a a = new a(null);
    public static final i14 b = b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.snaptube.ui.LocalLinkMovementMethod$Companion$instance$2
        @Override // o.tu2
        @NotNull
        public final LocalLinkMovementMethod invoke() {
            return new LocalLinkMovementMethod();
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        boolean z;
        cr3.f(textView, "widget");
        cr3.f(spannable, "buffer");
        cr3.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        if (action != 0 && action != 1) {
            return Touch.onTouchEvent(textView, spannable, motionEvent);
        }
        int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
        int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
        int scrollX = x + textView.getScrollX();
        int scrollY = y + textView.getScrollY();
        Layout layout = textView.getLayout();
        int lineForVertical = layout.getLineForVertical(scrollY);
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, scrollX);
        int lineEnd = layout.getLineEnd(lineForVertical);
        Object[] objArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        cr3.e(objArr, ActionType.LINK);
        if (objArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if ((!z) && offsetForHorizontal < lineEnd && offsetForHorizontal > 0) {
            if (action == 1) {
                objArr[0].onClick(textView);
                textView.cancelPendingInputEvents();
                return true;
            }
            Selection.setSelection(spannable, spannable.getSpanStart(objArr[0]), spannable.getSpanEnd(objArr[0]));
            return true;
        }
        Selection.removeSelection(spannable);
        return false;
    }
}

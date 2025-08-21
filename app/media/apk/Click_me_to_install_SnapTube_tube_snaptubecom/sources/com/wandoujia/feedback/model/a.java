package com.wandoujia.feedback.model;

import o.cr3;
import o.wq7;
/* loaded from: classes4.dex */
public abstract class a {
    public static final boolean a(FeedbackCreateResponse feedbackCreateResponse) {
        cr3.f(feedbackCreateResponse, "<this>");
        if (feedbackCreateResponse.getCode() == 200 && wq7.x("true", feedbackCreateResponse.getData(), true)) {
            return true;
        }
        return false;
    }

    public static final boolean b(FeedbackUnReadResponse feedbackUnReadResponse) {
        cr3.f(feedbackUnReadResponse, "<this>");
        Integer code = feedbackUnReadResponse.getCode();
        if (code != null && code.intValue() == 200 && feedbackUnReadResponse.getData() != null) {
            return true;
        }
        return false;
    }
}

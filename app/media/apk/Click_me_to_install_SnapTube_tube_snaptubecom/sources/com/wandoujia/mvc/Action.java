package com.wandoujia.mvc;
/* loaded from: classes4.dex */
public interface Action {

    /* loaded from: classes4.dex */
    public static class EmptyAction implements Action {
        @Override // com.wandoujia.mvc.Action
        public void execute() {
        }
    }

    void execute();
}

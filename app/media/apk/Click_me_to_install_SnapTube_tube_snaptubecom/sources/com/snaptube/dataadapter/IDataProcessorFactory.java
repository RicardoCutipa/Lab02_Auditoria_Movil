package com.snaptube.dataadapter;
/* loaded from: classes3.dex */
public interface IDataProcessorFactory {
    <T> IAfterDataProcessor<T> createAfterDataProcessor(T t, String str);
}

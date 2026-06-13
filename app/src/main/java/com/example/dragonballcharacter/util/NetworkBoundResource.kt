package com.example.dragonballcharacter.util

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

inline fun <ResultType, RequestType> networkBoundResource(
    crossinline query: () -> Flow<ResultType>,
    crossinline fetch: suspend () -> RequestType,
    crossinline saveFetchResult: suspend (RequestType) -> Unit,
    crossinline shouldFetch: (ResultType) -> Boolean = { true
    }) = flow<Resource<ResultType>> {
    emit(Resource.Loading)
    val data = query().first()
    val flow = if (shouldFetch(data)) {
        emit(Resource.Loading)
        try {
            saveFetchResult(fetch())
            query().map { Resource.Success(it) }
        } catch (t: Throwable) {
            query().map { Resource.Error(t.message ?: "Unknown error") }
        }
    } else {
        query().map { Resource.Success(it) }
    }
    emitAll(flow)
}

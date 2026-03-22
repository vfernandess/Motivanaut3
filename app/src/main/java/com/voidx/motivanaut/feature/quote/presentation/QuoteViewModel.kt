package com.voidx.motivanaut.feature.quote.presentation

import com.voidx.motivanaut.core.arch.SideEffectViewModel
import com.voidx.motivanaut.feature.quote.business.QuoteInteractor
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject

@HiltViewModel
class QuoteViewModel @Inject constructor(
    interactor: QuoteInteractor,
    reducer: QuoteReducer
) : SideEffectViewModel<QuoteCommand, QuoteEffect, QuoteReducer, QuoteState, QuoteSideEffect>(
    runContext = Dispatchers.IO,
    interactor = interactor,
    sideEffectReducer = reducer
)

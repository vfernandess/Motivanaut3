package com.voidx.motivanaut.feature.share

import com.voidx.motivanaut.core.arch.SideEffectViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import javax.inject.Inject

@HiltViewModel
class ShareViewModel @Inject constructor(
    interactor: ShareInteractor,
    reducer: ShareReducer
) : SideEffectViewModel<ShareCommand, ShareEffect, ShareReducer, ShareState, ShareSideEffect>(
    runContext = Dispatchers.IO,
    interactor = interactor,
    sideEffectReducer = reducer
)

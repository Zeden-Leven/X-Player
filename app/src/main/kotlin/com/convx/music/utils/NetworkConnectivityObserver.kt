/**
 * Convx Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.convx.music.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

/** Always reports offline in the local-file-only build (no ACCESS_NETWORK_STATE permission). */
class NetworkConnectivityObserver(@Suppress("UNUSED_PARAMETER") context: Context) {
    private val _networkStatus = Channel<Boolean>(Channel.CONFLATED)
    val networkStatus = _networkStatus.receiveAsFlow()

    init {
        _networkStatus.trySend(false)
    }

    fun unregister() = Unit

    /** Always false in offline local-only build. */
    fun isCurrentlyConnected(): Boolean = false
}

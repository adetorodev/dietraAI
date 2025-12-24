package com.zestartech.aicaltracker.platform

expect class PlatformInfo {

    /**
     * Returns the name of the platform (Android or iOS)
     */
    fun platformName(): String
}

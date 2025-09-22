package com.borets.wedb.screen.bpm.mixin

interface HasTabSheet {
    val tabSheetId: String
        get() = "tabSheet"
}
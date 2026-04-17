package com.adii.theqr.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class qrScannerViewModel: ViewModel() {
    var ScannedText by mutableStateOf("")
        private set
    var isScanning by mutableStateOf(true)
        private set

    fun onQrScanned(result:String){
        ScannedText = result
        isScanning = false
    }

    fun restartScan(){
        ScannedText = ""
        isScanning = true
    }
}
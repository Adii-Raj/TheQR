package com.adii.theqr.viewmodel

import android.graphics.Bitmap
import android.graphics.Color
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.graphics.createBitmap
import androidx.core.graphics.get
import androidx.core.graphics.set
import androidx.lifecycle.ViewModel
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter

class qrViewModel: ViewModel(){
    var selectedItem by mutableIntStateOf(1)
    private val _qrBitmap = mutableStateOf<Bitmap?>(null)
    val qrBitmap = _qrBitmap
    fun generateQr(text:String){
        if(text.isEmpty()) return
        val writer = QRCodeWriter()
        val bitMatrix = writer.encode(text, BarcodeFormat.QR_CODE, 600, 600)
        val width = bitMatrix.width
        val height = bitMatrix.height
        val bitmap = createBitmap(width, height, Bitmap.Config.RGB_565)

        for(x in 0 until width){
            for(y in 0 until height){
                bitmap[x,y] = if (bitMatrix[x,y]) Color.BLACK
                else Color.WHITE
            }
        }
        _qrBitmap.value = bitmap
    }
}
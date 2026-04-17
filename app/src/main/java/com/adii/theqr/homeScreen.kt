package com.adii.theqr

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.adii.theqr.ui.screen.BottomNavigation
import com.adii.theqr.ui.screen.QrScannerScreen
import com.adii.theqr.ui.screen.QrScreen
import com.adii.theqr.viewmodel.qrViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun homeScreen(viewModel: qrViewModel = viewModel()) {

    Scaffold(bottomBar = {BottomNavigation()}) {paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ){
            when(viewModel.selectedItem){
                1 -> QrScreen()
                2 -> QrScannerScreen()
            }
        }
    }
}

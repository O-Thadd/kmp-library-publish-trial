package com.thadd.kmplab

import androidx.lifecycle.ViewModel
import com.thadd.gopodkmpshared.Manager

class LabViewModel(
    val manager: Manager = Manager()
): ViewModel()
package com.itkonnects.foody.domain.repo

import com.itkonnects.foody.common.ResultState
import com.itkonnects.foody.data.dataModule.models.UserData
import kotlinx.coroutines.flow.Flow

interface Repo {

    fun loginWithEmailAndPassword(userdata: UserData): Flow<ResultState<String>>
    fun registerWithEmailAndPassword(userData: UserData): Flow<ResultState<String>>
}
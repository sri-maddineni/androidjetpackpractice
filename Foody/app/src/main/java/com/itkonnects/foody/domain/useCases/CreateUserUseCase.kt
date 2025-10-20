package com.itkonnects.foody.domain.useCases

import com.itkonnects.foody.common.ResultState
import com.itkonnects.foody.data.dataModule.models.UserData
import com.itkonnects.foody.domain.repo.Repo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CreateUserUseCase @Inject constructor(val repo: Repo){
    fun createUser(userdata: UserData): Flow<ResultState<String>> {
        return repo.registerWithEmailAndPassword(userdata)
    }
}
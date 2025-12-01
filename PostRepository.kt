package com.example.retrofitprojects

class PostRepository {
    suspend fun getPost() : List<Post> {
        return RetrofitInstance.api.getPosts()
    }

}

/*
Component	Responsibility	Who uses it?
APIService	Define the network requests.	RetrofitInstance (to create the implementation) and Repository (to execute the call).
RetrofitInstance	Configure Retrofit and provide the implemented APIService.	Repository.
Repository	Execute the APIService call and provide clean data to the ViewModel.
 */
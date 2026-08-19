

Use
1. TypicodeService -> RetrofitClient -> TypicodeRepo -> PostListViewModel -> PostListScreen -> MainActivity

For part 3
Added APIModule -> Deleted RetrofitClient -> added TypicodeService at TypicodeRepo to be constructor inject

For part 4
Added UIState -> Replace PostListVM's emittor ( _posts )  with UiState -> Replace PostListScreen's UI with UiState and When
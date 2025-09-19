package com.example.mywishlistapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material.Scaffold
import androidx.compose.material.SnackbarHost
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField // 1. Use OutlinedTextField from Material 3
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mywishlistapp.Data.Wish
import kotlinx.coroutines.launch

@Composable
fun AddEditDetailView(
    id: Long?,
    viewModel: WishViewModel,
    navController: NavController
) {
    val snackMessage =remember{
        mutableStateOf("")
    }
    val scope= rememberCoroutineScope()
    val scaffoldState= rememberScaffoldState()
    if(id!=0L){
        val wish=viewModel.getWishById(id!!).collectAsState(initial = Wish(0L,"",""))
        viewModel.wishTitleState=wish.value.title
        viewModel.wishDescriptionState=wish.value.description
    }else{
        viewModel.wishTitleState=""
        viewModel.wishDescriptionState=""
    }
    Scaffold(
        scaffoldState = scaffoldState,
        snackbarHost = {
            SnackbarHost(hostState = scaffoldState.snackbarHostState)
        },
        topBar = {
            AppBarView(
                title = if (id != 0L) stringResource(id = R.string.update_wish)
                else stringResource(id = R.string.add_wish),
                // 2. Add the back navigation action
                onBackNavClicked = { navController.navigateUp() }
            )
        }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .wrapContentSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            // You would add your WishTextFields here, for example:
            WishTextField(label = "Title", value = viewModel.wishTitleState,
                onValueChange = { viewModel.onWishTitleChanged(it) })
            Spacer(modifier = Modifier.height(10.dp))
            WishTextField(label = "Description", value = viewModel.wishDescriptionState,
                onValueChange = { viewModel.onWishDescriptionChanged(it) })
            Spacer(modifier = Modifier.height(10.dp))
            Button(onClick = {
                if(viewModel.wishTitleState.isNotEmpty() && viewModel.wishDescriptionState.isNotEmpty()){
                    //update wish todo
                    if (id == 0L) {
                        viewModel.addWish(
                            Wish(
                                id = id,
                                title = viewModel.wishTitleState.trim(),
                                description = viewModel.wishDescriptionState.trim()
                            )
                        )
                        snackMessage.value = "Wish Added"
                    }else{
                        viewModel.updateWish(
                            Wish(
                                id = id!!,
                                title = viewModel.wishTitleState.trim(),
                                description = viewModel.wishDescriptionState.trim()
                            )
                        )
                        snackMessage.value = "Wish Updated"
                    }
                }else{
                    //add wish todo
                    snackMessage.value="Title and Description cannot be empty"
                }
                scope.launch {
                    val result=scaffoldState.snackbarHostState.showSnackbar(snackMessage.value)
                    if(result== androidx.compose.material.SnackbarResult.Dismissed){
                        navController.navigateUp()
                    }
                }
            }) {
                Text(
                    text=if (id != 0L) stringResource(id = R.string.update_wish) else stringResource(id = R.string.add_wish),
                    style= TextStyle(
                        color = Color.White,
                        fontSize = 18.sp,
                    )
                )
            }
        }
    }
}

@Composable
fun WishTextField(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label, color = Color.Black) },
        modifier = Modifier.fillMaxWidth(),
        // 3. Fix typo: keyBoardOptions -> keyboardOptions
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
        // 4. Use the correct parameter names for Material 3
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Black,
            unfocusedIndicatorColor = Color.Black,
            cursorColor = Color.Black,
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent
        )
    )
}

@Preview
@Composable
fun WishTextFieldPrev() {
    WishTextField(label = "Title", value = "Title", onValueChange = {})
}
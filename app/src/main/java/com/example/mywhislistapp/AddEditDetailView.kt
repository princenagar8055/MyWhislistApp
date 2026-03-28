package com.example.mywhislistapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
import androidx.compose.material.rememberScaffoldState

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mywhislistapp.data.Wish
import com.example.mywhislistapp.ui.theme.MyFont1
import kotlinx.coroutines.launch

@Composable
fun AddEditDetailView(
    id:Long,
    viewModel: WishViewModel,
    navController: NavController
){
    val snackMessage = remember {
        mutableStateOf(" ")
    }

    val scope = rememberCoroutineScope()
    val scaffoldState= rememberScaffoldState()

    if(id !=0L){
        val wish = viewModel.getAWishById(id).collectAsState(initial = Wish(0L,"",""))
        viewModel.wishTitleState = wish.value.title
        viewModel.wishDescriptionState=wish.value.description
    }else
    {
        viewModel.wishTitleState=""
        viewModel.wishDescriptionState=""
    }

    Scaffold(
        scaffoldState = scaffoldState,
        topBar = {
            AppBarView(title =
                if(id!=0L) stringResource(id = R.string.update_wish)
                else stringResource(id= R.string.add_wish)
            )
            {navController.navigateUp()}   // this will help to go back to the previous screen
            },

            )
    {


        Column( modifier = Modifier.padding(it).wrapContentSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
            ){

            Spacer( modifier = Modifier.height(10.dp))

            WishTextField( label= "Title",
                value = viewModel.wishTitleState,
                onValueChanged = {
                    viewModel.onWishTitleChanged(it)
                } )

            Spacer(modifier = Modifier.height(10.dp))

            WishTextField( label= "Description",
                value = viewModel.wishDescriptionState,
                onValueChanged = {
                    viewModel.onWishDescriptionChanged(it)
                } )

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = {

                if(viewModel.wishTitleState.isNotEmpty() &&
                    viewModel.wishDescriptionState.isNotEmpty()){
                    if(id!=0L){
                        //Todo update wish
                        viewModel.updateWish(
                            Wish(
                                id = id,
                                title = viewModel.wishTitleState.trim(),
                                description = viewModel.wishDescriptionState.trim()
                            )
                        )


                    }else{
                        //todo add wish

                        viewModel.addWish(
                            Wish(
                                title = viewModel.wishTitleState.trim(),
                                description = viewModel.wishDescriptionState.trim()
                            )

                        )
                        snackMessage.value= "THE WISH HAS BEEN CREATED "
                    }


                }else{

                    snackMessage.value = "Enter field to create a wish"
                }

                scope.launch {
                    scaffoldState.snackbarHostState.showSnackbar(snackMessage.value)
                    navController.navigateUp()
                }

            }, colors = ButtonDefaults.buttonColors(
                Color.Transparent
            )){
                Text(
                   text = if(id!=0L) stringResource(id = R.string.update_wish)
                    else stringResource(R.string.add_wish),

                    style = TextStyle(
                        fontSize = 18.sp,
                        fontFamily = MyFont1,
                        letterSpacing = 1.2.sp
                    )

                )
            }



        }
    }

}

@Composable
fun WishTextField(
    label: String,
    value: String,
    onValueChanged: (String) -> Unit
)
{

    OutlinedTextField(value = value,
        onValueChange =onValueChanged,
        label = { Text (text = label, color = Color.Black)},
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
        colors = androidx.compose.material.TextFieldDefaults.outlinedTextFieldColors(
            //using predefined colors
            textColor = Color.Black,

            focusedBorderColor = colorResource(id = R.color.black),
            unfocusedBorderColor = colorResource(id = R.color.black),
            cursorColor = colorResource(id = R.color.black),
            focusedLabelColor = colorResource(R.color.black),
            unfocusedLabelColor = colorResource(R.color.black),


        )

        )

}


@Preview
@Composable
fun WishTestfieldPrev(){
    WishTextField(label = "text", value = "text",onValueChanged = {  } )
}
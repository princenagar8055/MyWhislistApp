package com.example.mywhislistapp

import android.inputmethodservice.Keyboard
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation.Companion.keyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Colors
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold

import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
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
import com.example.mywhislistapp.ui.theme.MyFont1

@Composable
fun AddEditDetailView(
    id:Long,
    viewModel: WishViewModel,
    navController: NavController
){
    Scaffold(
        topBar = {
            AppBarView(title =
                if(id!=0L) stringResource(id = R.string.update_wish)
                else stringResource(R.string.add_wish)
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
                    //Todo update wish (cause it is not empty means it already has data)

                }else{
                    //todo add wish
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
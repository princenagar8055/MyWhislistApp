package com.example.mywhislistapp

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Card
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import com.example.mywhislistapp.data.Wish
import android.R.attr.id
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.FractionalThreshold
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.rememberDismissState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HomeView(
    navController: NavController,
    viewModel: WishViewModel
){

    val context= LocalContext.current

    Scaffold(
        containerColor = Color.DarkGray,
      topBar =  { AppBarView(title = "WISHLIST APP",{
          Toast.makeText(context, "CLICKED", Toast.LENGTH_SHORT).show()

      })},

        floatingActionButton = {
            FloatingActionButton(
                modifier = Modifier.padding(all = 20.dp),
                contentColor = Color.Black,
                backgroundColor = Color.Gray,
                onClick = {
                    Toast.makeText(context, "", Toast.LENGTH_SHORT).show()
                    navController.navigate(Screen.AddScreen.route+ "/0L")

                })
                {
                    Icon(imageVector = Icons.Default.Add, contentDescription = null)
                }
        }
      )
    {
        val wishlist = viewModel.getAllWishes.collectAsState(initial = listOf())
        LazyColumn( modifier = Modifier
            .fillMaxSize()
            .padding(it)){
            items(wishlist.value,key={wish->wish.id}){
                wish ->
                val dismissState = rememberDismissState(
                    confirmStateChange =  {
                        if(it== DismissValue.DismissedToEnd || it == DismissValue.DismissedToStart){
                            viewModel.deleteAWish(wish)  // the swiping removes the data from app also from the databse
                        }
                        true
                    }
                )

                SwipeToDismiss(
                    state = dismissState,
                    background ={

                        val color by animateColorAsState(
                            if(dismissState.dismissDirection
                                == DismissDirection.EndToStart)Color.Red else Color.Transparent
                            , label = ""
                        )

                        val alignment = Alignment.CenterEnd
                        Box(
                            Modifier.fillMaxSize().background(color).padding(horizontal = 20.dp),
                            contentAlignment = alignment
                        ){
                            Icon(Icons.Default.Delete,
                                contentDescription = "DELETE ICON",
                                tint = Color.White)
                        }
                    },
                    directions = setOf( DismissDirection.EndToStart),
                    dismissThresholds = { FractionalThreshold(0.25f)},
                    dismissContent = {
                        WishItem(wish = wish) {
                            val id = wish.id
                            navController.navigate(Screen.AddScreen.route + "/$id" )
                        }
                    }
                    )


            }
        }
    }

}


@Composable
fun WishItem(wish: Wish, onClick:() -> Unit){  // attach a data class with it
    Card(modifier = Modifier.fillMaxWidth()
        .padding(top = 8.dp, start = 8.dp, end = 8.dp)
        .clickable{
            onClick()
        },
        elevation = 10.dp,
        backgroundColor =Color.White
    ){
        Column(modifier = Modifier.padding(16.dp )){
            Text(text = wish.title, fontWeight = FontWeight.ExtraBold)
            Text(text = wish.description,fontWeight = FontWeight.ExtraBold)
        }
    }
}

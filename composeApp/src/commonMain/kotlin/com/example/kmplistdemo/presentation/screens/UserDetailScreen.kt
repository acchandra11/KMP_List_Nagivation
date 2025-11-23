package com.example.kmplistdemo.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.kmplistdemo.domain.model.User
import kmplistdemo.composeapp.generated.resources.Res
import kmplistdemo.composeapp.generated.resources.ic_user_profile
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailScreenWithToolbar(
    user: User,
    onBackButtonClick: () -> Unit,
    onBackIconClick: () -> Unit
) {
    Scaffold(modifier = Modifier.fillMaxWidth(), topBar = {
        TopAppBar(
            colors = topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                titleContentColor = MaterialTheme.colorScheme.primary,
            ),
            title = {
                Text("User", color = Color.Black)
            },
            navigationIcon = {
                IconButton(onClick = { onBackIconClick() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        )
    }) { innerPadding ->
        UserDetailsScreen(innerPadding, onBackButtonClick, user)
    }
}

@Composable
fun UserDetailsScreen(
    innerPadding: PaddingValues,
    onBackButtonClick: () -> Unit, user: User
) {
    Box(
        modifier = Modifier
            .padding(innerPadding)
            .padding(vertical = 20.dp, horizontal = 10.dp)
            .fillMaxWidth()
            .border(width = 2.dp, shape = RoundedCornerShape(15.dp), color = Color.Black)
            .padding(horizontal = 10.dp, vertical = 10.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .aspectRatio(ratio = 1f)
                    .fillMaxWidth()
                    .clip(shape = RoundedCornerShape(20.dp))
            ) {

                AsyncImage(
                    model = user.profileUrl,
                    placeholder = painterResource(Res.drawable.ic_user_profile),
                    contentDescription = "User Profile Image",//stringResource(Res.string.userImageDescription),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(20.dp))
                        .background(color = Color.LightGray, shape = RoundedCornerShape(20.dp)),
                    error = painterResource(Res.drawable.ic_user_profile)
                )
            }
            Text("User Id: ${user.userId}")
            Text("User Name: ${user.userName}")
            Text("Full Name: ${user.fullName}")
            Spacer(Modifier.height(20.dp))
            Button(
                onClick = { onBackButtonClick() }, modifier = Modifier
                    .align(alignment = Alignment.CenterHorizontally)
                    .padding(top = 15.dp)
            ) {
                Text("Back")
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
private fun UserDetailsScreenPreview(
    innerPadding: PaddingValues = PaddingValues(), onBackButtonClick: () -> Unit = {},
    user: User = User(
        4765, "abcdef", "abc.jpg", "Amar", "amar.@gmail.com", "About Me"
    )
) {
    UserDetailsScreen(innerPadding, onBackButtonClick, user)
}
package com.example.kmplistdemo.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.kmplistdemo.data.getRandomUserList
import com.example.kmplistdemo.domain.model.User

import kmplistdemo.composeapp.generated.resources.Res
import kmplistdemo.composeapp.generated.resources.ic_user_profile
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

val userList = getRandomUserList()

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserListScreenWithToolbar(
    onUserClick: (User) -> Unit = {}
) {
    Scaffold(modifier = Modifier.fillMaxWidth(), topBar = {
        TopAppBar(
            colors = topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                titleContentColor = MaterialTheme.colorScheme.primary,
            ),
            title = {
                Text("Users", color = Color.Black)
            }
        )
    }) { innerPadding ->
        UserListScreen(innerPadding, onUserClick)
    }
}

@Composable
fun UserListScreen(
    innerPadding: PaddingValues,
    onUserClick: (User) -> Unit
) {
    UserListScreenUi(userList, innerPadding, onUserClick)
}

@Composable
fun UserListScreenUi(
    userList: List<User> = listOf(
        User(
            4765, "abc123", "abc.jpg", "Amar", "amar.@gmail.com", "About Me"
        )
    ), innerPadding: PaddingValues = PaddingValues(), onUserClick: (User) -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            HorizontalRowWithProfileImage(userList)
            HorizontalDivider(color = Color.Black, thickness = 1.dp)
            Spacer(Modifier.height(5.dp))
            VerticalUserList(userList, onUserClick)
        }
    }
}

@Composable
fun VerticalUserList(userList: List<User>, onUserClick: (User) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        state = rememberLazyListState()
    ) {
        itemsIndexed(userList, key = { index, item -> item.userId }) { index, item ->
            VerticalUserListItem(item, onUserClick)
        }
    }
}

@Composable
fun VerticalUserListItem(
    user: User = User(
        4765, "abc123", "abc.jpg", "Amar", "amar.@gmail.com", "About Me"
    ), onUserClick: (user: User) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onUserClick(user) }
            .border(width = 1.dp, color = Color.Black, shape = RoundedCornerShape(15.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            ProfileImageItem(user.profileUrl)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 15.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    user.fullName, style = TextStyle(
                        fontSize = 16.sp, color = Color.Black, fontWeight = FontWeight.W800
                    )
                )
                Text(user.email, style = TextStyle(fontSize = 16.sp, color = Color.Black))
                Text(
                    user.about,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    style = TextStyle(fontSize = 16.sp, color = Color.Black)
                )
            }
        }
    }
}

@Composable
fun HorizontalRowWithProfileImage(userList: List<User>) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        state = rememberLazyListState()
    ) {
        itemsIndexed(userList, key = { index, item -> item.userId }) { index, item ->
            ProfileImageItem(item.profileUrl)
        }
    }
}

@Composable
fun ProfileImageItem(profileImageUrl: String) {
    val borderColor = listOf(Color.Yellow, Color.Red)
    Box(
        modifier = Modifier
            .clip(CircleShape)
            .size(100.dp)
            .border(
                width = 3.dp, brush = Brush.linearGradient(borderColor), shape = CircleShape
            )
    ) {

        AsyncImage(
            model = profileImageUrl,
            placeholder = painterResource(Res.drawable.ic_user_profile),
            contentDescription = "User Profile Imag",//stringResource(R.string.userImageDescription),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
                .background(color = Color.LightGray, shape = CircleShape),
            error = painterResource(Res.drawable.ic_user_profile)
        )
    }
}

@Preview(showBackground = true, name = "Profile Image Preview")
@Composable
fun ProfileImageItemPreview(profileImageUrl: String = "abc.jpg") {
    ProfileImageItem(profileImageUrl)
}

@Preview(showBackground = true, name = "Vertical list item")
@Composable
fun VerticalUserListItemPreview(onUserClick: (User) -> Unit = {}){
    val user = User(4765, "abcdef", "abc.jpg", "Amar", "amar.@gmail.com", "About Me")
    VerticalUserListItem(user, onUserClick)
}

@Preview(showBackground = true, name = "User List complete ui")
@Composable
fun UserListScreenPreview(innerPadding: PaddingValues = PaddingValues(), onUserClick: (User) -> Unit = {}) {
    val user = User(4765, "abc123", "abc.jpg", "Amar", "amar.@gmail.com", "About Me")
    val userList: List<User> = listOf(user)

    UserListScreenUi(userList, innerPadding, onUserClick)
}



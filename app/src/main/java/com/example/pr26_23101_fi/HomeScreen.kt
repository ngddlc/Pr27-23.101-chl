package com.example.pr26_23101_fi

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToChats: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCardIndex by remember { mutableIntStateOf(-1) }
    var avatarUri by remember { mutableStateOf<Uri?>(null) }
    
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        avatarUri = uri
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Home", fontSize = 20.sp, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Hello Ken!", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("We trust you are having a great time", fontSize = 14.sp, color = Color.Gray)
                }
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE0E0E0))
                        .clickable { launcher.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    if (avatarUri != null) {
                        Image(
                            painter = rememberAsyncImagePainter(avatarUri),
                            contentDescription = "Avatar",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(Icons.Default.Person, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(32.dp))
                    }
                }
            }
            
            Text("Special for you", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(listOf("Track Money", "Invite a friend")) { title ->
                    Card(
                        modifier = Modifier.width(160.dp).height(100.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF0560FA)),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxSize().padding(12.dp), contentAlignment = Alignment.BottomStart) {
                            Text(title, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Text("What would you like to do", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            val actions = listOf(
                Triple("Customer Care", Icons.Default.Support, "Support 24/7"),
                Triple("Send a package", Icons.Default.LocalShipping, "Fast delivery"),
                Triple("Fund your wallet", Icons.Default.AccountBalanceWallet, "Top up balance"),
                Triple("Chats", Icons.AutoMirrored.Filled.Chat, "Contact driver")
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(actions) { index, action ->
                    Card(
                        modifier = Modifier.height(120.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (selectedCardIndex == index) Color(0xFF0560FA) else Color(0xFFF5F5F5)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        onClick = {
                            selectedCardIndex = index
                            if (action.first == "Chats") onNavigateToChats()
                        }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(12.dp),
                            horizontalAlignment = Alignment.Start,
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Icon(action.second, contentDescription = null, tint = if (selectedCardIndex == index) Color.White else Color(0xFF0560FA))
                            Column {
                                Text(action.first, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = if (selectedCardIndex == index) Color.White else Color.Black)
                                Text(action.third, fontSize = 11.sp, color = if (selectedCardIndex == index) Color.White.copy(alpha = 0.8f) else Color.Gray)
                            }
                        }
                    }
                }
            }
        }
    }
}
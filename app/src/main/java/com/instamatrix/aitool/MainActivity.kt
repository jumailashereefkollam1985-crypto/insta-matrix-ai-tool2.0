
package com.instamatrix.aitool

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF0D0B18)
private val Panel = Color(0xFF1B1730)
private val Purple = Color(0xFF9B75FF)
private val White = Color(0xFFF7F3FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MatrixApp()
        }
    }
}

@Composable
fun MatrixApp() {
    var selected by remember { mutableIntStateOf(0) }

    val pages = listOf(
        "Dashboard", "Smart Unfollow", "Reels AI",
        "Caption AI", "Analytics", "Content Planner", "Settings"
    )

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple,
            background = Background,
            surface = Panel
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    NavigationBarItem(
                        selected = selected == 0,
                        onClick = { selected = 0 },
                        icon = { Icon(Icons.Default.Home, null) },
                        label = { Text("Home") }
                    )
                    NavigationBarItem(
                        selected = selected == 1,
                        onClick = { selected = 1 },
                        icon = { Icon(Icons.Default.People, null) },
                        label = { Text("Tools") }
                    )
                    NavigationBarItem(
                        selected = selected == 2,
                        onClick = { selected = 2 },
                        icon = { Icon(Icons.Default.AutoAwesome, null) },
                        label = { Text("AI") }
                    )
                    NavigationBarItem(
                        selected = selected == 3,
                        onClick = { selected = 3 },
                        icon = { Icon(Icons.Default.Settings, null) },
                        label = { Text("More") }
                    )
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Background)
                    .padding(padding)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Text(
                        "INSTA MATRIX",
                        color = Purple,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        "AI CREATOR TOOLKIT  •  VERSION 2.0",
                        color = Color.LightGray,
                        fontSize = 11.sp
                    )
                }

                item {
                    when (selected) {
                        0 -> Dashboard()
                        1 -> ToolPage(
                            "Smart Unfollow",
                            "Review your Instagram export to identify accounts you may want to unfollow. No automatic unfollowing."
                        )
                        2 -> ToolPage(
                            "Reels AI",
                            "Review your Reel ideas, hooks, captions and content checklist."
                        )
                        3 -> ToolPage(
                            "AI Tools",
                            "Generate caption ideas and hashtag suggestions using offline templates."
                        )
                        else -> ToolPage(
                            "INSTA MATRIX",
                            "Choose a feature from the dashboard to get started."
                        )
                    }
                }

                item {
                    Text(
                        "FEATURES",
                        color = White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(pages.drop(1)) { page ->
                    FeatureCard(page)
                }

                item {
                    Text(
                        "MATRIX AI • V2.0",
                        color = Color.Gray,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun Dashboard() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            "Welcome Creator 👋",
            color = White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            "Your Instagram workspace",
            color = Color.LightGray
        )

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatCard("AI TOOLS", "05", Modifier.weight(1f))
            StatCard("PLANNER", "READY", Modifier.weight(1f))
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatCard("ANALYTICS", "DEMO", Modifier.weight(1f))
            StatCard("VERSION", "2.0", Modifier.weight(1f))
        }
    }
}

@Composable
fun StatCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(title, color = Color.LightGray, fontSize = 11.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                value,
                color = Purple,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun FeatureCard(title: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier.padding(17.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.AutoAwesome,
                contentDescription = null,
                tint = Purple
            )
            Spacer(Modifier.width(14.dp))
            Text(
                title,
                color = White,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun ToolPage(title: String, description: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Panel, RoundedCornerShape(18.dp))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            title,
            color = Purple,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Text(description, color = White)
        Text(
            "Demo mode: Connect and configure the required services to enable live features.",
            color = Color.LightGray,
            fontSize = 12.sp
        )
    }
}

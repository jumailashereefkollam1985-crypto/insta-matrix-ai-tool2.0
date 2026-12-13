
package com.instamatrix.aitool

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.util.zip.ZipInputStream

private val Purple = Color(0xFF7900FF)
private val Pink = Color(0xFFFF20B8)
private val Dark = Color(0xFF10091F)
private val Panel = Color(0xFF25143A)
private val White = Color.White

private val features = listOf(
    "Instagram Login", "Smart Unfollow", "Account Manager",
    "Reels AI", "Caption AI", "Content Booster",
    "AI Assistant", "Analytics", "Content Planner",
    "Safety Center", "Multi-account"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MatrixApp() }
    }
}

@Composable
fun MatrixApp() {
    var page by remember { mutableStateOf("Dashboard") }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Pink, secondary = Purple,
        background = Dark, surface = Panel
    )) {
        Column(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(listOf(Dark, Color(0xFF281044), Dark))
            )
        ) {
            Column(
                Modifier.fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(Purple, Pink)))
                    .padding(17.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("◎  AI", color = White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                Text("INSTA MATRIX", color = White, fontSize = 26.sp, fontWeight = FontWeight.Black)
                Text("AI TOOL  •  V2.0", color = White, fontWeight = FontWeight.Bold)
                Text("GROW • ANALYZE • OPTIMIZE", color = White, fontSize = 10.sp)
            }

            Box(Modifier.weight(1f)) {
                when (page) {
                    "Dashboard" -> Dashboard { page = it }
                    "Instagram Login" -> LoginPage()
                    "Smart Unfollow" -> SmartUnfollowPage()
                    "Account Manager" -> AccountPage()
                    "Reels AI" -> ReelsPage()
                    "Caption AI" -> CaptionPage()
                    "Content Booster" -> BoosterPage()
                    "AI Assistant" -> AssistantPage()
                    "Analytics" -> AnalyticsPage()
                    "Content Planner" -> PlannerPage()
                    "Safety Center" -> SafetyPage()
                    "Multi-account" -> MultiAccountPage()
                }
            }

            NavigationBar(containerColor = Color(0xFF1B1029)) {
                listOf("Dashboard", "Smart Unfollow", "Caption AI", "Analytics")
                    .forEach { item ->
                        NavigationBarItem(
                            selected = page == item,
                            onClick = { page = item },
                            icon = {
                                Text(when (item) {
                                    "Dashboard" -> "⌂"
                                    "Smart Unfollow" -> "👥"
                                    "Caption AI" -> "✍"
                                    else -> "📊"
                                })
                            },
                            label = { Text(item, fontSize = 9.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Pink,
                                selectedTextColor = Pink,
                                unselectedIconColor = White,
                                unselectedTextColor = Color.LightGray,
                                indicatorColor = Panel
                            )
                        )
                    }
            }
        }
    }
}

@Composable
fun PageTitle(title: String, subtitle: String = "") {
    Column(Modifier.padding(bottom = 12.dp)) {
        Text(title, color = White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(subtitle, color = Color.LightGray, fontSize = 12.sp)
    }
}

@Composable
fun PanelCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Panel)
    ) {
        Column(Modifier.padding(15.dp), content = content)
    }
}

@Composable
fun Dashboard(open: (String) -> Unit) {
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = PaddingValues(15.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item { PageTitle("Welcome to MATRIX AI", "Your Instagram Creator workspace") }
        item {
            PanelCard {
                Text("INSTAGRAM ACCOUNT", color = Pink)
                Text("Not connected", color = White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("Connect your Creator account through Meta authorization.", color = Color.LightGray)
                Button(onClick = { open("Instagram Login") }) {
                    Text("Connect Instagram")
                }
            }
        }
        item { Text("ALL FEATURES", color = Pink, fontWeight = FontWeight.Bold) }
        items(features) { name ->
            PanelCard {
                Row(
                    Modifier.fillMaxWidth().clickable { open(name) },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(iconFor(name), fontSize = 25.sp)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(name, color = White, fontWeight = FontWeight.Bold)
                        Text(descriptionFor(name), color = Color.LightGray, fontSize = 11.sp)
                    }
                    Text("›", color = Pink, fontSize = 26.sp)
                }
            }
        }
    }
}

fun iconFor(name: String) = when (name) {
    "Instagram Login" -> "📸"
    "Smart Unfollow" -> "👥"
    "Account Manager" -> "⚙️"
    "Reels AI" -> "🎬"
    "Caption AI" -> "✍️"
    "Content Booster" -> "🚀"
    "AI Assistant" -> "🤖"
    "Analytics" -> "📊"
    "Content Planner" -> "📅"
    "Safety Center" -> "🛡️"
    else -> "🔗"
}

fun descriptionFor(name: String) = when (name) {
    "Instagram Login" -> "Official Creator account connection"
    "Smart Unfollow" -> "Import data and find non-followers"
    "Account Manager" -> "Manage account information"
    "Reels AI" -> "Reel ideas and hooks"
    "Caption AI" -> "Generate captions and hashtags"
    "Content Booster" -> "Improve post content"
    "AI Assistant" -> "Instagram planning helper"
    "Analytics" -> "Available account insights"
    "Content Planner" -> "Save content ideas"
    "Safety Center" -> "Permissions and account safety"
    else -> "Manage multiple account labels"
}

@Composable
fun LoginPage() {
    val context = LocalContext.current
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        PageTitle("Instagram Login", "Connect your Creator account")
        PanelCard {
            Text("Secure Instagram connection", color = White, fontWeight = FontWeight.Bold)
            Text(
                "Use Meta's official authorization. Never enter your Instagram password into this app.",
                color = Color.LightGray
            )
            Spacer(Modifier.height(12.dp))
            Text("Status: Not connected", color = Pink)
            Button(onClick = {
                context.startActivity(Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://developers.facebook.com/docs/instagram-platform/")
                ))
            }) {
                Text("Open Meta developer setup")
            }
            Text(
                "Real login requires a Meta developer app, OAuth configuration and permissions. This button opens documentation, not a login session.",
                color = Color.LightGray, fontSize = 11.sp
            )
        }
    }
}

/* Instagram ZIP data import and username comparison */

fun parseInstagramJson(json: String): Set<String> {
    val result = mutableSetOf<String>()

    fun addItem(item: JSONObject) {
        val data = item.optJSONArray("string_list_data")
        if (data != null && data.length() > 0) {
            val username = data.optJSONObject(0)?.optString("value", "")
            if (!username.isNullOrBlank()) result.add(username.removePrefix("@"))
        }
        val title = item.optString("title", "")
        if (title.isNotBlank()) result.add(title.removePrefix("@"))
    }

    try {
        if (json.trim().startsWith("[")) {
            val array = JSONArray(json)
            for (i in 0 until array.length()) {
                addItem(array.optJSONObject(i) ?: continue)
            }
        } else {
            val obj = JSONObject(json)
            val array = obj.optJSONArray("relationships_following")
                ?: obj.optJSONArray("followers")
            if (array != null) {
                for (i in 0 until array.length()) {
                    addItem(array.optJSONObject(i) ?: continue)
                }
            }
        }
    } catch (_: Exception) { }
    return result
}

fun importInstagramZip(
    context: android.content.Context,
    uri: Uri
): Pair<Set<String>, Set<String>> {
    val followers = mutableSetOf<String>()
    val following = mutableSetOf<String>()

    val input = context.contentResolver.openInputStream(uri)
        ?: throw Exception("Cannot open selected file")

    ZipInputStream(input).use { zip ->
        var entry = zip.nextEntry
        while (entry != null) {
            val name = entry.name.lowercase()
            if (name.endsWith(".json") &&
                (name.contains("followers") || name.contains("following"))
            ) {
                val output = ByteArrayOutputStream()
                val buffer = ByteArray(8192)
                var count = zip.read(buffer)
                while (count != -1) {
                    output.write(buffer, 0, count)
                    count = zip.read(buffer)
                }
                val json = output.toString("UTF-8")
                if (name.contains("following")) {
                    following.addAll(parseInstagramJson(json))
                } else {
                    followers.addAll(parseInstagramJson(json))
                }
            }
            zip.closeEntry()
            entry = zip.nextEntry
        }
    }
    return Pair(followers, following)
}

@Composable
fun SmartUnfollowPage() {
    val context = LocalContext.current
    val followers = remember { mutableStateListOf<String>() }
    val following = remember { mutableStateListOf<String>() }
    val selected = remember { mutableStateListOf<String>() }
    var message by remember { mutableStateOf("Import your Instagram ZIP export.") }

    val picker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            try {
                val result = importInstagramZip(context, uri)
                followers.clear()
                followers.addAll(result.first)
                following.clear()
                following.addAll(result.second)
                selected.clear()
                message = "Imported ${followers.size} followers and ${following.size} following."
                if (followers.isEmpty() || following.isEmpty()) {
                    message += " Check that the ZIP contains Followers and Following JSON files."
                }
            } catch (e: Exception) {
                message = "Import failed: ${e.message}"
            }
        }
    }

    val nonFollowers = following.filter { it !in followers }

    Column(Modifier.fillMaxSize().padding(14.dp)) {
        PageTitle("Smart Unfollow", "Find accounts that don't follow you back")
        PanelCard {
            Text(message, color = White)
            Button(onClick = {
                picker.launch(arrayOf("application/zip", "application/octet-stream"))
            }) {
                Text("Import Instagram ZIP")
            }
            Text(
                "Download your Instagram information first. Choose JSON format and include Followers and Following.",
                color = Color.LightGray, fontSize = 11.sp
            )
        }
        Spacer(Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            StatCard("Followers", followers.size.toString(), Modifier.weight(1f))
            StatCard("Following", following.size.toString(), Modifier.weight(1f))
            StatCard("Non-followers", nonFollowers.size.toString(), Modifier.weight(1f))
        }
        Spacer(Modifier.height(10.dp))
        Text("${selected.size} selected for review", color = Pink)
        LazyColumn(Modifier.weight(1f)) {
            items(nonFollowers) { username ->
                Row(
                    Modifier.fillMaxWidth().padding(vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = username in selected,
                        onCheckedChange = {
                            if (it) selected.add(username) else selected.remove(username)
                        },
                        colors = CheckboxDefaults.colors(checkedColor = Pink)
                    )
                    Text("@$username", color = White, modifier = Modifier.weight(1f))
                    Text("Open", color = Pink, modifier = Modifier.clickable {
                        context.startActivity(Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://www.instagram.com/$username/")
                        ))
                    })
                }
            }
        }
        Text(
            "Review profiles and confirm unfollows yourself. Automatic bulk unfollow is not supported.",
            color = Color.LightGray, fontSize = 11.sp
        )
    }
}

@Composable
fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Panel)) {
        Column(Modifier.padding(8.dp)) {
            Text(value, color = Pink, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            Text(label, color = Color.LightGray, fontSize = 10.sp)
        }
    }
}

@Composable
fun AccountPage() {
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        PageTitle("Account Manager", "Connected account information")
        PanelCard {
            Text("Instagram Creator", color = White)
            Text("Status: Not connected", color = Pink)
            Text("Connect through the Login section to access supported account information.", color = Color.LightGray)
        }
    }
}

@Composable
fun ReelsPage() {
    var topic by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        PageTitle("Reels AI", "Generate Reel ideas and hooks")
        OutlinedTextField(topic, { topic = it }, label = { Text("Reel topic") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = {
            result = if (topic.isBlank()) "Enter a topic first." else
                "IDEA: ${topic.trim()}\n\nHOOK: Stop scrolling! Here's what you need to know about ${topic.trim()}.\n\nSCENES:\n1. Start with a strong visual.\n2. Share your main tip.\n3. End with a question.\n\nCTA: Save and share this Reel!"
        }) { Text("Generate Reel idea") }
        if (result.isNotBlank()) PanelCard { Text(result, color = White) }
        Text("Offline idea templates; live performance analysis requires Instagram API access.", color = Color.LightGray, fontSize = 11.sp)
    }
}

@Composable
fun CaptionPage() {
    var topic by remember { mutableStateOf("") }
    var tone by remember { mutableStateOf("Friendly") }
    var result by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        PageTitle("Caption AI", "Generate captions and hashtags")
        OutlinedTextField(topic, { topic = it }, label = { Text("Post topic") }, modifier = Modifier.fillMaxWidth())
        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            listOf("Friendly", "Professional", "Funny").forEach {
                FilterChip(tone == it, { tone = it }, label = { Text(it) })
            }
        }
        Button(onClick = {
            val tag = topic.trim().replace(" ", "")
            result = if (tag.isBlank()) "Enter a topic first." else when (tone) {
                "Funny" -> "A little fun, a lot of $tag 😂 What do you think?\n\n#$tag #Fun #Instagram"
                "Professional" -> "Sharing an update about $tag. What are your thoughts?\n\n#$tag #Creator #Professional"
                else -> "A moment worth sharing: $tag 💜 Tell me your favourite part!\n\n#$tag #GoodVibes #InstaMatrix"
            }
        }) { Text("Generate Caption") }
        if (result.isNotBlank()) PanelCard { Text(result, color = White) }
        Text("Offline caption templates. Live AI requires a separate AI service.", color = Color.LightGray, fontSize = 11.sp)
    }
}

@Composable
fun BoosterPage() {
    var post by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        PageTitle("Content Booster", "Improve your post")
        OutlinedTextField(post, { post = it }, label = { Text("Paste caption or post idea") }, minLines = 3, modifier = Modifier.fillMaxWidth())
        Button(onClick = {
            result = if (post.isBlank()) "Enter a caption first." else
                "CONTENT SUGGESTIONS\n\n1. Start with a clear hook.\n2. Keep your main message simple.\n3. Add a question or call to action.\n4. Use relevant hashtags.\n5. Choose a strong visual.\n\nYour draft contains ${post.trim().split(Regex("\\s+")).size} words."
        }) { Text("Improve my content") }
        if (result.isNotBlank()) PanelCard { Text(result, color = White) }
    }
}

@Composable
fun AssistantPage() {
    var question by remember { mutableStateOf("") }
    var answer by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        PageTitle("AI Assistant", "Instagram planning helper")
        OutlinedTextField(question, { question = it }, label = { Text("Ask a content question") }, minLines = 2, modifier = Modifier.fillMaxWidth())
        Button(onClick = {
            answer = if (question.isBlank()) "Enter a question first." else
                "PLAN FOR: ${question.trim()}\n\n1. Define your audience.\n2. Choose one clear message.\n3. Create a strong opening hook.\n4. Prepare a Reel, carousel or photo.\n5. Add a call to action.\n6. Review insights after publishing."
        }) { Text("Get planning help") }
        if (answer.isNotBlank()) PanelCard { Text(answer, color = White) }
        Text("This is an offline planning assistant, not a live AI service.", color = Color.LightGray, fontSize = 11.sp)
    }
}

@Composable
fun AnalyticsPage() {
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        PageTitle("Analytics", "Instagram Creator insights")
        PanelCard {
            Text("Live statistics unavailable", color = Pink, fontWeight = FontWeight.Bold)
            Text(
                "Connect an eligible Creator account and configure Meta insights permissions to display real account metrics here.",
                color = White
            )
        }
    }
}

@Composable
fun PlannerPage() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("matrix_planner", 0) }
    val plans = remember {
        mutableStateListOf<String>().apply {
            addAll(prefs.getStringSet("plans", emptySet()) ?: emptySet())
        }
    }
    var idea by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(18.dp)) {
        PageTitle("Content Planner", "Save your content ideas")
        OutlinedTextField(idea, { idea = it }, label = { Text("Post or Reel idea") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = {
            if (idea.isNotBlank()) {
                plans.add(idea.trim())
                prefs.edit().putStringSet("plans", plans.toSet()).apply()
                idea = ""
            }
        }) { Text("Save idea") }
        Text("SAVED IDEAS", color = Pink, fontWeight = FontWeight.Bold)
        LazyColumn {
            items(plans.toList()) { plan ->
                PanelCard {
                    Text(plan, color = White)
                    Text("Remove", color = Pink, modifier = Modifier.clickable {
                        plans.remove(plan)
                        prefs.edit().putStringSet("plans", plans.toSet()).apply()
                    })
                }
            }
        }
        Text("Ideas are saved locally. Instagram publishing is not enabled.", color = Color.LightGray, fontSize = 11.sp)
    }
}

@Composable
fun SafetyPage() {
    Column(Modifier.fillMaxSize().padding(18.dp)) {
        PageTitle("Safety Center", "Protect your account")
        listOf(
            "Never share your Instagram password with unofficial apps.",
            "Use Meta's official authorization process.",
            "Review permissions before approving access.",
            "Avoid automatic follow and unfollow bots.",
            "Disconnect access you no longer need."
        ).forEach {
            PanelCard { Text("🛡️  $it", color = White) }
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
fun MultiAccountPage() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("matrix_accounts", 0) }
    val accounts = remember {
        mutableStateListOf<String>().apply {
            addAll(prefs.getStringSet("accounts", emptySet()) ?: emptySet())
        }
    }
    var account by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(18.dp)) {
        PageTitle("Multi-account", "Organize account labels")
        OutlinedTextField(account, { account = it }, label = { Text("Username or account label") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = {
            if (account.isNotBlank() && account !in accounts) {
                accounts.add(account.trim())
                prefs.edit().putStringSet("accounts", accounts.toSet()).apply()
                account = ""
            }
        }) { Text("Add account") }
        Text("Saved labels only; these are not authenticated accounts.", color = Color.LightGray, fontSize = 11.sp)
        accounts.toList().forEach { name ->
            PanelCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(name, color = White, modifier = Modifier.weight(1f))
                    Text("Remove", color = Pink, modifier = Modifier.clickable {
                        accounts.remove(name)
                        prefs.edit().putStringSet("accounts", accounts.toSet()).apply()
                    })
                }
            }
        }
    }
}

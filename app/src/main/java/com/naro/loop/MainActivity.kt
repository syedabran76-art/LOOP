package com.naro.loop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddBox
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.naro.loop.ui.theme.LoopTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LoopTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    LoopApp()
                }
            }
        }
    }
}

private enum class LoopTab(val label: String) {
    HOME("Home"), EXPLORE("Explore"), CREATE("Create"), ACTIVITY("Activity"), PROFILE("Profile")
}

private data class FeedPost(
    val id: Int,
    val handle: String,
    val displayName: String,
    val caption: String,
    val likes: Int,
    val initials: String,
    val accent: Color
)

@Composable
private fun LoopApp() {
    var selectedTab by remember { mutableStateOf(LoopTab.HOME) }
    var likedPostIds by remember { mutableStateOf(setOf<Int>()) }
    val posts = remember {
        listOf(
            FeedPost(1, "maya.chen", "Maya Chen", "Little moments, big memories.", 2400, "M", Color(0xFFB7A4E8)),
            FeedPost(2, "arjuncreates", "Arjun", "A quiet place away from the noise.", 891, "A", Color(0xFF8EB9AD)),
            FeedPost(3, "the.weekend", "The Weekend", "What have you been making lately?", 1200, "W", Color(0xFFE5B48A))
        )
    }

    Scaffold(
        bottomBar = {
            NavigationBar {
                val icons = listOf(
                    Icons.Default.Home,
                    Icons.Default.Search,
                    Icons.Default.AddBox,
                    Icons.Default.FavoriteBorder,
                    Icons.Default.PersonOutline
                )
                LoopTab.entries.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedTab == tab,
                        onClick = { selectedTab = tab },
                        icon = { Icon(icons[index], contentDescription = tab.label) },
                        label = { Text(tab.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        when (selectedTab) {
            LoopTab.HOME -> HomeScreen(
                posts = posts,
                likedPostIds = likedPostIds,
                onToggleLike = { postId ->
                    likedPostIds = if (postId in likedPostIds) {
                        likedPostIds - postId
                    } else {
                        likedPostIds + postId
                    }
                },
                modifier = Modifier.padding(innerPadding)
            )
            LoopTab.EXPLORE -> FeatureScreen(
                title = "Explore",
                description = "Discover creators, interests and public posts.",
                modifier = Modifier.padding(innerPadding)
            )
            LoopTab.CREATE -> FeatureScreen(
                title = "Create",
                description = "Photo and video publishing will be enabled when account, media upload and moderation services are connected.",
                modifier = Modifier.padding(innerPadding)
            )
            LoopTab.ACTIVITY -> FeatureScreen(
                title = "Activity",
                description = "Follows, likes, comments and mentions will appear here after backend integration.",
                modifier = Modifier.padding(innerPadding)
            )
            LoopTab.PROFILE -> FeatureScreen(
                title = "Your profile",
                description = "Your bio, posts, followers, following and privacy settings.",
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}

@Composable
private fun HomeScreen(
    posts: List<FeedPost>,
    likedPostIds: Set<Int>,
    onToggleLike: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "LOOP",
                    fontSize = 29.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = (-1).sp
                )
                Text(
                    text = "Share life. Stay connected.",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        item {
            AssistChip(
                onClick = {},
                label = { Text("Preview mode · Demo content") },
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Text(
                text = "Your circles",
                modifier = Modifier.padding(start = 20.dp, top = 8.dp, bottom = 12.dp),
                fontWeight = FontWeight.Bold
            )
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                listOf("Your story", "Maya", "Arjun", "Weekend").forEachIndexed { index, name ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.width(66.dp)
                    ) {
                        val circleColor = when (index) {
                            0 -> MaterialTheme.colorScheme.surfaceVariant
                            1 -> Color(0xFFB7A4E8)
                            2 -> Color(0xFF8EB9AD)
                            else -> Color(0xFFE5B48A)
                        }
                        Box(
                            modifier = Modifier.size(58.dp).clip(CircleShape).background(circleColor)
                                .clickable { },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (index == 0) "+" else name.take(1),
                                color = if (index == 0) MaterialTheme.colorScheme.onSurface else Color(0xFF202020),
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )
                        }
                        Spacer(Modifier.height(5.dp))
                        Text(name, fontSize = 11.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
            HorizontalDivider(modifier = Modifier.padding(top = 16.dp))
        }
        items(posts, key = { it.id }) { post ->
            PostCard(
                post = post,
                liked = likedPostIds.contains(post.id),
                onLike = { onToggleLike(post.id) }
            )
        }
    }
}

@Composable
private fun PostCard(post: FeedPost, liked: Boolean, onLike: () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth().padding(bottom = 18.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(40.dp).clip(CircleShape).background(post.accent),
                contentAlignment = Alignment.Center
            ) {
                Text(post.initials, color = Color(0xFF202020), fontWeight = FontWeight.Bold)
            }
            Column(modifier = Modifier.padding(start = 10.dp).weight(1f)) {
                Text(post.displayName, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text("@${post.handle}", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp)
            }
            Text("•••", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Box(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp)
                .height(270.dp).clip(RoundedCornerShape(18.dp))
                .background(post.accent.copy(alpha = 0.32f)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "LOOP",
                fontSize = 36.sp,
                fontWeight = FontWeight.Black,
                color = post.accent
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (liked) "♥" else "♡",
                modifier = Modifier.clickable(onClick = onLike),
                color = if (liked) Color(0xFFE05270) else MaterialTheme.colorScheme.onSurface,
                fontSize = 24.sp
            )
            Text(
                text = "  ${formatCount(post.likes + if (liked) 1 else 0)}",
                fontSize = 12.sp
            )
            Spacer(Modifier.width(18.dp))
            Text("Comment", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.weight(1f))
            Text("Save", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(post.caption, modifier = Modifier.padding(horizontal = 18.dp), fontSize = 13.sp)
    }
}

private fun formatCount(count: Int): String =
    if (count >= 1000) String.format("%.1fk", count / 1000.0) else count.toString()

@Composable
private fun FeatureScreen(title: String, description: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(26.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text(
            text = description,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(Modifier.height(20.dp))
        Text(
            text = "LOOP · Building in progress",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

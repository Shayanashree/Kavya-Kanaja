package com.example.kavyakanaja.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class ContentItem(

    val title: String,

    val author: String,

    val category: String,

    val type: String,

    val kavya: String,

    val bhavartha: String,

    val meaning: String
)

val contentList = listOf(

    // =========================
    // PATRIOTIC
    // =========================

    ContentItem(

        title = "ಹಚ್ಚೇವು ಕನ್ನಡದ ದೀಪ",

        author = "ಡಿ.ಎಸ್. ಕರ್ಕಿ",

        category = "Patriotic",

        type = "Poem",

        kavya = """
ಹಚ್ಚೇವು ಕನ್ನಡದ ದೀಪ
ಕರುನಾಡ ದೀಪ
ಸಿರಿನುಡಿಯ ದೀಪ
ಒಲವೆತ್ತಿ ಹಿಡಿದ ಗೆಲುವಿನ ದೀಪ
        """.trimIndent(),

        bhavartha = """
ಈ ಕವಿತೆಯಲ್ಲಿ ಕನ್ನಡ ಭಾಷೆಯ ಮಹತ್ವವನ್ನು
ಅತ್ಯಂತ ಭಾವನಾತ್ಮಕವಾಗಿ ವಿವರಿಸಲಾಗಿದೆ.

ಕನ್ನಡದ ಸಂಸ್ಕೃತಿ, ಪರಂಪರೆ ಮತ್ತು
ಭಾಷೆಯ ಗೌರವವನ್ನು ಕವಿ ಕೊಂಡಾಡುತ್ತಾರೆ.

ಪ್ರತಿಯೊಬ್ಬ ಕನ್ನಡಿಗನು ತನ್ನ ಭಾಷೆಯನ್ನು
ಪ್ರೀತಿಸಿ ಕಾಪಾಡಬೇಕು ಎಂಬ ಸಂದೇಶವನ್ನು
ಈ ಕವಿತೆ ನೀಡುತ್ತದೆ.
        """.trimIndent(),

        meaning = """
This poem explains the greatness of Kannada language.

The poet praises Kannada culture,
traditions and heritage.

The poem inspires people to protect
and love their language.
        """.trimIndent()
    ),

    ContentItem(

        title = "ಜಯ ಭಾರತ ಜನನಿಯ ತನುಜಾತೆ",

        author = "ಕುವೆಂಪು",

        category = "Patriotic",

        type = "Poem",

        kavya = """
ಜಯ ಭಾರತ ಜನನಿಯ ತನುಜಾತೆ
ಜಯ ಹೇ ಕರ್ನಾಟಕ ಮಾತೆ
        """.trimIndent(),

        bhavartha = """
ಈ ಕವಿತೆಯಲ್ಲಿ ಭಾರತ ದೇಶದ ಮಹಿಮೆ ಮತ್ತು
ಕರ್ನಾಟಕದ ವೈಭವವನ್ನು ಕುವೆಂಪು ಅವರು
ಅತ್ಯಂತ ಸುಂದರವಾಗಿ ವರ್ಣಿಸಿದ್ದಾರೆ.

ನಾಡುಪ್ರೇಮ, ದೇಶಭಕ್ತಿ ಮತ್ತು ಕನ್ನಡಾಭಿಮಾನವನ್ನು
ಈ ಕವಿತೆ ಜನರಲ್ಲಿ ಮೂಡಿಸುತ್ತದೆ.
        """.trimIndent(),

        meaning = """
This poem praises Mother India and Karnataka.

It inspires patriotism and love for Kannada language.

The poem teaches unity, pride and respect
for the motherland.
        """.trimIndent()
    ),

    // =========================
    // NATURE
    // =========================

    ContentItem(

        title = "ಬಾರೋ ಸಾಧನಾ ಕೇರಿಗೆ",

        author = "ಬೇಂದ್ರೆ",

        category = "Nature",

        type = "Poem",

        kavya = """
ಬಾರೋ ಸಾಧನಾ ಕೇರಿಗೆ
ಮನದ ಹೂವನು ತೇಲಿಸೋಣ
        """.trimIndent(),

        bhavartha = """
ಈ ಕವಿತೆಯಲ್ಲಿ ಪ್ರಕೃತಿಯ ಸೌಂದರ್ಯವನ್ನು
ಕವಿ ಮನಮೋಹಕವಾಗಿ ವರ್ಣಿಸಿದ್ದಾರೆ.

ಹೂಗಳು, ಹಸಿರು ಪರಿಸರ ಮತ್ತು ಪ್ರಕೃತಿಯ
ಶಾಂತತೆಯನ್ನು ಕವಿ ಕೊಂಡಾಡುತ್ತಾರೆ.

ಪ್ರಕೃತಿಯೊಡನೆ ಬದುಕಿದರೆ ಮನಸ್ಸಿಗೆ
ಶಾಂತಿ ಸಿಗುತ್ತದೆ ಎಂಬ ಸಂದೇಶವನ್ನು
ಈ ಕವಿತೆ ನೀಡುತ್ತದೆ.
        """.trimIndent(),

        meaning = """
This poem beautifully describes nature.

The poet explains greenery, flowers
and peaceful surroundings.

Nature gives happiness and peace of mind.
        """.trimIndent()
    ),

    ContentItem(

        title = "ಹಕ್ಕಿಯ ಹಾಡು",

        author = "ಬೇಂದ್ರೆ",

        category = "Nature",

        type = "Poem",

        kavya = """
ಹಕ್ಕಿಯ ಹಾಡು ಗಾಳಿಯ ಜೊತೆ
ಪ್ರಕೃತಿಯ ಮಧುರ ಸ್ವರ
        """.trimIndent(),

        bhavartha = """
ಹಕ್ಕಿಗಳ ಗಾಯನದ ಸೌಂದರ್ಯವನ್ನು
ಈ ಕವಿತೆಯಲ್ಲಿ ಕವಿ ವಿವರಿಸಿದ್ದಾರೆ.

ಪ್ರಕೃತಿಯ ಧ್ವನಿಗಳು ಮನಸ್ಸಿಗೆ ಸಂತೋಷ
ಮತ್ತು ನೆಮ್ಮದಿಯನ್ನು ನೀಡುತ್ತವೆ.

ಹಕ್ಕಿಗಳ ಗಾಯನ ಪ್ರಕೃತಿಯ ಸಂಗೀತದಂತೆ
ಎಂದು ಕವಿ ಹೇಳುತ್ತಾರೆ.
        """.trimIndent(),

        meaning = """
The poet describes the beauty of bird songs.

Natural sounds bring peace and happiness.

Bird songs are compared to sweet music of nature.
        """.trimIndent()
    ),

    // =========================
    // DEVOTIONAL
    // =========================

    ContentItem(

        title = "ಭಾಗ್ಯದ ಲಕ್ಷ್ಮೀ ಬಾರಮ್ಮ",

        author = "ಪುರಂದರದಾಸರು",

        category = "Devotional",

        type = "Poem",

        kavya = """
ಭಾಗ್ಯದ ಲಕ್ಷ್ಮೀ ಬಾರಮ್ಮ
ನಮ್ಮಮ್ಮ ನೀ ಸೌಭಾಗ್ಯದ ಲಕ್ಷ್ಮೀ ಬಾರಮ್ಮ
        """.trimIndent(),

        bhavartha = """
ಈ ಭಕ್ತಿಗೀತೆಯಲ್ಲಿ ಲಕ್ಷ್ಮೀ ದೇವಿಯನ್ನು
ಭಕ್ತಿಯಿಂದ ಪ್ರಾರ್ಥಿಸಲಾಗಿದೆ.

ಸಂಪತ್ತು, ಸಂತೋಷ ಮತ್ತು ಶುಭವನ್ನು ನೀಡುವ
ದೇವಿಯಾಗಿ ಲಕ್ಷ್ಮಿಯನ್ನು ಕವಿ ಕೊಂಡಾಡುತ್ತಾರೆ.

ಭಕ್ತಿ ಮತ್ತು ನಂಬಿಕೆಯ ಮಹತ್ವವನ್ನು
ಈ ಗೀತೆ ಸಾರುತ್ತದೆ.
        """.trimIndent(),

        meaning = """
This devotional song is a prayer to Goddess Lakshmi.

The song praises the Goddess as the giver of
wealth and prosperity.

It teaches faith and devotion toward God.
        """.trimIndent()
    ),

    ContentItem(

        title = "ಕಾಯಕವೇ ಕೈಲಾಸ",

        author = "ಬಸವಣ್ಣ",

        category = "Devotional",

        type = "Writing",

        kavya = """
ಕಾಯಕವೇ ಕೈಲಾಸ
ಶ್ರಮವೇ ಶಿವಪೂಜೆ
        """.trimIndent(),

        bhavartha = """
ಈ ವಚನದಲ್ಲಿ ಬಸವಣ್ಣ ಅವರು ಕೆಲಸದ ಮಹತ್ವವನ್ನು
ತಿಳಿಸುತ್ತಾರೆ.

ಪ್ರತಿಯೊಬ್ಬರೂ ಶ್ರಮಪಟ್ಟು ಕೆಲಸ ಮಾಡಬೇಕು,
ಕೆಲಸವೇ ಪೂಜೆ ಎಂಬ ಸಂದೇಶವನ್ನು ಅವರು ನೀಡಿದ್ದಾರೆ.

ಸತ್ಯನಿಷ್ಠೆಯಿಂದ ಮಾಡಿದ ಕೆಲಸ ದೇವರ ಸೇವೆಯಂತೆ
ಪವಿತ್ರವೆಂದು ಬಸವಣ್ಣ ಹೇಳಿದ್ದಾರೆ.
        """.trimIndent(),

        meaning = """
Basavanna explains the importance of work.

He says work itself is worship.

Honest hard work is equal to serving God.
        """.trimIndent()
    ),

    // =========================
    // SOCIAL
    // =========================

    ContentItem(

        title = "ಕಲಬೇಡ ಕೊಲಬೇಡ",

        author = "ಸರ್ವಜ್ಞ",

        category = "Social",

        type = "Writing",

        kavya = """
ಕಲಬೇಡ ಕೊಲಬೇಡ
ಹುಸಿಯ ನುಡಿಯಲು ಬೇಡ
        """.trimIndent(),

        bhavartha = """
ಈ ವಚನದಲ್ಲಿ ಸರ್ವಜ್ಞರು ಒಳ್ಳೆಯ ಜೀವನಮೌಲ್ಯಗಳನ್ನು
ತಿಳಿಸುತ್ತಾರೆ.

ಸುಳ್ಳು ಹೇಳಬಾರದು, ಹಿಂಸೆ ಮಾಡಬಾರದು
ಎಂಬ ಸಂದೇಶವನ್ನು ಅವರು ನೀಡಿದ್ದಾರೆ.

ಮಾನವನು ಸತ್ಯ ಮತ್ತು ಶಾಂತಿಯ ಮಾರ್ಗದಲ್ಲಿ
ನಡೆಯಬೇಕು ಎಂದು ಈ ವಚನ ತಿಳಿಸುತ್ತದೆ.
        """.trimIndent(),

        meaning = """
This vachana teaches moral values.

Sarvajna says people should avoid lies
and violence.

It teaches truth, peace and kindness.
        """.trimIndent()
    ),

    ContentItem(

        title = "ದುಡಿಯದೆ ಬಾಳುವವನು",

        author = "ಸರ್ವಜ್ಞ",

        category = "Social",

        type = "Writing",

        kavya = """
ದುಡಿಯದೆ ಬಾಳುವವನು
ಬಡವನಾಗುವನು
        """.trimIndent(),

        bhavartha = """
ಈ ವಚನದಲ್ಲಿ ಶ್ರಮದ ಮಹತ್ವವನ್ನು
ಸರ್ವಜ್ಞರು ವಿವರಿಸಿದ್ದಾರೆ.

ಆಲಸ್ಯವಿಲ್ಲದೆ ದುಡಿಯುವವನು ಮಾತ್ರ
ಜೀವನದಲ್ಲಿ ಯಶಸ್ಸು ಪಡೆಯುತ್ತಾನೆ.

ಕೆಲಸ ಮಾಡಿದರೆ ಮಾತ್ರ ಜೀವನದಲ್ಲಿ
ಮುನ್ನಡೆ ಸಿಗುತ್ತದೆ ಎಂದು ಈ ವಚನ ತಿಳಿಸುತ್ತದೆ.
        """.trimIndent(),

        meaning = """
This vachana explains the importance of hard work.

Only hardworking people achieve success in life.

The poem discourages laziness.
        """.trimIndent()
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {

    var searchText by remember {

        mutableStateOf("")
    }

    var selectedTab by remember {

        mutableIntStateOf(0)
    }

    var selectedCategory by remember {

        mutableStateOf("All")
    }

    var selectedItem by remember {

        mutableStateOf<ContentItem?>(null)
    }

    if (selectedItem != null) {

        PoemDetailScreen(

            item = selectedItem!!,

            onBack = {

                selectedItem = null
            }
        )

        return
    }

    val tabs = listOf(

        "Poem",
        "Story",
        "Literature",
        "Writing"
    )

    val categories = listOf(

        "All",
        "Patriotic",
        "Nature",
        "Devotional",
        "Social",
        "Love",
        "Folk",
        "Inspirational",
        "Classical"
    )

    val filteredList = contentList.filter {

        val matchesTab =
            it.type == tabs[selectedTab]

        val matchesCategory =
            selectedCategory == "All"
                    ||
                    it.category == selectedCategory

        val matchesSearch =
            it.title.contains(
                searchText,
                ignoreCase = true
            )

        matchesTab &&
                matchesCategory &&
                matchesSearch
    }

    LazyColumn(

        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement =
            Arrangement.spacedBy(16.dp)

    ) {

        item {

            Text(

                text = "Kavya Kanaja",

                style =
                    MaterialTheme.typography.headlineMedium,

                fontWeight =
                    FontWeight.Bold
            )
        }

        item {

            OutlinedTextField(

                value = searchText,

                onValueChange = {

                    searchText = it
                },

                modifier =
                    Modifier.fillMaxWidth(),

                placeholder = {

                    Text("Search Kavyas...")
                },

                leadingIcon = {

                    Icon(
                        Icons.Default.Search,
                        contentDescription = null
                    )
                },

                shape =
                    RoundedCornerShape(20.dp)
            )
        }

        item {

            TabRow(
                selectedTabIndex = selectedTab
            ) {

                tabs.forEachIndexed { index, title ->

                    Tab(

                        selected =
                            selectedTab == index,

                        onClick = {

                            selectedTab = index
                        },

                        text = {

                            Text(title)
                        }
                    )
                }
            }
        }

        item {

            LazyRow(

                horizontalArrangement =
                    Arrangement.spacedBy(10.dp)

            ) {

                items(categories) { category ->

                    FilterChip(

                        selected =
                            selectedCategory == category,

                        onClick = {

                            selectedCategory = category
                        },

                        label = {

                            Text(category)
                        }
                    )
                }
            }
        }

        items(filteredList) { item ->

            Card(

                modifier =
                    Modifier
                        .fillMaxWidth()

                        .clickable {

                            selectedItem = item
                        },

                shape =
                    RoundedCornerShape(18.dp)

            ) {

                Row(

                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(16.dp),

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Box(

                        modifier =
                            Modifier
                                .size(65.dp)

                                .background(
                                    Color(0xFFFFE4EC),

                                    RoundedCornerShape(16.dp)
                                ),

                        contentAlignment =
                            Alignment.Center

                    ) {

                        Text(

                            text =
                                item.title.first().toString(),

                            style =
                                MaterialTheme.typography.headlineMedium,

                            color =
                                Color(0xFFD50057)
                        )
                    }

                    Spacer(
                        modifier =
                            Modifier.width(16.dp)
                    )

                    Column {

                        Text(

                            text = item.title,

                            style =
                                MaterialTheme.typography.titleMedium,

                            fontWeight =
                                FontWeight.Bold
                        )

                        Text(
                            text = item.author
                        )

                        Spacer(
                            modifier =
                                Modifier.height(4.dp)
                        )

                        Text(

                            text = item.category,

                            color =
                                MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        item {

            Spacer(
                modifier =
                    Modifier.height(100.dp)
            )
        }
    }
}

@Composable
fun PoemDetailScreen(

    item: ContentItem,

    onBack: () -> Unit

) {

    Column(

        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(
                rememberScrollState()
            )
            .padding(16.dp)
    ) {

        Button(

            onClick = onBack

        ) {

            Text("Back")
        }

        Spacer(
            modifier =
                Modifier.height(16.dp)
        )

        Text(

            text = item.title,

            style =
                MaterialTheme.typography.headlineMedium,

            fontWeight =
                FontWeight.Bold
        )

        Spacer(
            modifier =
                Modifier.height(8.dp)
        )

        Text(
            text = "Author : ${item.author}"
        )

        Spacer(
            modifier =
                Modifier.height(24.dp)
        )

        Text(

            text = "ಕಾವ್ಯ",

            style =
                MaterialTheme.typography.titleLarge,

            fontWeight =
                FontWeight.Bold
        )

        Spacer(
            modifier =
                Modifier.height(8.dp)
        )

        Text(
            text = item.kavya
        )

        Spacer(
            modifier =
                Modifier.height(24.dp)
        )

        Text(

            text = "ಭಾವಾರ್ಥ",

            style =
                MaterialTheme.typography.titleLarge,

            fontWeight =
                FontWeight.Bold
        )

        Spacer(
            modifier =
                Modifier.height(8.dp)
        )

        Text(
            text = item.bhavartha
        )

        Spacer(
            modifier =
                Modifier.height(24.dp)
        )

        Text(

            text = "Meaning",

            style =
                MaterialTheme.typography.titleLarge,

            fontWeight =
                FontWeight.Bold
        )

        Spacer(
            modifier =
                Modifier.height(8.dp)
        )

        Text(
            text = item.meaning
        )
    }
}